package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;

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
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * ============================================================
 * ADMIN TRAVELER CHAT CONTROL
 * ============================================================
 *
 * Admin Sidebar -> Chat
 *
 * Admin can:
 *
 * 1. View traveler conversations
 * 2. Search travelers
 * 3. Add traveler to admin chat control
 * 4. Remove traveler
 * 5. Manage travelers
 * 6. Open traveler chat
 * 7. Send messages
 *
 * NOTE:
 * This version uses in-memory data.
 *
 * Later integration:
 *
 * TravelerChatDAO
 * TravelerDAO
 * ChatMessageDAO
 * Firebase / MySQL
 *
 * The UI code does not need major changes when database
 * integration is added.
 */
public class AdminTravelerChatManagementView {

    // =========================================================
    // SCENE
    // =========================================================

    private Scene scene;

    // =========================================================
    // UI REFERENCES
    // =========================================================

    private VBox conversationList;
    private VBox messageContainer;
    private VBox actionPanel;

    private Label conversationTitle;
    private Label conversationSubtitle;

    private ScrollPane messageScroll;

    // =========================================================
    // CURRENT SELECTED TRAVELER
    // =========================================================

    private TravelerChat selectedTraveler;

    // =========================================================
    // IN-MEMORY CHAT DATA
    // =========================================================

    private static final List<TravelerChat> travelerChats =
            new ArrayList<>();

    // =========================================================
    // SAMPLE DATA
    // =========================================================

    static {

        travelerChats.add(
                new TravelerChat(
                        "TRV001",
                        "Rahul Patil",
                        "rahul@example.com",
                        "Traveler",
                        "Active"
                )
        );

        travelerChats.add(
                new TravelerChat(
                        "TRV002",
                        "Priya Sharma",
                        "priya@example.com",
                        "Traveler",
                        "Active"
                )
        );

        travelerChats.add(
                new TravelerChat(
                        "TRV003",
                        "Amit Jadhav",
                        "amit@example.com",
                        "Traveler",
                        "Active"
                )
        );
    }

    // =========================================================
    // TRAVELER CHAT MODEL
    // =========================================================

    private static class TravelerChat {

        private final String travelerId;
        private final String name;
        private final String email;
        private final String role;

        private String status;

        private final List<ChatMessage> messages =
                new ArrayList<>();

        private TravelerChat(
                String travelerId,
                String name,
                String email,
                String role,
                String status
        ) {

            this.travelerId = travelerId;
            this.name = name;
            this.email = email;
            this.role = role;
            this.status = status;

            messages.add(
                    new ChatMessage(
                            "System",
                            "Traveler added to Admin Chat Control.",
                            false
                    )
            );
        }

