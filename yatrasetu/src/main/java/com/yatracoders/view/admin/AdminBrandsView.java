package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminBrandsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminBrandsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Brand Management",
        "Manage brand profiles, products and business verification."
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Brand Profiles", 17, AdminDashboard.WHITE, true),
        row("PeakGear", "Travel gear • 4 products • Mumbai", "Approved"),
        row("TrailVista", "Outdoor equipment • 8 products • Pune", "Pending"),
        row("MountainPro Gear", "Travel accessories • 6 products • Delhi", "Approved"),
        row("NomadLife", "Travel lifestyle • verification pending", "Pending")
);

HBox actions = new HBox(10);
Button verify = AdminDashboard.primaryButton("Review Verification");
Button details = AdminDashboard.outlineButton("View Brand Details");
verify.setOnAction(e -> info("Brand Verification", "Review brand identity, business documents and submitted information."));
details.setOnAction(e -> info("Brand Details", "Open brand profile, products, campaigns and sponsorship activity."));
actions.getChildren().addAll(verify, details);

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
