package com.example.spring;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/legacy")
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> legacyHealth() {
        return Map.of("status", "UP");
    }
}
