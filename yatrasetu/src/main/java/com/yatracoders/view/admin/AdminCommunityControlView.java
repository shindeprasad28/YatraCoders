package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminCommunityControlView extends VBox {

    private final AdminDashboard dashboard;

    public AdminCommunityControlView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {
        VBox header = AdminDashboard.sectionTitle(
                "Community & Chat Control",
                "Central moderation for traveler community, organizer/partner/brand chats and platform communications."
        );

        HBox stats = new HBox(12,
                AdminDashboard.statCard("COMMUNITY POSTS", "4,826", "+9.2%"),
                AdminDashboard.statCard("ACTIVE CHATS", "1,184", "Across all roles"),
                AdminDashboard.statCard("REPORTS", "37", "12 need review"),
                AdminDashboard.statCard("BLOCKED ATTEMPTS", "126", "This month")
        );

        VBox moderation = AdminDashboard.card();
        moderation.getChildren().addAll(
                AdminDashboard.label("Platform Moderation Rules", 17, AdminDashboard.WHITE, true),
                ruleRow("Phone numbers", "Flag or block direct phone-number sharing in public/community chats.", true),
                ruleRow("Email addresses", "Flag email exchange that attempts to move a transaction outside YatraSetu.", true),
                ruleRow("External payment details", "Detect UPI IDs, bank details and payment instructions in platform chats.", true),
                ruleRow("External URLs / social handles", "Flag links and handles used to bypass platform communication or booking.", true),
                ruleRow("Suspicious transaction language", "Send risky messages for moderation review instead of silently deleting them.", true)
        );

        VBox community = AdminDashboard.card();
        community.getChildren().addAll(
                AdminDashboard.label("Traveler Community — Admin Control", 17, AdminDashboard.WHITE, true),
                activity("Reported posts", "12 posts waiting for admin review.", "Review"),
                activity("Reported comments", "8 comments flagged by travelers.", "Review"),
                activity("Community bans", "5 users currently restricted.", "Manage"),
                activity("Announcements", "Publish official YatraSetu community announcements.", "Publish")
        );

        VBox chat = AdminDashboard.card();
        chat.getChildren().addAll(
                AdminDashboard.label("All Application Chats", 17, AdminDashboard.WHITE, true),
                activity("Organizer ↔ Partner", "Monitor reported conversations and moderation flags.", "Open"),
                activity("Organizer ↔ Brand", "Monitor sponsorship/campaign conversations.", "Open"),
                activity("Partner ↔ Brand", "Monitor service and campaign conversations.", "Open"),
                activity("Traveler ↔ Organizer", "Monitor reported booking/trip conversations.", "Open"),
                activity("Traveler Community", "Community chat remains under Admin moderation.", "Open")
        );

        HBox actions = new HBox(10,
                AdminDashboard.primaryButton("Moderation Queue"),
                AdminDashboard.outlineButton("Blocked Keywords"),
                AdminDashboard.outlineButton("Community Settings"),
                AdminDashboard.outlineButton("Chat Audit Log")
        );
        ((Button) actions.getChildren().get(0)).setOnAction(e -> dashboard.showReports());
        ((Button) actions.getChildren().get(1)).setOnAction(e -> info("Blocked Keywords", "Keyword and pattern management can be connected to the moderation service here."));
        ((Button) actions.getChildren().get(2)).setOnAction(e -> info("Community Settings", "Community visibility, posting permissions and moderation settings can be managed here."));
        ((Button) actions.getChildren().get(3)).setOnAction(e -> info("Chat Audit Log", "Chat moderation audit logs can be connected to the backend here."));

        getChildren().addAll(header, stats, moderation, community, chat, actions);
    }

    private HBox ruleRow(String title, String description, boolean enabled) {
        VBox info = new VBox(3,
                AdminDashboard.label(title, 12, AdminDashboard.WHITE, true),
                AdminDashboard.label(description, 10, AdminDashboard.MUTED, false)
        );
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        CheckBox box = new CheckBox();
        box.setSelected(enabled);
        HBox row = new HBox(12, info, spacer, box);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(9, 0, 9, 0));
        return row;
    }

    private HBox activity(String title, String description, String actionText) {
        VBox info = new VBox(3,
                AdminDashboard.label(title, 12, AdminDashboard.WHITE, true),
                AdminDashboard.label(description, 10, AdminDashboard.MUTED, false)
        );
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Button action = AdminDashboard.outlineButton(actionText);
        action.setOnAction(e -> info("Admin Control", title + " selected."));
        HBox row = new HBox(12, info, spacer, action);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(10));
        row.setStyle("-fx-background-color:" + AdminDashboard.CARD_2 + ";-fx-background-radius:10;-fx-border-color:" + AdminDashboard.BORDER + ";-fx-border-radius:10;");
        return row;
    }

    private void info(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
