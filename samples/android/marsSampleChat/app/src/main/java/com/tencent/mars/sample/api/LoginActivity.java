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
import com.tencent.mars.sample.core.AuthManager;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;

/**
 * Feature for the /mars/auth interface: log in (registering on first use) and show the token.
 */
public class LoginActivity extends AppCompatActivity {

    /** Set when the app opened this page because login is mandatory: success returns to the app, Back leaves it. */
    public static final String EXTRA_REQUIRED = "login_required";

    private boolean required;

    private TextView statusView;
    private EditText userEdit;
    private EditText passwordEdit;
    private RadioButton longChannel;
    private Button submitButton;
    private TextView resultView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        required = getIntent().getBooleanExtra(EXTRA_REQUIRED, false);
        setTitle(required ? "请先登录" : "登录 Auth");
        getSupportActionBar().setDisplayHomeAsUpEnabled(!required);

        statusView = (TextView) findViewById(R.id.login_status);
        userEdit = (EditText) findViewById(R.id.login_user);
        passwordEdit = (EditText) findViewById(R.id.login_password);
        longChannel = (RadioButton) findViewById(R.id.login_channel_long);
        submitButton = (Button) findViewById(R.id.login_submit);
        resultView = (TextView) findViewById(R.id.login_result);

        userEdit.setText(AuthManager.isLoggedIn() ? AuthManager.userName() : AuthManager.lastUser());

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login();
            }
        });
        findViewById(R.id.login_logout).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AuthManager.logout();
                resultView.setText("已退出登录（只清除本机令牌）");
                renderStatus();
            }
        });

        renderStatus();
    }

    private void renderStatus() {
        if (AuthManager.isLoggedIn()) {
            String token = AuthManager.token();
            statusView.setText("已登录：" + AuthManager.userName() + "（令牌 " + token.substring(0, 8) + "…）");
        } else {
            statusView.setText("未登录");
        }
    }

    private void login() {
        String user = userEdit.getText().toString().trim();
        String password = passwordEdit.getText().toString();
        if (user.isEmpty()) {
            userEdit.setError("请输入用户名");
            return;
        }
        if (password.isEmpty()) {
            passwordEdit.setError("请输入密码");
            return;
        }

        submitButton.setEnabled(false);
        final String loginUser = user;
        new AuthTask(user, password, longChannel.isChecked(), new AuthTask.Callback() {
            @Override
            public void onResult(AuthTask.Result r) {
                submitButton.setEnabled(true);
                StringBuilder sb = new StringBuilder();
                sb.append(r.longLink ? "长连接" : "短连接").append("  耗时 ").append(r.costMs).append(" ms\n");
                if (r.isSuccess()) {
                    AuthManager.onLogin(loginUser, r.token);
                    if (required) {
                        finish();
                        return;
                    }
                    sb.append(r.registered ? "登录成功（新注册）\n" : "登录成功\n");
                    sb.append("msg   = ").append(r.message);
                } else if (r.networkOk()) {
                    sb.append("登录失败\n");
                    sb.append("code  = ").append(r.authCode).append('\n');
                    sb.append("msg   = ").append(r.message);
                } else {
                    sb.append("请求失败\n");
                    sb.append("errType = ").append(r.errType).append(", errCode = ").append(r.errCode);
                }
                resultView.setText(sb);
                renderStatus();
            }
        }).send();
    }

    @Override
    public void onBackPressed() {
        if (required && !AuthManager.isLoggedIn()) {
            finishAffinity();
            return;
        }
        super.onBackPressed();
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
