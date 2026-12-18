package com.tencent.mars.sample.chat;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * 聊天记录的本地 SQLite 存储。
 * 写操作都在单线程里按提交顺序执行，所以“先插入、后更新状态”的顺序是有保证的。
 */
public class ChatStore extends SQLiteOpenHelper {

    private static final String DB_NAME = "chat.db";
    private static final int DB_VERSION = 1;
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
                + "cost_ms INTEGER NOT NULL)");
        db.execSQL("CREATE INDEX idx_messages_topic ON " + TABLE + " (topic, id)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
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
                ChatMsgEntity e = new ChatMsgEntity(c.getString(c.getColumnIndexOrThrow("name")),
                        c.getString(c.getColumnIndexOrThrow("date")),
                        c.getString(c.getColumnIndexOrThrow("message")),
                        c.getInt(c.getColumnIndexOrThrow("is_com")) != 0);
                e.setId(c.getLong(c.getColumnIndexOrThrow("id")));
                int status = c.getInt(c.getColumnIndexOrThrow("status"));
                e.setStatus(status == ChatMsgEntity.STATUS_SENDING ? ChatMsgEntity.STATUS_FAILED : status);
                e.setCostMs(c.getLong(c.getColumnIndexOrThrow("cost_ms")));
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
                ContentValues v = new ContentValues();
                v.put("topic", topic);
                v.put("name", entity.getName());
                v.put("date", entity.getDate());
                v.put("message", entity.getMessage());
                v.put("is_com", entity.getMsgType() ? 1 : 0);
                v.put("status", entity.getStatus());
                v.put("cost_ms", entity.getCostMs());
                entity.setId(getWritableDatabase().insert(TABLE, null, v));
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
                getWritableDatabase().update(TABLE, v, "id = ?", new String[]{String.valueOf(entity.getId())});
            }
        });
    }

    public void clearTopicAsync(final String topic) {
        writer.execute(new Runnable() {
            @Override
            public void run() {
                getWritableDatabase().delete(TABLE, "topic = ?", new String[]{topic});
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
