package com.tencent.mars.sample.api;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import com.tencent.mars.sample.R;
import com.tencent.mars.sample.SampleApplicaton;
import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.Locale;

/**
 * Feature for the /mars/hello interface: send a greeting and show the server's reply.
 */
public class HelloActivity extends AppCompatActivity {

    private static final int MAX_HISTORY = 10;

    private EditText userEdit;
    private EditText textEdit;
    private RadioButton longChannel;
    private Button sendButton;
    private TextView resultView;

    private final LinkedList<String> history = new LinkedList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hello);
        setTitle("问候 Hello");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        userEdit = (EditText) findViewById(R.id.hello_user);
        textEdit = (EditText) findViewById(R.id.hello_text);
        longChannel = (RadioButton) findViewById(R.id.hello_channel_long);
        sendButton = (Button) findViewById(R.id.hello_send);
        resultView = (TextView) findViewById(R.id.hello_result);

        userEdit.setText(SampleApplicaton.accountInfo.userName);

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendHello();
            }
        });
    }

    private void sendHello() {
        String user = userEdit.getText().toString().trim();
        String text = textEdit.getText().toString();
        if (user.isEmpty()) {
            userEdit.setError("请输入用户名");
            return;
        }

        sendButton.setEnabled(false);
        new HelloTask(HelloTask.PATH_HELLO, Main.CmdID.CMD_ID_HELLO_VALUE, longChannel.isChecked(), user, text,
                new HelloTask.Callback() {
                    @Override
                    public void onResult(HelloTask.Result result) {
                        sendButton.setEnabled(true);
                        appendResult(result);
                    }
                }).send();
    }

    private void appendResult(HelloTask.Result r) {
        String time = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());
        StringBuilder line = new StringBuilder();
        line.append(time).append("  ").append(r.longLink ? "长连接" : "短连接").append('\n');
        if (r.isSuccess()) {
            line.append("  成功  耗时 ").append(r.costMs).append(" ms\n");
            line.append("  retcode = ").append(r.retCode).append('\n');
            line.append("  errmsg  = ").append(r.errMsg).append("\n\n");
        } else {
            line.append("  失败  耗时 ").append(r.costMs).append(" ms\n");
            line.append("  errType = ").append(r.errType).append(", errCode = ").append(r.errCode)
                    .append(", retcode = ").append(r.retCode).append("\n\n");
        }

        history.addFirst(line.toString());
        while (history.size() > MAX_HISTORY) {
            history.removeLast();
        }

        StringBuilder all = new StringBuilder();
        for (String entry : history) {
            all.append(entry);
        }
        resultView.setText(all);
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
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
