package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.MarketplaceOrder;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MarketplaceOrderDao {
    private static final String COLLECTION = "marketplace_orders";
    private final Firestore db = FirebaseConfig.getFirebaseStore();

    public boolean createOrder(MarketplaceOrder order) {
        try {
            if (order == null || blank(order.getOrderId()) || blank(order.getTravelerUid())) return false;
            DocumentReference ref = db.collection(COLLECTION).document(order.getOrderId().trim());
            ref.set(order).get();
            return ref.get().get().exists();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public MarketplaceOrder getOrderById(String orderId) {
        try {
            if (blank(orderId)) return null;
            DocumentSnapshot snap = db.collection(COLLECTION).document(orderId.trim()).get().get();
            if (!snap.exists()) return null;
            MarketplaceOrder order = snap.toObject(MarketplaceOrder.class);
            if (order != null && blank(order.getOrderId())) order.setOrderId(snap.getId());
            return order;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<MarketplaceOrder> getOrdersByTravelerUid(String uid) {
        return getByField("travelerUid", uid);
    }

    public List<MarketplaceOrder> getOrdersByBrandUid(String uid) {
        return getByField("brandUid", uid);
    }

    public List<MarketplaceOrder> getAllOrders() {
        List<MarketplaceOrder> result = new ArrayList<>();
        try {
            QuerySnapshot snap = db.collection(COLLECTION).get().get();
            for (QueryDocumentSnapshot doc : snap.getDocuments()) {
                MarketplaceOrder order = doc.toObject(MarketplaceOrder.class);
                if (order != null) {
                    if (blank(order.getOrderId())) order.setOrderId(doc.getId());
                    result.add(order);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sort(result);
        return result;
    }

    public boolean updateOrder(MarketplaceOrder order) {
        try {
            if (order == null || blank(order.getOrderId())) return false;
            db.collection(COLLECTION).document(order.getOrderId().trim()).set(order).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private List<MarketplaceOrder> getByField(String field, String value) {
        List<MarketplaceOrder> result = new ArrayList<>();
        try {
            if (blank(value)) return result;
            QuerySnapshot snap = db.collection(COLLECTION)
                    .whereEqualTo(field, value.trim())
                    .get().get();
            for (QueryDocumentSnapshot doc : snap.getDocuments()) {
                MarketplaceOrder order = doc.toObject(MarketplaceOrder.class);
                if (order != null) {
                    if (blank(order.getOrderId())) order.setOrderId(doc.getId());
                    result.add(order);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sort(result);
        return result;
    }

    private void sort(List<MarketplaceOrder> orders) {
        orders.sort(Comparator.comparingLong(MarketplaceOrder::getOrderDate).reversed());
    }

    private boolean blank(String s) { return s == null || s.trim().isEmpty(); }
}
