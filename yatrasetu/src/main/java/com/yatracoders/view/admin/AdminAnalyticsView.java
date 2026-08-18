package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminAnalyticsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminAnalyticsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {
        VBox header = AdminDashboard.sectionTitle(
                "Platform Analytics",
                "Monitor users, engagement, subscriptions, sponsorships, campaigns, community activity and revenue."
        );

        HBox stats = new HBox(12,
                AdminDashboard.statCard("TOTAL USERS", "2,914", "+10.8%"),
                AdminDashboard.statCard("ACTIVE USERS", "1,982", "+8.6%"),
                AdminDashboard.statCard("ACTIVE CAMPAIGNS", "14", "+3 this month"),
                AdminDashboard.statCard("MONTHLY REVENUE", "₹8.42L", "+14.2%")
        );

        HBox roleStats = new HBox(12,
                AdminDashboard.statCard("TRAVELERS", "2,307", "+9.1%"),
                AdminDashboard.statCard("ORGANIZERS", "184", "+4.7%"),
                AdminDashboard.statCard("PARTNERS", "326", "+7.2%"),
                AdminDashboard.statCard("BRANDS", "97", "+12.4%")
        );

        VBox engagement = AdminDashboard.card();
        engagement.getChildren().addAll(
                AdminDashboard.label("Engagement Snapshot", 17, AdminDashboard.WHITE, true),
                metric("Community posts", "4,826", "+9.2%"),
                metric("Messages sent", "18,430", "+13.6%"),
                metric("Sponsorship applications", "412", "+11.3%"),
                metric("Completed campaigns", "68", "+16.9%"),
                metric("Reviews submitted", "1,142", "+8.4%")
        );

        VBox subscriptions = AdminDashboard.card();
        subscriptions.getChildren().addAll(
                AdminDashboard.label("Subscription Analytics", 17, AdminDashboard.WHITE, true),
                metric("Active Partner subscriptions", "326", "241 Pro / 85 Basic"),
                metric("Active Brand subscriptions", "97", "68 Pro / 29 Basic"),
                metric("Renewal success", "91.8%", "+2.4%"),
                metric("Subscription MRR", "₹3.86L", "+11.4%")
        );

        VBox performance = AdminDashboard.card();
        performance.getChildren().addAll(
                AdminDashboard.label("Platform Performance", 17, AdminDashboard.WHITE, true),
                metric("Organizer response rate", "86%", "Healthy"),
                metric("Partner request acceptance", "74%", "Healthy"),
                metric("Brand campaign completion", "92%", "Healthy"),
                metric("Community report resolution", "94%", "Within SLA"),
                metric("Payment success rate", "97.6%", "Healthy")
        );

        HBox lower = new HBox(12, subscriptions, performance);
        HBox.setHgrow(subscriptions, Priority.ALWAYS);
        HBox.setHgrow(performance, Priority.ALWAYS);

        HBox actions = new HBox(10,
                AdminDashboard.primaryButton("Export Analytics"),
                AdminDashboard.outlineButton("Refresh Data"),
                AdminDashboard.outlineButton("View Subscription Analytics"),
                AdminDashboard.outlineButton("View Community Analytics")
        );
        ((Button) actions.getChildren().get(0)).setOnAction(e -> info("Export", "Analytics export can be connected to CSV/PDF generation here."));
        ((Button) actions.getChildren().get(1)).setOnAction(e -> info("Analytics", "Dashboard data refreshed."));
        ((Button) actions.getChildren().get(2)).setOnAction(e -> dashboard.showSubscriptions());
        ((Button) actions.getChildren().get(3)).setOnAction(e -> dashboard.showCommunityChat());

        getChildren().addAll(header, stats, roleStats, engagement, lower, actions);
    }

    private HBox metric(String title, String value, String trend) {
        VBox info = new VBox(3,
                AdminDashboard.label(title, 12, AdminDashboard.WHITE, true),
                AdminDashboard.label(trend, 10, AdminDashboard.MUTED, false)
        );
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label valueLabel = AdminDashboard.label(value, 13, AdminDashboard.GREEN, true);
        HBox row = new HBox(12, info, spacer, valueLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(10));
        row.setStyle("-fx-background-color:" + AdminDashboard.CARD_2 + ";-fx-background-radius:10;-fx-border-color:" + AdminDashboard.BORDER + ";-fx-border-radius:10;");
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
