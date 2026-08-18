package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminSponsorshipsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminSponsorshipsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Sponsorship Management",
        "Monitor opportunities and collaborations between organizers, brands and partners."
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Sponsorship Activity", 17, AdminDashboard.WHITE, true),
        row("MountainPro • Travel Photography", "Brand: PeakGear • Budget ₹15,000", "Active"),
        row("AdventureX • Adventure Video", "Partner: PixelTrail • Budget ₹25,000", "Pending"),
        row("WildTrail • Gear Promotion", "Brand: TrailVista • Budget ₹12,000", "Completed"),
        row("TravelNest • Social Campaign", "Partner: TravelCreator • Budget ₹10,000", "Active")
);

HBox actions = new HBox(10);
Button details = AdminDashboard.outlineButton("View Details");
Button moderate = AdminDashboard.primaryButton("Moderate Sponsorship");
details.setOnAction(e -> info("Sponsorship Details", "Open organizer, brand/partner, budget and proposal information."));
moderate.setOnAction(e -> info("Moderation", "Admin can approve, reject or flag a sponsorship after review."));
actions.getChildren().addAll(details, moderate);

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
