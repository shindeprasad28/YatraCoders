package com.yatracoders.controller;

import com.yatracoders.dao.MarketplaceOrderDao;
import com.yatracoders.model.MarketplaceOrder;

import java.util.List;

public class MarketplaceOrderController {
    private final MarketplaceOrderDao dao = new MarketplaceOrderDao();

    public boolean createOrder(MarketplaceOrder order) { return dao.createOrder(order); }
    public MarketplaceOrder getOrderById(String orderId) { return dao.getOrderById(orderId); }
    public List<MarketplaceOrder> getOrdersByTravelerUid(String uid) { return dao.getOrdersByTravelerUid(uid); }
    public List<MarketplaceOrder> getOrdersByBrandUid(String uid) { return dao.getOrdersByBrandUid(uid); }
    public List<MarketplaceOrder> getAllOrders() { return dao.getAllOrders(); }
    public boolean updateOrder(MarketplaceOrder order) { return dao.updateOrder(order); }

    public boolean updateAutomaticStatus(MarketplaceOrder order) {
        if (order == null) return false;
        long now = System.currentTimeMillis();
        boolean changed = false;
        if (order.isDeliveryConfirmed()) {
            if (order.isPaymentHeld()) { order.setPaymentHeld(false); changed = true; }
            if (!"COMPLETED".equalsIgnoreCase(order.getStatus())) { order.setStatus("COMPLETED"); changed = true; }
        } else if (order.getAutoConfirmDate() > 0 && now >= order.getAutoConfirmDate() && order.isPaymentHeld()) {
            order.setDeliveryConfirmed(true);
            order.setPaymentHeld(false);
            order.setStatus("COMPLETED");
            changed = true;
        } else if (order.getExpectedDeliveryDate() > 0 && now >= order.getExpectedDeliveryDate()
                && "CONFIRMED".equalsIgnoreCase(order.getStatus())) {
            order.setStatus("DELIVERED");
            changed = true;
        }
        return changed && dao.updateOrder(order);
    }
}
