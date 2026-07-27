package com.idp.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    // Existing URL-pattern protected endpoint
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(Map.of(
            "message", "Admin access granted via requestMatchers rule!",
            "total_users", 42
        ));
    }

    /**
     * NEW ENDPOINT: Method-Level Access Control using @PreAuthorize
     * 
     * Only users possessing the "ROLE_admin" authority in their SecurityContext 
     * can execute this method.
     */
    @PostMapping("/system/settings")
    @PreAuthorize("hasRole('admin')") // Method-level RBAC Guard
    public ResponseEntity<?> updateSystemSettings(@RequestBody Map<String, Object> settings) {
        // Business logic to update system configurations
        return ResponseEntity.ok(Map.of(
            "status", "success",
            "message", "System settings successfully updated by Administrator.",
            "updated_settings", settings
        ));
    }

    /**
     * BONUS: Multiple Role Protection Example using @PreAuthorize
     * 
     * Accessible by both 'admin' and 'developer' roles.
     */
    @GetMapping("/logs")
    @PreAuthorize("hasAnyRole('admin', 'developer')")
    public ResponseEntity<?> getSystemLogs() {
        return ResponseEntity.ok(Map.of(
            "logs", "2026-07-20 18:34:00 [INFO] IdP Server running smoothly."
        ));
    }
}