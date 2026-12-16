package com.tencent.mars.stn;

import com.tencent.mars.app.Context;

import java.io.ByteArrayOutputStream;

public final class StnManager {
    private long nativeHandle;
    private long callbackHandle;

    public interface CallBack {
        boolean makesureAuthed(String host, String userId);
        void trafficData(int send, int recv);
        String[] onNewDns(String host, boolean longLinkHost);
        void onPush(String channelId, int cmdId, int taskId, byte[] data, byte[] extend);
        boolean req2Buf(int taskId, Object userContext, String userId, ByteArrayOutputStream reqBuffer,
                        int[] errCode, int channelSelect, String host, int clientSequenceId);
        int buf2Resp(int taskId, Object userContext, String userId, byte[] respBuffer, int[] errCode,
                     int[] flags, int channelSelect, int[] serverSequenceId);
        int onTaskEnd(int taskId, Object userContext, int errType, int errCode, StnLogic.CgiProfile profile);
        void reportConnectStatus(int status, int longLinkStatus);
        void onLongLinkNetworkError(ErrCmdType errType, int errCode, String ip, int port);
        void onShortLinkNetworkError(ErrCmdType errType, int errCode, String ip, String host, int port);
        void onLongLinkStatusChange(int status);
        int getLongLinkIdentifyCheckBuffer(String channelId, ByteArrayOutputStream request,
                                           ByteArrayOutputStream hash, int[] cmdId);
        boolean onLongLinkIdentifyResponse(String channelId, byte[] response, byte[] hash);
        void requestSync();
        String[] requestNetCheckShortLinkHosts();
        void reportTaskProfile(String profile);
    }

    public StnManager(Context context) {
        OnJniCreateStnManagerFromContext(context);
    }

    public void setCallback(CallBack callback) {
        OnJniSetCallback(callback);
    }

    private native void OnJniCreateStnManagerFromHandle(long handle);
    private native void OnJniCreateStnManagerFromContext(Object context);
    private native void OnJniDestroyStnManager();
    private native void OnJniSetCallback(Object callback);
    private native void OnJniSetLonglinkSvrAddr(String host, int[] ports, String debugIp);
    private native void OnJniSetShortlinkSvrAddr(int port, String debugIp);
    private native void OnJniSetDebugIP(String host, String debugIp);
    private native void OnJniStartTask(StnLogic.Task task);
    private native void OnJniStopTask(int taskId);
    private native boolean OnJniHasTask(int taskId);
    private native void OnJniRedoTask();
    private native void OnJniTouchTasks();
    private native void OnJniClearTask();
    private native void OnJniReset();
    private native void OnJniResetAndInitEncoderVersion(int encoderVersion, String encoderName);
    private native void OnJniSetBackupIPs(String host, String[] ips);
    private native void OnJniMakesureLongLinkConnected();
    private native void OnJniSetSignallingStrategy(long period, long keepTime);
    private native void OnJniKeepSignalling();
    private native void OnJniStopSignalling();
    private native int OnJniGenTaskID();
    private native int OnJniGenSequenceId();
}
