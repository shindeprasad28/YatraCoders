package com.yatracoders.dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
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

    if (brand == null
            || brand.getUid() == null
            || brand.getUid().trim().isEmpty()) {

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

        ApiFuture<DocumentSnapshot> future =
                db.collection(COLLECTION)
                        .document(uid)
                        .get();

        DocumentSnapshot document =
                future.get();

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
// DELETE
// =========================================================

public boolean delete(String uid) {

    if (uid == null || uid.trim().isEmpty()) {
        return false;
    }

    try {

        db.collection(COLLECTION)
                .document(uid)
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

private Map<String, Object> toMap(Brand b) {

    Map<String, Object> data =
            new HashMap<>();

    // BASIC
    data.put("uid", safe(b.getUid()));
    data.put("businessName", safe(b.getBusinessName()));
    data.put("contactName", safe(b.getContactName()));
    data.put("email", safe(b.getEmail()));
    data.put("phone", safe(b.getPhone()));
    data.put("location", safe(b.getLocation()));
    data.put("description", safe(b.getDescription()));

    // BRAND DETAILS
    data.put("industry", safe(b.getIndustry()));
    data.put("brandCategory", safe(b.getBrandCategory()));
    data.put("website", safe(b.getWebsite()));
    data.put("registrationNumber", safe(b.getRegistrationNumber()));
    data.put("partnershipFocus", safe(b.getPartnershipFocus()));

    // PROFILE
    data.put("profileImageUrl", safe(b.getProfileImageUrl()));

    // PAYMENT
    data.put("accountHolderName", safe(b.getAccountHolderName()));
    data.put("bankName", safe(b.getBankName()));
    data.put("accountNumber", safe(b.getAccountNumber()));
    data.put("ifscCode", safe(b.getIfscCode()));
    data.put("upiId", safe(b.getUpiId()));
    data.put("paymentStatus", safe(b.getPaymentStatus()));

    // ACCOUNT
    data.put(
            "role",
            b.getRole() != null
                    ? b.getRole().name()
                    : UserRole.BRAND.name()
    );

    data.put(
            "status",
            b.getStatus() != null
                    ? b.getStatus().name()
                    : AccountStatus.PENDING.name()
    );

    data.put(
            "verifiedByAdmin",
            b.isVerifiedByAdmin()
    );

    data.put(
            "createdAt",
            b.getCreatedAt()
    );

    data.put(
            "updatedAt",
            b.getUpdatedAt()
    );

    return data;
}

// =========================================================
// FROM DOCUMENT
// =========================================================

private Brand fromDocument(
        DocumentSnapshot document
) {

    Brand brand =
            new Brand();

    // BASIC
    brand.setUid(
            getString(document, "uid")
    );

    // Safety: document ID is the UID
    if (brand.getUid().isEmpty()) {

        brand.setUid(
                document.getId()
        );
    }

    brand.setBusinessName(
            getString(document, "businessName")
    );

    brand.setContactName(
            getString(document, "contactName")
    );

    brand.setEmail(
            getString(document, "email")
    );

    brand.setPhone(
            getString(document, "phone")
    );

    brand.setLocation(
            getString(document, "location")
    );

    brand.setDescription(
            getString(document, "description")
    );

    // BRAND DETAILS
    brand.setIndustry(
            getString(document, "industry")
    );

    brand.setBrandCategory(
            getString(document, "brandCategory")
    );

    brand.setWebsite(
            getString(document, "website")
    );

    brand.setRegistrationNumber(
            getString(document, "registrationNumber")
    );

    brand.setPartnershipFocus(
            getString(document, "partnershipFocus")
    );

    // PROFILE
    brand.setProfileImageUrl(
            getString(document, "profileImageUrl")
    );

    // PAYMENT
    brand.setAccountHolderName(
            getString(document, "accountHolderName")
    );

    brand.setBankName(
            getString(document, "bankName")
    );

    brand.setAccountNumber(
            getString(document, "accountNumber")
    );

    brand.setIfscCode(
            getString(document, "ifscCode")
    );

    brand.setUpiId(
            getString(document, "upiId")
    );

    brand.setPaymentStatus(
            getString(document, "paymentStatus")
    );

    // ACCOUNT
    brand.setRole(
            getUserRole(
                    getString(document, "role")
            )
    );

    brand.setStatus(
            getAccountStatus(
                    getString(document, "status")
            )
    );

    Boolean verified =
            document.getBoolean(
                    "verifiedByAdmin"
            );

    brand.setVerifiedByAdmin(
            verified != null && verified
    );

    Long createdAt =
            document.getLong(
                    "createdAt"
            );

    Long updatedAt =
            document.getLong(
                    "updatedAt"
            );

    brand.setCreatedAt(
            createdAt != null
                    ? createdAt
                    : 0L
    );

    brand.setUpdatedAt(
            updatedAt != null
                    ? updatedAt
                    : 0L
    );

    return brand;
}

// =========================================================
// HELPERS
// =========================================================

private String getString(
        DocumentSnapshot document,
        String field
) {

    String value =
            document.getString(field);

    return value != null
            ? value
            : "";
}

private String safe(
        String value
) {

    return value != null
            ? value
            : "";
}

private UserRole getUserRole(
        String value
) {

    try {

        if (value == null || value.trim().isEmpty()) {
            return UserRole.BRAND;
        }

        return UserRole.valueOf(
                value.trim().toUpperCase()
        );

    } catch (Exception e) {

        return UserRole.BRAND;
    }
}

private AccountStatus getAccountStatus(
        String value
) {

    try {

        if (value == null || value.trim().isEmpty()) {
            return AccountStatus.PENDING;
        }

        return AccountStatus.valueOf(
                value.trim().toUpperCase()
        );

    } catch (Exception e) {

        return AccountStatus.PENDING;
    }
}


}
