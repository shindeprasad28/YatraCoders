package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.Organizer;
import com.yatracoders.model.UserRole;

import java.util.HashMap;
import java.util.Map;

public class OrganizerDao {

        private static final String COLLECTION = "organizers";

        private final Firestore db;

        public OrganizerDao() {
                db = FirebaseConfig.getFirebaseStore();
        }

        // =========================================================
        // SAVE ORGANIZER
        // =========================================================

        /**
         * Firestore document ID = normalized email.
         *
         * Example:
         *
         * organizers/sumit@gmail.com
         */
        public boolean save(Organizer organizer) {

                if (organizer == null
                                || isEmpty(organizer.getEmail())) {

                        return false;
                }

                try {

                        String email = normalizeEmail(
                                        organizer.getEmail());

                        /*
                         * Keep normalized email in model.
                         */
                        organizer.setEmail(email);

                        db.collection(COLLECTION)
                                        .document(email)
                                        .set(toMap(organizer))
                                        .get();

                        return true;

                } catch (Exception e) {

                        e.printStackTrace();

                        return false;
                }
        }

        // =========================================================
        // UPDATE ORGANIZER
        // =========================================================

        /**
         * Organizer is updated using EMAIL as document ID.
         */
        public boolean update(Organizer organizer) {

                if (organizer == null
                                || isEmpty(organizer.getEmail())) {

                        return false;
                }

                try {

                        String email = normalizeEmail(
                                        organizer.getEmail());

                        organizer.setEmail(email);

                        db.collection(COLLECTION)
                                        .document(email)
                                        .set(toMap(organizer))
                                        .get();

                        return true;

                } catch (Exception e) {

                        e.printStackTrace();

                        return false;
                }
        }

        // =========================================================
        // DELETE BY EMAIL
        // =========================================================

        public boolean deleteByEmail(String email) {

                if (isEmpty(email)) {
                        return false;
                }

                try {

                        String normalizedEmail = normalizeEmail(email);

                        db.collection(COLLECTION)
                                        .document(normalizedEmail)
                                        .delete()
                                        .get();

                        return true;

                } catch (Exception e) {

                        e.printStackTrace();

                        return false;
                }
        }

        // =========================================================
        // GET BY EMAIL
        // =========================================================

        /**
         * Primary lookup method.
         *
         * Firestore document ID = EMAIL.
         */
        public Organizer getByEmail(String email) {

                if (isEmpty(email)) {
                        return null;
                }

                try {

                        String normalizedEmail = normalizeEmail(email);

                        DocumentSnapshot document = db.collection(COLLECTION)
                                        .document(normalizedEmail)
                                        .get()
                                        .get();

                        if (!document.exists()) {
                                return null;
                        }

                        return fromDocument(document);

                } catch (Exception e) {

                        e.printStackTrace();

                        return null;
                }
        }

        // =========================================================
        // GET BY UID
        // =========================================================

        /**
         * IMPORTANT:
         *
         * UID is NO LONGER the document ID.
         *
         * This method is kept because existing code such as
         * OrganizerProfileView still uses getOrganizer(uid).
         *
         * We therefore search the "uid" field instead of using:
         *
         * .document(uid)
         */
        public Organizer getByUid(String uid) {

                if (isEmpty(uid)) {
                        return null;
                }

                try {

                        var documents = db.collection(COLLECTION)
                                        .whereEqualTo(
                                                        "uid",
                                                        uid.trim())
                                        .limit(1)
                                        .get()
                                        .get();

                        if (documents.isEmpty()) {
                                return null;
                        }

                        return fromDocument(
                                        documents.getDocuments().get(0));

                } catch (Exception e) {

                        e.printStackTrace();

                        return null;
                }
        }


