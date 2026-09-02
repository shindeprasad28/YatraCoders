package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.ArrayList;
import java.util.List;

public class OrganizerChatsView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;

    private String selectedTraveler;
    private String selectedDestination;
    private String selectedGroup;
    private String selectedBudget;
    private String selectedStatus;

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

    private Label chatTypeLabel;

    private Label contextTitle;

    private Label contextSubtitle;

    private VBox contextContent;

    private ChatData activeChat;

    // =========================================================
    // NORMAL CONSTRUCTOR
    // =========================================================


    // =========================================================
    // CUSTOM REQUEST CHAT CONSTRUCTOR
    //
    // Opens the selected traveler directly in PRIVATE chat.
    // =========================================================


    // =========================================================
    // LOAD CHATS
    // =========================================================

    private void loadChats() {

        // =====================================================
        // PRIVATE - ACTIVE TRIP GROUP
        // =====================================================

        conversations.add(
                new ChatData(
                        "Rajmachi Night Trek",
                        "12 confirmed travelers",
                        "Rohan: Should we carry rain jackets?",
                        "PRIVATE",
                        "TRIP GROUP"
                )
        );

        // =====================================================
        // PRIVATE - TRAVELER
        // =====================================================

        conversations.add(
                new ChatData(
                        "Rahul Patil",
                        "Himachal • 5 Days • 4 Travelers",
                        "Can we add one more day?",
                        "PRIVATE",
                        "TRAVELER"
                )
        );

        // =====================================================
        // PRIVATE - TRAVELER
        // =====================================================

        conversations.add(
                new ChatData(
                        "Sana Kulkarni",
                        "Konkan • 3 Days • 6 Travelers",
                        "I sent the updated budget.",
                        "PRIVATE",
                        "TRAVELER"
                )
        );

        // =====================================================
        // PRIVATE - BRAND
        // =====================================================

        conversations.add(
                new ChatData(
                        "WildTrail India",
                        "Brand Partnership",
                        "Can we discuss the sponsorship package?",
                        "PRIVATE",
                        "BRAND"
                )
        );

        // =====================================================
        // PUBLIC - COMMUNITY
        // =====================================================

        conversations.add(
                new ChatData(
                        "YatraSetu Adventure Crew",
                        "1,284 Members",
                        "Welcome everyone to our adventure community!",
                        "PUBLIC",
                        "COMMUNITY"
                )
        );

        // =====================================================
        // PUBLIC - COMMUNITY
        // =====================================================

        conversations.add(
                new ChatData(
                        "Weekend Trekkers Community",
                        "Public Community",
                        "Anyone joining the monsoon discussion?",
                        "PUBLIC",
                        "COMMUNITY"
                )
        );
    }

    // =========================================================
    // BUILD
    // =========================================================


    // =========================================================
    // LEFT CONVERSATION PANEL
    // =========================================================

    private VBox buildConversationPanel() {

        VBox panel =
                new VBox(12);

        panel.setPrefWidth(
                300
        );

        panel.setMinWidth(
                285
        );

        panel.setMaxWidth(
                320
        );

        panel.setMaxHeight(
                Double.MAX_VALUE
        );

        panel.setPadding(
                new Insets(16)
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
                44
        );

        search.setStyle(
                OrganizerDashboard.inputStyle() +
                        "-fx-font-size:13px;"
        );

        panel.getChildren().add(
                search
        );

        // =====================================================
        // FILTER BUTTONS
        // =====================================================

        HBox filters =
                new HBox(6);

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

        HBox.setHgrow(
                all,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                privateButton,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                publicButton,
                Priority.ALWAYS
        );

        all.setMaxWidth(
                Double.MAX_VALUE
        );

        privateButton.setMaxWidth(
                Double.MAX_VALUE
        );

        publicButton.setMaxWidth(
                Double.MAX_VALUE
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
                new VBox(6);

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

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-background:transparent;" +
                        "-fx-border-color:transparent;"
        );

        VBox.setVgrow(
                scroll,
                Priority.ALWAYS
        );

        panel.getChildren().add(
                scroll
        );

        // =====================================================
        // FILTER EVENTS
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
        // SEARCH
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
                        : text
                                .trim()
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
                new VBox(6);

        item.setPadding(
                new Insets(13)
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
        // HEADER
        // =====================================================

        HBox header =
                new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        Label name =
                OrganizerDashboard.label(
                        chat.name,
                        15,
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
                        11,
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
                        12,
                        OrganizerDashboard.MUTED,
                        false
                );

        // =====================================================
        // LAST MESSAGE
        // =====================================================

        Label last =
                OrganizerDashboard.label(
                        chat.lastMessage,
                        12,
                        OrganizerDashboard.MUTED,
                        false
                );

        last.setWrapText(
                true
        );

        last.setMaxWidth(
                250
        );

        item.getChildren().addAll(
                header,
                subtitle,
                last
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

        panel.setMinWidth(
                450
        );

        panel.setMaxHeight(
                Double.MAX_VALUE
        );

        panel.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.BG +
                        ";"
        );

        // =====================================================
        // HEADER
        // =====================================================

        HBox header =
                new HBox(12);

        header.setPadding(
                new Insets(
                        17,
                        18,
                        15,
                        18
                )
        );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox titleBox =
                new VBox(4);

        activeTitle =
                OrganizerDashboard.label(
                        "Select a conversation",
                        20,
                        OrganizerDashboard.TEXT,
                        true
                );

        activeSubtitle =
                OrganizerDashboard.label(
                        "",
                        13,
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
                        11,
                        OrganizerDashboard.GREEN,
                        true
                );

        header.getChildren().addAll(
                titleBox,
                spacer,
                chatTypeLabel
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
                new VBox(12);

        messagesBox.setPadding(
                new Insets(18)
        );

        ScrollPane messageScroll =
                new ScrollPane(
                        messagesBox
                );

        messageScroll.setFitToWidth(
                true
        );

        messageScroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        messageScroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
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

        panel.getChildren().add(
                messageScroll
        );

        // =====================================================
        // COMPOSER
        // =====================================================

        VBox composer =
                new VBox(8);

        composer.setPadding(
                new Insets(
                        12,
                        14,
                        14,
                        14
                )
        );

        // =====================================================
        // QUICK ACTIONS
        // =====================================================

        HBox quickActions =
                new HBox(7);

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
                        "Pickup"
                );

        quickActions.getChildren().addAll(
                announcement,
                itinerary,
                pickup
        );

        composer.getChildren().add(
                quickActions
        );

        // =====================================================
        // INPUT
        // =====================================================

        HBox inputRow =
                new HBox(8);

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
                OrganizerDashboard.inputStyle() +
                        "-fx-font-size:14px;"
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
        // TRIP GROUP
        // =====================================================

        if (
                chat.category.equals(
                        "TRIP GROUP"
                )
        ) {

            addMessage(
                    "Organizer",
                    "Good morning team! Please gather at the pickup point.",
                    true
            );

            addMessage(
                    "Rohan",
                    "Should we carry rain jackets?",
                    false
            );

            addMessage(
                    "Sana",
                    "Reached the pickup spot.",
                    false
            );

            addMessage(
                    "Organizer",
                    "Yes, please carry rain protection and trekking shoes.",
                    true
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

            addMessage(
                    chat.name,
                    "Hi, I want to customize my trip itinerary.",
                    false
            );

            addMessage(
                    "Organizer",
                    "Sure. Tell me which activities or destinations you want to add.",
                    true
            );

            addMessage(
                    chat.name,
                    chat.lastMessage,
                    false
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

            addMessage(
                    chat.name,
                    "Can we discuss the sponsorship package?",
                    false
            );

            addMessage(
                    "Organizer",
                    "Sure. I can share our upcoming trek calendar and partnership options.",
                    true
            );

            addMessage(
                    chat.name,
                    "That would be great. We are interested in the upcoming trips.",
                    false
            );
        }

        // =====================================================
        // PUBLIC COMMUNITY
        // =====================================================

        else {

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
                new VBox(4);

        wrapper.setMaxWidth(
                520
        );

        Label meta =
                OrganizerDashboard.label(
                        sender,
                        11,
                        own
                                ? OrganizerDashboard.ORANGE_LIGHT
                                : OrganizerDashboard.GREEN,
                        true
                );

        Label message =
                OrganizerDashboard.label(
                        text,
                        14,
                        OrganizerDashboard.TEXT,
                        false
                );

        message.setWrapText(
                true
        );

        message.setPadding(
                new Insets(12)
        );

        message.setMaxWidth(
                520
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

        HBox row =
                new HBox(
                        wrapper
                );

        row.setAlignment(
                own
                        ? Pos.TOP_RIGHT
                        : Pos.TOP_LEFT
        );

        messagesBox.getChildren().add(
                row
        );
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
                new VBox(12);

        panel.setPrefWidth(
                270
        );

        panel.setMinWidth(
                255
        );

        panel.setMaxWidth(
                290
        );

        panel.setMaxHeight(
                Double.MAX_VALUE
        );

        panel.setPadding(
                new Insets(17)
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
        // HEADER
        // =====================================================

        contextTitle =
                OrganizerDashboard.label(
                        "Conversation Details",
                        19,
                        OrganizerDashboard.TEXT,
                        true
                );

        contextSubtitle =
                OrganizerDashboard.label(
                        "",
                        12,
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
                new VBox(8);

        ScrollPane scroll =
                new ScrollPane(
                        contextContent
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-background:transparent;" +
                        "-fx-border-color:transparent;"
        );

        VBox.setVgrow(
                scroll,
                Priority.ALWAYS
        );

        panel.getChildren().add(
                scroll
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
                            11,
                            OrganizerDashboard.GREEN,
                            true
                    ),

                    OrganizerDashboard.label(
                            chat.name,
                            18,
                            OrganizerDashboard.TEXT,
                            true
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
                            "Private"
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
                            "CUSTOM TRIP",
                            11,
                            OrganizerDashboard.GREEN,
                            true
                    ),

                    OrganizerDashboard.label(
                            chat.name,
                            18,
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
                            11,
                            OrganizerDashboard.ORANGE_LIGHT,
                            true
                    ),

                    OrganizerDashboard.label(
                            chat.name,
                            18,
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
                            "Active"
                    )
            );
        }

        // =====================================================
        // PUBLIC COMMUNITY
        // =====================================================

        else {

            contextContent.getChildren().addAll(

                    OrganizerDashboard.label(
                            "PUBLIC COMMUNITY",
                            11,
                            OrganizerDashboard.GREEN,
                            true
                    ),

                    OrganizerDashboard.label(
                            chat.name,
                            18,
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
                            "Role",
                            "Organizer"
                    )
            );
        }

        // =====================================================
        // ACTIONS
        // =====================================================

        Button details =
                OrganizerDashboard.outlineButton(
                        "View Details"
                );

        Button close =
                OrganizerDashboard.outlineButton(
                        "Close Conversation"
                );

        details.setMaxWidth(
                Double.MAX_VALUE
        );

        close.setMaxWidth(
                Double.MAX_VALUE
        );

        contextContent.getChildren().addAll(
                details,
                close
        );
    }

    // =========================================================
    // DETAIL CARD
    // =========================================================

    private VBox detail(
            String label,
            String value
    ) {

        VBox box =
                new VBox(4);

        box.setPadding(
                new Insets(10)
        );

        box.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.CARD_2 +
                        ";" +
                        "-fx-background-radius:9;"
        );

        box.getChildren().addAll(

                OrganizerDashboard.label(
                        label,
                        11,
                        OrganizerDashboard.MUTED,
                        true
                ),

                OrganizerDashboard.label(
                        value,
                        13,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        return box;
    }

    // =========================================================
    // CHAT DATA CLASS
    // =========================================================

    private static class ChatData {

        private final String name;

        private final String subtitle;

        private String lastMessage;

        private final String type;

        private final String category;

        private ChatData(
                String name,
                String subtitle,
                String lastMessage,
                String type,
                String category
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
        }
    }


    public void setSelectedTraveler(String traveler) {
        selectedTraveler = traveler;
    }

    public void setSelectedDestination(String destination) {
        selectedDestination = destination;
    }

    public void setSelectedGroup(String group) {
        selectedGroup = group;
    }

    public void setSelectedBudget(String budget) {
        selectedBudget = budget;
    }

    public void setSelectedStatus(String status) {
        selectedStatus = status;
    }

    public Scene getOrganizerChatsViewScene(Runnable callBackScene) {

        VBox root = new VBox();

root.setSpacing(20);

        root.setFillWidth(true);

        root.setPadding(
                new Insets(
                        0,
                        0,
                        0,
                        0
                )
        );

        root.setMaxHeight(
                Double.MAX_VALUE
        );

        loadChats();

        if (selectedTraveler != null && !selectedTraveler.isBlank()) {
            ChatData selectedChat =
                    new ChatData(
                            selectedTraveler,
                            selectedDestination + " • " + selectedGroup,
                            "Continue your custom trip negotiation.",
                            "PRIVATE",
                            "TRAVELER"
                    );

            conversations.add(
                    0,
                    selectedChat
            );
        }


        callBack = callBackScene;


        // =====================================================
        // COMPLETE CHAT WORKSPACE
        // =====================================================

        HBox workspace =
                new HBox(0);

        workspace.setMaxWidth(
                Double.MAX_VALUE
        );

        workspace.setMaxHeight(
                Double.MAX_VALUE
        );

        workspace.setMinHeight(
                0
        );

        workspace.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.CARD +
                        ";" +
                        "-fx-background-radius:16;" +
                        "-fx-border-color:" +
                        OrganizerDashboard.BORDER +
                        ";" +
                        "-fx-border-radius:16;"
        );

        // =====================================================
        // FILL AVAILABLE HEIGHT
        // =====================================================

        workspace.prefHeightProperty().bind(
                heightProperty()
        );

        // =====================================================
        // LEFT PANEL
        // =====================================================

        VBox leftPanel =
                buildConversationPanel();

        leftPanel.setMaxHeight(
                Double.MAX_VALUE
        );

        // =====================================================
        // CENTER PANEL
        // =====================================================

        VBox centerPanel =
                buildChatPanel();

        centerPanel.setMaxHeight(
                Double.MAX_VALUE
        );

        // =====================================================
        // RIGHT PANEL
        // =====================================================

        VBox rightPanel =
                buildContextPanel();

        rightPanel.setMaxHeight(
                Double.MAX_VALUE
        );

        // =====================================================
        // ADD PANELS
        // =====================================================

        workspace.getChildren().addAll(
                leftPanel,
                centerPanel,
                rightPanel
        );

        HBox.setHgrow(
                centerPanel,
                Priority.ALWAYS
        );

        // =====================================================
        // ADD WORKSPACE
        // =====================================================

        root.getChildren().add(
                workspace
        );

        // =====================================================
        // INITIAL CHAT
        // =====================================================

        if (
                activeChat == null
                && !conversations.isEmpty()
        ) {

            activeChat =
                    conversations.get(0);

            showChat(
                    activeChat
            );
        }
    
        OrganizerSidebar.SceneHolder sceneHolder =
                new OrganizerSidebar.SceneHolder();

        OrganizerSidebar sidebar =
                new OrganizerSidebar();

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Chats"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Chats",
                        "Manage private conversations, trip groups and public communities."
                )
        );

        pageRoot.setCenter(
                root
        );

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        sceneHolder.setScene(
                scene
        );

        return scene;
    }
}
