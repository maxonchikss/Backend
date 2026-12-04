package com.example.userapp.presentation.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/session")
public class SessionController {

    @PostMapping("/login")
    public String login(@RequestParam String username, HttpSession session) {
        session.setAttribute("username", username);
        return "Logged in as " + username;
    }

    @PostMapping("/preferences")
    public String setPreferences(
            @RequestParam String theme,
            @RequestParam String language,
            HttpSession session
    ) {
        session.setAttribute("theme", theme);
        session.setAttribute("language", language);
        return "Preferences set: theme=" + theme + ", language=" + language;
    }

    @GetMapping("/profile")
    public Map<String, Object> getProfile(HttpSession session) {
        Map<String, Object> profile = new HashMap<>();
        profile.put("username", session.getAttribute("username"));
        profile.put("theme", session.getAttribute("theme"));
        profile.put("language", session.getAttribute("language"));
        profile.put("sessionId", session.getId());
        return profile;
    }

    @GetMapping("/content")
    public Map<String, Object> getPersonalizedContent(HttpSession session) {
        String username = (String) session.getAttribute("username");
        String theme = (String) session.getAttribute("theme");
        String language = (String) session.getAttribute("language");

        Map<String, Object> content = new HashMap<>();
        content.put("greeting", getGreeting(username, language));
        content.put("theme", theme);
        content.put("recommendedRecords", getRecommendations(username));

        return content;
    }

    private String getGreeting(String username, String language) {
        if (username == null) return "Hello, guest!";
        if ("ru".equals(language)) return "Привет, " + username + "!";
        return "Hello, " + username + "!";
    }

    private String getRecommendations(String username) {
        if (username == null) return "Popular records";
        if (username.toLowerCase().contains("maxim")) return "Eurodance hits";
        return "Rock classics";
    }
}