package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class BrandMessagesView extends VBox {

    private final BrandDashboard dashboard;

    private final TextField messageField = new TextField();

    private final Label chatName = new Label();
    private final Label chatType = new Label();

    private final Button profileButton =
            BrandDashboard.outlineButton("View Profile");

    public BrandMessagesView(BrandDashboard dashboard) {
        this.dashboard = dashboard;
        buildUI();
    }

    private void buildUI() {

        setSpacing(18);
        setPadding(
                new Insets(24, 32, 80, 36)
        );

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(4);

        Label title = BrandDashboard.label(
                "Messages",
                24,
                BrandDashboard.WHITE,
                true
        );

        Label subtitle = BrandDashboard.label(
                "Chat with organizers, partners and other business contacts.",
                12,
                BrandDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // CHAT AREA
        // =====================================================

        HBox chatArea = new HBox(16);

        // =====================================================
        // CONVERSATIONS
        // =====================================================

        VBox conversations = BrandDashboard.card();

        conversations.setPrefWidth(300);
        conversations.setMinWidth(300);

        conversations.getChildren().add(
                BrandDashboard.label(
                        "Conversations",
                        17,
                        BrandDashboard.WHITE,
                        true
                )
        );

        conversations.getChildren().addAll(

                conversation(
                        "Rahul Sharma",
                        "Organizer",
                        "Can you join our Manali trip?",
                        "2 min"
                ),

                conversation(
                        "AdventureX",
                        "Partner",
                        "We liked your photography work.",
                        "18 min"
                ),

                conversation(
                        "YatraSetu Events",
                        "Organizer",
                        "Project details have been updated.",
                        "1 hour"
                ),

                conversation(
                        "Priya Patil",
                        "Partner",
                        "Are you available next weekend?",
                        "Yesterday"
                )
        );

        // =====================================================
        // CHAT PANEL
        // =====================================================

        VBox chatPanel = BrandDashboard.card();

        HBox chatHeader = new HBox();

        VBox person = new VBox(3);

        chatName.setText("Rahul Sharma");
        chatName.setStyle(
                "-fx-text-fill:" + BrandDashboard.WHITE + ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        chatType.setText("Organizer • Online");
        chatType.setStyle(
                "-fx-text-fill:" + BrandDashboard.GREEN + ";" +
                "-fx-font-size:10px;"
        );

        person.getChildren().addAll(
                chatName,
                chatType
        );

        Region headerSpacer = new Region();

        HBox.setHgrow(
                headerSpacer,
                Priority.ALWAYS
        );

        profileButton.setOnAction(
                e -> dashboard.showProfile()
        );

        chatHeader.getChildren().addAll(
                person,
                headerSpacer,
                profileButton
        );

        // =====================================================
        // MESSAGES
        // =====================================================

        VBox messages = new VBox(12);

        messages.setPadding(
                new Insets(10, 0, 10, 0)
        );

        messages.getChildren().addAll(

                receivedMessage(
                        "Hi, are you available for our Manali Trek next weekend?",
                        "10:32 AM"
                ),

                sentMessage(
                        "Yes, I am available. What service do you need?",
                        "10:34 AM"
                ),

                receivedMessage(
                        "We need professional travel photography for the group.",
                        "10:35 AM"
                ),

                receivedMessage(
                        "Please send your package and pricing.",
                        "10:36 AM"
                ),

                sentMessage(
                        "Sure. I will send you the details shortly.",
                        "10:37 AM"
                )
        );

        ScrollPane messageScroll =
                new ScrollPane(messages);

        messageScroll.setFitToWidth(true);

        messageScroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        messageScroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        VBox.setVgrow(
                messageScroll,
                Priority.ALWAYS
        );

        // =====================================================
        // INPUT
        // =====================================================

        HBox inputArea = new HBox(10);

        messageField.setPromptText(
                "Type a message..."
        );

        messageField.setPrefHeight(42);

        messageField.setMaxWidth(
                Double.MAX_VALUE
        );

        messageField.setStyle(
                BrandDashboard.inputStyle()
        );

        HBox.setHgrow(
                messageField,
                Priority.ALWAYS
        );

        Button attachButton =
                BrandDashboard.outlineButton("+");

        attachButton.setPrefWidth(42);

        attachButton.setOnAction(
                e -> showAttachmentMessage()
        );

        Button sendButton =
                BrandDashboard.primaryButton("Send");

        sendButton.setPrefWidth(80);

        sendButton.setOnAction(
                e -> sendMessage(messages)
        );

        messageField.setOnAction(
                e -> sendMessage(messages)
        );

        inputArea.getChildren().addAll(
                attachButton,
                messageField,
                sendButton
        );

        // =====================================================
        // CLOSE
        // =====================================================

        Button closeButton =
                BrandDashboard.outlineButton("Close");

        closeButton.setOnAction(
                e -> dashboard.showHome()
        );

        HBox bottom = new HBox();

        bottom.setAlignment(
                Pos.CENTER_RIGHT
        );

        bottom.getChildren().add(
                closeButton
        );

        // =====================================================
        // ADD CHAT PANEL
        // =====================================================

        chatPanel.getChildren().addAll(
                chatHeader,
                messageScroll,
                inputArea,
                bottom
        );

        HBox.setHgrow(
                chatPanel,
                Priority.ALWAYS
        );

        chatArea.getChildren().addAll(
                conversations,
                chatPanel
        );

        VBox.setVgrow(
                chatArea,
                Priority.ALWAYS
        );

        // =====================================================
        // MAIN
        // =====================================================

        getChildren().addAll(
                header,
                chatArea
        );
    }

    // =========================================================
    // CONVERSATION
    // =========================================================

    private VBox conversation(
            String name,
            String type,
            String message,
            String time
    ) {

        VBox card = new VBox(5);

        card.setPadding(
                new Insets(12)
        );

        card.setStyle(
                "-fx-background-color:" +
                BrandDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" +
                BrandDashboard.BORDER +
                ";" +
                "-fx-border-radius:10;"
        );

        HBox top = new HBox();

        Label nameLabel =
                BrandDashboard.label(
                        name,
                        12,
                        BrandDashboard.WHITE,
                        true
                );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label timeLabel =
                BrandDashboard.label(
                        time,
                        9,
                        BrandDashboard.MUTED,
                        false
                );

        top.getChildren().addAll(
                nameLabel,
                spacer,
                timeLabel
        );

        Label typeLabel =
                BrandDashboard.label(
                        type,
                        9,
                        BrandDashboard.ORANGE,
                        true
                );

        Label messageLabel =
                BrandDashboard.label(
                        message,
                        10,
                        BrandDashboard.MUTED,
                        false
                );

        card.getChildren().addAll(
                top,
                typeLabel,
                messageLabel
        );

        card.setOnMouseClicked(
                e -> selectConversation(
                        name,
                        type
                )
        );

        return card;
    }

    // =========================================================
    // RECEIVED MESSAGE
    // =========================================================

    private HBox receivedMessage(
            String message,
            String time
    ) {

        Label text =
                BrandDashboard.label(
                        message,
                        12,
                        BrandDashboard.WHITE,
                        false
                );

        text.setPadding(
                new Insets(10)
        );

        text.setStyle(
                "-fx-background-color:" +
                BrandDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:12;"
        );

        Label timeLabel =
                BrandDashboard.label(
                        time,
                        9,
                        BrandDashboard.MUTED,
                        false
                );

        VBox bubble = new VBox(
                3,
                text,
                timeLabel
        );

        HBox row = new HBox(bubble);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        return row;
    }

    // =========================================================
    // SENT MESSAGE
    // =========================================================

    private HBox sentMessage(
            String message,
            String time
    ) {

        Label text =
                BrandDashboard.label(
                        message,
                        12,
                        BrandDashboard.WHITE,
                        false
                );

        text.setPadding(
                new Insets(10)
        );

        text.setStyle(
                "-fx-background-color:" +
                BrandDashboard.ORANGE +
                ";" +
                "-fx-background-radius:12;"
        );

        Label timeLabel =
                BrandDashboard.label(
                        time,
                        9,
                        BrandDashboard.MUTED,
                        false
                );

        VBox bubble = new VBox(
                3,
                text,
                timeLabel
        );

        HBox row = new HBox(bubble);

        row.setAlignment(
                Pos.CENTER_RIGHT
        );

        return row;
    }

    // =========================================================
    // SEND MESSAGE
    // =========================================================

    private void sendMessage(
            VBox messages
    ) {

        String message =
                messageField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        messages.getChildren().add(
                sentMessage(
                        message,
                        "Now"
                )
        );

        messageField.clear();
    }

    // =========================================================
    // SELECT CONVERSATION
    // =========================================================

    private void selectConversation(
            String name,
            String type
    ) {

        chatName.setText(name);

        chatType.setText(
                type + " • Online"
        );

        messageField.clear();
    }

    // =========================================================
    // ATTACHMENT
    // =========================================================

    private void showAttachmentMessage() {

        showInfo(
                "Attachments",
                "Attachment upload can be connected here."
        );
    }

    // =========================================================
    // ALERT
    // =========================================================

    private void showInfo(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}