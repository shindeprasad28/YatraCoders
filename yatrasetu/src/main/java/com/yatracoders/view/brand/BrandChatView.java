package com.yatracoders.view.brand;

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

/**
 * Firestore-backed Brand chat. Brand conversations are persistent and shared
 * with the counterpart.
 */
public class BrandChatView {
    private Scene scene;
    private VBox conversationList;
    private VBox messageContainer;
    private Label conversationTitle;
    private Label conversationSubtitle;
    private VBox actionPanel;
    private ScrollPane messageScroll;
    private String selectedConversationId;
    private String selectedOtherUid;
    private final RealtimeChatDao chatDao = new RealtimeChatDao();
    private ListenerRegistration conversationListener;
    private ListenerRegistration messageListener;
    private String initialConversationId;
    private List<ChatConversation> conversations = new ArrayList<>();

    public Scene getBrandChatViewScene(Runnable callback) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(this::navigate);
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Brand", "Chat"));
        root.setTop(new TopBar().createTopBar(holder, "Chat", "Connect with organizers and partners"));

        HBox chatRoot = new HBox(14);
        chatRoot.setPadding(new Insets(34, 54, 70, 54) );

        chatRoot.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        VBox left = createChatSidebar();
        VBox right = createChatWindow();
        HBox.setHgrow(right, Priority.ALWAYS);
        chatRoot.getChildren().addAll(left, right);
        root.setCenter(chatRoot);
        scene = new Scene(root, HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());

