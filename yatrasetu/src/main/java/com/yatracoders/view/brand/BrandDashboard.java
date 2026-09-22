package com.yatracoders.view.brand;

import com.yatracoders.view.HomeStage;

import com.google.cloud.firestore.ListenerRegistration;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.controller.BrandProductController;
import com.yatracoders.controller.MarketplaceOrderController;
import com.yatracoders.dao.RealtimeChatDao;
import com.yatracoders.model.BrandProduct;
import com.yatracoders.model.ChatConversation;
import com.yatracoders.model.MarketplaceOrder;
import com.yatracoders.model.ProductStatus;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Brand dashboard backed by the existing YatraSetu Brand features.
 *
 * Live data sources:
 * - Brand products
 * - Marketplace orders belonging to the logged-in brand
 * - Unique buyers
 * - Units sold
 * - Revenue
 * - Brand chat conversations
 * - Recent marketplace activity
 *
 * The dashboard refreshes automatically every 5 seconds and also exposes
 * manual Refresh through the top content area.
 */
public class BrandDashboard {

    private static final String BG = Sidebar.BG;
    private static final String CARD = Sidebar.CARD;
    private static final String BORDER = Sidebar.BORDER;
    private static final String WHITE = Sidebar.WHITE;
    private static final String TEXT = Sidebar.TEXT;
    private static final String MUTED = Sidebar.MUTED;
    private static final String ORANGE = Sidebar.ORANGE;
    private static final String GREEN = "#39E86A";

    private final BrandProductController productController = new BrandProductController();
    private final MarketplaceOrderController orderController = new MarketplaceOrderController();
    private final RealtimeChatDao chatDao = new RealtimeChatDao();

    private Scene scene;
    private BorderPane root;
    private VBox contentHost;
    private Timeline refreshTimeline;
    private ListenerRegistration orderListener;

    public Scene getBrandDashboardScene(Runnable callback) {
        stopLiveUpdates();

        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(this::navigate);

        root = new BorderPane();
        root.setStyle("-fx-background-color:" + BG + ";");

        root.setLeft(new Sidebar().createSidebar(holder, "Brand", "Dashboard"));
        root.setTop(new TopBar().createTopBar(
                holder,
                "Brand Dashboard",
                "Manage your products and collaborations"
        ));

        contentHost = new VBox();
        contentHost.setFillWidth(true);
        contentHost.setStyle("-fx-background-color:" + BG + ";");

        ScrollPane scroll = new ScrollPane(contentHost);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(false);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setPannable(true);
        scroll.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-background:" + BG + ";" +
                "-fx-border-color:transparent;"
        );

        root.setCenter(scroll);

        double width = HomeStage.homeStage == null ? 1400 : HomeStage.homeStage.getWidth();
        double height = HomeStage.homeStage == null ? 850 : HomeStage.homeStage.getHeight();
        if (width <= 0) width = 1400;
        if (height <= 0) height = 850;

        scene = new Scene(root, width, height);

        refreshDashboardNow();
        startLiveUpdates();

