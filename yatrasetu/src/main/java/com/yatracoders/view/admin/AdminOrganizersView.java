package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminOrganizersView extends VBox {

    private final AdminDashboard dashboard;

    public AdminOrganizersView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Organizer Management",
        "Verify organizer profiles and monitor organizer activity."
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Organizer Profiles", 17, AdminDashboard.WHITE, true),
        row("MountainPro", "Manali trips • 4.8 rating • 128 bookings", "Approved"),
        row("AdventureX", "Adventure tours • 4.6 rating • 82 bookings", "Pending"),
        row("WildTrail", "Trekking experiences • 4.9 rating • 64 bookings", "Approved"),
        row("TravelNest", "Travel events • verification documents missing", "Pending")
);

HBox actions = new HBox(10);
Button verify = AdminDashboard.primaryButton("Review Verification");
Button profile = AdminDashboard.outlineButton("View Organizer");
verify.setOnAction(e -> info("Verification", "Organizer documents and business details can be reviewed here."));
profile.setOnAction(e -> info("Organizer Profile", "Open complete organizer profile, campaigns and reviews."));
actions.getChildren().addAll(verify, profile);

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
