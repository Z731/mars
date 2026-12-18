package com.tencent.mars.sample.chat;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.support.v4.content.ContextCompat;

import com.tencent.mars.sample.SampleApplicaton;
import com.tencent.mars.xlog.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Keeps a copy of all chat records in the public Documents folder, which survives uninstalling the app.
 * On start the copy is merged back into the local database; afterwards every change refreshes it.
 * The file is plain text and readable by other apps that have storage access.
 */
public final class ChatBackup {

    private static final String TAG = "Mars.Sample.ChatBackup";
    private static final String DIR_NAME = "MarsChat";
    private static final String FILE_NAME = "chat-backup.json";
    private static final long EXPORT_DELAY_MS = 1000;

    private static final HandlerThread THREAD = new HandlerThread("chat-backup");
    private static Handler handler;

    // Exports only start once the old backup has been merged, so an empty database never replaces it.
    private static volatile boolean armed = false;

    static {
        THREAD.start();
        handler = new Handler(THREAD.getLooper());
    }

    private ChatBackup() {
    }

    public static File backupFile() {
        File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), DIR_NAME);
        return new File(dir, FILE_NAME);
    }

    public static boolean hasPermission() {
        Context context = SampleApplicaton.getContext();
        return ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
    }

    /**
     * Merges the backup file into the database once per process, then lets exports run.
     * Does nothing without storage permission; call again after the permission is granted.
     *
     * @param after run on the backup thread when the attempt is over, whatever its outcome (may be null)
     */
    public static void restoreAndArm(final Runnable after) {
        handler.post(new Runnable() {
            @Override
            public void run() {
                try {
                    if (!armed && hasPermission()) {
                        File file = backupFile();
                        ChatStore store = ChatDataCore.getInstance().getStore();
                        if (file.exists()) {
                            int inserted = store.importAllAsync(parse(readAll(file))).get();
                            Log.i(TAG, "restored %d messages from %s", inserted, file);
                            if (inserted > 0) {
                                ChatDataCore.getInstance().reloadFromStore();
                            }
                        }
                        armed = true;
                        schedule();
                    }
                } catch (Exception e) {
                    // An unreadable backup must stay as it is, so exports stay disabled.
                    Log.e(TAG, "cannot restore backup: %s", e.toString());
                }
                if (after != null) {
                    after.run();
                }
            }
        });
    }

    /** Refreshes the backup file shortly after the latest change. */
    public static void schedule() {
        if (!armed) {
            return;
        }
        handler.removeCallbacks(EXPORT);
        handler.postDelayed(EXPORT, EXPORT_DELAY_MS);
    }

    private static final Runnable EXPORT = new Runnable() {
        @Override
        public void run() {
            try {
                write(backupFile(), toJson(ChatDataCore.getInstance().getStore().loadAll()));
            } catch (Exception e) {
                Log.e(TAG, "cannot write backup: %s", e.toString());
            }
        }
    };

    public static String toJson(List<ChatStore.Row> rows) throws JSONException {
        JSONArray array = new JSONArray();
        for (ChatStore.Row r : rows) {
            ChatMsgEntity e = r.entity;
            array.put(new JSONObject()
                    .put("topic", r.topic)
                    .put("name", e.getName())
                    .put("date", e.getDate())
                    .put("message", e.getMessage())
                    .put("isCom", e.getMsgType())
                    .put("status", e.getStatus())
                    .put("costMs", e.getCostMs())
                    .put("serverId", e.getServerId()));
        }
        return new JSONObject().put("version", 1).put("messages", array).toString();
    }

    public static List<ChatStore.Row> parse(String json) throws JSONException {
        JSONArray array = new JSONObject(json).getJSONArray("messages");
        List<ChatStore.Row> rows = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            JSONObject o = array.getJSONObject(i);
            ChatMsgEntity e = new ChatMsgEntity(o.optString("name", null), o.optString("date", null),
                    o.getString("message"), o.optBoolean("isCom", true));
            int status = o.optInt("status", ChatMsgEntity.STATUS_NONE);
            e.setStatus(status == ChatMsgEntity.STATUS_SENDING ? ChatMsgEntity.STATUS_FAILED : status);
            e.setCostMs(o.optLong("costMs", 0));
            e.setServerId(o.optLong("serverId", 0));
            rows.add(new ChatStore.Row(o.getString("topic"), e));
        }
        return rows;
    }

    private static String readAll(File file) throws IOException {
        InputStream in = new FileInputStream(file);
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
            }
            return out.toString("UTF-8");
        } finally {
            in.close();
        }
    }

    // Write a temp file first so an interrupted export never leaves a half-written backup.
    private static void write(File file, String content) throws IOException {
        File dir = file.getParentFile();
        if (!dir.isDirectory() && !dir.mkdirs()) {
            throw new IOException("cannot create " + dir);
        }
        File tmp = new File(dir, FILE_NAME + ".tmp");
        FileOutputStream out = new FileOutputStream(tmp);
        try {
            out.write(content.getBytes("UTF-8"));
            out.getFD().sync();
        } finally {
            out.close();
        }
        if (!tmp.renameTo(file)) {
            throw new IOException("cannot replace " + file);
        }
    }

    /**
     * Merges the backup file into the database on the calling thread (not the main thread).
     *
     * @return the number of messages that were new to the database
     */
    public static int restoreNow() throws Exception {
        File file = backupFile();
        if (!file.exists()) {
            throw new IOException("备份文件不存在: " + file);
        }
        int inserted = ChatDataCore.getInstance().getStore().importAllAsync(parse(readAll(file))).get();
        if (inserted > 0) {
            ChatDataCore.getInstance().reloadFromStore();
        }
        return inserted;
    }

    /** Writes the backup right now on the calling thread. */
    public static void exportNow() throws Exception {
        write(backupFile(), toJson(ChatDataCore.getInstance().getStore().loadAll()));
    }
}
