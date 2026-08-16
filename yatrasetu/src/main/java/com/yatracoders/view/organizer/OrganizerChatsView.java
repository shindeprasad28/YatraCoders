package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.ArrayList;
import java.util.List;

public class OrganizerChatsView extends VBox {

    private final OrganizerDashboard dashboard;

    // =========================================================
    // CHAT DATA
    // =========================================================

    private final List<ChatData> conversations =
            new ArrayList<>();

    private VBox conversationList;

    private VBox messagesBox;

    private TextArea messageInput;

    private Label activeTitle;

    private Label activeSubtitle;

    private Label contextTitle;

    private Label contextSubtitle;

    private Label chatTypeLabel;

    private VBox contextContent;

    private ChatData activeChat;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public OrganizerChatsView(
            OrganizerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        // Same Organizer page spacing
        setSpacing(20);

        // Same Organizer page padding
        setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        setFillWidth(true);

        loadChats();

        build();
    }

    // =========================================================
    // CHAT DATA
    // =========================================================

    private void loadChats() {

        // -----------------------------------------------------
        // PRIVATE - ACTIVE TRIP GROUP
        // -----------------------------------------------------

        conversations.add(
                new ChatData(
                        "Rajmachi Night Trek",
                        "12 confirmed travelers",
                        "Rohan: Should we carry rain jackets?",
                        "PRIVATE",
                        "TRIP GROUP",
                        "/assets/images/rajmachi.jpeg"
                )
        );

        // -----------------------------------------------------
        // PRIVATE - TRAVELER
        // -----------------------------------------------------

        conversations.add(
                new ChatData(
                        "Rahul Patil",
                        "Himachal • 5 Days • 4 Travelers",
                        "Can we add one more day?",
                        "PRIVATE",
                        "TRAVELER",
                        null
                )
        );

        // -----------------------------------------------------
        // PRIVATE - TRAVELER
        // -----------------------------------------------------

        conversations.add(
                new ChatData(
                        "Sana Kulkarni",
                        "Konkan • 3 Days • 6 Travelers",
                        "I sent the updated budget.",
                        "PRIVATE",
                        "TRAVELER",
                        null
                )
        );

        // -----------------------------------------------------
        // PRIVATE - BRAND
        // -----------------------------------------------------

        conversations.add(
                new ChatData(
                        "WildTrail India",
                        "Brand Partnership",
                        "Can we discuss the sponsorship package?",
                        "PRIVATE",
                        "BRAND",
                        null
                )
        );

        // -----------------------------------------------------
        // PUBLIC - ORGANIZER COMMUNITY
        // -----------------------------------------------------

        conversations.add(
                new ChatData(
                        "YatraSetu Adventure Crew",
                        "1,284 Members",
                        "Welcome everyone to our adventure community!",
                        "PUBLIC",
                        "COMMUNITY",
                        "/assets/images/konkan.jpeg"
                )
        );

        // -----------------------------------------------------
        // PUBLIC - COMMUNITY
        // -----------------------------------------------------

        conversations.add(
                new ChatData(
                        "Weekend Trekkers Community",
                        "Public Community",
                        "Anyone joining the monsoon discussion?",
                        "PUBLIC",
                        "COMMUNITY",
                        "/assets/images/harihar.jpeg"
                )
        );
    }

    // =========================================================
    // BUILD
    // =========================================================

