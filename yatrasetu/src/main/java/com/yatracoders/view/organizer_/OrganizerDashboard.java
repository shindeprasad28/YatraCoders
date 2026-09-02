package com.yatracoders.view.organizer_;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

public class OrganizerDashboard extends BorderPane {

    // =========================================================
    // COLORS
    // =========================================================

    public static final String BG = "#080F0C";
    public static final String SIDEBAR = "#0B1210";
    public static final String CARD = "#0D1914";
    public static final String CARD_2 = "#111C18";
    public static final String BORDER = "#20372A";

    public static final String GREEN = "#A8D52A";
    public static final String GREEN_DARK = "#263D0C";

    public static final String ORANGE = "#FF7818";
    public static final String ORANGE_LIGHT = "#FF9A4D";

    public static final String WHITE = "#F2EAE1";
    public static final String TEXT = "#ffffff";
    public static final String MUTED = "#A69E95";

    // =========================================================
    // CONTENT
    // =========================================================

    private final StackPane content = new StackPane();

    private final Label title = new Label();
    private final Label subtitle = new Label();

    private final Map<String, Button> navButtons =
            new LinkedHashMap<>();

    // =========================================================
    // PREVIOUS PAGE
    // =========================================================

    private Node previousView;

    private String previousTitle = "Organizer Dashboard";

    private String previousSubtitle =
            "Manage your adventures, community and partnerships.";

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public OrganizerDashboard() {

        setStyle(
                "-fx-background-color:" + BG + ";"
        );

        setLeft(
                createSidebar()
        );

        setCenter(
                createWorkspace()
        );

        showHome();
    }

    // =========================================================
    // SIDEBAR
    // =========================================================

    private VBox createSidebar() {

 VBox sidebar = new VBox(5);

        sidebar.setPrefWidth(245);
        sidebar.setMinWidth(245);
        sidebar.setMaxWidth(245);

        sidebar.setPadding(
                new Insets(10, 16, 20, 16)
        );

        sidebar.setStyle(
                "-fx-background-color:" + SIDEBAR + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:0 1 0 0;"
        );

        /* 

        VBox sidebar =
                new VBox(6);

        sidebar.setPrefWidth(275);
        sidebar.setMinWidth(275);
        sidebar.setMaxWidth(275);

        sidebar.setPadding(
                new Insets(
                        26,
                        18,
                        20,
                        18
                )
        );

        sidebar.setStyle(
                "-fx-background-color:" + SIDEBAR + ";" +
                "-fx-border-color:#18251F;" +
                "-fx-border-width:0 1 0 0;"
        );   */

        // =====================================================
        // LOGO
        // =====================================================

        StackPane logoBox =
                new StackPane();

        logoBox.setPrefHeight(50);

        ImageView logo =
                image(
                        "/assets/images/logo-yt.png",
                        200,
                        300
                );

        logoBox.getChildren().add(
                logo
        );

        sidebar.getChildren().add(
                logoBox
        );

        // =====================================================
        // CREATE TREK
        // =====================================================

        Button create =
                actionButton(
                        "+   Create New Trek",
                        ORANGE,
                        Color.WHITE
                );

        create.setPrefHeight(52);

        create.setOnAction(
                e -> showCreateTrek()
        );

        sidebar.getChildren().add(
                padded(
                        create,
                        8,
                        10,
                        24,
                        10
                )
        );

        // =====================================================
        // SECTION
        // =====================================================

        Label section =
                label(
                        "ORGANIZER",
                        10,
                        "#00d70e",
                        true
                );

        section.setPadding(
                new Insets(
                        12,
                        0,
                        6,
                        12
                )
        );

        sidebar.getChildren().add(
                section
        );

        // =====================================================
        // NAVIGATION
        // =====================================================

        addNav(
                sidebar,
                "Dashboard",
                "▦"
        );

        addNav(
                sidebar,
                "My Treks",
                "▣"
        );

        addNav(
                sidebar,
                "Bookings",
                "◈"
        );

        addNav(
                sidebar,
                "Community",
                "♧"
        );

        // =====================================================
        // TRIP OPERATIONS
        // =====================================================

        addNav(
                sidebar,
                "Trip Operations",
                "▤"
        );

        // =====================================================
        // UNIFIED CHATS
        // =====================================================

        addNav(
                sidebar,
                "Chats",
                "◉"
        );

        addNav(
                sidebar,
                "Marketing & Brands",
                "◆"
        );

        addNav(
                sidebar,
                "Subscription",
                "★"
        );

        addNav(
                sidebar,
                "Analytics",
                "▥"
        );

        // =====================================================
        // SPACER
        // =====================================================

        Region spacer =
                new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        sidebar.getChildren().add(
                spacer
        );

        // =====================================================
        // SETTINGS
        // =====================================================

        Button settings =
                navButton(
                        "⚙",
                        "Settings"
                );

        navButtons.put(
                "Settings",
                settings
        );

        settings.setOnAction(
                e -> showSettings()
        );

        sidebar.getChildren().add(
                settings
        );

        // =====================================================
        // SUPPORT
        // =====================================================

        Button support =
                navButton(
                        "?",
                        "Support"
                );

        navButtons.put(
                "Support",
                support
        );

        support.setOnAction(
                e -> showSupport()
        );

        sidebar.getChildren().add(
                support
        );

        // =====================================================
        // LOGOUT
        // =====================================================

        Button logout =
                navButton(
                        "↪",
                        "Logout"
                );

        /*
         * Logout navButtons मध्ये add केलेले नाही.
         *
         * त्यामुळे Logout click केल्यावर
         * कोणताही sidebar button orange active होणार नाही.
         */

        logout.setOnAction(
                e -> showLogout()
        );

        sidebar.getChildren().add(
                logout
        );

        // =====================================================
        // FOOTER
        // =====================================================

        sidebar.getChildren().add(
                label(
                        "YatraSetu • Organizer Workspace",
                        10,
                        "#66736C",
                        false
                )
        );

        return sidebar;
    }

