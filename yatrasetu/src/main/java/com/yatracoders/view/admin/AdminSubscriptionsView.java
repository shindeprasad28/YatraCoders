package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminSubscriptionsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminSubscriptionsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {
        VBox header = AdminDashboard.sectionTitle(
                "Subscriptions",
                "Manage subscription plans, active memberships, renewals and billing status for platform users."
        );

        HBox stats = new HBox(12,
                AdminDashboard.statCard("ACTIVE SUBSCRIPTIONS", "684", "+7.8% this month"),
                AdminDashboard.statCard("BRAND SUBSCRIPTIONS", "97", "68 Pro • 29 Basic"),
                AdminDashboard.statCard("PARTNER SUBSCRIPTIONS", "326", "241 Pro • 85 Basic"),
                AdminDashboard.statCard("MONTHLY RECURRING", "₹3.86L", "+11.4%")
        );

        VBox plans = AdminDashboard.card();
        plans.getChildren().add(AdminDashboard.label("Plan Management", 17, AdminDashboard.WHITE, true));
        plans.getChildren().addAll(
                planRow("Partner Basic", "Partner", "₹499 / month", "85 active", "Active"),
                planRow("Partner Pro", "Partner", "₹999 / month", "241 active", "Active"),
                planRow("Brand Basic", "Brand", "₹799 / month", "29 active", "Active"),
                planRow("Brand Pro", "Brand", "₹1,499 / month", "68 active", "Active")
        );

        VBox controls = AdminDashboard.card();
        controls.getChildren().addAll(
                AdminDashboard.label("Subscription Controls", 17, AdminDashboard.WHITE, true),
                controlRow("Auto-renewal", "Allow users to enable or disable automatic renewal.", true),
                controlRow("Grace period", "Allow limited access after failed renewal.", true),
                controlRow("Trial access", "Manage promotional trial eligibility.", false),
                controlRow("Refund review", "Route refund requests to admin approval.", true)
        );

        HBox actions = new HBox(10,
                AdminDashboard.primaryButton("Create / Edit Plan"),
                AdminDashboard.outlineButton("View Transactions"),
                AdminDashboard.outlineButton("Export Subscriptions")
        );
        ((Button) actions.getChildren().get(0)).setOnAction(e -> info("Plan Management", "Plan editor can be connected to the subscription service here."));
        ((Button) actions.getChildren().get(1)).setOnAction(e -> dashboard.showPayments());
        ((Button) actions.getChildren().get(2)).setOnAction(e -> info("Export", "Subscription export can be connected to CSV/PDF generation here."));

        getChildren().addAll(header, stats, plans, controls, actions);
    }

    private HBox planRow(String name, String audience, String price, String active, String status) {
        VBox info = new VBox(3,
                AdminDashboard.label(name, 13, AdminDashboard.WHITE, true),
                AdminDashboard.label(audience + " • " + price, 10, AdminDashboard.MUTED, false)
        );
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        VBox right = new VBox(3,
                AdminDashboard.label(active, 11, AdminDashboard.TEXT, true),
                AdminDashboard.label(status, 10, AdminDashboard.GREEN, true)
        );
        right.setAlignment(Pos.CENTER_RIGHT);
        HBox row = new HBox(12, info, spacer, right);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(11));
        row.setStyle("-fx-background-color:" + AdminDashboard.CARD_2 + ";-fx-background-radius:10;-fx-border-color:" + AdminDashboard.BORDER + ";-fx-border-radius:10;");
        return row;
    }

    private HBox controlRow(String title, String description, boolean enabled) {
        VBox info = new VBox(3,
                AdminDashboard.label(title, 12, AdminDashboard.WHITE, true),
                AdminDashboard.label(description, 10, AdminDashboard.MUTED, false)
        );
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        CheckBox box = new CheckBox();
        box.setSelected(enabled);
        box.setStyle("-fx-text-fill:" + AdminDashboard.GREEN + ";");
        HBox row = new HBox(12, info, spacer, box);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private void info(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
