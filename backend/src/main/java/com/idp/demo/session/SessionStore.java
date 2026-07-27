package com.idp.demo.session;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class SessionStore {

    public static class SessionData {
        private String refreshToken;
        private String ipAddress;
        private long createdAt;

        public SessionData(String refreshToken, String ipAddress, long createdAt) {
            this.refreshToken = refreshToken;
            this.ipAddress = ipAddress;
            this.createdAt = createdAt;
        }

        public String getRefreshToken() { return refreshToken; }
        public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }
        public String getIpAddress() { return ipAddress; }
        public long getCreatedAt() { return createdAt; }
    }

    // Key: "session:{userId}:{sessionId}"
    private final Map<String, SessionData> sessions = new ConcurrentHashMap<>();

    public void saveSession(String sessionKey, SessionData data) {
        sessions.put(sessionKey, data);
    }

    public SessionData getSession(String sessionKey) {
        return sessions.get(sessionKey);
    }

    public void updateRefreshToken(String sessionKey, String newRefreshToken) {
        SessionData data = sessions.get(sessionKey);
        if (data != null) {
            data.setRefreshToken(newRefreshToken);
        }
    }

    public void deleteSession(String sessionKey) {
        sessions.remove(sessionKey);
    }
}