    private void build() {

        // =====================================================
        // PAGE HEADER
        // =====================================================

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Chats",
                        "Manage private conversations, active trip groups and public communities in one place."
                )
        );

        // =====================================================
        // CHAT WORKSPACE
        // =====================================================

        HBox workspace =
                new HBox(
                        0
                );

        workspace.setPrefHeight(
                650
        );

        workspace.setMinHeight(
                600
        );

        // =====================================================
        // LEFT CONVERSATION PANEL
        // =====================================================

        VBox leftPanel =
                buildConversationPanel();

        // =====================================================
        // CENTER CHAT PANEL
        // =====================================================

        VBox centerPanel =
                buildChatPanel();

        // =====================================================
        // RIGHT CONTEXT PANEL
        // =====================================================

        VBox rightPanel =
                buildContextPanel();

        workspace.getChildren().addAll(
                leftPanel,
                centerPanel,
                rightPanel
        );

        HBox.setHgrow(
                centerPanel,
                Priority.ALWAYS
        );

        getChildren().add(
                workspace
        );

        // =====================================================
        // INITIAL CHAT
        // =====================================================

        if (!conversations.isEmpty()) {

            activeChat =
                    conversations.get(0);

            showChat(
                    activeChat
            );
        }
    }

    // =========================================================
    // LEFT PANEL
    // =========================================================

    private VBox buildConversationPanel() {

        VBox panel =
                new VBox();

        panel.setPrefWidth(
                320
        );

        panel.setMinWidth(
                300
        );

        panel.setSpacing(
                12
        );

        panel.setPadding(
                new Insets(
                        16
                )
        );

        panel.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.CARD +
                        ";" +
                        "-fx-border-color:" +
                        OrganizerDashboard.BORDER +
                        ";" +
                        "-fx-border-width:0 1 0 0;"
        );

        // =====================================================
        // SEARCH
        // =====================================================

        TextField search =
                new TextField();

        search.setPromptText(
                "Search conversations..."
        );

        search.setPrefHeight(
                40
        );

        search.setStyle(
                OrganizerDashboard.inputStyle()
        );

        panel.getChildren().add(
                search
        );

        // =====================================================
        // FILTERS
        // =====================================================

        HBox filters =
                new HBox(
                        6
                );

        Button all =
                OrganizerDashboard.primaryButton(
                        "All"
                );

        Button privateButton =
                OrganizerDashboard.outlineButton(
                        "Private"
                );

        Button publicButton =
                OrganizerDashboard.outlineButton(
                        "Public"
                );

        filters.getChildren().addAll(
                all,
                privateButton,
                publicButton
        );

        panel.getChildren().add(
                filters
        );

        // =====================================================
        // CONVERSATION LIST
        // =====================================================

        conversationList =
                new VBox(
                        4
                );

        ScrollPane scroll =
                new ScrollPane(
                        conversationList
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-background:transparent;"
        );

        VBox.setVgrow(
                scroll,
                Priority.ALWAYS
        );

        panel.getChildren().add(
                scroll
        );

        // =====================================================
        // FILTER ACTIONS
        // =====================================================

        all.setOnAction(
                e -> refreshConversationList(
                        "ALL"
                )
        );

        privateButton.setOnAction(
                e -> refreshConversationList(
                        "PRIVATE"
                )
        );

        publicButton.setOnAction(
                e -> refreshConversationList(
                        "PUBLIC"
                )
        );

        // =====================================================
        // SEARCH ACTION
        // =====================================================

        search.textProperty().addListener(
                (obs, oldValue, newValue) ->
                        searchConversations(
                                newValue
                        )
        );

        refreshConversationList(
                "ALL"
        );

        return panel;
    }

    // =========================================================
    // REFRESH CONVERSATION LIST
    // =========================================================

    private void refreshConversationList(
            String filter
    ) {

        conversationList
                .getChildren()
                .clear();

        for (
                ChatData chat :
                conversations
        ) {

            if (
                    filter.equals("ALL")
                            ||
                    chat.type.equals(filter)
            ) {

                conversationList
                        .getChildren()
                        .add(
                                conversationItem(
                                        chat
                                )
                        );
            }
        }
    }

    // =========================================================
    // SEARCH
    // =========================================================

    private void searchConversations(
            String text
    ) {

        String query =
                text == null
                        ? ""
                        : text.trim()
                                .toLowerCase();

        conversationList
                .getChildren()
                .clear();

        for (
                ChatData chat :
                conversations
        ) {

            if (
                    chat.name
                            .toLowerCase()
                            .contains(query)
                            ||
                    chat.subtitle
                            .toLowerCase()
                            .contains(query)
                            ||
                    chat.lastMessage
                            .toLowerCase()
                            .contains(query)
            ) {

                conversationList
                        .getChildren()
                        .add(
                                conversationItem(
                                        chat
                                )
                        );
            }
        }
    }

    // =========================================================
    // CONVERSATION ITEM
    // =========================================================

    private VBox conversationItem(
            ChatData chat
    ) {

        VBox item =
                new VBox(
                        5
                );

        item.setPadding(
                new Insets(
                        12
                )
        );

        item.setMaxWidth(
                Double.MAX_VALUE
        );

        boolean active =
                activeChat == chat;

        item.setStyle(
                "-fx-background-color:" +
                        (
                                active
                                        ? OrganizerDashboard.GREEN_DARK
                                        : OrganizerDashboard.CARD_2
                        ) +
                        ";" +
                        "-fx-background-radius:10;" +
                        "-fx-border-color:" +
                        (
                                active
                                        ? OrganizerDashboard.GREEN
                                        : OrganizerDashboard.BORDER
                        ) +
                        ";" +
                        "-fx-border-radius:10;"
        );

        // =====================================================
        // NAME + TYPE
        // =====================================================

        HBox header =
                new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        Label name =
                OrganizerDashboard.label(
                        chat.name,
                        14,
                        OrganizerDashboard.TEXT,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label type =
                OrganizerDashboard.label(
                        chat.type,
                        9,
                        chat.type.equals("PUBLIC")
                                ? OrganizerDashboard.GREEN
                                : OrganizerDashboard.ORANGE_LIGHT,
                        true
                );

        header.getChildren().addAll(
                name,
                spacer,
                type
        );

        // =====================================================
        // SUBTITLE
        // =====================================================

        Label subtitle =
                OrganizerDashboard.label(
                        chat.subtitle,
                        10,
                        OrganizerDashboard.MUTED,
                        false
                );

        // =====================================================
        // LAST MESSAGE
        // =====================================================

        Label last =
                OrganizerDashboard.label(
                        chat.lastMessage,
                        11,
                        OrganizerDashboard.MUTED,
                        false
                );

        last.setMaxWidth(
                260
        );

        // =====================================================
        // CATEGORY
        // =====================================================

        Label category =
                OrganizerDashboard.label(
                        chat.category,
                        9,
                        OrganizerDashboard.GREEN,
                        true
                );

        item.getChildren().addAll(
                header,
                subtitle,
                last,
                category
        );

        // =====================================================
        // CLICK
        // =====================================================

        item.setOnMouseClicked(
                e -> {

                    activeChat =
                            chat;

                    refreshConversationList(
                            "ALL"
                    );

                    showChat(
                            chat
                    );
                }
        );

        return item;
    }

    // =========================================================
    // CENTER CHAT PANEL
    // =========================================================

    private VBox buildChatPanel() {

        VBox panel =
                new VBox();

        panel.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.BG +
                        ";"
        );

        // =====================================================
        // CHAT HEADER
        // =====================================================

        HBox header =
                new HBox(
                        12
                );

        header.setPadding(
                new Insets(
                        16
                )
        );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox titleBox =
                new VBox(
                        4
                );

        activeTitle =
                OrganizerDashboard.label(
                        "Select a conversation",
                        19,
                        OrganizerDashboard.TEXT,
                        true
                );

        activeSubtitle =
                OrganizerDashboard.label(
                        "",
                        11,
                        OrganizerDashboard.MUTED,
                        false
                );

        titleBox.getChildren().addAll(
                activeTitle,
                activeSubtitle
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        chatTypeLabel =
                OrganizerDashboard.label(
                        "",
                        10,
                        OrganizerDashboard.GREEN,
                        true
                );

        Button pin =
                OrganizerDashboard.outlineButton(
                        "Pin"
                );

        Button members =
                OrganizerDashboard.outlineButton(
                        "Members"
                );

        header.getChildren().addAll(
                titleBox,
                spacer,
                chatTypeLabel,
                pin,
                members
        );

        panel.getChildren().add(
                header
        );

        // =====================================================
        // SEPARATOR
        // =====================================================

        Separator separator =
                new Separator();

        separator.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.BORDER +
                        ";"
        );

        panel.getChildren().add(
                separator
        );

        // =====================================================
        // MESSAGE AREA
        // =====================================================

        messagesBox =
                new VBox(
                        14
                );

        messagesBox.setPadding(
                new Insets(
                        20
                )
        );

        ScrollPane messagesScroll =
                new ScrollPane(
                        messagesBox
                );

        messagesScroll.setFitToWidth(
                true
        );

        messagesScroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        messagesScroll.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-background:transparent;"
        );

        VBox.setVgrow(
                messagesScroll,
                Priority.ALWAYS
        );

        panel.getChildren().add(
                messagesScroll
        );

        // =====================================================
        // COMPOSER
        // =====================================================

        VBox composer =
                new VBox(
                        8
                );

        composer.setPadding(
                new Insets(
                        12
                )
        );

        // -----------------------------------------------------
        // QUICK ACTIONS
        // -----------------------------------------------------

        HBox quickActions =
                new HBox(
                        8
                );

        Button announcement =
                OrganizerDashboard.outlineButton(
                        "Announcement"
                );

        Button itinerary =
                OrganizerDashboard.outlineButton(
                        "Itinerary"
                );

        Button pickup =
                OrganizerDashboard.outlineButton(
                        "Pickup Point"
                );

        Button payment =
                OrganizerDashboard.outlineButton(
                        "Payment Reminder"
                );

        quickActions.getChildren().addAll(
                announcement,
                itinerary,
                pickup,
                payment
        );

        composer.getChildren().add(
                quickActions
        );

        // -----------------------------------------------------
        // INPUT
        // -----------------------------------------------------

        HBox inputRow =
                new HBox(
                        8
                );

        messageInput =
                new TextArea();

        messageInput.setPromptText(
                "Type a message..."
        );

        messageInput.setPrefRowCount(
                2
        );

        messageInput.setWrapText(
                true
        );

        messageInput.setStyle(
                OrganizerDashboard.inputStyle()
        );

        Button send =
                OrganizerDashboard.primaryButton(
                        "Send"
                );

        send.setOnAction(
                e -> sendMessage()
        );

        HBox.setHgrow(
                messageInput,
                Priority.ALWAYS
        );

        inputRow.getChildren().addAll(
                messageInput,
                send
        );

        composer.getChildren().add(
                inputRow
        );

        panel.getChildren().add(
                composer
        );

        return panel;
    }

    // =========================================================
    // SHOW CHAT
    // =========================================================

    private void showChat(
            ChatData chat
    ) {

        activeChat =
                chat;

        activeTitle.setText(
                chat.name
        );

        activeSubtitle.setText(
                chat.subtitle
        );

        chatTypeLabel.setText(
                chat.type
                        + " • "
                        + chat.category
        );

        messagesBox
                .getChildren()
                .clear();

        // =====================================================
        // DATE
        // =====================================================

        Label date =
                OrganizerDashboard.label(
                        "16 AUGUST 2026 • TODAY",
                        10,
                        OrganizerDashboard.MUTED,
                        true
                );

        date.setAlignment(
                Pos.CENTER
        );

        date.setMaxWidth(
                Double.MAX_VALUE
        );

        messagesBox.getChildren().add(
                date
        );

        // =====================================================
        // CHAT-SPECIFIC MESSAGES
        // =====================================================

        if (
                chat.category.equals(
                        "TRIP GROUP"
                )
        ) {

            addMessage(
                    "Organizer",
                    "Good morning team! The bus has arrived at the pickup point. Please gather in the next 15 minutes.",
                    true
            );

            addMessage(
                    "Rohan",
                    "Should we carry rain jackets?",
                    false
            );

            addMessage(
                    "Sana",
                    "Reached the pickup spot. Waiting near the cafe.",
                    false
            );

            addMessage(
                    "Organizer",
                    "Yes, everyone should carry rain protection and trekking shoes.",
                    true
            );
        }

        else if (
                chat.category.equals(
                        "TRAVELER"
                )
        ) {

            addMessage(
                    "Rahul Patil",
                    "Hi, can we customize the itinerary?",
                    false
            );

            addMessage(
                    "Organizer",
                    "Yes. Tell me which activities you want to add.",
                    true
            );

            addMessage(
                    "Rahul Patil",
                    chat.lastMessage,
                    false
            );
        }

        else if (
                chat.category.equals(
                        "BRAND"
                )
        ) {

            addMessage(
                    "WildTrail India",
                    "Can we discuss the sponsorship package?",
                    false
            );

            addMessage(
                    "Organizer",
                    "Sure. I can share our upcoming trek calendar.",
                    true
            );

            addMessage(
                    "WildTrail India",
                    "That would be great. We are interested in Rajmachi and Konkan trips.",
                    false
            );
        }

        else if (
                chat.category.equals(
                        "COMMUNITY"
                )
        ) {

            addMessage(
                    "Organizer",
                    "Welcome everyone to our adventure community!",
                    true
            );

            addMessage(
                    "Aniket",
                    "Anyone planning a monsoon trek this weekend?",
                    false
            );

            addMessage(
                    "Priya",
                    "Looking for a beginner-friendly trek.",
                    false
            );

            addMessage(
                    "Organizer",
                    "Check the upcoming trips section for available options.",
                    true
            );
        }

        // =====================================================
        // CONTEXT
        // =====================================================

        updateContext(
                chat
        );
    }

    // =========================================================
    // ADD MESSAGE
    // =========================================================

    private void addMessage(
            String sender,
            String text,
            boolean own
    ) {

        VBox wrapper =
                new VBox(
                        3
                );

        wrapper.setMaxWidth(
                500
        );

        if (own) {

            wrapper.setAlignment(
                    Pos.TOP_RIGHT
            );

        } else {

            wrapper.setAlignment(
                    Pos.TOP_LEFT
            );
        }

        Label meta =
                OrganizerDashboard.label(
                        sender
                                + "   "
                                + "08:15 AM",
                        10,
                        own
                                ? OrganizerDashboard.ORANGE_LIGHT
                                : OrganizerDashboard.GREEN,
                        true
                );

        Label message =
                OrganizerDashboard.label(
                        text,
                        13,
                        OrganizerDashboard.TEXT,
                        false
                );

        message.setWrapText(
                true
        );

        message.setPadding(
                new Insets(
                        12
                )
        );

        message.setMaxWidth(
                500
        );

        message.setStyle(
                "-fx-background-color:" +
                        (
                                own
                                        ? OrganizerDashboard.ORANGE
                                        : OrganizerDashboard.CARD_2
                        ) +
                        ";" +
                        "-fx-background-radius:12;"
        );

        wrapper.getChildren().addAll(
                meta,
                message
        );

        if (own) {

            HBox row =
                    new HBox(
                            wrapper
                    );

            row.setAlignment(
                    Pos.TOP_RIGHT
            );

            messagesBox.getChildren().add(
                    row
            );

        } else {

            HBox row =
                    new HBox(
                            wrapper
                    );

            row.setAlignment(
                    Pos.TOP_LEFT
            );

            messagesBox.getChildren().add(
                    row
            );
        }
    }

    // =========================================================
    // SEND MESSAGE
    // =========================================================

    private void sendMessage() {

        if (activeChat == null) {
            return;
        }

        String text =
                messageInput
                        .getText()
                        .trim();

        if (text.isEmpty()) {
            return;
        }

        addMessage(
                "Organizer",
                text,
                true
        );

        activeChat.lastMessage =
                text;

        messageInput.clear();
    }

    // =========================================================
    // RIGHT CONTEXT PANEL
    // =========================================================

    private VBox buildContextPanel() {

        VBox panel =
                new VBox(
                        14
                );

        panel.setPrefWidth(
                280
        );

        panel.setMinWidth(
                260
        );

        panel.setPadding(
                new Insets(
                        16
                )
        );

        panel.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.CARD +
                        ";" +
                        "-fx-border-color:" +
                        OrganizerDashboard.BORDER +
                        ";" +
                        "-fx-border-width:0 0 0 1;"
        );

        // =====================================================
        // TITLE
        // =====================================================

        contextTitle =
                OrganizerDashboard.label(
                        "Conversation Details",
                        18,
                        OrganizerDashboard.TEXT,
                        true
                );

        contextSubtitle =
                OrganizerDashboard.label(
                        "",
                        11,
                        OrganizerDashboard.MUTED,
                        false
                );

        panel.getChildren().addAll(
                contextTitle,
                contextSubtitle
        );

        // =====================================================
        // CONTENT
        // =====================================================

        contextContent =
                new VBox(
                        10
                );

        panel.getChildren().add(
                contextContent
        );

        return panel;
    }

    // =========================================================
    // UPDATE CONTEXT
    // =========================================================

    private void updateContext(
            ChatData chat
    ) {

        contextTitle.setText(
                chat.name
        );

        contextSubtitle.setText(
                chat.category
                        + " • "
                        + chat.type
        );

        contextContent
                .getChildren()
                .clear();

        // =====================================================
        // TRIP GROUP
        // =====================================================

        if (
                chat.category.equals(
                        "TRIP GROUP"
                )
        ) {

            contextContent.getChildren().addAll(

                    OrganizerDashboard.label(
                            "ACTIVE TRIP",
                            10,
                            OrganizerDashboard.GREEN,
                            true
                    ),

                    OrganizerDashboard.label(
                            "Rajmachi Night Trek",
                            17,
                            OrganizerDashboard.TEXT,
                            true
                    ),

                    OrganizerDashboard.label(
                            "Lonavala • 1N/2D",
                            12,
                            OrganizerDashboard.MUTED,
                            false
                    ),

                    detail(
                            "Travelers",
                            "12 confirmed"
                    ),

                    detail(
                            "Status",
                            "Active"
                    ),

                    detail(
                            "Group Type",
                            "Private Trip Group"
                    )
            );
        }

        // =====================================================
        // TRAVELER
        // =====================================================

        else if (
                chat.category.equals(
                        "TRAVELER"
                )
        ) {

            contextContent.getChildren().addAll(

                    OrganizerDashboard.label(
                            "TRAVELER",
                            10,
                            OrganizerDashboard.GREEN,
                            true
                    ),

                    OrganizerDashboard.label(
                            chat.name,
                            17,
                            OrganizerDashboard.TEXT,
                            true
                    ),

                    detail(
                            "Conversation",
                            "Private"
                    ),

                    detail(
                            "Trip",
                            "Custom Trip"
                    ),

                    detail(
                            "Status",
                            "Negotiating"
                    )
            );
        }

        // =====================================================
        // BRAND
        // =====================================================

        else if (
                chat.category.equals(
                        "BRAND"
                )
        ) {

            contextContent.getChildren().addAll(

                    OrganizerDashboard.label(
                            "BRAND PARTNER",
                            10,
                            OrganizerDashboard.ORANGE_LIGHT,
                            true
                    ),

                    OrganizerDashboard.label(
                            chat.name,
                            17,
                            OrganizerDashboard.TEXT,
                            true
                    ),

                    detail(
                            "Conversation",
                            "Private"
                    ),

                    detail(
                            "Type",
                            "Sponsorship"
                    ),

                    detail(
                            "Status",
                            "Active Discussion"
                    )
            );
        }

        // =====================================================
        // COMMUNITY
        // =====================================================

        else {

            contextContent.getChildren().addAll(

                    OrganizerDashboard.label(
                            "PUBLIC COMMUNITY",
                            10,
                            OrganizerDashboard.GREEN,
                            true
                    ),

                    OrganizerDashboard.label(
                            chat.name,
                            17,
                            OrganizerDashboard.TEXT,
                            true
                    ),

                    detail(
                            "Visibility",
                            "Public"
                    ),

                    detail(
                            "Members",
                            chat.subtitle
                    ),

                    detail(
                            "Organizer Role",
                            "Participant"
                    )
            );
        }

        // =====================================================
        // ACTIONS
        // =====================================================

        Button viewProfile =
                OrganizerDashboard.outlineButton(
                        "View Details"
                );

        Button close =
                OrganizerDashboard.outlineButton(
                        "Close Conversation"
                );

        contextContent.getChildren().addAll(
                viewProfile,
                close
        );
    }

    // =========================================================
    // DETAIL ROW
    // =========================================================

    private VBox detail(
            String label,
            String value
    ) {

        VBox box =
                new VBox(
                        3
                );

        box.setPadding(
                new Insets(
                        10
                )
        );

        box.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.CARD_2 +
                        ";" +
                        "-fx-background-radius:10;"
        );

        box.getChildren().addAll(

                OrganizerDashboard.label(
                        label,
                        10,
                        OrganizerDashboard.MUTED,
                        true
                ),

                OrganizerDashboard.label(
                        value,
                        12,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        return box;
    }

    // =========================================================
    // CHAT DATA
    // =========================================================

    private static class ChatData {

        private final String name;

        private final String subtitle;

        private String lastMessage;

        private final String type;

        private final String category;

        private final String image;

        private ChatData(
                String name,
                String subtitle,
                String lastMessage,
                String type,
                String category,
                String image
        ) {

            this.name =
                    name;

            this.subtitle =
                    subtitle;

            this.lastMessage =
                    lastMessage;

            this.type =
                    type;

            this.category =
                    category;

            this.image =
                    image;
        }
    }
}