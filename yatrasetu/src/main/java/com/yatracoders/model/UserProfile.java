package com.yatracoders.model;

import java.util.HashMap;
import java.util.Map;

public class UserProfile {

    private final Map<String, String> details;

    public UserProfile() {
        this.details = new HashMap<>();
    }

    public Map<String, String> getDetails() {
        return details;
    }

    public void setDetail(String key, String value) {

        if (key == null || key.trim().isEmpty()) {
            return;
        }

        details.put(
                key.trim(),
                value == null ? "" : value.trim()
        );
    }

    public String getDetail(String key) {
        return details.getOrDefault(key, "");
    }

    public void removeDetail(String key) {
        details.remove(key);
    }

    public boolean hasDetail(String key) {
        return details.containsKey(key);
    }

    public void clearDetails() {
        details.clear();
    }
}