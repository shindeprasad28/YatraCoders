package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminHomeView extends VBox {

    private final AdminDashboard dashboard;

    public AdminHomeView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Platform Overview",
        "A quick view of YatraSetu platform activity and pending administration work."
);

HBox stats = new HBox(12,
        AdminDashboard.statCard("TOTAL USERS", "1,248", "+8.4% this month"),
        AdminDashboard.statCard("ORGANIZERS", "184", "12 pending verification"),
        AdminDashboard.statCard("PARTNERS", "326", "18 new this week"),
        AdminDashboard.statCard("BRANDS", "97", "6 pending verification")
);

HBox stats2 = new HBox(12,
        AdminDashboard.statCard("SPONSORSHIPS", "142", "31 active"),
        AdminDashboard.statCard("CAMPAIGNS", "68", "14 running"),
        AdminDashboard.statCard("REVENUE", "₹8.42L", "Current period"),
        AdminDashboard.statCard("REPORTS", "11", "5 unresolved")
);

VBox activity = AdminDashboard.card();
activity.getChildren().add(AdminDashboard.label("Recent Administration Activity", 17, AdminDashboard.WHITE, true));
activity.getChildren().addAll(
        row("Brand verification", "TrailVista submitted business verification.", "Pending"),
        row("Organizer approval", "MountainPro organizer profile reviewed.", "Approved"),
        row("Campaign report", "A campaign was reported by a user.", "Pending"),
        row("Payment", "Sponsorship payout completed.", "Completed")
);

HBox actions = new HBox(10,
        AdminDashboard.primaryButton("Review Requests"),
        AdminDashboard.outlineButton("Open Reports"),
        AdminDashboard.outlineButton("View Analytics")
);

((Button) actions.getChildren().get(0)).setOnAction(e -> dashboard.showRequests());
((Button) actions.getChildren().get(1)).setOnAction(e -> dashboard.showReports());
((Button) actions.getChildren().get(2)).setOnAction(e -> dashboard.showAnalytics());

getChildren().addAll(header, stats, stats2, activity, actions);

    }

    private HBox row(String primary, String secondary, String status) {
        VBox info = new VBox(4,
                AdminDashboard.label(primary, 14, AdminDashboard.WHITE, true),
                AdminDashboard.label(secondary, 11, AdminDashboard.MUTED, false)
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label statusLabel = AdminDashboard.label(
                "● " + status, 10,
                status.equalsIgnoreCase("Active") || status.equalsIgnoreCase("Approved") ||
                status.equalsIgnoreCase("Completed") ? AdminDashboard.GREEN :
                status.equalsIgnoreCase("Rejected") || status.equalsIgnoreCase("Suspended") ?
                AdminDashboard.RED : AdminDashboard.ORANGE,
                true
        );

        HBox box = new HBox(12, info, spacer, statusLabel);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(12));
        box.setStyle(
                "-fx-background-color:" + AdminDashboard.CARD_2 + ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + AdminDashboard.BORDER + ";" +
                "-fx-border-radius:10;"
        );
        return box;
    }

    private void info(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
