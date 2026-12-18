package com.tencent.mars.sample.api;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import com.tencent.mars.sample.R;
import com.tencent.mars.sample.chat.ChatBackup;
import com.tencent.mars.sample.chat.ChatDataCore;
import com.tencent.mars.sample.chat.ChatHistorySync;
import com.tencent.mars.sample.chat.ChatStore;
import com.tencent.mars.sample.core.AuthManager;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Feature for the /mars/history interface: shows what is stored on this phone, pulls missing messages
 * from the server and manages the backup file in Documents/MarsChat.
 */
public class HistoryActivity extends AppCompatActivity {

    private TextView infoView;
    private TextView resultView;
    private View syncButton;
    private View fullButton;
    private View backupButton;
    private View restoreButton;

    private boolean destroyed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        setTitle("聊天记录同步");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        infoView = (TextView) findViewById(R.id.hist_info);
        resultView = (TextView) findViewById(R.id.hist_result);
        syncButton = findViewById(R.id.hist_sync);
        fullButton = findViewById(R.id.hist_sync_full);
        backupButton = findViewById(R.id.hist_backup);
        restoreButton = findViewById(R.id.hist_restore);

        syncButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sync(false);
            }
        });
        fullButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sync(true);
            }
        });
        backupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                backup();
            }
        });
        restoreButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                restore();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        MarsServiceProxy.inst.setForeground(true);
        renderInfo();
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

    private void renderInfo() {
        ChatStore store = ChatDataCore.getInstance().getStore();
        File file = ChatBackup.backupFile();
        StringBuilder sb = new StringBuilder();
        sb.append("登录状态     ").append(AuthManager.isLoggedIn() ? "已登录 " + AuthManager.userName() : "未登录").append('\n');
        sb.append("本机消息数   ").append(store.count()).append('\n');
        sb.append("同步游标     ").append(ChatHistorySync.savedCursor()).append("（已保存的最大服务端消息 id）\n");
        sb.append("存储权限     ").append(ChatBackup.hasPermission() ? "已授予" : "未授予，无法备份和恢复").append('\n');
        sb.append("备份文件     ").append(file.getPath()).append('\n');
        if (file.exists()) {
            sb.append("             ").append(file.length()).append(" 字节，修改于 ")
                    .append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(file.lastModified())));
        } else {
            sb.append("             （还没有备份文件）");
        }
        infoView.setText(sb);
    }

    private void setBusy(boolean busy) {
        syncButton.setEnabled(!busy);
        fullButton.setEnabled(!busy);
        backupButton.setEnabled(!busy);
        restoreButton.setEnabled(!busy);
    }

    private void show(final String text) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (destroyed) {
                    return;
                }
                resultView.setText(text);
                setBusy(false);
                renderInfo();
            }
        });
    }

    private void sync(boolean full) {
        setBusy(true);
        resultView.setText(full ? "从头重新拉取中…" : "同步中…");
        ChatHistorySync.start(full, new ChatHistorySync.Listener() {
            @Override
            public void onDone(ChatHistorySync.Result r) {
                StringBuilder sb = new StringBuilder();
                if (r.ok) {
                    sb.append("同步完成\n");
                } else {
                    sb.append("同步失败：").append(r.error).append('\n');
                }
                sb.append("耗时   ").append(r.costMs).append(" ms，").append(r.pages).append(" 页\n");
                sb.append("拉取   ").append(r.pulled).append(" 条，新增 ").append(r.inserted).append(" 条\n");
                sb.append("游标   ").append(r.cursorBefore).append(" -> ").append(r.cursorAfter);
                show(sb.toString());
            }
        });
    }

    private void backup() {
        if (!ChatBackup.hasPermission()) {
            resultView.setText("没有存储权限，无法备份");
            return;
        }
        setBusy(true);
        resultView.setText("备份中…");
        new Thread(new Runnable() {
            @Override
            public void run() {
                long start = System.nanoTime();
                try {
                    ChatBackup.exportNow();
                    show("备份完成，耗时 " + (System.nanoTime() - start) / 1000000 + " ms");
                } catch (Exception e) {
                    show("备份失败：" + e);
                }
            }
        }, "chat-backup-now").start();
    }

    private void restore() {
        if (!ChatBackup.hasPermission()) {
            resultView.setText("没有存储权限，无法恢复");
            return;
        }
        setBusy(true);
        resultView.setText("恢复中…");
        new Thread(new Runnable() {
            @Override
            public void run() {
                long start = System.nanoTime();
                try {
                    int inserted = ChatBackup.restoreNow();
                    show("恢复完成，新增 " + inserted + " 条，耗时 " + (System.nanoTime() - start) / 1000000 + " ms");
                } catch (Exception e) {
                    show("恢复失败：" + e.getMessage());
                }
            }
        }, "chat-restore-now").start();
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
