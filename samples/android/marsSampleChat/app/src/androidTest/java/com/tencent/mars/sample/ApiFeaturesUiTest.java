package com.tencent.mars.sample;

import android.content.Context;
import android.content.Intent;
import android.support.test.InstrumentationRegistry;
import android.support.test.filters.LargeTest;
import android.support.test.runner.AndroidJUnit4;
import android.support.test.uiautomator.By;
import android.support.test.uiautomator.BySelector;
import android.support.test.uiautomator.UiDevice;
import android.support.test.uiautomator.UiObject2;
import android.support.test.uiautomator.Until;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.regex.Pattern;

import com.tencent.mars.sample.chat.ChatDataCore;
import com.tencent.mars.sample.chat.ChatMsgEntity;
import com.tencent.mars.sample.chat.ChatStore;
import com.tencent.mars.sample.core.AuthManager;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * UI tests for the features added for each server interface. They drive the real app with
 * UI Automator and need the sample server (8080/8081) reachable, e.g. through adb reverse.
 */
@RunWith(AndroidJUnit4.class)
@LargeTest
public class ApiFeaturesUiTest {

    private static final String PKG = "com.tencent.mars.sample";

    private static final long SHORT_WAIT = 10000;
    // The sample server can be slow on a busy machine, so network results get a long timeout.
    private static final long NET_WAIT = 90000;
    private static final int SEND_ATTEMPTS = 3;
    private static final String TEST_USER = "uitest";
    private static final String TEST_PASSWORD = "uitest-pw";

    private UiDevice device;

    @Before
    public void setUp() throws Exception {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation());
        device.pressHome();

        Context context = InstrumentationRegistry.getTargetContext();
        Intent intent = context.getPackageManager().getLaunchIntentForPackage(PKG);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        context.startActivity(intent);
        device.wait(Until.hasObject(By.pkg(PKG).depth(0)), SHORT_WAIT);

        // A fresh install asks for storage access (used for the chat backup) before anything else.
        UiObject2 allow = device.wait(Until.findObject(
                By.res("com.android.permissioncontroller:id/permission_allow_button")), 1000);
        if (allow != null) {
            allow.click();
        }

        // Login is mandatory, so a cold start opens on the login page (first login registers). The
        // token lives in the app process, so a restart inside a still-running process skips it.
        long deadline = System.currentTimeMillis() + SHORT_WAIT;
        while (!device.hasObject(res("login_user")) && !device.hasObject(By.text("确定"))
                && System.currentTimeMillis() < deadline) {
            device.waitForIdle(300);
        }
        if (device.hasObject(res("login_user"))) {
            waitFor(res("login_user"), SHORT_WAIT).setText(TEST_USER);
            waitFor(res("login_password"), SHORT_WAIT).setText(TEST_PASSWORD);
            click(res("login_submit"));
        }