        /**
         * Fetches every approved/active Organizer from Firestore for Explore.
         */
        public java.util.List<Organizer> getAllAvailable() {
                java.util.List<Organizer> organizers = new java.util.ArrayList<>();
                try {
                        var documents = db.collection(COLLECTION).get().get();
                        for (DocumentSnapshot document : documents.getDocuments()) {
                                Organizer organizer = fromDocument(document);
                                if (organizer != null
                                                && organizer.isVerifiedByAdmin()
                                                && organizer.getStatus() == AccountStatus.ACTIVE) {
                                        organizers.add(organizer);
                                }
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                }
                return organizers;
        }

        /** Alias used by Partner Explore. */
        public java.util.List<Organizer> getAllApprovedOrganizers() {
                return getAllAvailable();
        }

        // =========================================================
        // FIRESTORE DOCUMENT → ORGANIZER
        // =========================================================

        private Organizer fromDocument(
                        DocumentSnapshot document) {

                Organizer organizer = new Organizer();

                organizer.setUid(
                                getString(
                                                document,
                                                "uid"));

                organizer.setOrganizationName(
                                getString(
                                                document,
                                                "organizationName"));

                organizer.setOwnerName(
                                getString(
                                                document,
                                                "ownerName"));

                organizer.setEmail(
                                getString(
                                                document,
                                                "email"));

                /*
                 * Fallback:
                 * Email is also the document ID.
                 */
                if (organizer.getEmail() == null
                                || organizer.getEmail()
                                                .trim()
                                                .isEmpty()) {

                        organizer.setEmail(
                                        document.getId());
                }

                organizer.setPhone(
                                getString(
                                                document,
                                                "phone"));

                organizer.setLocation(
                                getString(
                                                document,
                                                "location"));

                organizer.setOrganizationType(
                                getString(
                                                document,
                                                "organizationType"));

                organizer.setSpecialization(
                                getString(
                                                document,
                                                "specialization"));

                organizer.setExperience(
                                getString(
                                                document,
                                                "experience"));

                organizer.setRegistrationNumber(
                                getString(
                                                document,
                                                "registrationNumber"));

                organizer.setBio(
                                getString(
                                                document,
                                                "bio"));

                organizer.setProfileImageUrl(
                                getString(
                                                document,
                                                "profileImageUrl"));

                // =====================================================
                // ROLE
                // =====================================================

                String role = getString(
                                document,
                                "role");

                if (!role.isEmpty()) {

                        try {

                                organizer.setRole(
                                                UserRole.valueOf(
                                                                role.toUpperCase()));

                        } catch (IllegalArgumentException e) {

                                organizer.setRole(
                                                UserRole.ORGANIZER);
                        }
                }

                // =====================================================
                // STATUS
                // =====================================================

                String status = getString(
                                document,
                                "status");

                if (!status.isEmpty()) {

                        try {

                                organizer.setStatus(
                                                AccountStatus.valueOf(
                                                                status.toUpperCase()));

                        } catch (IllegalArgumentException e) {

                                organizer.setStatus(
                                                AccountStatus.PENDING);
                        }
                }

                // =====================================================
                // ADMIN VERIFICATION
                // =====================================================

                Boolean verified = document.getBoolean(
                                "verifiedByAdmin");

                organizer.setVerifiedByAdmin(
                                verified != null && verified);

                // =====================================================
                // CREATED AT
                // =====================================================

                Long createdAt = document.getLong(
                                "createdAt");

                if (createdAt != null) {
                        organizer.setCreatedAt(createdAt);
                }

                // =====================================================
                // UPDATED AT
                // =====================================================

                Long updatedAt = document.getLong(
                                "updatedAt");

                if (updatedAt != null) {
                        organizer.setUpdatedAt(updatedAt);
                }

                return organizer;
        }

        private String getString(DocumentSnapshot document, String field) {
                Object value = document.get(field);

                if (value == null) {
                        return null;
                }

                return value.toString();
        }

        // =========================================================
        // ORGANIZER → FIRESTORE MAP
        // =========================================================

        private Map<String, Object> toMap(
                        Organizer obj) {

                Map<String, Object> data = new HashMap<>();

                data.put(
                                "uid",
                                obj.getUid());

                data.put(
                                "organizationName",
                                obj.getOrganizationName());

                data.put(
                                "ownerName",
                                obj.getOwnerName());

                data.put(
                                "email",
                                normalizeEmail(
                                                obj.getEmail()));

                data.put(
                                "phone",
                                obj.getPhone());

                data.put(
                                "location",
                                obj.getLocation());

                data.put(
                                "organizationType",
                                obj.getOrganizationType());

                data.put(
                                "specialization",
                                obj.getSpecialization());

                data.put(
                                "experience",
                                obj.getExperience());

                data.put(
                                "registrationNumber",
                                obj.getRegistrationNumber());

                data.put(
                                "bio",
                                obj.getBio());

                data.put(
                                "profileImageUrl",
                                obj.getProfileImageUrl());

                data.put(
                                "role",
                                obj.getRole() != null
                                                ? obj.getRole().name()
                                                : UserRole.ORGANIZER.name());

                data.put(
                                "status",
                                obj.getStatus() != null
                                                ? obj.getStatus().name()
                                                : AccountStatus.PENDING.name());

                data.put(
                                "verifiedByAdmin",
                                obj.isVerifiedByAdmin());

                data.put(
                                "createdAt",
                                obj.getCreatedAt());

                data.put(
                                "updatedAt",
                                obj.getUpdatedAt());

                return data;
        }

        // =========================================================
        // NORMALIZE EMAIL
        // =========================================================

        private String normalizeEmail(
                        String email) {

                return email
                                .trim()
                                .toLowerCase();
        }

        // =========================================================
        // EMPTY CHECK
        // =========================================================

        private boolean isEmpty(
                        String value) {

                return value == null
                                || value.trim().isEmpty();
        }
}