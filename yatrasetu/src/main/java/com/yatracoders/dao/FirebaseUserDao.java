package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.UserRole;

public class FirebaseUserDao {

    private final Firestore db;

    public FirebaseUserDao() {
        this.db = FirebaseConfig.getFirebaseStore();
    }

    /**
     * Firebase Authentication UID वापरून Firestore मधील
     * सर्व role collections मध्ये user शोधतो.
     */
    public LoggedInUser findUserByUid(String uid) {

        if (uid == null || uid.trim().isEmpty()) {
            return null;
        }

        try {

            // 1. Traveler
            LoggedInUser traveler = findTraveler(uid);
            if (traveler != null) {
                return traveler;
            }

            // 2. Organizer
            LoggedInUser organizer = findOrganizer(uid);
            if (organizer != null) {
                return organizer;
            }

            // 3. Partner
            LoggedInUser partner = findPartner(uid);
            if (partner != null) {
                return partner;
            }

            // 4. Brand
            LoggedInUser brand = findBrand(uid);
            if (brand != null) {
                return brand;
            }

            // 5. Admin
            LoggedInUser admin = findAdmin(uid);
            if (admin != null) {
                return admin;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    private LoggedInUser findTraveler(String uid) throws Exception {

        DocumentSnapshot document = db.collection("travelers")
                .document(uid)
                .get()
                .get();

        if (!document.exists()) {
            return null;
        }

        LoggedInUser user = new LoggedInUser();

        user.setUid(uid);
        user.setEmail(getString(document, "email"));
        user.setDisplayName(getString(document, "fullName"));
        user.setRole(UserRole.TRAVELER);

        user.setStatus(
                getStatus(
                        getString(document, "status"),
                        AccountStatus.ACTIVE
                )
        );

        return user;
    }

    private LoggedInUser findOrganizer(String uid) throws Exception {

        DocumentSnapshot document = db.collection("organizers")
                .document(uid)
                .get()
                .get();

        if (!document.exists()) {
            return null;
        }

        LoggedInUser user = new LoggedInUser();

        user.setUid(uid);
        user.setEmail(getString(document, "email"));

        String displayName = getString(
                document,
                "organizationName"
        );

        user.setDisplayName(displayName);
        user.setRole(UserRole.ORGANIZER);

        user.setStatus(
                getStatus(
                        getString(document, "status"),
                        AccountStatus.PENDING
                )
        );

        return user;
    }

    private LoggedInUser findPartner(String uid) throws Exception {

        DocumentSnapshot document = db.collection("partners")
                .document(uid)
                .get()
                .get();

        if (!document.exists()) {
            return null;
        }

        LoggedInUser user = new LoggedInUser();

        user.setUid(uid);
        user.setEmail(getString(document, "email"));
        user.setDisplayName(
                getString(document, "businessName")
        );

        user.setRole(UserRole.PARTNER);

        user.setStatus(
                getStatus(
                        getString(document, "status"),
                        AccountStatus.PENDING
                )
        );

        return user;
    }

    private LoggedInUser findBrand(String uid) throws Exception {

        DocumentSnapshot document = db.collection("brands")
                .document(uid)
                .get()
                .get();

        if (!document.exists()) {
            return null;
        }

        LoggedInUser user = new LoggedInUser();

        user.setUid(uid);
        user.setEmail(getString(document, "email"));
        user.setDisplayName(
                getString(document, "businessName")
        );

        user.setRole(UserRole.BRAND);

        user.setStatus(
                getStatus(
                        getString(document, "status"),
                        AccountStatus.PENDING
                )
        );

        return user;
    }

    private LoggedInUser findAdmin(String uid) throws Exception {

        DocumentSnapshot document = db.collection("admins")
                .document(uid)
                .get()
                .get();

        if (!document.exists()) {
            return null;
        }

        LoggedInUser user = new LoggedInUser();

        user.setUid(uid);
        user.setEmail(getString(document, "email"));

        String displayName = getString(
                document,
                "fullName"
        );

        if (displayName == null || displayName.isEmpty()) {
            displayName = getString(document, "name");
        }

        user.setDisplayName(displayName);
        user.setRole(UserRole.ADMIN);

        user.setStatus(
                getStatus(
                        getString(document, "status"),
                        AccountStatus.ACTIVE
                )
        );

        return user;
    }

    /**
     * Firestore field safely String मध्ये convert करतो.
     */
    private String getString(
            DocumentSnapshot document,
            String fieldName
    ) {

        String value = document.getString(fieldName);

        return value == null ? "" : value.trim();
    }

    /**
     * Firestore मधील status String ला AccountStatus मध्ये convert करतो.
     */
    private AccountStatus getStatus(
            String value,
            AccountStatus defaultStatus
    ) {

        if (value == null || value.trim().isEmpty()) {
            return defaultStatus;
        }

        try {
            return AccountStatus.valueOf(
                    value.trim().toUpperCase()
            );
        } catch (IllegalArgumentException e) {
            return defaultStatus;
        }
    }
}