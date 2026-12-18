package com.tencent.mars.sample.api;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;
import com.tencent.mars.sample.wrapper.remote.NanoMarsTaskWrapper;

/**
 * Calls the server's hello family of interfaces (/mars/hello and /mars/hello2)
 * over either the short link or the long link.
 */
public class HelloTask extends NanoMarsTaskWrapper<Main.HelloRequest.Builder, Main.HelloResponse.Builder> {

    public static final String HOST = "marsopen.cn";

    public static final String PATH_HELLO = "/mars/hello";
    public static final String PATH_HELLO2 = "/mars/hello2";

    public interface Callback {
        /** Always delivered on the main thread. */
        void onResult(Result result);
    }

    public static class Result {
        public final boolean longLink;
        public final int errType;
        public final int errCode;
        public final int retCode;
        public final String errMsg;
        public final int dumpBytes;
        public final long costMs;

        Result(boolean longLink, int errType, int errCode, int retCode, String errMsg, int dumpBytes, long costMs) {
            this.longLink = longLink;
            this.errType = errType;
            this.errCode = errCode;
            this.retCode = retCode;
            this.errMsg = errMsg;
            this.dumpBytes = dumpBytes;
            this.costMs = costMs;
        }

        public boolean isSuccess() {
            return errType == 0 && errCode == 0 && retCode == 0;
        }
    }

    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private final boolean longLink;
    private final Callback callback;
    private volatile long startTime;

    public HelloTask(String path, int cmdId, boolean longLink, String user, String text, Callback callback) {
        super(Main.HelloRequest.newBuilder(), Main.HelloResponse.newBuilder());
        this.longLink = longLink;
        this.callback = callback;

        request.setUser(user);
        request.setText(text);

        setHttpRequest(HOST, path);
        setCmdID(cmdId);
        setShortChannelSupport(!longLink);
        setLongChannelSupport(longLink);
    }

    public void send() {
        startTime = SystemClock.elapsedRealtime();
        MarsServiceProxy.send(this);
    }

    public void cancel() {
        MarsServiceProxy.cancel(this);
    }

    @Override
    public void onPreEncode(Main.HelloRequest.Builder req) {
    }

    @Override
    public void onPostDecode(Main.HelloResponse.Builder resp) {
    }

    @Override
    public void onTaskEnd(int errType, int errCode) {
        final boolean decoded = errType == 0 && errCode == 0 && response.hasRetcode();
        final Result result = new Result(
                longLink,
                errType,
                errCode,
                decoded ? response.getRetcode() : -1,
                decoded && response.hasErrmsg() ? response.getErrmsg() : "",
                decoded ? response.getDumpContent().size() : 0,
                SystemClock.elapsedRealtime() - startTime);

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
