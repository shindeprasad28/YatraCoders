package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminUsersView extends VBox {

    private final AdminDashboard dashboard;

    public AdminUsersView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "User Management",
        "Search, review and control registered YatraSetu accounts."
);

TextField search = new TextField();
search.setPromptText("Search by name, email or role...");
search.setPrefHeight(42);
AdminDashboard.styleInput(search);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Registered Users", 17, AdminDashboard.WHITE, true),
        row("Aarav Kulkarni", "aarav@example.com • Traveler", "Active"),
        row("Rahul Sharma", "rahul@example.com • Organizer", "Active"),
        row("Priya Patil", "priya@example.com • Partner", "Active"),
        row("Neha Joshi", "neha@example.com • Brand", "Pending")
);

HBox actions = new HBox(10);
Button details = AdminDashboard.outlineButton("View User");
Button suspend = AdminDashboard.outlineButton("Suspend");
Button add = AdminDashboard.primaryButton("Add Admin User");
details.setOnAction(e -> info("User Details", "Open detailed profile and activity for the selected user."));
suspend.setOnAction(e -> info("Account Action", "Selected account can be suspended after confirmation."));
add.setOnAction(e -> info("Admin User", "Admin-user creation can be connected to the authentication layer here."));
actions.getChildren().addAll(details, suspend, add);

getChildren().addAll(header, search, list, actions);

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