    // =========================================================
    // ADD NAV
    // =========================================================

    private void addNav(
            VBox sidebar,
            String text,
            String icon
    ) {

        Button button =
                navButton(
                        icon,
                        text
                );

        navButtons.put(
                text,
                button
        );

        sidebar.getChildren().add(
                button
        );
    }

    // =========================================================
    // NAV BUTTON
    // =========================================================

    private Button navButton(
            String icon,
            String text
    ) {

        Button button =
                new Button();

        button.setMaxWidth(
                Double.MAX_VALUE
        );

        button.setPrefHeight(
                47
        );

        button.setCursor(
                Cursor.HAND
        );

        HBox row =
                new HBox(15);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        Label iconLabel =
                label(
                        icon,
                        18,
                        MUTED,
                        true
                );

        iconLabel.setMinWidth(
                28
        );

        iconLabel.setAlignment(
                Pos.CENTER
        );

        Label textLabel =
                label(
                        text,
                        14,
                        TEXT,
                        true
                );

        row.getChildren().addAll(
                iconLabel,
                textLabel
        );

        button.setGraphic(
                row
        );

        button.setOnAction(
                e -> navigate(text)
        );

        applyNavStyle(
                button,
                false
        );

        return button;
    }

    // =========================================================
    // WORKSPACE
    // =========================================================

