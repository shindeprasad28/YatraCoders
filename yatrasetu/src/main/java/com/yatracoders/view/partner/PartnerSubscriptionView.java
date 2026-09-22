package com.yatracoders.view.partner;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.SubscriptionController;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.Subscription;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.PaymentView;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.text.SimpleDateFormat;
import java.util.Date;

/** Partner subscription page: Free is the default plan, Premium unlocks up to 3 services. */
public class PartnerSubscriptionView {

    private Scene scene;
    private final SubscriptionController controller = new SubscriptionController();
    private VBox content;

    public Scene getPartnerSubscriptionViewScene(Runnable callback) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(this::navigate);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Partner", "Subscription"));
        root.setTop(new TopBar().createTopBar(holder, "Subscription", "Manage your Partner plan, services and billing"));

        content = new VBox(16);
        content.setPadding(new Insets(22, 24, 28, 24));
        content.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setPannable(true);
        scroll.setStyle("-fx-background-color:" + Sidebar.BG + ";-fx-control-inner-background:" + Sidebar.BG + ";-fx-border-color:transparent;");

        root.setCenter(scroll);
        scene = new Scene(root, HomeStage.homeStage.getWidth(), HomeStage.homeStage.getHeight());
        refresh();
        return scene;
    }

    private void refresh() {
        content.getChildren().clear();

        LoggedInUser user = Login.getCurrentUser();
        if (user == null || user.getUid() == null) {
            content.getChildren().add(label("Partner account not available.", 17, Sidebar.WHITE, true));
            return;
        }

        String name = user.getDisplayName() == null ? "Partner" : user.getDisplayName();
        Subscription s = controller.getOrCreate(user.getUid(), name, user.getEmail(), "Partner");
        if (s == null) {
            content.getChildren().add(label("Unable to load your subscription from Firestore.", 17, Sidebar.WHITE, true));
            return;
        }

        long serviceCount = controller.countPartnerServices(user.getUid());
        boolean premium = "PREMIUM".equalsIgnoreCase(s.getPlanName());
        long limit = premium ? 3 : 1;

        content.getChildren().addAll(
                header(),
                currentPlan(s, serviceCount, limit),
                plans(s, premium),
                benefits(),
                billing(s)
        );

        HBox actions = new HBox(10);
        Button refreshButton = button("↻ Refresh Data", Sidebar.CARD_2, Sidebar.WHITE);
        refreshButton.setOnAction(e -> refresh());
        Button services = button("Manage Services", Sidebar.ORANGE, "white");
        services.setOnAction(e -> navigate("Services"));
        Button back = button("Back to Dashboard", Sidebar.CARD_2, Sidebar.WHITE);
        back.setOnAction(e -> navigate("Dashboard"));
        actions.getChildren().addAll(refreshButton, services, back);
        content.getChildren().add(actions);
    }

    private VBox header() {
        VBox box = new VBox(5);
        box.getChildren().addAll(
                label("Subscription", 30, Sidebar.WHITE, true),
                label("Choose a Partner plan that fits your service portfolio and collaboration needs.", 15, Sidebar.MUTED, false)
        );
        return box;
    }

    private VBox currentPlan(Subscription s, long serviceCount, long limit) {
        VBox box = card();
        box.setStyle("-fx-background-color:" + Sidebar.CARD + ";-fx-background-radius:16;-fx-border-color:" + Sidebar.ORANGE + ";-fx-border-width:2;-fx-border-radius:16;");

        String expiry = s.getExpiryDate() <= 0 ? "No expiry (Free plan)" : date(s.getExpiryDate());
        String plan = nvl(s.getPlanName(), "FREE");
        String payment = nvl(s.getPaymentStatus(), "NOT_REQUIRED");

        box.getChildren().addAll(
                label("CURRENT PLAN", 13, Sidebar.ORANGE, true),
                label(plan, 27, Sidebar.WHITE, true),
                label("Status: " + nvl(s.getStatus(), "ACTIVE") + "   •   Payment: " + payment, 14, Sidebar.WHITE, false),
                label("Services: " + serviceCount + " / " + limit, 16, Sidebar.GREEN, true),
                label("Valid until: " + expiry, 14, Sidebar.MUTED, false)
        );

        ProgressBar progress = new ProgressBar(limit == 0 ? 0 : Math.min(1.0, (double) serviceCount / limit));
        progress.setMaxWidth(Double.MAX_VALUE);
        progress.setPrefHeight(10);
        progress.setStyle("-fx-accent:" + (serviceCount >= limit ? Sidebar.ORANGE : Sidebar.GREEN) + ";");
        box.getChildren().add(progress);

        if (serviceCount >= limit) {
            Label limitMessage = label(
                    premiumMessage(plan) ? "Premium service limit reached. You can manage your 3 existing services." : "Free plan limit reached. Upgrade to Premium to add up to 3 services.",
                    13, Sidebar.ORANGE_LIGHT, true);
            box.getChildren().add(limitMessage);
        }
        return box;
    }

    private boolean premiumMessage(String plan) { return "PREMIUM".equalsIgnoreCase(plan); }

    private HBox plans(Subscription s, boolean premium) {
        HBox row = new HBox(16);
        row.setAlignment(Pos.TOP_LEFT);
        row.setFillHeight(true);
        row.getChildren().add(planCard(
                "FREE", "₹0", "1 Service",
                new String[]{
                        "Default Partner subscription",
                        "Add 1 service to your Services section",
                        "Partner profile visibility",
                        "Chat with Brands",
                        "Chat with Organisers",
                        "Basic service management",
                        "Standard support"
                }, !premium, null, Sidebar.GREEN
        ));
        row.getChildren().add(planCard(
                "PREMIUM", "₹499 / month", "Up to 3 Services",
                new String[]{
                        "Add up to 3 services",
                        "Show all allowed services on Partner profile",
                        "Chat with Brands and Organisers",
                        "Priority service visibility",
                        "Advanced service management",
                        "Priority support"
                }, premium, e -> startPremiumPayment(), Sidebar.ORANGE
        ));
        return row;
    }

    private VBox planCard(String title, String price, String limit, String[] benefits,
                          boolean active, javafx.event.EventHandler<javafx.event.ActionEvent> handler,
                          String accent) {
        VBox box = card();
        box.setPrefWidth(420);
        box.setMinWidth(320);
        HBox.setHgrow(box, Priority.ALWAYS);
        box.setStyle("-fx-background-color:" + Sidebar.CARD + ";-fx-background-radius:16;-fx-border-color:" + (active ? accent : Sidebar.BORDER) + ";-fx-border-width:" + (active ? 2 : 1) + ";-fx-border-radius:16;");

        box.getChildren().addAll(
                label(title + (active ? "  • CURRENT" : ""), 22, Sidebar.WHITE, true),
                label(price, 28, accent, true),
                label(limit, 16, Sidebar.MUTED, true)
        );
        for (String benefit : benefits) box.getChildren().add(label("✓ " + benefit, 14, Sidebar.WHITE, false));

        if (!active && handler != null) {
            Button upgrade = button("Upgrade to Premium", Sidebar.ORANGE, "white");
            upgrade.setOnAction(handler);
            box.getChildren().add(upgrade);
        }
        return box;
    }

    private VBox benefits() {
        VBox box = card();
        box.getChildren().addAll(
                label("Partner Plan Rules", 20, Sidebar.WHITE, true),
                label("FREE is automatically assigned to every new Partner account.", 14, Sidebar.WHITE, false),
                label("FREE: maximum 1 service + chat with Brands and Organisers.", 14, Sidebar.GREEN, true),
                label("PREMIUM: maximum 3 services + Partner profile/service visibility and chat access.", 14, Sidebar.ORANGE_LIGHT, true),
                label("When the service limit is reached, Add New Service is blocked and an upgrade message is shown.", 14, Sidebar.MUTED, false)
        );
        return box;
    }

    private VBox billing(Subscription s) {
        VBox box = card();
        box.getChildren().addAll(
                label("Billing Information", 19, Sidebar.WHITE, true),
                label("Plan price: ₹" + s.getPlanPrice(), 14, Sidebar.WHITE, false),
                label("Payment status: " + nvl(s.getPaymentStatus(), "NOT_REQUIRED"), 14, Sidebar.WHITE, false),
                label("Start: " + date(s.getStartDate()), 14, Sidebar.MUTED, false),
                label("Expiry: " + (s.getExpiryDate() <= 0 ? "No expiry" : date(s.getExpiryDate())), 14, Sidebar.MUTED, false)
        );
        return box;
    }

    private void startPremiumPayment() {
        LoggedInUser user = Login.getCurrentUser();
        if (user == null) return;

        PaymentView payment = new PaymentView(
                499,
                "Partner Premium Subscription",
                "Upgrade your Partner account to Premium and unlock up to 3 services for 30 days.",
                () -> {
                    boolean upgraded = controller.upgrade(user.getUid());
                    if (upgraded) {
                        controller.syncPartnerServiceUsage(user.getUid());
                        showInfo("Premium Activated", "Premium subscription activated successfully. You can now add up to 3 services.");
                        refresh();
                    } else {
                        showError("Premium payment completed, but the subscription could not be updated in Firestore.");
                    }
                },
                () -> HomeStage.homeStage.setScene(scene)
        );
        HomeStage.homeStage.setScene(payment.getPaymentScene());
    }

    private VBox card() {
        VBox box = new VBox(12);
        box.setPadding(new Insets(18));
        box.setStyle("-fx-background-color:" + Sidebar.CARD + ";-fx-background-radius:16;-fx-border-color:" + Sidebar.BORDER + ";-fx-border-radius:16;");
        return box;
    }

    private Button button(String text, String bg, String fg) {
        Button b = new Button(text);
        b.setPrefHeight(42);
        b.setStyle("-fx-background-color:" + bg + ";-fx-text-fill:" + fg + ";-fx-font-weight:bold;-fx-background-radius:10;-fx-padding:8 16;-fx-cursor:hand;");
        return b;
    }

    private Label label(String text, double size, String color, boolean bold) {
        Label l = new Label(text);
        l.setWrapText(true);
        l.setStyle("-fx-text-fill:" + color + ";-fx-font-size:" + size + "px;-fx-font-weight:" + (bold ? "bold" : "normal") + ";");
        return l;
    }

    private String nvl(String value, String fallback) { return value == null || value.isBlank() ? fallback : value; }
    private String date(long value) { return value <= 0 ? "—" : new SimpleDateFormat("dd MMM yyyy").format(new Date(value)); }

    private void showInfo(String title, String message) {
        new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK).showAndWait();
    }

    private void showError(String message) {
        new Alert(Alert.AlertType.ERROR, message, ButtonType.OK).showAndWait();
    }

    private void navigate(String key) {
        if (HomeStage.homeStage == null) return;
        switch (key) {
            case "Dashboard":
                HomeStage.homeStage.setScene(new PartnerDashboard(null).getPartnerDashboardScene(() -> HomeStage.homeStage.setScene(scene)));
                break;
            case "Services":
                HomeStage.homeStage.setScene(new PartnerServicesView().getPartnerServicesViewScene(() -> HomeStage.homeStage.setScene(scene)));
                break;
            case "Subscription":
                refresh();
                break;
            case "Chat":
                HomeStage.homeStage.setScene(new PartnerChatView().getPartnerChatViewScene(() -> HomeStage.homeStage.setScene(scene)));
                break;
            case "Support":
                HomeStage.homeStage.setScene(new PartnerSupportView().getSupportViewScene(() -> HomeStage.homeStage.setScene(scene)));
                break;
            case "Logout":
                Login.logout();
                break;
            default:
                break;
        }
    }
}
