package com.yatracoders.dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.Brand;
import com.yatracoders.model.UserRole;

import java.util.HashMap;
import java.util.Map;

public class BrandDao {

        private static final String COLLECTION = "brands";

        private final Firestore db;

        public BrandDao() {
                db = FirebaseConfig.getFirebaseStore();
        }

        // =========================================================
        // SAVE
        // =========================================================

        public boolean save(Brand brand) {

                if (brand == null || isEmpty(brand.getUid())) {
                        return false;
                }

                try {

                        db.collection(COLLECTION)
                                        .document(brand.getUid())
                                        .set(toMap(brand))
                                        .get();

                        return true;

                } catch (Exception e) {

                        e.printStackTrace();
                        return false;
                }
        }

        // =========================================================
        // UPDATE
        // =========================================================

        public boolean update(Brand brand) {
                return save(brand);
        }

        // =========================================================
        // GET BY UID
        // =========================================================

        public Brand getByUid(String uid) {

                if (uid == null || uid.trim().isEmpty()) {
                        return null;
                }

                try {

                        DocumentSnapshot document = db.collection("brands")
                                        .document(uid.trim())
                                        .get()
                                        .get();

                        if (document.exists()) {
                                return document.toObject(Brand.class);
                        }

                } catch (Exception e) {
                        System.err.println("Error getting brand by UID: " + uid);
                        e.printStackTrace();
                }

                return null;
        }

        // =========================================================
        // GET ALL AVAILABLE BRANDS
        // =========================================================

        public java.util.List<Brand> getAllAvailable() {

                java.util.List<Brand> brands = new java.util.ArrayList<>();

                try {

                        ApiFuture<QuerySnapshot> future = db.collection(COLLECTION)
                                        .whereEqualTo("status", "ACTIVE")
                                        .get();

                        QuerySnapshot snapshot = future.get();

                        for (DocumentSnapshot document : snapshot.getDocuments()) {

                                Brand brand = fromDocument(document);

                                if (brand != null) {
                                        brands.add(brand);
                                }
                        }

                } catch (InterruptedException e) {

                        Thread.currentThread().interrupt();
                        e.printStackTrace();

                } catch (Exception e) {

                        System.err.println("Error getting available brands from Firestore.");
                        e.printStackTrace();
                }

                return brands;
        }

        // =========================================================
        // EXISTS
        // =========================================================

        public boolean exists(String uid) {

                if (isEmpty(uid)) {
                        return false;
                }

                try {

                        DocumentSnapshot document = db.collection(COLLECTION)
                                        .document(uid.trim())
                                        .get()
                                        .get();

                        return document != null && document.exists();

                } catch (Exception e) {

                        e.printStackTrace();
                        return false;
                }
        }

        // =========================================================
        // DELETE
        // =========================================================

        public boolean delete(String uid) {

                if (isEmpty(uid)) {
                        return false;
                }

                try {

                        db.collection(COLLECTION)
                                        .document(uid.trim())
                                        .delete()
                                        .get();

                        return true;

                } catch (Exception e) {

                        e.printStackTrace();
                        return false;
                }
        }

        // =========================================================
        // TO MAP
        // =========================================================

        private Map<String, Object> toMap(Brand brand) {

                Map<String, Object> data = new HashMap<>();

                // BASIC
                data.put("uid", safe(brand.getUid()));
                data.put("businessName", safe(brand.getBusinessName()));
                data.put("contactName", safe(brand.getContactName()));
                data.put("email", safe(brand.getEmail()));
                data.put("phone", safe(brand.getPhone()));
                data.put("location", safe(brand.getLocation()));
                data.put("description", safe(brand.getDescription()));

                // BRAND DETAILS
                data.put("industry", safe(brand.getIndustry()));
                data.put("brandCategory", safe(brand.getBrandCategory()));
                data.put("website", safe(brand.getWebsite()));
                data.put(
                                "registrationNumber",
                                safe(brand.getRegistrationNumber()));
                data.put(
                                "partnershipFocus",
                                safe(brand.getPartnershipFocus()));

                // PROFILE
                data.put(
                                "profileImageUrl",
                                safe(brand.getProfileImageUrl()));

                // PAYMENT
                data.put(
                                "accountHolderName",
                                safe(brand.getAccountHolderName()));
                data.put("bankName", safe(brand.getBankName()));
                data.put(
                                "accountNumber",
                                safe(brand.getAccountNumber()));
                data.put("ifscCode", safe(brand.getIfscCode()));
                data.put("upiId", safe(brand.getUpiId()));
                data.put(
                                "paymentStatus",
                                safe(brand.getPaymentStatus()));

                // ACCOUNT
                data.put(
                                "role",
                                brand.getRole() != null
                                                ? brand.getRole().name()
                                                : UserRole.BRAND.name());

                data.put(
                                "status",
                                brand.getStatus() != null
                                                ? brand.getStatus().name()
                                                : AccountStatus.PENDING.name());

                data.put(
                                "verifiedByAdmin",
                                brand.isVerifiedByAdmin());

                data.put(
                                "createdAt",
                                brand.getCreatedAt());

                data.put(
                                "updatedAt",
                                brand.getUpdatedAt());

                return data;
        }

