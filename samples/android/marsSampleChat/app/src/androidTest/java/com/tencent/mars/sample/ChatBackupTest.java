package com.tencent.mars.sample;

import android.support.test.InstrumentationRegistry;
import android.support.test.runner.AndroidJUnit4;

import com.tencent.mars.sample.chat.ChatBackup;
import com.tencent.mars.sample.chat.ChatDataCore;
import com.tencent.mars.sample.chat.ChatMsgEntity;
import com.tencent.mars.sample.chat.ChatStore;

import org.junit.Assume;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class ChatBackupTest {

    @Test
    public void jsonKeepsEveryFieldAndTurnsSendingIntoFailed() throws Exception {
        ChatMsgEntity sent = new ChatMsgEntity("me", "2024-01-01 01:02:03", "你好 \"quoted\"\nline2", false);
        sent.setStatus(ChatMsgEntity.STATUS_DELIVERED);
        sent.setCostMs(77);
        sent.setServerId(123456789012L);
        ChatMsgEntity pending = new ChatMsgEntity("me", "2024-01-01 01:02:04", "pending", false);
        pending.setStatus(ChatMsgEntity.STATUS_SENDING);

        List<ChatStore.Row> rows = new ArrayList<>();
        rows.add(new ChatStore.Row("t1", sent));
        rows.add(new ChatStore.Row("t2", pending));

        List<ChatStore.Row> back = ChatBackup.parse(ChatBackup.toJson(rows));

        assertEquals(2, back.size());
        assertEquals("t1", back.get(0).topic);
        ChatMsgEntity e = back.get(0).entity;
        assertEquals("你好 \"quoted\"\nline2", e.getMessage());
        assertEquals("me", e.getName());
        assertFalse(e.getMsgType());
        assertEquals(ChatMsgEntity.STATUS_DELIVERED, e.getStatus());
        assertEquals(77, e.getCostMs());
        assertEquals(123456789012L, e.getServerId());
        assertEquals(ChatMsgEntity.STATUS_FAILED, back.get(1).entity.getStatus());
    }

    @Test
    public void exportWritesTheBackupFileOutsideTheAppDirectory() throws Exception {
        String pkg = InstrumentationRegistry.getTargetContext().getPackageName();
        for (String permission : new String[]{"WRITE_EXTERNAL_STORAGE", "READ_EXTERNAL_STORAGE"}) {
            // Read the output to the end so the command has really finished.
            java.io.InputStream out = new android.os.ParcelFileDescriptor.AutoCloseInputStream(
                    InstrumentationRegistry.getInstrumentation().getUiAutomation().executeShellCommand(
                            "pm grant " + pkg + " android.permission." + permission));
            while (out.read() >= 0) {
                continue;
            }
            out.close();
        }
        // Some phones refuse adb-style grants; without storage access there is nothing to export.
        Assume.assumeTrue(ChatBackup.hasPermission());

        ChatStore store = ChatDataCore.getInstance().getStore();
        String topic = "backup-test";
        ChatMsgEntity e = new ChatMsgEntity("me", "2024-01-01 01:02:03", "backup-marker-" + System.nanoTime(), false);
        store.insertAsync(topic, e);
        assertTrue(store.awaitWrites(5000));

        ChatBackup.exportNow();

        File file = ChatBackup.backupFile();
        assertTrue(file.getPath(), file.exists());
        assertTrue(file.getPath().contains("/Documents/MarsChat/"));
        boolean found = false;
        for (ChatStore.Row r : ChatBackup.parse(readAll(file))) {
            found |= r.entity.getMessage().equals(e.getMessage());
        }
        assertTrue("message missing from backup file", found);

        store.clearTopicAsync(topic);
        assertTrue(store.awaitWrites(5000));
    }

    private static String readAll(File file) throws Exception {
        java.io.FileInputStream in = new java.io.FileInputStream(file);
        try {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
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
}
