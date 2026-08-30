package com.yatracoders.view.traveler;

import com.yatracoders.model.ChatConversation;
import com.yatracoders.model.ChatMessage;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.ChatManager;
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

import java.util.List;

public class ChatView {

    /*
     * पुढे हा ID Login मधून घे.
     */
    public static final String CURRENT_TRAVELER_ID =
            "current_traveler";

    private Scene scene;

    private VBox conversationList;
    private VBox messageContainer;
    private VBox actionPanel;

    private Label conversationTitle;
    private Label conversationSubtitle;

    private ScrollPane messageScroll;

    private String selectedConversationId;

    private final ChatManager chatManager =
            ChatManager.getInstance();

    // =========================================================
    // MAIN SCENE
    // =========================================================

    public Scene getChatViewScene(
            Runnable callBackScene
    ) {

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                this::navigate
        );

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        pageRoot.setLeft(
                new Sidebar().createSidebar(
                        sceneHolder,
                        "Traveler",
                        "Chat"
                )
        );

        pageRoot.setTop(
                new TopBar().createTopBar(
                        sceneHolder,
                        "Chat",
                        "Public and private traveler communication"
                )
        );

        HBox chatRoot =
                new HBox(14);

        chatRoot.setPadding(
                new Insets(18)
        );

        chatRoot.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        VBox chatSidebar =
                createChatSidebar();

        VBox chatWindow =
                createChatWindow();

        HBox.setHgrow(
                chatWindow,
                Priority.ALWAYS
        );

        chatRoot.getChildren().addAll(
                chatSidebar,
                chatWindow
        );

        pageRoot.setCenter(
                chatRoot
        );

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        refreshConversationList();

