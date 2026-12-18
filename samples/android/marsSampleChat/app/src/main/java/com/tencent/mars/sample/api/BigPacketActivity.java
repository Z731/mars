package com.tencent.mars.sample.api;

import android.os.Bundle;
import android.os.SystemClock;
import android.support.v7.app.AppCompatActivity;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.tencent.mars.sample.R;
import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;

/**
 * Feature for the /mars/hello2 interface: repeatedly request normal or 64KB/128KB responses
 * and show success rate and latency statistics.
 */
public class BigPacketActivity extends AppCompatActivity {

    private RadioGroup payloadGroup;
    private RadioGroup channelGroup;
    private RadioGroup countGroup;
    private Button startButton;
    private Button stopButton;
    private ProgressBar progressBar;
    private TextView statsView;

    private boolean running;
    private HelloTask current;

    private int total;
    private int done;
    private int success;
    private long sumMs;
    private long minMs;
    private long maxMs;
    private int lastBytes;
    private long runStart;
    private String payloadName;
    private boolean longLink;
    private String payloadText;
    private String lastError = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bigpacket);
        setTitle("大包传输 Hello2");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        payloadGroup = (RadioGroup) findViewById(R.id.big_payload);
        channelGroup = (RadioGroup) findViewById(R.id.big_channel);
        countGroup = (RadioGroup) findViewById(R.id.big_count);
        startButton = (Button) findViewById(R.id.big_start);
        stopButton = (Button) findViewById(R.id.big_stop);
        progressBar = (ProgressBar) findViewById(R.id.big_progress);
        statsView = (TextView) findViewById(R.id.big_stats);

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                start();
            }
        });
        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stop("已停止");
            }
        });
    }

    private void start() {
        int payloadId = payloadGroup.getCheckedRadioButtonId();
        if (payloadId == R.id.big_payload_64) {
            payloadName = "64KB";
            payloadText = "64KB";
        } else if (payloadId == R.id.big_payload_128) {
            payloadName = "128KB";
            payloadText = "128KB";
        } else {
            payloadName = "普通";
            payloadText = null;
        }

        longLink = channelGroup.getCheckedRadioButtonId() == R.id.big_channel_long;

        int countId = countGroup.getCheckedRadioButtonId();
        total = countId == R.id.big_count_1 ? 1
                : countId == R.id.big_count_50 ? 50
                : countId == R.id.big_count_100 ? 100 : 10;

        done = 0;
        success = 0;
        sumMs = 0;
        minMs = Long.MAX_VALUE;
        maxMs = 0;
        lastBytes = 0;
        lastError = "";
        runStart = SystemClock.elapsedRealtime();
        running = true;

        progressBar.setMax(total);
        progressBar.setProgress(0);
        setRunningUi(true);
        render("运行中");
        sendNext();
    }

    private void sendNext() {
        final String text = payloadText != null ? payloadText : "n" + done;
        current = new HelloTask(HelloTask.PATH_HELLO2, Main.CmdID.CMD_ID_HELLO2_VALUE, longLink, "mars", text,
                new HelloTask.Callback() {
                    @Override
                    public void onResult(HelloTask.Result result) {
                        if (!running) {
                            return;
                        }
                        onOneDone(result);
                    }
                });
        current.send();
    }

    private void onOneDone(HelloTask.Result r) {
        done++;
        if (r.isSuccess()) {
            success++;
            sumMs += r.costMs;
            minMs = Math.min(minMs, r.costMs);
            maxMs = Math.max(maxMs, r.costMs);
            lastBytes = r.dumpBytes;
        } else {
            lastError = "errType=" + r.errType + ", errCode=" + r.errCode + ", retcode=" + r.retCode;
        }

        progressBar.setProgress(done);
        if (done >= total) {
            stop("完成");
        } else {
            render("运行中");
            sendNext();
        }
    }

    private void stop(String state) {
        if (running && current != null && done < total) {
            current.cancel();
        }
        running = false;
        setRunningUi(false);
        render(state);
    }

    private void setRunningUi(boolean busy) {
        startButton.setEnabled(!busy);
        stopButton.setEnabled(busy);
        for (int i = 0; i < payloadGroup.getChildCount(); i++) {
            payloadGroup.getChildAt(i).setEnabled(!busy);
        }
        for (int i = 0; i < channelGroup.getChildCount(); i++) {
            channelGroup.getChildAt(i).setEnabled(!busy);
        }
        for (int i = 0; i < countGroup.getChildCount(); i++) {
            countGroup.getChildAt(i).setEnabled(!busy);
        }
    }

    private void render(String state) {
        StringBuilder sb = new StringBuilder();
        sb.append("状态     ").append(state).append('\n');
        sb.append("配置     ").append(payloadName).append(" / ").append(longLink ? "长连接" : "短连接").append(" / ")
                .append(total).append(" 次\n");
        sb.append("进度     ").append(done).append(" / ").append(total).append('\n');
        sb.append("成功/失败 ").append(success).append(" / ").append(done - success).append('\n');
        if (done > 0) {
            sb.append("成功率   ").append(String.format("%.1f%%", success * 100.0 / done)).append('\n');
        }
        if (success > 0) {
            sb.append("平均耗时 ").append(String.format("%.1f", sumMs / (double) success)).append(" ms\n");
            sb.append("最小/最大 ").append(minMs).append(" / ").append(maxMs).append(" ms\n");
            sb.append("响应数据 ").append(lastBytes).append(" 字节\n");
        }
        sb.append("总耗时   ").append(SystemClock.elapsedRealtime() - runStart).append(" ms");
        if (!lastError.isEmpty()) {
            sb.append("\n最近错误 ").append(lastError);
        }
        statsView.setText(sb);
    }

    @Override
    protected void onResume() {
        super.onResume();
        MarsServiceProxy.inst.setForeground(true);
    }

    @Override
    protected void onPause() {
        super.onPause();
        MarsServiceProxy.inst.setForeground(false);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (running && current != null) {
            running = false;
            current.cancel();
        }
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
