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

package com.tencent.mars.sample;

import android.Manifest;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.tencent.mars.sample.api.BigPacketActivity;
import com.tencent.mars.sample.api.ConnectionActivity;
import com.tencent.mars.sample.api.HelloActivity;
import com.tencent.mars.sample.api.HistoryActivity;
import com.tencent.mars.sample.api.LoginActivity;
import com.tencent.mars.sample.api.SubscriptionActivity;
import com.tencent.mars.sample.chat.ChatActivity;
import com.tencent.mars.sample.chat.ChatBackup;
import com.tencent.mars.sample.chat.ChatHistorySync;
import com.tencent.mars.sample.core.AuthManager;
import com.tencent.mars.sample.core.MainService;
import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.statistic.ReportDisplayActivity;
import com.tencent.mars.sample.utils.Constants;
import com.tencent.mars.sample.utils.print.BaseConstants;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;
import com.tencent.mars.sample.wrapper.remote.NanoMarsTaskWrapper;
import com.tencent.mars.stn.StnLogic;
import com.tencent.mars.xlog.Log;

import java.util.LinkedList;
import java.util.List;

import utils.bindsimple.BindSimple;
import utils.bindsimple.BindView;

public class ConversationActivity extends AppCompatActivity {

    private static final String TAG = "Mars.Sample.ConversationActivity";

    private static final String CONVERSATION_HOST = "marsopen.cn"; // using preset ports

    private static MainService sMainService;

    // MainService owns a never-ending receiver thread, so it must not be created per Activity.
    private static synchronized MainService getMainService() {
        if (sMainService == null) {
            sMainService = new MainService();
        }
        return sMainService;
    }

    private int conversationFilterType = Main.ConversationListRequest.FilterType.DEFAULT_VALUE;

    private static final int HTTP_NO_CONTENT = 204;

    private static final int ERR_AUTH = -2;

    private static final String[] FILTER_NAMES = {
            "默认 DEFAULT", "全部 ALL", "附近 NEAR_BY", "好友 FRIENDS", "热门 HOT"
    };

    @BindView(R.id.conversation_list)
    RecyclerView conversationListView;

    @BindView(R.id.swipe_refresh)
    SwipeRefreshLayout swipeRefreshLayout;

    @BindView(R.id.main_page_load)
    ProgressBar progressBar;

    @BindView(R.id.toolbar)
    Toolbar mainToolbar;

    @BindView(R.id.main_page_refreshtext)
    TextView textView;

    @BindView(R.id.conversation_info)
    TextView conversationInfo;

    private ConversationListAdapter conversationListAdapter;

