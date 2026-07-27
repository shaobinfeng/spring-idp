package com.idp.demo.controller;

import com.idp.demo.dto.AuthDTOs.*;
import com.idp.demo.model.User;
import com.idp.demo.repository.UserRepository;
import com.idp.demo.service.JwtService;
import com.idp.demo.session.SessionStore;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final SessionStore sessionStore;

    public AuthController(UserRepository userRepository, 
                          PasswordEncoder passwordEncoder, 
                          JwtService jwtService, 
                          SessionStore sessionStore) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.sessionStore = sessionStore;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request, HttpServletRequest servletRequest) {
        User user = userRepository.findByEmail(request.email).orElse(null);

        if (user == null || !passwordEncoder.matches(request.password, user.getPasswordHash())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid credentials"));
        }

        String sessionId = UUID.randomUUID().toString();
        String refreshToken = UUID.randomUUID().toString();
        String sessionKey = "session:" + user.getId() + ":" + sessionId;

        sessionStore.saveSession(sessionKey, new SessionStore.SessionData(
                refreshToken, servletRequest.getRemoteAddr(), System.currentTimeMillis()
        ));

        String accessToken = jwtService.generateAccessToken(user);
        UserDTO userDTO = new UserDTO(user.getId(), user.getEmail(), user.getRoles());

        return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken, sessionId, userDTO));
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshRequest request) {
        if (request.userId == null || request.sessionId == null || request.refreshToken == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid session payload"));
        }

        String sessionKey = "session:" + request.userId + ":" + request.sessionId;
        SessionStore.SessionData session = sessionStore.getSession(sessionKey);

        if (session == null || !session.getRefreshToken().equals(request.refreshToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Session expired or invalidated"));
        }

        User user = userRepository.findById(request.userId).orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "User no longer exists"));
        }

        // Token Rotation
        String newRefreshToken = UUID.randomUUID().toString();
        sessionStore.updateRefreshToken(sessionKey, newRefreshToken);

        String newAccessToken = jwtService.generateAccessToken(user);

        return ResponseEntity.ok(Map.of(
            "access_token", newAccessToken,
            "refresh_token", newRefreshToken
        ));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody LogoutRequest request) {
        if (request.userId != null && request.sessionId != null) {
            String sessionKey = "session:" + request.userId + ":" + request.sessionId;
            sessionStore.deleteSession(sessionKey);
        }
        return ResponseEntity.ok(Map.of("message", "Session revoked successfully"));
    }
}