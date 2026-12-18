package com.tencent.mars.sample.api;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.tencent.mars.sample.R;
import com.tencent.mars.sample.core.AuthManager;
import com.tencent.mars.sample.core.SubscriptionManager;
import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;
import com.tencent.mars.sample.wrapper.remote.NanoMarsTaskWrapper;

import java.util.ArrayList;
import java.util.List;

/**
 * Feature for /mars/jointopic and /mars/lefttopic: subscribe to or unsubscribe from topic pushes.
 */
public class SubscriptionActivity extends AppCompatActivity {

    private TextView bannerView;
    private LinearLayout listView;
    private TextView statusView;

    private NanoMarsTaskWrapper<Main.ConversationListRequest.Builder, Main.ConversationListResponse.Builder> loadTask;
    private boolean destroyed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subscription);
        setTitle("话题订阅");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        bannerView = (TextView) findViewById(R.id.sub_banner);
        listView = (LinearLayout) findViewById(R.id.sub_list);
        statusView = (TextView) findViewById(R.id.sub_status);

        findViewById(R.id.sub_refresh).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadTopics();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        MarsServiceProxy.inst.setForeground(true);
        renderBanner();
        loadTopics();
    }

    @Override
    protected void onPause() {
        super.onPause();
        MarsServiceProxy.inst.setForeground(false);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        destroyed = true;
    }

    private void renderBanner() {
        bannerView.setText(AuthManager.isLoggedIn()
                ? "已登录：" + AuthManager.userName()
                : "未登录，请先在菜单“登录 Auth”中登录");
    }

    private void loadTopics() {
        statusView.setText("加载话题中…");
        loadTask = new NanoMarsTaskWrapper<Main.ConversationListRequest.Builder, Main.ConversationListResponse.Builder>(
                Main.ConversationListRequest.newBuilder(), Main.ConversationListResponse.newBuilder()) {

            @Override
            public void onPreEncode(Main.ConversationListRequest.Builder req) {
                req.setType(Main.ConversationListRequest.FilterType.ALL_VALUE);
                req.setAccessToken(AuthManager.isLoggedIn() ? AuthManager.token() : "");
            }

            @Override
            public void onPostDecode(Main.ConversationListResponse.Builder resp) {
            }

            private boolean isAuthRejected() {
                return response.hasErrCode() && response.getErrCode() == -2;
            }

            @Override
            public void onTaskEnd(final int errType, final int errCode) {
                final boolean authRejected = isAuthRejected();
                final List<Main.Conversation> topics = new ArrayList<>(response.getListList());
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (destroyed) {
                            return;
                        }
                        if (authRejected) {
                            // The list page sends the user to the login page when it comes back.
                            AuthManager.logout();
                            Toast.makeText(SubscriptionActivity.this, "登录已失效，请重新登录", Toast.LENGTH_LONG).show();
                            finish();
                        } else if (errType == 0 && errCode == 0) {
                            showTopics(topics);
                            statusView.setText("共 " + topics.size() + " 个话题");
                        } else {
                            statusView.setText("加载话题失败 errType=" + errType + ", errCode=" + errCode);
                        }
                    }
                });
            }
        };
        MarsServiceProxy.send(loadTask.setHttpRequest(HelloTask.HOST, "/mars/getconvlist"));
    }

    private void showTopics(List<Main.Conversation> topics) {
        listView.removeAllViews();
        for (final Main.Conversation topic : topics) {
            final CheckBox box = new CheckBox(this);
            box.setText(topic.getNotice());
            box.setTag(topic.getTopic());
            box.setChecked(!SubscriptionManager.isMuted(topic.getTopic()));
            box.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    toggle(box, topic);
                }
            });
            listView.addView(box);
        }
    }

    private void toggle(final CheckBox box, final Main.Conversation topic) {
        final boolean subscribe = box.isChecked();
        if (!AuthManager.isLoggedIn()) {
            box.setChecked(!subscribe);
            statusView.setText("请先登录");
            return;
        }

        box.setEnabled(false);
        new TopicSubscribeTask(topic.getTopic(), subscribe, AuthManager.token(), new TopicSubscribeTask.Callback() {
            @Override
            public void onResult(TopicSubscribeTask.Result r) {
                box.setEnabled(true);
                if (r.isSuccess()) {
                    SubscriptionManager.setMuted(topic.getTopic(), !subscribe);
                    statusView.setText((subscribe ? "已订阅 " : "已退订 ") + topic.getNotice());
                    return;
                }

                // Roll the box back: the server did not change anything.
                box.setChecked(!subscribe);
                if (r.isAuthError()) {
                    AuthManager.logout();
                    renderBanner();
                    statusView.setText("登录已失效，请重新登录");
                } else if (r.errType == 0 && r.errCode == 0) {
                    statusView.setText("操作失败：" + r.message);
                } else {
                    statusView.setText("请求失败 errType=" + r.errType + ", errCode=" + r.errCode);
                }
            }
        }).send();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
