package com.yatracoders.view.organizer;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.SubscriptionController;
import com.yatracoders.model.Subscription;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class OrganizerSubscriptionView {
    private Scene scene;
    private final SubscriptionController controller = new SubscriptionController();
    private VBox content;

    public Scene getOrganizerSubscriptionViewScene(Runnable callback) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(this::navigate);
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Organizer", "Subscription"));
        root.setTop(new TopBar().createTopBar(holder, "Subscription", "Manage your plan, usage and billing"));
        content = new VBox(14);
        content.setPadding(new Insets(18, 22, 24, 22));
        content.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true); scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); scroll.setPannable(true); scroll.setStyle("-fx-background-color:#000000;-fx-control-inner-background:#000000;-fx-border-color:transparent;");
        root.setCenter(scroll);
        scene = new Scene(root, HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());
        refresh();
        return scene;
    }

    private void refresh() {
        content.getChildren().clear();
        if (Login.getCurrentUser() == null) return;
        String name = Login.getCurrentUser().getDisplayName() == null ? "Organizer" : Login.getCurrentUser().getDisplayName();
        Subscription s = controller.getOrCreate(Login.getCurrentUser().getUid(), name, Login.getCurrentUser().getEmail(), "Organizer");
        boolean premium = "PREMIUM".equalsIgnoreCase(s.getPlanName());
        content.getChildren().addAll(label("Subscription", 30, Sidebar.WHITE, true),
                label("Choose a plan that fits your organizing needs", 15, Sidebar.MUTED, false),
                currentPlan(s), plans(s, premium));
        HBox actions = new HBox(10);
        Button refresh = button("Refresh Data"); refresh.setOnAction(e -> refresh());
        Button back = button("Back to Dashboard"); back.setOnAction(e -> navigate("Dashboard"));
        actions.getChildren().addAll(refresh, back); content.getChildren().add(actions);
    }

    private VBox currentPlan(Subscription s) {
        VBox box = card();
        box.setStyle("-fx-background-color:" + Sidebar.CARD + ";-fx-background-radius:16;-fx-border-color:" + Sidebar.ORANGE + ";-fx-border-width:2;-fx-border-radius:16;");
        box.getChildren().add(label("CURRENT PLAN", 13, Sidebar.ORANGE, true));
        String expiry = s.getExpiryDate() == 0 ? "No expiry" : new SimpleDateFormat("dd MMM yyyy").format(new Date(s.getExpiryDate()));
        box.getChildren().addAll(label("Plan: " + s.getPlanName(), 24, Sidebar.WHITE, true),
                label("Status: " + s.getStatus(), 15, Sidebar.WHITE, false),
                label("Trips used: " + s.getTripsUsed() + " / " + ("PREMIUM".equalsIgnoreCase(s.getPlanName()) ? 3 : 1), 15, Sidebar.WHITE, false),
                label("Valid until: " + expiry, 15, Sidebar.MUTED, false));
        return box;
    }

    private HBox plans(Subscription s, boolean premium) {
        HBox row = new HBox(14); row.setAlignment(Pos.TOP_LEFT); row.setFillHeight(true);
        row.getChildren().add(planCard("FREE", "₹0", "1 trip", new String[]{"Create 1 trip", "Basic trip management", "Trip Groups", "Basic chat access", "Standard support"}, !premium, null));
        row.getChildren().add(planCard("PREMIUM", "₹499 / month", "Up to 3 trips", new String[]{"Create up to 3 trips", "Advanced trip management", "Trip Groups with additional features", "Advanced chat access", "Priority support"}, premium, e -> upgrade()));
        return row;
    }

    private VBox planCard(String title, String price, String limit, String[] benefits, boolean active, javafx.event.EventHandler<javafx.event.ActionEvent> handler) {
        VBox box = card(); box.setPrefWidth(420); box.setMinWidth(300); box.setMaxWidth(Double.MAX_VALUE); HBox.setHgrow(box, Priority.ALWAYS);
        box.getChildren().addAll(label(title + (active ? "  • CURRENT" : ""), 22, Sidebar.WHITE, true), label(price, 28, Sidebar.ORANGE, true), label(limit, 16, Sidebar.MUTED, false));
        for (String b : benefits) box.getChildren().add(label("✓ " + b, 15, Sidebar.WHITE, false));
        if (!active && handler != null) { Button upgrade = button("Upgrade to Premium"); upgrade.setOnAction(handler); box.getChildren().add(upgrade); }
        return box;
    }

    private void upgrade() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Upgrade to Premium for ₹499 for 30 days?", ButtonType.OK, ButtonType.CANCEL);
        confirm.setTitle("Confirm Upgrade");
        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            boolean ok = controller.upgrade(Login.getCurrentUser().getUid());
            new Alert(ok ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR, ok ? "Premium activated successfully." : "Upgrade failed. Please try again.").showAndWait();
            if (ok) refresh();
        }
    }

    private VBox card() { VBox b = new VBox(12); b.setPadding(new Insets(16)); b.setStyle("-fx-background-color:" + Sidebar.CARD + ";-fx-background-radius:16;-fx-border-color:" + Sidebar.BORDER + ";-fx-border-radius:16;"); return b; }
    private Button button(String text) { Button b = new Button(text); b.setPrefHeight(42); b.setStyle("-fx-background-color:" + Sidebar.ORANGE + ";-fx-text-fill:white;-fx-font-weight:bold;-fx-background-radius:10;-fx-padding:8 16;"); return b; }
    private Label label(String text, double size, String color, boolean bold) { Label l = new Label(text); l.setWrapText(true); l.setStyle("-fx-text-fill:" + color + ";-fx-font-size:" + size + "px;-fx-font-weight:" + (bold ? "bold" : "normal") + ";"); return l; }

    private void navigate(String key) {
        switch (key) {
            case "Dashboard": HomeStage.homeStage.setScene(new OrganizerDashboard(key).getOrganizerDashboardScene(() -> HomeStage.homeStage.setScene(scene))); break;
            case "Trips": HomeStage.homeStage.setScene(new OrganizerTripsView().getOrganizerTripsViewScene(() -> HomeStage.homeStage.setScene(scene))); break;
            case "Chat": HomeStage.homeStage.setScene(new OrganizerChatView().getOrganizerChatViewScene(() -> HomeStage.homeStage.setScene(scene))); break;
            case "Subscription": refresh(); break;
            case "Profile": HomeStage.homeStage.setScene(new OrganizerProfileView().getOrganizerProfileViewScene(() -> HomeStage.homeStage.setScene(scene))); break;
            case "Notification": HomeStage.homeStage.setScene(new OrganizerNotificationView().getOrganizerNotificationViewScene(() -> HomeStage.homeStage.setScene(scene))); break;
            case "Support": HomeStage.homeStage.setScene(new OrganizerSupportView().getSupportViewScene(() -> HomeStage.homeStage.setScene(scene))); break;
            case "Logout": Login.logout(); break;
            default: break;
        }
    }
    public void back(Runnable callback) { if (callback != null) callback.run(); }
}
