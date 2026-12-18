package com.tencent.mars.logicserver;

import org.apache.commons.codec.digest.DigestUtils;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory users and access tokens of the sample server. Nothing is persisted, so users and tokens
 * are gone after the web server restarts.
 */
public class AuthService {

    public static final int MAX_USER_LENGTH = 12;
    public static final int MAX_PASSWORD_LENGTH = 32;

    public static class Result {
        public final int code;
        public final String message;
        public final String token;
        public final boolean registered;

        Result(int code, String message, String token, boolean registered) {
            this.code = code;
            this.message = message;
            this.token = token;
            this.registered = registered;
        }
    }

    public static final int OK = 0;
    public static final int BAD_PASSWORD = -2;
    public static final int BAD_PARAM = -3;

    private static final AuthService INSTANCE = new AuthService();

    public static AuthService getInstance() {
        return INSTANCE;
    }

    private final ConcurrentHashMap<String, String> passwordHashes = new ConcurrentHashMap<String, String>();
    private final ConcurrentHashMap<String, String> tokenToUser = new ConcurrentHashMap<String, String>();

    private AuthService() {
    }

    public Result login(String user, String password) {
        if (user == null || user.trim().isEmpty() || user.length() > MAX_USER_LENGTH) {
            return new Result(BAD_PARAM, "user must be 1-" + MAX_USER_LENGTH + " characters", null, false);
        }
        if (password == null || password.isEmpty() || password.length() > MAX_PASSWORD_LENGTH) {
            return new Result(BAD_PARAM, "password must be 1-" + MAX_PASSWORD_LENGTH + " characters", null, false);
        }

        String hash = DigestUtils.sha256Hex(password);
        // putIfAbsent makes "first login registers" atomic when two logins race.
        boolean registered = passwordHashes.putIfAbsent(user, hash) == null;
        if (!registered && !passwordHashes.get(user).equals(hash)) {
            return new Result(BAD_PASSWORD, "wrong password for " + user, null, false);
        }

        String token = UUID.randomUUID().toString();
        tokenToUser.put(token, user);
        return new Result(OK, registered ? "registered " + user : "welcome back, " + user, token, registered);
    }

    /** @return the user owning the token, or null when the token is unknown */
    public String userOf(String token) {
        return token == null ? null : tokenToUser.get(token);
    }
}
