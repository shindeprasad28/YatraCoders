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

    public LoggedInUser findUserByUid(String uid) {

        if (uid == null || uid.trim().isEmpty()) {
            return null;
        }

        uid = uid.trim();

        try {

            // 1. Traveler
            LoggedInUser user = findTraveler(uid);

            if (user != null) {
                return user;
            }

            // 2. Organizer
            user = findOrganizer(uid);

            if (user != null) {
                return user;
            }

            // 3. Partner
            user = findPartner(uid);

            if (user != null) {
                return user;
            }

            // 4. Brand
            user = findBrand(uid);

            if (user != null) {
                return user;
            }

            // 5. Admin
            user = findAdmin(uid);

            if (user != null) {
                return user;
            }

            // User not found in any collection
            return null;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }

    /**
     * Firebase Authentication UID वापरून Firestore मधील
     * सर्व role collections मध्ये user शोधतो.
     */
    private LoggedInUser findOrganizer(
            String uid) throws Exception {

        var documents = db.collection("organizers")
                .whereEqualTo(
                        "uid",
                        uid.trim())
                .limit(1)
                .get()
                .get();

        if (documents.isEmpty()) {
            return null;
        }

        DocumentSnapshot document = documents.getDocuments().get(0);

        LoggedInUser user = new LoggedInUser();

        /*
         * Firebase UID remains the authentication identity.
         */
        user.setUid(
                getString(
                        document,
                        "uid"));

        /*
         * Email comes from the Organizer document.
         *
         * Email is also the Firestore document ID.
         */
        user.setEmail(
                getString(
                        document,
                        "email"));

        /*
         * Organizer display name.
         */
        String displayName = getString(
                document,
                "organizationName");

        user.setDisplayName(
                displayName);

        user.setRole(
                UserRole.ORGANIZER);

        user.setStatus(
                getStatus(
                        getString(
                                document,
                                "status"),
                        AccountStatus.PENDING));

        return user;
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
                        AccountStatus.ACTIVE));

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
                getString(document, "businessName"));

        user.setRole(UserRole.PARTNER);

        user.setStatus(
                getStatus(
                        getString(document, "status"),
                        AccountStatus.PENDING));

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
                getString(document, "businessName"));

        user.setRole(UserRole.BRAND);

        user.setStatus(
                getStatus(
                        getString(document, "status"),
                        AccountStatus.PENDING));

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
                "fullName");

        if (displayName == null || displayName.isEmpty()) {
            displayName = getString(document, "name");
        }

        user.setDisplayName(displayName);
        user.setRole(UserRole.ADMIN);

        user.setStatus(
                getStatus(
                        getString(document, "status"),
                        AccountStatus.ACTIVE));

        return user;
    }

    /**
     * Firestore field safely String मध्ये convert करतो.
     */
    private String getString(
            DocumentSnapshot document,
            String fieldName) {

        String value = document.getString(fieldName);

        return value == null ? "" : value.trim();
    }

    /**
     * Firestore मधील status String ला AccountStatus मध्ये convert करतो.
     */
    private AccountStatus getStatus(
            String value,
            AccountStatus defaultStatus) {

        if (value == null || value.trim().isEmpty()) {
            return defaultStatus;
        }

        try {
            return AccountStatus.valueOf(
                    value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return defaultStatus;
        }
    }

}