        return scene;
    }

    private void startLiveUpdates() {
        refreshTimeline = new Timeline(
                new KeyFrame(Duration.seconds(5), this::handleLiveRefresh)
        );
        refreshTimeline.setCycleCount(Timeline.INDEFINITE);
        refreshTimeline.play();

        startOrderListener();
    }

    private void handleLiveRefresh(ActionEvent ignored) {
        refreshDashboardNow();
    }

    private void startOrderListener() {
        String brandUid = getCurrentBrandUid();
        if (brandUid.isBlank()) return;

        try {
            orderListener = FirebaseConfig.getFirebaseStore()
                    .collection("marketplace_orders")
                    .addSnapshotListener((snapshot, error) -> {
                        if (error != null) {
                            return;
                        }
                        javafx.application.Platform.runLater(this::refreshDashboardNow);
                    });
        } catch (Exception ignored) {
            // The 5-second polling remains active even when a listener cannot be created.
        }
    }

    private void stopLiveUpdates() {
        if (refreshTimeline != null) {
            refreshTimeline.stop();
            refreshTimeline = null;
        }

        if (orderListener != null) {
            try {
                orderListener.remove();
            } catch (Exception ignored) {
                // Ignore cleanup failures.
            }
            orderListener = null;
        }
    }

    private void refreshDashboardNow() {
        if (contentHost == null) return;

        final DashboardData data = loadDashboardData();
        final VBox updated = createContent(data);
        contentHost.getChildren().setAll(updated);
    }

    private DashboardData loadDashboardData() {
        DashboardData data = new DashboardData();

        String brandUid = getCurrentBrandUid();
        if (brandUid.isBlank()) return data;

        try {
            List<BrandProduct> brandProducts = productController.getBrandProducts(brandUid);
            if (brandProducts != null) {
                data.totalProducts = brandProducts.size();
                for (BrandProduct product : brandProducts) {
                    if (product != null && product.getStatus() == ProductStatus.PUBLISHED) {
                        data.publishedProducts++;
                    }
                }
            }
        } catch (Exception ignored) {
            // Keep zero values when the product service is temporarily unavailable.
        }

        try {
            List<MarketplaceOrder> orders = orderController.getOrdersByBrandUid(brandUid);
            if (orders != null) {
                data.orders.addAll(orders);
            }
        } catch (Exception ignored) {
            // Keep an empty order list when Firestore is temporarily unavailable.
        }

        for (MarketplaceOrder order : data.orders) {
            if (order == null) continue;

            data.orderCount++;
            data.revenue += calculateBrandOrderRevenue(order, brandUid);

            for (MarketplaceOrder.Item item : order.getItems()) {
                if (item == null) continue;
                if (brandUid.equals(safe(item.getBrandUid()))
                        || brandUid.equals(safe(order.getBrandUid()))) {
                    data.unitsSold += Math.max(0, item.getQuantity());
                }
            }

            String travelerUid = safe(order.getTravelerUid());
            if (!travelerUid.isBlank()) {
                data.uniqueBuyerUids.add(travelerUid);
            }
        }

        try {
            List<ChatConversation> conversations = chatDao.getConversationsForUser(brandUid);
            if (conversations != null) {
                data.conversationCount = conversations.size();
                data.conversations.addAll(conversations);
            }
        } catch (Exception ignored) {
            // Keep zero conversation count when chat data is unavailable.
        }

        data.notifications = countNotificationDocuments(brandUid);
        return data;
    }

    private long countNotificationDocuments(String brandUid) {
        // Do not depend on the optional Notification model/classes.
        // The existing project already uses Firestore and may contain different
        // notification document shapes. This count therefore stays conservative:
        // it is only reported when the collection can be queried safely.
        try {
            return FirebaseConfig.getFirebaseStore()
                    .collection("notifications")
                    .whereEqualTo("recipientUid", brandUid)
                    .get()
                    .get()
                    .getDocuments()
                    .size();
        } catch (Exception ignored) {
            return 0L;
        }
    }

    private double calculateBrandOrderRevenue(MarketplaceOrder order, String brandUid) {
        double total = 0;

        for (MarketplaceOrder.Item item : order.getItems()) {
            if (item == null) continue;

            boolean belongsToBrand = brandUid.equals(safe(item.getBrandUid()))
                    || brandUid.equals(safe(order.getBrandUid()));

            if (!belongsToBrand) continue;

            total += item.getUnitPrice() * Math.max(0, item.getQuantity());
        }

        return total;
    }

    private VBox createContent(final DashboardData data) {
        VBox content = new VBox(22);
        content.setPadding(new Insets(24, 28, 40, 28));
        content.setFillWidth(true);
        content.setStyle("-fx-background-color:" + BG + ";");

        HBox welcomeHeader = new HBox(20);
        welcomeHeader.setAlignment(Pos.CENTER_LEFT);

        VBox welcomeText = new VBox(6);
        welcomeText.getChildren().addAll(
                label("Welcome back!", 28, WHITE, true),
                label(
                        "Track your brand performance, manage products and connect with travel partners.",
                        13,
                        MUTED,
                        false
                )
        );

        Region welcomeSpacer = new Region();
        HBox.setHgrow(welcomeSpacer, Priority.ALWAYS);

        Button refresh = outlineButton("↻ Refresh");
        refresh.setOnAction(e -> refreshDashboardNow());

        welcomeHeader.getChildren().addAll(
                welcomeText,
                welcomeSpacer,
                refresh
        );

        HBox summary = new HBox(14);
        summary.setAlignment(Pos.CENTER_LEFT);
        summary.getChildren().addAll(
                createSummaryCard(
                        String.valueOf(data.totalProducts),
                        "Products",
                        data.publishedProducts + " Published",
                        "📦",
                        ORANGE
                ),
                createSummaryCard(
                        String.valueOf(data.orderCount),
                        "Orders",
                        "Marketplace orders",
                        "🛒",
                        GREEN
                ),
                createSummaryCard(
                        money(data.revenue),
                        "Revenue",
                        "Product sales",
                        "₹",
                        ORANGE
                ),
                createSummaryCard(
                        String.valueOf(data.uniqueBuyerUids.size()),
                        "Buyers",
                        data.unitsSold + " Units Sold",
                        "👥",
                        GREEN
                )
        );

        for (Node node : summary.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }

        VBox quickSection = new VBox(12);
        quickSection.getChildren().add(
                sectionTitle(
                        "Quick Actions",
                        "Manage your brand activities from one place"
                )
        );

        FlowPane quickActions = new FlowPane();
        quickActions.setHgap(25);
        quickActions.setVgap(14);
        quickActions.getChildren().addAll(
                createQuickActionCard(
                        "📦",
                        "Products",
                        "Manage marketplace products",
                        this::openProducts
                ),
                createQuickActionCard(
                        "🤝",
                        "Find Partners",
                        "Explore organizers and partners",
                        this::openExplore
                ),
                createQuickActionCard(
                        "💬",
                        "Messages",
                        data.conversationCount + " active conversations",
                        this::openChat
                ),

                createQuickActionCard(
                        "🛟",
                        "Support",
                        "Open brand support requests",
                        this::openSupport
                )
        );
        quickSection.getChildren().add(quickActions);

        HBox lowerSection = new HBox(18);
        lowerSection.setAlignment(Pos.TOP_LEFT);

        VBox recentActivity = createRecentActivityCard(data);
        HBox.setHgrow(recentActivity, Priority.ALWAYS);
        lowerSection.getChildren().add(recentActivity);

        VBox performance = createPerformanceCard(data);

        content.getChildren().addAll(
                welcomeHeader,
                summary,
                quickSection,
                lowerSection,
                performance
        );

        return content;
    }

    private VBox createSummaryCard(
            String value,
            String title,
            String description,
            String icon,
            String accentColor
    ) {
        VBox card = new VBox(9);
        card.setPadding(new Insets(18));
        card.setMinHeight(135);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:16;"
        );

        HBox top = new HBox();
        top.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = label(icon, 22, accentColor, false);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label live = label("LIVE", 10, GREEN, true);
        live.setStyle(
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:5 9;" +
                "-fx-background-color:" + BG + ";" +
                "-fx-background-radius:20;"
        );

        top.getChildren().addAll(iconLabel, spacer, live);

        card.getChildren().addAll(
                top,
                label(value, 25, WHITE, true),
                label(title, 13, TEXT, true),
                label(description, 10, MUTED, false)
        );

        addHoverEffect(card);
        return card;
    }

    private VBox sectionTitle(String title, String subtitle) {
        VBox box = new VBox(4);
        box.getChildren().addAll(
                label(title, 20, WHITE, true),
                label(subtitle, 11, MUTED, false)
        );
        return box;
    }

    private VBox createQuickActionCard(
            String icon,
            String title,
            String description,
            Runnable action
    ) {
        VBox card = new VBox(10);
        card.setPrefWidth(245);
        card.setMinHeight(155);
        card.setPadding(new Insets(18));
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:16;" +
                "-fx-cursor:hand;"
        );

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button open = outlineButton("Open");
        open.setPrefHeight(34);
        open.setOnAction(e -> {
            if (action != null) action.run();
        });

        card.setOnMouseClicked(e -> {
            if (e.getTarget() == open) return;
            if (action != null) action.run();
        });

        card.getChildren().addAll(
                label(icon, 28, ORANGE, false),
                label(title, 15, WHITE, true),
                label(description, 11, MUTED, false),
                spacer,
                open
        );

        addHoverEffect(card);
        return card;
    }

    private VBox createRecentActivityCard(final DashboardData data) {
        VBox card = mainCard();

        card.getChildren().addAll(
                label("Recent Activity", 18, WHITE, true),
                label(
                        "Latest marketplace and collaboration activity",
                        11,
                        MUTED,
                        false
                )
        );

        List<MarketplaceOrder> orders = new ArrayList<>(data.orders);
        orders.sort(Comparator.comparingLong(MarketplaceOrder::getOrderDate).reversed());

        int shown = 0;
        for (MarketplaceOrder order : orders) {
            if (order == null) continue;

            String productName = firstProductName(order);
            String status = safe(order.getStatus(), "CONFIRMED");
            String buyer = safe(order.getTravelerName(), "Traveler");
            String time = formatRelativeTime(order.getOrderDate());

            card.getChildren().add(
                    createActivityItem(
                            "📦",
                            "Marketplace order " + status,
                            buyer + " purchased " + productName,
                            time
                    )
            );

            shown++;
            if (shown >= 5) break;
        }

        List<ChatConversation> conversations = new ArrayList<>(data.conversations);
        conversations.sort(Comparator.comparingLong(ChatConversation::getLastMessageAt).reversed());

        for (ChatConversation conversation : conversations) {
            if (conversation == null || conversation.getLastMessageAt() <= 0) continue;

            card.getChildren().add(
                    createActivityItem(
                            "💬",
                            "New collaboration activity",
                            safe(conversation.getName(), "Conversation") +
                                    " · " + safe(conversation.getLastMessage(), "Message received"),
                            formatRelativeTime(conversation.getLastMessageAt())
                    )
            );

            shown++;
            if (shown >= 7) break;
        }

        if (shown == 0) {
            card.getChildren().add(
                    createActivityItem(
                            "📊",
                            "No recent activity",
                            "Marketplace orders and conversations will appear here.",
                            "—"
                    )
            );
        }

        return card;
    }

    private VBox createActivityItem(
            String icon,
            String title,
            String description,
            String time
    ) {
        VBox item = new VBox(5);
        item.setPadding(new Insets(13, 0, 13, 0));
        item.setStyle(
                "-fx-border-color:transparent transparent " +
                BORDER +
                " transparent;"
        );

        HBox titleRow = new HBox(10);
        titleRow.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = label(icon, 16, ORANGE, false);
        Label titleLabel = label(title, 12, WHITE, true);
        HBox.setHgrow(titleLabel, Priority.ALWAYS);
        Label timeLabel = label(time, 9, MUTED, false);

        titleRow.getChildren().addAll(
                iconLabel,
                titleLabel,
                timeLabel
        );

        Label descriptionLabel = label(description, 10, MUTED, false);
        descriptionLabel.setPadding(new Insets(0, 0, 0, 26));

        item.getChildren().addAll(titleRow, descriptionLabel);
        return item;
    }

    private VBox createPerformanceCard(final DashboardData data) {
        VBox card = mainCard();

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);

        VBox heading = new VBox(4);
        heading.getChildren().addAll(
                label("Brand Performance", 18, WHITE, true),
                label(
                        "Current marketplace and collaboration performance",
                        11,
                        MUTED,
                        false
                )
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button manage = outlineButton("Manage Products");
        manage.setOnAction(e -> openProducts());

        header.getChildren().addAll(heading, spacer, manage);

        HBox metrics = new HBox(16);
        metrics.setPadding(new Insets(18, 0, 0, 0));

        metrics.getChildren().addAll(
                createMetric(
                        "Products",
                        String.valueOf(data.totalProducts),
                        data.publishedProducts + " Published"
                ),
                createMetric(
                        "Orders",
                        String.valueOf(data.orderCount),
                        "Marketplace orders"
                ),
                createMetric(
                        "Buyers",
                        String.valueOf(data.uniqueBuyerUids.size()),
                        data.unitsSold + " Units Sold"
                ),
                createMetric(
                        "Revenue",
                        money(data.revenue),
                        "Marketplace sales"
                ),
                createMetric(
                        "Conversations",
                        String.valueOf(data.conversationCount),
                        "Brand chats"
                )
        );

        for (Node node : metrics.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }

        card.getChildren().addAll(header, metrics);
        return card;
    }

    private VBox createMetric(
            String title,
            String value,
            String subtitle
    ) {
        VBox box = new VBox(6);
        box.setPadding(new Insets(15));
        box.setMaxWidth(Double.MAX_VALUE);
        box.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-background-radius:12;"
        );

        box.getChildren().addAll(
                label(title, 10, MUTED, false),
                label(value, 21, ORANGE, true),
                label(subtitle, 10, TEXT, false)
        );

        return box;
    }

    private VBox mainCard() {
        VBox card = new VBox(14);
        card.setPadding(new Insets(20));
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:18;"
        );
        addHoverEffect(card);
        return card;
    }

