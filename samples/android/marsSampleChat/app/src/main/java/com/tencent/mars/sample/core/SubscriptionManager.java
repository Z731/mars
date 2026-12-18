package com.tencent.mars.sample.core;

import android.content.Context;
import android.content.SharedPreferences;

import com.tencent.mars.sample.SampleApplicaton;
import com.tencent.mars.sample.api.TopicSubscribeTask;

import java.util.HashSet;
import java.util.Set;

/**
 * Remembers which topics the user unsubscribed from. The server subscribes every new long-link
 * connection to all topics, so the unsubscribed ones must be re-applied after each reconnect.
 */
public final class SubscriptionManager {

    private static final String PREFS = "subscription";
    private static final String KEY_MUTED = "muted_topics";

    private static final Object LOCK = new Object();

    private SubscriptionManager() {
    }

    public static boolean isMuted(String topicId) {
        synchronized (LOCK) {
            return load().contains(topicId);
        }
    }

    public static void setMuted(String topicId, boolean muted) {
        synchronized (LOCK) {
            Set<String> set = load();
            if (muted) {
                set.add(topicId);
            } else {
                set.remove(topicId);
            }
            prefs().edit().putStringSet(KEY_MUTED, set).apply();
        }
    }

    /** Called when the long link is (re)connected. Does nothing until the user has logged in. */
    public static void reapply() {
        if (!AuthManager.isLoggedIn()) {
            return;
        }

        Set<String> muted;
        synchronized (LOCK) {
            muted = load();
        }
        for (String topicId : muted) {
            new TopicSubscribeTask(topicId, false, AuthManager.token(), new TopicSubscribeTask.Callback() {
                @Override
                public void onResult(TopicSubscribeTask.Result result) {
                    if (result.isAuthError()) {
                        // The server forgot the token (e.g. it restarted).
                        AuthManager.logout();
                    }
                }
            }).send();
        }
    }

    private static Set<String> load() {
        // getStringSet's result must not be modified, so always copy it.
        return new HashSet<String>(prefs().getStringSet(KEY_MUTED, new HashSet<String>()));
    }

    private static SharedPreferences prefs() {
        return SampleApplicaton.getContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
