package com.tencent.mars.app;

public final class Context {
    private long nativeHandle;

    public Context(String contextId) {
        OnJniCreateContext(contextId);
    }

    public void addManager(String name, Object manager) {
        OnJniAddManager(name, manager);
    }

    private native void OnJniCreateContext(String contextId);
    private native void OnJniDestroyContext();
    private native void OnJniCreateContextFromHandle(long handle);
    private native int OnJniInit();
    private native int OnJniUnInit();
    private native void OnJniAddManager(String name, Object manager);
    private native long OnJniGetManager(String name);
    private native void OnJniRemoveManager(String name, Object manager);
}
