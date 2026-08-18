package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminRequestsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminRequestsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Request & Approval Center",
        "Review pending verification, collaboration and platform requests."
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Pending Requests", 17, AdminDashboard.WHITE, true),
        row("TrailVista brand verification", "Business documents submitted for review.", "Pending"),
        row("AdventureX organizer verification", "Identity and organizer documents submitted.", "Pending"),
        row("PixelTrail partner approval", "Portfolio and service profile submitted.", "Pending"),
        row("Sponsorship moderation", "MountainPro collaboration needs admin review.", "Pending")
);

HBox actions = new HBox(10);
Button approve = AdminDashboard.primaryButton("Approve");
Button reject = AdminDashboard.outlineButton("Reject");
Button view = AdminDashboard.outlineButton("View Request");

approve.setOnAction(e -> info("Approve", "Selected request can be approved after validation."));
reject.setOnAction(e -> info("Reject", "Selected request can be rejected with an admin reason."));
view.setOnAction(e -> info("Request", "Open complete request details and submitted documents."));
actions.getChildren().addAll(approve, reject, view);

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
