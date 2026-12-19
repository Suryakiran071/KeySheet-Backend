package com.keysheet.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    /**
     * Lightweight health check for uptime monitors (e.g., UptimeRobot).
     * Intentionally performs no database queries so Render stays warm without waking Neon DB.
     */
    @GetMapping
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }
}
