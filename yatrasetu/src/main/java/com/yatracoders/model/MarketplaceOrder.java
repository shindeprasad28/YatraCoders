package com.yatracoders.model;

import java.util.ArrayList;
import java.util.List;

public class MarketplaceOrder {
    private String orderId;
    private String travelerUid;
    private String travelerName;
    private String travelerEmail;
    private String travelerPhone;
    private String brandUid;
    private String brandName;
    private double totalAmount;
    private String paymentId;
    private String paymentType;
    private String paymentStatus;
    private String paymentMethod;
    private String transactionId;
    private long orderDate;
    private long expectedDeliveryDate;
    private long autoConfirmDate;
    private String status;
    private String deliveryAddress;
    private String deliveryCity;
    private String deliveryPincode;
    private boolean paymentHeld;
    private boolean deliveryConfirmed;
    private boolean problemReported;
    private String problemReason;
    private String problemNotes;
    private int reviewRating;
    private String review;
    private List<Item> items = new ArrayList<>();

    public MarketplaceOrder() {}

    public String getOrderId() { return orderId; }
    public void setOrderId(String v) { orderId = v; }
    public String getTravelerUid() { return travelerUid; }
    public void setTravelerUid(String v) { travelerUid = v; }
    public String getTravelerName() { return travelerName; }
    public void setTravelerName(String v) { travelerName = v; }
    public String getTravelerEmail() { return travelerEmail; }
    public void setTravelerEmail(String v) { travelerEmail = v; }
    public String getTravelerPhone() { return travelerPhone; }
    public void setTravelerPhone(String v) { travelerPhone = v; }
    public String getBrandUid() { return brandUid; }
    public void setBrandUid(String v) { brandUid = v; }
    public String getBrandName() { return brandName; }
    public void setBrandName(String v) { brandName = v; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double v) { totalAmount = v; }
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String v) { paymentId = v; }
    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String v) { paymentType = v; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String v) { paymentStatus = v; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String v) { paymentMethod = v; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String v) { transactionId = v; }
    public long getOrderDate() { return orderDate; }
    public void setOrderDate(long v) { orderDate = v; }
    public long getExpectedDeliveryDate() { return expectedDeliveryDate; }
    public void setExpectedDeliveryDate(long v) { expectedDeliveryDate = v; }
    public long getAutoConfirmDate() { return autoConfirmDate; }
    public void setAutoConfirmDate(long v) { autoConfirmDate = v; }
    public String getStatus() { return status; }
    public void setStatus(String v) { status = v; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String v) { deliveryAddress = v; }
    public String getDeliveryCity() { return deliveryCity; }
    public void setDeliveryCity(String v) { deliveryCity = v; }
    public String getDeliveryPincode() { return deliveryPincode; }
    public void setDeliveryPincode(String v) { deliveryPincode = v; }
    public boolean isPaymentHeld() { return paymentHeld; }
    public void setPaymentHeld(boolean v) { paymentHeld = v; }
    public boolean isDeliveryConfirmed() { return deliveryConfirmed; }
    public void setDeliveryConfirmed(boolean v) { deliveryConfirmed = v; }
    public boolean isProblemReported() { return problemReported; }
    public void setProblemReported(boolean v) { problemReported = v; }
    public String getProblemReason() { return problemReason; }
    public void setProblemReason(String v) { problemReason = v; }
    public String getProblemNotes() { return problemNotes; }
    public void setProblemNotes(String v) { problemNotes = v; }
    public int getReviewRating() { return reviewRating; }
    public void setReviewRating(int v) { reviewRating = v; }
    public String getReview() { return review; }
    public void setReview(String v) { review = v; }
    public List<Item> getItems() { if (items == null) items = new ArrayList<>(); return items; }
    public void setItems(List<Item> v) { items = v == null ? new ArrayList<>() : new ArrayList<>(v); }

    public static class Item {
        private String productId;
        private String productName;
        private String brandUid;
        private String brandName;
        private String category;
        private String description;
        private String imageUrl;
        private double unitPrice;
        private double originalPrice;
        private int quantity;

        public Item() {}
        public String getProductId() { return productId; }
        public void setProductId(String v) { productId = v; }
        public String getProductName() { return productName; }
        public void setProductName(String v) { productName = v; }
        public String getBrandUid() { return brandUid; }
        public void setBrandUid(String v) { brandUid = v; }
        public String getBrandName() { return brandName; }
        public void setBrandName(String v) { brandName = v; }
        public String getCategory() { return category; }
        public void setCategory(String v) { category = v; }
        public String getDescription() { return description; }
        public void setDescription(String v) { description = v; }
        public String getImageUrl() { return imageUrl; }
        public void setImageUrl(String v) { imageUrl = v; }
        public double getUnitPrice() { return unitPrice; }
        public void setUnitPrice(double v) { unitPrice = v; }
        public double getOriginalPrice() { return originalPrice; }
        public void setOriginalPrice(double v) { originalPrice = v; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int v) { quantity = v; }
    }
}
