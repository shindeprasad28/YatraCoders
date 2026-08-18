package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminReportsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminReportsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Reports & Moderation",
        "Review complaints, abuse reports and platform issues."
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Reported Items", 17, AdminDashboard.WHITE, true),
        row("Campaign content report", "User reported misleading campaign information.", "Pending"),
        row("Profile report", "A partner profile was reported for inaccurate services.", "Pending"),
        row("Review report", "A review was reported as inappropriate.", "Pending"),
        row("Payment dispute", "User requested a review of a sponsorship payment.", "Pending")
);

HBox actions = new HBox(10);
Button review = AdminDashboard.primaryButton("Review Report");
Button resolve = AdminDashboard.outlineButton("Resolve");
review.setOnAction(e -> info("Report Review", "Open evidence, reporter details and reported content."));
resolve.setOnAction(e -> info("Resolve Report", "Mark the selected report resolved after taking the required action."));
actions.getChildren().addAll(review, resolve);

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
