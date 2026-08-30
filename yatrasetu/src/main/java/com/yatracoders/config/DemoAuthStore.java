package com.yatracoders.config;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Temporary in-memory authentication store.
 *
 * This is intentionally used before Firebase integration.
 * Replace the implementation with FirebaseAuth/Firestore later;
 * the UI flow can remain unchanged.
 */
public final class DemoAuthStore {

    public enum Role {
        TRAVELER,
        ORGANIZER,
        PARTNER,
        BRAND,
        ADMIN
    }

    public static final class User {
        private final String email;
        private String password;
        private final Role role;
        private String displayName;
        private final Map<String, String> profile = new LinkedHashMap<>();
        private boolean verified;

        public User(String email, String password, Role role,
                    String displayName, boolean verified) {
            this.email = email;
            this.password = password;
            this.role = role;
            this.displayName = displayName;
            this.verified = verified;
        }

        public String getEmail() { return email; }
        public String getPassword() { return password; }
        public Role getRole() { return role; }
        public String getDisplayName() { return displayName; }
        public boolean isVerified() { return verified; }
        public Map<String, String> getProfile() { return profile; }

        public void setPassword(String password) { this.password = password; }
        public void setDisplayName(String displayName) { this.displayName = displayName; }
        public void setVerified(boolean verified) { this.verified = verified; }
    }

    private static final Map<String, User> USERS = new LinkedHashMap<>();

    private DemoAuthStore() {}

    static {
        // Demo accounts for development/testing.
        User traveler = addSeed(
                "traveler@yatrsetu.demo",
                "123456",
                Role.TRAVELER,
                "Demo Traveler",
                true
        );
        traveler.getProfile().put("fullName", "Demo Traveler");
        traveler.getProfile().put("email", traveler.getEmail());
        traveler.getProfile().put("phone", "+91 90000 00001");
        traveler.getProfile().put("location", "Pune, Maharashtra");
        traveler.getProfile().put("bio", "Trekking • Backpacking • Exploring new places");

        User organizer = addSeed(
                "organizer@yatrsetu.demo",
                "123456",
                Role.ORGANIZER,
                "Demo Organizer",
                true
        );
        organizer.getProfile().put("organizationName", "Sahyadri Adventure Tours");
        organizer.getProfile().put("ownerName", "Demo Organizer");
        organizer.getProfile().put("email", organizer.getEmail());
        organizer.getProfile().put("phone", "+91 90000 00002");
        organizer.getProfile().put("location", "Pune, Maharashtra");
        organizer.getProfile().put("organizationType", "Adventure Travel Organizer");
        organizer.getProfile().put("specialization", "Trekking • Camping • Adventure Tours");
        organizer.getProfile().put("experience", "8 Years");
        organizer.getProfile().put("registrationNumber", "YTS-ORG-DEMO-001");
        organizer.getProfile().put("bio", "Adventure travel organizer specializing in trekking, camping and customized group trips.");

        // These intentionally start as pending.
        User partner = addSeed(
                "partner@yatrsetu.demo",
                "123456",
                Role.PARTNER,
                "Demo Partner",
                false
        );
        partner.getProfile().put("businessName", "Demo Travel Services");
        partner.getProfile().put("contactName", "Demo Partner");
        partner.getProfile().put("email", partner.getEmail());
        partner.getProfile().put("phone", "+91 90000 00003");
        partner.getProfile().put("location", "Pune, Maharashtra");
        partner.getProfile().put("description", "Transport, camping and travel logistics services.");

        User brand = addSeed(
                "brand@yatrsetu.demo",
                "123456",
                Role.BRAND,
                "Demo Brand",
                false
        );
        brand.getProfile().put("businessName", "TrailPeak Outdoors");
        brand.getProfile().put("contactName", "Demo Brand");
        brand.getProfile().put("email", brand.getEmail());
        brand.getProfile().put("phone", "+91 90000 00004");
        brand.getProfile().put("location", "Mumbai, Maharashtra");
        brand.getProfile().put("description", "Outdoor gear, adventure essentials and travel products.");

        // Admin is not shown on the Sign Up role screen.
        User admin = addSeed(
                "admin@yatrsetu.demo",
                "admin123",
                Role.ADMIN,
                "YatraSetu Admin",
                true
        );
        admin.getProfile().put("fullName", "YatraSetu Admin");
        admin.getProfile().put("email", admin.getEmail());
        admin.getProfile().put("phone", "+91 90000 00000");
        admin.getProfile().put("roleTitle", "Platform Administrator");
        admin.getProfile().put("department", "YatraSetu Operations");
        admin.getProfile().put("bio", "Manages verification, moderation, support and platform operations.");
    }

    private static User addSeed(
            String email,
            String password,
            Role role,
            String name,
            boolean verified
    ) {
        User user = new User(
                normalize(email),
                password,
                role,
                name,
                verified
        );
        USERS.put(user.getEmail(), user);
        return user;
    }

    public static synchronized User register(
            String email,
            String password,
            Role role,
            String displayName,
            boolean verified
    ) {
        String key = normalize(email);

        if (key.isEmpty() || USERS.containsKey(key)) {
            return null;
        }

        User user = new User(
                key,
                password,
                role,
                displayName,
                verified
        );

        USERS.put(key, user);
        return user;
    }

    public static synchronized User authenticate(
            String email,
            String password
    ) {
        User user = USERS.get(normalize(email));

        if (user == null || !user.password.equals(password)) {
            return null;
        }

        return user;
    }

    public static synchronized User findByEmail(String email) {
        return USERS.get(normalize(email));
    }

    public static synchronized List<User> getPendingUsers() {
        List<User> result = new ArrayList<>();

        for (User user : USERS.values()) {
            if (user.role != Role.ADMIN && !user.verified) {
                result.add(user);
            }
        }

        return result;
    }
    public static synchronized List<User> getAllUsers() {
    return new ArrayList<>(USERS.values());
}

    public static synchronized void verifyUser(String email) {
        User user = USERS.get(normalize(email));

        if (user != null && user.role != Role.ADMIN) {
            user.setVerified(true);
        }
    }

    public static synchronized String profileValue(
            User user,
            String key,
            String fallback
    ) {
        if (user == null || key == null) {
            return fallback;
        }
        String value = user.getProfile().get(key);
        return value == null || value.trim().isEmpty()
                ? fallback
                : value.trim();
    }

    public static synchronized void setProfileValue(
            User user,
            String key,
            String value
    ) {
        if (user == null || key == null) {
            return;
        }
        user.getProfile().put(
                key,
                value == null ? "" : value.trim()
        );
    }

    public static String normalize(String email) {
        return email == null
                ? ""
                : email.trim().toLowerCase();
    }
}