private void addHoverEffect(Node node) {
    if (node == null) return;

    // No orange border on hover/click.
    // Keep the existing border unchanged.
}

    private Button primaryButton(String text) {
        Button button = new Button(text);
        button.setPrefHeight(40);
        button.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-padding:8 16;" +
                "-fx-cursor:hand;"
        );
        return button;
    }

    private Button outlineButton(String text) {
        Button button = new Button(text);
        button.setPrefHeight(40);
        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-border-color:" + GREEN + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-padding:8 13;" +
                "-fx-cursor:hand;"
        );
        return button;
    }

    private Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {
        Label result = new Label(text == null ? "" : text);
        result.setWrapText(true);
        result.setStyle(
                "-fx-text-fill:" + color + ";" +
                "-fx-font-size:" + size + "px;" +
                "-fx-font-weight:" + (bold ? "bold" : "normal") + ";"
        );
        return result;
    }

    private void openProducts() {
        if (HomeStage.homeStage == null) return;

        HomeStage.homeStage.setScene(
                new BrandProductsView().getBrandProductsViewScene(
                        () -> HomeStage.homeStage.setScene(scene)
                )
        );
    }

    private void openExplore() {
        if (HomeStage.homeStage == null) return;

        HomeStage.homeStage.setScene(
                new BrandExploreOrganizersPartners().getBrandExploreScene(
                        () -> HomeStage.homeStage.setScene(scene)
                )
        );
    }

    private void openChat() {
        if (HomeStage.homeStage == null) return;

        HomeStage.homeStage.setScene(
                new BrandChatView().getBrandChatViewScene(
                        () -> HomeStage.homeStage.setScene(scene)
                )
        );
    }

    private void openNotifications() {
        if (HomeStage.homeStage == null) return;

        HomeStage.homeStage.setScene(
                new BrandNotificationView().getBrandNotificationViewScene(
                        () -> HomeStage.homeStage.setScene(scene)
                )
        );
    }

    private void openSupport() {
        if (HomeStage.homeStage == null) return;

        HomeStage.homeStage.setScene(
                new BrandSupportView().getSupportViewScene(
                        () -> HomeStage.homeStage.setScene(scene)
                )
        );
    }

    private void navigate(String key) {
        if (HomeStage.homeStage == null || key == null) return;

        switch (key) {
            case "Dashboard":
            case "Brand Dashboard":
                refreshDashboardNow();
                break;

            case "Products":
            case "Products / Campaigns":
                openProducts();
                break;

            case "Explore Organizer & Partner":
                openExplore();
                break;

            case "Chat":
                openChat();
                break;

            case "Subscription":
                HomeStage.homeStage.setScene(
                        new BrandSubscriptionView().getBrandSubscriptionViewScene(
                                () -> HomeStage.homeStage.setScene(scene)
                        )
                );
                break;

            case "Profile":
                HomeStage.homeStage.setScene(
                        new BrandProfileView().getBrandProfileViewScene(
                                () -> HomeStage.homeStage.setScene(scene)
                        )
                );
                break;

            case "Notification":
            case "Notifications":
                openNotifications();
                break;

            case "Support":
                openSupport();
                break;

            case "Logout":
                stopLiveUpdates();
                Login.logout();
                break;

            default:
                break;
        }
    }

    public void back(Runnable callback) {
        if (callback != null) callback.run();
    }

    private String getCurrentBrandUid() {
        if (Login.getCurrentUser() == null) return "";
        return safe(Login.getCurrentUser().getUid());
    }

    private String firstProductName(MarketplaceOrder order) {
        if (order == null) return "Product";
        for (MarketplaceOrder.Item item : order.getItems()) {
            if (item != null && !safe(item.getProductName()).isBlank()) {
                return item.getProductName();
            }
        }
        return "Product";
    }

    private String formatRelativeTime(long millis) {
        if (millis <= 0) return "—";

        long diff = Math.max(0, System.currentTimeMillis() - millis);
        long minutes = diff / 60_000L;
        long hours = minutes / 60L;
        long days = hours / 24L;

        if (minutes < 1) return "Just now";
        if (minutes < 60) return minutes + (minutes == 1 ? " min ago" : " mins ago");
        if (hours < 24) return hours + (hours == 1 ? " hour ago" : " hours ago");
        return days + (days == 1 ? " day ago" : " days ago");
    }

    private String money(double value) {
        return String.format(Locale.ENGLISH, "₹%,.2f", value);
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }

    private String safe(String value, String fallback) {
        String result = safe(value);
        return result.isBlank() ? fallback : result;
    }

    private static final class DashboardData {
        private int totalProducts;
        private int publishedProducts;
        private int orderCount;
        private int unitsSold;
        private double revenue;
        private int conversationCount;
        private long notifications;

        private final List<MarketplaceOrder> orders = new ArrayList<>();
        private final List<ChatConversation> conversations = new ArrayList<>();
        private final java.util.Set<String> uniqueBuyerUids = new java.util.HashSet<>();
    }
}
