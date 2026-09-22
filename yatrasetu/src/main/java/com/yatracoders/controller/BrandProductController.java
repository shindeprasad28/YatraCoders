package com.yatracoders.controller;

import com.yatracoders.dao.BrandProductDao;
import com.yatracoders.model.BrandProduct;
import com.yatracoders.model.ProductStatus;

import java.util.ArrayList;
import java.util.List;

public class BrandProductController {


// =========================================================
// DAO
// =========================================================

private final BrandProductDao productDao;

// =========================================================
// CONSTRUCTOR
// =========================================================

public BrandProductController() {
    productDao = new BrandProductDao();
}

// =========================================================
// CREATE PRODUCT
// =========================================================

public boolean createProduct(
        String brandUid,
        String brandName,
        String productName,
        String category,
        String description,
        double price,
        double discountPrice,
        int stock,
        List<String> imageUrls) {

    try {

        // -------------------------------------------------
        // VALIDATION
        // -------------------------------------------------

        if (isEmpty(brandUid)
                || isEmpty(productName)
                || price < 0
                || discountPrice < 0
                || stock < 0) {

            return false;
        }

        // Discount price cannot be greater than actual price
        if (discountPrice > price && discountPrice > 0) {
            return false;
        }

        // -------------------------------------------------
        // CREATE MODEL
        // -------------------------------------------------

        BrandProduct product =
                new BrandProduct();

        product.setBrandUid(
                brandUid.trim());

        product.setBrandName(
                safe(brandName));

        product.setProductName(
                productName.trim());

        product.setCategory(
                safe(category));

        product.setDescription(
                safe(description));

        product.setPrice(
                price);

        product.setDiscountPrice(
                discountPrice);

        product.setStock(
                stock);

        product.setStatus(
                ProductStatus.DRAFT);

        product.setImageUrls(
                imageUrls == null
                        ? new ArrayList<>()
                        : imageUrls);

        long now =
                System.currentTimeMillis();

        product.setCreatedAt(now);

        product.setUpdatedAt(now);

        // -------------------------------------------------
        // SAVE TO FIRESTORE
        // -------------------------------------------------

        return productDao.createProduct(
                product);

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

// =========================================================
// CREATE PRODUCT WITH EXISTING MODEL
// =========================================================

public boolean createProduct(
        BrandProduct product) {

    try {

        if (!isValidProduct(product)) {
            return false;
        }

        if (product.getStatus() == null) {
            product.setStatus(
                    ProductStatus.DRAFT);
        }

        return productDao.createProduct(
                product);

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

// =========================================================
// GET PRODUCT BY ID
// =========================================================

public BrandProduct getProductById(
        String productId) {

    if (isEmpty(productId)) {
        return null;
    }

    return productDao.getProductById(
            productId.trim());
}

// =========================================================
// GET CURRENT BRAND PRODUCTS
// =========================================================

public List<BrandProduct> getBrandProducts(
        String brandUid) {

    if (isEmpty(brandUid)) {
        return new ArrayList<>();
    }

    return productDao.getBrandProducts(
            brandUid.trim());
}

// =========================================================
// GET ALL PUBLISHED PRODUCTS
//
// USED BY TRAVELER MARKETPLACE
// =========================================================

public List<BrandProduct> getPublishedProducts() {

    return productDao.getPublishedProducts();
}

// =========================================================
// GET PUBLISHED PRODUCTS BY CATEGORY
//
// USED BY MARKETPLACE FILTER
// =========================================================

public List<BrandProduct> getPublishedProductsByCategory(
        String category) {

    return productDao
            .getPublishedProductsByCategory(
                    category);
}

// =========================================================
// SEARCH PUBLISHED PRODUCTS
//
// USED BY TRAVELER MARKETPLACE SEARCH
// =========================================================

public List<BrandProduct> searchPublishedProducts(
        String keyword) {

    List<BrandProduct> results =
            new ArrayList<>();

    String search =
            safe(keyword)
                    .trim()
                    .toLowerCase();

    List<BrandProduct> products =
            getPublishedProducts();

    // Empty search = all products
    if (search.isEmpty()) {
        return products;
    }

    for (BrandProduct product : products) {

        String productName =
                safe(product.getProductName())
                        .toLowerCase();

        String category =
                safe(product.getCategory())
                        .toLowerCase();

        String brandName =
                safe(product.getBrandName())
                        .toLowerCase();

        String description =
                safe(product.getDescription())
                        .toLowerCase();

        if (productName.contains(search)
                || category.contains(search)
                || brandName.contains(search)
                || description.contains(search)) {

            results.add(product);
        }
    }

    return results;
}

// =========================================================
// UPDATE PRODUCT
// =========================================================

public boolean updateProduct(
        BrandProduct product) {

    try {

        if (!isValidProduct(product)
                || isEmpty(product.getProductId())) {

            return false;
        }

        // Ensure valid status
        if (product.getStatus() == null) {
            product.setStatus(
                    ProductStatus.DRAFT);
        }

        // Discount validation
        if (product.getDiscountPrice() > 0
                && product.getDiscountPrice()
                > product.getPrice()) {

            return false;
        }

        product.setUpdatedAt(
                System.currentTimeMillis());

        return productDao.updateProduct(
                product);

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

// =========================================================
// PUBLISH PRODUCT
// =========================================================

public boolean publishProduct(
        String productId) {

    try {

        if (isEmpty(productId)) {
            return false;
        }

        BrandProduct product =
                productDao.getProductById(
                        productId.trim());

        if (product == null) {
            return false;
        }

        // Product must have stock before publishing
        if (product.getStock() <= 0) {
            return false;
        }

        // Product name is required
        if (isEmpty(product.getProductName())) {
            return false;
        }

        product.setStatus(
                ProductStatus.PUBLISHED);

        product.setUpdatedAt(
                System.currentTimeMillis());

        return productDao.updateProduct(
                product);

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}


// =========================================================
// BACKWARD COMPATIBILITY CREATE PRODUCT
// =========================================================

public boolean createProduct(
        String brandUid,
        String productName,
        String category,
        String description,
        double price,
        int stock,
        String brandName,
        String imageUrl) {

    List<String> imageUrls =
            new ArrayList<>();

    if (imageUrl != null
            && !imageUrl.trim().isEmpty()) {

        imageUrls.add(imageUrl.trim());
    }

    return createProduct(
            brandUid,
            brandName,
            productName,
            category,
            description,
            price,
            0.0,
            stock,
            imageUrls);
}



// =========================================================
// UNPUBLISH PRODUCT
//
// PRODUCT WILL NO LONGER BE VISIBLE
// IN TRAVELER MARKETPLACE
// =========================================================

public boolean unpublishProduct(
        String productId) {

    if (isEmpty(productId)) {
        return false;
    }

    return productDao.unpublishProduct(
            productId.trim());
}

// =========================================================
// SAVE PRODUCT AS DRAFT
// =========================================================

public boolean saveAsDraft(
        String productId) {

    if (isEmpty(productId)) {
        return false;
    }

    return productDao.saveAsDraft(
            productId.trim());
}

// =========================================================
// DELETE PRODUCT
// =========================================================

public boolean deleteProduct(
        String productId) {

    if (isEmpty(productId)) {
        return false;
    }

    return productDao.deleteProduct(
            productId.trim());
}

// =========================================================
// UPDATE STOCK
// =========================================================

public boolean updateStock(
        String productId,
        int stock) {

    if (isEmpty(productId)
            || stock < 0) {

        return false;
    }

    return productDao.updateStock(
            productId.trim(),
            stock);
}

// =========================================================
// REDUCE STOCK
//
// USED DURING PRODUCT PURCHASE
// =========================================================

public boolean reduceStock(
        String productId,
        int quantity) {

    if (isEmpty(productId)
            || quantity <= 0) {

        return false;
    }

    return productDao.reduceStock(
            productId.trim(),
            quantity);
}

// =========================================================
// CHECK PRODUCT AVAILABILITY
// =========================================================

public boolean restoreStock(
        String productId,
        int quantity
) {
    return productDao.restoreStock(productId, quantity);
}

public boolean isProductAvailable(
        String productId,
        int quantity) {

    try {

        if (isEmpty(productId)
                || quantity <= 0) {

            return false;
        }

        BrandProduct product =
                getProductById(
                        productId);

        if (product == null) {
            return false;
        }

        return product.getStatus()
                == ProductStatus.PUBLISHED
                && product.getStock()
                >= quantity;

    } catch (Exception e) {

        return false;
    }
}

// =========================================================
// BRAND PRODUCT COUNT
// =========================================================

public int getBrandProductCount(
        String brandUid) {

    if (isEmpty(brandUid)) {
        return 0;
    }

    return productDao.getBrandProductCount(
            brandUid.trim());
}

// =========================================================
// BRAND PUBLISHED PRODUCT COUNT
// =========================================================

public int getPublishedProductCount(
        String brandUid) {

    if (isEmpty(brandUid)) {
        return 0;
    }

    return productDao.getPublishedProductCount(
            brandUid.trim());
}

// =========================================================
// VALIDATE PRODUCT
// =========================================================

private boolean isValidProduct(
        BrandProduct product) {

    if (product == null) {
        return false;
    }

    if (isEmpty(product.getBrandUid())
            || isEmpty(product.getProductName())) {

        return false;
    }

    if (product.getPrice() < 0
            || product.getDiscountPrice() < 0
            || product.getStock() < 0) {

        return false;
    }

    if (product.getDiscountPrice() > 0
            && product.getDiscountPrice()
            > product.getPrice()) {

        return false;
    }

    return true;
}

// =========================================================
// SAFE STRING
// =========================================================

private String safe(
        String value) {

    return value == null
            ? ""
            : value;
}

// =========================================================
// EMPTY CHECK
// =========================================================

private boolean isEmpty(
        String value) {

    return value == null
            || value.trim().isEmpty();
}


}
