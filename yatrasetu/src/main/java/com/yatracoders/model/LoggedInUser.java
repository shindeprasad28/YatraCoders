package com.yatracoders.model;

public class LoggedInUser {

    private String uid;
    private String email;
    private String displayName;
    private UserRole role;
    private AccountStatus status;

    public LoggedInUser() {
    }

    public LoggedInUser(
            String uid,
            String email,
            String displayName,
            UserRole role,
            AccountStatus status
    ) {
        this.uid = uid;
        this.email = email;
        this.displayName = displayName;
        this.role = role;
        this.status = status;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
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

    @Override
    public String toString() {
        return "LoggedInUser{" +
                "uid='" + uid + '\'' +
                ", email='" + email + '\'' +
                ", displayName='" + displayName + '\'' +
                ", role=" + role +
                ", status=" + status +
                '}';
    }
}