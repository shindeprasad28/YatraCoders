package com.yatracoders.model;

import java.util.ArrayList;
import java.util.List;

public class BrandProduct {


// =========================================================
// PRODUCT DETAILS
// =========================================================

private String productId;

private String brandUid;

private String brandName;

private String productName;

private String category;

private String description;

// =========================================================
// PRICE / STOCK
// =========================================================

private double price;

private double discountPrice;

private int stock;

// =========================================================
// STATUS
// =========================================================

private ProductStatus status;

// =========================================================
// IMAGES
// =========================================================

private List<String> imageUrls;

// =========================================================
// DATE
// =========================================================

private long createdAt;

private long updatedAt;

// =========================================================
// EMPTY CONSTRUCTOR
// REQUIRED FOR FIRESTORE
// =========================================================

public BrandProduct() {

    this.imageUrls = new ArrayList<>();

    this.status = ProductStatus.DRAFT;

    this.createdAt = System.currentTimeMillis();

    this.updatedAt = System.currentTimeMillis();
}

// =========================================================
// FULL CONSTRUCTOR
// =========================================================

public BrandProduct(
        String productId,
        String brandUid,
        String brandName,
        String productName,
        String category,
        String description,
        double price,
        double discountPrice,
        int stock,
        ProductStatus status,
        List<String> imageUrls,
        long createdAt,
        long updatedAt) {

    this.productId = productId;
    this.brandUid = brandUid;
    this.brandName = brandName;
    this.productName = productName;
    this.category = category;
    this.description = description;
    this.price = price;
    this.discountPrice = discountPrice;
    this.stock = stock;
    this.status = status;
    this.imageUrls = imageUrls == null
            ? new ArrayList<>()
            : new ArrayList<>(imageUrls);
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
}
// =========================================================
// BACKWARD COMPATIBILITY - SINGLE IMAGE URL
// USED BY EXISTING BRAND PRODUCTS VIEW
// =========================================================

public String getImageUrl() {

    return getPrimaryImageUrl();
}

public void setImageUrl(String imageUrl) {

    this.imageUrls = new ArrayList<>();

    if (imageUrl != null
            && !imageUrl.trim().isEmpty()) {

        this.imageUrls.add(imageUrl.trim());
    }

    this.updatedAt = System.currentTimeMillis();
}

// =========================================================
// GETTERS AND SETTERS
// =========================================================

public String getProductId() {
    return productId;
}

public void setProductId(String productId) {
    this.productId = productId;
}

public String getBrandUid() {
    return brandUid;
}

public void setBrandUid(String brandUid) {
    this.brandUid = brandUid;
}

public String getBrandName() {
    return brandName;
}

public void setBrandName(String brandName) {
    this.brandName = brandName;
}

public String getProductName() {
    return productName;
}

public void setProductName(String productName) {
    this.productName = productName;
}

public String getCategory() {
    return category;
}

public void setCategory(String category) {
    this.category = category;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

public double getPrice() {
    return price;
}

public void setPrice(double price) {
    this.price = price;
    this.updatedAt = System.currentTimeMillis();
}

public double getDiscountPrice() {
    return discountPrice;
}

public void setDiscountPrice(double discountPrice) {
    this.discountPrice = discountPrice;
    this.updatedAt = System.currentTimeMillis();
}

public int getStock() {
    return stock;
}

public void setStock(int stock) {
    this.stock = stock;
    this.updatedAt = System.currentTimeMillis();
}

public ProductStatus getStatus() {
    return status;
}

public void setStatus(ProductStatus status) {

    this.status = status == null
            ? ProductStatus.DRAFT
            : status;

    this.updatedAt = System.currentTimeMillis();
}

public List<String> getImageUrls() {

    if (imageUrls == null) {
        imageUrls = new ArrayList<>();
    }

    return imageUrls;
}

public void setImageUrls(List<String> imageUrls) {

    this.imageUrls = imageUrls == null
            ? new ArrayList<>()
            : new ArrayList<>(imageUrls);

    this.updatedAt = System.currentTimeMillis();
}

public long getCreatedAt() {
    return createdAt;
}

public void setCreatedAt(long createdAt) {
    this.createdAt = createdAt;
}

public long getUpdatedAt() {
    return updatedAt;
}

public void setUpdatedAt(long updatedAt) {
    this.updatedAt = updatedAt;
}

// =========================================================
// HELPER METHODS
// =========================================================

public boolean isPublished() {
    return status == ProductStatus.PUBLISHED;
}

public boolean isInStock() {
    return stock > 0;
}

public String getPrimaryImageUrl() {

    if (imageUrls != null && !imageUrls.isEmpty()) {

        String url = imageUrls.get(0);

        if (url != null && !url.trim().isEmpty()) {
            return url.trim();
        }
    }

    return "";
}

public double getFinalPrice() {

    if (discountPrice > 0 && discountPrice < price) {
        return discountPrice;
    }

    return price;
}


}
