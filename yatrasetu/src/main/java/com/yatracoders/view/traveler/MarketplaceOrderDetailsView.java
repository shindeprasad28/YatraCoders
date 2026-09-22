package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.model.MarketplaceOrder;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class MarketplaceOrderDetailsView {
    private static final String BG = Sidebar.BG;
    private static final String CARD = Sidebar.CARD;
    private static final String BORDER = Sidebar.BORDER;
    private static final String WHITE = Sidebar.WHITE;
    private static final String TEXT = Sidebar.TEXT;
    private static final String MUTED = Sidebar.MUTED;
    private static final String GREEN = Sidebar.GREEN;
    private static final String ORANGE = Sidebar.ORANGE;

    private final MarketplaceOrder order;
    private final Runnable back;

    public MarketplaceOrderDetailsView(MarketplaceOrder order, Runnable back) {
        this.order = order;
        this.back = back;
    }

    public Scene getScene() {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(key -> {
            if ("Marketplace".equals(key) && back != null)
                back.run();
            else if ("Logout".equals(key))
                Login.logout();
        });
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Traveler", "Marketplace"));
        root.setTop(new TopBar().createTopBar(holder, "Order Details", "View your marketplace order information"));

        VBox page = new VBox(14);
        page.setPadding(new Insets(24, 30, 40, 30));
        if (order == null) {
            page.getChildren().add(label("Order not found.", 16, MUTED, false));
        } else {
            page.getChildren().addAll(
                    label("Order " + safe(order.getOrderId(), "N/A"), 25, WHITE, true),
                    card("PRODUCT", productSummary()),
                    card("PAYMENT", "Status: " + safe(order.getPaymentStatus(), "PAID") + "\nMethod: "
                            + safe(order.getPaymentMethod(), "N/A") + "\nTransaction: "
                            + safe(order.getTransactionId(), "N/A") + "\nAmount: " + money(order.getTotalAmount())),
                    card("CUSTOMER",
                            "Name: " + safe(order.getTravelerName(), "Traveler") + "\nEmail: "
                                    + safe(order.getTravelerEmail(), "N/A") + "\nPhone: "
                                    + safe(order.getTravelerPhone(), "N/A")),
                    card("DELIVERY", "Address: " + safe(order.getDeliveryAddress(), "N/A") + "\nCity: "
                            + safe(order.getDeliveryCity(), "N/A") + "\nPIN: " + safe(order.getDeliveryPincode(), "N/A")
                            + "\nExpected: " + date(order.getExpectedDeliveryDate())),
                    card("STATUS", "Order Status: " + safe(order.getStatus(), "CONFIRMED") + "\nPayment Held: "
                            + order.isPaymentHeld() + "\nDelivery Confirmed: " + order.isDeliveryConfirmed()));
        }
        Button b = new Button("← Back to My Orders");
        b.setStyle("-fx-background-color:transparent;-fx-border-color:" + GREEN + ";-fx-text-fill:" + GREEN
                + ";-fx-border-radius:8;-fx-background-radius:8;-fx-padding:9 14;-fx-font-weight:bold;");
        b.setOnAction(e -> {
            if (back != null)
                back.run();
        });
        page.getChildren().add(b);
        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background-color:transparent;-fx-background:transparent;-fx-border-color:transparent;");
        root.setCenter(scroll);
        return new Scene(root, HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());
    }

    private String productSummary() {
        if (order.getItems().isEmpty())
            return "No product details available.";
        StringBuilder sb = new StringBuilder();
        for (MarketplaceOrder.Item item : order.getItems()) {
            sb.append(safe(item.getProductName(), "Product")).append("\n")
                    .append("Qty: ").append(item.getQuantity()).append("   Price: ").append(money(item.getUnitPrice()))
                    .append("\n")
                    .append("Brand: ").append(safe(item.getBrandName(), "Brand")).append("\n\n");
        }
        return sb.toString().trim();
    }

    private VBox card(String title, String text) {
        VBox b = new VBox(8);
        b.setPadding(new Insets(18));
        b.setStyle("-fx-background-color:" + CARD + ";-fx-background-radius:16;-fx-border-color:" + BORDER
                + ";-fx-border-radius:16;");
        b.getChildren().addAll(label(title, 10, MUTED, true), label(text, 13, TEXT, false));
        return b;
    }

    private Label label(String t, double s, String c, boolean bold) {
        Label l = new Label(t == null ? "" : t);
        l.setWrapText(true);
        l.setStyle("-fx-text-fill:" + c + ";-fx-font-size:" + s + "px;" + (bold ? "-fx-font-weight:bold;" : ""));
        return l;
    }

    private String safe(String v, String f) {
        return v == null || v.trim().isEmpty() ? f : v.trim();
    }

    private String money(double v) {
        return String.format(java.util.Locale.ENGLISH, "₹%,.2f", v);
    }

    private String date(long m) {
        return m <= 0 ? "-" : new java.text.SimpleDateFormat("dd MMM yyyy").format(new java.util.Date(m));
    }
}
