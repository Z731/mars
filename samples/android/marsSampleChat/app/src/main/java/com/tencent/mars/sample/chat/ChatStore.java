package com.tencent.mars.sample.chat;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/**
 * 聊天记录的本地 SQLite 存储。
 * 写操作都在单线程里按提交顺序执行，所以“先插入、后更新状态”的顺序是有保证的。
 */
public class ChatStore extends SQLiteOpenHelper {

    private static final String DB_NAME = "chat.db";
    private static final int DB_VERSION = 2;
    private static final String TABLE = "messages";

    /** 每个话题启动时最多加载的最近消息数。 */
    public static final int LOAD_LIMIT = 500;

    private final ExecutorService writer = Executors.newSingleThreadExecutor();

    public ChatStore(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "topic TEXT NOT NULL,"
                + "name TEXT,"
                + "date TEXT,"
                + "message TEXT,"
                + "is_com INTEGER NOT NULL,"
                + "status INTEGER NOT NULL,"
                + "cost_ms INTEGER NOT NULL,"
                + "server_id INTEGER NOT NULL DEFAULT 0)");
        db.execSQL("CREATE INDEX idx_messages_topic ON " + TABLE + " (topic, id)");
        db.execSQL("CREATE INDEX idx_messages_server_id ON " + TABLE + " (server_id)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // server_id 0 marks records saved before messages had server ids.
            db.execSQL("ALTER TABLE " + TABLE + " ADD COLUMN server_id INTEGER NOT NULL DEFAULT 0");
            db.execSQL("CREATE INDEX idx_messages_server_id ON " + TABLE + " (server_id)");
        }
    }

    /** A saved message together with the topic it belongs to. */
    public static class Row {
        public final String topic;
        public final ChatMsgEntity entity;

        public Row(String topic, ChatMsgEntity entity) {
            this.topic = topic;
            this.entity = entity;
        }
    }

    private volatile Runnable changeListener;

    /** Called on the writer thread after every change, e.g. to schedule a backup. */
    public void setChangeListener(Runnable listener) {
        changeListener = listener;
    }

    private void changed() {
        Runnable r = changeListener;
        if (r != null) {
            r.run();
        }
    }

    private static ContentValues values(String topic, ChatMsgEntity entity) {
        ContentValues v = new ContentValues();
        v.put("topic", topic);
        v.put("name", entity.getName());
        v.put("date", entity.getDate());
        v.put("message", entity.getMessage());
        v.put("is_com", entity.getMsgType() ? 1 : 0);
        v.put("status", entity.getStatus());
        v.put("cost_ms", entity.getCostMs());
        v.put("server_id", entity.getServerId());
        return v;
    }

    private static ChatMsgEntity read(Cursor c) {
        ChatMsgEntity e = new ChatMsgEntity(c.getString(c.getColumnIndexOrThrow("name")),
                c.getString(c.getColumnIndexOrThrow("date")),
                c.getString(c.getColumnIndexOrThrow("message")),
                c.getInt(c.getColumnIndexOrThrow("is_com")) != 0);
        e.setId(c.getLong(c.getColumnIndexOrThrow("id")));
        int status = c.getInt(c.getColumnIndexOrThrow("status"));
        e.setStatus(status == ChatMsgEntity.STATUS_SENDING ? ChatMsgEntity.STATUS_FAILED : status);
        e.setCostMs(c.getLong(c.getColumnIndexOrThrow("cost_ms")));
        e.setServerId(c.getLong(c.getColumnIndexOrThrow("server_id")));
        return e;
    }

    /** @return the largest server message id saved so far, 0 when none */
    public long maxServerId() {
        Cursor c = getReadableDatabase().rawQuery("SELECT MAX(server_id) FROM " + TABLE, null);
        try {
            return c.moveToFirst() ? c.getLong(0) : 0;
        } finally {
            c.close();
        }
    }

    public int count() {
        Cursor c = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM " + TABLE, null);
        try {
            return c.moveToFirst() ? c.getInt(0) : 0;
        } finally {
            c.close();
        }
    }

    /** Every saved message, oldest first, for the backup file. */
    public List<Row> loadAll() {
        List<Row> rows = new ArrayList<>();
        Cursor c = getReadableDatabase().query(TABLE, null, null, null, null, null, "id");
        try {
            while (c.moveToNext()) {
                rows.add(new Row(c.getString(c.getColumnIndexOrThrow("topic")), read(c)));
            }
        } finally {
            c.close();
        }
        return rows;
    }

    /**
     * Saves a message pulled from the server unless it is already known.
     * A record from before server ids existed with the same sender and text adopts the server id instead.
     *
     * @return true when a new row was inserted
     */
    public Future<Boolean> mergeSyncedAsync(final String topic, final ChatMsgEntity entity) {
        return writer.submit(new Callable<Boolean>() {
            @Override
            public Boolean call() {
                SQLiteDatabase db = getWritableDatabase();
                String serverId = String.valueOf(entity.getServerId());
                if (exists(db, "server_id = ?", serverId)) {
                    return false;
                }

                Cursor c = db.query(TABLE, new String[]{"id"},
                        "server_id = 0 AND topic = ? AND name = ? AND message = ?",
                        new String[]{topic, entity.getName(), entity.getMessage()}, null, null, "id", "1");
                try {
                    if (c.moveToFirst()) {
                        ContentValues v = new ContentValues();
                        v.put("server_id", entity.getServerId());
                        db.update(TABLE, v, "id = ?", new String[]{String.valueOf(c.getLong(0))});
                        changed();
                        return false;
                    }
                } finally {
                    c.close();
                }

                entity.setId(db.insert(TABLE, null, values(topic, entity)));
                changed();
                return true;
            }
        });
    }

    private static boolean existsSame(SQLiteDatabase db, String topic, ChatMsgEntity e) {
        Cursor c = db.query(TABLE, new String[]{"id"},
                "topic = ? AND name IS ? AND date IS ? AND message IS ?",
                new String[]{topic, e.getName(), e.getDate(), e.getMessage()}, null, null, null, "1");
        try {
            return c.moveToFirst();
        } finally {
            c.close();
        }
    }

    private static boolean exists(SQLiteDatabase db, String where, String arg) {
        Cursor c = db.query(TABLE, new String[]{"id"}, where, new String[]{arg}, null, null, null, "1");
        try {
            return c.moveToFirst();
        } finally {
            c.close();
        }
    }

    /**
     * Merges messages from a backup into the database. A message is skipped when the database already has
     * its server id, or a row with the same topic, sender, time and text.
     */
    public Future<Integer> importAllAsync(final List<Row> rows) {
        return writer.submit(new Callable<Integer>() {
            @Override
            public Integer call() {
                SQLiteDatabase db = getWritableDatabase();
                int inserted = 0;
                db.beginTransaction();
                try {
                    for (Row r : rows) {
                        ChatMsgEntity e = r.entity;
                        if (e.getServerId() > 0 && exists(db, "server_id = ?", String.valueOf(e.getServerId()))) {
                            continue;
                        }
                        if (existsSame(db, r.topic, e)) {
                            continue;
                        }
                        db.insert(TABLE, null, values(r.topic, e));
                        inserted++;
                    }
                    db.setTransactionSuccessful();
                } finally {
                    db.endTransaction();
                }
                changed();
                return inserted;
            }
        });
    }

    /**
     * 同步读取某个话题最近的消息，按时间从旧到新排列。
     * 上次退出时仍处于“发送中”的消息不可能再收到回执，按发送失败返回。
     */
    public List<ChatMsgEntity> load(String topic) {
        List<ChatMsgEntity> result = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE, null, "topic = ?", new String[]{topic}, null, null,
                "id DESC", String.valueOf(LOAD_LIMIT));
        try {
            while (c.moveToNext()) {
                ChatMsgEntity e = read(c);
                result.add(e);
            }
        } finally {
            c.close();
        }
        Collections.reverse(result);
        return result;
    }

    public void insertAsync(final String topic, final ChatMsgEntity entity) {
        writer.execute(new Runnable() {
            @Override
            public void run() {
                entity.setId(getWritableDatabase().insert(TABLE, null, values(topic, entity)));
                changed();
            }
        });
    }

    public void updateStatusAsync(final ChatMsgEntity entity) {
        writer.execute(new Runnable() {
            @Override
            public void run() {
                if (entity.getId() <= 0) {
                    return;
                }
                ContentValues v = new ContentValues();
                v.put("status", entity.getStatus());
                v.put("cost_ms", entity.getCostMs());
                v.put("server_id", entity.getServerId());
                getWritableDatabase().update(TABLE, v, "id = ?", new String[]{String.valueOf(entity.getId())});
                changed();
            }
        });
    }

    public void clearTopicAsync(final String topic) {
        writer.execute(new Runnable() {
            @Override
            public void run() {
                getWritableDatabase().delete(TABLE, "topic = ?", new String[]{topic});
                changed();
            }
        });
    }

    /** 等待已提交的写操作全部完成，仅供测试使用。 */
    public boolean awaitWrites(long timeoutMs) throws InterruptedException {
        final java.util.concurrent.CountDownLatch done = new java.util.concurrent.CountDownLatch(1);
        writer.execute(new Runnable() {
            @Override
            public void run() {
                done.countDown();
            }
        });
        return done.await(timeoutMs, TimeUnit.MILLISECONDS);
    }
}
