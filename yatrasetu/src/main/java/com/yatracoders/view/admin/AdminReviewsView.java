package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminReviewsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminReviewsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Review Moderation",
        "Monitor ratings and feedback submitted across the platform."
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Recent Reviews", 17, AdminDashboard.WHITE, true),
        row("Rahul Sharma → MountainPro", "5.0 • Excellent organization and communication.", "Approved"),
        row("Priya Patil → PixelTrail", "4.0 • Good work, minor delivery delay.", "Approved"),
        row("Aarav → AdventureX", "2.0 • User reported an issue with campaign details.", "Pending"),
        row("Neha → TrailVista", "1.0 • Review flagged for moderation.", "Pending")
);

HBox actions = new HBox(10);
Button moderate = AdminDashboard.primaryButton("Moderate Review");
Button remove = AdminDashboard.outlineButton("Remove Review");
moderate.setOnAction(e -> info("Moderation", "Review content and reported context before taking action."));
remove.setOnAction(e -> info("Remove Review", "The selected review can be removed if it violates platform rules."));
actions.getChildren().addAll(moderate, remove);

getChildren().addAll(header, list, actions);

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
