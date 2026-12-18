package com.tencent.mars.sample.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v7.app.AppCompatActivity;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.tencent.mars.sample.R;
import com.tencent.mars.sample.SampleApplicaton;
import com.tencent.mars.sample.core.ConnectionState;
import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Feature for the long link: shows connection status, pushes received, and measures
 * long-link round trips with /mars/hello.
 */
public class ConnectionActivity extends AppCompatActivity {

    private static final int PING_ROUNDS = 5;
    private static final long REFRESH_MS = 1000;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.US);

    private TextView stateView;
    private TextView pingResultView;
    private Button pingButton;

    private int pingDone;
    private int pingSuccess;
    private long pingSum;
    private long pingMin;
    private long pingMax;
    private boolean pinging;

    private final Runnable refresh = new Runnable() {
        @Override
        public void run() {
            renderState();
            handler.postDelayed(this, REFRESH_MS);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_connection);
        setTitle("连接与推送");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        stateView = (TextView) findViewById(R.id.conn_state);
        pingResultView = (TextView) findViewById(R.id.conn_ping_result);
        pingButton = (Button) findViewById(R.id.conn_ping);

        pingButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startPing();
            }
        });
    }

    private void renderState() {
        ConnectionState s = ConnectionState.get();
        StringBuilder sb = new StringBuilder();
        sb.append("网络状态   ").append(ConnectionState.statusName(s.getNetworkStatus())).append('\n');
        sb.append("长连接状态 ").append(ConnectionState.statusName(s.getLongLinkStatus())).append('\n');
        sb.append("状态变化   ").append(s.getStatusChanges()).append(" 次");
        if (s.getStatusTime() > 0) {
            sb.append("，最近 ").append(timeFormat.format(new Date(s.getStatusTime())));
        }
        sb.append("\n\n");
        sb.append("收到推送   ").append(s.getPushCount()).append(" 条\n");
        if (s.getPushCount() > 0) {
            sb.append("最近推送   ").append(timeFormat.format(new Date(s.getLastPushTime()))).append('\n');
            sb.append("  话题 ").append(s.getLastPushTopic()).append("  来自 ").append(s.getLastPushFrom()).append('\n');
            sb.append("  内容 ").append(s.getLastPushContent());
        }
        stateView.setText(sb);
    }

    private void startPing() {
        if (pinging) {
            return;
        }

        pinging = true;
        pingDone = 0;
        pingSuccess = 0;
        pingSum = 0;
        pingMin = Long.MAX_VALUE;
        pingMax = 0;
        pingButton.setEnabled(false);
        renderPing("测试中");
        pingOnce();
    }

    private void pingOnce() {
        new HelloTask(HelloTask.PATH_HELLO, Main.CmdID.CMD_ID_HELLO_VALUE, true,
                SampleApplicaton.accountInfo.userName, "ping" + pingDone, new HelloTask.Callback() {
            @Override
            public void onResult(HelloTask.Result r) {
                if (isFinishing()) {
                    return;
                }

                pingDone++;
                if (r.isSuccess()) {
                    pingSuccess++;
                    pingSum += r.costMs;
                    pingMin = Math.min(pingMin, r.costMs);
                    pingMax = Math.max(pingMax, r.costMs);
                }

                if (pingDone >= PING_ROUNDS) {
                    pinging = false;
                    pingButton.setEnabled(true);
                    renderPing("完成");
                } else {
                    renderPing("测试中");
                    pingOnce();
                }
            }
        }).send();
    }

    private void renderPing(String state) {
        StringBuilder sb = new StringBuilder();
        sb.append("状态     ").append(state).append('\n');
        sb.append("进度     ").append(pingDone).append(" / ").append(PING_ROUNDS).append('\n');
        sb.append("成功/失败 ").append(pingSuccess).append(" / ").append(pingDone - pingSuccess).append('\n');
        if (pingSuccess > 0) {
            sb.append("平均耗时 ").append(String.format(Locale.US, "%.1f", pingSum / (double) pingSuccess)).append(" ms\n");
            sb.append("最小/最大 ").append(pingMin).append(" / ").append(pingMax).append(" ms");
        }
        pingResultView.setText(sb);
    }

    @Override
    protected void onResume() {
        super.onResume();
        MarsServiceProxy.inst.setForeground(true);
        handler.post(refresh);
    }

    @Override
    protected void onPause() {
        super.onPause();
        MarsServiceProxy.inst.setForeground(false);
        handler.removeCallbacks(refresh);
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
