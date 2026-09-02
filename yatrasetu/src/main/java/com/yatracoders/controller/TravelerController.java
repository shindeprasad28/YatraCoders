package com.yatracoders.controller;

import com.yatracoders.dao.TravelerDao;
import com.yatracoders.model.Traveler;

public class TravelerController {

    private final TravelerDao travelerDao;

    public TravelerController() {
        travelerDao = new TravelerDao();
    }

    public boolean register(Traveler traveler) {

        if (traveler == null) {
            return false;
        }

        if (isEmpty(traveler.getFullName())
                || isEmpty(traveler.getEmail())
                || isEmpty(traveler.getUid())) {
            return false;
        }

        if (travelerDao.existsByEmail(traveler.getEmail())) {
            return false;
        }

        long now = System.currentTimeMillis();

        if (traveler.getCreatedAt() == 0) {
            traveler.setCreatedAt(now);
        }

        traveler.setUpdatedAt(now);

        return travelerDao.save(traveler);
    }

    public Traveler getTraveler(String uid) {
        return travelerDao.findByUid(uid);
    }

    public boolean updateTraveler(Traveler traveler) {

        if (traveler == null || isEmpty(traveler.getUid())) {
            return false;
        }

        traveler.setUpdatedAt(System.currentTimeMillis());

        return travelerDao.update(traveler);
    }

    public boolean deleteTraveler(String uid) {
        return travelerDao.delete(uid);
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}