package com.tencent.mars.sample.api;

import android.os.Handler;
import android.os.Looper;

import com.tencent.mars.sample.chat.proto.Topic;
import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;
import com.tencent.mars.sample.wrapper.remote.NanoMarsTaskWrapper;

/**
 * Joins or leaves a topic for the current long-link connection. The subscription belongs to the
 * connection, so these requests only exist on the long link.
 */
public class TopicSubscribeTask extends NanoMarsTaskWrapper<Topic.TopicRequest.Builder, Topic.TopicResponse.Builder> {

    public static final String PATH_JOIN = "/mars/jointopic";
    public static final String PATH_LEAVE = "/mars/lefttopic";

    public interface Callback {
        /** Always delivered on the main thread. */
        void onResult(Result result);
    }

    public static class Result {
        public final boolean join;
        public final int errType;
        public final int errCode;
        public final int topicCode;
        public final String message;

        Result(boolean join, int errType, int errCode, int topicCode, String message) {
            this.join = join;
            this.errType = errType;
            this.errCode = errCode;
            this.topicCode = topicCode;
            this.message = message;
        }

        public boolean isSuccess() {
            return errType == 0 && errCode == 0 && topicCode == Topic.TopicResponse.Error.ERR_OK_VALUE;
        }

        public boolean isAuthError() {
            return errType == 0 && errCode == 0 && topicCode == Topic.TopicResponse.Error.ERR_AUTH_VALUE;
        }
    }

    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private final boolean join;
    private final Callback callback;

    public TopicSubscribeTask(String topic, boolean join, String accessToken, Callback callback) {
        super(Topic.TopicRequest.newBuilder(), Topic.TopicResponse.newBuilder());
        this.join = join;
        this.callback = callback;

        request.setTopic(topic);
        if (accessToken != null) {
            request.setAccessToken(accessToken);
        }

        setHttpRequest(HelloTask.HOST, join ? PATH_JOIN : PATH_LEAVE);
        setCmdID(join ? Main.CmdID.CMD_ID_JOINTOPIC_VALUE : Main.CmdID.CMD_ID_LEFTTOPIC_VALUE);
        setShortChannelSupport(false);
        setLongChannelSupport(true);
    }

    public void send() {
        MarsServiceProxy.send(this);
    }

    @Override
    public void onPreEncode(Topic.TopicRequest.Builder req) {
    }

    @Override
    public void onPostDecode(Topic.TopicResponse.Builder resp) {
    }

    @Override
    public void onTaskEnd(int errType, int errCode) {
        final boolean decoded = errType == 0 && errCode == 0 && response.hasErrCode();
        final Result result = new Result(
                join, errType, errCode,
                decoded ? response.getErrCode() : -1,
                decoded ? response.getErrMsg() : "");

        if (callback != null) {
            MAIN.post(new Runnable() {
                @Override
                public void run() {
                    callback.onResult(result);
                }
            });
        }
    }
}
