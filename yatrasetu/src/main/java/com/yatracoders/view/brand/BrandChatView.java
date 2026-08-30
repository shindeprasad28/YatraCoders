package com.yatracoders.view.brand;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class BrandChatView {

    private Scene scene;

    private VBox conversationList;
    private VBox messageContainer;

    private Label conversationTitle;
    private Label conversationSubtitle;

    private VBox actionPanel;
    private ScrollPane messageScroll;

    private String selectedName;
    private String selectedSubtitle;
    private String selectedType;

    // =========================================================
    // EXPLORE CHAT MODEL
    // =========================================================

    private static final List<ExploreChat> exploreChats =
            new ArrayList<>();

    private static class ExploreChat {

        final String name;
        final String type;
        final String category;
        final String profileId;

        ExploreChat(
                String name,
                String type,
                String category,
                String profileId
        ) {

            this.name = name;
            this.type = type;
            this.category = category;
            this.profileId = profileId;
        }
    }

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getBrandChatViewScene(
            Runnable callback
    ) {

        Sidebar.SceneHolder holder =
                new Sidebar.SceneHolder();

        holder.setNavigator(
                this::navigate
        );

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        root.setLeft(
                new Sidebar()
                        .createSidebar(
                                holder,
                                "Brand",
                                "Chat"
                        )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "Chat",
                                "Connect with organizers and partners"
                        )
        );

        // =====================================================
        // CHAT ROOT
        // =====================================================

        HBox chatRoot =
                new HBox(14);

        chatRoot.setPadding(
                new Insets(18)
        );

        chatRoot.setStyle(
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";"
        );

        VBox chatSidebar =
                createChatSidebar();

        chatRoot.getChildren().add(
                chatSidebar
        );

        VBox chatWindow =
                createChatWindow();

        HBox.setHgrow(
                chatWindow,
                Priority.ALWAYS
        );

        chatRoot.getChildren().add(
                chatWindow
        );

        root.setCenter(
                chatRoot
        );

        // =====================================================
        // SCENE
        // =====================================================

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    }

    // =========================================================
    // CHAT SIDEBAR
    // =========================================================

    private VBox createChatSidebar() {

        VBox root =
                new VBox(12);

        root.setPrefWidth(
                320
        );

        root.setMinWidth(
                290
        );

        root.setPadding(
                new Insets(16)
        );

        root.setStyle(
                "-fx-background-color:" +
                        Sidebar.CARD +
                        ";" +
                        "-fx-background-radius:16;" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:16;"
        );

        // =====================================================
        // HEADER
        // =====================================================

        VBox titleBox =
                new VBox(3);

        titleBox.getChildren().addAll(

                label(
                        "Messages",
                        20,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "Brand conversations",
                        10,
                        Sidebar.MUTED,
                        false
                )
        );

        root.getChildren().add(
                titleBox
        );

        // =====================================================
        // SEARCH
        // =====================================================

        TextField search =
                new TextField();

        search.setPromptText(
                "Search conversations..."
        );

        search.setStyle(
                inputStyle()
        );

        root.getChildren().add(
                search
        );

        // =====================================================
        // CONVERSATION LIST
        // =====================================================

        conversationList =
                new VBox(8);

        createConversationItems();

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

        scroll.setPannable(
                true
        );

        scroll.setStyle(
                "-fx-background-color:" +
                        Sidebar.CARD +
                        ";" +
                        "-fx-background:" +
                        Sidebar.CARD +
                        ";" +
                        "-fx-border-color:transparent;"
        );

        VBox.setVgrow(
                scroll,
                Priority.ALWAYS
        );

        root.getChildren().add(
                scroll
        );

        search.textProperty().addListener(
                (obs, oldValue, newValue) ->
                        filterConversations(
                                newValue
                        )
        );

        return root;
    }

    // =========================================================
    // CREATE CONVERSATION ITEMS
    // =========================================================

    private void createConversationItems() {

        if (conversationList == null) {
            return;
        }

        conversationList
                .getChildren()
                .clear();

        // =====================================================
        // EXPLORE ORGANIZER / PARTNER CONVERSATIONS
        // =====================================================

        for (
                ExploreChat chat :
                getExploreChatsSnapshot()
        ) {

            conversationList
                    .getChildren()
                    .add(
                            conversationItem(
                                    chat.name,
                                    buildExploreSubtitle(chat),
                                    chat.type,
                                    0
                            )
                    );
        }

        // =====================================================
        // ORGANIZER -> BRAND CHATS
        // =====================================================

        for (
                ChatRecord chat :
                loadOrganizerBrandChatsFromDatabase()
        ) {

            conversationList
                    .getChildren()
                    .add(
                            conversationItem(
                                    chat.name,
                                    chat.subtitle,
                                    chat.type,
                                    chat.unread
                            )
                    );
        }

        // =====================================================
        // PARTNER -> BRAND CHATS
        // =====================================================

        for (
                ChatRecord chat :
                loadPartnerBrandChatsFromDatabase()
        ) {

            conversationList
                    .getChildren()
                    .add(
                            conversationItem(
                                    chat.name,
                                    chat.subtitle,
                                    chat.type,
                                    chat.unread
                            )
                    );
        }

        // =====================================================
        // EMPTY
        // =====================================================

        if (
                conversationList
                        .getChildren()
                        .isEmpty()
        ) {

            conversationList
                    .getChildren()
                    .add(
                            label(
                                    "No conversations yet.",
                                    11,
                                    Sidebar.MUTED,
                                    false
                            )
                    );
        }
    }

    // =========================================================
    // FILTER CONVERSATIONS
    // =========================================================

    private void filterConversations(
            String value
    ) {

        String query =
                value == null
                        ? ""
                        : value.trim()
                                .toLowerCase();

        if (conversationList == null) {
            return;
        }

        conversationList
                .getChildren()
                .clear();

        // =====================================================
        // EXPLORE CHATS
        // =====================================================

        for (
                ExploreChat chat :
                getExploreChatsSnapshot()
        ) {

            String searchable =
                    (
                            chat.name +
                                    " " +
                                    chat.type +
                                    " " +
                                    chat.category
                    ).toLowerCase();

            if (
                    query.isEmpty()
                            ||
                            searchable.contains(query)
            ) {

                conversationList
                        .getChildren()
                        .add(
                                conversationItem(
                                        chat.name,
                                        buildExploreSubtitle(chat),
                                        chat.type,
                                        0
                                )
                        );
            }
        }

        // =====================================================
        // ORGANIZER CHATS
        // =====================================================

        for (
                ChatRecord chat :
                loadOrganizerBrandChatsFromDatabase()
        ) {

            String searchable =
                    (
                            chat.name +
                                    " " +
                                    chat.subtitle +
                                    " " +
                                    chat.type
                    ).toLowerCase();

            if (
                    query.isEmpty()
                            ||
                            searchable.contains(query)
            ) {

                conversationList
                        .getChildren()
                        .add(
                                conversationItem(
                                        chat.name,
                                        chat.subtitle,
                                        chat.type,
                                        chat.unread
                                )
                        );
            }
        }

        // =====================================================
        // PARTNER CHATS
        // =====================================================

        for (
                ChatRecord chat :
                loadPartnerBrandChatsFromDatabase()
        ) {

            String searchable =
                    (
                            chat.name +
                                    " " +
                                    chat.subtitle +
                                    " " +
                                    chat.type
                    ).toLowerCase();

            if (
                    query.isEmpty()
                            ||
                            searchable.contains(query)
            ) {

                conversationList
                        .getChildren()
                        .add(
                                conversationItem(
                                        chat.name,
                                        chat.subtitle,
                                        chat.type,
                                        chat.unread
                                )
                        );
            }
        }

        // =====================================================
        // EMPTY
        // =====================================================

        if (
                conversationList
                        .getChildren()
                        .isEmpty()
        ) {

            conversationList
                    .getChildren()
                    .add(
                            label(
                                    "No matching conversations.",
                                    11,
                                    Sidebar.MUTED,
                                    false
                            )
                    );
        }
    }

    // =========================================================
    // EXPLORE SUBTITLE
    // =========================================================

    private String buildExploreSubtitle(
            ExploreChat chat
    ) {

        String category =
                chat.category == null
                        ? ""
                        : chat.category.trim();

        String type =
                chat.type == null
                        ? ""
                        : chat.type.trim();

        if (category.isEmpty()) {
            return type;
        }

        return category +
                " • " +
                type;
    }

    private List<ExploreChat>
    getExploreChatsSnapshot() {

        return new ArrayList<>(
                exploreChats
        );
    }

    // =========================================================
    // CHAT RECORD
    // =========================================================

    private static class ChatRecord {

        String name;
        String subtitle;
        String type;
        int unread;

        ChatRecord(
                String name,
                String subtitle,
                String type,
                int unread
        ) {

            this.name = name;
            this.subtitle = subtitle;
            this.type = type;
            this.unread = unread;
        }
    }

    // =========================================================
    // DATABASE / DAO
    // =========================================================

    private List<ChatRecord>
    loadOrganizerBrandChatsFromDatabase() {

        /*
         * Later:
         *
         * BrandChatDAO / Firebase
         *
         * Type:
         * ORGANIZER
         */

        return new ArrayList<>();
    }

    private List<ChatRecord>
    loadPartnerBrandChatsFromDatabase() {

        /*
         * Later:
         *
         * BrandChatDAO / Firebase
         *
         * Type:
         * PARTNER
         */

        return new ArrayList<>();
    }

    // =========================================================
    // CONVERSATION ITEM
    // =========================================================

    private HBox conversationItem(
            String name,
            String subtitle,
            String type,
            int unread
    ) {

        HBox item =
                new HBox(10);

        item.setAlignment(
                Pos.CENTER_LEFT
        );

        item.setPadding(
                new Insets(12)
        );

        item.setStyle(
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-background-radius:10;" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:10;" +
                        "-fx-cursor:hand;"
        );

        VBox text =
                new VBox(4);

        text.getChildren().addAll(

                label(
                        name,
                        13,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        subtitle,
                        10,
                        Sidebar.MUTED,
                        false
                )
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        item.getChildren().addAll(
                text,
                spacer
        );

        if (unread > 0) {

            Label unreadLabel =
                    new Label(
                            String.valueOf(unread)
                    );

            unreadLabel.setStyle(
                    "-fx-background-color:" +
                            Sidebar.ORANGE +
                            ";" +
                            "-fx-text-fill:white;" +
                            "-fx-background-radius:20;" +
                            "-fx-padding:4 7;" +
                            "-fx-font-size:9px;" +
                            "-fx-font-weight:bold;"
            );

            item.getChildren().add(
                    unreadLabel
            );
        }

        item.setOnMouseClicked(
                e ->
                        selectConversation(
                                name,
                                subtitle,
                                type
                        )
        );

        return item;
    }

    // =========================================================
    // CHAT WINDOW
    // =========================================================

    private VBox createChatWindow() {

        VBox root =
                new VBox(0);

        root.setStyle(
                "-fx-background-color:" +
                        Sidebar.CARD +
                        ";" +
                        "-fx-background-radius:16;" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:16;"
        );

        // =====================================================
        // HEADER
        // =====================================================

        VBox header =
                new VBox(4);

        header.setPadding(
                new Insets(16)
        );

        conversationTitle =
                label(
                        "Select a conversation",
                        17,
                        Sidebar.WHITE,
                        true
                );

        conversationSubtitle =
                label(
                        "Choose a conversation from the left.",
                        11,
                        Sidebar.MUTED,
                        false
                );

        header.getChildren().addAll(
                conversationTitle,
                conversationSubtitle
        );

        root.getChildren().add(
                header
        );

        // =====================================================
        // MESSAGES
        // =====================================================

        messageContainer =
                new VBox(12);

        messageContainer.setPadding(
                new Insets(18)
        );

        messageScroll =
                new ScrollPane(
                        messageContainer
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

        messageScroll.setPannable(
                true
        );

        messageScroll.setStyle(
                "-fx-background:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-border-color:transparent;"
        );

        VBox.setVgrow(
                messageScroll,
                Priority.ALWAYS
        );

        root.getChildren().add(
                messageScroll
        );

        // =====================================================
        // ACTION PANEL
        // =====================================================

        actionPanel =
                new VBox(8);

        actionPanel.setPadding(
                new Insets(
                        10,
                        12,
                        0,
                        12
                )
        );

        root.getChildren().add(
                actionPanel
        );

        // =====================================================
        // INPUT
        // =====================================================

        HBox input =
                new HBox(10);

        input.setPadding(
                new Insets(12)
        );

        TextField messageField =
                new TextField();

        messageField.setPromptText(
                "Write a message..."
        );

        messageField.setStyle(
                inputStyle()
        );

        HBox.setHgrow(
                messageField,
                Priority.ALWAYS
        );

        Button send =
                new Button(
                        "Send"
                );

        send.setStyle(
                "-fx-background-color:" +
                        Sidebar.ORANGE +
                        ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:10;" +
                        "-fx-padding:10 18;" +
                        "-fx-cursor:hand;"
        );

        send.setOnAction(
                e ->
                        sendMessage(
                                messageField
                        )
        );

        messageField.setOnAction(
                e ->
                        sendMessage(
                                messageField
                        )
        );

        input.getChildren().addAll(
                messageField,
                send
        );

        root.getChildren().add(
                input
        );

        return root;
    }

    // =========================================================
    // SELECT CONVERSATION
    // =========================================================

    private void selectConversation(
            String title,
            String subtitle,
            String type
    ) {

        if (
                conversationTitle == null
                        ||
                        messageContainer == null
        ) {
            return;
        }

        selectedName =
                title;

        selectedSubtitle =
                subtitle;

        selectedType =
                type;

        conversationTitle.setText(
                title
        );

        conversationSubtitle.setText(
                subtitle
        );

        messageContainer
                .getChildren()
                .clear();

        if (
                "ORGANIZER"
                        .equalsIgnoreCase(type)
        ) {

            createOrganizerMessages(
                    title
            );

            createOrganizerActions();

        } else if (
                "PARTNER"
                        .equalsIgnoreCase(type)
        ) {

            createPartnerMessages(
                    title
            );

            createPartnerActions();

        } else {

            messageContainer
                    .getChildren()
                    .add(
                            createMessage(
                                    "System",
                                    "Conversation loaded.",
                                    false
                            )
                    );

            actionPanel
                    .getChildren()
                    .clear();
        }

        scrollToBottom();
    }

    // =========================================================
    // ORGANIZER MESSAGES
    // =========================================================

    private void createOrganizerMessages(
            String organizer
    ) {

        messageContainer
                .getChildren()
                .addAll(

                        createMessage(
                                organizer,
                                "Hello! We are planning upcoming trips and would like to discuss a possible brand collaboration.",
                                false
                        ),

                        createMessage(
                                "You",
                                "Hello! We would be happy to discuss campaign and collaboration opportunities.",
                                true
                        ),

                        createMessage(
                                organizer,
                                "Great. Let's discuss our audience, travel plans and campaign requirements.",
                                false
                        )
                );
    }

    // =========================================================
    // PARTNER MESSAGES
    // =========================================================

    private void createPartnerMessages(
            String partner
    ) {

        messageContainer
                .getChildren()
                .addAll(

                        createMessage(
                                partner,
                                "Hello! We would like to discuss service and business partnership opportunities.",
                                false
                        ),

                        createMessage(
                                "You",
                                "Hello! We are interested in exploring how our brand can collaborate with your services.",
                                true
                        ),

                        createMessage(
                                partner,
                                "Great. Let's discuss available services and possible partnership opportunities.",
                                false
                        )
                );
    }

    // =========================================================
    // ACTIONS
    // =========================================================

    private void createOrganizerActions() {

        actionPanel
                .getChildren()
                .setAll(
                        label(
                                "Organizer conversation started from Explore Organizer & Partner.",
                                10,
                                Sidebar.MUTED,
                                false
                        )
                );
    }

    private void createPartnerActions() {

        actionPanel
                .getChildren()
                .setAll(
                        label(
                                "Partner conversation started from Explore Organizer & Partner.",
                                10,
                                Sidebar.MUTED,
                                false
                        )
                );
    }

    // =========================================================
    // SEND MESSAGE
    // =========================================================

    private void sendMessage(
            TextField field
    ) {

        if (
                field == null
                        ||
                        selectedName == null
                        ||
                        selectedName.trim().isEmpty()
        ) {
            return;
        }

        String text =
                field.getText()
                        .trim();

        if (text.isEmpty()) {
            return;
        }

        messageContainer
                .getChildren()
                .add(
                        createMyMessage(
                                text
                        )
                );

        /*
         * Later:
         *
         * Save using BrandChatDAO / Firebase.
         */

        field.clear();

        scrollToBottom();
    }

    // =========================================================
    // MESSAGE UI
    // =========================================================

    private HBox createMessage(
            String sender,
            String message,
            boolean mine
    ) {

        HBox row =
                new HBox();

        row.setAlignment(
                mine
                        ? Pos.CENTER_RIGHT
                        : Pos.CENTER_LEFT
        );

        VBox bubble =
                new VBox(4);

        bubble.setPadding(
                new Insets(10)
        );

        bubble.setMaxWidth(
                520
        );

        bubble.setStyle(
                "-fx-background-color:" +
                        (
                                mine
                                        ? Sidebar.ORANGE
                                        : Sidebar.BG
                        ) +
                        ";" +
                        "-fx-background-radius:12;"
        );

        bubble.getChildren().addAll(

                label(
                        sender,
                        9,
                        mine
                                ? "white"
                                : Sidebar.MUTED,
                        true
                ),

                label(
                        message,
                        12,
                        "white",
                        false
                )
        );

        row.getChildren().add(
                bubble
        );

        return row;
    }

    private HBox createMyMessage(
            String message
    ) {

        return createMessage(
                "You",
                message,
                true
        );
    }

    // =========================================================
    // EXPLORE PROFILE -> CHAT
    // =========================================================

    public static void openChatFromProfile(
            String name,
            String type,
            String category,
            String profileId
    ) {

        if (Login.homeStage == null) {
            return;
        }

        String safeName =
                name == null
                        ||
                        name.trim().isEmpty()
                                ? "Profile"
                                : name.trim();

        String safeType =
                type == null
                        ||
                        type.trim().isEmpty()
                                ? "ORGANIZER"
                                : type.trim()
                                        .toUpperCase();

        String safeCategory =
                category == null
                        ? ""
                        : category.trim();

        String safeProfileId =
                profileId == null
                        ? ""
                        : profileId.trim();

        // Brand can chat ONLY with Organizer and Partner

        if (
                !"ORGANIZER".equals(safeType)
                        &&
                        !"PARTNER".equals(safeType)
        ) {
            return;
        }

        boolean exists =
                false;

        for (
                ExploreChat chat :
                exploreChats
        ) {

            boolean sameId =
                    !safeProfileId.isEmpty()
                            &&
                            !chat.profileId.isEmpty()
                            &&
                            chat.profileId.equalsIgnoreCase(
                                    safeProfileId
                            );

            boolean sameNameAndType =
                    chat.name.equalsIgnoreCase(
                            safeName
                    )
                            &&
                            chat.type.equalsIgnoreCase(
                                    safeType
                            );

            if (
                    sameId
                            ||
                            sameNameAndType
            ) {

                exists =
                        true;

                break;
            }
        }

        if (!exists) {

            exploreChats.add(
                    new ExploreChat(
                            safeName,
                            safeType,
                            safeCategory,
                            safeProfileId
                    )
            );
        }

        BrandChatView chatView =
                new BrandChatView();

        String subtitle =
                buildSubtitle(
                        safeCategory,
                        safeType
                );

        Scene chatScene =
                chatView.getBrandChatViewScene(
                        null
                );

        Login.homeStage.setScene(
                chatScene
        );

        Platform.runLater(
                () ->
                        chatView.selectConversation(
                                safeName,
                                subtitle,
                                safeType
                        )
        );
    }

    // =========================================================
    // BUILD SUBTITLE
    // =========================================================

    private static String buildSubtitle(
            String category,
            String type
    ) {

        if (
                category == null
                        ||
                        category.trim().isEmpty()
        ) {

            return type +
                    " • Explore";
        }

        return category.trim() +
                " • " +
                type;
    }

    // =========================================================
    // SCROLL TO BOTTOM
    // =========================================================

    private void scrollToBottom() {

        if (messageScroll == null) {
            return;
        }

        Platform.runLater(
                () ->
                        messageScroll.setVvalue(
                                1.0
                        )
        );
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(
            String key
    ) {

        if (Login.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":

                Login.homeStage.setScene(
                        new BrandDashboard()
                                .getBrandDashboardScene(
                                        () ->
                                                Login.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Products / Campaigns":

                Login.homeStage.setScene(
                        new BrandProductsCampaignsView()
                                .getBrandProductsCampaignsViewScene(
                                        () ->
                                                Login.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Explore Organizer & Partner":

                Login.homeStage.setScene(
                        new BrandExploreOrganizersPartners()
                                .getBrandExploreScene(
                                        () ->
                                                Login.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Chat":

                break;

            case "Subscription":

                Login.homeStage.setScene(
                        new BrandSubscriptionView()
                                .getBrandSubscriptionViewScene(
                                        () ->
                                                Login.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Support":

                Login.homeStage.setScene(
                        new BrandSupportView()
                                .getSupportViewScene(
                                        () ->
                                                Login.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new BrandProfileView()
                                .getBrandProfileViewScene(
                                        () ->
                                                Login.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new BrandNotificationView()
                                .getBrandNotificationViewScene(
                                        () ->
                                                Login.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Logout":

                 Login.logout();

                break;

            default:

                break;
        }
    }

    // =========================================================
    // INPUT STYLE
    // =========================================================

    private String inputStyle() {

        return
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-text-fill:" +
                        Sidebar.WHITE +
                        ";" +
                        "-fx-prompt-text-fill:" +
                        Sidebar.MUTED +
                        ";" +
                        "-fx-background-radius:10;" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:10;" +
                        "-fx-padding:10;";
    }

    // =========================================================
    // LABEL HELPER
    // =========================================================

    private Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label =
                new Label(
                        text == null
                                ? ""
                                : text
        );

        label.setWrapText(
                true
        );

        label.setStyle(
                "-fx-text-fill:" +
                        color +
                        ";" +
                        "-fx-font-size:" +
                        size +
                        "px;" +
                        "-fx-font-weight:" +
                        (
                                bold
                                        ? "bold"
                                        : "normal"
                        ) +
                        ";"
        );

        return label;
    }
}