        return scene;
    }

    // =========================================================
    // CHAT SIDEBAR
    // =========================================================

    private VBox createChatSidebar() {

        VBox root =
                new VBox(12);

        root.setPrefWidth(310);
        root.setMinWidth(280);

        root.setPadding(
                new Insets(16)
        );

        root.setStyle(
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-background-radius:16;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:16;"
        );

        Label title =
                new Label("Messages");

        title.setStyle(
                "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-font-size:20px;"
                        + "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Your conversations"
                );

        subtitle.setStyle(
                "-fx-text-fill:"
                        + Sidebar.MUTED
                        + ";"
                        + "-fx-font-size:11px;"
        );

        root.getChildren().addAll(
                title,
                subtitle
        );

        TextField search =
                new TextField();

        search.setPromptText(
                "Search conversations..."
        );

        search.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-prompt-text-fill:"
                        + Sidebar.MUTED
                        + ";"
                        + "-fx-background-radius:10;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:10;"
                        + "-fx-padding:9;"
        );

        search.textProperty().addListener(
                (obs, oldValue, newValue) ->
                        refreshConversationList()
        );

        root.getChildren().add(search);

        conversationList =
                new VBox(8);

        ScrollPane conversationScroll =
                new ScrollPane(
                        conversationList
                );

        conversationScroll.setFitToWidth(true);

        conversationScroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        conversationScroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        conversationScroll.setStyle(
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-background:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-border-color:transparent;"
        );

        VBox.setVgrow(
                conversationScroll,
                Priority.ALWAYS
        );

        root.getChildren().add(
                conversationScroll
        );

        return root;
    }

    // =========================================================
    // REFRESH CONVERSATION LIST
    // =========================================================

    private void refreshConversationList() {

        if (conversationList == null) {
            return;
        }

        conversationList.getChildren().clear();

        /*
         * Public chat फक्त Admin ने
         * traveler ला add केल्यावर दिसेल.
         */
        if (chatManager.canAccessPublicChat(
                CURRENT_TRAVELER_ID
        )) {

            ChatConversation publicChat =
                    chatManager.getPublicConversation();

            if (publicChat != null) {

                conversationList.getChildren().add(
                        conversationItem(
                                publicChat
                        )
                );
            }
        }

        /*
         * सर्व dynamically created private chats.
         */
        List<ChatConversation> privateChats =
                chatManager.getPrivateConversations();

        for (ChatConversation conversation
                : privateChats) {

            conversationList.getChildren().add(
                    conversationItem(
                            conversation
                    )
            );
        }

        if (conversationList
                .getChildren()
                .isEmpty()) {

            Label empty =
                    new Label(
                            "No conversations yet.\n"
                                    + "Explore a profile and click Chat."
                    );

            empty.setWrapText(true);

            empty.setStyle(
                    "-fx-text-fill:"
                            + Sidebar.MUTED
                            + ";"
                            + "-fx-font-size:11px;"
                            + "-fx-padding:15;"
            );

            conversationList.getChildren().add(
                    empty
            );
        }
    }

    // =========================================================
    // CONVERSATION ITEM
    // =========================================================

    private HBox conversationItem(
            ChatConversation conversation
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
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-background-radius:10;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:10;"
                        + "-fx-cursor:hand;"
        );

        VBox text =
                new VBox(4);

        Label nameLabel =
                new Label(
                        conversation.getName()
                );

        nameLabel.setStyle(
                "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-font-size:13px;"
                        + "-fx-font-weight:bold;"
        );

        Label subLabel =
                new Label(
                        conversation.getSubtitle()
                );

        subLabel.setStyle(
                "-fx-text-fill:"
                        + Sidebar.MUTED
                        + ";"
                        + "-fx-font-size:10px;"
        );

        text.getChildren().addAll(
                nameLabel,
                subLabel
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        int unread =
                conversation.getMessages().size();

        Label unreadLabel =
                new Label(
                        String.valueOf(
                                unread
                        )
                );

        unreadLabel.setStyle(
                "-fx-background-color:#FF841D;"
                        + "-fx-text-fill:white;"
                        + "-fx-background-radius:20;"
                        + "-fx-padding:4 7;"
                        + "-fx-font-size:9px;"
                        + "-fx-font-weight:bold;"
        );

        item.getChildren().addAll(
                text,
                spacer,
                unreadLabel
        );

        item.setOnMouseClicked(
                e -> selectConversation(
                        conversation.getId()
                )
        );

        return item;
    }

    // =========================================================
    // CHAT WINDOW
    // =========================================================

    private VBox createChatWindow() {

        VBox root =
                new VBox();

        root.setStyle(
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-background-radius:16;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:16;"
        );

        VBox header =
                new VBox(4);

        header.setPadding(
                new Insets(16)
        );

        conversationTitle =
                new Label("Select a conversation");

        conversationTitle.setStyle(
                "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-font-size:17px;"
                        + "-fx-font-weight:bold;"
        );

        conversationSubtitle =
                new Label(
                        "Choose a conversation from the left"
                );

        conversationSubtitle.setStyle(
                "-fx-text-fill:"
                        + Sidebar.MUTED
                        + ";"
                        + "-fx-font-size:11px;"
        );

        header.getChildren().addAll(
                conversationTitle,
                conversationSubtitle
        );

        messageContainer =
                new VBox(12);

        messageContainer.setPadding(
                new Insets(18)
        );

        messageScroll =
                new ScrollPane(
                        messageContainer
                );

        messageScroll.setFitToWidth(true);

        messageScroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        messageScroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        messageScroll.setStyle(
                "-fx-background:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-border-color:transparent;"
        );

        VBox.setVgrow(
                messageScroll,
                Priority.ALWAYS
        );

        actionPanel =
                new VBox(10);

        actionPanel.setPadding(
                new Insets(12)
        );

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
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-prompt-text-fill:"
                        + Sidebar.MUTED
                        + ";"
                        + "-fx-background-radius:10;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:10;"
                        + "-fx-padding:10;"
        );

        HBox.setHgrow(
                messageField,
                Priority.ALWAYS
        );

        Button send =
                new Button("Send");

        send.setStyle(
                "-fx-background-color:#FF841D;"
                        + "-fx-text-fill:white;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:10 18;"
                        + "-fx-cursor:hand;"
        );

        send.setOnAction(
                e -> sendMessage(
                        messageField
                )
        );

        messageField.setOnAction(
                e -> sendMessage(
                        messageField
                )
        );

        input.getChildren().addAll(
                messageField,
                send
        );

        root.getChildren().addAll(
                header,
                messageScroll,
                actionPanel,
                input
        );

        return root;
    }

    // =========================================================
    // SELECT CONVERSATION
    // =========================================================

    private void selectConversation(
            String conversationId
    ) {

        ChatConversation conversation =
                chatManager.getConversation(
                        conversationId
                );

        if (conversation == null) {
            return;
        }

        selectedConversationId =
                conversationId;

        conversationTitle.setText(
                conversation.getName()
        );

        conversationSubtitle.setText(
                conversation.getSubtitle()
        );

        messageContainer.getChildren().clear();

        for (ChatMessage message
                : conversation.getMessages()) {

            messageContainer.getChildren().add(
                    createMessage(
                            message.getSender(),
                            message.getMessage(),
                            message.isMine()
                    )
            );
        }

        updateActionPanel(
                conversation
        );

        scrollToBottom();
    }

    // =========================================================
    // ACTION PANEL
    // =========================================================

    private void updateActionPanel(
            ChatConversation conversation
    ) {

        actionPanel.getChildren().clear();

        if (ChatConversation.PUBLIC.equals(
                conversation.getType()
        )) {

            Label info =
                    new Label(
                            "Public chat is managed by YatraSetu Admin."
                    );

            info.setStyle(
                    "-fx-text-fill:"
                            + Sidebar.MUTED
                            + ";"
                            + "-fx-font-size:10px;"
            );

            actionPanel.getChildren().add(
                    info
            );

            return;
        }

        Label info =
                new Label(
                        "Private conversation"
                );

        info.setStyle(
                "-fx-text-fill:"
                        + Sidebar.MUTED
                        + ";"
                        + "-fx-font-size:10px;"
        );

        actionPanel.getChildren().add(
                info
        );
    }

    // =========================================================
    // SEND MESSAGE
    // =========================================================

    private void sendMessage(
            TextField messageField
    ) {

        if (selectedConversationId == null) {
            return;
        }

        String text =
                messageField.getText().trim();

        if (text.isEmpty()) {
            return;
        }

        chatManager.sendMessage(
                selectedConversationId,
                "You",
                text,
                true
        );

        messageContainer.getChildren().add(
                createMessage(
                        "You",
                        text,
                        true
                )
        );

        messageField.clear();

        refreshConversationList();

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
                "-fx-background-color:"
                        + (
                        mine
                                ? "#FF841D"
                                : Sidebar.BG
                )
                        + ";"
                        + "-fx-background-radius:12;"
        );

        Label senderLabel =
                new Label(sender);

        senderLabel.setStyle(
                "-fx-text-fill:"
                        + (
                        mine
                                ? "white"
                                : Sidebar.MUTED
                )
                        + ";"
                        + "-fx-font-size:9px;"
                        + "-fx-font-weight:bold;"
        );

        Label messageLabel =
                new Label(message);

        messageLabel.setWrapText(true);

        messageLabel.setStyle(
                "-fx-text-fill:white;"
                        + "-fx-font-size:12px;"
        );

        bubble.getChildren().addAll(
                senderLabel,
                messageLabel
        );

        row.getChildren().add(
                bubble
        );

        return row;
    }

    // =========================================================
    // EXPLORE PROFILE → OPEN / CREATE PRIVATE CHAT
    // =========================================================

    public void openOrCreatePrivateChat(
            String personName,
            String context,
            String profileId
    ) {

        ChatConversation conversation =
                chatManager.getOrCreatePrivateChat(
                        profileId,
                        personName,
                        getTypeFromContext(context),
                        context
                );

        refreshConversationList();

        selectConversation(
                conversation.getId()
        );
    }

    /*
     * जुना compatibility method
     */
    public void openPrivateChat(
            String personName,
            String personType
    ) {

        openOrCreatePrivateChat(
                personName,
                personType,
                personName
                        .toLowerCase()
                        .replaceAll(
                                "\\s+",
                                "_"
                        )
        );
    }

    private String getTypeFromContext(
            String context
    ) {

        if (context == null) {
            return "Profile";
        }

        String upper =
                context.toUpperCase();

        if (upper.contains("ORGANIZER")) {
            return "Organizer";
        }

        if (upper.contains("PARTNER")) {
            return "Partner";
        }

        if (upper.contains("BRAND")) {
            return "Brand";
        }

        return "Profile";
    }

    // =========================================================
    // AUTO SCROLL
    // =========================================================

    private void scrollToBottom() {

        Platform.runLater(
                () -> {

                    if (messageScroll != null) {

                        messageScroll.setVvalue(
                                1.0
                        );
                    }
                }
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
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        this::showCurrentScene
                                )
                );
                break;

            case "Explore":
                Login.homeStage.setScene(
                        new ExploreView()
                                .getExploreViewScene(
                                        this::showCurrentScene
                                )
                );
                break;

            case "My Bookings":
                Login.homeStage.setScene(
                        new MyBookingsView()
                                .getMyBookingsViewScene(
                                        this::showCurrentScene
                                )
                );
                break;

            case "Marketplace":
                Login.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        this::showCurrentScene
                                )
                );
                break;

            case "Chat":
                break;

            case "Map":
                Login.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        this::showCurrentScene
                                )
                );
                break;

            case "AI Assistant":
                Login.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        this::showCurrentScene
                                )
                );
                break;

            case "Support":
                Login.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        this::showCurrentScene
                                )
                );
                break;

            case "Profile":
                Login.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        this::showCurrentScene
                                )
                );
                break;

            case "Notification":
                Login.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        this::showCurrentScene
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

    private void showCurrentScene() {

        if (Login.homeStage != null
                && scene != null) {

            Login.homeStage.setScene(
                    scene
            );
        }
    }

    public void back(
            Runnable callBackScene
    ) {

        if (callBackScene != null) {
            callBackScene.run();
        }
    }
}