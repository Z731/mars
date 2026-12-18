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

package com.tencent.mars.sample.chat;

import android.os.Handler;
import android.os.Looper;

import com.tencent.mars.sample.SampleApplicaton;
import com.tencent.mars.sample.chat.proto.Chat;
import com.tencent.mars.sample.core.AuthManager;
import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.wrapper.TaskProperty;
import com.tencent.mars.sample.wrapper.remote.NanoMarsTaskWrapper;

/**
 * Text messaging task
 * <p/>
 * Created by zhaoyuan on 16/2/29.
 */
@TaskProperty(
        host = "marsopen.cn",
        path = "/mars/sendmessage",
        cmdID = Main.CmdID.CMD_ID_SEND_MESSAGE_VALUE,
        longChannelSupport = true,
        shortChannelSupport = false
)
public class TextMessageTask extends NanoMarsTaskWrapper<Chat.SendMessageRequest.Builder, Chat.SendMessageResponse.Builder> {

    private Runnable callback = null;

    private Runnable onOK = null;
    private Runnable onError = null;
    private Runnable onAuthError = null;

    private volatile long msgId;
    private volatile long msgTime;

    private Handler uiHandler = new Handler(Looper.getMainLooper());

    public TextMessageTask(String topicName, String text) {
        super(Chat.SendMessageRequest.newBuilder(), Chat.SendMessageResponse.newBuilder());

        // TODO: Better not holding vm

        // The server rejects messages without a valid login token (ERR_AUTH).
        request.setAccessToken(AuthManager.isLoggedIn() ? AuthManager.token() : "");
        request.setFrom(SampleApplicaton.accountInfo.userName);
        request.setTo("all");
        request.setText(text);
        request.setTopic(topicName);

    }

    @Override
    public void onPreEncode(Chat.SendMessageRequest.Builder request) {
        // TODO: Not thread-safe here
    }

    @Override
    public void onPostDecode(Chat.SendMessageResponse.Builder response) {
        if (response.getErrCode() == Chat.SendMessageResponse.Error.ERR_OK_VALUE) {
            msgId = response.getMsgId();
            msgTime = response.getTime();
            callback = onOK;

        } else if (response.getErrCode() == Chat.SendMessageResponse.Error.ERR_AUTH_VALUE && onAuthError != null) {
            callback = onAuthError;

        } else {
            callback = onError;
        }
    }

    @Override
    public void onTaskEnd(int errType, int errCode) {
        if (callback == null) {
            callback = onError;
        }

        uiHandler.post(callback);
    }

    /** Server-side id of the stored message, valid inside the onOK callback. */
    public long getMsgId() {
        return msgId;
    }

    public TextMessageTask onOK(Runnable onOK) {
        this.onOK = onOK;
        return this;
    }

    /** Called instead of onError when the server says the login token is missing or no longer valid. */
    public TextMessageTask onAuthError(Runnable onAuthError) {
        this.onAuthError = onAuthError;
        return this;
    }

    public TextMessageTask onError(Runnable onError) {
        this.onError = onError;
        return this;
    }
}