        public String getTravelerId() {
            return travelerId;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public String getRole() {
            return role;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(
                String status
        ) {
            this.status = status;
        }

        public List<ChatMessage> getMessages() {
            return messages;
        }
    }

    // =========================================================
    // CHAT MESSAGE MODEL
    // =========================================================

    private static class ChatMessage {

        private final String sender;
        private final String message;
        private final boolean mine;

        private ChatMessage(
                String sender,
                String message,
                boolean mine
        ) {

            this.sender = sender;
            this.message = message;
            this.mine = mine;
        }

        public String getSender() {
            return sender;
        }

        public String getMessage() {
            return message;
        }

        public boolean isMine() {
            return mine;
        }
    }

    // =========================================================
    // MAIN SCENE
    // =========================================================

    public Scene getAdminTravelerChatControlScene(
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
        // ADMIN SIDEBAR
        // =====================================================

        root.setLeft(
                new Sidebar()
                        .createSidebar(
                                holder,
                                "Admin",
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
                                "Chat Control",
                                "Manage traveler conversations and chat access"
                        )
        );

        // =====================================================
        // MAIN CHAT AREA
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

        root.setCenter(
                chatRoot
        );

        scene =
                new Scene(
                        root,
                        HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
                );

        return scene;
    }

    // =========================================================
    // LEFT CHAT SIDEBAR
    // =========================================================

    private VBox createChatSidebar() {

        VBox root =
                new VBox(12);

        root.setPrefWidth(340);
        root.setMinWidth(300);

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

        HBox header =
                new HBox(8);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox titleBox =
                new VBox(3);

        titleBox.getChildren().addAll(

                label(
                        "Traveler Chats",
                        20,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "Admin chat management",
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

        // =====================================================
        // ADD MEMBER BUTTON
        // =====================================================

        Button addMemberButton =
                new Button(
                        "+ Add Member"
                );

        addMemberButton.setStyle(
                primaryButtonStyle()
        );

        addMemberButton.setOnAction(
                e -> showAddTravelerDialog()
        );

        header.getChildren().addAll(
                titleBox,
                spacer,
                addMemberButton
        );

        root.getChildren().add(
                header
        );

        // =====================================================
        // SEARCH
        // =====================================================

        TextField search =
                new TextField();

        search.setPromptText(
                "Search travelers..."
        );

        search.setStyle(
                inputStyle()
        );

        root.getChildren().add(
                search
        );

        // =====================================================
        // TRAVELER LIST
        // =====================================================

        conversationList =
                new VBox(8);

        createTravelerConversationItems();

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
                        filterTravelers(
                                newValue
                        )
        );

        return root;
    }

    // =========================================================
    // CREATE TRAVELER LIST
    // =========================================================

    private void createTravelerConversationItems() {

        if (conversationList == null) {
            return;
        }

        conversationList.getChildren().clear();

        List<TravelerChat> travelers =
                loadTravelersForChat();

        for (
                TravelerChat traveler :
                travelers
        ) {

            conversationList.getChildren().add(
                    travelerConversationItem(
                            traveler
                    )
            );
        }

        if (
                conversationList.getChildren().isEmpty()
        ) {

            conversationList.getChildren().add(
                    label(
                            "No travelers available.",
                            11,
                            Sidebar.MUTED,
                            false
                    )
            );
        }
    }

    // =========================================================
    // TRAVELER CONVERSATION ITEM
    // =========================================================

    private HBox travelerConversationItem(
            TravelerChat traveler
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

        // =====================================================
        // AVATAR
        // =====================================================

        Label avatar =
                new Label(
                        getInitials(
                                traveler.getName()
                        )
                );

        avatar.setMinSize(
                38,
                38
        );

        avatar.setAlignment(
                Pos.CENTER
        );

        avatar.setStyle(
                "-fx-background-color:" +
                        Sidebar.ORANGE +
                        ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:50%;"
        );

        // =====================================================
        // TEXT
        // =====================================================

        VBox text =
                new VBox(4);

        text.getChildren().addAll(

                label(
                        traveler.getName(),
                        13,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        traveler.getEmail(),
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

        // =====================================================
        // STATUS
        // =====================================================

        Label status =
                new Label(
                        traveler.getStatus()
                );

        status.setStyle(
                "-fx-text-fill:" +
                        Sidebar.ORANGE +
                        ";" +
                        "-fx-font-size:9px;" +
                        "-fx-font-weight:bold;"
        );

        item.getChildren().addAll(
                avatar,
                text,
                spacer,
                status
        );

        item.setOnMouseClicked(
                e -> selectTraveler(
                        traveler
                )
        );

        return item;
    }

    // =========================================================
    // ADD TRAVELER DIALOG
    // =========================================================

    private void showAddTravelerDialog() {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Add Traveler"
        );

        dialog.setHeaderText(
                "Add a traveler to Admin Chat Control"
        );

        ButtonType addButtonType =
                new ButtonType(
                        "Add Member"
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        addButtonType,
                        ButtonType.CANCEL
                );

        VBox content =
                new VBox(12);

        content.setPadding(
                new Insets(15)
        );

        TextField nameField =
                new TextField();

        nameField.setPromptText(
                "Traveler name"
        );

        nameField.setStyle(
                inputStyle()
        );

        TextField emailField =
                new TextField();

        emailField.setPromptText(
                "traveler@example.com"
        );

        emailField.setStyle(
                inputStyle()
        );

        content.getChildren().addAll(

                label(
                        "Traveler Name",
                        11,
                        Sidebar.MUTED,
                        true
                ),

                nameField,

                label(
                        "Traveler Email",
                        11,
                        Sidebar.MUTED,
                        true
                ),

                emailField
        );

        dialog.getDialogPane()
                .setContent(
                        content
                );

        Button addButton =
                (Button) dialog
                        .getDialogPane()
                        .lookupButton(
                                addButtonType
                        );

        addButton.addEventFilter(
                javafx.event.ActionEvent.ACTION,
                event -> {

                    String name =
                            nameField
                                    .getText()
                                    .trim();

                    String email =
                            emailField
                                    .getText()
                                    .trim();

                    if (name.isEmpty()) {

                        showError(
                                "Please enter traveler name."
                        );

                        event.consume();

                        return;
                    }

                    if (email.isEmpty()) {

                        showError(
                                "Please enter traveler email."
                        );

                        event.consume();

                        return;
                    }

                    if (!isValidEmail(email)) {

                        showError(
                                "Please enter a valid email."
                        );

                        event.consume();

                        return;
                    }

                    if (
                            findTravelerByEmail(
                                    email
                            ) != null
                    ) {

                        showError(
                                "This traveler is already added."
                        );

                        event.consume();

                        return;
                    }

                    TravelerChat traveler =
                            addTravelerForChat(
                                    name,
                                    email
                            );

                    refreshTravelerList();

                    Platform.runLater(
                            () -> selectTraveler(
                                    traveler
                            )
                    );
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // SELECT TRAVELER
    // =========================================================

    private void selectTraveler(
            TravelerChat traveler
    ) {

        if (traveler == null) {
            return;
        }

        selectedTraveler =
                traveler;

        conversationTitle.setText(
                traveler.getName()
        );

        conversationSubtitle.setText(
                traveler.getRole() +
                        " • " +
                        traveler.getEmail() +
                        " • " +
                        traveler.getStatus()
        );

        loadTravelerMessages(
                traveler
        );

        createTravelerActions(
                traveler
        );

        scrollToBottom();
    }

    // =========================================================
    // LOAD MESSAGES
    // =========================================================

    private void loadTravelerMessages(
            TravelerChat traveler
    ) {

        if (messageContainer == null) {
            return;
        }

        messageContainer.getChildren().clear();

        for (
                ChatMessage message :
                traveler.getMessages()
        ) {

            messageContainer.getChildren().add(
                    createMessage(
                            message.getSender(),
                            message.getMessage(),
                            message.isMine()
                    )
            );
        }
    }

    // =========================================================
    // ADMIN TRAVELER ACTIONS
    // =========================================================

    private void createTravelerActions(
            TravelerChat traveler
    ) {

        if (actionPanel == null) {
            return;
        }

        actionPanel.getChildren().clear();

        HBox actions =
                new HBox(10);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        // =====================================================
        // MANAGE MEMBER
        // =====================================================

        Button manageMember =
                new Button(
                        "Manage Traveler"
                );

        manageMember.setStyle(
                secondaryButtonStyle()
        );

        manageMember.setOnAction(
                e -> showTravelerManagementDialog(
                        traveler
                )
        );

        // =====================================================
        // REMOVE MEMBER
        // =====================================================

        Button removeMember =
                new Button(
                        "Remove"
                );

        removeMember.setStyle(
                dangerButtonStyle()
        );

        removeMember.setOnAction(
                e -> confirmRemoveTraveler(
                        traveler
                )
        );

        actions.getChildren().addAll(
                manageMember,
                removeMember
        );

        actionPanel.getChildren().add(
                actions
        );
    }

    // =========================================================
    // TRAVELER MANAGEMENT DIALOG
    // =========================================================

    private void showTravelerManagementDialog(
            TravelerChat traveler
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Manage Traveler"
        );

        dialog.setHeaderText(
                "Traveler chat management"
        );

        dialog.getDialogPane()
                .getButtonTypes()
                .add(
                        ButtonType.CLOSE
                );

        VBox content =
                new VBox(12);

        content.setPadding(
                new Insets(15)
        );

        content.getChildren().addAll(

                createInfoRow(
                        "Traveler ID",
                        traveler.getTravelerId()
                ),

                createInfoRow(
                        "Name",
                        traveler.getName()
                ),

                createInfoRow(
                        "Email",
                        traveler.getEmail()
                ),

                createInfoRow(
                        "Role",
                        traveler.getRole()
                ),

                createInfoRow(
                        "Status",
                        traveler.getStatus()
                ),

                createInfoRow(
                        "Messages",
                        String.valueOf(
                                traveler
                                        .getMessages()
                                        .size()
                        )
                )
        );

        HBox statusActions =
                new HBox(10);

        Button activeButton =
                new Button(
                        "Set Active"
                );

        activeButton.setStyle(
                primaryButtonStyle()
        );

        activeButton.setOnAction(
                e -> {

                    traveler.setStatus(
                            "Active"
                    );

                    refreshTravelerList();

                    if (
                            selectedTraveler
                                    == traveler
                    ) {

                        selectTraveler(
                                traveler
                        );
                    }
                }
        );

        Button restrictedButton =
                new Button(
                        "Restrict Chat"
                );

        restrictedButton.setStyle(
                dangerButtonStyle()
        );

        restrictedButton.setOnAction(
                e -> {

                    traveler.setStatus(
                            "Restricted"
                    );

                    refreshTravelerList();

                    if (
                            selectedTraveler
                                    == traveler
                    ) {

                        selectTraveler(
                                traveler
                        );
                    }
                }
        );

        statusActions.getChildren().addAll(
                activeButton,
                restrictedButton
        );

        content.getChildren().addAll(

                label(
                        "Chat Access Control",
                        12,
                        Sidebar.WHITE,
                        true
                ),

                statusActions
        );

        dialog.getDialogPane()
                .setContent(
                        content
                );

        dialog.showAndWait();
    }

    // =========================================================
    // INFO ROW
    // =========================================================

    private HBox createInfoRow(
            String key,
            String value
    ) {

        HBox row =
                new HBox(10);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(10)
        );

        row.setStyle(
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-background-radius:9;" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:9;"
        );

        Label keyLabel =
                label(
                        key,
                        11,
                        Sidebar.MUTED,
                        true
                );

        keyLabel.setPrefWidth(
                100
        );

        Label valueLabel =
                label(
                        value,
                        11,
                        Sidebar.WHITE,
                        false
                );

        row.getChildren().addAll(
                keyLabel,
                valueLabel
        );

        return row;
    }

    // =========================================================
    // REMOVE TRAVELER
    // =========================================================

    private void confirmRemoveTraveler(
            TravelerChat traveler
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Remove Traveler"
        );

        alert.setHeaderText(
                "Remove " +
                        traveler.getName() +
                        "?"
        );

        alert.setContentText(
                "This will remove the traveler from Admin Chat Control."
        );

        alert.showAndWait()
                .ifPresent(
                        response -> {

                            if (
                                    response
                                            == ButtonType.OK
                            ) {

                                removeTravelerFromChat(
                                        traveler
                                );
                            }
                        }
                );
    }

    // =========================================================
    // REMOVE TRAVELER FROM CHAT
    // =========================================================

    private void removeTravelerFromChat(
            TravelerChat traveler
    ) {

        Iterator<TravelerChat> iterator =
                travelerChats.iterator();

        while (
                iterator.hasNext()
        ) {

            TravelerChat current =
                    iterator.next();

            if (
                    current
                            .getTravelerId()
                            .equals(
                                    traveler
                                            .getTravelerId()
                            )
            ) {

                iterator.remove();

                break;
            }
        }

        selectedTraveler =
                null;

        refreshTravelerList();

        clearChatWindow();
    }

    // =========================================================
    // CLEAR CHAT WINDOW
    // =========================================================

    private void clearChatWindow() {

        if (conversationTitle != null) {

            conversationTitle.setText(
                    "Select a traveler"
            );
        }

        if (conversationSubtitle != null) {

            conversationSubtitle.setText(
                    "Choose a traveler conversation from the left."
            );
        }

        if (messageContainer != null) {

            messageContainer.getChildren().clear();

            messageContainer.getChildren().add(
                    createMessage(
                            "System",
                            "Traveler removed from Admin Chat Control.",
                            false
                    )
            );
        }

        if (actionPanel != null) {

            actionPanel.getChildren().clear();
        }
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
                        "Select a traveler",
                        17,
                        Sidebar.WHITE,
                        true
                );

        conversationSubtitle =
                label(
                        "Choose a traveler conversation from the left.",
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

        messageContainer.getChildren().add(
                createMessage(
                        "System",
                        "Select a traveler to view and manage the conversation.",
                        false
                )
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
                "Write a message as Admin..."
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
                primaryButtonStyle()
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

        root.getChildren().add(
                input
        );

        return root;
    }

    // =========================================================
    // SEND MESSAGE
    // =========================================================

    private void sendMessage(
            TextField field
    ) {

        if (field == null) {
            return;
        }

        String text =
                field.getText()
                        .trim();

        if (text.isEmpty()) {
            return;
        }

        if (selectedTraveler == null) {

            showError(
                    "Please select a traveler first."
            );

            return;
        }

        if (
                "Restricted".equalsIgnoreCase(
                        selectedTraveler
                                .getStatus()
                )
        ) {

            showError(
                    "This traveler chat is restricted."
            );

            return;
        }

        ChatMessage message =
                new ChatMessage(
                        "Admin",
                        text,
                        true
                );

        /*
         * =====================================================
         * DATABASE INTEGRATION LATER
         * =====================================================
         *
         * ChatMessageDAO.save(
         *      selectedTraveler.getTravelerId(),
         *      "ADMIN",
         *      text
         * );
         */

        selectedTraveler
                .getMessages()
                .add(
                        message
                );

        messageContainer
                .getChildren()
                .add(
                        createMessage(
                                message.getSender(),
                                message.getMessage(),
                                true
                        )
                );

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
                                        : Sidebar.CARD
                        ) +
                        ";" +
                        "-fx-background-radius:12;" +
                        (
                                mine
                                        ? ""
                                        : "-fx-border-color:" +
                                        Sidebar.BORDER +
                                        ";" +
                                        "-fx-border-radius:12;"
                        )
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

    // =========================================================
    // FILTER TRAVELERS
    // =========================================================

    private void filterTravelers(
            String value
    ) {

        String query =
                value == null
                        ? ""
                        : value
                        .trim()
                        .toLowerCase();

        if (conversationList == null) {
            return;
        }

        conversationList.getChildren().clear();

        for (
                TravelerChat traveler :
                loadTravelersForChat()
        ) {

            String searchable =
                    (
                            traveler.getName() +
                                    " " +
                                    traveler.getEmail() +
                                    " " +
                                    traveler.getTravelerId() +
                                    " " +
                                    traveler.getStatus()
                    ).toLowerCase();

            if (
                    query.isEmpty()
                            ||
                            searchable.contains(
                                    query
                            )
            ) {

                conversationList
                        .getChildren()
                        .add(
                                travelerConversationItem(
                                        traveler
                                )
                        );
            }
        }

        if (
                conversationList.getChildren().isEmpty()
        ) {

            conversationList
                    .getChildren()
                    .add(
                            label(
                                    "No matching travelers.",
                                    11,
                                    Sidebar.MUTED,
                                    false
                            )
                    );
        }
    }

    // =========================================================
    // REFRESH LIST
    // =========================================================

    private void refreshTravelerList() {

        createTravelerConversationItems();
    }

    // =========================================================
    // DATA ACCESS PLACEHOLDERS
    // =========================================================

    /**
     * Later replace with:
     *
     * TravelerChatDAO.getAllAdminManagedChats()
     */
    private List<TravelerChat> loadTravelersForChat() {

        return new ArrayList<>(
                travelerChats
        );
    }

    /**
     * Later replace with DAO/Firebase traveler search.
     */
    private TravelerChat findTravelerByEmail(
            String email
    ) {

        for (
                TravelerChat traveler :
                travelerChats
        ) {

            if (
                    traveler
                            .getEmail()
                            .equalsIgnoreCase(
                                    email
                            )
            ) {

                return traveler;
            }
        }

        return null;
    }

    /**
     * Later replace with:
     *
     * TravelerDAO.findByEmail(email)
     * TravelerChatDAO.addTraveler(...)
     */
    private TravelerChat addTravelerForChat(
            String name,
            String email
    ) {

        String id =
                "TRV" +
                        String.format(
                                "%03d",
                                travelerChats.size() + 1
                        );

        TravelerChat traveler =
                new TravelerChat(
                        id,
                        name,
                        email,
                        "Traveler",
                        "Active"
                );

        travelerChats.add(
                traveler
        );

        return traveler;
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
                        new AdminDashboard()
                                .getAdminDashboardScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;


           case "Users" :
                    HomeStage.homeStage.setScene(
                            new AdminUserManagementView()
                                    .getAdminUserManagementViewScene(
                                            () -> HomeStage.homeStage.setScene(scene)
                                    )
                    );
                    
    
            case "Travel Chat Controlls":

                break;

        
             case "Payments":
                
                HomeStage.homeStage.setScene(
                        new AdminPaymentManagementView()
                                .getAdminPaymentManagementViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                                )
                                        );
                                        break;

      
                case "Support/Ticekts":
                        HomeStage.homeStage.setScene(
                                new AdminSupportManagementView()
                                .getAdminSupportManagementViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(scene)
                                )
                        );
                        break;

                 case "Analytics":
                        HomeStage.homeStage.setScene(
                                new AdminAnalyticsView()
                                .getAdminAnalyticsViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(scene)
                                )
                        );
                        break;       

            case "About Us":
                HomeStage.homeStage.setScene(
                        new AboutUsView()
                                .getAboutUsViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );
                break;

 

            case "Profile":

                HomeStage.homeStage.setScene(
                        new AdminProfileView()
                                .getAdminProfileViewScene(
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
                        new AdminNotificationView()
                                .getAdminNotificationViewScene(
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
    // VALIDATION
    // =========================================================

    private boolean isValidEmail(
            String email
    ) {

        return email != null
                &&
                email.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
                );
    }

    // =========================================================
    // INITIALS
    // =========================================================

    private String getInitials(
            String name
    ) {

        if (
                name == null
                        ||
                        name.trim().isEmpty()
        ) {

            return "T";
        }

        String[] parts =
                name.trim()
                        .split(
                                "\\s+"
                        );

        if (parts.length == 1) {

            return parts[0]
                    .substring(
                            0,
                            1
                    )
                    .toUpperCase();
        }

        return (
                parts[0]
                        .substring(
                                0,
                                1
                        )
                        +
                        parts[
                                parts.length - 1
                        ]
                                .substring(
                                        0,
                                        1
                                )
        ).toUpperCase();
    }

    // =========================================================
    // ERROR
    // =========================================================

    private void showError(
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(
                "Error"
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    // =========================================================
    // STYLES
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

    private String primaryButtonStyle() {

        return
                "-fx-background-color:" +
                        Sidebar.ORANGE +
                        ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:9;" +
                        "-fx-padding:8 14;" +
                        "-fx-cursor:hand;";
    }

    private String secondaryButtonStyle() {

        return
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-text-fill:" +
                        Sidebar.WHITE +
                        ";" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:9;" +
                        "-fx-background-radius:9;" +
                        "-fx-padding:8 14;" +
                        "-fx-cursor:hand;";
    }

    private String dangerButtonStyle() {

        return
                "-fx-background-color:#7F1D1D;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:9;" +
                        "-fx-padding:8 14;" +
                        "-fx-cursor:hand;";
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