    private Node createWorkspace() {

        BorderPane workspace =
                new BorderPane();

        workspace.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        workspace.setTop(
                createTopBar()
        );

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setFitToHeight(
                true
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        workspace.setCenter(
                scroll
        );

        return workspace;
    }

    // =========================================================
    // TOP BAR
    // =========================================================

    private HBox createTopBar() {

        HBox top =
                new HBox(18);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        top.setPadding(
                new Insets(
                        24,
                        32,
                        18,
                        36
                )
        );

        top.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-border-color:#17241F;" +
                "-fx-border-width:0 0 1 0;"
        );

        // =====================================================
        // HEADING
        // =====================================================

        VBox heading =
                new VBox(4);

        title.setStyle(
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        subtitle.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:13px;"
        );

        heading.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // SPACER
        // =====================================================

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        // =====================================================
        // SEARCH
        // =====================================================

        TextField search =
                new TextField();

        search.setPromptText(
                "Search treks, travelers, brands..."
        );

        search.setPrefWidth(
                310
        );

        search.setPrefHeight(
                44
        );

        styleInput(
                search
        );

        // =====================================================
        // NOTIFICATION BUTTON
        // =====================================================

        Button notification =
                actionButton(
                        "◔",
                        CARD_2,
                        Color.web(TEXT)
                );

        notification.setPrefSize(
                44,
                44
        );

        notification.setCursor(
                Cursor.HAND
        );

        notification.setOnAction(
                e -> showNotificationView()
        );

        // =====================================================
        // PROFILE AVATAR
        // =====================================================

        Label avatar =
                label(
                        "A",
                        14,
                        WHITE,
                        true
                );

        StackPane avatarBox =
                new StackPane();

        avatarBox.setPrefSize(
                42,
                42
        );

        avatarBox.setMinSize(
                42,
                42
        );

        avatarBox.setMaxSize(
                42,
                42
        );

        avatarBox.setStyle(
                "-fx-background-color:" +
                ORANGE +
                ";" +
                "-fx-background-radius:50%;" +
                "-fx-cursor:hand;"
        );

        avatarBox.getChildren().add(
                avatar
        );

        // =====================================================
        // PROFILE USER INFO
        // =====================================================

        Label userName =
                label(
                        "Aniket",
                        12,
                        TEXT,
                        true
                );

        Label userRole =
                label(
                        "Organizer",
                        10,
                        MUTED,
                        false
                );

        VBox user =
                new VBox(
                        1,
                        userName,
                        userRole
                );

        // =====================================================
        // PROFILE WRAPPER
        // =====================================================

        HBox profile =
                new HBox(
                        9,
                        avatarBox,
                        user
                );

        profile.setAlignment(
                Pos.CENTER_LEFT
        );

        profile.setCursor(
                Cursor.HAND
        );

        profile.setOnMouseClicked(
                e -> showProfileView()
        );

        avatarBox.setOnMouseClicked(
                e -> showProfileView()
        );

        // =====================================================
        // TOP BAR CHILDREN
        // =====================================================

        top.getChildren().addAll(
                heading,
                spacer,
                search,
                notification,
                profile
        );

        return top;
    }

    // =========================================================
    // NOTIFICATION VIEW
    // =========================================================

    private void showNotificationView() {

        saveCurrentPage();

        title.setText(
                "Notifications"
        );

        subtitle.setText(
                "Recent organizer updates."
        );

        content.getChildren().setAll(
                new OrganizerNotificationView(this)
        );
    }

    // =========================================================
    // PROFILE VIEW
    // =========================================================

    private void showProfileView() {

        saveCurrentPage();

        title.setText(
                "Organizer Profile"
        );

        subtitle.setText(
                "View and manage your organizer account information."
        );

        content.getChildren().setAll(
                new OrganizerProfileView(this)
        );
    }

    // =========================================================
    // SAVE CURRENT PAGE
    // =========================================================

    private void saveCurrentPage() {

        previousView =
                content.getChildren().isEmpty()
                        ? null
                        : content.getChildren().get(0);

        previousTitle =
                title.getText();

        previousSubtitle =
                subtitle.getText();
    }

    // =========================================================
    // CLOSE TOP OVERLAY
    // =========================================================

