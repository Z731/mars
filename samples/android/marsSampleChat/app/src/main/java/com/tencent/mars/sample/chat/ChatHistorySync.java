package com.tencent.mars.sample.chat;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;

import com.tencent.mars.sample.SampleApplicaton;
import com.tencent.mars.sample.api.HelloTask;
import com.tencent.mars.sample.chat.proto.Chat;
import com.tencent.mars.sample.core.AuthManager;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;
import com.tencent.mars.sample.wrapper.remote.NanoMarsTaskWrapper;
import com.tencent.mars.xlog.Log;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Pulls chat records the server stored for every topic and merges the ones missing locally, e.g. after the
 * app was reinstalled. The cursor is the largest server message id already saved on this phone.
 */
public final class ChatHistorySync {

    private static final String TAG = "Mars.Sample.HistorySync";
    private static final int PAGE_SIZE = 100;

    private static final String PREFS = "chat_sync";
    private static final String KEY_CURSOR = "cursor";

    private static final AtomicBoolean RUNNING = new AtomicBoolean(false);

    private ChatHistorySync() {
    }

    private static SharedPreferences prefs() {
        return SampleApplicaton.getContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    /** Outcome of one sync run. */
    public static class Result {
        public boolean ok;
        /** Set when the run did not start or stopped early. */
        public String error;
        public int pages;
        public int pulled;
        public int inserted;
        public long costMs;
        public long cursorBefore;
        public long cursorAfter;
    }

    public interface Listener {
        /** Called on a background thread. */
        void onDone(Result result);
    }

    public static boolean isRunning() {
        return RUNNING.get();
    }

    public static long savedCursor() {
        return Math.max(prefs().getLong(KEY_CURSOR, 0), ChatDataCore.getInstance().getStore().maxServerId());
    }

    /** Starts a sync from the saved cursor unless one is already running or nobody is logged in. */
    public static void start() {
        start(false, null);
    }

    /**
     * @param full true pulls everything again from id 0; messages already saved are skipped, so it only
     *             fills gaps
     */
    public static void start(final boolean full, final Listener listener) {
        if (!AuthManager.isLoggedIn()) {
            finishEarly(listener, "未登录");
            return;
        }
        if (!RUNNING.compareAndSet(false, true)) {
            finishEarly(listener, "已有同步在进行");
            return;
        }

        new Thread(new Runnable() {
            @Override
            public void run() {
                Result result = new Result();
                result.cursorBefore = full ? 0 : savedCursor();
                result.cursorAfter = result.cursorBefore;
                try {
                    pull(result.cursorBefore, result, SystemClock.elapsedRealtime(), listener);
                } catch (RuntimeException e) {
                    Log.e(TAG, "sync failed: %s", e.toString());
                    result.error = e.toString();
                    finish(result, SystemClock.elapsedRealtime(), listener);
                }
            }
        }, "chat-history-sync").start();
    }

    private static void finishEarly(Listener listener, String error) {
        if (listener != null) {
            Result r = new Result();
            r.error = error;
            listener.onDone(r);
        }
    }

    private static void finish(Result result, long startTime, Listener listener) {
        result.costMs = SystemClock.elapsedRealtime() - startTime;
        result.ok = result.error == null;
        RUNNING.set(false);
        if (listener != null) {
            listener.onDone(result);
        }
    }

    private static void pull(final long afterId, final Result result, final long startTime, final Listener listener) {
        NanoMarsTaskWrapper<Chat.HistoryRequest.Builder, Chat.HistoryResponse.Builder> task =
                new NanoMarsTaskWrapper<Chat.HistoryRequest.Builder, Chat.HistoryResponse.Builder>(
                        Chat.HistoryRequest.newBuilder(), Chat.HistoryResponse.newBuilder()) {

                    @Override
                    public void onPreEncode(Chat.HistoryRequest.Builder req) {
                        req.setAccessToken(AuthManager.isLoggedIn() ? AuthManager.token() : "");
                        req.setTopic("");
                        req.setAfterId(afterId);
                        req.setLimit(PAGE_SIZE);
                    }

                    @Override
                    public void onPostDecode(Chat.HistoryResponse.Builder resp) {
                    }

                    @Override
                    public void onTaskEnd(int errType, int errCode) {
                        long next = afterId;
                        boolean more = false;

                        if (errType == 0 && errCode == 0 && response != null && response.getErrCode() == 0) {
                            result.pages++;
                            String me = AuthManager.userName();
                            ChatStore store = ChatDataCore.getInstance().getStore();
                            for (Chat.HistoryMessage m : response.getListList()) {
                                ChatMsgEntity entity = new ChatMsgEntity(m.getFrom(),
                                        ChatDataCore.formatTime(m.getTime()), m.getText(), !m.getFrom().equals(me));
                                entity.setServerId(m.getId());
                                result.pulled++;
                                try {
                                    // Merging here (not only in addReceived) tells us whether the message was new.
                                    if (store.mergeSyncedAsync(m.getTopic(), entity).get()) {
                                        result.inserted++;
                                    }
                                } catch (Exception e) {
                                    result.error = "保存失败: " + e;
                                    break;
                                }
                                ChatDataCore.getInstance().addReceived(m.getTopic(), entity);
                                next = Math.max(next, m.getId());
                            }
                            result.cursorAfter = Math.max(result.cursorAfter, next);
                            // Remembered separately so records the user cleared are not pulled again.
                            prefs().edit().putLong(KEY_CURSOR, Math.max(prefs().getLong(KEY_CURSOR, 0), next)).apply();
                            more = result.error == null && response.getHasMore() && next > afterId;
                        } else if (errType == 0 && errCode == 0 && response != null) {
                            result.error = "服务端拒绝：登录已失效（err_code=" + response.getErrCode() + "）";
                        } else {
                            Log.w(TAG, "history pull stopped: errType=%d, errCode=%d", errType, errCode);
                            result.error = "请求失败 errType=" + errType + ", errCode=" + errCode;
                        }

                        if (more) {
                            pull(next, result, startTime, listener);
                        } else {
                            finish(result, startTime, listener);
                        }
                    }
                };

        MarsServiceProxy.send(task.setHttpRequest(HelloTask.HOST, "/mars/history"));
    }
}
