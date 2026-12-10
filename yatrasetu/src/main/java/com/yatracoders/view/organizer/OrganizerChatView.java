package com.yatracoders.view.organizer;

import com.yatracoders.view.HomeStage;

import com.google.cloud.firestore.ListenerRegistration;
import com.yatracoders.controller.ImageUploadController;
import com.yatracoders.controller.OrganizerTripController;
import com.yatracoders.dao.BookingDao;
import com.yatracoders.dao.RealtimeChatDao;
import com.yatracoders.dao.TravelerDao;
import com.yatracoders.dao.PartnerDao;
import com.yatracoders.model.Booking;
import com.yatracoders.model.ChatConversation;
import com.yatracoders.model.ChatMessage;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.Trip;
import com.yatracoders.model.Traveler;
import com.yatracoders.model.Partner;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OrganizerChatView {

    private Scene scene;
    private VBox conversationList;
    private VBox messageContainer;
    private VBox actionPanel;
    private Label conversationTitle;
    private Label conversationSubtitle;
    private ScrollPane messageScroll;
    private String selectedConversationId;
    private String selectedOtherUid;

    private final RealtimeChatDao chatDao = new RealtimeChatDao();
    private final TravelerDao travelerDao = new TravelerDao();
    private final PartnerDao partnerDao = new PartnerDao();
    private final ImageUploadController imageUploader = new ImageUploadController();
    private final OrganizerTripController tripController = new OrganizerTripController();
    private final BookingDao bookingDao = new BookingDao();
    private ListenerRegistration conversationListener;
    private ListenerRegistration messageListener;
    private final List<ChatConversation> conversations = new ArrayList<>();

    public Scene getOrganizerChatViewScene(Runnable callback) {
        return buildScene(callback);
    }

    private Scene buildScene(Runnable callback) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(this::navigate);
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Organizer", "Chat"));
        root.setTop(
                new TopBar().createTopBar(holder, "Chat", "Private trip groups and real-time traveler communication"));

        HBox chatRoot = new HBox(14);
        // chatRoot.setPadding(new Insets(18));
        chatRoot.setPadding(new Insets(34, 54, 70, 54) );

        chatRoot.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        VBox sidebar = createChatSidebar();
        VBox window = createChatWindow();
        HBox.setHgrow(window, Priority.ALWAYS);
        chatRoot.getChildren().addAll(sidebar, window);
        root.setCenter(chatRoot);
        scene = new Scene(root, HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());

        LoggedInUser user = Login.getCurrentUser();
        if (user != null)
            startConversationListener(user.getUid());
        return scene;
    }

    private VBox createChatSidebar() {
        VBox root = new VBox(12);
        root.setPrefWidth(340);
        root.setMinWidth(300);
        root.setPadding(new Insets(16));
        root.setStyle(cardStyle());

        HBox titleRow = new HBox(8);
        titleRow.setAlignment(Pos.CENTER_LEFT);
        VBox titles = new VBox(3);
        titles.getChildren().addAll(label("Chat", 20, Sidebar.CARD, true),
                label("Travelers & Trip Groups", 11, Sidebar.MUTED, false));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Button createGroup = new Button("+ Group");
        createGroup.setTooltip(new Tooltip("Creat a Private Trip Group"));
        createGroup.setStyle(buttonStyle());
        createGroup.setOnAction(e -> showCreateCustomGroupDialog());
        titleRow.getChildren().addAll(titles, spacer, createGroup);
        root.getChildren().add(titleRow);

        TextField search = new TextField();
        search.setPromptText("Search groups or travelers...");
        search.setStyle(inputStyle());
        root.getChildren().add(search);

        conversationList = new VBox(8);
        ScrollPane scroll = new ScrollPane(conversationList);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
scroll.setStyle(
    "-fx-background-color:" +
    Sidebar.BG +
    ";-fx-background:" +
    Sidebar.BG +
    ";-fx-border-color:transparent;"
);        VBox.setVgrow(scroll, Priority.ALWAYS);
        root.getChildren().add(scroll);
        search.textProperty().addListener((obs, oldValue, newValue) -> refreshConversationList(newValue));
        return root;
    }

    private VBox createChatWindow() {
        VBox root = new VBox();
        root.setStyle(cardStyle());
        VBox header = new VBox(4);
        header.setPadding(new Insets(16));
        conversationTitle = label("Select a chat", 18, Sidebar.WHITE, true);
        conversationSubtitle = label("Trip groups appear here automatically when you create trips.", 11, Sidebar.MUTED,
                false);
        header.getChildren().addAll(conversationTitle, conversationSubtitle);

        messageContainer = new VBox(12);
        messageContainer.setPadding(new Insets(18));
        messageScroll = new ScrollPane(messageContainer);
        messageScroll.setFitToWidth(true);
        messageScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        messageScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        messageScroll.setStyle("-fx-background:" + Sidebar.BG + ";-fx-background-color:" + Sidebar.BG
                + ";-fx-border-color:transparent;");
        VBox.setVgrow(messageScroll, Priority.ALWAYS);

        actionPanel = new VBox(6);
        actionPanel.setPadding(new Insets(8, 12, 0, 12));

        TextField field = new TextField();
        field.setPromptText("Write a message...");
        field.setStyle(inputStyle());
        HBox.setHgrow(field, Priority.ALWAYS);

        Button image = new Button("🎥");
        image.setTooltip(new Tooltip("Send image"));
        image.setStyle(imageButtonStyle());
        image.setOnAction(e -> chooseAndSendImage());

        Button send = new Button("Send");
        send.setStyle(buttonStyle());
        send.setOnAction(e -> sendMessage(field));
        field.setOnAction(e -> sendMessage(field));

        HBox input = new HBox(8, image, field, send);
        input.setAlignment(Pos.CENTER_LEFT);
        input.setPadding(new Insets(12));
        root.getChildren().addAll(header, messageScroll, actionPanel, input);
        return root;
    }

    private void startConversationListener(String uid) {
        if (conversationListener != null)
            conversationListener.remove();
        conversationListener = chatDao.listenConversations(uid, (snapshots, error) -> {
            if (error != null) {
                error.printStackTrace();
                return;
            }
            List<ChatConversation> fresh = chatDao.getConversationsForUser(uid);
            Platform.runLater(() -> {
                conversations.clear();
                conversations.addAll(fresh);
                refreshConversationList("");
                ChatConversation selected = findConversation(selectedConversationId);
                if (selected != null)
                    updateHeader(selected);
            });
        });
    }

    private void refreshConversationList(String query) {
        if (conversationList == null)
            return;
        conversationList.getChildren().clear();
        String q = query == null ? "" : query.trim().toLowerCase();
        List<ChatConversation> sorted = new ArrayList<>(conversations);
        sorted.sort(Comparator.comparingLong(ChatConversation::getLastMessageAt).reversed());
        for (ChatConversation c : sorted) {
            String searchable = (safe(c.getName()) + " " + safe(c.getSubtitle()) + " " + safe(c.getLastMessage()))
                    .toLowerCase();
            if (q.isEmpty() || searchable.contains(q))
                conversationList.getChildren().add(conversationItem(c));
        }
        if (conversationList.getChildren().isEmpty()) {
            conversationList.getChildren().add(
                    label("No chats yet.\nCreate a trip or start a traveler conversation.", 11, Sidebar.MUTED, false));
        }
    }

    private HBox conversationItem(ChatConversation c) {
        HBox item = new HBox(10);
        item.setAlignment(Pos.CENTER_LEFT);
        item.setPadding(new Insets(12));
        item.setStyle("-fx-background-color:" + Sidebar.BG + ";-fx-background-radius:10;-fx-border-color:"
                + Sidebar.BORDER + ";-fx-border-radius:10;-fx-cursor:hand;");

        Label icon = label(c.isGroup() ? "👥" : "💬", 17, c.isGroup() ? Sidebar.ORANGE : Sidebar.WHITE, false);
        VBox text = new VBox(4);
        String displayName = c.isGroup()
                ? safe(c.getName(), "Trip Group")
                : resolvePrivateProfileName(c);
        String displaySubtitle;
        if (c.isGroup()) {
            displaySubtitle = safe(c.getSubtitle(), "Private group");
        } else if (isPartnerConversation(c)) {
            displaySubtitle = "Partner • Private conversation";
        } else {
            displaySubtitle = "Traveler • Private conversation"
                    + (blank(c.getOrganizerName()) ? "" : " • " + c.getOrganizerName());
        }
        text.getChildren().addAll(
                label(displayName, 13, Sidebar.WHITE, true),
                label(displaySubtitle, 10, Sidebar.MUTED, false),
                label(safe(c.getLastMessage(), "No messages yet"), 10, Sidebar.MUTED, false));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button delete = new Button("🗑");
        delete.setTooltip(new Tooltip("Delete chat"));
        delete.setStyle(deleteButtonStyle());
        delete.setOnAction(e -> {
            e.consume();
            deleteChat(c);
        });

        item.getChildren().addAll(icon, text, spacer, delete);
        item.setOnMouseClicked(e -> selectConversation(c));
        return item;
    }

    private boolean isPartnerConversation(ChatConversation c) {
        return c != null && c.getId() != null
                && c.getId().trim().toUpperCase().startsWith("PRIVATE_");
    }

    private String resolvePrivateProfileName(ChatConversation c) {
        if (c == null)
            return "Conversation";

        if (isPartnerConversation(c)) {
            // Partner <-> Organizer chats store the Partner UID in travelerUid
            // for compatibility with the existing ChatConversation model.
            String partnerUid = safe(c.getTravelerUid());
            if (!partnerUid.isEmpty()) {
                try {
                    Partner partner = partnerDao.getByUid(partnerUid);
                    if (partner != null && !blank(partner.getBusinessName())) {
                        return partner.getBusinessName().trim();
                    }
                } catch (Exception ignored) {
                }
            }
            return safe(c.getTravelerName(), "Partner");
        }

        // Traveler <-> Organizer chats: resolve the actual Traveler profile
        // from Firestore by UID instead of trusting stale chat metadata.
        String travelerUid = safe(c.getTravelerUid());
        if (!travelerUid.isEmpty()) {
            try {
                Traveler traveler = travelerDao.findByUid(travelerUid);
                if (traveler != null && !blank(traveler.getFullName())) {
                    return traveler.getFullName().trim();
                }
            } catch (Exception ignored) {
            }
        }

        String name = safe(c.getTravelerName());
        if (!name.isEmpty())
            return name;

        // Final fallback for older conversation documents.
        String organizerUid = safe(c.getOrganizerUid());
        for (ChatMessage message : chatDao.getMessages(c.getId())) {
            if (!safe(message.getSenderUid()).equals(organizerUid) && !blank(message.getSenderName())) {
                return message.getSenderName().trim();
            }
        }
        return "Traveler";
    }

    private void deleteChat(ChatConversation c) {
        if (c == null)
            return;
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Chat");
        confirm.setHeaderText(null);
        confirm.setContentText(c.isGroup()
                ? "Delete the group '" + safe(c.getName(), "Trip Group") + "' and all its messages?"
                : "Delete the private chat with " + resolvePrivateProfileName(c) + " and all its messages?");
        ButtonType deleteType = new ButtonType("Delete", ButtonBar.ButtonData.OK_DONE);
        confirm.getButtonTypes().setAll(deleteType, ButtonType.CANCEL);
        if (confirm.showAndWait().orElse(ButtonType.CANCEL) != deleteType)
            return;

        boolean deleted = chatDao.deleteConversation(c.getId());
        if (!deleted) {
            showAlert("Delete Chat", "The chat could not be deleted.");
            return;
        }

        if (c.getId().equals(selectedConversationId)) {
            selectedConversationId = null;
            selectedOtherUid = null;
            if (messageListener != null) {
                messageListener.remove();
                messageListener = null;
            }
            conversationTitle.setText("Select a chat");
            conversationSubtitle.setText("Select a traveler or trip group to start chatting.");
            actionPanel.getChildren().clear();
            messageContainer.getChildren().clear();
        }
        conversations.removeIf(existing -> c.getId().equals(existing.getId()));
        refreshConversationList("");
    }

    private void selectConversation(ChatConversation c) {
        if (c == null)
            return;
        selectedConversationId = c.getId();
        selectedOtherUid = c.isGroup() ? null : c.getTravelerUid();
        updateHeader(c);
        if (messageListener != null)
            messageListener.remove();
        messageListener = chatDao.listenMessages(c.getId(), (snapshots, error) -> {
            if (error != null) {
                error.printStackTrace();
                return;
            }
            List<ChatMessage> messages = chatDao.getMessages(c.getId());
            Platform.runLater(() -> renderMessages(messages));
        });
        renderMessages(chatDao.getMessages(c.getId()));
    }

    private void updateHeader(ChatConversation c) {
        conversationTitle.setText(c.isGroup()
                ? "👥 " + safe(c.getName(), "Trip Group")
                : resolvePrivateProfileName(c));
        if (c.isGroup()) {
            conversationSubtitle.setText("🔒 Private group • " + c.getParticipantIds().size() + " members"
                    + (blank(c.getTripId()) ? "" : " • Trip: " + safe(c.getName(), "Trip")));
            actionPanel.getChildren()
                    .setAll(label("Organizer is the group owner • booked travelers are added automatically.", 10,
                            Sidebar.MUTED, false));
        } else {
            String displayName = resolvePrivateProfileName(c);
            conversationTitle.setText(displayName);

            if (isPartnerConversation(c)) {
                conversationSubtitle.setText("Partner • Private conversation");
            } else {
                String organizerName = safe(c.getOrganizerName(), "Organizer");
                conversationSubtitle.setText("Traveler • Private conversation • " + organizerName);
            }

            actionPanel.getChildren().setAll(label(
                    "Real-time private conversation • stored in Firestore",
                    10, Sidebar.MUTED, false));
        }
    }

    private void renderMessages(List<ChatMessage> messages) {
        if (messageContainer == null)
            return;
        String currentUid = Login.getCurrentUser() == null ? "" : Login.getCurrentUser().getUid();
        messageContainer.getChildren().clear();
        for (ChatMessage m : messages)
            messageContainer.getChildren().add(createMessage(m, currentUid.equals(m.getSenderUid())));
        scrollToBottom();
    }

    private HBox createMessage(ChatMessage m, boolean mine) {
        HBox row = new HBox();
        row.setAlignment(mine ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);
        VBox bubble = new VBox(5);
        bubble.setPadding(new Insets(10));
        bubble.setMaxWidth(380);
        bubble.setStyle("-fx-background-color:" + (mine ? Sidebar.ORANGE : Sidebar.BG) + ";-fx-background-radius:12;");
        bubble.getChildren().add(label(safe(m.getSenderName(), "User"), 9, mine ? "white" : Sidebar.MUTED, true));
        if (m.isImage() && !blank(m.getMediaUrl())) {
            ImageView imageView = new ImageView();
            imageView.setFitWidth(290);
            imageView.setFitHeight(200);
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);
            imageView.setCache(true);
            try {
                imageView.setImage(new Image(m.getMediaUrl(), true));
            } catch (Exception ignored) {
            }
            bubble.getChildren().add(imageView);
        } else {
            bubble.getChildren().add(label(safe(m.getMessage(), ""), 12, "white", false));
        }
        row.getChildren().add(bubble);
        return row;
    }

    private void sendMessage(TextField field) {
        if (field == null || blank(selectedConversationId))
            return;
        String text = safe(field.getText());
        if (text.isEmpty())
            return;
        LoggedInUser user = Login.getCurrentUser();
        ChatConversation selected = findConversation(selectedConversationId);
        if (user == null || selected == null)
            return;
        boolean sent = selected.isGroup()
                ? chatDao.sendGroupMessage(selectedConversationId, user.getUid(),
                        safe(user.getDisplayName(), "Organizer"), text)
                : chatDao.sendMessage(selectedConversationId, user.getUid(), safe(user.getDisplayName(), "Organizer"),
                        selectedOtherUid, text);
        if (sent)
            field.clear();
    }

    private void chooseAndSendImage() {
        if (blank(selectedConversationId) || Login.getCurrentUser() == null)
            return;
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select Chat Image");
        chooser.getExtensionFilters()
                .add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.webp"));
        File file = chooser.showOpenDialog(HomeStage.homeStage);
        if (file == null)
            return;
        String url = imageUploader.imageUpload(file);
        if (blank(url)) {
            showAlert("Image Upload", "The image could not be uploaded to Cloudinary.");
            return;
        }
        LoggedInUser user = Login.getCurrentUser();
        ChatConversation selected = findConversation(selectedConversationId);
        boolean sent = selected != null && (selected.isGroup()
                ? chatDao.sendGroupImageMessage(selectedConversationId, user.getUid(),
                        safe(user.getDisplayName(), "Organizer"), url)
                : chatDao.sendImageMessage(selectedConversationId, user.getUid(),
                        safe(user.getDisplayName(), "Organizer"), selectedOtherUid, url));
        if (!sent)
            showAlert("Send Image", "The image could not be sent.");
    }

    private void showCreateCustomGroupDialog() {
        LoggedInUser user = Login.getCurrentUser();
        if (user == null)
            return;

        List<Trip> trips = tripController.getOrganizerTrips(user.getUid());
        if (trips.isEmpty()) {
            showAlert("Create Group",
                    "Create a trip first. A private group is also created automatically for every new trip.");
            return;
        }

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Create Private Trip Group");
        dialog.setHeaderText("Create a private group for selected trip");
        ButtonType createType = new ButtonType("Create Group", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(createType, ButtonType.CANCEL);

        VBox form = new VBox(10);
        form.setPadding(new Insets(18));
        TextField name = new TextField();
        name.setPromptText("Private group name");
        name.setStyle(inputStyle());
        TextArea description = new TextArea();
        description.setPromptText("Group description / purpose");
        description.setPrefRowCount(3);
        description.setStyle(inputStyle());

        ComboBox<String> tripBox = new ComboBox<>();
        for (Trip trip : trips) {
            tripBox.getItems().add(safe(trip.getTripName(), "Trip") + " • " + safe(trip.getLocation(), ""));
        }
        tripBox.setMaxWidth(Double.MAX_VALUE);
        tripBox.setValue(tripBox.getItems().get(0));
        tripBox.setStyle(inputStyle());

        form.getChildren().addAll(label("GROUP NAME", 11, Sidebar.MUTED, true), name,
                label("TRIP", 11, Sidebar.MUTED, true), tripBox,
                label("DESCRIPTION", 11, Sidebar.MUTED, true), description,
                label("Booked travelers for the selected trip will be included automatically.", 10, Sidebar.MUTED,
                        false));
        dialog.getDialogPane().setContent(form);
        dialog.getDialogPane().setStyle("-fx-background-color:" + Sidebar.CARD + ";");

        dialog.setResultConverter(button -> {
            if (button != createType)
                return button;
            if (blank(name.getText())) {
                showAlert("Validation", "Enter a group name.");
                return null;
            }
            int tripIndex = tripBox.getSelectionModel().getSelectedIndex();
            Trip trip = tripIndex >= 0 && tripIndex < trips.size() ? trips.get(tripIndex) : null;
            List<String> members = new ArrayList<>();
            if (trip != null)
                for (Booking b : bookingDao.getByTripId(trip.getTripId()))
                    if (!blank(b.getTravelerUid()))
                        members.add(b.getTravelerUid());
            ChatConversation created = chatDao.createCustomGroup(user.getUid(),
                    safe(user.getDisplayName(), "Organizer"),
                    name.getText().trim(), description.getText().trim(), trip == null ? "" : trip.getTripId(), members);
            if (created == null) {
                showAlert("Create Group", "The custom group could not be created.");
                return null;
            }
            conversations.removeIf(c -> c.getId().equals(created.getId()));
            conversations.add(created);
            refreshConversationList("");
            selectConversation(created);
            return button;
        });
        dialog.showAndWait();
    }

    public static void openChatFromProfile(String name, String type, String category, String profileId) {
        if (HomeStage.homeStage == null)
            return;
        HomeStage.homeStage.setScene(new OrganizerChatView().getOrganizerChatViewScene(null));
    }

    private void navigate(String key) {
        if (HomeStage.homeStage == null)
            return;
        switch (key) {
            case "Dashboard" -> HomeStage.homeStage
                    .setScene(new OrganizerDashboard(key).getOrganizerDashboardScene(this::showCurrentScene));
            case "Trips" ->
                HomeStage.homeStage.setScene(new OrganizerTripsView().getOrganizerTripsViewScene(this::showCurrentScene));
            case "Chat" -> {
            }
            case "Explore Services & Brands" -> HomeStage.homeStage
                    .setScene(new OrganizerExploreServices_Brands().getExploreViewScene(this::showCurrentScene));
            case "Subscription" -> HomeStage.homeStage.setScene(
                    new OrganizerSubscriptionView().getOrganizerSubscriptionViewScene(this::showCurrentScene));
            case "Profile" -> HomeStage.homeStage
                    .setScene(new OrganizerProfileView().getOrganizerProfileViewScene(this::showCurrentScene));
            case "Notification" -> HomeStage.homeStage.setScene(
                    new OrganizerNotificationView().getOrganizerNotificationViewScene(this::showCurrentScene));
            case "Support" ->
                HomeStage.homeStage.setScene(new OrganizerSupportView().getSupportViewScene(this::showCurrentScene));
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
        if (id == null)
            return null;
        for (ChatConversation c : conversations)
            if (id.equals(c.getId()))
                return c;
        return null;
    }

    private void scrollToBottom() {
        Platform.runLater(() -> {
            if (messageScroll != null)
                messageScroll.setVvalue(1.0);
        });
    }

    private Label label(String text, double size, String color, boolean bold) {
        Label l = new Label(text);
        l.setWrapText(true);
        l.setStyle("-fx-text-fill:" + color + ";-fx-font-size:" + size + "px;-fx-font-weight:"
                + (bold ? "bold" : "normal") + ";");
        return l;
    }

    private String inputStyle() {
        return "-fx-background-color:" + Sidebar.BG + ";-fx-text-fill:" + Sidebar.WHITE + ";-fx-prompt-text-fill:"
                + Sidebar.MUTED + ";-fx-background-radius:10;-fx-border-color:" + Sidebar.BORDER
                + ";-fx-border-radius:10;-fx-padding:10;";
    }

    private String buttonStyle() {
        return "-fx-background-color:" + Sidebar.ORANGE
                + ";-fx-text-fill:white;-fx-font-weight:bold;-fx-background-radius:10;-fx-padding:8 12;-fx-cursor:hand;";
    }

    private String imageButtonStyle() {
        return "-fx-background-color:" + Sidebar.BG + ";-fx-text-fill:" + Sidebar.ORANGE
                + ";-fx-font-size:16px;-fx-border-color:" + Sidebar.ORANGE
                + ";-fx-border-radius:10;-fx-background-radius:10;-fx-padding:8 12;-fx-cursor:hand;";
    }

    private String deleteButtonStyle() {
        return "-fx-background-color:transparent;-fx-text-fill:" + Sidebar.MUTED
                + ";-fx-font-size:13px;-fx-background-radius:8;-fx-padding:5 7;-fx-cursor:hand;";
    }

    private String cardStyle() {
        return "-fx-background-color:" + Sidebar.CARD + ";-fx-background-radius:16;-fx-border-color:" + Sidebar.BORDER
                + ";-fx-border-radius:16;";
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }

    private String safe(String value, String fallback) {
        return blank(value) ? fallback : value.trim();
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private void showAlert(String title, String message) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }
}
