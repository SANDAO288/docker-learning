package com.fx.api.admin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Admin endpoints for the ACCEPTING toggle.
 * fx-monitor polls these to drive the UI switch and let operators control the feed.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AcceptingState acceptingState;

    public AdminController(AcceptingState acceptingState) {
        this.acceptingState = acceptingState;
    }

    @GetMapping("/accepting")
    public Map<String, Boolean> getAccepting() {
        return Map.of("accepting", acceptingState.isAccepting());
    }

    @PostMapping("/accepting")
    public Map<String, Boolean> setAccepting(@RequestBody Map<String, Boolean> body) {
        Boolean newValue = body.getOrDefault("accepting", true);
        acceptingState.set(newValue);
        return Map.of("accepting", acceptingState.isAccepting());
    }
}

