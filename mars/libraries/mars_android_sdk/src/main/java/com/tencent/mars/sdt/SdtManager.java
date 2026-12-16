package com.tencent.mars.sdt;

import com.tencent.mars.app.Context;

public final class SdtManager {
    private long nativeHandle;
    private long callbackHandle;

    public interface CallBack {
        void reportSignalDetectResults(String result);
    }

    public SdtManager(Context context) {
        OnJniCreateSdtManagerFromContext(context);
    }

    public void setCallback(CallBack callback) {
        OnJniSetCallback(callback);
    }

    private native void OnJniCreateSdtManagerFromHandle(long handle);
    private native void OnJniCreateSdtManagerFromContext(Object context);
    private native void OnJniDestroySdtManager();
    private native void OnJniSetCallback(Object callback);
    private native java.util.ArrayList<String> OnJniGetLoadLibraries();
    private native void OnJniSetHttpNetCheckCGI(String cgi);
}
