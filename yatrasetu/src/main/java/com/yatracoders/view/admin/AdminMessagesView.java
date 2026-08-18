package com.yatracoders.view.admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminMessagesView extends VBox {

    private final AdminDashboard dashboard;
    private final TextField messageField = new TextField();

    public AdminMessagesView(AdminDashboard dashboard) {
        this.dashboard = dashboard;
        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));
        buildUI();
    }

    private void buildUI() {
        getChildren().add(AdminDashboard.sectionTitle(
                "Messages",
                "Manage support conversations and important platform communications."
        ));

        HBox area = new HBox(16);

        VBox conversations = AdminDashboard.card();
        conversations.setPrefWidth(300);
        conversations.setMinWidth(300);
        conversations.getChildren().add(AdminDashboard.label("Conversations", 17, AdminDashboard.WHITE, true));
        conversations.getChildren().addAll(
                conversation("Rahul Sharma", "Organizer", "I need help with verification."),
                conversation("TrailVista", "Brand", "Our documents are ready for review."),
                conversation("PixelTrail", "Partner", "Payment status needs clarification."),
                conversation("Priya Patil", "User", "I want to report a campaign.")
        );

        VBox chat = AdminDashboard.card();
        VBox chatMessages = new VBox(10);
        chatMessages.getChildren().addAll(
                received("Hello Admin, can you check our verification?", "10:20 AM"),
                sent("Sure. I will review the submitted documents.", "10:22 AM"),
                received("Thank you.", "10:23 AM")
        );

        ScrollPane scroll = new ScrollPane(chatMessages);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background-color:transparent;-fx-background:transparent;-fx-border-color:transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        messageField.setPromptText("Type an admin/support message...");
        messageField.setPrefHeight(42);
        AdminDashboard.styleInput(messageField);
        HBox.setHgrow(messageField, Priority.ALWAYS);

        Button send = AdminDashboard.primaryButton("Send");
        send.setOnAction(e -> {
            String text = messageField.getText().trim();
            if (!text.isEmpty()) {
                chatMessages.getChildren().add(sent(text, "Now"));
                messageField.clear();
            }
        });

        HBox input = new HBox(10, messageField, send);
        chat.getChildren().addAll(
                AdminDashboard.label("Rahul Sharma • Organizer", 16, AdminDashboard.WHITE, true),
                scroll,
                input
        );

        HBox.setHgrow(chat, Priority.ALWAYS);
        area.getChildren().addAll(conversations, chat);
        VBox.setVgrow(area, Priority.ALWAYS);

        getChildren().add(area);
    }

    private VBox conversation(String name, String type, String message) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(12));
        card.setStyle(
                "-fx-background-color:" + AdminDashboard.CARD_2 + ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + AdminDashboard.BORDER + ";" +
                "-fx-border-radius:10;"
        );
        card.getChildren().addAll(
                AdminDashboard.label(name, 12, AdminDashboard.WHITE, true),
                AdminDashboard.label(type, 9, AdminDashboard.ORANGE, true),
                AdminDashboard.label(message, 10, AdminDashboard.MUTED, false)
        );
        card.setOnMouseClicked(e -> info("Conversation", "Opened conversation with " + name + "."));
        return card;
    }

    private HBox received(String message, String time) {
        Label text = AdminDashboard.label(message, 12, AdminDashboard.WHITE, false);
        text.setPadding(new Insets(10));
        text.setStyle("-fx-background-color:" + AdminDashboard.CARD_2 + ";-fx-background-radius:12;");
        VBox bubble = new VBox(3, text, AdminDashboard.label(time, 9, AdminDashboard.MUTED, false));
        HBox row = new HBox(bubble);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private HBox sent(String message, String time) {
        Label text = AdminDashboard.label(message, 12, AdminDashboard.WHITE, false);
        text.setPadding(new Insets(10));
        text.setStyle("-fx-background-color:" + AdminDashboard.ORANGE + ";-fx-background-radius:12;");
        VBox bubble = new VBox(3, text, AdminDashboard.label(time, 9, AdminDashboard.MUTED, false));
        HBox row = new HBox(bubble);
        row.setAlignment(Pos.CENTER_RIGHT);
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
