package com.yatracoders.controller;

import com.yatracoders.dao.OrganizerDao;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.Organizer;

public class OrganizerController {

    private final OrganizerDao organizerDao;

    public OrganizerController() {

        organizerDao =
                new OrganizerDao();
    }

    public boolean register(
            Organizer organizer
    ) {

        if (organizer == null
                || isEmpty(organizer.getUid())
                || isEmpty(organizer.getOrganizationName())
                || isEmpty(organizer.getEmail())) {

            return false;
        }

        organizer.setStatus(
                AccountStatus.PENDING
        );

        organizer.setVerifiedByAdmin(
                false
        );

        long now =
                System.currentTimeMillis();

        organizer.setCreatedAt(
                now
        );

        organizer.setUpdatedAt(
                now
        );

        return organizerDao.save(
                organizer
        );
    }

    // =====================================================
    // GET ORGANIZER BY UID
    // =====================================================

    public Organizer getOrganizer(
            String uid
    ) {

        if (isEmpty(uid)) {
            return null;
        }

        return organizerDao.getByUid(
                uid
        );
    }

    // =====================================================
    // UPDATE ORGANIZER
    // =====================================================

    public boolean update(
            Organizer organizer
    ) {

        if (organizer == null
                || isEmpty(organizer.getUid())) {

            return false;
        }

        organizer.setUpdatedAt(
                System.currentTimeMillis()
        );

        return organizerDao.update(
                organizer
        );
    }

    public boolean delete(
            String uid
    ) {

        return organizerDao.delete(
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