    public void closeTopOverlay() {

        if (previousView != null) {

            title.setText(
                    previousTitle
            );

            subtitle.setText(
                    previousSubtitle
            );

            content.getChildren().setAll(
                    previousView
            );

            previousView = null;

            return;
        }

        showHome();
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(
            String page
    ) {

        switch (page) {

            case "Dashboard":
                showHome();
                break;

            case "My Treks":
                showMyTreks();
                break;

            case "Bookings":
                showBookings();
                break;

            case "Community":
                showCommunity();
                break;

            // =================================================
            // TRIP OPERATIONS
            // =================================================

            case "Trip Operations":
                showTripOperations();
                break;

            // =================================================
            // UNIFIED CHATS
            // =================================================

            case "Chats":
                showChats();
                break;

            case "Marketing & Brands":
                showMarketingBrands();
                break;

            case "Subscription":
                showSubscription();
                break;

            case "Analytics":
                showAnalytics();
                break;

            case "Settings":
                showSettings();
                break;

            case "Support":
                showSupport();
                break;

            case "Logout":
                showLogout();
                break;

            default:
                showHome();
                break;
        }
    }

    // =========================================================
    // HOME
    // =========================================================

    public void showHome() {

        setPage(
                "Dashboard",
                "Manage your adventures, community and partnerships.",
                new OrganizerHomeView(this)
        );
    }

    // =========================================================
    // CREATE TREK
    // =========================================================

    public void showCreateTrek() {

        setPage(
                "Create New Trek",
                "Create, upload images and publish your next adventure.",
                new CreateTrekView(this)
        );
    }

    // =========================================================
    // MY TREKS
    // =========================================================

    public void showMyTreks() {

        setPage(
                "My Treks",
                "Manage published and upcoming adventures.",
                new MyTreksView(this)
        );
    }

    // =========================================================
    // BOOKINGS
    // =========================================================

    public void showBookings() {

        setPage(
                "Bookings",
                "Manage confirmed travelers and payments.",
                new OrganizerBookingsView(this)
        );
    }

    // =========================================================
    // COMMUNITY
    // =========================================================

    public void showCommunity() {

        setPage(
                "Community",
                "Your community is created and managed by you.",
                new OrganizerCommunityView(this)
        );
    }

    // =========================================================
    // BRAND REQUESTS
    // =========================================================

    public void showRequests() {

        setPage(
                "Brand Requests",
                "Review sponsorship and collaboration requests from brands.",
                new BrandRequestsView(this)
        );
    }

    // =========================================================
    // CUSTOM NEGOTIATIONS
    // =========================================================

    public void showCustomNegotiations() {

        setPage(
                "Chats",
                "Private traveler conversations and custom trip negotiations.",
                new OrganizerChatsView(this)
        );
    }

    // =========================================================
    // CUSTOM REQUESTS
    // =========================================================

    public void showCustomRequests() {

        setPage(
                "Custom Requests",
                "Review requests and start private negotiations.",
                new CustomTripRequestsView(this)
        );
    }

    // =========================================================
    // FREELANCER PROFILE
    // =========================================================

    public void showFreelancerProfile() {

        setPage(
                "Freelancer Profile",
                "View freelancer profile, portfolio and professional details.",
                new FreelancerProfileView(this)
        );
    }

    // =========================================================
    // PRIVATE CHATS
    // =========================================================

    public void showPrivateChats() {

        setPage(
                "Chats",
                "Private conversations, custom trip negotiations and active trip groups.",
                new OrganizerChatsView(this)
        );
    }

    // =========================================================
    // ALL CHATS
    // =========================================================

    public void showChats() {

        setPage(
                "Chats",
                "Manage private conversations, active trip groups and public communities.",
                new OrganizerChatsView(this)
        );
    }

    // =========================================================
    // TRIP GROUPS
    // =========================================================

    public void showTripGroups() {

        setPage(
                "Trip Groups",
                "Manage groups created after confirmed bookings.",
                new TripGroupsView(this)
        );
    }

    // =========================================================
    // TRIP OPERATIONS
    // =========================================================

    public void showTripOperations() {

        setPage(
                "Trip Operations",
                "Manage active trips, explorers and custom trip requests.",
                new TripOperationsView(this)
        );
    }

    // =========================================================
    // TRIP OPERATIONS VIEW - COMPATIBILITY CALL
    // =========================================================

    public void showTripOperationsView() {
        showTripOperations();
    }

    // =========================================================
    // MARKETING & BRANDS
    // =========================================================

    public void showMarketingBrands() {

        setPage(
                "Marketing & Brands",
                "Create campaigns, discover brands and manage marketing partnerships.",
                new MarketingBrandsView(this)
        );
    }

    // =========================================================
    // BRAND PROFILE
    // =========================================================

    public void showBrandProfile(String brandName) {

        setPage(
                "Brand Profile",
                "View brand products, campaigns and partnership details.",
                new BrandProfileView(this, brandName)
        );
    }

    public void showBrandsPartners() {

        MarketingBrandsView view = new MarketingBrandsView(this);
        view.showBrandsSection();

        setPage(
                "Marketing & Brands",
                "Discover brands and manage marketing partnerships.",
                view
        );
    }

    // =========================================================
    // USER MANAGEMENT
    // =========================================================

    public void showUserManagement() {

        setPage(
                "Trip Operations",
                "Manage explorers and custom trip requests.",
                new UserManagementView(this)
        );
    }

    // =========================================================
    // CUSTOM TRIP CHAT
    // =========================================================

    public void showCustomTripChat(
            String traveler,
            String destination,
            String group,
            String budget,
            String status
    ) {

        setPage(
                "Chats",
                "Private custom trip negotiation with " + traveler + ".",
                new OrganizerChatsView(
                        this,
                        traveler,
                        destination,
                        group,
                        budget,
                        status
                )
        );
    }

    // =========================================================
    // BRANDS
    // =========================================================

    public void showBrands() {
        showMarketingBrands();
    }

    // =========================================================
    // PARTNERS
    // =========================================================

    public void showPartners() {
        showMarketingBrands();
    }

    // =========================================================
    // SUBSCRIPTION
    // =========================================================

    public void showSubscription() {

        setPage(
                "Subscription",
                "Manage your Organizer subscription.",
                new SubscriptionView(this)
        );
    }

    // =========================================================
    // ANALYTICS
    // =========================================================

    public void showAnalytics() {

        setPage(
                "Analytics",
                "Track your organizer business performance.",
                new OrganizerAnalyticsView(this)
        );
    }

    // =========================================================
    // SETTINGS
    // =========================================================

    public void showSettings() {

        setPage(
                "Settings",
                "Manage your organizer account, preferences and workspace settings.",
                new OrganizerSettingsView(this)
        );
    }

    // =========================================================
    // SUPPORT
    // =========================================================

    public void showSupport() {

        setPage(
                "Support",
                "Get help, contact YatraSetu support and find useful resources.",
                new OrganizerSupportView(this)
        );
    }

    // =========================================================
    // LOGOUT
    // =========================================================

    public void showLogout() {

        /*
         * Logout navButtons मध्ये नाही.
         *
         * त्यामुळे Logout click केल्यावर
         * Dashboard / Community / Brands / Partners
         * इत्यादींचा orange active state बदलत नाही.
         */

        title.setText(
                "Logout"
        );

        subtitle.setText(
                "Sign out from your organizer account."
        );

        content.getChildren().setAll(
                new OrganizerLogoutView(this)
        );
    }

    // =========================================================
    // SET PAGE
    // =========================================================

    private void setPage(
            String page,
            String sub,
            Node view
    ) {

        title.setText(
                page
        );

        subtitle.setText(
                sub
        );

        // =====================================================
        // ACTIVE SIDEBAR
        // =====================================================

        for (
                Map.Entry<String, Button> entry :
                navButtons.entrySet()
        ) {

            boolean active =
                    entry.getKey().equals(page);

            applyNavStyle(
                    entry.getValue(),
                    active
            );
        }

        content.getChildren().setAll(
                view
        );

        // Previous overlay state clear
        previousView = null;
    }

    // =========================================================
    // NAV STYLE
    // =========================================================

    private void applyNavStyle(
            Button button,
            boolean active
    ) {

        if (active) {

            button.setStyle(
                    "-fx-background-color:" +
                    ORANGE +
                    ";" +
                    "-fx-background-radius:10;" +
                    "-fx-border-color:" +
                    ORANGE_LIGHT +
                    ";" +
                    "-fx-border-width:0 4 0 0;" +
                    "-fx-border-radius:10;" +
                    "-fx-cursor:hand;"
            );

        } else {

            button.setStyle(
                    "-fx-background-color:transparent;" +
                    "-fx-background-radius:10;" +
                    "-fx-border-color:transparent;" +
                    "-fx-border-width:0;" +
                    "-fx-cursor:hand;"
            );
        }
    }

    // =========================================================
    // LABEL
    // =========================================================

    public static Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:" +
                color +
                ";" +
                "-fx-font-size:" +
                size +
                "px;" +
                (
                        bold
                                ? "-fx-font-weight:bold;"
                                : ""
                )
        );

