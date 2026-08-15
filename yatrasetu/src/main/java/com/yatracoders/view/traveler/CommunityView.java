package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CommunityView extends VBox {

    private final List<String> travelerMessages = new ArrayList<>();
    private final List<String> organizerMessages = new ArrayList<>();

    private String currentOrganizer = "Sahyadri Adventures";

    private VBox contentArea;
    private Label pageHeading;

    public CommunityView() {
        setSpacing(18);
        setPadding(new Insets(5, 10, 30, 10));
        setFillWidth(true);
        buildUI();
    }

    private void buildUI() {

        VBox root = new VBox(18);
        root.setFillWidth(true);

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(5);

        pageHeading = TravelerDashboard.label(
                "Traveler Community",
                26,
                TravelerDashboard.WHITE,
                true
        );

        Label subtitle = TravelerDashboard.label(
                "Connect with travelers, discover adventures and join organizer communities.",
                13,
                TravelerDashboard.MUTED,
                false
        );

        titleBox.getChildren().addAll(pageHeading, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button createPost = TravelerDashboard.primaryButton("+ Create Post");
        createPost.setOnAction(e -> showCreatePostDialog());

        header.getChildren().addAll(titleBox, spacer, createPost);

        HBox communityTabs = new HBox(10);

        Button travelerTab = communityTab("Traveler Community");
        Button organizerTab = communityTab("Organizer Communities");

        travelerTab.setOnAction(e -> showTravelerCommunity());
        organizerTab.setOnAction(e -> showJoinedOrganizers());

        communityTabs.getChildren().addAll(travelerTab, organizerTab);

        contentArea = new VBox(18);
        contentArea.setFillWidth(true);

        ScrollPane scroll = new ScrollPane(contentArea);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(false);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        VBox.setVgrow(scroll, Priority.ALWAYS);

        root.getChildren().addAll(
                header,
                communityTabs,
                scroll
        );

        getChildren().add(root);

        showTravelerCommunity();
    }

    private Button communityTab(String text) {

        Button button = new Button(text);

        button.setPrefHeight(43);
        button.setPadding(new Insets(0, 20, 0, 20));

        button.setStyle(
                "-fx-background-color:" + TravelerDashboard.CARD + ";" +
                "-fx-border-color:" + TravelerDashboard.BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-text-fill:" + TravelerDashboard.TEXT + ";" +
                "-fx-font-size:13;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // TRAVELER COMMUNITY
    // =========================================================

    private void showTravelerCommunity() {

        pageHeading.setText("Traveler Community");
        contentArea.getChildren().clear();

        VBox intro = new VBox(8);
        intro.setPadding(new Insets(22));
        intro.setStyle(TravelerDashboard.cardStyle());

        Label title = TravelerDashboard.label(
                "Explore together.",
                22,
                TravelerDashboard.WHITE,
                true
        );

        Label description = TravelerDashboard.label(
                "Share travel stories, discover routes, ask questions and chat with fellow travelers.",
                13,
                TravelerDashboard.MUTED,
                false
        );

        HBox stats = new HBox(25);

        stats.getChildren().addAll(
                miniStat("12.4K", "Travelers"),
                miniStat("2.8K", "Stories"),
                miniStat("840", "Active today")
        );

        intro.getChildren().addAll(title, description, stats);

        HBox tabs = new HBox(10);

        Button forYou = feedTab("For You", true);
        Button following = feedTab("Following", false);
        Button saved = feedTab("Saved", false);

        forYou.setOnAction(e -> showTravelerFeed());
        following.setOnAction(e -> showFollowingFeed());
        saved.setOnAction(e -> showSavedFeed());

        tabs.getChildren().addAll(forYou, following, saved);

        HBox actions = new HBox(12);

        Button chat = TravelerDashboard.primaryButton("💬 Community Chat");
        chat.setOnAction(e -> showTravelerChat());

        Button members = TravelerDashboard.outlineButton("👥 Members");
        members.setOnAction(e -> showTravelerMembers());

        actions.getChildren().addAll(chat, members);

        VBox feed = new VBox(16);

        feed.getChildren().addAll(

                createPostCard(
                        "/assets/images/harihar.jpeg",
                        "Rohan Mehta",
                        "2h",
                        "A misty morning at Harihar Fort",
                        "The climb was challenging but the view from the top was absolutely worth it. Would definitely recommend an early morning start!",
                        "48",
                        "12"
                ),

                createPostCard(
                        "/assets/images/rajmachi.jpeg",
                        "Priya Sharma",
                        "5h",
                        "Rajmachi night trek 🌧",
                        "Monsoon trek memories. The trail was beautiful and the weather made the whole experience even better.",
                        "76",
                        "18"
                ),

                createPostCard(
                        "/assets/images/konkan.jpeg",
                        "Aditya Patil",
                        "Yesterday",
                        "Planning a Konkan weekend",
                        "Looking for travelers interested in a relaxed coastal camping weekend. Anyone interested?",
                        "31",
                        "9"
                )
        );

        contentArea.getChildren().addAll(
                intro,
                tabs,
                actions,
                feed
        );
    }

    private void showTravelerFeed() {
        showTravelerCommunity();
    }

    private void showFollowingFeed() {

        contentArea.getChildren().clear();

        contentArea.getChildren().addAll(

                TravelerDashboard.label(
                        "FOLLOWING",
                        13,
                        TravelerDashboard.WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Posts from travelers you follow.",
                        13,
                        TravelerDashboard.MUTED,
                        false
                ),

                createPostCard(
                        "/assets/images/rajmachi.jpeg",
                        "Neha Kulkarni",
                        "1h",
                        "Another beautiful Sahyadri morning",
                        "The clouds were low and the trail was completely covered in mist.",
                        "64",
                        "11"
                ),

                createPostCard(
                        "/assets/images/harihar.jpeg",
                        "Amit Joshi",
                        "Yesterday",
                        "What should I trek next?",
                        "Thinking about doing Harishchandragad next weekend. Any suggestions?",
                        "22",
                        "14"
                )
        );
    }

    private void showSavedFeed() {

        contentArea.getChildren().clear();

        contentArea.getChildren().addAll(

                TravelerDashboard.label(
                        "SAVED POSTS",
                        13,
                        TravelerDashboard.WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Travel stories and posts you saved.",
                        13,
                        TravelerDashboard.MUTED,
                        false
                ),

                createPostCard(
                        "/assets/images/konkan.jpeg",
                        "Sneha Deshmukh",
                        "2d",
                        "Konkan camping checklist",
                        "Here are the essentials I always carry for a coastal camping weekend.",
                        "41",
                        "8"
                )
        );
    }

    // =========================================================
    // TRAVELER POST CARD
    // =========================================================

    private VBox createPostCard(
            String imagePath,
            String author,
            String time,
            String title,
            String body,
            String likes,
            String comments
    ) {

        VBox card = new VBox(13);
        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        HBox authorRow = new HBox(10);
        authorRow.setAlignment(Pos.CENTER_LEFT);

        StackPane avatar = createAvatar(author);

        VBox authorInfo = new VBox(2);

        Label authorName = TravelerDashboard.label(
                author,
                13,
                TravelerDashboard.WHITE,
                true
        );

        Label postTime = TravelerDashboard.label(
                time + "  •  Traveler",
                11,
                TravelerDashboard.MUTED,
                false
        );

        authorInfo.getChildren().addAll(authorName, postTime);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button more = new Button("⋯");

        more.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + TravelerDashboard.MUTED + ";" +
                "-fx-font-size:20;" +
                "-fx-cursor:hand;"
        );

        authorRow.getChildren().addAll(
                avatar,
                authorInfo,
                spacer,
                more
        );

        Label heading = TravelerDashboard.label(
                title,
                18,
                TravelerDashboard.WHITE,
                true
        );

        Label text = TravelerDashboard.label(
                body,
                13,
                TravelerDashboard.TEXT,
                false
        );

        ImageView image = TravelerDashboard.loadImage(
                imagePath,
                650,
                260
        );

        image.setPreserveRatio(false);

        StackPane imageBox = new StackPane(image);

        imageBox.setPrefHeight(250);
        imageBox.setMaxWidth(Double.MAX_VALUE);

        imageBox.setStyle(
                "-fx-background-radius:14;"
        );

        HBox actions = new HBox(18);

        Button like = postAction("♡  " + likes);
        Button comment = postAction("💬  " + comments);
        Button share = postAction("↗  Share");
        Button save = postAction("♧  Save");

        like.setOnAction(
                e -> like.setText(
                        "♥  " + (Integer.parseInt(likes) + 1)
                )
        );

        comment.setOnAction(
                e -> showComments(title)
        );

        share.setOnAction(
                e -> showInfo(
                        "Post Shared",
                        "This post has been shared."
                )
        );

        save.setOnAction(
                e -> save.setText("✓  Saved")
        );

        actions.getChildren().addAll(
                like,
                comment,
                share,
                save
        );

        card.getChildren().addAll(
                authorRow,
                heading,
                text,
                imageBox,
                actions
        );

        return card;
    }

    private Button postAction(String text) {

        Button button = new Button(text);

        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + TravelerDashboard.MUTED + ";" +
                "-fx-font-size:12;" +
                "-fx-cursor:hand;" +
                "-fx-padding:6 4;"
        );

        return button;
    }

    // =========================================================
    // COMMENTS
    // =========================================================

    private void showComments(String postTitle) {

        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Comments");

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.setPrefWidth(430);

        Label title = TravelerDashboard.label(
                postTitle,
                17,
                TravelerDashboard.WHITE,
                true
        );

        ListView<String> comments = new ListView<>();

        comments.getItems().addAll(
                "Amit: Amazing view!",
                "Sneha: Adding this to my list.",
                "Rahul: How difficult is the trek?",
                "Priya: Looks beautiful!"
        );

        comments.setPrefHeight(230);

        TextField input = new TextField();
        input.setPromptText("Write a comment...");
        input.setStyle(inputStyle());

        Button send = TravelerDashboard.primaryButton("Comment");

        send.setOnAction(e -> {

            String value = input.getText().trim();

            if (!value.isEmpty()) {
                comments.getItems().add("You: " + value);
                input.clear();
            }
        });

        root.getChildren().addAll(
                title,
                comments,
                input,
                send
        );

        dialog.getDialogPane().setContent(root);

        dialog.getDialogPane()
                .getButtonTypes()
                .add(ButtonType.CLOSE);

        dialog.showAndWait();
    }

    // =========================================================
    // TRAVELER COMMUNITY CHAT
    // =========================================================

    private void showTravelerChat() {

        contentArea.getChildren().clear();

        Label heading = TravelerDashboard.label(
                "TRAVELER COMMUNITY CHAT",
                14,
                TravelerDashboard.WHITE,
                true
        );

        Label subtitle = TravelerDashboard.label(
                "Public group chat • Travelers can chat with every member of the Traveler Community.",
                12,
                TravelerDashboard.MUTED,
                false
        );

        VBox chatCard = createChatCard(
                "Traveler Community",
                travelerMessages
        );

        Button back = TravelerDashboard.outlineButton(
                "← Back to Community"
        );

        back.setOnAction(e -> showTravelerCommunity());

        contentArea.getChildren().addAll(
                heading,
                subtitle,
                chatCard,
                back
        );
    }

    // =========================================================
    // CHAT CARD
    // =========================================================

    private VBox createChatCard(
            String chatName,
            List<String> messages
    ) {

        VBox card = new VBox(12);
        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        HBox header = new HBox(10);
        header.setAlignment(Pos.CENTER_LEFT);

        Circle online = new Circle(
                5,
                Color.web(TravelerDashboard.GREEN_BRIGHT)
        );

        VBox headerText = new VBox(2);

        headerText.getChildren().addAll(
                TravelerDashboard.label(
                        chatName,
                        16,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Public group • 248 members online",
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        header.getChildren().addAll(
                online,
                headerText
        );

        VBox messageArea = new VBox(10);
        messageArea.setPadding(new Insets(10));
        messageArea.setMinHeight(300);

        messageArea.setStyle(
                "-fx-background-color:" + TravelerDashboard.BG + ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" + TravelerDashboard.BORDER + ";" +
                "-fx-border-radius:12;"
        );

        if (messages.isEmpty()) {

            messages.add(
                    "Amit: Anyone going to Rajmachi this weekend?"
            );

            messages.add(
                    "Priya: Yes! We are planning Saturday night."
            );

            messages.add(
                    "Rohan: I would love to join."
            );
        }

        for (String message : messages) {
            messageArea.getChildren().add(chatMessage(message));
        }

        ScrollPane messageScroll = new ScrollPane(messageArea);

        messageScroll.setFitToWidth(true);
        messageScroll.setPrefHeight(310);

        messageScroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        HBox inputRow = new HBox(10);

        TextField input = new TextField();

        input.setPromptText(
                "Message everyone in the community..."
        );

        input.setStyle(inputStyle());

        HBox.setHgrow(input, Priority.ALWAYS);

        Button send = TravelerDashboard.primaryButton("Send");

        send.setOnAction(e -> {

            String text = input.getText().trim();

            if (!text.isEmpty()) {

                String message = "You: " + text;

                messages.add(message);

                messageArea.getChildren().add(
                        chatMessage(message)
                );

                input.clear();
                messageScroll.setVvalue(1.0);
            }
        });

        input.setOnAction(e -> send.fire());

        inputRow.getChildren().addAll(input, send);

        card.getChildren().addAll(
                header,
                messageScroll,
                inputRow
        );

        return card;
    }

    private Label chatMessage(String text) {

        Label label = TravelerDashboard.label(
                text,
                13,
                TravelerDashboard.TEXT,
                false
        );

        label.setPadding(new Insets(10, 13, 10, 13));
        label.setMaxWidth(Double.MAX_VALUE);

        label.setStyle(
                "-fx-background-color:" + TravelerDashboard.CARD + ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + TravelerDashboard.BORDER + ";" +
                "-fx-border-radius:10;"
        );

        return label;
    }

    // =========================================================
    // TRAVELER MEMBERS
    // =========================================================

    private void showTravelerMembers() {

        contentArea.getChildren().clear();

        Label heading = TravelerDashboard.label(
                "TRAVELER COMMUNITY MEMBERS",
                14,
                TravelerDashboard.WHITE,
                true
        );

        Label count = TravelerDashboard.label(
                "248 travelers • Everyone can chat in the community group",
                12,
                TravelerDashboard.MUTED,
                false
        );

        VBox members = new VBox(10);

        String[] names = {
                "Rohan Mehta",
                "Priya Sharma",
                "Amit Patil",
                "Sneha Deshmukh",
                "Neha Kulkarni",
                "Rahul Joshi",
                "Kunal More"
        };

        for (String name : names) {

            members.getChildren().add(
                    memberCard(
                            name,
                            "Traveler",
                            true
                    )
            );
        }

        Button back = TravelerDashboard.outlineButton("← Back");

        back.setOnAction(e -> showTravelerCommunity());

        contentArea.getChildren().addAll(
                heading,
                count,
                members,
                back
        );
    }

    // =========================================================
    // ORGANIZER COMMUNITIES
    // =========================================================

    private void showJoinedOrganizers() {

        pageHeading.setText("Organizer Communities");

        contentArea.getChildren().clear();

        VBox intro = new VBox(7);

        intro.setPadding(new Insets(22));
        intro.setStyle(TravelerDashboard.cardStyle());

        intro.getChildren().addAll(

                TravelerDashboard.label(
                        "Your Organizer Communities",
                        21,
                        TravelerDashboard.WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Organizer-created communities with public group chat, trips, posts and custom trip requests.",
                        13,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        HBox searchRow = new HBox(10);

        TextField search = new TextField();

        search.setPromptText(
                "Search organizer communities..."
        );

        search.setStyle(inputStyle());

        HBox.setHgrow(search, Priority.ALWAYS);

        Button searchButton = TravelerDashboard.primaryButton("Search");

        searchButton.setOnAction(
                e -> showInfo(
                        "Search",
                        "Searching organizer communities for: " +
                                search.getText()
                )
        );

        searchRow.getChildren().addAll(search, searchButton);

        Label joined = TravelerDashboard.label(
                "JOINED COMMUNITIES",
                13,
                TravelerDashboard.WHITE,
                true
        );

        VBox joinedBox = new VBox(14);

        joinedBox.getChildren().addAll(

                organizerCommunityCard(
                        "Sahyadri Adventures",
                        "Treks • Camps • Monsoon Adventures",
                        "248",
                        true
                ),

                organizerCommunityCard(
                        "Mountain Souls",
                        "Trekking • Camping • Weekend Adventures",
                        "156",
                        true
                )
        );

        Label discover = TravelerDashboard.label(
                "DISCOVER ORGANIZER COMMUNITIES",
                13,
                TravelerDashboard.WHITE,
                true
        );

        VBox discoverBox = new VBox(14);

        discoverBox.getChildren().addAll(

                organizerCommunityCard(
                        "Konkan Explorers",
                        "Coastal Camps • Beaches • Road Trips",
                        "92",
                        false
                ),

                organizerCommunityCard(
                        "Wild Trails Maharashtra",
                        "Wildlife • Forest Trails • Photography",
                        "184",
                        false
                )
        );

        contentArea.getChildren().addAll(
                intro,
                searchRow,
                joined,
                joinedBox,
                discover,
                discoverBox
        );
    }

    private VBox organizerCommunityCard(
            String organizer,
            String description,
            String memberCount,
            boolean joined
    ) {

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        HBox top = new HBox(12);
        top.setAlignment(Pos.CENTER_LEFT);

        StackPane avatar = createAvatar(organizer);

        VBox info = new VBox(4);

        info.getChildren().addAll(

                TravelerDashboard.label(
                        organizer,
                        18,
                        TravelerDashboard.WHITE,
                        true
                ),

                TravelerDashboard.label(
                        description,
                        12,
                        TravelerDashboard.MUTED,
                        false
                ),

                TravelerDashboard.label(
                        "👥 " + memberCount + " members",
                        12,
                        TravelerDashboard.GREEN_BRIGHT,
                        false
                )
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label status = TravelerDashboard.label(
                joined ? "✓ Joined" : "Discover",
                11,
                joined
                        ? TravelerDashboard.GREEN_BRIGHT
                        : TravelerDashboard.ORANGE_LIGHT,
                true
        );

        top.getChildren().addAll(
                avatar,
                info,
                spacer,
                status
        );

        HBox actions = new HBox(10);

        Button open = TravelerDashboard.primaryButton(
                "Open Community →"
        );

        open.setOnAction(e -> {

            currentOrganizer = organizer;

            showOrganizerCommunity(organizer);
        });

        actions.getChildren().add(open);

        card.getChildren().addAll(top, actions);

        return card;
    }

    // =========================================================
    // ORGANIZER COMMUNITY
    // =========================================================

    private void showOrganizerCommunity(String organizer) {

        currentOrganizer = organizer;

        pageHeading.setText(organizer);

        contentArea.getChildren().clear();

        VBox hero = new VBox(12);

        hero.setPadding(new Insets(25));
        hero.setStyle(TravelerDashboard.cardStyle());

        HBox identity = new HBox(15);
        identity.setAlignment(Pos.CENTER_LEFT);

        StackPane avatar = createAvatar(organizer);

        VBox info = new VBox(5);

        info.getChildren().addAll(

                TravelerDashboard.label(
                        organizer,
                        24,
                        TravelerDashboard.WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Verified Organizer Community",
                        12,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),

                TravelerDashboard.label(
                        "Public group chat, organizer posts, normal trips and custom adventure planning.",
                        13,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        identity.getChildren().addAll(avatar, info);

        HBox communityActions = new HBox(10);

        Button chat = TravelerDashboard.primaryButton(
                "💬 Community Group Chat"
        );

        chat.setOnAction(
                e -> showOrganizerChat(organizer)
        );

        Button members = TravelerDashboard.outlineButton(
                "👥 Members"
        );

        members.setOnAction(
                e -> showOrganizerMembers(organizer)
        );

        Button customTrip = TravelerDashboard.primaryButton(
                "✦ Request Custom Trip"
        );

        customTrip.setOnAction(
                e -> showCustomTripRequest(organizer)
        );

        communityActions.getChildren().addAll(
                chat,
                members,
                customTrip
        );

        hero.getChildren().addAll(
                identity,
                communityActions
        );

        HBox tabs = new HBox(10);

        Button posts = feedTab("Posts", true);
        Button trips = feedTab("Trips", false);
        Button custom = feedTab("Custom Trips", false);

        posts.setOnAction(e -> showOrganizerPosts(organizer));
        trips.setOnAction(e -> showOrganizerTrips(organizer));
        custom.setOnAction(e -> showCustomTripRequest(organizer));

        tabs.getChildren().addAll(posts, trips, custom);

        VBox postsBox = new VBox(15);

        postsBox.getChildren().addAll(

                createOrganizerPost(
                        organizer,
                        "Monsoon Rajmachi Weekend",
                        "The next batch is now open. Expect a beautiful monsoon trail, camping and a sunrise experience.",
                        "/assets/images/rajmachi.jpeg"
                ),

                createOrganizerPost(
                        organizer,
                        "Harihar Fort Trek",
                        "Limited seats available for our upcoming Harihar Fort adventure.",
                        "/assets/images/harihar.jpeg"
                )
        );

        Button back = TravelerDashboard.outlineButton(
                "← Back to Organizer Communities"
        );

        back.setOnAction(e -> showJoinedOrganizers());

        contentArea.getChildren().addAll(
                hero,
                tabs,
                postsBox,
                back
        );
    }

    private void showOrganizerPosts(String organizer) {
        showOrganizerCommunity(organizer);
    }

    private void showOrganizerTrips(String organizer) {

        contentArea.getChildren().clear();

        Label heading = TravelerDashboard.label(
                organizer + " — Trips",
                20,
                TravelerDashboard.WHITE,
                true
        );

        VBox trips = new VBox(15);

        trips.getChildren().addAll(

                tripCard(
                        "/assets/images/rajmachi.jpeg",
                        "Rajmachi Night Trek",
                        "2 Days",
                        "₹1,499"
                ),

                tripCard(
                        "/assets/images/harihar.jpeg",
                        "Harihar Fort Monsoon Trek",
                        "2 Days",
                        "₹1,299"
                ),

                tripCard(
                        "/assets/images/konkan.jpeg",
                        "Konkan Coastal Camp",
                        "3 Days",
                        "₹2,199"
                )
        );

        Button back = TravelerDashboard.outlineButton("← Back");

        back.setOnAction(
                e -> showOrganizerCommunity(organizer)
        );

        contentArea.getChildren().addAll(
                heading,
                trips,
                back
        );
    }

    // =========================================================
    // ORGANIZER POST
    // =========================================================

    private VBox createOrganizerPost(
            String organizer,
            String title,
            String body,
            String imagePath
    ) {

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        Label author = TravelerDashboard.label(
                "● " + organizer + "  •  Organizer",
                12,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        Label heading = TravelerDashboard.label(
                title,
                19,
                TravelerDashboard.WHITE,
                true
        );

        Label text = TravelerDashboard.label(
                body,
                13,
                TravelerDashboard.TEXT,
                false
        );

        ImageView image = TravelerDashboard.loadImage(
                imagePath,
                650,
                230
        );

        image.setPreserveRatio(false);

        HBox actions = new HBox(16);

        Button like = postAction("♡  42");
        Button comment = postAction("💬  8");
        Button share = postAction("↗  Share");
        Button save = postAction("♧ Save");

        comment.setOnAction(e -> showComments(title));

        actions.getChildren().addAll(
                like,
                comment,
                share,
                save
        );

        card.getChildren().addAll(
                author,
                heading,
                text,
                image,
                actions
        );

        return card;
    }

    // =========================================================
    // ORGANIZER GROUP CHAT
    // =========================================================

    private void showOrganizerChat(String organizer) {

        contentArea.getChildren().clear();

        Label heading = TravelerDashboard.label(
                organizer + " — Community Group Chat",
                19,
                TravelerDashboard.WHITE,
                true
        );

        Label subtitle = TravelerDashboard.label(
                "Public group chat • Travelers and organizer can chat together in this community.",
                12,
                TravelerDashboard.MUTED,
                false
        );

        VBox chat = createChatCard(
                organizer + " Community",
                organizerMessages
        );

        Button customTrip = TravelerDashboard.primaryButton(
                "Request Custom Trip →"
        );

        customTrip.setOnAction(
                e -> showCustomTripRequest(organizer)
        );

        Button back = TravelerDashboard.outlineButton("← Back");

        back.setOnAction(
                e -> showOrganizerCommunity(organizer)
        );

        contentArea.getChildren().addAll(
                heading,
                subtitle,
                chat,
                customTrip,
                back
        );
    }

    // =========================================================
    // ORGANIZER MEMBERS
    // =========================================================

    private void showOrganizerMembers(String organizer) {

        contentArea.getChildren().clear();

        Label heading = TravelerDashboard.label(
                organizer + " — Members",
                19,
                TravelerDashboard.WHITE,
                true
        );

        VBox members = new VBox(10);

        members.getChildren().addAll(

                memberCard(
                        "Rohan Mehta",
                        "Traveler",
                        true
                ),

                memberCard(
                        "Priya Sharma",
                        "Traveler",
                        false
                ),

                memberCard(
                        "Amit Patil",
                        "Traveler",
                        true
                ),

                memberCard(
                        "Sneha Deshmukh",
                        "Traveler",
                        false
                )
        );

        Button back = TravelerDashboard.outlineButton("← Back");

        back.setOnAction(
                e -> showOrganizerCommunity(organizer)
        );

        contentArea.getChildren().addAll(
                heading,
                members,
                back
        );
    }

    // =========================================================
    // CUSTOM TRIP
    // =========================================================

    private void showCustomTripRequest(String organizer) {

        contentArea.getChildren().clear();

        Label heading = TravelerDashboard.label(
                "Request Custom Trip",
                23,
                TravelerDashboard.WHITE,
                true
        );

        Label subtitle = TravelerDashboard.label(
                "Send a private custom-trip request to " + organizer + ".",
                13,
                TravelerDashboard.MUTED,
                false
        );

        VBox form = new VBox(14);

        form.setPadding(new Insets(24));
        form.setStyle(TravelerDashboard.cardStyle());

        TextField destination = input("Destination");

        DatePicker startDate = new DatePicker();
        startDate.setPromptText("Start Date");

        DatePicker endDate = new DatePicker();
        endDate.setPromptText("End Date");

        TextField travelers = input("Number of Travelers");
        TextField budget = input("Budget");
        TextField duration = input("Duration");
        TextField interests = input("Interests / Activities");
        TextField accommodation = input("Accommodation Preference");
        TextField transport = input("Transport Preference");

        TextArea requirements = new TextArea();

        requirements.setPromptText(
                "Special requirements / additional notes"
        );

        requirements.setPrefRowCount(4);
        requirements.setStyle(inputStyle());

        Button send = TravelerDashboard.primaryButton(
                "Send Custom Trip Request →"
        );

        send.setOnAction(e -> {

            if (destination.getText().isBlank()) {

                showInfo(
                        "Missing Destination",
                        "Please enter a destination."
                );

                return;
            }

            showCustomTripSent(
                    organizer,
                    destination.getText()
            );
        });

        Button back = TravelerDashboard.outlineButton(
                "← Back to Community"
        );

        back.setOnAction(
                e -> showOrganizerCommunity(organizer)
        );

        form.getChildren().addAll(

                fieldLabel("Destination"),
                destination,

                fieldLabel("Travel Dates"),
                startDate,
                endDate,

                fieldLabel("Travelers"),
                travelers,

                fieldLabel("Budget"),
                budget,

                fieldLabel("Duration"),
                duration,

                fieldLabel("Interests / Activities"),
                interests,

                fieldLabel("Accommodation"),
                accommodation,

                fieldLabel("Transport"),
                transport,

                fieldLabel("Additional Notes"),
                requirements,

                send,
                back
        );

        contentArea.getChildren().addAll(
                heading,
                subtitle,
                form
        );
    }

    private void showCustomTripSent(
            String organizer,
            String destination
    ) {

        contentArea.getChildren().clear();

        VBox success = new VBox(14);

        success.setAlignment(Pos.CENTER);
        success.setPadding(new Insets(35));
        success.setStyle(TravelerDashboard.cardStyle());

        Label icon = TravelerDashboard.label(
                "✓",
                42,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        Label title = TravelerDashboard.label(
                "Request Sent",
                24,
                TravelerDashboard.WHITE,
                true
        );

        Label text = TravelerDashboard.label(
                "Your custom trip request for " +
                        destination +
                        " has been sent to " +
                        organizer +
                        ".",
                14,
                TravelerDashboard.TEXT,
                false
        );

        Label status = TravelerDashboard.label(
                "STATUS: PENDING",
                12,
                TravelerDashboard.ORANGE_LIGHT,
                true
        );

        Button privateChat = TravelerDashboard.primaryButton(
                "Open Private Trip Chat →"
        );

        privateChat.setOnAction(
                e -> showPrivateCustomTripChat(
                        organizer,
                        destination
                )
        );

        Button back = TravelerDashboard.outlineButton(
                "Back to Community"
        );

        back.setOnAction(
                e -> showOrganizerCommunity(organizer)
        );

        success.getChildren().addAll(
                icon,
                title,
                text,
                status,
                privateChat,
                back
        );

        contentArea.getChildren().add(success);
    }

    // =========================================================
    // PRIVATE CUSTOM TRIP CHAT
    // =========================================================

    private void showPrivateCustomTripChat(
            String organizer,
            String destination
    ) {

        contentArea.getChildren().clear();

        Label heading = TravelerDashboard.label(
                "Private Custom Trip Chat",
                20,
                TravelerDashboard.WHITE,
                true
        );

        Label subtitle = TravelerDashboard.label(
                "Traveler ↔ Organizer • " + destination,
                12,
                TravelerDashboard.MUTED,
                false
        );

        VBox card = new VBox(15);

        card.setPadding(new Insets(22));
        card.setStyle(TravelerDashboard.cardStyle());

        VBox messages = new VBox(8);

        messages.getChildren().addAll(

                chatBubble(
                        organizer,
                        "Thanks for your custom trip request. Let's discuss your requirements."
                ),

                chatBubble(
                        "You",
                        "I would prefer a relaxed itinerary with trekking and camping."
                ),

                chatBubble(
                        organizer,
                        "Sure. I can prepare a quote based on those preferences."
                )
        );

        ScrollPane scroll = new ScrollPane(messages);

        scroll.setFitToWidth(true);
        scroll.setPrefHeight(250);

        TextField message = new TextField();

        message.setPromptText("Message organizer...");
        message.setStyle(inputStyle());

        Button send = TravelerDashboard.primaryButton("Send");

        send.setOnAction(e -> {

            String value = message.getText().trim();

            if (!value.isEmpty()) {

                messages.getChildren().add(
                        chatBubble("You", value)
                );

                message.clear();
                scroll.setVvalue(1.0);
            }
        });

        message.setOnAction(e -> send.fire());

        HBox row = new HBox(10);

        HBox.setHgrow(message, Priority.ALWAYS);

        row.getChildren().addAll(
                message,
                send
        );

        Button quote = TravelerDashboard.primaryButton("View Quote");

        quote.setOnAction(
                e -> showInfo(
                        "Quote",
                        "Mock quote: ₹8,500 for 2 travelers."
                )
        );

        Button back = TravelerDashboard.outlineButton("← Back");

        back.setOnAction(
                e -> showOrganizerCommunity(organizer)
        );

        card.getChildren().addAll(
                TravelerDashboard.label(
                        organizer,
                        17,
                        TravelerDashboard.WHITE,
                        true
                ),
                scroll,
                row,
                quote,
                back
        );

        contentArea.getChildren().addAll(
                heading,
                subtitle,
                card
        );
    }

    private VBox chatBubble(
            String sender,
            String message
    ) {

        VBox box = new VBox(4);

        Label name = TravelerDashboard.label(
                sender,
                11,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        Label text = TravelerDashboard.label(
                message,
                13,
                TravelerDashboard.TEXT,
                false
        );

        box.setPadding(new Insets(11));

        box.setStyle(
                "-fx-background-color:" + TravelerDashboard.CARD_2 + ";" +
                "-fx-background-radius:11;" +
                "-fx-border-color:" + TravelerDashboard.BORDER + ";" +
                "-fx-border-radius:11;"
        );

        box.getChildren().addAll(name, text);

        return box;
    }

    // =========================================================
    // CREATE POST DIALOG WITH IMAGE
    // =========================================================

    private void showCreatePostDialog() {

        Dialog<Void> dialog = new Dialog<>();

        dialog.setTitle("Create Community Post");

        VBox root = new VBox(12);

        root.setPadding(new Insets(20));
        root.setPrefWidth(500);

        TextField title = input("Post title");

        TextArea body = new TextArea();

        body.setPromptText(
                "Share your travel story..."
        );

        body.setPrefRowCount(6);
        body.setWrapText(true);
        body.setStyle(inputStyle());

        // -----------------------------------------------------
        // IMAGE PICKER
        // -----------------------------------------------------

        Label selectedImage = TravelerDashboard.label(
                "No image selected",
                12,
                TravelerDashboard.MUTED,
                false
        );

        selectedImage.setWrapText(true);

        ImageView preview = new ImageView();

        preview.setFitWidth(420);
        preview.setFitHeight(190);
        preview.setPreserveRatio(true);

        StackPane previewBox = new StackPane();

        previewBox.setMinHeight(200);
        previewBox.setPrefHeight(200);

        previewBox.setStyle(
                "-fx-background-color:" + TravelerDashboard.BG + ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" + TravelerDashboard.BORDER + ";" +
                "-fx-border-radius:12;"
        );

        previewBox.getChildren().add(
                TravelerDashboard.label(
                        "Image Preview",
                        12,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        final String[] selectedImagePath = {null};

        Button chooseImage = TravelerDashboard.outlineButton(
                "🖼 Choose Image"
        );

        chooseImage.setOnAction(e -> {

            FileChooser chooser = new FileChooser();

            chooser.setTitle("Choose Travel Image");

            chooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter(
                            "Image Files",
                            "*.png",
                            "*.jpg",
                            "*.jpeg",
                            "*.gif",
                            "*.webp"
                    )
            );

            File file = chooser.showOpenDialog(
                    getScene() != null
                            ? getScene().getWindow()
                            : null
            );

            if (file != null) {

                selectedImagePath[0] =
                        file.toURI().toString();

                javafx.scene.image.Image selected =
                        new javafx.scene.image.Image(
                                selectedImagePath[0],
                                420,
                                190,
                                true,
                                true
                        );

                preview.setImage(selected);

                previewBox.getChildren().clear();
                previewBox.getChildren().add(preview);

                selectedImage.setText(
                        file.getName()
                );

                selectedImage.setTextFill(
                        Color.web(
                                TravelerDashboard.GREEN_BRIGHT
                        )
                );
            }
        });

        Button removeImage = TravelerDashboard.outlineButton(
                "Remove Image"
        );

        removeImage.setOnAction(e -> {

            selectedImagePath[0] = null;

            preview.setImage(null);

            previewBox.getChildren().clear();

            previewBox.getChildren().add(
                    TravelerDashboard.label(
                            "Image Preview",
                            12,
                            TravelerDashboard.MUTED,
                            false
                    )
            );

            selectedImage.setText(
                    "No image selected"
            );
        });

        HBox imageActions = new HBox(10);

        imageActions.getChildren().addAll(
                chooseImage,
                removeImage
        );

        // -----------------------------------------------------
        // PUBLISH
        // -----------------------------------------------------

        Button publish = TravelerDashboard.primaryButton(
                "Publish Post"
        );

        publish.setOnAction(e -> {

            if (title.getText().isBlank()) {

                showInfo(
                        "Missing title",
                        "Please enter a post title."
                );

                return;
            }

            dialog.close();

            showInfo(
                    "Post Published",
                    selectedImagePath[0] != null
                            ? "Your post with image has been published."
                            : "Your text post has been published."
            );
        });

        root.getChildren().addAll(

                fieldLabel("Title"),
                title,

                fieldLabel("Story"),
                body,

                fieldLabel("Travel Image"),
                previewBox,
                selectedImage,
                imageActions,

                publish
        );

        dialog.getDialogPane().setContent(root);

        dialog.getDialogPane()
                .getButtonTypes()
                .add(ButtonType.CLOSE);

        dialog.showAndWait();
    }

    // =========================================================
    // TRIP CARD
    // =========================================================

    private VBox tripCard(
            String imagePath,
            String title,
            String duration,
            String price
    ) {

        VBox card = new VBox(10);

        card.setPadding(new Insets(15));
        card.setStyle(TravelerDashboard.cardStyle());

        ImageView image = TravelerDashboard.loadImage(
                imagePath,
                300,
                150
        );

        image.setPreserveRatio(false);

        Label name = TravelerDashboard.label(
                title,
                17,
                TravelerDashboard.WHITE,
                true
        );

        Label details = TravelerDashboard.label(
                duration + "  •  " + price,
                13,
                TravelerDashboard.ORANGE_LIGHT,
                true
        );

        Button view = TravelerDashboard.outlineButton(
                "View Trip"
        );

        view.setOnAction(
                e -> showInfo(
                        title,
                        "Trip details will open here."
                )
        );

        card.getChildren().addAll(
                image,
                name,
                details,
                view
        );

        return card;
    }

    // =========================================================
    // MEMBER CARD
    // =========================================================

    private HBox memberCard(
            String name,
            String role,
            boolean online
    ) {

        HBox card = new HBox(12);

        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(15));
        card.setStyle(TravelerDashboard.cardStyle());

        StackPane avatar = createAvatar(name);

        VBox info = new VBox(3);

        info.getChildren().addAll(

                TravelerDashboard.label(
                        name,
                        14,
                        TravelerDashboard.WHITE,
                        true
                ),

                TravelerDashboard.label(
                        role,
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label status = TravelerDashboard.label(
                online ? "● Online" : "Offline",
                11,
                online
                        ? TravelerDashboard.GREEN_BRIGHT
                        : TravelerDashboard.MUTED,
                false
        );

        // Traveler-to-traveler private chat
        Button chat = TravelerDashboard.outlineButton("Chat");

        chat.setOnAction(
                e -> showPrivateTravelerChat(name)
        );

        card.getChildren().addAll(
                avatar,
                info,
                spacer,
                status,
                chat
        );

        return card;
    }

    // =========================================================
    // TRAVELER ↔ TRAVELER PRIVATE CHAT
    // =========================================================

    private void showPrivateTravelerChat(String traveler) {

        contentArea.getChildren().clear();

        Label heading = TravelerDashboard.label(
                "Private Chat",
                20,
                TravelerDashboard.WHITE,
                true
        );

        Label subtitle = TravelerDashboard.label(
                "Traveler ↔ Traveler • " + traveler,
                12,
                TravelerDashboard.MUTED,
                false
        );

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        VBox messages = new VBox(8);

        messages.getChildren().addAll(

                chatBubble(
                        traveler,
                        "Hey! Are you planning any trek this weekend?"
                ),

                chatBubble(
                        "You",
                        "Yes, I am thinking about Rajmachi."
                )
        );

        ScrollPane scroll = new ScrollPane(messages);

        scroll.setFitToWidth(true);
        scroll.setPrefHeight(250);

        TextField input = new TextField();

        input.setPromptText(
                "Message " + traveler + "..."
        );

        input.setStyle(inputStyle());

        Button send = TravelerDashboard.primaryButton("Send");

        send.setOnAction(e -> {

            String text = input.getText().trim();

            if (!text.isEmpty()) {

                messages.getChildren().add(
                        chatBubble("You", text)
                );

                input.clear();
                scroll.setVvalue(1.0);
            }
        });

        input.setOnAction(e -> send.fire());

        HBox row = new HBox(10);

        HBox.setHgrow(input, Priority.ALWAYS);

        row.getChildren().addAll(
                input,
                send
        );

        Button back = TravelerDashboard.outlineButton("← Back");

        back.setOnAction(
                e -> showTravelerMembers()
        );

        card.getChildren().addAll(
                scroll,
                row,
                back
        );

        contentArea.getChildren().addAll(
                heading,
                subtitle,
                card
        );
    }

    // =========================================================
    // AVATAR
    // =========================================================

    private StackPane createAvatar(String name) {

        Circle circle = new Circle(
                22,
                Color.web(TravelerDashboard.CARD_2)
        );

        String initial = name.substring(
                0,
                1
        ).toUpperCase();

        Label text = TravelerDashboard.label(
                initial,
                15,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        return new StackPane(
                circle,
                text
        );
    }

    private VBox miniStat(
            String value,
            String label
    ) {

        VBox box = new VBox(3);

        box.getChildren().addAll(

                TravelerDashboard.label(
                        value,
                        18,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),

                TravelerDashboard.label(
                        label,
                        10,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        return box;
    }

    private Button feedTab(
            String text,
            boolean active
    ) {

        Button button = new Button(text);

        button.setPrefHeight(40);

        button.setPadding(
                new Insets(0, 18, 0, 18)
        );

        button.setStyle(
                "-fx-background-color:" +
                        (active
                                ? TravelerDashboard.ORANGE
                                : TravelerDashboard.CARD) +
                        ";" +
                "-fx-border-color:" +
                        TravelerDashboard.BORDER +
                        ";" +
                "-fx-border-radius:20;" +
                "-fx-background-radius:20;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:12;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    private TextField input(String prompt) {

        TextField field = new TextField();

        field.setPromptText(prompt);
        field.setPrefHeight(44);
        field.setStyle(inputStyle());

        return field;
    }

    private String inputStyle() {

        return
                "-fx-background-color:" +
                        TravelerDashboard.BG +
                        ";" +
                "-fx-border-color:" +
                        TravelerDashboard.BORDER +
                        ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-text-fill:" +
                        TravelerDashboard.WHITE +
                        ";" +
                "-fx-prompt-text-fill:" +
                        TravelerDashboard.MUTED +
                        ";" +
                "-fx-padding:10 13;";
    }

    private Label fieldLabel(String text) {

        return TravelerDashboard.label(
                text,
                11,
                TravelerDashboard.MUTED,
                true
        );
    }

    private void showInfo(
            String title,
            String message
    ) {

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}