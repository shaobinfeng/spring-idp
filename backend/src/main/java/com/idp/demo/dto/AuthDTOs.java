package com.idp.demo.dto;

import java.util.List;

public class AuthDTOs {

    public static class LoginRequest {
        public String email;
        public String password;
    }

    public static class RefreshRequest {
        public String userId;
        public String sessionId;
        public String refreshToken;
    }

    public static class LogoutRequest {
        public String userId;
        public String sessionId;
    }

    public static class UserDTO {
        public String id;
        public String email;
        public List<String> roles;

        public UserDTO(String id, String email, List<String> roles) {
            this.id = id;
            this.email = email;
            this.roles = roles;
        }
    }

    public static class AuthResponse {
        public String access_token;
        public String refresh_token;
        public String session_id;
        public UserDTO user;

        public AuthResponse(String accessToken, String refreshToken, String sessionId, UserDTO user) {
            this.access_token = accessToken;
            this.refresh_token = refreshToken;
            this.session_id = sessionId;
            this.user = user;
        }
    }
}