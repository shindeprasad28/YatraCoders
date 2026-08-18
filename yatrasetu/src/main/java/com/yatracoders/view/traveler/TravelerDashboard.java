package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TravelerDashboard extends BorderPane {

    // =========================================================
    // COLORS
    // =========================================================

    public static final String BG = "#050B09";
    public static final String SIDEBAR = "#071B14";
    public static final String CARD = "#0B241B";
    public static final String CARD_2 = "#0E2B21";
    public static final String BORDER = "#164B38";

    public static final String GREEN = "#A4D900";
    public static final String GREEN_BRIGHT = "#39E86A";

    public static final String ORANGE = "#FF841D";
    public static final String ORANGE_LIGHT = "#FF9A43";

    public static final String WHITE = "#F5F4EE";
    public static final String TEXT = "#D7D4C9";
    public static final String MUTED = "#8A9A92";

    private final StackPane content = new StackPane();

    private Label pageTitle;

    // =========================================================
    // ACTIVE SIDEBAR BUTTON
    // =========================================================

    private Button activeButton;

    private Button dashboardButton;
    private Button exploreButton;
    private Button bookingsButton;
    private Button marketplaceButton;
    private Button communityButton;

    private Button aiButton;
    private Button settingsButton;
    private Button supportButton;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public TravelerDashboard() {

        setStyle(
                "-fx-background-color:" + BG + ";"
        );

        buildSidebar();
        buildMain();

        showDashboard();

        // Dashboard default active
        setActiveButton(dashboardButton);
    }

    // =========================================================
    // MAIN
    // =========================================================

    private void buildMain() {

        VBox main = new VBox();

        main.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        Node topBar = createTopBar();

        /*
         * Content area itself doesn't scroll.
         * Every page which needs scrolling provides its own ScrollPane.
         */

        content.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        content.setPadding(
                Insets.EMPTY
        );

        main.getChildren().addAll(
                topBar,
                content
        );

        VBox.setVgrow(
                content,
                Priority.ALWAYS
        );

        setCenter(main);
    }

    // =========================================================
    // SIDEBAR
    // =========================================================

    private void buildSidebar() {

        VBox sidebar = new VBox(8);

        sidebar.setPrefWidth(245);
        sidebar.setMinWidth(245);
        sidebar.setMaxWidth(245);

        sidebar.setPadding(
                new Insets(30, 16, 20, 16)
        );

        sidebar.setStyle(
                "-fx-background-color:" + SIDEBAR + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:0 1 0 0;"
        );

        // -----------------------------------------------------
        // LOGO
        // -----------------------------------------------------

        ImageView logo = loadImage(
                "/assets/images/logo-yt.png",
                200,
                300
        );

        VBox brand = new VBox(3);

        Label brandName = new Label(
                "YatraSetu"
        );

        brandName.setFont(
                Font.font(
                        "System",
                        FontWeight.BOLD,
                        22
                )
        );

        brandName.setTextFill(
                Color.web(WHITE)
        );

        Label tagline = new Label(
                "Let's Explore Together"
        );

        tagline.setFont(
                Font.font(
                        "System",
                        11
                )
        );

        tagline.setTextFill(
                Color.web(MUTED)
        );

        brand.getChildren().addAll(
                brandName,
                tagline
        );

        VBox logoBox = new VBox(
                2,
                logo
        );

        logoBox.setPadding(
                new Insets(0, 0, 32, 10)
        );

        sidebar.getChildren().add(
                logoBox
        );

        // -----------------------------------------------------
        // TRAVEL
        // -----------------------------------------------------

        sidebar.getChildren().add(
                sectionLabel("TRAVEL")
        );

        dashboardButton =
                navButton("⌂", "Dashboard");

        exploreButton =
                navButton("⌕", "Explore");

        bookingsButton =
                navButton("▣", "My Bookings");

        marketplaceButton =
                navButton("▣", "Marketplace");

        communityButton =
                navButton("◎", "Community");

        dashboardButton.setOnAction(
                e -> {
                    setActiveButton(dashboardButton);
                    showDashboard();
                }
        );

        exploreButton.setOnAction(
                e -> {
                    setActiveButton(exploreButton);
                    showExplore();
                }
        );

        bookingsButton.setOnAction(
                e -> {
                    setActiveButton(bookingsButton);
                    showBookings();
                }
        );

        marketplaceButton.setOnAction(
                e -> {
                    setActiveButton(marketplaceButton);
                    showMarketplace();
                }
        );

        communityButton.setOnAction(
                e -> {
                    setActiveButton(communityButton);
                    showCommunity();
                }
        );

        sidebar.getChildren().addAll(
                dashboardButton,
                exploreButton,
                bookingsButton,
                marketplaceButton,
                communityButton
        );

        // -----------------------------------------------------
        // SPACER
        // -----------------------------------------------------

        Region spacer = new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        sidebar.getChildren().add(
                spacer
        );

        // -----------------------------------------------------
        // PLAN & SUPPORT
        // -----------------------------------------------------

        sidebar.getChildren().add(
                sectionLabel("PLAN & SUPPORT")
        );

        aiButton =
                navButton("✦", "AI Assistant");

        settingsButton =
                navButton("⚙", "Settings");

        supportButton =
                navButton("?", "Support");

        aiButton.setOnAction(
                e -> {
                    setActiveButton(aiButton);
                    showAI();
                }
        );

        settingsButton.setOnAction(
                e -> {
                    setActiveButton(settingsButton);
                    showSettings();
                }
        );

        supportButton.setOnAction(
                e -> {
                    setActiveButton(supportButton);
                    showSupport();
                }
        );

        sidebar.getChildren().addAll(
                aiButton,
                settingsButton,
                supportButton
        );

        // -----------------------------------------------------
        // PROFILE
        // -----------------------------------------------------

        VBox profile = new VBox(4);

        Label traveler = new Label(
                "Traveler"
        );

        traveler.setFont(
                Font.font(
                        "System",
                        FontWeight.BOLD,
                        14
                )
        );

        traveler.setTextFill(
                Color.web(WHITE)
        );

        Label account = new Label(
                "●  Explorer account"
        );

        account.setFont(
                Font.font(
                        "System",
                        11
                )
        );

        account.setTextFill(
                Color.web(GREEN_BRIGHT)
        );

        profile.getChildren().addAll(
                traveler,
                account
        );

        profile.setPadding(
                new Insets(15)
        );

        profile.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:16;" +
                "-fx-background-radius:16;"
        );

        sidebar.getChildren().add(
                profile
        );

        setLeft(sidebar);
    }

    // =========================================================
    // SECTION LABEL
    // =========================================================

    private Label sectionLabel(
            String text
    ) {

        Label label =
                new Label(text);

        label.setFont(
                Font.font(
                        "System",
                        FontWeight.BOLD,
                        10
                )
        );

        label.setTextFill(
                Color.web("#6B9B88")
        );

        label.setPadding(
                new Insets(0, 10, 8, 10)
        );

        return label;
    }

    // =========================================================
    // NAV BUTTON
    // =========================================================

    private Button navButton(
            String icon,
            String text
    ) {

        Label iconLabel =
                new Label(icon);

        iconLabel.setFont(
                Font.font(
                        "System",
                        20
                )
        );

        iconLabel.setMinWidth(28);

        iconLabel.setTextFill(
                Color.web("#A8C2B8")
        );

        Label textLabel =
                new Label(text);

        textLabel.setFont(
                Font.font(
                        "System",
                        15
                )
        );

        textLabel.setTextFill(
                Color.web(TEXT)
        );

        HBox box =
                new HBox(
                        10,
                        iconLabel,
                        textLabel
                );

        box.setAlignment(
                Pos.CENTER_LEFT
        );

        Button button =
                new Button();

        button.setGraphic(box);

        button.setMaxWidth(
                Double.MAX_VALUE
        );

        button.setPrefHeight(50);

        button.setAlignment(
                Pos.CENTER_LEFT
        );

        String normalStyle =
                "-fx-background-color:transparent;" +
                "-fx-background-radius:12;" +
                "-fx-border-color:transparent;" +
                "-fx-padding:8 12;" +
                "-fx-cursor:hand;";

        String hoverStyle =
                "-fx-background-color:" + CARD_2 + ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-padding:8 12;" +
                "-fx-cursor:hand;";

        button.setStyle(
                normalStyle
        );

        // -----------------------------------------------------
        // HOVER
        // -----------------------------------------------------

        button.setOnMouseEntered(
                e -> {

                    if (button != activeButton) {

                        button.setStyle(
                                hoverStyle
                        );
                    }
                }
        );

        button.setOnMouseExited(
                e -> {

                    if (button != activeButton) {

                        button.setStyle(
                                normalStyle
                        );
                    }
                }
        );

        return button;
    }

    // =========================================================
    // SET ACTIVE SIDEBAR BUTTON
    // =========================================================

    private void setActiveButton(
            Button newActiveButton
    ) {

        // -----------------------------------------------------
        // Remove old active state
        // -----------------------------------------------------

        if (activeButton != null) {

            resetNavButton(
                    activeButton
            );
        }

        // -----------------------------------------------------
        // Set new active
        // -----------------------------------------------------

        activeButton =
                newActiveButton;

        if (activeButton == null) {
            return;
        }

        activeButton.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" + ORANGE_LIGHT + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:12;" +
                "-fx-padding:8 12;" +
                "-fx-cursor:hand;"
        );

        // Make icon + text white
        if (activeButton.getGraphic() instanceof HBox box) {

            for (Node child : box.getChildren()) {

                if (child instanceof Label label) {

                    label.setTextFill(
                            Color.web("#FFFFFF")
                    );
                }
            }
        }
    }

    // =========================================================
    // RESET NAV BUTTON
    // =========================================================

    private void resetNavButton(
            Button button
    ) {

        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background-radius:12;" +
                "-fx-border-color:transparent;" +
                "-fx-padding:8 12;" +
                "-fx-cursor:hand;"
        );

        if (button.getGraphic() instanceof HBox box) {

            for (Node child : box.getChildren()) {

                if (child instanceof Label label) {

                    String text =
                            label.getText();

                    // First label = icon
                    if (text != null &&
                            text.length() <= 2) {

                        label.setTextFill(
                                Color.web("#A8C2B8")
                        );

                    } else {

                        label.setTextFill(
                                Color.web(TEXT)
                        );
                    }
                }
            }
        }
    }

    // =========================================================
    // TOP BAR
    // =========================================================

    private Node createTopBar() {

        HBox bar =
                new HBox();

        bar.setPadding(
                new Insets(
                        28,
                        30,
                        22,
                        30
                )
        );

        bar.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox titleBox =
                new VBox(4);

        pageTitle =
                new Label(
                        "Good to see you again, Rohan"
                );

        pageTitle.setFont(
                Font.font(
                        "System",
                        FontWeight.BOLD,
                        25
                )
        );

        pageTitle.setTextFill(
                Color.web(WHITE)
        );

        Label stats =
                new Label(
                        "Trips: 12   •   Elevation Gained: 4,500m   •   Next Trip: in 3 days"
                );

        stats.setFont(
                Font.font(
                        "System",
                        13
                )
        );

        stats.setTextFill(
                Color.web(MUTED)
        );

        titleBox.getChildren().addAll(
                pageTitle,
                stats
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        TextField search =
                new TextField();

        search.setPromptText(
                "Search..."
        );

        search.setPrefWidth(275);
        search.setPrefHeight(44);

        search.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:24;" +
                "-fx-border-color:#4C443C;" +
                "-fx-border-radius:24;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:#7D8983;" +
                "-fx-padding:0 18;"
        );

        Button notification =
                new Button("♧");

        notification.setPrefSize(
                46,
                46
        );

        notification.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:50;" +
                "-fx-border-color:#4C443C;" +
                "-fx-border-radius:50;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:20;" +
                "-fx-cursor:hand;"
        );

        Circle online =
                new Circle(
                        4,
                        Color.web(ORANGE)
                );

        StackPane notificationBox =
                new StackPane(
                        notification,
                        online
                );

        StackPane.setAlignment(
                online,
                Pos.TOP_RIGHT
        );

        StackPane.setMargin(
                online,
                new Insets(
                        8,
                        5,
                        0,
                        0
                )
        );

        bar.getChildren().addAll(
                titleBox,
                spacer,
                search,
                new Region(),
                notificationBox
        );

        return bar;
    }

    // =========================================================
    // DASHBOARD
    // =========================================================

    private void showDashboard() {

        pageTitle.setText(
                "Good to see you again, Rohan"
        );

        content.getChildren().setAll(
                createDashboard()
        );
    }

    // =========================================================
    // DASHBOARD WITH SCROLL
    // =========================================================

    private ScrollPane createDashboard() {

        VBox root =
                new VBox(28);

        root.setPadding(
                new Insets(
                        0,
                        10,
                        40,
                        10
                )
        );

        root.setFillWidth(true);

        // =====================================================
        // HERO
        // =====================================================

        HBox hero =
                new HBox(35);

        hero.setPadding(
                new Insets(30)
        );

        hero.setAlignment(
                Pos.CENTER_LEFT
        );

        hero.setMaxWidth(
                Double.MAX_VALUE
        );

        hero.setStyle(
                cardStyle()
        );
        

        VBox heroText =
                new VBox(13);

        Label small =
                label(
                        "GOOD TO SEE YOU AGAIN",
                        12,
                        GREEN_BRIGHT,
                        true
                );

        Label heading =
                label(
                        "Ready for your\nnext adventure?",
                        34,
                        WHITE,
                        true
                );

        Label description =
                label(
                        "Discover hidden trails, connect with travelers and plan unforgettable journeys.",
                        14,
                        MUTED,
                        false
                );

        Button explore =
                primaryButton(
                        "Explore Trips  →"
                );

        explore.setOnAction(
                e -> {
                    setActiveButton(exploreButton);
                    showExplore();
                }
        );

        heroText.getChildren().addAll(
                small,
                heading,
                description,
                explore
        );

        ImageView heroImage =
                loadImage(
                        "/assets/images/rajmachi.jpeg",
                        420,
                        205
                );

        heroImage.setPreserveRatio(
                false
        );

        StackPane imagePane =
                new StackPane(
                        heroImage
                );

        imagePane.setPrefSize(
                420,
                205
        );

        imagePane.setMinSize(
                320,
                180
        );

        hero.getChildren().addAll(
                heroText,
                imagePane
        );

        HBox.setHgrow(
                heroText,
                Priority.ALWAYS
        );

        // =====================================================
        // STATS
        // =====================================================

        HBox stats =
                new HBox(18);

        stats.setFillHeight(true);

        stats.getChildren().addAll(
                statCard(
                        "12",
                        "Trips Completed"
                ),
                statCard(
                        "4",
                        "Upcoming Trips"
                ),
                statCard(
                        "18",
                        "Saved Places"
                ),
                statCard(
                        "26",
                        "Community Posts"
                )
        );

        // =====================================================
        // LOWER GRID
        // =====================================================

        HBox lower =
                new HBox(22);

        lower.setFillHeight(true);

        VBox left =
                new VBox(25);

        HBox.setHgrow(
                left,
                Priority.ALWAYS
        );

        VBox upcoming =
                createUpcomingCard();

        VBox recommendations =
                createRecommendations();

        left.getChildren().addAll(
                upcoming,
                recommendations
        );

        VBox right =
                new VBox(22);

        VBox weather =
                createWeatherCard();

        VBox checklist =
                createChecklist();

        right.getChildren().addAll(
                weather,
                checklist
        );

        right.setPrefWidth(330);
        right.setMinWidth(300);

        lower.getChildren().addAll(
                left,
                right
        );

        // =====================================================
        // EXTRA DASHBOARD SECTION
        // =====================================================

        VBox travelInsights =
                createTravelInsights();

        // =====================================================
        // ADD EVERYTHING
        // =====================================================

        root.getChildren().addAll(
                hero,
                stats,
                lower,
                travelInsights
        );

        // =====================================================
        // SCROLL PANE
        // =====================================================

        ScrollPane scroll =
                new ScrollPane();

        scroll.setContent(
                root
        );

        scroll.setFitToWidth(
                true
        );

        scroll.setFitToHeight(
                false
        );

        scroll.setPannable(
                false
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setMaxWidth(
                Double.MAX_VALUE
        );

        scroll.setMaxHeight(
                Double.MAX_VALUE
        );

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        return scroll;
    }

    // =========================================================
    // EXTRA TRAVEL INSIGHTS
    // =========================================================

    private VBox createTravelInsights() {

        VBox root =
                new VBox(15);

        Label title =
                label(
                        "TRAVEL INSIGHTS",
                        13,
                        WHITE,
                        true
                );

        HBox cards =
                new HBox(18);

        cards.getChildren().addAll(
                insightCard(
                        "↗",
                        "Best Season",
                        "Monsoon",
                        "Perfect for waterfalls & green trails"
                ),
                insightCard(
                        "⌖",
                        "Favorite Region",
                        "Sahyadri",
                        "18 saved destinations"
                ),
                insightCard(
                        "★",
                        "Adventure Level",
                        "Explorer",
                        "12 successful adventures"
                )
        );

        root.getChildren().addAll(
                title,
                cards
        );

        return root;
    }

    private VBox insightCard(
            String icon,
            String title,
            String value,
            String subtitle
    ) {

        VBox box =
                new VBox(9);

        Label iconLabel =
                label(
                        icon,
                        22,
                        GREEN_BRIGHT,
                        true
                );

        Label titleLabel =
                label(
                        title,
                        11,
                        MUTED,
                        false
                );

        Label valueLabel =
                label(
                        value,
                        17,
                        WHITE,
                        true
                );

        Label subtitleLabel =
                label(
                        subtitle,
                        11,
                        MUTED,
                        false
                );

        box.getChildren().addAll(
                iconLabel,
                titleLabel,
                valueLabel,
                subtitleLabel
        );

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                cardStyle()
        );

        HBox.setHgrow(
                box,
                Priority.ALWAYS
        );

        return box;
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    private VBox statCard(
            String value,
            String title
    ) {

        VBox box =
                new VBox(8);

        Label number =
                label(
                        value,
                        27,
                        GREEN_BRIGHT,
                        true
                );

        Label text =
                label(
                        title,
                        12,
                        MUTED,
                        false
                );

        box.getChildren().addAll(
                number,
                text
        );

        box.setPadding(
                new Insets(22)
        );

        box.setMinHeight(
                100
        );

        box.setStyle(
                cardStyle()
        );

        HBox.setHgrow(
                box,
                Priority.ALWAYS
        );

        return box;
    }

    // =========================================================
    // UPCOMING
    // =========================================================

    private VBox createUpcomingCard() {

        VBox box =
                new VBox(20);

        Label heading =
                label(
                        "UPCOMING ADVENTURE",
                        13,
                        WHITE,
                        true
                );

        HBox trip =
                new HBox(22);

        ImageView image =
                loadImage(
                        "/assets/images/harihar.jpeg",
                        275,
                        165
                );

        VBox details =
                new VBox(10);

        Label name =
                label(
                        "Harihar Fort Trek",
                        23,
                        WHITE,
                        true
                );

        Label date =
                label(
                        "Saturday, 24 August   •   2 Days",
                        13,
                        MUTED,
                        false
                );

        Label location =
                label(
                        "⌖  Nashik, Maharashtra",
                        13,
                        TEXT,
                        false
                );

        Label countdown =
                label(
                        "2 DAYS TO GO",
                        13,
                        ORANGE_LIGHT,
                        true
                );

        Button detailsButton =
                outlineButton(
                        "View Trip Details"
                );

        detailsButton.setOnAction(
                e -> showTripDetails()
        );

        details.getChildren().addAll(
                name,
                date,
                location,
                countdown,
                detailsButton
        );

        trip.getChildren().addAll(
                image,
                details
        );

        box.getChildren().addAll(
                heading,
                trip
        );

        box.setPadding(
                new Insets(25)
        );

        box.setStyle(
                cardStyle()
        );

        return box;
    }

    // =========================================================
    // RECOMMENDATIONS
    // =========================================================

    private VBox createRecommendations() {

        VBox root =
                new VBox(15);

        HBox header =
                new HBox();

        Label title =
                label(
                        "RECOMMENDED FOR YOU",
                        13,
                        WHITE,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label viewAll =
                label(
                        "View all →",
                        13,
                        GREEN,
                        true
                );

        header.getChildren().addAll(
                title,
                spacer,
                viewAll
        );

        HBox cards =
                new HBox(18);

        cards.getChildren().addAll(
                recommendation(
                        "/assets/images/rajmachi.jpeg",
                        "Rajmachi Night Trek",
                        "₹1,499"
                ),
                recommendation(
                        "/assets/images/konkan.jpeg",
                        "Konkan Coastal Camp",
                        "₹2,199"
                ),
                recommendation(
                        "/assets/images/harihar.jpeg",
                        "Harihar Monsoon Trek",
                        "₹1,299"
                )
        );

        root.getChildren().addAll(
                header,
                cards
        );

        return root;
    }

    private VBox recommendation(
            String imagePath,
            String name,
            String price
    ) {

        VBox card =
                new VBox();

        ImageView image =
                loadImage(
                        imagePath,
                        180,
                        115
                );

        Label n =
                label(
                        name,
                        14,
                        WHITE,
                        true
                );

        Label p =
                label(
                        price,
                        13,
                        ORANGE_LIGHT,
                        true
                );

        VBox info =
                new VBox(
                        7,
                        n,
                        p
                );

        info.setPadding(
                new Insets(12)
        );

        card.getChildren().addAll(
                image,
                info
        );

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:14;" +
                "-fx-background-radius:14;"
        );

        return card;
    }

    // =========================================================
    // WEATHER
    // =========================================================

    private VBox createWeatherCard() {

        VBox box =
                new VBox(15);

        Label title =
                label(
                        "TRIP WEATHER",
                        13,
                        WHITE,
                        true
                );

        Label place =
                label(
                        "Nashik • Maharashtra",
                        12,
                        MUTED,
                        false
                );

        Label temp =
                label(
                        "27°",
                        44,
                        WHITE,
                        true
                );

        Label condition =
                label(
                        "☀  Mostly Sunny",
                        13,
                        GREEN_BRIGHT,
                        true
                );

        HBox stats =
                new HBox(28);

        VBox humidity =
                new VBox(
                        3,
                        label(
                                "Humidity",
                                10,
                                MUTED,
                                false
                        ),
                        label(
                                "64%",
                                12,
                                WHITE,
                                true
                        )
                );

        VBox wind =
                new VBox(
                        3,
                        label(
                                "Wind",
                                10,
                                MUTED,
                                false
                        ),
                        label(
                                "12 km/h",
                                12,
                                WHITE,
                                true
                        )
                );

        stats.getChildren().addAll(
                humidity,
                wind
        );

        box.getChildren().addAll(
                title,
                place,
                temp,
                condition,
                stats
        );

        box.setPadding(
                new Insets(25)
        );

        box.setStyle(
                cardStyle()
        );

        return box;
    }

    // =========================================================
    // CHECKLIST
    // =========================================================

    private VBox createChecklist() {

        VBox box =
                new VBox(13);

        Label title =
                label(
                        "ESSENTIAL CHECKLIST",
                        13,
                        WHITE,
                        true
                );

        String[] items = {
                "✓  Trekking Shoes",
                "✓  Water Bottle",
                "✓  Rain Jacket",
                "✓  Headlamp",
                "✓  First Aid Kit"
        };

        box.getChildren().add(
                title
        );

        for (String item : items) {

            Label l =
                    label(
                            item,
                            13,
                            GREEN_BRIGHT,
                            false
                    );

            box.getChildren().add(
                    l
            );
        }

        box.setPadding(
                new Insets(25)
        );

        box.setStyle(
                cardStyle()
        );

        return box;
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void showExplore() {

        pageTitle.setText(
                "Explore"
        );

        content.getChildren().setAll(
                new ExploreView(
                        this::showTripDetails
                )
        );
    }

    private void showBookings() {

        pageTitle.setText(
                "My Bookings"
        );

        content.getChildren().setAll(
                new MyBookingsView(
                        this::showTripDetails
                )
        );
    }

    private void showMarketplace() {

        pageTitle.setText(
                "Adventure Gear Marketplace"
        );

        content.getChildren().setAll(
                new MarketplaceView()
        );
    }

    private void showCommunity() {

        pageTitle.setText(
                "Traveler Community"
        );

        content.getChildren().setAll(
                new CommunityView()
        );
    }

    private void showAI() {

        pageTitle.setText(
                "AI Travel Assistant"
        );

        content.getChildren().setAll(
                new AIAssistantView()
        );
    }

    private void showSettings() {

        pageTitle.setText(
                "Settings"
        );

        content.getChildren().setAll(
                new SettingsView()
        );
    }

    private void showSupport() {

        pageTitle.setText(
                "Support Center"
        );

        content.getChildren().setAll(
                new SupportView()
        );
    }

    private void showTripDetails() {

        pageTitle.setText(
                "Trip Details"
        );

        content.getChildren().setAll(
                new TripDetailsView(
                        this::showBookings,
                        this::showExplore
                )
        );
    }

    // =========================================================
    // LABEL HELPER
    // =========================================================

    public static Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label l =
                new Label(text);

        l.setFont(
                Font.font(
                        "System",
                        bold
                                ? FontWeight.BOLD
                                : FontWeight.NORMAL,
                        size
                )
        );

        l.setTextFill(
                Color.web(color)
        );

        l.setWrapText(
                true
        );

        return l;
    }

    // =========================================================
    // PRIMARY BUTTON
    // =========================================================

    public static Button primaryButton(
            String text
    ) {

        Button b =
                new Button(text);

        b.setPrefHeight(
                48
        );

        b.setPadding(
                new Insets(
                        0,
                        23,
                        0,
                        23
                )
        );

        b.setFont(
                Font.font(
                        "System",
                        FontWeight.BOLD,
                        13
                )
        );

        String normal =
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-background-radius:12;" +
                "-fx-text-fill:white;" +
                "-fx-cursor:hand;";

        String hover =
                "-fx-background-color:" + ORANGE_LIGHT + ";" +
                "-fx-background-radius:12;" +
                "-fx-text-fill:white;" +
                "-fx-cursor:hand;";

        b.setStyle(
                normal
        );

        b.setOnMouseEntered(
                e -> b.setStyle(hover)
        );

        b.setOnMouseExited(
                e -> b.setStyle(normal)
        );

        return b;
    }

    // =========================================================
    // OUTLINE BUTTON
    // =========================================================

    public static Button outlineButton(
            String text
    ) {

        Button b =
                new Button(text);

        b.setPrefHeight(
                43
        );

        b.setPadding(
                new Insets(
                        0,
                        18,
                        0,
                        18
                )
        );

        b.setFont(
                Font.font(
                        "System",
                        FontWeight.BOLD,
                        12
                )
        );

        b.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-border-color:" + GREEN_BRIGHT + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-text-fill:" + GREEN_BRIGHT + ";" +
                "-fx-cursor:hand;"
        );

        return b;
    }

    // =========================================================
    // CARD STYLE
    // =========================================================

    public static String cardStyle() {

        return
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:18;" +
                "-fx-background-radius:18;";
    }

    // =========================================================
    // IMAGE LOADER
    // =========================================================

    public static ImageView loadImage(
            String path,
            double width,
            double height
    ) {

        try {

            var stream =
                    TravelerDashboard.class
                            .getResourceAsStream(path);

            if (stream == null) {

                System.out.println(
                        "IMAGE NOT FOUND: " + path
                );

                return new ImageView();
            }

            Image image =
                    new Image(stream);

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

            return view;

        } catch (Exception e) {

            e.printStackTrace();

            return new ImageView();
        }
    }
}