/*
* Tencent is pleased to support the open source community by making Mars available.
* Copyright (C) 2016 THL A29 Limited, a Tencent company. All rights reserved.
*
* Licensed under the MIT License (the "License"); you may not use this file except in 
* compliance with the License. You may obtain a copy of the License at
* http://opensource.org/licenses/MIT
*
* Unless required by applicable law or agreed to in writing, software distributed under the License is
* distributed on an "AS IS" basis, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
* either express or implied. See the License for the specific language governing permissions and
* limitations under the License.
*/

/**
 * Created by zhouzhijie on 16/12/22.
 */

package com.tencent.mars.sample.chat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;

import com.tencent.mars.sample.SampleApplicaton;
import com.tencent.mars.sample.utils.Constants;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Observable;
import java.util.concurrent.ConcurrentHashMap;

public class ChatDataCore extends Observable {

    public static String TAG = ChatActivity.class.getSimpleName();

    private static ChatDataCore inst = new ChatDataCore();

    private BroadcastReceiver receiver = new RecvMessageReceiver();
    private ConcurrentHashMap<String, List<ChatMsgEntity>> dataArrays = new ConcurrentHashMap<>();
    private final ChatStore store = new ChatStore(SampleApplicaton.getContext());
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public static ChatDataCore getInstance() {
        return inst;
    }

    public ChatDataCore() {
        store.setChangeListener(new Runnable() {
            @Override
            public void run() {
                ChatBackup.schedule();
            }
        });
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(Constants.PUSHACTION);
        SampleApplicaton.getContext().registerReceiver(receiver, intentFilter);
    }

    @Override
    public void finalize() {
        SampleApplicaton.getContext().unregisterReceiver(receiver);
    }

    public List<ChatMsgEntity> getTopicDatas(String topic) {
        synchronized (this) {
            if (!dataArrays.containsKey(topic)) {
                dataArrays.put(topic, new ArrayList<ChatMsgEntity>(store.load(topic)));
            }
        }

        return dataArrays.get(topic);
    }

    /** Drops the cached lists so topics are read from the database again, e.g. after a restore. */
    public void reloadFromStore() {
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                synchronized (ChatDataCore.this) {
                    for (java.util.Map.Entry<String, List<ChatMsgEntity>> e : dataArrays.entrySet()) {
                        List<ChatMsgEntity> list = e.getValue();
                        list.clear();
                        list.addAll(store.load(e.getKey()));
                    }
                }
                notifyDataChanged();
            }
        });
    }

    public ChatStore getStore() {
        return store;
    }

    /** 消息的送达状态变化后调用，把新状态写入本地存储并刷新界面。 */
    public void saveStatus(ChatMsgEntity entity) {
        store.updateStatusAsync(entity);
        notifyDataChanged();
    }

    /** 清空某个话题的聊天记录，内存与本地存储一起清。 */
    public void clearTopic(String topic) {
        getTopicDatas(topic).clear();
        store.clearTopicAsync(topic);
        notifyDataChanged();
    }

    public void notifyDataChanged() {
        setChanged();
        notifyObservers();
    }

    public void addData(String topic, ChatMsgEntity entity) {
        getTopicDatas(topic).add(entity);
        store.insertAsync(topic, entity);
        setChanged();
        notifyObservers();
    }

    /**
     * 发送消息时，获取当前事件.
     *
     * @return 当前时间
     */
    public static String getDate() {
        return formatTime(System.currentTimeMillis());
    }

    public static String formatTime(long millis) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        return format.format(new Date(millis));
    }

    /**
     * Adds a message that came from the server, either pushed or pulled by the history sync.
     * A message that is already in the list or database (same server id) is ignored.
     */
    public void addReceived(final String topic, final ChatMsgEntity entity) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            mainHandler.post(new Runnable() {
                @Override
                public void run() {
                    addReceived(topic, entity);
                }
            });
            return;
        }

        if (entity.getServerId() > 0) {
            store.mergeSyncedAsync(topic, entity);
            List<ChatMsgEntity> loaded = dataArrays.get(topic);
            if (loaded != null) {
                for (ChatMsgEntity e : loaded) {
                    if (e.getServerId() == entity.getServerId()) {
                        return;
                    }
                    // A record from before server ids existed: the database adopts the id, so do not show it twice.
                    if (e.getServerId() == 0 && e.getMessage().equals(entity.getMessage())
                            && String.valueOf(e.getName()).equals(entity.getName())) {
                        e.setServerId(entity.getServerId());
                        return;
                    }
                }
                loaded.add(entity);
                notifyDataChanged();
            }
            return;
        }

        getTopicDatas(topic).add(entity);
        store.insertAsync(topic, entity);
        notifyDataChanged();
    }

    private class RecvMessageReceiver extends BroadcastReceiver {

        @Override
        public void onReceive(Context context, Intent intent) {

            if (intent != null && intent.getAction().equals(Constants.PUSHACTION)) {

                String topic = intent.getStringExtra("msgtopic");
                String from = intent.getStringExtra("msgfrom");
                String text = intent.getStringExtra("msgcontent");
                long msgId = intent.getLongExtra("msgid", 0);
                long time = intent.getLongExtra("msgtime", 0);

                ChatMsgEntity entity = new ChatMsgEntity();
                entity.setName(from);
                entity.setDate(time > 0 ? formatTime(time) : getDate());
                entity.setMessage(text);
                entity.setMsgType(true);
                entity.setServerId(msgId);
                addReceived(topic, entity);
            }

        }
    }
}
