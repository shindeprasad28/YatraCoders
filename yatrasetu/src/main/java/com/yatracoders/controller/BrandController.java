package com.yatracoders.controller;

import com.google.cloud.firestore.DocumentSnapshot;
import com.yatracoders.dao.BrandDao;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.Brand;

public class BrandController {

    private final BrandDao brandDao;

    public BrandController() {
        brandDao = new BrandDao();
    }

    public boolean register(Brand brand) {

        if (brand == null
                || isEmpty(brand.getUid())
                || isEmpty(brand.getBusinessName())
                || isEmpty(brand.getEmail())) {
            return false;
        }

        brand.setStatus(AccountStatus.PENDING);
        brand.setVerifiedByAdmin(false);

        long now = System.currentTimeMillis();

        brand.setCreatedAt(now);
        brand.setUpdatedAt(now);

        return brandDao.save(brand);
    }

    public boolean update(Brand brand) {

        brand.setUpdatedAt(System.currentTimeMillis());

        return brandDao.update(brand);
    }

    public boolean delete(String uid) {
        return brandDao.delete(uid);
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public Brand getByUid(String uid) {

                return brandDao.getByUid(uid);
        }

        public boolean exists(String uid) {

                return brandDao.exists(uid);
        }
}