        // The conversation page greets with a notice dialog on every start.
        UiObject2 ok = device.wait(Until.findObject(By.text("确定")), NET_WAIT);
        if (ok != null) {
            ok.click();
        }
    }

    private static BySelector res(String id) {
        return By.res(PKG, id);
    }

    // textContains() cannot match multi-line text because its regex's '.' skips line breaks.
    private static BySelector resWithText(String id, String part) {
        return By.res(PKG, id).text(Pattern.compile(".*" + Pattern.quote(part) + ".*", Pattern.DOTALL));
    }

    private UiObject2 waitFor(BySelector selector, long timeout) {
        UiObject2 object = device.wait(Until.findObject(selector), timeout);
        assertNotNull("not found within " + timeout + " ms: " + selector, object);
        return object;
    }

    private void click(BySelector selector) {
        waitFor(selector, SHORT_WAIT).click();
    }

    private void openMenuItem(String title) {
        UiObject2 more = waitFor(By.desc(Pattern.compile("更多选项|More options")), SHORT_WAIT);
        more.click();
        click(By.text(title));
    }

    private void waitForTopics() {
        waitFor(resWithText("conversation_info", "3 个话题"), NET_WAIT);
    }

    @Test
    public void getConvList_defaultFilterShowsThreeTopics() {
        waitForTopics();
        waitFor(By.text("STN Discuss"), SHORT_WAIT);
        waitFor(By.text("Xlog Discuss"), SHORT_WAIT);
        waitFor(By.text("SDT Discuss"), SHORT_WAIT);
    }

    private void selectFilterAndExpect(String filterTitle, String topicCount, String... topics) {
        waitForTopics();

        openMenuItem("话题筛选");
        click(By.text(filterTitle));

        waitFor(resWithText("conversation_info", filterTitle + " · " + topicCount + " 个话题"), NET_WAIT);
        for (String topic : topics) {
            waitFor(By.text(topic), SHORT_WAIT);
        }
    }

    @Test
    public void getConvList_allFilterShowsEveryTopic() {
        selectFilterAndExpect("全部 ALL", "5",
                "STN Discuss", "Xlog Discuss", "SDT Discuss", "Android Discuss", "iOS Discuss");
    }

    @Test
    public void getConvList_nearByFilterShowsNearbyTopics() {
        selectFilterAndExpect("附近 NEAR_BY", "2", "STN Discuss", "Android Discuss");
    }

    @Test
    public void getConvList_friendsFilterShowsFriendsTopics() {
        selectFilterAndExpect("好友 FRIENDS", "3", "Xlog Discuss", "SDT Discuss", "iOS Discuss");
    }

    @Test
    public void getConvList_hotFilterShowsHotTopics() {
        selectFilterAndExpect("热门 HOT", "3", "STN Discuss", "SDT Discuss", "iOS Discuss");
    }

    // The first Back may only close the soft keyboard, so press it until the topic list is visible again.
    private void backToTopicList() {
        for (int i = 0; i < 3 && !device.hasObject(res("conversation_info")); i++) {
            device.pressBack();
            device.waitForIdle(1000);
        }
        waitFor(res("conversation_info"), SHORT_WAIT);
    }

    private void login(String user, String password) {
        openMenuItem("登录 Auth");
        UiObject2 userEdit = waitFor(res("login_user"), SHORT_WAIT);
        userEdit.setText(user);
        waitFor(res("login_password"), SHORT_WAIT).setText(password);
        click(res("login_submit"));
    }

    @Test
    public void auth_firstLoginRegistersAndSecondLoginNeedsSamePassword() {
        String user = "t" + (System.currentTimeMillis() % 100000000L);

        login(user, "pw1");
        waitFor(resWithText("login_result", "登录成功（新注册）"), NET_WAIT);
        waitFor(resWithText("login_status", "已登录：" + user), SHORT_WAIT);

        // Same user, different password: the server rejects it and the token is kept.
        waitFor(res("login_password"), SHORT_WAIT).setText("other");
        click(res("login_submit"));
        waitFor(resWithText("login_result", "wrong password"), NET_WAIT);
    }

    @Test
    public void auth_longLinkLoginWorks() {
        String user = "l" + (System.currentTimeMillis() % 100000000L);

        openMenuItem("登录 Auth");
        waitFor(res("login_user"), SHORT_WAIT).setText(user);
        waitFor(res("login_password"), SHORT_WAIT).setText("pw");
        click(By.text("长连接"));
        click(res("login_submit"));

        waitFor(resWithText("login_result", "长连接"), NET_WAIT);
        waitFor(resWithText("login_status", "已登录：" + user), SHORT_WAIT);
    }

    @Test
    public void login_isRequiredBeforeUsingTheApp() {
        openMenuItem("登录 Auth");
        click(res("login_logout"));

        // Back from the optional login page returns to the app, which demands a login again.
        // The first Back may only close the soft keyboard.
        for (int i = 0; i < 3 && !device.hasObject(By.text("请先登录")); i++) {
            device.pressBack();
            device.waitForIdle(1000);
        }
        waitFor(By.text("请先登录"), SHORT_WAIT);
        waitFor(res("login_user"), SHORT_WAIT);

        // Back from the mandatory login page leaves the app instead of exposing it.
        for (int i = 0; i < 3 && device.hasObject(By.pkg(PKG).depth(0)); i++) {
            device.pressBack();
            device.waitForIdle(1000);
        }
        assertTrue(device.wait(Until.gone(By.pkg(PKG).depth(0)), SHORT_WAIT));
    }

    @Test
    public void subscription_leaveAndJoinTopic() {
        login("sub" + (System.currentTimeMillis() % 100000L), "pw");
        waitFor(resWithText("login_status", "已登录"), NET_WAIT);
        backToTopicList();

        openMenuItem("话题订阅");
        UiObject2 topic = waitFor(By.text("STN Discuss"), NET_WAIT);

        topic.click();
        waitFor(resWithText("sub_status", "已退订 STN Discuss"), NET_WAIT);

        waitFor(By.text("STN Discuss"), SHORT_WAIT).click();
        waitFor(resWithText("sub_status", "已订阅 STN Discuss"), NET_WAIT);
    }

    @Test
    public void history_pageSyncsFromServerAndManagesBackup() {
        openMenuItem("聊天记录同步");
        waitFor(resWithText("hist_info", "本机消息数"), SHORT_WAIT);
        waitFor(resWithText("hist_info", "已登录"), SHORT_WAIT);

        click(res("hist_sync"));
        waitFor(resWithText("hist_result", "同步完成"), NET_WAIT);

        // Pulling everything twice must not duplicate anything: the second run adds nothing new.
        click(res("hist_sync_full"));
        waitFor(resWithText("hist_result", "同步完成"), NET_WAIT);
        click(res("hist_sync_full"));
        waitFor(resWithText("hist_result", "新增 0 条"), NET_WAIT);

        // Backup needs storage access; phones that refuse it can only show the refusal.
        if (device.hasObject(resWithText("hist_info", "已授予"))) {
            click(res("hist_backup"));
            waitFor(resWithText("hist_result", "备份完成"), SHORT_WAIT);
            waitFor(resWithText("hist_info", "字节"), SHORT_WAIT);

            click(res("hist_restore"));
            // The result replaces the old text within milliseconds, so look the view up again each time.
            String restored = "";
            long deadline = System.currentTimeMillis() + SHORT_WAIT;
            while (!restored.contains("恢复完成") && System.currentTimeMillis() < deadline) {
                device.waitForIdle(300);
                UiObject2 result = device.findObject(res("hist_result"));
                restored = result == null || result.getText() == null ? "" : result.getText();
            }
            assertTrue("restore result: " + restored, restored.contains("恢复完成，新增 0 条"));
        } else {
            click(res("hist_backup"));
            waitFor(resWithText("hist_result", "没有存储权限"), SHORT_WAIT);
        }
    }

    @Test
    public void hello_shortLinkEchoesUserName() {
        openMenuItem("问候 Hello");

        UiObject2 user = waitFor(res("hello_user"), SHORT_WAIT);
        user.setText("uitest");
        click(res("hello_send"));

        waitFor(resWithText("hello_result", "congratulations, uitest"), NET_WAIT);
    }

    @Test
    public void hello2_64KbPayloadReturnsExactSize() {
        openMenuItem("大包传输 Hello2");

        click(By.text("64KB"));
        click(By.text("1"));
        click(By.text("开始"));

        UiObject2 stats = waitFor(resWithText("big_stats", "65536"), NET_WAIT);
        waitFor(resWithText("big_stats", "成功率   100.0%"), SHORT_WAIT);
        assertNotNull(stats);
    }

    @Test
    public void connection_pageShowsStateAndPushCounter() {
        openMenuItem("连接与推送");

        waitFor(resWithText("conn_state", "长连接状态"), SHORT_WAIT);
        waitFor(resWithText("conn_state", "收到推送"), SHORT_WAIT);
        waitFor(res("conn_ping").enabled(true), SHORT_WAIT);
    }

    private void enterStnDiscussAndClearHistory() {
        waitForTopics();
        click(By.text("STN Discuss"));

        // No nickname prompt any more: the login account is the chat name.
        assertFalse(device.wait(Until.hasObject(By.text("首次进入话题请输入昵称")), 1500));

        // Chat history is persisted, so start from an empty list to keep status positions stable.
        openMenuItem("清空聊天记录");
        click(By.text("清空"));
        waitFor(res("et_sendmessage"), SHORT_WAIT);
    }

    // A busy sample server can answer after Mars' 12 s first-package timeout, which the app
    // correctly reports as a failure. Retry a few times, but still require a delivered message.
    private String sendUntilDelivered() {
        for (int attempt = 1; attempt <= SEND_ATTEMPTS; attempt++) {
            String text = "ui-test-" + attempt + "-" + System.currentTimeMillis();
            UiObject2 input = waitFor(res("et_sendmessage"), SHORT_WAIT);
            input.setText(text);
            click(res("btn_send"));

            // Statuses of earlier attempts stay on screen, so look at the newest one.
            long deadline = System.currentTimeMillis() + NET_WAIT;
            while (System.currentTimeMillis() < deadline) {
                java.util.List<UiObject2> statuses = device.findObjects(By.res(PKG, "tv_status"));
                if (statuses.size() >= attempt) {
                    String status = statuses.get(attempt - 1).getText();
                    if (status != null && status.contains("已送达")) {
                        return text;
                    }
                    if (status != null && status.contains("发送失败")) {
                        break;
                    }
                }
                device.waitForIdle(500);
            }
        }
        return null;
    }

    @Test
    public void sendMessage_showsDeliveredStatus() {
        enterStnDiscussAndClearHistory();
        assertNotNull("message was not delivered in " + SEND_ATTEMPTS + " attempts", sendUntilDelivered());
    }

    @Test
    public void chatHistory_isSavedLocallyAndCanBeCleared() throws Exception {
        enterStnDiscussAndClearHistory();
        String text = sendUntilDelivered();
        assertNotNull("message was not delivered in " + SEND_ATTEMPTS + " attempts", text);

        // A fresh store reads the database directly, so this proves the message really was saved.
        ChatStore store = ChatDataCore.getInstance().getStore();
        assertTrue(store.awaitWrites(SHORT_WAIT));
        boolean found = false;
        for (ChatMsgEntity e : new ChatStore(InstrumentationRegistry.getTargetContext()).load("0")) {
            if (text.equals(e.getMessage())) {
                found = true;
                assertEquals(ChatMsgEntity.STATUS_DELIVERED, e.getStatus());
                assertFalse(e.getMsgType());
                assertEquals(AuthManager.userName(), e.getName());
            }
        }
        assertTrue("sent message missing from the local database", found);

        openMenuItem("清空聊天记录");
        click(By.text("清空"));
        // The click is handled asynchronously by the app, so poll until the deletion lands.
        int remaining = -1;
        long deadline = System.currentTimeMillis() + SHORT_WAIT;
        while (remaining != 0 && System.currentTimeMillis() < deadline) {
            assertTrue(store.awaitWrites(SHORT_WAIT));
            remaining = new ChatStore(InstrumentationRegistry.getTargetContext()).load("0").size();
        }
        assertEquals(0, remaining);
    }
}
