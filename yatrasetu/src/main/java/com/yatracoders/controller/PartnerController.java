package com.yatracoders.controller;

import com.yatracoders.dao.PartnerDao;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.Partner;

public class PartnerController {

    private final PartnerDao partnerDao;

    public PartnerController() {

        partnerDao =
                new PartnerDao();
    }

    public boolean register(
            Partner partner
    ) {

        if (partner == null
                || isEmpty(partner.getUid())
                || isEmpty(partner.getBusinessName())
                || isEmpty(partner.getEmail())) {

            return false;
        }

        partner.setStatus(
                AccountStatus.PENDING
        );

        partner.setVerifiedByAdmin(
                false
        );

        long now =
                System.currentTimeMillis();

        partner.setCreatedAt(
                now
        );

        partner.setUpdatedAt(
                now
        );

        return partnerDao.save(
                partner
        );
    }

    // =====================================================
    // GET PARTNER BY UID
    // =====================================================

    public Partner getPartner(
            String uid
    ) {

        if (isEmpty(uid)) {
            return null;
        }

        return partnerDao.getByUid(
                uid
        );
    }

    // =====================================================
    // UPDATE PARTNER
    // =====================================================

    public boolean update(
            Partner partner
    ) {

        if (partner == null
                || isEmpty(partner.getUid())) {

            return false;
        }

        partner.setUpdatedAt(
                System.currentTimeMillis()
        );

        return partnerDao.update(
                partner
        );
    }

    public boolean delete(
            String uid
    ) {

        return partnerDao.delete(
                uid
        );
    }

    private boolean isEmpty(
            String value
    ) {

        return value == null
                || value.trim().isEmpty();
    }
}