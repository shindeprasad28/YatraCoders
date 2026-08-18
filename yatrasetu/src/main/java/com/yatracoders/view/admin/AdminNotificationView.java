package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminNotificationView extends VBox {

    private final AdminDashboard dashboard;

    public AdminNotificationView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Notifications",
        "Manage system alerts, verification notices and admin announcements."
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Recent Notifications", 17, AdminDashboard.WHITE, true),
        row("12 new verification requests", "Organizer and brand profiles need review.", "Pending"),
        row("Payment system update", "Payout batch completed successfully.", "Completed"),
        row("New platform report", "A user submitted a campaign complaint.", "Pending"),
        row("System announcement", "Weekend maintenance reminder.", "Active")
);

HBox actions = new HBox(10);
Button create = AdminDashboard.primaryButton("Create Announcement");
Button clear = AdminDashboard.outlineButton("Clear Read");
create.setOnAction(e -> info("Announcement", "Create a system-wide admin announcement here."));
clear.setOnAction(e -> info("Notifications", "Read notifications can be archived here."));
actions.getChildren().addAll(create, clear);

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
