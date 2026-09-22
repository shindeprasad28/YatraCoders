package com.yatracoders.model;

public class Payment {

    private String paymentId;

    // Who is paying
    private String payerId;
    private UserRole payerRole;

    // Who receives the payment
    private String receiverId;
    private UserRole receiverRole;

    // Amount
    private double amount;

    // Business purpose
    private PaymentType paymentType;

    // Booking ID / Order ID / Subscription ID
    private String referenceId;

    // UPI / Card / Net Banking / QR
    private String paymentMethod;

    // Dummy now, Razorpay transaction ID later
    private String transactionId;

    private PaymentStatus status;

    private long createdAt;
    private long paidAt;

    public Payment() {
        status = PaymentStatus.PENDING;
        createdAt = System.currentTimeMillis();
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getPayerId() {
        return payerId;
    }

    public void setPayerId(String payerId) {
        this.payerId = payerId;
    }

    public UserRole getPayerRole() {
        return payerRole;
    }

    public void setPayerRole(UserRole payerRole) {
        this.payerRole = payerRole;
    }

    public String getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(String receiverId) {
        this.receiverId = receiverId;
    }

    public UserRole getReceiverRole() {
        return receiverRole;
    }

    public void setReceiverRole(UserRole receiverRole) {
        this.receiverRole = receiverRole;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(long paidAt) {
        this.paidAt = paidAt;
    }
}