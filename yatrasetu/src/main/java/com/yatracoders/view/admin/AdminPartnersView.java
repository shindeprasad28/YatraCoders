package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminPartnersView extends VBox {

    private final AdminDashboard dashboard;

    public AdminPartnersView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Partner Management",
        "Review professional partners, their services and verification status."
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Partner Profiles", 17, AdminDashboard.WHITE, true),
        row("Rahul Photography", "Photography • Mumbai • 4.9 rating", "Approved"),
        row("PixelTrail Studio", "Videography • Pune • 4.7 rating", "Pending"),
        row("TravelCreator", "Social Media • Pan India • 4.8 rating", "Approved"),
        row("GuidePro", "Tour Guiding • Himachal • documents pending", "Pending")
);

HBox actions = new HBox(10);
Button verify = AdminDashboard.primaryButton("Review Verification");
Button services = AdminDashboard.outlineButton("View Services");
verify.setOnAction(e -> info("Partner Verification", "Review identity, portfolio and business/service documents."));
services.setOnAction(e -> info("Partner Services", "Open the partner's published services and pricing."));
actions.getChildren().addAll(verify, services);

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
