package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminCampaignsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminCampaignsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Campaign Management",
        "Monitor active, upcoming and completed campaigns."
);

HBox stats = new HBox(12,
        AdminDashboard.statCard("ACTIVE", "14", "Currently running"),
        AdminDashboard.statCard("UPCOMING", "21", "Scheduled"),
        AdminDashboard.statCard("COMPLETED", "33", "This period")
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Campaigns", 17, AdminDashboard.WHITE, true),
        row("Manali Photography Campaign", "MountainPro • PeakGear • ₹15,000", "Active"),
        row("Himachal Adventure Reels", "AdventureX • PixelTrail • ₹25,000", "Active"),
        row("Uttarakhand Gear Promotion", "WildTrail • TrailVista • ₹12,000", "Completed"),
        row("Pan India Travel Content", "TravelNest • TravelCreator • ₹10,000", "Upcoming")
);

getChildren().addAll(header, stats, list);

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
