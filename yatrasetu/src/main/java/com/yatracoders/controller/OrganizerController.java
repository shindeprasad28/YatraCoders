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


    // =========================================================
    // REGISTER ORGANIZER
    // =========================================================

    public boolean register(
            Organizer organizer
    ) {

        if (organizer == null
                || isEmpty(organizer.getUid())
                || isEmpty(organizer.getOrganizationName())
                || isEmpty(organizer.getEmail())) {

            return false;
        }

        /*
         * Normalize email before saving.
         */
        organizer.setEmail(
                normalizeEmail(
                        organizer.getEmail()
                )
        );

        /*
         * New organizer requires Admin approval.
         */
        organizer.setStatus(
                AccountStatus.PENDING
        );

        organizer.setVerifiedByAdmin(
                false
        );

        long now =
                System.currentTimeMillis();

        organizer.setCreatedAt(now);

        organizer.setUpdatedAt(now);

        return organizerDao.save(
                organizer
        );
    }


    // =========================================================
    // GET ORGANIZER BY EMAIL
    // =========================================================

    public Organizer getOrganizerByEmail(
            String email
    ) {

        if (isEmpty(email)) {
            return null;
        }

        return organizerDao.getByEmail(
                normalizeEmail(email)
        );
    }


    // =========================================================
    // GET ORGANIZER BY UID
    // =========================================================

    /**
     * Backward-compatible method.
     *
     * Existing View code can continue using:
     *
     * getOrganizer(currentUser.getUid())
     *
     * The DAO internally searches the UID field.
     */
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


    // =========================================================
    // UPDATE ORGANIZER
    // =========================================================

    public boolean update(
            Organizer organizer
    ) {

        if (organizer == null
                || isEmpty(organizer.getEmail())) {

            return false;
        }

        /*
         * Email is now the Firestore document ID.
         */
        organizer.setEmail(
                normalizeEmail(
                        organizer.getEmail()
                )
        );

        organizer.setUpdatedAt(
                System.currentTimeMillis()
        );

        return organizerDao.update(
                organizer
        );
    }


    // =========================================================
    // DELETE BY EMAIL
    // =========================================================

    public boolean deleteByEmail(
            String email
    ) {

        if (isEmpty(email)) {
            return false;
        }

        return organizerDao.deleteByEmail(
                normalizeEmail(email)
        );
    }


    // =========================================================
    // NORMALIZE EMAIL
    // =========================================================

    private String normalizeEmail(
            String email
    ) {

        return email
                .trim()
                .toLowerCase();
    }


    // =========================================================
    // EMPTY CHECK
    // =========================================================

    private boolean isEmpty(
            String value
    ) {

        return value == null
                || value.trim().isEmpty();
    }
}