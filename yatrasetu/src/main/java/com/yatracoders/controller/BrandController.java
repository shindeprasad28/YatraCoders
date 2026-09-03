package com.yatracoders.controller;

import com.yatracoders.dao.BrandDao;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.Brand;
import com.yatracoders.model.UserRole;

public class BrandController {


private final BrandDao brandDao;

public BrandController() {

    brandDao =
            new BrandDao();
}

// =========================================================
// REGISTER
// =========================================================

public boolean register(
        Brand brand
) {

    if (brand == null
            || isEmpty(brand.getUid())
            || isEmpty(brand.getBusinessName())
            || isEmpty(brand.getEmail())) {

        return false;
    }

    if (brand.getRole() == null) {

        brand.setRole(
                UserRole.BRAND
        );
    }

    if (brand.getStatus() == null) {

        brand.setStatus(
                AccountStatus.PENDING
        );
    }

    brand.setVerifiedByAdmin(
            false
    );

    if (isEmpty(brand.getPaymentStatus())) {

        brand.setPaymentStatus(
                "Pending"
        );
    }

    long now =
            System.currentTimeMillis();

    if (brand.getCreatedAt() <= 0) {

        brand.setCreatedAt(
                now
        );
    }

    brand.setUpdatedAt(
            now
    );

    return brandDao.save(
            brand
    );
}

// =========================================================
// GET BRAND
// =========================================================

public Brand getByUid(
        String uid
) {

    if (isEmpty(uid)) {
        return null;
    }

    return brandDao.getByUid(
            uid
    );
}

// =========================================================
// UPDATE
// =========================================================

public boolean update(
        Brand brand
) {

    if (brand == null
            || isEmpty(brand.getUid())) {

        return false;
    }

    Brand existing =
            brandDao.getByUid(
                    brand.getUid()
            );

    // If document does not exist, create it properly
    if (existing == null) {

        return register(
                brand
        );
    }

    // Preserve important account values
    if (brand.getRole() == null) {

        brand.setRole(
                existing.getRole()
        );
    }

    if (brand.getStatus() == null) {

        brand.setStatus(
                existing.getStatus()
        );
    }

    if (brand.getCreatedAt() <= 0) {

        brand.setCreatedAt(
                existing.getCreatedAt()
        );
    }

    brand.setUpdatedAt(
            System.currentTimeMillis()
    );

    return brandDao.update(
            brand
    );
}

// =========================================================
// DELETE
// =========================================================

public boolean delete(
        String uid
) {

    if (isEmpty(uid)) {
        return false;
    }

    return brandDao.delete(
            uid
    );
}

// =========================================================
// HELPER
// =========================================================

private boolean isEmpty(
        String value
) {

    return value == null
            || value.trim().isEmpty();
}


}