    // The topic list is only requested once the user is logged in; a new login reloads it.
    private boolean topicsLoaded = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        checkPermission();

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conversation);

        BindSimple.bind(this);

        setSupportActionBar(mainToolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);  //是否显示显示返回箭头
        getSupportActionBar().setDisplayShowTitleEnabled(false); //是否显示标题


        conversationListAdapter = new ConversationListAdapter();
        conversationListAdapter.setOnItemClickListener(new ConversationListAdapter.OnItemClickListener() {

            @Override
            public void onItemClick(Conversation conversation, int pos) {
                Intent intent = new Intent(ConversationActivity.this, ChatActivity.class);
                intent.putExtra("conversation_id", conversation.getTopic());
                intent.putExtra("notice", conversation.getNotice());
                startActivity(intent);
            }
        });

        conversationListView.setLayoutManager(new LinearLayoutManager(this));
        conversationListView.setAdapter(conversationListAdapter);
        conversationListView.setItemAnimator(new DefaultItemAnimator());

        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {

            @Override
            public void onRefresh() {
                updateConversationTopics();
            }
        });

        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateConversationTopics();
            }
        });

        final MainService mainService = getMainService();
        MarsServiceProxy.setOnPushMessageListener(BaseConstants.CGIHISTORY_CMDID, mainService);
        MarsServiceProxy.setOnPushMessageListener(BaseConstants.CONNSTATUS_CMDID, mainService);
        MarsServiceProxy.setOnPushMessageListener(BaseConstants.FLOW_CMDID, mainService);
        MarsServiceProxy.setOnPushMessageListener(BaseConstants.PUSHMSG_CMDID, mainService);
        MarsServiceProxy.setOnPushMessageListener(BaseConstants.SDTRESULT_CMDID, mainService);

        TextView tv = new TextView(this);
        tv.setText(
                "\n   请注意：\n\n"
                        + "   1. 必须先登录才能使用，登录令牌失效时需要重新登录\n\n"
                        + "   2. 消息会保存在本机和服务器，卸载 App 后登录可找回\n\n"
                        + "   3. 服务器仅将消息推送给与其保持长连接的客户端\n\n"
                        + "      * 当前长连接不可用时您将无法收到消息推送\n\n"
                        + "      * Mars Sample未运行时也将无法收到消息推送\n\n"
                        + "   4. 消息使用服务器处理时间排序，并非消息本身的时序"
        );
        new AlertDialog.Builder(this)
                .setTitle("Mars Sample是一个快速聊天工具")
                .setIcon(android.R.drawable.ic_dialog_info).setView(tv).setPositiveButton("确定", null).create().show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        MarsServiceProxy.inst.setForeground(false);
    }

    @Override
    protected void onResume() {
        super.onResume();
        MarsServiceProxy.inst.setForeground(true);

        // Bring back the records saved outside the app before anything else touches them.
        ChatBackup.restoreAndArm(null);

        if (!AuthManager.isLoggedIn()) {
            requireLogin();
        } else if (!topicsLoaded) {
            topicsLoaded = true;
            updateConversationTopics();
            ChatBackup.restoreAndArm(new Runnable() {
                @Override
                public void run() {
                    ChatHistorySync.start();
                }
            });
        }
    }

    /** Everything in the app needs a login, so send the user to the login page first. */
    private void requireLogin() {
        topicsLoaded = false;
        conversationListAdapter.list.clear();
        conversationListAdapter.notifyDataSetChanged();
        conversationInfo.setText("请先登录");
        startActivity(new Intent(this, LoginActivity.class).putExtra(LoginActivity.EXTRA_REQUIRED, true));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.conversation, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            startActivity(new Intent(this, ReportDisplayActivity.class));
            return true;
        }

        if (id == R.id.action_filter) {
            showFilterDialog();
            return true;
        }

        if (id == R.id.action_hello) {
            startActivity(new Intent(this, HelloActivity.class));
            return true;
        }

        if (id == R.id.action_bigpacket) {
            startActivity(new Intent(this, BigPacketActivity.class));
            return true;
        }

        if (id == R.id.action_connection) {
            startActivity(new Intent(this, ConnectionActivity.class));
            return true;
        }

        if (id == R.id.action_login) {
            startActivity(new Intent(this, LoginActivity.class));
            return true;
        }

        if (id == R.id.action_subscription) {
            startActivity(new Intent(this, SubscriptionActivity.class));
            return true;
        }

        if (id == R.id.action_history) {
            startActivity(new Intent(this, HistoryActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showFilterDialog() {
        new AlertDialog.Builder(this)
                .setTitle("话题筛选")
                .setSingleChoiceItems(FILTER_NAMES, conversationFilterType, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                        conversationFilterType = which;
                        updateConversationTopics();
                    }
                })
                .show();
    }

    private NanoMarsTaskWrapper<Main.ConversationListRequest.Builder, Main.ConversationListResponse.Builder> taskGetConvList = null;

    /**
     * pull conversation list from server.
     */
    private void updateConversationTopics() {
        if (taskGetConvList != null) {
            MarsServiceProxy.cancel(taskGetConvList);
        }

        textView.setVisibility(View.INVISIBLE);
        progressBar.setVisibility(View.VISIBLE);

        swipeRefreshLayout.setRefreshing(true);

        final long startTime = SystemClock.elapsedRealtime();
        final String filterName = FILTER_NAMES[conversationFilterType];
        conversationInfo.setText("筛选：" + filterName + " · 加载中…");

        taskGetConvList = new NanoMarsTaskWrapper<Main.ConversationListRequest.Builder, Main.ConversationListResponse.Builder>(
                Main.ConversationListRequest.newBuilder(),
                Main.ConversationListResponse.newBuilder()
        ) {

            private List<Conversation> dataList = new LinkedList<>();

            @Override
            public void onPreEncode(Main.ConversationListRequest.Builder req) {
                req.setType(conversationFilterType);
                req.setAccessToken(AuthManager.isLoggedIn() ? AuthManager.token() : "");
            }

            @Override
            public void onPostDecode(Main.ConversationListResponse.Builder response) {

            }

            @Override
            public void onTaskEnd(final int errType, final int errCode) {
                runOnUiThread(new Runnable() {

                    @Override
                    public void run() {
                        // The server answers HTTP 204 when it has no topics for the requested filter.
                        final boolean requestOk = (errType == 0 && errCode == 0)
                                || (errType == StnLogic.ectHttp && errCode == HTTP_NO_CONTENT);
                        final long cost = SystemClock.elapsedRealtime() - startTime;

                        if (response != null && response.hasErrCode() && response.getErrCode() == ERR_AUTH) {
                            // The server no longer knows our token (e.g. it restarted): log in again.
                            progressBar.setVisibility(View.INVISIBLE);
                            swipeRefreshLayout.setRefreshing(false);
                            AuthManager.logout();
                            requireLogin();
                            return;
                        }

                        if (response != null) {
                            for (Main.Conversation conv : response.getListList()) {
                                dataList.add(new Conversation(conv.getName(), conv.getTopic(), conv.getNotice()));
                            }
                        }

                        progressBar.setVisibility(View.INVISIBLE);
                        swipeRefreshLayout.setRefreshing(false);

                        if (!dataList.isEmpty()) {
                            conversationListAdapter.list.clear();
                            conversationListAdapter.list.addAll(dataList);
                            conversationListAdapter.notifyDataSetChanged();
                            conversationInfo.setText("筛选：" + filterName + " · " + dataList.size()
                                    + " 个话题 · 耗时 " + cost + " ms");

                        } else {
                            Log.i(TAG, "getconvlist: empty response list");

                            if (requestOk) {
                                // The server answered but has no topics for this filter.
                                conversationListAdapter.list.clear();
                                conversationListAdapter.notifyDataSetChanged();
                                conversationInfo.setText("筛选：" + filterName + " · 该筛选下暂无话题 · 耗时 "
                                        + cost + " ms");
                            } else {
                                textView.setVisibility(View.VISIBLE);
                                conversationInfo.setText("筛选：" + filterName + " · 请求失败 errType=" + errType
                                        + ", errCode=" + errCode + " · 耗时 " + cost + " ms");
                            }
                        }
                    }
                });
            }

        };

        MarsServiceProxy.send(taskGetConvList.setHttpRequest(CONVERSATION_HOST, "/mars/getconvlist"));
    }

    private void checkPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
                || ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)) {
                //

            } else {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                Manifest.permission.READ_EXTERNAL_STORAGE},
                        Constants.STORAGE_REQUESTCODE);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        switch (requestCode) {
            case Constants.STORAGE_REQUESTCODE:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                  //  SampleApplicaton.openXlog();
                    ChatBackup.restoreAndArm(null);

                } else {
                    //
                }
                break;
            default:
                break;
        }
    }
}
