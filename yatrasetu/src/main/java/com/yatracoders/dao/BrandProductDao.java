package com.yatracoders.dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.BrandProduct;
import com.yatracoders.model.ProductStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BrandProductDao {


// =========================================================
// FIRESTORE COLLECTION
// =========================================================

private static final String COLLECTION_NAME = "brand_products";

private final Firestore firestore;

// =========================================================
// CONSTRUCTOR
// =========================================================

public BrandProductDao() {
    firestore = FirebaseConfig.getFirebaseStore();
}

// =========================================================
// CREATE PRODUCT
// =========================================================

public boolean createProduct(BrandProduct product) {

    try {

        if (product == null) {
            return false;
        }

        if (product.getProductId() == null
                || product.getProductId().trim().isEmpty()) {

            product.setProductId(
                    UUID.randomUUID().toString());
        }

        if (product.getStatus() == null) {
            product.setStatus(ProductStatus.DRAFT);
        }

        long now = System.currentTimeMillis();

        if (product.getCreatedAt() <= 0) {
            product.setCreatedAt(now);
        }

        product.setUpdatedAt(now);

        DocumentReference document =
                firestore
                        .collection(COLLECTION_NAME)
                        .document(product.getProductId());

        ApiFuture<WriteResult> future =
                document.set(product);

        future.get();

        return true;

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

    try {

        if (productId == null
                || productId.trim().isEmpty()) {

            return null;
        }

        DocumentSnapshot document =
                firestore
                        .collection(COLLECTION_NAME)
                        .document(productId)
                        .get()
                        .get();

        if (!document.exists()) {
            return null;
        }

        BrandProduct product =
                document.toObject(
                        BrandProduct.class);

        if (product != null
                && (product.getProductId() == null
                || product.getProductId().trim().isEmpty())) {

            product.setProductId(
                    document.getId());
        }

        return product;

    } catch (Exception e) {

        e.printStackTrace();

        return null;
    }
}

// =========================================================
// GET ALL PRODUCTS OF A BRAND
// =========================================================

public List<BrandProduct> getBrandProducts(
        String brandUid) {

    List<BrandProduct> products =
            new ArrayList<>();

    try {

        if (brandUid == null
                || brandUid.trim().isEmpty()) {

            return products;
        }

        CollectionReference collection =
                firestore.collection(
                        COLLECTION_NAME);

        ApiFuture<QuerySnapshot> future =
                collection
                        .whereEqualTo(
                                "brandUid",
                                brandUid)
                        .get();

        List<QueryDocumentSnapshot> documents =
                future.get()
                        .getDocuments();

        for (QueryDocumentSnapshot document
                : documents) {

            BrandProduct product =
                    document.toObject(
                            BrandProduct.class);

            if (product == null) {
                continue;
            }

            if (product.getProductId() == null
                    || product.getProductId()
                    .trim()
                    .isEmpty()) {

                product.setProductId(
                        document.getId());
            }

            products.add(product);
        }

        products.sort(
                (p1, p2) -> Long.compare(
                        p2.getUpdatedAt(),
                        p1.getUpdatedAt()));

    } catch (Exception e) {

        e.printStackTrace();
    }

    return products;
}

// =========================================================
// GET ALL PUBLISHED PRODUCTS
//
// THIS METHOD IS USED BY
// TRAVELER MARKETPLACE
// =========================================================

public List<BrandProduct> getPublishedProducts() {

    List<BrandProduct> products =
            new ArrayList<>();

    try {

        CollectionReference collection =
                firestore.collection(
                        COLLECTION_NAME);

        ApiFuture<QuerySnapshot> future =
                collection
                        .whereEqualTo(
                                "status",
                                ProductStatus.PUBLISHED.name())
                        .get();

        List<QueryDocumentSnapshot> documents =
                future.get()
                        .getDocuments();

        for (QueryDocumentSnapshot document
                : documents) {

            BrandProduct product =
                    document.toObject(
                            BrandProduct.class);

            if (product == null) {
                continue;
            }

            if (product.getProductId() == null
                    || product.getProductId()
                    .trim()
                    .isEmpty()) {

                product.setProductId(
                        document.getId());
            }

            /*
             * Additional safety check.
             * Only published products with
             * available stock are returned
             * to Traveler Marketplace.
             */
            if (product.getStatus()
                    == ProductStatus.PUBLISHED
                    && product.getStock() > 0) {

                products.add(product);
            }
        }

        products.sort(
                (p1, p2) -> Long.compare(
                        p2.getCreatedAt(),
                        p1.getCreatedAt()));

    } catch (Exception e) {

        e.printStackTrace();
    }

    return products;
}

// =========================================================
// GET PUBLISHED PRODUCTS BY CATEGORY
//
// OPTIONAL METHOD FOR MARKETPLACE FILTERS
// =========================================================

public List<BrandProduct> getPublishedProductsByCategory(
        String category) {

    List<BrandProduct> products =
            new ArrayList<>();

    try {

        if (category == null
                || category.trim().isEmpty()
                || "All".equalsIgnoreCase(
                        category.trim())) {

            return getPublishedProducts();
        }

        ApiFuture<QuerySnapshot> future =
                firestore
                        .collection(COLLECTION_NAME)
                        .whereEqualTo(
                                "status",
                                ProductStatus.PUBLISHED.name())
                        .whereEqualTo(
                                "category",
                                category.trim())
                        .get();

        List<QueryDocumentSnapshot> documents =
                future.get()
                        .getDocuments();

        for (QueryDocumentSnapshot document
                : documents) {

            BrandProduct product =
                    document.toObject(
                            BrandProduct.class);

            if (product == null) {
                continue;
            }

            if (product.getProductId() == null
                    || product.getProductId()
                    .trim()
                    .isEmpty()) {

                product.setProductId(
                        document.getId());
            }

            if (product.getStock() > 0) {
                products.add(product);
            }
        }

        products.sort(
                (p1, p2) -> Long.compare(
                        p2.getCreatedAt(),
                        p1.getCreatedAt()));

    } catch (Exception e) {

        e.printStackTrace();
    }

    return products;
}

// =========================================================
// UPDATE PRODUCT
// =========================================================

public boolean updateProduct(
        BrandProduct product) {

    try {

        if (product == null
                || product.getProductId() == null
                || product.getProductId()
                .trim()
                .isEmpty()) {

            return false;
        }

        product.setUpdatedAt(
                System.currentTimeMillis());

        firestore
                .collection(COLLECTION_NAME)
                .document(product.getProductId())
                .set(product)
                .get();

        return true;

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

        BrandProduct product =
                getProductById(productId);

        if (product == null) {
            return false;
        }

        product.setStatus(
                ProductStatus.PUBLISHED);

        product.setUpdatedAt(
                System.currentTimeMillis());

        return updateProduct(product);

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

// =========================================================
// UNPUBLISH PRODUCT
// =========================================================

public boolean unpublishProduct(
        String productId) {

    try {

        BrandProduct product =
                getProductById(productId);

        if (product == null) {
            return false;
        }

        product.setStatus(
                ProductStatus.UNPUBLISHED);

        product.setUpdatedAt(
                System.currentTimeMillis());

        return updateProduct(product);

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

// =========================================================
// SAVE AS DRAFT
// =========================================================

public boolean saveAsDraft(
        String productId) {

    try {

        BrandProduct product =
                getProductById(productId);

        if (product == null) {
            return false;
        }

        product.setStatus(
                ProductStatus.DRAFT);

        product.setUpdatedAt(
                System.currentTimeMillis());

        return updateProduct(product);

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

// =========================================================
// DELETE PRODUCT
// =========================================================

public boolean deleteProduct(
        String productId) {

    try {

        if (productId == null
                || productId.trim().isEmpty()) {

            return false;
        }

        firestore
                .collection(COLLECTION_NAME)
                .document(productId)
                .delete()
                .get();

        return true;

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

// =========================================================
// UPDATE STOCK
// =========================================================

public boolean updateStock(
        String productId,
        int stock) {

    try {

        if (productId == null
                || productId.trim().isEmpty()
                || stock < 0) {

            return false;
        }

        BrandProduct product =
                getProductById(productId);

        if (product == null) {
            return false;
        }

        product.setStock(stock);

        product.setUpdatedAt(
                System.currentTimeMillis());

        return updateProduct(product);

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

// =========================================================
// REDUCE STOCK
//
// CAN BE USED WHEN TRAVELER BUYS PRODUCT
// =========================================================

public boolean restoreStock(
        String productId,
        int quantity
) {
    try {
        if (productId == null || productId.trim().isEmpty() || quantity <= 0) return false;
        DocumentReference ref = firestore.collection(COLLECTION_NAME).document(productId.trim());
        DocumentSnapshot snap = ref.get().get();
        if (!snap.exists()) return false;
        BrandProduct p = snap.toObject(BrandProduct.class);
        if (p == null) return false;
        p.setProductId(productId.trim());
        p.setStock(Math.max(0, p.getStock()) + quantity);
        p.setUpdatedAt(System.currentTimeMillis());
        ref.set(p).get();
        return true;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

public boolean reduceStock(
        String productId,
        int quantity) {

    try {

        if (quantity <= 0) {
            return false;
        }

        BrandProduct product =
                getProductById(productId);

        if (product == null) {
            return false;
        }

        if (product.getStock() < quantity) {
            return false;
        }

        product.setStock(
                product.getStock() - quantity);

        product.setUpdatedAt(
                System.currentTimeMillis());

        return updateProduct(product);

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

// =========================================================
// COUNT BRAND PRODUCTS
// =========================================================

public int getBrandProductCount(
        String brandUid) {

    return getBrandProducts(
            brandUid).size();
}

// =========================================================
// COUNT PUBLISHED PRODUCTS OF BRAND
// =========================================================

public int getPublishedProductCount(
        String brandUid) {

    int count = 0;

    List<BrandProduct> products =
            getBrandProducts(
                    brandUid);

    for (BrandProduct product : products) {

        if (product.getStatus()
                == ProductStatus.PUBLISHED) {

            count++;
        }
    }

    return count;
}


}
