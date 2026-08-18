package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminPaymentsView extends VBox {

    private final AdminDashboard dashboard;

    public AdminPaymentsView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Payments & Payouts",
        "Monitor sponsorship transactions, payouts and payment issues."
);

HBox stats = new HBox(12,
        AdminDashboard.statCard("TRANSACTIONS", "286", "Current period"),
        AdminDashboard.statCard("REVENUE", "₹8.42L", "Platform activity"),
        AdminDashboard.statCard("PENDING", "₹74K", "Awaiting payout"),
        AdminDashboard.statCard("REFUNDS", "₹18K", "Processed")
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Recent Transactions", 17, AdminDashboard.WHITE, true),
        row("PeakGear → MountainPro", "Sponsorship • ₹15,000", "Completed"),
        row("PixelTrail → AdventureX", "Campaign service • ₹25,000", "Pending"),
        row("TrailVista → WildTrail", "Gear promotion • ₹12,000", "Completed"),
        row("TravelCreator → TravelNest", "Social campaign • ₹10,000", "Pending")
);

HBox actions = new HBox(10);
Button transaction = AdminDashboard.outlineButton("View Transaction");
Button payout = AdminDashboard.primaryButton("Review Payout");
transaction.setOnAction(e -> info("Transaction", "Open payment reference, participants, amount and status."));
payout.setOnAction(e -> info("Payout", "Review payout eligibility and payment details."));
actions.getChildren().addAll(transaction, payout);

getChildren().addAll(header, stats, list, actions);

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
