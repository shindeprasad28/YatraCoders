package com.yatracoders.model;

public class Brand {

    // =========================================================
    // BASIC IDENTITY
    // =========================================================

    private String uid;

    private String businessName;
    private String contactName;
    private String email;
    private String phone;
    private String location;
    private String description;

    // =========================================================
    // BRAND DETAILS
    // =========================================================

    private String industry;
    private String brandCategory;
    private String website;
    private String registrationNumber;
    private String partnershipFocus;

    // =========================================================
    // PROFILE
    // =========================================================

    private String profileImageUrl;

    // =========================================================
    // PAYMENT DETAILS
    // =========================================================

    private String accountHolderName;
    private String bankName;
    private String accountNumber;
    private String ifscCode;
    private String upiId;
    private String paymentStatus;

    // =========================================================
    // ACCOUNT
    // =========================================================

    private UserRole role;
    private AccountStatus status;

    private boolean verifiedByAdmin;

    private long createdAt;
    private long updatedAt;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public Brand() {

        this.role = UserRole.BRAND;
        this.status = AccountStatus.PENDING;
        this.verifiedByAdmin = false;
        this.paymentStatus = "Pending";
        this.createdAt = 0L;
        this.updatedAt = 0L;
    }

    // =========================================================
    // UID
    // =========================================================

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    // =========================================================
    // BUSINESS NAME
    // =========================================================

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    // =========================================================
    // CONTACT NAME
    // =========================================================

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    // =========================================================
    // EMAIL
    // =========================================================

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // =========================================================
    // PHONE
    // =========================================================

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // =========================================================
    // LOCATION
    // =========================================================

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // =========================================================
    // DESCRIPTION
    // =========================================================

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // =========================================================
    // INDUSTRY
    // =========================================================

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    // =========================================================
    // BRAND CATEGORY
    // =========================================================

    public String getBrandCategory() {
        return brandCategory;
    }

    public void setBrandCategory(String brandCategory) {
        this.brandCategory = brandCategory;
    }

    // =========================================================
    // WEBSITE
    // =========================================================

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    // =========================================================
    // REGISTRATION NUMBER
    // =========================================================

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    // =========================================================
    // PARTNERSHIP FOCUS
    // =========================================================

    public String getPartnershipFocus() {
        return partnershipFocus;
    }

    public void setPartnershipFocus(String partnershipFocus) {
        this.partnershipFocus = partnershipFocus;
    }

    // =========================================================
    // PROFILE IMAGE
    // =========================================================

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    // =========================================================
    // ACCOUNT HOLDER
    // =========================================================

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    // =========================================================
    // BANK NAME
    // =========================================================

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    // =========================================================
    // ACCOUNT NUMBER
    // =========================================================

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    // =========================================================
    // IFSC CODE
    // =========================================================

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    // =========================================================
    // UPI ID
    // =========================================================

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    // =========================================================
    // PAYMENT STATUS
    // =========================================================

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    // =========================================================
    // ROLE
    // =========================================================

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    // =========================================================
    // STATUS
    // =========================================================

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    // =========================================================
    // VERIFIED
    // =========================================================

    public boolean isVerifiedByAdmin() {
        return verifiedByAdmin;
    }

    public void setVerifiedByAdmin(boolean verifiedByAdmin) {
        this.verifiedByAdmin = verifiedByAdmin;
    }

    // =========================================================
    // CREATED AT
    // =========================================================

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    // =========================================================
    // UPDATED AT
    // =========================================================

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }
}