        label.setWrapText(
                true
        );

        return label;
    }

    // =========================================================
    // PAGE
    // =========================================================

    public static VBox page() {

        VBox root =
                new VBox(18);

        root.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        return root;
    }

    // =========================================================
    // CARD
    // =========================================================

    public static VBox card() {

        VBox box =
                new VBox(14);

        box.setPadding(
                new Insets(18)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:18;"
        );

        return box;
    }

    // =========================================================
    // PRIMARY BUTTON
    // =========================================================

    public static Button primaryButton(
            String text
    ) {

        Button button =
                actionButton(
                        text,
                        ORANGE,
                        Color.WHITE
                );

        addOrangeHover(
                button
        );

        return button;
    }

    // =========================================================
    // OUTLINE BUTTON
    // =========================================================

    public static Button outlineButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + ORANGE + ";" +
                "-fx-border-color:" + ORANGE + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        addOrangeHover(
                button
        );

        return button;
    }

    // =========================================================
    // ACTION BUTTON
    // =========================================================

    public static Button actionButton(
            String text,
            String background,
            Color foreground
    ) {

        Button button =
                new Button(text);

        button.setStyle(
                "-fx-background-color:" +
                background +
                ";" +
                "-fx-text-fill:" +
                colorString(foreground) +
                ";" +
                "-fx-background-radius:10;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // ORANGE HOVER
    // =========================================================

    private static void addOrangeHover(
            Button button
    ) {

        String normal =
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + ORANGE + ";" +
                "-fx-border-color:" + ORANGE + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;";

        String hover =
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-text-fill:#FFFFFF;" +
                "-fx-border-color:" + ORANGE_LIGHT + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;";

        button.setStyle(
                normal
        );

        button.setOnMouseEntered(
                e -> button.setStyle(
                        hover
                )
        );

        button.setOnMouseExited(
                e -> button.setStyle(
                        normal
                )
        );

        button.setOnMousePressed(
                e -> button.setStyle(
                        hover
                )
        );

        button.setOnMouseReleased(
                e -> {

                    if (button.isHover()) {

                        button.setStyle(
                                hover
                        );

                    } else {

                        button.setStyle(
                                normal
                        );
                    }
                }
        );
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    public static VBox statCard(
            String title,
            String value,
            String sub
    ) {

        VBox c =
                card();

        c.setPrefWidth(
                210
        );

        c.getChildren().addAll(

                label(
                        title,
                        10,
                        MUTED,
                        true
                ),

                label(
                        value,
                        28,
                        TEXT,
                        true
                ),

                label(
                        sub,
                        11,
                        MUTED,
                        false
                )
        );

        return c;
    }

    // =========================================================
    // SECTION TITLE
    // =========================================================

    public static VBox sectionTitle(
            String title,
            String sub
    ) {

        return new VBox(
                4,

                label(
                        title,
                        21,
                        TEXT,
                        true
                ),

                label(
                        sub,
                        12,
                        MUTED,
                        false
                )
        );
    }

    // =========================================================
    // IMAGE
    // =========================================================

    public static ImageView image(
            String path,
            double width,
            double height
    ) {

        InputStream input =
                OrganizerDashboard.class
                        .getResourceAsStream(path);

        if (input == null) {

            return new ImageView();
        }

        Image image =
                new Image(input);

        ImageView view =
                new ImageView(image);

        view.setFitWidth(
                width
        );

        view.setFitHeight(
                height
        );

        view.setPreserveRatio(
                true
        );

        view.setSmooth(
                true
        );

        return view;
    }

    // =========================================================
    // TRIP IMAGE
    // =========================================================

    public static StackPane tripImage(
            String path,
            double width,
            double height
    ) {

        StackPane wrapper =
                new StackPane();

        wrapper.setPrefSize(
                width,
                height
        );

        InputStream input =
                OrganizerDashboard.class
                        .getResourceAsStream(path);

        if (input == null) {

            wrapper.getChildren().add(
                    label(
                            "IMAGE NOT FOUND",
                            11,
                            MUTED,
                            true
                    )
            );

            wrapper.setStyle(
                    "-fx-background-color:#172B21;" +
                    "-fx-background-radius:14;"
            );

            return wrapper;
        }

        ImageView view =
                new ImageView(
                        new Image(input)
                );

        view.setFitWidth(
                width
        );

        view.setFitHeight(
                height
        );

        view.setPreserveRatio(
                false
        );

        wrapper.getChildren().add(
                view
        );

        return wrapper;
    }

    // =========================================================
    // INPUT STYLE
    // =========================================================

    public static String inputStyle() {

        return
                "-fx-background-color:" +
                CARD_2 +
                ";" +
                "-fx-text-fill:" +
                TEXT +
                ";" +
                "-fx-prompt-text-fill:" +
                MUTED +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-padding:10 13;";
    }

    // =========================================================
    // STYLE INPUT
    // =========================================================

    private void styleInput(
            TextInputControl input
    ) {

        input.setStyle(
                inputStyle()
        );
    }

    // =========================================================
    // COLOR STRING
    // =========================================================

    private static String colorString(
            Color color
    ) {

        return color
                .toString()
                .replace(
                        "0x",
                        "#"
                );
    }

    // =========================================================
    // PADDING
    // =========================================================

    private static VBox padded(
            Node node,
            double top,
            double right,
            double bottom,
            double left
    ) {

        VBox box =
                new VBox(node);

        box.setPadding(
                new Insets(
                        top,
                        right,
                        bottom,
                        left
                )
        );

        return box;
    }

    // =========================================================
    // SIMPLE ALERT
    // =========================================================

    private void showSimpleAlert(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                title
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }
}