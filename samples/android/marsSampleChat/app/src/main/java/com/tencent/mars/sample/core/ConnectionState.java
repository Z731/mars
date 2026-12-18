package com.tencent.mars.sample.core;

/**
 * Process-wide snapshot of the connection and push state reported by the Mars service.
 */
public class ConnectionState {

    // Mirrors the ConnectStatus values reported by Mars.
    public static final int STATUS_UNKNOWN = -1;

    private static final ConnectionState INSTANCE = new ConnectionState();

    public static ConnectionState get() {
        return INSTANCE;
    }

    private volatile int networkStatus = STATUS_UNKNOWN;
    private volatile int longLinkStatus = STATUS_UNKNOWN;
    private volatile long statusTime;
    private volatile int statusChanges;

    private volatile int pushCount;
    private volatile String lastPushFrom;
    private volatile String lastPushTopic;
    private volatile String lastPushContent;
    private volatile long lastPushTime;

    public void onConnectStatus(int status, int longLink) {
        networkStatus = status;
        longLinkStatus = longLink;
        statusTime = System.currentTimeMillis();
        statusChanges++;
    }

    public synchronized void onPush(String from, String topic, String content) {
        pushCount++;
        lastPushFrom = from;
        lastPushTopic = topic;
        lastPushContent = content;
        lastPushTime = System.currentTimeMillis();
    }

    public static String statusName(int status) {
        switch (status) {
            case 0:
                return "网络不可用";
            case 1:
                return "网关异常";
            case 2:
                return "服务器异常";
            case 3:
                return "连接中";
            case 4:
                return "已连接";
            case 5:
                return "服务器关闭";
            default:
                return "未知（尚无状态上报）";
        }
    }

    public int getNetworkStatus() {
        return networkStatus;
    }

    public int getLongLinkStatus() {
        return longLinkStatus;
    }

    public long getStatusTime() {
        return statusTime;
    }

    public int getStatusChanges() {
        return statusChanges;
    }

    public int getPushCount() {
        return pushCount;
    }

    public synchronized String getLastPushFrom() {
        return lastPushFrom;
    }

    public synchronized String getLastPushTopic() {
        return lastPushTopic;
    }

    public synchronized String getLastPushContent() {
        return lastPushContent;
    }

    public long getLastPushTime() {
        return lastPushTime;
    }
}
