package com.tencent.mars.sample.chat;

import android.content.Context;
import android.content.SharedPreferences;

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

    /** Starts a sync unless one is already running or nobody is logged in. */
    public static void start() {
        if (!AuthManager.isLoggedIn() || !RUNNING.compareAndSet(false, true)) {
            return;
        }

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    pull(Math.max(prefs().getLong(KEY_CURSOR, 0), ChatDataCore.getInstance().getStore().maxServerId()));
                } catch (RuntimeException e) {
                    Log.e(TAG, "sync failed: %s", e.toString());
                    RUNNING.set(false);
                }
            }
        }, "chat-history-sync").start();
    }

    private static void pull(final long afterId) {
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
                            String me = AuthManager.userName();
                            for (Chat.HistoryMessage m : response.getListList()) {
                                ChatMsgEntity entity = new ChatMsgEntity(m.getFrom(),
                                        ChatDataCore.formatTime(m.getTime()), m.getText(), !m.getFrom().equals(me));
                                entity.setServerId(m.getId());
                                ChatDataCore.getInstance().addReceived(m.getTopic(), entity);
                                next = Math.max(next, m.getId());
                            }
                            // Remembered separately so records the user cleared are not pulled again.
                            prefs().edit().putLong(KEY_CURSOR, next).apply();
                            more = response.getHasMore() && next > afterId;
                        } else {
                            Log.w(TAG, "history pull stopped: errType=%d, errCode=%d", errType, errCode);
                        }

                        if (more) {
                            pull(next);
                        } else {
                            RUNNING.set(false);
                        }
                    }
                };

        MarsServiceProxy.send(task.setHttpRequest(HelloTask.HOST, "/mars/history"));
    }
}
