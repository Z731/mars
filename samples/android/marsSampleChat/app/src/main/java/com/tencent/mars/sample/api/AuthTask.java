package com.tencent.mars.sample.api;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

import com.tencent.mars.sample.chat.proto.Auth;
import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;
import com.tencent.mars.sample.wrapper.remote.NanoMarsTaskWrapper;

/**
 * Calls /mars/auth over either the short link or the long link.
 */
public class AuthTask extends NanoMarsTaskWrapper<Auth.AuthRequest.Builder, Auth.AuthResponse.Builder> {

    public static final String PATH = "/mars/auth";

    public interface Callback {
        /** Always delivered on the main thread. */
        void onResult(Result result);
    }

    public static class Result {
        public final boolean longLink;
        public final int errType;
        public final int errCode;
        public final int authCode;
        public final String message;
        public final String token;
        public final boolean registered;
        public final long costMs;

        Result(boolean longLink, int errType, int errCode, int authCode, String message, String token,
               boolean registered, long costMs) {
            this.longLink = longLink;
            this.errType = errType;
            this.errCode = errCode;
            this.authCode = authCode;
            this.message = message;
            this.token = token;
            this.registered = registered;
            this.costMs = costMs;
        }

        public boolean networkOk() {
            return errType == 0 && errCode == 0;
        }

        public boolean isSuccess() {
            return networkOk() && authCode == Auth.AuthResponse.Error.ERR_OK_VALUE && token != null;
        }
    }

    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private final boolean longLink;
    private final Callback callback;
    private volatile long startTime;

    public AuthTask(String user, String password, boolean longLink, Callback callback) {
        super(Auth.AuthRequest.newBuilder(), Auth.AuthResponse.newBuilder());
        this.longLink = longLink;
        this.callback = callback;

        request.setUser(user);
        request.setPassword(password);

        setHttpRequest(HelloTask.HOST, PATH);
        setCmdID(Main.CmdID.CMD_ID_AUTH_VALUE);
        setShortChannelSupport(!longLink);
        setLongChannelSupport(longLink);
    }

    public void send() {
        startTime = SystemClock.elapsedRealtime();
        MarsServiceProxy.send(this);
    }

    @Override
    public void onPreEncode(Auth.AuthRequest.Builder req) {
    }

    @Override
    public void onPostDecode(Auth.AuthResponse.Builder resp) {
    }

    @Override
    public void onTaskEnd(int errType, int errCode) {
        final boolean decoded = errType == 0 && errCode == 0 && response.hasErrCode();
        final Result result = new Result(
                longLink, errType, errCode,
                decoded ? response.getErrCode() : -1,
                decoded ? response.getErrMsg() : "",
                decoded && response.hasAccessToken() ? response.getAccessToken() : null,
                decoded && response.getRegistered(),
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
