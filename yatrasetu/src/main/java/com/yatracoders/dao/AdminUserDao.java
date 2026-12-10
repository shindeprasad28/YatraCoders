package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.AdminUser;
import com.yatracoders.model.UserRole;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AdminUserDao {

        private final Firestore db;

        public AdminUserDao() {
                this.db = FirebaseConfig.getFirebaseStore();
        }

        public List<AdminUser> findAllUsers() {

                List<AdminUser> users = new ArrayList<>();

                try {

                        loadCollection(
                                        "travelers",
                                        UserRole.TRAVELER,
                                        "fullName",
                                        users);

                        loadCollection(
                                        "organizers",
                                        UserRole.ORGANIZER,
                                        "organizationName",
                                        users);

                        loadCollection(
                                        "partners",
                                        UserRole.PARTNER,
                                        "businessName",
                                        users);

                        loadCollection(
                                        "brands",
                                        UserRole.BRAND,
                                        "businessName",
                                        users);

                        loadCollection(
                                        "admins",
                                        UserRole.ADMIN,
                                        "fullName",
                                        users);

                } catch (Exception e) {
                        e.printStackTrace();
                }

                return users;
        }

        private void loadCollection(
                        String collectionName,
                        UserRole role,
                        String nameField,
                        List<AdminUser> users) throws Exception {

                QuerySnapshot snapshot = db.collection(collectionName)
                                .get()
                                .get();

                for (QueryDocumentSnapshot document : snapshot.getDocuments()) {

                        AdminUser user = createUser(
                                        document,
                                        role,
                                        nameField);

                        users.add(user);
                }
        }

        private AdminUser createUser(
                        DocumentSnapshot document,
                        UserRole role,
                        String nameField) {

                AdminUser user = new AdminUser();

                user.setUid(
                                getString(document, "uid"));

                if (user.getUid().isEmpty()) {
                        user.setUid(document.getId());
                }

                user.setEmail(
                                getString(document, "email"));

                user.setDisplayName(
                                getString(
                                                document,
                                                nameField));

                if (user.getDisplayName().isEmpty()) {

                        user.setDisplayName(
                                        getString(
                                                        document,
                                                        "name"));
                }

                user.setRole(role);

                user.setStatus(
                                getStatus(
                                                getString(
                                                                document,
                                                                "status"),
                                                role));

                Boolean verified = document.getBoolean(
                                "verifiedByAdmin");

                user.setVerifiedByAdmin(
                                verified != null
                                                && verified);

                for (Map.Entry<String, Object> entry : document.getData().entrySet()) {

                        String key = entry.getKey();

                        if (shouldSkipField(key)) {
                                continue;
                        }

                        Object value = entry.getValue();

                        if (value != null) {

                                user.addProfileField(
                                                key,
                                                String.valueOf(value));
                        }
                }

                return user;
        }

        private boolean shouldSkipField(
                        String key) {

                if (key == null) {
                        return true;
                }

                return key.equalsIgnoreCase("uid")
                                || key.equalsIgnoreCase("role")
                                || key.equalsIgnoreCase("status")
                                || key.equalsIgnoreCase("verifiedByAdmin")
                                || key.equalsIgnoreCase("createdAt")
                                || key.equalsIgnoreCase("updatedAt")
                                || key.equalsIgnoreCase("password")
                                || key.equalsIgnoreCase("confirmPassword");
        }

        public boolean approveUser(
                        AdminUser user) {

                if (user == null
                                || user.getRole() == null) {

                        return false;
                }

                String collection = getCollectionName(
                                user.getRole());

                if (collection == null) {
                        return false;
                }

                try {

                        /*
                         * =====================================================
                         * ORGANIZER
                         * =====================================================
                         *
                         * Organizer Firestore document ID = EMAIL
                         */
                        if (user.getRole() == UserRole.ORGANIZER) {

                                if (user.getEmail() == null
                                                || user.getEmail()
                                                                .trim()
                                                                .isEmpty()) {

                                        return false;
                                }

                                String email = user.getEmail()
                                                .trim()
                                                .toLowerCase();

                                db.collection(collection)
                                                .document(email)
                                                .update(
                                                                "status",
                                                                AccountStatus.ACTIVE.name(),

                                                                "verifiedByAdmin",
                                                                true,

                                                                "updatedAt",
                                                                System.currentTimeMillis())
                                                .get();

                                return true;
                        }

                        /*
                         * =====================================================
                         * OTHER ROLES
                         * =====================================================
                         *
                         * Traveler / Partner / Brand / Admin still use UID
                         * as document ID.
                         */
                        if (user.getUid() == null
                                        || user.getUid()
                                                        .trim()
                                                        .isEmpty()) {

                                return false;
                        }

                        db.collection(collection)
                                        .document(
                                                        user.getUid().trim())
                                        .update(
                                                        "status",
                                                        AccountStatus.ACTIVE.name(),

                                                        "verifiedByAdmin",
                                                        true,

                                                        "updatedAt",
                                                        System.currentTimeMillis())
                                        .get();

                        return true;

                } catch (Exception e) {

                        e.printStackTrace();

                        return false;
                }
        }

        private String getCollectionName(
                        UserRole role) {

                if (role == null) {
                        return null;
                }

                switch (role) {

                        case TRAVELER:
                                return "travelers";

                        case ORGANIZER:
                                return "organizers";

                        case PARTNER:
                                return "partners";

                        case BRAND:
                                return "brands";

                        case ADMIN:
                                return "admins";

                        default:
                                return null;
                }
        }

        private String getString(
                        DocumentSnapshot document,
                        String fieldName) {

                String value = document.getString(fieldName);

                return value == null
                                ? ""
                                : value.trim();
        }

        private AccountStatus getStatus(
                        String value,
                        UserRole role) {

                if (value != null
                                && !value.trim().isEmpty()) {

                        try {

                                return AccountStatus.valueOf(
                                                value.trim()
                                                                .toUpperCase());

                        } catch (IllegalArgumentException ignored) {
                        }
                }

                if (role == UserRole.TRAVELER
                                || role == UserRole.ADMIN) {

                        return AccountStatus.ACTIVE;
                }

                return AccountStatus.PENDING;
        }
}