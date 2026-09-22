package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.google.cloud.firestore.ListenerRegistration;
import com.yatracoders.dao.RealtimeChatDao;
import com.yatracoders.model.ChatConversation;
import com.yatracoders.model.ChatMessage;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ChatView {

    private Scene scene;
    private VBox conversationList;
    private VBox messageContainer;
    private VBox actionPanel;
    private Label conversationTitle;
    private Label conversationSubtitle;
    private ScrollPane messageScroll;

    private String selectedConversationId;
    private String selectedOtherUid;
    private String selectedOtherName;

    private final RealtimeChatDao chatDao = new RealtimeChatDao();
    private ListenerRegistration conversationListener;
    private ListenerRegistration messageListener;
    private final List<ChatConversation> conversations = new ArrayList<>();

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("h:mm a").withZone(ZoneId.systemDefault());
    private static final DateTimeFormatter DATE_TIME_FORMAT =
            DateTimeFormatter.ofPattern("dd MMM, h:mm a").withZone(ZoneId.systemDefault());

    public Scene getChatViewScene(Runnable callback) {
        return getChatViewScene(callback, null, null);
    }

    public Scene getChatViewScene(
            Runnable callback,
            String organizerUid,
            String organizerName
    ) {
        LoggedInUser user = Login.getCurrentUser();
        Scene result = buildScene(callback);

        if (user == null) {
            return result;
        }

        startConversationListener(user.getUid());

        if (!blank(organizerUid)) {
            Platform.runLater(() -> openOrCreateOrganizerChat(
                    organizerUid,
                    organizerName
            ));
        }

        return result;
    }

    private Scene buildScene(Runnable callback) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(this::navigate);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        root.setLeft(new Sidebar().createSidebar(
                holder,
                "Traveler",
                "Chat"
        ));

        root.setTop(new TopBar().createTopBar(
                holder,
                "Chat",
                "Real-time communication with trip organizers"
        ));

        HBox chatRoot = new HBox(14);
        // chatRoot.setPadding(new Insets(18));
        chatRoot.setPadding(new Insets(34, 54, 70, 54) );

        chatRoot.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        VBox chatSidebar = createChatSidebar();
        VBox chatWindow = createChatWindow();

        HBox.setHgrow(chatWindow, Priority.ALWAYS);
        chatRoot.getChildren().addAll(chatSidebar, chatWindow);
        root.setCenter(chatRoot);

        scene = new Scene(root,  HomeStage.homeStage.getWidth(),
                    HomeStage.homeStage.getHeight());
        return scene;
    }

    private VBox createChatSidebar() {
        VBox root = new VBox(12);
        root.setPrefWidth(340);
        root.setMinWidth(300);
        root.setPadding(new Insets(16));
        root.setStyle(cardStyle());

        root.getChildren().addAll(
                label("Chat", 20, Sidebar.WHITE, true),
                label("Traveler • Organizer conversations", 11, Sidebar.MUTED, false)
        );

        TextField search = new TextField();
        search.setPromptText("Search conversations...");
        search.setStyle(inputStyle());
        root.getChildren().add(search);

        conversationList = new VBox(8);
        conversationList.setFillWidth(true);
        conversationList.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        ScrollPane scroll = new ScrollPane(conversationList);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";" +
                "-fx-background:" + Sidebar.BG + ";" +
                "-fx-border-color:transparent;"
        );
        scroll.setMinHeight(0);
        VBox.setVgrow(scroll, Priority.ALWAYS);

        root.getChildren().add(scroll);

        search.textProperty().addListener(
                (obs, oldValue, newValue) -> refreshConversationList(newValue)
        );

        return root;
    }

    private VBox createChatWindow() {
        VBox root = new VBox();
        root.setStyle(cardStyle());

        VBox header = new VBox(4);
        header.setPadding(new Insets(16));

        conversationTitle = label(
                "Select a conversation",
                18,
                Sidebar.WHITE,
                true
        );

        conversationSubtitle = label(
                "Choose an organizer from Explore or select a conversation.",
                11,
                Sidebar.MUTED,
                false
        );

        header.getChildren().addAll(
                conversationTitle,
                conversationSubtitle
        );

        messageContainer = new VBox(12);
        messageContainer.setPadding(new Insets(18));
        messageContainer.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        messageScroll = new ScrollPane(messageContainer);
        messageScroll.setFitToWidth(true);
        messageScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        messageScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        messageScroll.setStyle(
                "-fx-background:" + Sidebar.BG + ";" +
                "-fx-background-color:" + Sidebar.BG + ";" +
                "-fx-border-color:transparent;"
        );
        VBox.setVgrow(messageScroll, Priority.ALWAYS);

        actionPanel = new VBox(8);
        actionPanel.setPadding(new Insets(10, 12, 0, 12));

        HBox input = new HBox(10);
        input.setPadding(new Insets(12));

        TextField field = new TextField();
        field.setPromptText("Write a message...");
        field.setStyle(inputStyle());
        HBox.setHgrow(field, Priority.ALWAYS);

        Button send = new Button("Send");
        send.setStyle(buttonStyle());
        send.setOnAction(e -> sendMessage(field));
        field.setOnAction(e -> sendMessage(field));

        input.getChildren().addAll(field, send);

        root.getChildren().addAll(
                header,
                messageScroll,
                actionPanel,
                input
        );

        return root;
    }

    private void startConversationListener(String uid) {
        if (conversationListener != null) {
            conversationListener.remove();
        }

        conversationListener = chatDao.listenConversations(
                uid,
                (snapshots, error) -> {
                    if (error != null) {
                        error.printStackTrace();
                        return;
                    }

                    List<ChatConversation> fresh =
                            chatDao.getConversationsForUser(uid);

                    Platform.runLater(() -> {
                        conversations.clear();
                        conversations.addAll(fresh);
                        refreshConversationList("");

                        if (selectedConversationId != null) {
                            ChatConversation selected =
                                    findConversation(selectedConversationId);

                            if (selected != null) {
                                updateHeader(selected);
                            }
                        }
                    });
                }
        );
    }

    private void refreshConversationList(String query) {
        if (conversationList == null) {
            return;
        }

        conversationList.getChildren().clear();

        String q = query == null
                ? ""
                : query.trim().toLowerCase();

        List<ChatConversation> sorted =
                new ArrayList<>(conversations);

        sorted.sort(
                Comparator.comparingLong(
                        ChatConversation::getLastMessageAt
                ).reversed()
        );

        String currentUid = currentUid();

        for (ChatConversation c : sorted) {
            String displayName = c.isGroup()
                    ? safe(c.getName(), "Trip Group")
                    : safe(c.getOrganizerName(), "Organizer");

            String searchable = (
                    safe(displayName) + " " +
                    safe(c.getSubtitle()) + " " +
                    safe(c.getLastMessage())
            ).toLowerCase();

            if (q.isEmpty() || searchable.contains(q)) {
                conversationList.getChildren().add(
                        conversationItem(c, currentUid)
                );
            }
        }

        if (conversationList.getChildren().isEmpty()) {
            conversationList.getChildren().add(
                    label(
                            "No conversations yet.\nOpen an Organizer profile and click Chat.",
                            11,
                            Sidebar.MUTED,
                            false
                    )
            );
        }
    }

    private HBox conversationItem(
            ChatConversation c,
            String currentUid
    ) {
        HBox item = new HBox(10);
        item.setAlignment(Pos.CENTER_LEFT);
        item.setPadding(new Insets(12));

        boolean selected =
                c.getId() != null &&
                c.getId().equals(selectedConversationId);

        item.setStyle(
                "-fx-background-color:" +
                (selected ? Sidebar.CARD_2 : Sidebar.BG) + ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-cursor:hand;"
        );

        Label icon = label(
                c.isGroup() ? "👥" : "💬",
                17,
                c.isGroup() ? Sidebar.ORANGE : Sidebar.WHITE,
                false
        );

        VBox textBox = new VBox(4);
        HBox.setHgrow(textBox, Priority.ALWAYS);

        String displayName = c.isGroup()
                ? safe(c.getName(), "Trip Group")
                : safe(c.getOrganizerName(), "Organizer");

        String subtitle = c.isGroup()
                ? safe(c.getSubtitle(), "Private trip group")
                : "Private Organizer";

        String lastMessage = safe(
                c.getLastMessage(),
                "No messages yet"
        );

        HBox metaRow = new HBox(6);
        metaRow.setAlignment(Pos.CENTER_LEFT);

        Label lastMessageLabel = label(
                lastMessage,
                10,
                Sidebar.MUTED,
                false
        );
        HBox.setHgrow(lastMessageLabel, Priority.ALWAYS);

        Label timeLabel = label(
                formatTime(c.getLastMessageAt()),
                9,
                Sidebar.MUTED,
                false
        );

        metaRow.getChildren().addAll(
                lastMessageLabel,
                timeLabel
        );

        textBox.getChildren().addAll(
                label(displayName, 13, Sidebar.WHITE, true),
                label(subtitle, 10, Sidebar.MUTED, false),
                metaRow
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.NEVER);

        if (chatDao.hasUnreadMessages(c, currentUid)) {
            Label unread = label(
                    "●",
                    14,
                    Sidebar.GREEN_BRIGHT,
                    true
            );
            unread.setTooltip(
                    new Tooltip("New message")
            );
            item.getChildren().addAll(
                    icon,
                    textBox,
                    unread
            );
        } else {
            item.getChildren().addAll(
                    icon,
                    textBox,
                    spacer
            );
        }

        Button delete = new Button("🗑");
        delete.setTooltip(new Tooltip("Delete chat"));
        delete.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:#FF5A5A;" +
                "-fx-font-size:13px;" +
                "-fx-background-radius:8;" +
                "-fx-cursor:hand;"
        );

        delete.setOnAction(e -> {
            e.consume();
            confirmDeleteConversation(c);
        });

        item.getChildren().add(delete);

        item.setOnMouseClicked(e -> {
            if (!e.isConsumed()) {
                selectConversation(c);
            }
        });

        return item;
    }

    private void confirmDeleteConversation(
            ChatConversation conversation
    ) {
        if (conversation == null) {
            return;
        }

        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        alert.setTitle("Delete Chat");
        alert.setHeaderText("Delete this conversation?");

        String name = conversation.isGroup()
                ? safe(conversation.getName(), "Trip Group")
                : safe(conversation.getOrganizerName(), "Organizer");

        alert.setContentText(
                "This will permanently delete \"" +
                name +
                "\" and all messages from Firestore."
        );

        alert.getButtonTypes().setAll(
                ButtonType.CANCEL,
                ButtonType.OK
        );

        alert.showAndWait().ifPresent(result -> {
            if (result != ButtonType.OK) {
                return;
            }

            boolean deleted =
                    chatDao.deleteConversation(
                            conversation.getId()
                    );

            if (!deleted) {
                showAlert(
                        "Delete Chat",
                        "The chat could not be deleted."
                );
                return;
            }

            if (conversation.getId() != null &&
                    conversation.getId().equals(
                            selectedConversationId
                    )) {

                if (messageListener != null) {
                    messageListener.remove();
                    messageListener = null;
                }

                selectedConversationId = null;
                selectedOtherUid = null;
                selectedOtherName = null;

                messageContainer.getChildren().clear();
                conversationTitle.setText(
                        "Select a conversation"
                );
                conversationSubtitle.setText(
                        "Choose an organizer from Explore or select a conversation."
                );
                actionPanel.getChildren().clear();
            }

            conversations.removeIf(
                    c -> conversation.getId() != null &&
                            conversation.getId().equals(c.getId())
            );

            refreshConversationList("");
        });
    }

    private void selectConversation(ChatConversation c) {
        if (c == null) {
            return;
        }

        selectedConversationId = c.getId();

        LoggedInUser user = Login.getCurrentUser();
        String uid = user == null
                ? ""
                : safe(user.getUid());

        if (c.isGroup()) {
            selectedOtherUid = null;
            selectedOtherName =
                    safe(c.getName(), "Trip Group");
        } else {
            selectedOtherUid =
                    uid.equals(c.getTravelerUid())
                            ? c.getOrganizerUid()
                            : c.getOrganizerUid();

            selectedOtherName =
                    uid.equals(c.getTravelerUid())
                            ? safe(c.getOrganizerName(), "Organizer")
                            : safe(c.getOrganizerName(), "Organizer");
        }

        updateHeader(c);

        chatDao.markConversationRead(
                c.getId(),
                uid
        );

        refreshConversationList("");

        if (messageListener != null) {
            messageListener.remove();
        }

        messageListener = chatDao.listenMessages(
                c.getId(),
                (snapshots, error) -> {
                    if (error != null) {
                        error.printStackTrace();
                        return;
                    }

                    List<ChatMessage> messages =
                            chatDao.getMessages(c.getId());

                    Platform.runLater(
                            () -> renderMessages(messages)
                    );
                }
        );

        renderMessages(
                chatDao.getMessages(c.getId())
        );
    }

    private void updateHeader(ChatConversation c) {
        if (c == null) {
            return;
        }

        if (c.isGroup()) {
            conversationTitle.setText(
                    "👥 " +
                    safe(c.getName(), "Trip Group")
            );

            conversationSubtitle.setText(
                    safe(
                            c.getSubtitle(),
                            "Private trip group"
                    )
            );

            actionPanel.getChildren().setAll(
                    label(
                            "Real-time private trip group • Messages are stored in Firestore",
                            10,
                            Sidebar.MUTED,
                            false
                    )
            );
        } else {
            conversationTitle.setText(
                    safe(
                            c.getOrganizerName(),
                            "Organizer"
                    )
            );

            conversationSubtitle.setText(
                    "Private Organizer conversation"
            );

            actionPanel.getChildren().setAll(
                    label(
                            "Real-time private conversation • Messages are stored in Firestore",
                            10,
                            Sidebar.MUTED,
                            false
                    )
            );
        }
    }

    private void renderMessages(
            List<ChatMessage> messages
    ) {
        if (messageContainer == null) {
            return;
        }

        String currentUid = currentUid();
        messageContainer.getChildren().clear();

        for (ChatMessage m : messages) {
            boolean mine =
                    currentUid.equals(
                            safe(m.getSenderUid())
                    );

            messageContainer.getChildren().add(
                    createMessage(m, mine)
            );
        }

        scrollToBottom();
    }

    private HBox createMessage(
            ChatMessage message,
            boolean mine
    ) {
        HBox row = new HBox();
        row.setAlignment(
                mine
                        ? Pos.CENTER_RIGHT
                        : Pos.CENTER_LEFT
        );

        VBox bubble = new VBox(5);
        bubble.setPadding(new Insets(10));
        bubble.setMaxWidth(520);

        bubble.setStyle(
                "-fx-background-color:" +
                (mine
                        ? Sidebar.ORANGE
                        : Sidebar.BG) +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                (mine
                        ? Sidebar.ORANGE_LIGHT
                        : Sidebar.BORDER) +
                ";" +
                "-fx-border-radius:12;"
        );

        bubble.getChildren().add(
                label(
                        safe(
                                message.getSenderName(),
                                "User"
                        ),
                        9,
                        mine
                                ? "white"
                                : Sidebar.MUTED,
                        true
                )
        );

        if (message.isImage() &&
                !blank(message.getMediaUrl())) {

            ImageView imageView = new ImageView();

            imageView.setFitWidth(320);
            imageView.setFitHeight(220);
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);
            imageView.setCache(true);

            try {
                imageView.setImage(
                        new Image(
                                message.getMediaUrl(),
                                true
                        )
                );
            } catch (Exception ignored) {
            }

            bubble.getChildren().add(imageView);

        } else {
            bubble.getChildren().add(
                    label(
                            safe(message.getMessage(), ""),
                            12,
                            "white",
                            false
                    )
            );
        }

        String timestamp =
                formatMessageTime(
                        message.getSentAt()
                );

        Label time =
                label(
                        timestamp,
                        8,
                        mine
                                ? "#FFE5D2"
                                : Sidebar.MUTED,
                        false
                );

        HBox timeRow = new HBox(time);
        timeRow.setAlignment(
                mine
                        ? Pos.CENTER_RIGHT
                        : Pos.CENTER_LEFT
        );

        bubble.getChildren().add(timeRow);
        row.getChildren().add(bubble);

        return row;
    }

    private void sendMessage(TextField field) {
        if (field == null ||
                blank(selectedConversationId)) {
            return;
        }

        String text = safe(field.getText());

        if (text.isEmpty()) {
            return;
        }

        LoggedInUser user =
                Login.getCurrentUser();

        if (user == null) {
            return;
        }

        ChatConversation selected =
                findConversation(
                        selectedConversationId
                );

        if (selected == null) {
            return;
        }

        boolean sent;

        if (selected.isGroup()) {
            sent = chatDao.sendGroupMessage(
                    selectedConversationId,
                    user.getUid(),
                    safe(
                            user.getDisplayName(),
                            "Traveler"
                    ),
                    text
            );
        } else {
            if (blank(selectedOtherUid)) {
                return;
            }

            sent = chatDao.sendMessage(
                    selectedConversationId,
                    user.getUid(),
                    safe(
                            user.getDisplayName(),
                            "Traveler"
                    ),
                    selectedOtherUid,
                    text
            );
        }

        if (sent) {
            field.clear();
        }
    }

    /**
     * Called from OrganizerProfileView / TripDetailsView.
     * Creates the direct Firestore conversation if it does not exist,
     * then opens it immediately.
     */
    private void openOrCreateOrganizerChat(
            String organizerUid,
            String organizerName
    ) {
        LoggedInUser user =
                Login.getCurrentUser();

        if (user == null ||
                blank(user.getUid()) ||
                blank(organizerUid)) {
            return;
        }

        ChatConversation conversation =
                chatDao.getOrCreateTravelerOrganizerChat(
                        user.getUid(),
                        safe(
                                user.getDisplayName(),
                                "Traveler"
                        ),
                        organizerUid.trim(),
                        safe(
                                organizerName,
                                "Organizer"
                        )
                );

        if (conversation == null) {
            showAlert(
                    "Chat",
                    "Unable to open the organizer chat. Please check your Firebase connection."
            );
            return;
        }

        boolean exists = false;

        for (ChatConversation existing :
                conversations) {

            if (conversation.getId() != null &&
                    conversation.getId().equals(
                            existing.getId()
                    )) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            conversations.add(conversation);
        }

        refreshConversationList("");
        selectConversation(conversation);
    }

    public void openOrCreatePrivateChat(
            String personName,
            String context,
            String profileId
    ) {
        if (getTypeFromContext(context)
                .equalsIgnoreCase("Organizer")) {

            openOrCreateOrganizerChat(
                    profileId,
                    personName
            );
        }
    }

    public void openPrivateChat(
            String personName,
            String personType
    ) {
        // Compatibility method.
        // Real direct chat requires the organizer UID.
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

        return "Profile";
    }

    private void navigate(String key) {
        if (HomeStage.homeStage == null) {
            return;
        }

        switch (key) {
            case "Dashboard" ->
                    HomeStage.homeStage.setScene(
                            new TravelerDashboard()
                                    .getTravelerDashboardScene(
                                            this::showCurrentScene
                                    )
                    );

            case "Explore" ->
                    HomeStage.homeStage.setScene(
                            new ExploreView()
                                    .getExploreViewScene(
                                            this::showCurrentScene
                                    )
                    );

            case "My Bookings" ->
                    HomeStage.homeStage.setScene(
                            new MyBookingsView()
                                    .getMyBookingsViewScene(
                                            this::showCurrentScene
                                    )
                    );

            case "Marketplace" ->
                    HomeStage.homeStage.setScene(
                            new MarketplaceView()
                                    .getMarketplaceViewScene(
                                            this::showCurrentScene
                                    )
                    );

            case "Chat" -> {
                // Already on Chat.
            }

            case "Map" ->
                    HomeStage.homeStage.setScene(
                            new MapView()
                                    .getMapViewScene(
                                            this::showCurrentScene
                                    )
                    );

            case "AI Assistant" ->
                    HomeStage.homeStage.setScene(
                            new AIAssistantView()
                                    .getAIAssistantViewScene(
                                            this::showCurrentScene
                                    )
                    );

            case "Support" ->
                    HomeStage.homeStage.setScene(
                            new SupportView()
                                    .getSupportViewScene(
                                            this::showCurrentScene
                                    )
                    );

            case "Profile" ->
                    HomeStage.homeStage.setScene(
                            new TravelerProfileView()
                                    .getTravelerProfileViewScene(
                                            this::showCurrentScene
                                    )
                    );

            case "Notification" ->
                    HomeStage.homeStage.setScene(
                            new TravelerNotificationView()
                                    .getTravelerNotificationViewScene(
                                            this::showCurrentScene
                                    )
                    );

            case "Logout" ->
                    Login.logout();

            default -> {
            }
        }
    }

    private void showCurrentScene() {
        if (HomeStage.homeStage != null &&
                scene != null) {
            HomeStage.homeStage.setScene(scene);
        }
    }

    private void scrollToBottom() {
        Platform.runLater(() -> {
            if (messageScroll != null) {
                messageScroll.setVvalue(1.0);
            }
        });
    }

    private String formatTime(long millis) {
        if (millis <= 0) {
            return "";
        }

        return TIME_FORMAT.format(
                Instant.ofEpochMilli(millis)
        );
    }

    private String formatMessageTime(long millis) {
        if (millis <= 0) {
            return "";
        }

        Instant instant =
                Instant.ofEpochMilli(millis);

        ZoneId zone =
                ZoneId.systemDefault();

        java.time.LocalDate messageDate =
                instant.atZone(zone).toLocalDate();

        java.time.LocalDate today =
                java.time.LocalDate.now(zone);

        if (messageDate.equals(today)) {
            return TIME_FORMAT.format(instant);
        }

        return DATE_TIME_FORMAT.format(instant);
    }

    private String currentUid() {
        LoggedInUser user =
                Login.getCurrentUser();

        return user == null
                ? ""
                : safe(user.getUid());
    }

    private void showAlert(
            String title,
            String message
    ) {
        Alert alert =
                new Alert(Alert.AlertType.ERROR);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {
        Label label = new Label(text);

        label.setWrapText(true);

        label.setStyle(
                "-fx-text-fill:" + color + ";" +
                "-fx-font-size:" + size + "px;" +
                "-fx-font-weight:" +
                (bold ? "bold" : "normal") +
                ";"
        );

        return label;
    }

    private String inputStyle() {
        return
                "-fx-background-color:" + Sidebar.BG + ";" +
                "-fx-text-fill:" + Sidebar.WHITE + ";" +
                "-fx-prompt-text-fill:" + Sidebar.MUTED + ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-padding:10;";
    }

    private String buttonStyle() {
        return
                "-fx-background-color:" + Sidebar.ORANGE + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-padding:10 18;" +
                "-fx-cursor:hand;";
    }

    private String cardStyle() {
        return
                "-fx-background-color:" + Sidebar.CARD + ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:16;";
    }

    private ChatConversation findConversation(
            String id
    ) {
        if (id == null) {
            return null;
        }

        for (ChatConversation c :
                conversations) {

            if (id.equals(c.getId())) {
                return c;
            }
        }

        return null;
    }

    private boolean blank(String value) {
        return value == null ||
                value.trim().isEmpty();
    }

    private String safe(String value) {
        return value == null
                ? ""
                : value.trim();
    }

    private String safe(
            String value,
            String fallback
    ) {
        return blank(value)
                ? fallback
                : value.trim();
    }
}
