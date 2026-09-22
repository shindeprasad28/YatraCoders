package com.yatracoders.view.partner;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.dao.RealtimeChatDao;
import com.yatracoders.model.ChatConversation;
import com.yatracoders.model.ChatMessage;
import com.google.cloud.firestore.ListenerRegistration;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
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

public class PartnerChatView {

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

    private final RealtimeChatDao chatDao = new RealtimeChatDao();
    private ListenerRegistration conversationListener;
    private ListenerRegistration messageListener;
    private String selectedConversationId;
    private String selectedOtherUid;
    private String initialConversationId;
    private List<ChatConversation> conversations = new ArrayList<>();

   

    public Scene getPartnerChatViewScene(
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

        root.setLeft(
                new Sidebar()
                        .createSidebar(
                                holder,
                                "Partner",
                                "Chat"
                        )
        );

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "Chat",
                                "Connect with organizers and brands"
                        )
        );

        HBox chatRoot =
                new HBox(14);

        // chatRoot.setPadding(
        //         new Insets(18)
        // );
        chatRoot.setPadding(new Insets(34, 54, 70, 54) );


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

        scene =
                new Scene(
                        root,
                        HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
                );

        com.yatracoders.model.LoggedInUser user = Login.getCurrentUser();
        if (user != null && user.getUid() != null && !user.getUid().isBlank()) {
            conversationListener = chatDao.listenConversations(user.getUid(), (snap, error) -> {
                if (error != null) {
                    error.printStackTrace();
                    return;
                }
                Platform.runLater(() -> {
                    conversations = chatDao.getConversationsForUser(user.getUid());
                    filterConversations("");
                    if (initialConversationId != null) {
                        ChatConversation initial = findConversationById(initialConversationId);
                        if (initial != null) {
                            selectConversation(initial);
                            initialConversationId = null;
                        }
                    }
                });
            });
        }

        return scene;
    }

    // =========================================================
    // CHAT SIDEBAR
    // =========================================================

    private VBox createChatSidebar() {

        VBox root =
                new VBox(12);

        root.setPrefWidth(320);
        root.setMinWidth(290);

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
                        "Partner conversations",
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
    // FIRESTORE CONVERSATIONS
    // =========================================================

    private void createConversationItems() {
        if (conversationList == null) return;

        conversationList.getChildren().clear();
        conversations = getPartnerConversations();

        for (ChatConversation conversation : conversations) {
            conversationList.getChildren().add(conversationItem(conversation));
        }

        if (conversationList.getChildren().isEmpty()) {
            conversationList.getChildren().add(label(
                    "No conversations yet. Open an Organizer or Brand profile and select Chat.",
                    11, Sidebar.MUTED, false));
        }
    }

    private void filterConversations(String value) {
        if (conversationList == null) return;

        String query = value == null ? "" : value.trim().toLowerCase();
        conversationList.getChildren().clear();
        conversations = getPartnerConversations();

        for (ChatConversation conversation : conversations) {
            String searchable = (safe(conversation.getName(), "") + " "
                    + safe(conversation.getSubtitle(), "") + " "
                    + safe(conversation.getType(), "" )).toLowerCase();
            if (query.isEmpty() || searchable.contains(query)) {
                conversationList.getChildren().add(conversationItem(conversation));
            }
        }

        if (conversationList.getChildren().isEmpty()) {
            conversationList.getChildren().add(label(
                    query.isEmpty() ? "No conversations yet." : "No matching conversations.",
                    11, Sidebar.MUTED, false));
        }
    }

    private List<ChatConversation> getPartnerConversations() {
        com.yatracoders.model.LoggedInUser user = Login.getCurrentUser();
        if (user == null || user.getUid() == null || user.getUid().isBlank()) {
            return new ArrayList<>();
        }

        List<ChatConversation> result = new ArrayList<>();
        for (ChatConversation conversation : chatDao.getConversationsForUser(user.getUid())) {
            if (conversation == null || conversation.isGroup()) continue;
            if (conversation.getParticipantIds() == null || conversation.getParticipantIds().size() != 2) continue;
            result.add(conversation);
        }
        result.sort((a, b) -> Long.compare(b.getLastMessageAt(), a.getLastMessageAt()));
        return result;
    }

    private ChatConversation findConversationById(String id) {
        if (id == null || id.isBlank()) return null;
        for (ChatConversation conversation : getPartnerConversations()) {
            if (id.equals(conversation.getId())) return conversation;
        }
        return null;
    }

    private ChatConversation findConversationByName(String name, String type) {
        for (ChatConversation conversation : getPartnerConversations()) {
            if (safe(conversation.getName(), "").equalsIgnoreCase(safe(name, ""))) {
                return conversation;
            }
        }
        return null;
    }

    private String safe(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value.trim();
    }

    // =========================================================
    // CONVERSATION ITEM
    // =========================================================

    private HBox conversationItem(ChatConversation conversation) {
        String name = safe(conversation.getName(), "Conversation");
        String subtitle = safe(conversation.getSubtitle(), "Private conversation");
        int unread = 0;

        HBox item = new HBox(10);
        item.setAlignment(Pos.CENTER_LEFT);
        item.setPadding(new Insets(12));
        item.setStyle("-fx-background-color:" + Sidebar.BG + ";"
                + "-fx-background-radius:10;"
                + "-fx-border-color:" + Sidebar.BORDER + ";"
                + "-fx-border-radius:10;"
                + "-fx-cursor:hand;");

        VBox text = new VBox(4);
        text.getChildren().addAll(
                label(name, 13, Sidebar.WHITE, true),
                label(subtitle, 10, Sidebar.MUTED, false));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        item.getChildren().addAll(text, spacer);

        if (unread > 0) {
            Label unreadLabel = new Label(String.valueOf(unread));
            unreadLabel.setStyle("-fx-background-color:" + Sidebar.ORANGE + ";"
                    + "-fx-text-fill:white;-fx-background-radius:20;"
                    + "-fx-padding:4 7;-fx-font-size:9px;-fx-font-weight:bold;");
            item.getChildren().add(unreadLabel);
        }

        item.setOnMouseClicked(e -> selectConversation(conversation));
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
        // MESSAGE INPUT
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

        javafx.scene.control.Button send =
                new javafx.scene.control.Button(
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

    private void selectConversation(ChatConversation conversation) {
        if (conversation == null || conversationTitle == null || messageContainer == null) return;

        selectedConversationId = conversation.getId();
        selectedName = safe(conversation.getName(), "Conversation");
        selectedSubtitle = safe(conversation.getSubtitle(), "Private conversation");
        selectedType = conversation.getType();

        com.yatracoders.model.LoggedInUser user = Login.getCurrentUser();
        selectedOtherUid = null;
        if (user != null && conversation.getParticipantIds() != null) {
            for (String uid : conversation.getParticipantIds()) {
                if (uid != null && !uid.equals(user.getUid())) {
                    selectedOtherUid = uid;
                    break;
                }
            }
        }

        conversationTitle.setText(selectedName);
        conversationSubtitle.setText(selectedSubtitle);
        messageContainer.getChildren().clear();
        actionPanel.getChildren().setAll(label(
                "Private conversation • messages are stored in Firestore.",
                10, Sidebar.MUTED, false));

        if (messageListener != null) {
            messageListener.remove();
            messageListener = null;
        }

        loadMessagesFromFirestore();

        if (selectedConversationId != null) {
            messageListener = chatDao.listenMessages(selectedConversationId, (snap, error) -> {
                if (error != null) {
                    error.printStackTrace();
                    return;
                }
                Platform.runLater(this::loadMessagesFromFirestore);
            });
        }
    }

    private void selectConversation(String title, String subtitle, String type) {
        ChatConversation conversation = findConversationByName(title, type);
        if (conversation != null) {
            selectConversation(conversation);
        }
    }

    private void loadMessagesFromFirestore() {
        if (messageContainer == null || selectedConversationId == null) return;
        messageContainer.getChildren().clear();

        com.yatracoders.model.LoggedInUser user = Login.getCurrentUser();
        String myUid = user == null ? "" : safe(user.getUid(), "");

        List<ChatMessage> messages = chatDao.getMessages(selectedConversationId);
        if (messages.isEmpty()) {
            messageContainer.getChildren().add(label(
                    "No messages yet. Start the conversation.",
                    11, Sidebar.MUTED, false));
        } else {
            for (ChatMessage message : messages) {
                boolean mine = myUid.equals(message.getSenderUid());
                messageContainer.getChildren().add(createMessage(
                        safe(message.getSenderName(), mine ? "You" : selectedName),
                        safe(message.getMessage(), ""),
                        mine));
            }
        }
        scrollToBottom();
    }

    // =========================================================
    // SEND MESSAGE
    // =========================================================

    private void sendMessage(TextField field) {
        if (field == null || selectedConversationId == null || selectedOtherUid == null) return;

        String text = field.getText() == null ? "" : field.getText().trim();
        if (text.isEmpty()) return;

        com.yatracoders.model.LoggedInUser user = Login.getCurrentUser();
        if (user == null || user.getUid() == null) return;

        boolean saved = chatDao.sendMessage(
                selectedConversationId,
                user.getUid(),
                safe(user.getDisplayName(), "Partner"),
                selectedOtherUid,
                text);

        if (!saved) return;
        field.clear();
        loadMessagesFromFirestore();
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

    

    public static void openChatFromProfile(
            String name,
            String type,
            String category,
            String profileId
    ) {
        if (HomeStage.homeStage == null) return;

        String safeType = type == null ? "" : type.trim();
        if (!"Organizer".equalsIgnoreCase(safeType) && !"Brand".equalsIgnoreCase(safeType)) return;

        com.yatracoders.model.LoggedInUser user = Login.getCurrentUser();
        if (user == null || user.getUid() == null || user.getUid().isBlank()
                || profileId == null || profileId.trim().isEmpty()) return;

        RealtimeChatDao dao = new RealtimeChatDao();
        ChatConversation conversation = dao.getOrCreatePartnerPrivateChat(
                user.getUid(),
                user.getDisplayName(),
                profileId.trim(),
                name,
                safeType);

        if (conversation == null) return;

        PartnerChatView chatView = new PartnerChatView();
        chatView.initialConversationId = conversation.getId();

        HomeStage.homeStage.setScene(chatView.getPartnerChatViewScene(null));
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
    // SCROLL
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

        if (HomeStage.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":

                HomeStage.homeStage.setScene(
                        new PartnerDashboard(key)
                                .getPartnerDashboardScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Services":

                HomeStage.homeStage.setScene(
                        new PartnerServicesView()
                                .getPartnerServicesViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Explore Organizer & Brand":

                HomeStage.homeStage.setScene(
                        new PartnerExploreServices_Brands()
                                .getExploreViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Chat":

                break;

            case "Subscription":

                HomeStage.homeStage.setScene(
                        new PartnerSubscriptionView()
                                .getPartnerSubscriptionViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Support":

                HomeStage.homeStage.setScene(
                        new PartnerSupportView()
                                .getSupportViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        new PartnerProfileView()
                                .getPartnerProfileViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new PartnerNotificationView()
                                .getPartnerNotificationViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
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
