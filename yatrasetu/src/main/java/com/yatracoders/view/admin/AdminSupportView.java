package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminSupportView extends VBox {

    private final AdminDashboard dashboard;

    public AdminSupportView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {

VBox header = AdminDashboard.sectionTitle(
        "Support Center",
        "Manage support tickets, complaints and help content."
);

VBox list = AdminDashboard.card();
list.getChildren().addAll(
        AdminDashboard.label("Support Tickets", 17, AdminDashboard.WHITE, true),
        row("Ticket #1042", "User cannot complete brand verification.", "Pending"),
        row("Ticket #1038", "Organizer asked about sponsorship payout.", "Pending"),
        row("Ticket #1031", "Partner requested profile update.", "Completed"),
        row("Ticket #1027", "User asked about campaign rules.", "Completed")
);

HBox actions = new HBox(10);
Button ticket = AdminDashboard.primaryButton("Open Ticket");
Button faq = AdminDashboard.outlineButton("Manage FAQ");
ticket.setOnAction(e -> info("Support Ticket", "Open ticket details and user conversation."));
faq.setOnAction(e -> info("FAQ", "FAQ creation and editing can be connected here."));
actions.getChildren().addAll(ticket, faq);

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
