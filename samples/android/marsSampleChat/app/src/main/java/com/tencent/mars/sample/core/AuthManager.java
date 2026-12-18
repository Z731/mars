package com.tencent.mars.sample.core;

import android.content.Context;
import android.content.SharedPreferences;

import com.tencent.mars.sample.SampleApplicaton;

/**
 * Holds the access token issued by /mars/auth. The token only lives in memory; the user name of the
 * last login is remembered to prefill the login page. Passwords are never stored.
 */
public final class AuthManager {

    private static final String PREFS = "auth";
    private static final String KEY_USER = "last_user";

    private static volatile String token;
    private static volatile String user;

    private AuthManager() {
    }

    public static boolean isLoggedIn() {
        return token != null;
    }

    public static String token() {
        return token;
    }

    public static String userName() {
        return user;
    }

    public static void onLogin(String userName, String accessToken) {
        user = userName;
        token = accessToken;
        // Chat messages and the Hello pages use the login account as the user name.
        SampleApplicaton.accountInfo.userName = userName;
        prefs().edit().putString(KEY_USER, userName).apply();
    }

    public static void logout() {
        user = null;
        token = null;
    }

    public static String lastUser() {
        return prefs().getString(KEY_USER, "");
    }

    private static SharedPreferences prefs() {
        return SampleApplicaton.getContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
