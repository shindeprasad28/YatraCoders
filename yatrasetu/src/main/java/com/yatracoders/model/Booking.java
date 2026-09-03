package com.yatracoders.model;

public class Booking {

    private String bookingId;
    private String tripId;
    private String organizerUid;
    private String travelerUid;
    private String travelerName;
    private String travelerEmail;
    private String travelerPhone;
    private int travelerCount;
    private double totalAmount;
    private String paymentMethod;
    private String status;
    private long bookedAt;
    private long updatedAt;

    public Booking() {
        status = "CONFIRMED";
    }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getTripId() { return tripId; }
    public void setTripId(String tripId) { this.tripId = tripId; }

    public String getOrganizerUid() { return organizerUid; }
    public void setOrganizerUid(String organizerUid) { this.organizerUid = organizerUid; }

    public String getTravelerUid() { return travelerUid; }
    public void setTravelerUid(String travelerUid) { this.travelerUid = travelerUid; }

    public String getTravelerName() { return travelerName; }
    public void setTravelerName(String travelerName) { this.travelerName = travelerName; }

    public String getTravelerEmail() { return travelerEmail; }
    public void setTravelerEmail(String travelerEmail) { this.travelerEmail = travelerEmail; }

    public String getTravelerPhone() { return travelerPhone; }
    public void setTravelerPhone(String travelerPhone) { this.travelerPhone = travelerPhone; }

    public int getTravelerCount() { return travelerCount; }
    public void setTravelerCount(int travelerCount) { this.travelerCount = travelerCount; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public long getBookedAt() { return bookedAt; }
    public void setBookedAt(long bookedAt) { this.bookedAt = bookedAt; }

    public long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(long updatedAt) { this.updatedAt = updatedAt; }
}
