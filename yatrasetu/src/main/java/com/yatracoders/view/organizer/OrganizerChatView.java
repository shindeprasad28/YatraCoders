package com.yatracoders.view.organizer;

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
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

/**
 * Organizer Chat
 *
 * Supports:
 *
 * 1. Explore Services & Brands
 *      Profile -> Chat
 *
 * 2. Traveler -> Organizer
 *
 * 3. Organizer Groups
 *      Create Group
 *      Add Member by Email
 *      Group Chat
 */
public class OrganizerChatView {

    private Scene scene;

    private VBox conversationList;
    private VBox messageContainer;

    private Label conversationTitle;
    private Label conversationSubtitle;

    private VBox actionPanel;
    private ScrollPane messageScroll;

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

    public Scene getOrganizerChatViewScene(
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
                                "Organizer",
                                "Chat"
                        )
        );

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "Chat",
                                "Connect with travelers, partners, brands and groups"
                        )
        );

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

        HBox header =
                new HBox(8);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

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
                        "Organizer conversations",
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
        // CREATE GROUP BUTTON
        // =====================================================

        Button createGroupButton =
                new Button(
                        "+ Group"
                );

        createGroupButton.setStyle(
                "-fx-background-color:" +
                Sidebar.ORANGE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:9;" +
                "-fx-padding:8 12;" +
                "-fx-cursor:hand;"
        );

        createGroupButton.setOnAction(
                e -> showCreateGroupDialog()
        );

        header.getChildren().addAll(
                titleBox,
                spacer,
                createGroupButton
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

        scroll.setFitToWidth(true);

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
        // GROUPS
        // =====================================================

        for (
                OrganizerGroupChat.Group group :
                OrganizerGroupChat.getGroups()
        ) {

            conversationList
                    .getChildren()
                    .add(
                            groupConversationItem(
                                    group
                            )
                    );
        }

        // =====================================================
        // EXPLORE CONVERSATIONS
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
        // TRAVELER -> ORGANIZER
        // =====================================================

        for (
                ChatRecord chat :
                loadTravelerOrganizerChatsFromDatabase()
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
    // GROUP CONVERSATION ITEM
    // =========================================================

    private HBox groupConversationItem(
            OrganizerGroupChat.Group group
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

        Label icon =
                new Label("👥");

        icon.setStyle(
                "-fx-font-size:20px;"
        );

        VBox text =
                new VBox(4);

        text.getChildren().addAll(

                label(
                        group.getGroupName(),
                        13,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        group.getMembers().size() +
                        " members",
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
                icon,
                text,
                spacer
        );

        item.setOnMouseClicked(
                e ->
                        selectGroup(
                                group
                        )
        );

        return item;
    }

    // =========================================================
    // CREATE GROUP DIALOG
    // =========================================================

    private void showCreateGroupDialog() {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Create Group"
        );

        dialog.setHeaderText(
                "Create a new organizer group"
        );

        ButtonType createButton =
                new ButtonType(
                        "Create Group"
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        createButton,
                        ButtonType.CANCEL
                );

        VBox content =
                new VBox(12);

        content.setPadding(
                new Insets(15)
        );

        TextField groupName =
                new TextField();

        groupName.setPromptText(
                "Group name"
        );

        groupName.setStyle(
                inputStyle()
        );

        TextArea description =
                new TextArea();

        description.setPromptText(
                "Group description (optional)"
        );

        description.setPrefRowCount(
                3
        );

        description.setWrapText(
                true
        );

        description.setStyle(
                inputStyle()
        );

        content.getChildren().addAll(

                label(
                        "Group Name",
                        11,
                        Sidebar.MUTED,
                        true
                ),

                groupName,

                label(
                        "Description",
                        11,
                        Sidebar.MUTED,
                        true
                ),

                description
        );

        dialog.getDialogPane()
                .setContent(
                        content
                );

        Button create =
                (Button)
                        dialog.getDialogPane()
                                .lookupButton(
                                        createButton
                                );

        create.addEventFilter(
                javafx.event.ActionEvent.ACTION,
                event -> {

                    String name =
                            groupName
                                    .getText()
                                    .trim();

                    if (name.isEmpty()) {

                        showError(
                                "Please enter a group name."
                        );

                        event.consume();

                        return;
                    }

                    OrganizerGroupChat.Group group =
                            OrganizerGroupChat.createGroup(
                                    name,
                                    description.getText()
                            );

                    if (group == null) {

                        showError(
                                "A group with this name already exists."
                        );

                        event.consume();

                        return;
                    }

                    refreshConversationList();

                    Platform.runLater(
                            () ->
                                    selectGroup(
                                            group
                                    )
                    );
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // ADD MEMBER DIALOG
    // =========================================================

    private void showAddMemberDialog(
            OrganizerGroupChat.Group group
    ) {

        if (group == null) {
            return;
        }

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Add Group Member"
        );

        dialog.setHeaderText(
                "Add member using email"
        );

        ButtonType addButton =
                new ButtonType(
                        "Add Member"
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        addButton,
                        ButtonType.CANCEL
                );

        VBox content =
                new VBox(12);

        content.setPadding(
                new Insets(15)
        );

        TextField emailField =
                new TextField();

        emailField.setPromptText(
                "member@example.com"
        );

        emailField.setStyle(
                inputStyle()
        );

        content.getChildren().addAll(

                label(
                        "Member Email",
                        11,
                        Sidebar.MUTED,
                        true
                ),

                emailField,

                label(
                        "Member will be added to this group.",
                        10,
                        Sidebar.MUTED,
                        false
                )
        );

        dialog.getDialogPane()
                .setContent(
                        content
                );

        Button add =
                (Button)
                        dialog.getDialogPane()
                                .lookupButton(
                                        addButton
                                );

        add.addEventFilter(
                javafx.event.ActionEvent.ACTION,
                event -> {

                    String email =
                            emailField
                                    .getText()
                                    .trim();

                    if (email.isEmpty()) {

                        showError(
                                "Please enter member email."
                        );

                        event.consume();

                        return;
                    }

                    if (!isValidEmail(email)) {

                        showError(
                                "Please enter a valid email address."
                        );

                        event.consume();

                        return;
                    }

                    if (
                            group.hasMember(
                                    email
                            )
                    ) {

                        showError(
                                "This member is already in the group."
                        );

                        event.consume();

                        return;
                    }

                    boolean added =
                            OrganizerGroupChat
                                    .addMemberByEmail(
                                            group,
                                            email
                                    );

                    if (!added) {

                        showError(
                                "Unable to add member."
                        );

                        event.consume();

                        return;
                    }

                    refreshConversationList();

                    Platform.runLater(
                            () ->
                                    selectGroup(
                                            group
                                    )
                    );
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // SELECT GROUP
    // =========================================================

    private void selectGroup(
            OrganizerGroupChat.Group group
    ) {

        if (
                group == null
                        || conversationTitle == null
                        || messageContainer == null
        ) {
            return;
        }

        conversationTitle.setText(
                group.getGroupName()
        );

        conversationSubtitle.setText(
                group.getMembers().size() +
                " members • Group Chat"
        );

        messageContainer
                .getChildren()
                .clear();

        // =====================================================
        // EXISTING MESSAGES
        // =====================================================

        for (
                OrganizerGroupChat.GroupMessage message :
                group.getMessages()
        ) {

            messageContainer
                    .getChildren()
                    .add(
                            createMessage(
                                    message.getSender(),
                                    message.getMessage(),
                                    "You".equalsIgnoreCase(
                                            message.getSender()
                                    )
                            )
                    );
        }

        if (
                group.getMessages()
                        .isEmpty()
        ) {

            messageContainer
                    .getChildren()
                    .add(
                            createMessage(
                                    "System",
                                    "Group created successfully. Add members and start chatting.",
                                    false
                            )
                    );
        }

        // =====================================================
        // GROUP ACTIONS
        // =====================================================

        actionPanel
                .getChildren()
                .clear();

        HBox actions =
                new HBox(10);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button addMember =
                new Button(
                        "+ Add Member"
                );

        addMember.setStyle(
                "-fx-background-color:" +
                Sidebar.ORANGE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:9;" +
                "-fx-padding:8 14;" +
                "-fx-cursor:hand;"
        );

        addMember.setOnAction(
                e ->
                        showAddMemberDialog(
                                group
                        )
        );

        Button members =
                new Button(
                        "Members (" +
                        group.getMembers().size() +
                        ")"
                );

        members.setStyle(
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
                "-fx-cursor:hand;"
        );

        members.setOnAction(
                e ->
                        showMembersDialog(
                                group
                        )
        );

        actions.getChildren().addAll(
                addMember,
                members
        );

        actionPanel
                .getChildren()
                .add(
                        actions
                );

        scrollToBottom();
    }

    // =========================================================
    // MEMBERS DIALOG
    // =========================================================

    private void showMembersDialog(
            OrganizerGroupChat.Group group
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Group Members"
        );

        dialog.setHeaderText(
                group.getGroupName()
        );

        dialog.getDialogPane()
                .getButtonTypes()
                .add(
                        ButtonType.CLOSE
                );

        VBox content =
                new VBox(10);

        content.setPadding(
                new Insets(15)
        );

        if (
                group.getMembers()
                        .isEmpty()
        ) {

            content.getChildren()
                    .add(
                            label(
                                    "No members added yet.",
                                    11,
                                    Sidebar.MUTED,
                                    false
                            )
                    );

        } else {

            for (
                    OrganizerGroupChat.Member member :
                    group.getMembers()
            ) {

                HBox row =
                        new HBox(10);

                row.setAlignment(
                        Pos.CENTER_LEFT
                );

                row.setPadding(
                        new Insets(9)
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

                Label icon =
                        new Label("●");

                icon.setStyle(
                        "-fx-text-fill:" +
                        Sidebar.ORANGE +
                        ";"
                );

                VBox memberText =
                        new VBox(2);

                memberText.getChildren().addAll(

                        label(
                                member.getName(),
                                12,
                                Sidebar.WHITE,
                                true
                        ),

                        label(
                                member.getEmail(),
                                10,
                                Sidebar.MUTED,
                                false
                        )
                );

                row.getChildren().addAll(
                        icon,
                        memberText
                );

                content.getChildren()
                        .add(
                                row
                        );
            }
        }

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setPrefHeight(
                350
        );

        dialog.getDialogPane()
                .setContent(
                        scroll
                );

        dialog.showAndWait();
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
                        : value.trim().toLowerCase();

        if (conversationList == null) {
            return;
        }

        conversationList
                .getChildren()
                .clear();

        // =====================================================
        // GROUPS
        // =====================================================

        for (
                OrganizerGroupChat.Group group :
                OrganizerGroupChat.getGroups()
        ) {

            String searchable =
                    (
                            group.getGroupName() +
                            " " +
                            group.getDescription()
                    ).toLowerCase();

            if (
                    query.isEmpty()
                            ||
                    searchable.contains(query)
            ) {

                conversationList
                        .getChildren()
                        .add(
                                groupConversationItem(
                                        group
                                )
                        );
            }
        }

        // =====================================================
        // EXPLORE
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
        // TRAVELER
        // =====================================================

        for (
                ChatRecord chat :
                loadTravelerOrganizerChatsFromDatabase()
        ) {

            String searchable =
                    (
                            chat.name +
                            " " +
                            chat.subtitle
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
    // REFRESH LIST
    // =========================================================

    private void refreshConversationList() {

        if (conversationList == null) {
            return;
        }

        createConversationItems();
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
    // DATABASE CHAT RECORD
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
    loadTravelerOrganizerChatsFromDatabase() {

        /*
         * Replace this with DAO/Firebase later.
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
                "BRAND".equalsIgnoreCase(type)
        ) {

            createBrandMessages(
                    title
            );

            createBrandActions(
                    title
            );

        } else if (
                "PARTNER".equalsIgnoreCase(type)
        ) {

            createPartnerMessages(
                    title
            );

            createPartnerActions(
                    title
            );

        } else if (
                "TRAVELER_ORGANIZER"
                        .equalsIgnoreCase(type)
        ) {

            createTravelerMessages(
                    title
            );

            createTravelerActions(
                    title
            );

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
    // BRAND
    // =========================================================

    private void createBrandMessages(
            String brand
    ) {

        messageContainer
                .getChildren()
                .addAll(

                        createMessage(
                                brand,
                                "Hello! Thank you for connecting with us.",
                                false
                        ),

                        createMessage(
                                "You",
                                "I am interested in your travel products and partnership options.",
                                true
                        ),

                        createMessage(
                                brand,
                                "Sure. We can share our product catalogue and partnership details.",
                                false
                        )
                );
    }

    // =========================================================
    // PARTNER
    // =========================================================

    private void createPartnerMessages(
            String partner
    ) {

        messageContainer
                .getChildren()
                .addAll(

                        createMessage(
                                partner,
                                "Hello Organizer! How can we help with your trip?",
                                false
                        ),

                        createMessage(
                                "You",
                                "I would like to discuss services for my upcoming trip.",
                                true
                        ),

                        createMessage(
                                partner,
                                "Absolutely. Please share your requirements.",
                                false
                        )
                );
    }

    // =========================================================
    // TRAVELER
    // =========================================================

    private void createTravelerMessages(
            String traveler
    ) {

        messageContainer
                .getChildren()
                .add(
                        createMessage(
                                "System",
                                "Traveler conversation loaded from the database.",
                                false
                        )
                );
    }

    // =========================================================
    // ACTIONS
    // =========================================================

    private void createBrandActions(
            String brand
    ) {

        actionPanel
                .getChildren()
                .setAll(
                        label(
                                "Brand conversation started from Explore Services & Brands.",
                                10,
                                Sidebar.MUTED,
                                false
                        )
                );
    }

    private void createPartnerActions(
            String partner
    ) {

        actionPanel
                .getChildren()
                .setAll(
                        label(
                                "Partner conversation started from Explore Services & Brands.",
                                10,
                                Sidebar.MUTED,
                                false
                        )
                );
    }

    private void createTravelerActions(
            String traveler
    ) {

        actionPanel
                .getChildren()
                .setAll(
                        label(
                                "Traveler conversation loaded from database.",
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

        if (field == null) {
            return;
        }

        String text =
                field.getText()
                        .trim();

        if (text.isEmpty()) {
            return;
        }

        /*
         * If currently selected conversation is a group,
         * this simple implementation adds the message
         * visually.
         *
         * For Firebase later, save it through GroupMessageDAO.
         */

        messageContainer
                .getChildren()
                .add(
                        createMyMessage(
                                text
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
    // EXPLORE -> CHAT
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
                        || name.trim().isEmpty()
                        ? "Profile"
                        : name.trim();

        String safeType =
                type == null
                        || type.trim().isEmpty()
                        ? "PARTNER"
                        : type.trim().toUpperCase();

        String safeCategory =
                category == null
                        ? ""
                        : category.trim();

        String safeProfileId =
                profileId == null
                        ? ""
                        : profileId.trim();

        if (
                !"BRAND".equals(safeType)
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

                exists = true;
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

        OrganizerChatView chatView =
                new OrganizerChatView();

        String subtitle =
                buildSubtitle(
                        safeCategory,
                        safeType
                );

        Scene chatScene =
                chatView.getOrganizerChatViewScene(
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
                category.isEmpty()
        ) {

            return type +
                    " • Explore Services & Brands";
        }

        return category +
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

        if (Login.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":

                Login.homeStage.setScene(
                        new OrganizerDashboard(key)
                                .getOrganizerDashboardScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Trips":

                Login.homeStage.setScene(
                        new OrganizerTripsView()
                                .getOrganizerTripsViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Explore Services & Brands":

                Login.homeStage.setScene(
                        new OrganizerExploreServices_Brands()
                                .getExploreViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Chat":

                break;

            case "Subscription":

                Login.homeStage.setScene(
                        new OrganizerSubscriptionView()
                                .getOrganizerSubscriptionViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new OrganizerProfileView()
                                .getOrganizerProfileViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new OrganizerNotificationView()
                                .getOrganizerNotificationViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Support":

                Login.homeStage.setScene(
                        new OrganizerSupportView()
                                .getSupportViewScene(
                                        () ->
                                                Login.homeStage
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
    // EMAIL VALIDATION
    // =========================================================

    private boolean isValidEmail(
            String email
    ) {

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        );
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