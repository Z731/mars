package com.tencent.mars.stn;

import java.io.ByteArrayOutputStream;

public final class Mars2StnManagerCallBack implements StnManager.CallBack {
    private StnLogic.ICallBack callback() {
        StnLogic.ICallBack callback = StnLogic.getCallBack();
        if (callback == null) {
            throw new IllegalStateException("StnLogic callback must be set before Mars is initialized");
        }
        return callback;
    }

    @Override
    public boolean makesureAuthed(String host, String userId) {
        return callback().makesureAuthed(host);
    }

    @Override
    public void trafficData(int send, int recv) {
        callback().trafficData(send, recv);
    }

    @Override
    public String[] onNewDns(String host, boolean longLinkHost) {
        return callback().onNewDns(host);
    }

    @Override
    public void onPush(String channelId, int cmdId, int taskId, byte[] data, byte[] extend) {
        callback().onPush(cmdId, taskId, data);
    }

    @Override
    public boolean req2Buf(int taskId, Object userContext, String userId, ByteArrayOutputStream reqBuffer,
                           int[] errCode, int channelSelect, String host, int clientSequenceId) {
        StnLogic.ICallBack callback = callback();
        if (callback instanceof StnLogic.ISequenceCallBack) {
            return ((StnLogic.ISequenceCallBack) callback).req2Buf(
                    taskId, userContext, reqBuffer, errCode, channelSelect, host, clientSequenceId);
        }
        return callback.req2Buf(taskId, userContext, reqBuffer, errCode, channelSelect, host);
    }

    @Override
    public int buf2Resp(int taskId, Object userContext, String userId, byte[] respBuffer, int[] errCode,
                        int[] flags, int channelSelect, int[] serverSequenceId) {
        StnLogic.ICallBack callback = callback();
        int result;
        if (callback instanceof StnLogic.ISequenceCallBack) {
            result = ((StnLogic.ISequenceCallBack) callback).buf2Resp(
                    taskId, userContext, respBuffer, errCode, channelSelect, serverSequenceId);
        } else {
            result = callback.buf2Resp(taskId, userContext, respBuffer, errCode, channelSelect);
        }
        if (flags != null && flags.length > 0) {
            flags[0] = 0;
        }
        return result;
    }

    @Override
    public int onTaskEnd(int taskId, Object userContext, int errType, int errCode, StnLogic.CgiProfile profile) {
        return callback().onTaskEnd(taskId, userContext, errType, errCode, profile);
    }

    @Override
    public void reportConnectStatus(int status, int longLinkStatus) {
        callback().reportConnectInfo(status, longLinkStatus);
    }

    @Override
    public void onLongLinkNetworkError(ErrCmdType errType, int errCode, String ip, int port) {
    }

    @Override
    public void onShortLinkNetworkError(ErrCmdType errType, int errCode, String ip, String host, int port) {
    }

    @Override
    public void onLongLinkStatusChange(int status) {
    }

    @Override
    public int getLongLinkIdentifyCheckBuffer(String channelId, ByteArrayOutputStream request,
                                              ByteArrayOutputStream hash, int[] cmdId) {
        return callback().getLongLinkIdentifyCheckBuffer(request, hash, cmdId);
    }

    @Override
    public boolean onLongLinkIdentifyResponse(String channelId, byte[] response, byte[] hash) {
        return callback().onLongLinkIdentifyResp(response, hash);
    }

    @Override
    public void requestSync() {
        callback().requestDoSync();
    }

    @Override
    public String[] requestNetCheckShortLinkHosts() {
        return callback().requestNetCheckShortLinkHosts();
    }

    @Override
    public void reportTaskProfile(String profile) {
        callback().reportTaskProfile(profile);
    }
}
