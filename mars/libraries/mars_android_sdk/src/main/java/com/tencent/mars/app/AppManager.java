package com.tencent.mars.app;

public final class AppManager {
    private long nativeHandle;
    private long callbackHandle;

    public interface CallBack {
        String getAppFilePath();
        AppLogic.AccountInfo getAccountInfo();
        int getClientVersion();
        AppLogic.DeviceInfo getDeviceType();
    }

    public AppManager(Context context) {
        OnJniCreateAppManagerFromContext(context);
    }

    public void setCallback(CallBack callback) {
        OnJniSetCallback(callback);
    }

    private native void OnJniCreateAppManagerFromHandle(long handle);
    private native void OnJniCreateAppManagerFromContext(Object context);
    private native void OnJniDestroyAppManager();
    private native void OnJniSetCallback(Object callback);
    private native void OnJniSetConfigBooleanValue(String key, boolean value);
    private native void OnJniSetConfigIntValue(String key, int value);
    private native void OnJniSetConfigStringValue(String key, String value);
}
