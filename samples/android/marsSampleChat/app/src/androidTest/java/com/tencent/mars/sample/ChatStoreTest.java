package com.tencent.mars.sample;

import android.support.test.InstrumentationRegistry;
import android.support.test.runner.AndroidJUnit4;

import com.tencent.mars.sample.chat.ChatMsgEntity;
import com.tencent.mars.sample.chat.ChatStore;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class ChatStoreTest {

    private static final String TOPIC_A = "store-test-a";
    private static final String TOPIC_B = "store-test-b";

    private ChatStore store;

    @Before
    public void setUp() throws Exception {
        store = new ChatStore(InstrumentationRegistry.getTargetContext());
        clear();
    }

    @After
    public void tearDown() throws Exception {
        clear();
    }

    private void clear() throws Exception {
        store.clearTopicAsync(TOPIC_A);
        store.clearTopicAsync(TOPIC_B);
        assertTrue(store.awaitWrites(5000));
    }

    private static ChatMsgEntity message(String text, boolean received, int status) {
        ChatMsgEntity e = new ChatMsgEntity("me", "2024-01-01 01:02:03", text, received);
        e.setStatus(status);
        return e;
    }

    @Test
    public void messagesComeBackInOrderPerTopic() throws Exception {
        store.insertAsync(TOPIC_A, message("a1", false, ChatMsgEntity.STATUS_DELIVERED));
        store.insertAsync(TOPIC_A, message("a2", true, ChatMsgEntity.STATUS_NONE));
        store.insertAsync(TOPIC_B, message("b1", true, ChatMsgEntity.STATUS_NONE));
        assertTrue(store.awaitWrites(5000));

        List<ChatMsgEntity> a = store.load(TOPIC_A);
        assertEquals(2, a.size());
        assertEquals("a1", a.get(0).getMessage());
        assertFalse(a.get(0).getMsgType());
        assertEquals("a2", a.get(1).getMessage());
        assertTrue(a.get(1).getMsgType());
        assertEquals(1, store.load(TOPIC_B).size());
    }

    @Test
    public void statusUpdateIsSavedAndInterruptedSendingBecomesFailed() throws Exception {
        ChatMsgEntity done = message("done", false, ChatMsgEntity.STATUS_SENDING);
        ChatMsgEntity stuck = message("stuck", false, ChatMsgEntity.STATUS_SENDING);
        store.insertAsync(TOPIC_A, done);
        store.insertAsync(TOPIC_A, stuck);
        done.setStatus(ChatMsgEntity.STATUS_DELIVERED);
        done.setCostMs(42);
        store.updateStatusAsync(done);
        assertTrue(store.awaitWrites(5000));

        List<ChatMsgEntity> loaded = store.load(TOPIC_A);
        assertEquals(ChatMsgEntity.STATUS_DELIVERED, loaded.get(0).getStatus());
        assertEquals(42, loaded.get(0).getCostMs());
        assertEquals(ChatMsgEntity.STATUS_FAILED, loaded.get(1).getStatus());
    }

    @Test
    public void loadReturnsOnlyTheNewestMessages() throws Exception {
        for (int i = 0; i < ChatStore.LOAD_LIMIT + 5; i++) {
            store.insertAsync(TOPIC_A, message("m" + i, true, ChatMsgEntity.STATUS_NONE));
        }
        assertTrue(store.awaitWrites(30000));

        List<ChatMsgEntity> loaded = store.load(TOPIC_A);
        assertEquals(ChatStore.LOAD_LIMIT, loaded.size());
        assertEquals("m5", loaded.get(0).getMessage());
        assertEquals("m" + (ChatStore.LOAD_LIMIT + 4), loaded.get(loaded.size() - 1).getMessage());
    }

    @Test
    public void clearOnlyRemovesThatTopic() throws Exception {
        store.insertAsync(TOPIC_A, message("a", true, ChatMsgEntity.STATUS_NONE));
        store.insertAsync(TOPIC_B, message("b", true, ChatMsgEntity.STATUS_NONE));
        store.clearTopicAsync(TOPIC_A);
        assertTrue(store.awaitWrites(5000));

        assertEquals(0, store.load(TOPIC_A).size());
        assertEquals(1, store.load(TOPIC_B).size());
    }

    private static ChatMsgEntity synced(long serverId, String name, String text) {
        ChatMsgEntity e = message(text, true, ChatMsgEntity.STATUS_NONE);
        e.setName(name);
        e.setServerId(serverId);
        return e;
    }

    @Test
    public void syncedMessageIsInsertedOnlyOnce() throws Exception {
        assertTrue(store.mergeSyncedAsync(TOPIC_A, synced(900001, "bob", "hi")).get());
        assertFalse(store.mergeSyncedAsync(TOPIC_A, synced(900001, "bob", "hi")).get());

        assertEquals(1, store.load(TOPIC_A).size());
        assertEquals(900001, store.load(TOPIC_A).get(0).getServerId());
        assertTrue(store.maxServerId() >= 900001);
    }

    @Test
    public void syncedMessageAdoptsRecordFromBeforeServerIds() throws Exception {
        store.insertAsync(TOPIC_A, message("old", false, ChatMsgEntity.STATUS_DELIVERED));
        assertTrue(store.awaitWrites(5000));
        ChatMsgEntity same = synced(900002, "me", "old");

        assertFalse(store.mergeSyncedAsync(TOPIC_A, same).get());

        List<ChatMsgEntity> rows = store.load(TOPIC_A);
        assertEquals(1, rows.size());
        assertEquals(900002, rows.get(0).getServerId());
    }

    @Test
    public void importMergesWithoutDuplicates() throws Exception {
        store.insertAsync(TOPIC_A, message("kept", true, ChatMsgEntity.STATUS_NONE));
        assertTrue(store.awaitWrites(5000));

        List<ChatStore.Row> backup = new java.util.ArrayList<>();
        backup.add(new ChatStore.Row(TOPIC_A, message("kept", true, ChatMsgEntity.STATUS_NONE)));
        backup.add(new ChatStore.Row(TOPIC_A, message("restored", true, ChatMsgEntity.STATUS_NONE)));
        backup.add(new ChatStore.Row(TOPIC_B, synced(900003, "bob", "other")));

        assertEquals(2, (int) store.importAllAsync(backup).get());
        assertEquals(0, (int) store.importAllAsync(backup).get());
        assertEquals(2, store.load(TOPIC_A).size());
        assertEquals(1, store.load(TOPIC_B).size());
    }
}