        // =========================================================
        // FROM DOCUMENT
        // =========================================================

        private Brand fromDocument(
                        DocumentSnapshot document) {

                Brand brand = new Brand();

                // BASIC
                String uid = getString(document, "uid");

                brand.setUid(
                                isEmpty(uid)
                                                ? document.getId()
                                                : uid);

                brand.setBusinessName(
                                getString(document, "businessName"));

                brand.setContactName(
                                getString(document, "contactName"));

                brand.setEmail(
                                getString(document, "email"));

                brand.setPhone(
                                getString(document, "phone"));

                brand.setLocation(
                                getString(document, "location"));

                brand.setDescription(
                                getString(document, "description"));

                // BRAND DETAILS
                brand.setIndustry(
                                getString(document, "industry"));

                brand.setBrandCategory(
                                getString(document, "brandCategory"));

                brand.setWebsite(
                                getString(document, "website"));

                brand.setRegistrationNumber(
                                getString(document, "registrationNumber"));

                brand.setPartnershipFocus(
                                getString(document, "partnershipFocus"));

                // PROFILE
                brand.setProfileImageUrl(
                                getString(document, "profileImageUrl"));

                // PAYMENT
                brand.setAccountHolderName(
                                getString(document, "accountHolderName"));

                brand.setBankName(
                                getString(document, "bankName"));

                brand.setAccountNumber(
                                getString(document, "accountNumber"));

                brand.setIfscCode(
                                getString(document, "ifscCode"));

                brand.setUpiId(
                                getString(document, "upiId"));

                String paymentStatus = getString(document, "paymentStatus");

                brand.setPaymentStatus(
                                isEmpty(paymentStatus)
                                                ? "Pending"
                                                : paymentStatus);

                // ACCOUNT
                brand.setRole(
                                getUserRole(
                                                getString(document, "role")));

                brand.setStatus(
                                getAccountStatus(
                                                getString(document, "status")));

                Boolean verified = document.getBoolean(
                                "verifiedByAdmin");

                brand.setVerifiedByAdmin(
                                verified != null && verified);

                Long createdAt = document.getLong("createdAt");

                Long updatedAt = document.getLong("updatedAt");

                brand.setCreatedAt(
                                createdAt != null
                                                ? createdAt
                                                : 0L);

                brand.setUpdatedAt(
                                updatedAt != null
                                                ? updatedAt
                                                : 0L);

                return brand;
        }

        // =========================================================
        // HELPERS
        // =========================================================

        private String getString(
                        DocumentSnapshot document,
                        String field) {

                String value = document.getString(field);

                return value != null
                                ? value
                                : "";
        }

        private String safe(String value) {

                return value != null
                                ? value
                                : "";
        }

        private boolean isEmpty(String value) {

                return value == null
                                || value.trim().isEmpty();
        }

        private UserRole getUserRole(
                        String value) {

                try {

                        if (isEmpty(value)) {
                                return UserRole.BRAND;
                        }

                        return UserRole.valueOf(
                                        value.trim().toUpperCase());

                } catch (Exception e) {

                        return UserRole.BRAND;
                }
        }

        private AccountStatus getAccountStatus(
                        String value) {

                try {

                        if (isEmpty(value)) {
                                return AccountStatus.PENDING;
                        }

                        return AccountStatus.valueOf(
                                        value.trim().toUpperCase());

                } catch (Exception e) {

                        return AccountStatus.PENDING;
                }
        }
}