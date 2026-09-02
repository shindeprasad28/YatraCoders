package com.yatracoders.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class AdminUser {

    private String uid;
    private String displayName;
    private String email;

    private UserRole role;
    private AccountStatus status;

    private boolean verifiedByAdmin;

    private final Map<String, String> profile =
            new LinkedHashMap<>();

    public AdminUser() {
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public boolean isVerifiedByAdmin() {
        return verifiedByAdmin;
    }

    public void setVerifiedByAdmin(boolean verifiedByAdmin) {
        this.verifiedByAdmin = verifiedByAdmin;
    }

    public boolean isVerified() {
        return status == AccountStatus.ACTIVE;
    }

    public Map<String, String> getProfile() {
        return profile;
    }

    public void addProfileField(
            String key,
            String value
    ) {

        if (key == null || key.trim().isEmpty()) {
            return;
        }

        if (value == null || value.trim().isEmpty()) {
            return;
        }

        profile.put(key, value.trim());
    }
}