        LoggedInUser user = Login.getCurrentUser();
        if (user != null && !blank(user.getUid())) {
            conversationListener = chatDao.listenConversations(user.getUid(), (snap, error) -> {
                if (error != null) {
                    error.printStackTrace();
                    return;
                }
                Platform.runLater(() -> {
                    conversations = getBrandConversations(user.getUid());
                    refreshConversationList("");
                    if (initialConversationId != null) {
                        ChatConversation c = findConversation(initialConversationId);
                        if (c != null) {
                            selectConversation(c);
                            initialConversationId = null;
                        }
                    }
                });
            });
            conversations = getBrandConversations(user.getUid());
            refreshConversationList("");
            if (initialConversationId != null) {
                ChatConversation c = findConversation(initialConversationId);
                if (c != null) {
                    selectConversation(c);
                    initialConversationId = null;
                }
            }
        }
        return scene;
    }

    private VBox createChatSidebar() {
        VBox root = new VBox(12);
        root.setPrefWidth(330);
        root.setMinWidth(300);
        root.setPadding(new Insets(16));
        root.setStyle(cardStyle());
        root.getChildren().addAll(label("Messages", 20, Sidebar.WHITE, true),
                label("Brand conversations", 10, Sidebar.MUTED, false));
        TextField search = new TextField();
        search.setPromptText("Search conversations...");
        search.setStyle(inputStyle());
        root.getChildren().add(search);
        conversationList = new VBox(8);
        ScrollPane scroll = new ScrollPane(conversationList);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setPannable(true);
        scroll.setStyle("-fx-background:" + Sidebar.CARD + ";-fx-background-color:" + Sidebar.CARD
                + ";-fx-border-color:transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);
        root.getChildren().add(scroll);
        search.textProperty().addListener((obs, o, n) -> refreshConversationList(n));
        return root;
    }

    private void refreshConversationList(String query) {
        if (conversationList == null)
            return;
        conversationList.getChildren().clear();
        String q = safe(query).toLowerCase();
        LoggedInUser user = Login.getCurrentUser();
        String uid = user == null ? "" : safe(user.getUid());
        for (ChatConversation c : conversations) {
            String name = counterpartName(c);
            String type = counterpartType(c);
            String searchable = (name + " " + type + " " + safe(c.getLastMessage())).toLowerCase();
            if (q.isEmpty() || searchable.contains(q))
                conversationList.getChildren().add(conversationItem(c, uid));
        }
        if (conversationList.getChildren().isEmpty())
            conversationList.getChildren().add(
                    label(q.isEmpty() ? "No conversations yet. Open an Organizer or Partner profile and select Chat."
                            : "No matching conversations.", 11, Sidebar.MUTED, false));
    }

    private List<ChatConversation> getBrandConversations(String uid) {
        List<ChatConversation> result = new ArrayList<>();
        for (ChatConversation c : chatDao.getConversationsForUser(uid)) {
            if (c == null || c.isGroup())
                continue;
            if (c.getParticipantIds() == null || c.getParticipantIds().size() != 2)
                continue;
            String type = counterpartType(c);
            if ("Organizer".equalsIgnoreCase(type) || "Partner".equalsIgnoreCase(type))
                result.add(c);
        }
        result.sort((a, b) -> Long.compare(b.getLastMessageAt(), a.getLastMessageAt()));
        return result;
    }

    private HBox conversationItem(ChatConversation c, String uid) {
        HBox item = new HBox(10);
        item.setAlignment(Pos.CENTER_LEFT);
        item.setPadding(new Insets(12));
        boolean selected = safe(c.getId()).equals(selectedConversationId);
        item.setStyle("-fx-background-color:" + (selected ? Sidebar.CARD_2 : Sidebar.BG)
                + ";-fx-background-radius:10;-fx-border-color:" + Sidebar.BORDER
                + ";-fx-border-radius:10;-fx-cursor:hand;");
        VBox text = new VBox(4);
        HBox.setHgrow(text, Priority.ALWAYS);
        String name = counterpartName(c);
        String type = counterpartType(c);
        Label last = label(safe(c.getLastMessage(), "No messages yet"), 10, Sidebar.MUTED, false);
        HBox.setHgrow(last, Priority.ALWAYS);
        HBox meta = new HBox(6, last, label(formatTime(c.getLastMessageAt()), 9, Sidebar.MUTED, false));
        text.getChildren().addAll(label(name, 13, Sidebar.WHITE, true),
                label(type + " • Private conversation", 10, Sidebar.MUTED, false), meta);
        item.getChildren().addAll(label("💬", 17, Sidebar.WHITE, false), text);
        if (chatDao.hasUnreadMessages(c, uid))
            item.getChildren().add(label("●", 13, Sidebar.GREEN_BRIGHT, true));
        Button delete = new Button("🗑");
        delete.setTooltip(new javafx.scene.control.Tooltip("Delete chat"));
        delete.setStyle("-fx-background-color:transparent;-fx-text-fill:#FF5A5A;-fx-cursor:hand;");
        delete.setOnAction(e -> {
            e.consume();
            if (chatDao.deleteConversation(c.getId())) {
                conversations.removeIf(x -> safe(x.getId()).equals(safe(c.getId())));
                refreshConversationList("");
                if (safe(c.getId()).equals(selectedConversationId))
                    clearSelected();
            }
        });
        item.getChildren().add(delete);
        item.setOnMouseClicked(e -> {
            if (!e.isConsumed())
                selectConversation(c);
        });
        return item;
    }

    private VBox createChatWindow() {
        VBox root = new VBox();
        root.setStyle(cardStyle());
        VBox header = new VBox(4);
        header.setPadding(new Insets(16));
        conversationTitle = label("Select a conversation", 17, Sidebar.WHITE, true);
        conversationSubtitle = label("Choose an organizer or partner conversation from the left.", 11, Sidebar.MUTED,
                false);
        header.getChildren().addAll(conversationTitle, conversationSubtitle);
        messageContainer = new VBox(12);
        messageContainer.setPadding(new Insets(18));
        messageScroll = new ScrollPane(messageContainer);
        messageScroll.setFitToWidth(true);
        messageScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        messageScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        messageScroll.setPannable(true);
        messageScroll.setStyle("-fx-background:" + Sidebar.BG + ";-fx-background-color:" + Sidebar.BG
                + ";-fx-border-color:transparent;");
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
        root.getChildren().addAll(header, messageScroll, actionPanel, input);
        return root;
    }

    private void selectConversation(ChatConversation c) {
        if (c == null)
            return;
        selectedConversationId = c.getId();
        LoggedInUser user = Login.getCurrentUser();
        String uid = user == null ? "" : safe(user.getUid());
        selectedOtherUid = findOtherUid(c, uid);
        conversationTitle.setText(counterpartName(c));
        conversationSubtitle.setText(counterpartType(c) + " • Private conversation");
        actionPanel.getChildren().setAll(
                label("Real-time private conversation • Messages are stored in Firestore.", 10, Sidebar.MUTED, false));
        chatDao.markConversationRead(c.getId(), uid);
        refreshConversationList("");
        if (messageListener != null) {
            messageListener.remove();
            messageListener = null;
        }
        loadMessages();
        messageListener = chatDao.listenMessages(c.getId(), (snap, error) -> {
            if (error != null) {
                error.printStackTrace();
                return;
            }
            Platform.runLater(this::loadMessages);
        });
    }

    private void loadMessages() {
        if (messageContainer == null || blank(selectedConversationId))
            return;
        messageContainer.getChildren().clear();
        LoggedInUser u = Login.getCurrentUser();
        String uid = u == null ? "" : safe(u.getUid());
        List<ChatMessage> messages = chatDao.getMessages(selectedConversationId);
        if (messages.isEmpty())
            messageContainer.getChildren()
                    .add(label("No messages yet. Start the conversation.", 11, Sidebar.MUTED, false));
        else
            for (ChatMessage m : messages) {
                boolean mine = uid.equals(safe(m.getSenderUid()));
                messageContainer.getChildren().add(createMessage(m, mine));
            }
        scrollToBottom();
    }

    private HBox createMessage(ChatMessage m, boolean mine) {
        HBox row = new HBox();
        row.setAlignment(mine ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);
        VBox bubble = new VBox(5);
        bubble.setPadding(new Insets(10));
        bubble.setMaxWidth(520);
        bubble.setStyle("-fx-background-color:" + (mine ? Sidebar.ORANGE : Sidebar.BG)
                + ";-fx-background-radius:12;-fx-border-color:" + (mine ? Sidebar.ORANGE_LIGHT : Sidebar.BORDER)
                + ";-fx-border-radius:12;");
        bubble.getChildren()
                .add(label(safe(m.getSenderName(), mine ? "You" : "User"), 9, mine ? "white" : Sidebar.MUTED, true));
        bubble.getChildren().add(label(safe(m.getMessage(), ""), 12, "white", false));
        bubble.getChildren().add(label(formatMessageTime(m.getSentAt()), 8, mine ? "#FFE5D2" : Sidebar.MUTED, false));
        row.getChildren().add(bubble);
        return row;
    }

    private void sendMessage(TextField field) {
        if (field == null || blank(selectedConversationId) || blank(selectedOtherUid))
            return;
        String text = safe(field.getText());
        if (text.isEmpty())
            return;
        LoggedInUser u = Login.getCurrentUser();
        if (u == null || blank(u.getUid()))
            return;
        if (chatDao.sendMessage(selectedConversationId, u.getUid(), safe(u.getDisplayName(), "Brand"), selectedOtherUid,
                text)) {
            field.clear();
            loadMessages();
        }
    }

    public static void openChatFromProfile(String name, String type, String category, String profileId) {
        if (HomeStage.homeStage == null || blankStatic(profileId))
            return;
        String targetType = safeStatic(type, "Organizer");
        if (!"Organizer".equalsIgnoreCase(targetType) && !"Partner".equalsIgnoreCase(targetType))
            return;
        LoggedInUser u = Login.getCurrentUser();
        if (u == null || blankStatic(u.getUid()))
            return;
        RealtimeChatDao dao = new RealtimeChatDao();
        ChatConversation c = dao.getOrCreatePrivateChat(u.getUid(), safeStatic(u.getDisplayName(), "Brand"), "Brand",
                profileId.trim(), safeStatic(name, targetType), targetType);
        if (c == null)
            return;
        BrandChatView view = new BrandChatView();
        view.initialConversationId = c.getId();
        HomeStage.homeStage.setScene(view.getBrandChatViewScene(null));
    }

    private void navigate(String key) {
        if (HomeStage.homeStage == null)
            return;
        switch (key) {
            case "Dashboard" ->
                HomeStage.homeStage.setScene(new BrandDashboard().getBrandDashboardScene(this::showCurrentScene));
            case "Products" ->
                HomeStage.homeStage.setScene(new BrandProductsView().getBrandProductsViewScene(this::showCurrentScene));
            case "Explore Organizer & Partner" -> HomeStage.homeStage
                    .setScene(new BrandExploreOrganizersPartners().getBrandExploreScene(this::showCurrentScene));
            case "Chat" -> {
            }
            case "Subscription" -> HomeStage.homeStage
                    .setScene(new BrandSubscriptionView().getBrandSubscriptionViewScene(this::showCurrentScene));
            case "Support" ->
                HomeStage.homeStage.setScene(new BrandSupportView().getSupportViewScene(this::showCurrentScene));
            case "Profile" ->
                HomeStage.homeStage.setScene(new BrandProfileView().getBrandProfileViewScene(this::showCurrentScene));
            case "Notification" -> HomeStage.homeStage
                    .setScene(new BrandNotificationView().getBrandNotificationViewScene(this::showCurrentScene));
            case "Logout" -> Login.logout();
            default -> {
            }
        }
    }

    private void showCurrentScene() {
        if (HomeStage.homeStage != null && scene != null)
            HomeStage.homeStage.setScene(scene);
    }

    private ChatConversation findConversation(String id) {
        for (ChatConversation c : conversations)
            if (safe(c.getId()).equals(safe(id)))
                return c;
        return null;
    }

    private String findOtherUid(ChatConversation c, String myUid) {
        if (c.getParticipantIds() != null)
            for (String id : c.getParticipantIds())
                if (id != null && !id.equals(myUid))
                    return id;
        return null;
    }

    private String counterpartName(ChatConversation c) {
        if (c == null)
            return "Conversation";
        if (!blank(c.getOrganizerUid()))
            return safe(c.getOrganizerName(), "Organizer");
        if (!blank(c.getPartnerUid()))
            return safe(c.getPartnerName(), "Partner");
        String my = safe(Login.getCurrentUser() == null ? "" : Login.getCurrentUser().getUid());
        return my.equals(c.getSelfUid()) ? safe(c.getOtherName(), "Conversation") : safe(c.getName(), "Conversation");
    }

    private String counterpartType(ChatConversation c) {
        if (c == null)
            return "Profile";
        if (!blank(c.getOrganizerUid()))
            return "Organizer";
        if (!blank(c.getPartnerUid()))
            return "Partner";
        return safe(c.getOtherType(), "Profile");
    }

    private void clearSelected() {
        selectedConversationId = null;
        selectedOtherUid = null;
        if (messageListener != null) {
            messageListener.remove();
            messageListener = null;
        }
        if (messageContainer != null)
            messageContainer.getChildren().clear();
        if (conversationTitle != null)
            conversationTitle.setText("Select a conversation");
        if (conversationSubtitle != null)
            conversationSubtitle.setText("Choose an organizer or partner conversation from the left.");
    }

    private void scrollToBottom() {
        Platform.runLater(() -> {
            if (messageScroll != null)
                messageScroll.setVvalue(1);
        });
    }

    private String formatTime(long millis) {
        return millis <= 0 ? ""
                : java.time.format.DateTimeFormatter.ofPattern("h:mm a").withZone(java.time.ZoneId.systemDefault())
                        .format(java.time.Instant.ofEpochMilli(millis));
    }

    private String formatMessageTime(long millis) {
        return millis <= 0 ? ""
                : java.time.format.DateTimeFormatter.ofPattern("dd MMM, h:mm a")
                        .withZone(java.time.ZoneId.systemDefault()).format(java.time.Instant.ofEpochMilli(millis));
    }

    private String safe(String v) {
        return v == null ? "" : v.trim();
    }

    private String safe(String v, String f) {
        return safe(v).isEmpty() ? f : safe(v);
    }

    private boolean blank(String v) {
        return safe(v).isEmpty();
    }

    private static String safeStatic(String v, String f) {
        return v == null || v.trim().isEmpty() ? f : v.trim();
    }

    private static boolean blankStatic(String v) {
        return v == null || v.trim().isEmpty();
    }

    private String inputStyle() {
        return "-fx-background-color:" + Sidebar.BG + ";-fx-text-fill:" + Sidebar.WHITE + ";-fx-prompt-text-fill:"
                + Sidebar.MUTED + ";-fx-background-radius:10;-fx-border-color:" + Sidebar.BORDER
                + ";-fx-border-radius:10;-fx-padding:10;";
    }

    private String buttonStyle() {
        return "-fx-background-color:" + Sidebar.ORANGE
                + ";-fx-text-fill:white;-fx-font-weight:bold;-fx-background-radius:10;-fx-padding:10 18;-fx-cursor:hand;";
    }

    private String cardStyle() {
        return "-fx-background-color:" + Sidebar.CARD + ";-fx-background-radius:16;-fx-border-color:" + Sidebar.BORDER
                + ";-fx-border-radius:16;";
    }

    private Label label(String text, double size, String color, boolean bold) {
        Label l = new Label(text);
        l.setWrapText(true);
        l.setStyle("-fx-text-fill:" + color + ";-fx-font-size:" + size + "px;-fx-font-weight:"
                + (bold ? "bold" : "normal") + ";");
        return l;
    }
}
