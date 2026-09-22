package com.yatracoders.model;

public class Subscription {
    private String uid, userName, email, role, planName, status, paymentStatus;
    private long planPrice, startDate, expiryDate, tripLimit, serviceLimit, tripsUsed, servicesUsed, createdAt,
            updatedAt;

    public Subscription() {
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String v) {
        uid = v;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserId() {
        return uid;
    }

    public void setUserId(String userId) {
        this.uid = userId;
    }

    public void setUserName(String v) {
        userName = v;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String v) {
        email = v;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String v) {
        role = v;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String v) {
        planName = v;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String v) {
        status = v;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String v) {
        paymentStatus = v;
    }

    public long getPlanPrice() {
        return planPrice;
    }

    public void setPlanPrice(long v) {
        planPrice = v;
    }

    public long getStartDate() {
        return startDate;
    }

    public void setStartDate(long v) {
        startDate = v;
    }

    public long getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(long v) {
        expiryDate = v;
    }

    public long getTripLimit() {
        return tripLimit;
    }

    public void setTripLimit(long v) {
        tripLimit = v;
    }

    public long getServiceLimit() {
        return serviceLimit;
    }

    public void setServiceLimit(long v) {
        serviceLimit = v;
    }

    public long getTripsUsed() {
        return tripsUsed;
    }

    public void setTripsUsed(long v) {
        tripsUsed = v;
    }

    public long getServicesUsed() {
        return servicesUsed;
    }

    public void setServicesUsed(long v) {
        servicesUsed = v;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long v) {
        createdAt = v;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long v) {
        updatedAt = v;
    }
}
