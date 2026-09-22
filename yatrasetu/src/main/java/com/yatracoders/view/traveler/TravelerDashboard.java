package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;


import com.yatracoders.model.Booking;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.Trip;
import com.yatracoders.dao.BookingDao;
import com.yatracoders.dao.TripDao;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TravelerDashboard {

    // =========================================================
    // COLORS
    // =========================================================

    public static final String BG = "#050B09";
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

    private Scene scene;
    private Runnable dashboardCallback;

    // =========================================================
    // CURRENT USER
    // =========================================================

    private LoggedInUser getCurrentUser() {
        return Login.getCurrentUser();
    }

    private String getTravelerName() {

        LoggedInUser user = getCurrentUser();

        if (user == null ||
                user.getDisplayName() == null ||
                user.getDisplayName().trim().isEmpty()) {

            return "Traveler";
        }

        return user.getDisplayName().trim();
    }

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getTravelerDashboardScene(Runnable callBackScene) {

        this.dashboardCallback = callBackScene;

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(this::navigate);

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        pageRoot.setLeft(
                new Sidebar().createSidebar(
                        sceneHolder,
                        "Traveler",
                        "Dashboard"
                )
        );

        pageRoot.setTop(
                new TopBar().createTopBar(
                        sceneHolder,
                        "Dashboard",
                        "Welcome, " + getTravelerName()
                                + " • Your next adventure is waiting"
                )
        );

        VBox contentWrapper =
                new VBox();

        contentWrapper.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        StackPane content =
                new StackPane();

        content.setStyle(
                "-fx-background-color:#071B14;"
        );

        VBox.setVgrow(
                content,
                Priority.ALWAYS
        );

        contentWrapper.getChildren().add(
                content
        );

        pageRoot.setCenter(
                contentWrapper
        );

        content.getChildren().setAll(
                createDashboard()
        );

        scene = new Scene(
                pageRoot,
                 HomeStage.homeStage.getWidth(),
                    HomeStage.homeStage.getHeight()
        );

        return scene;
    }

    // =========================================================
    // DASHBOARD
    // =========================================================

    private ScrollPane createDashboard() {

        VBox root =
                new VBox(28);

        root.setPadding(
                new Insets(25,
                        30,
                        50,
                        30)
        );

        root.setFillWidth(true);
// =====================================================
// HERO
// =====================================================

StackPane hero = new StackPane();

hero.setPrefHeight(300);
hero.setMinHeight(300);
hero.setMaxWidth(Double.MAX_VALUE);

hero.setStyle(
        "-fx-background-color:" + CARD + ";" +
        "-fx-background-radius:28;" +
        "-fx-border-color:" + BORDER + ";" +
        "-fx-border-width:1;" +
        "-fx-border-radius:28;"
);

// =====================================================
// BACKGROUND IMAGE
// =====================================================

ImageView heroImage = loadImage(
        "/assets/images/trekker.png",
        1230,
        300
);

heroImage.setPreserveRatio(false);
heroImage.setSmooth(true);
heroImage.setOpacity(0.75);

// // Make image fill the complete hero card
// heroImage.fitWidthProperty().bind(hero.widthProperty());
// heroImage.fitHeightProperty().bind(hero.heightProperty());

// Same corner radius as the hero card
Rectangle imageClip = new Rectangle();

imageClip.setArcWidth(56);
imageClip.setArcHeight(56);

imageClip.widthProperty().bind(hero.widthProperty());
imageClip.heightProperty().bind(hero.heightProperty());

heroImage.setClip(imageClip);

StackPane.setAlignment(heroImage, Pos.CENTER);
hero.getChildren().add(heroImage);

// =====================================================
// LEFT BLACK GRADIENT
// =====================================================

Region leftShadow = new Region();

leftShadow.setMaxWidth(Double.MAX_VALUE);
leftShadow.setMaxHeight(Double.MAX_VALUE);

leftShadow.setStyle(
        "-fx-background-color: linear-gradient(" +
                "to right, " +
                "rgba(0,0,0,0.92) 0%, " +
                "rgba(0,0,0,0.78) 25%, " +
                "rgba(0,0,0,0.38) 55%, " +
                "rgba(0,0,0,0.00) 85%" +
                ");"
);

Rectangle shadowClip = new Rectangle();

shadowClip.setArcWidth(56);
shadowClip.setArcHeight(56);

shadowClip.widthProperty().bind(hero.widthProperty());
shadowClip.heightProperty().bind(hero.heightProperty());

leftShadow.setClip(shadowClip);

StackPane.setAlignment(leftShadow, Pos.CENTER);
hero.getChildren().add(leftShadow);

// =====================================================
// HERO TEXT
// =====================================================

VBox heroText = new VBox(13);

heroText.setPadding(
        new Insets(30, 40, 30, 40)
);

heroText.setMaxWidth(700);
heroText.setAlignment(Pos.CENTER_LEFT);

Label small = label(
        "WELCOME BACK",
        12,
        GREEN_BRIGHT,
        true
);

Label heading = label(
        "Hello, " + getTravelerName()
                + "\nReady for your next adventure?",
        34,
        WHITE,
        true
);

Label description = label(
        "Explore trips, manage your bookings and connect with the YatraSetu community.",
        14,
        TEXT,
        false
);

Button explore = primaryButton(
        "Explore Trips  →"
);

explore.setOnAction(
        e -> navigate("Explore")
);

heroText.getChildren().addAll(
        small,
        heading,
        description,
        explore
);

StackPane.setAlignment(heroText, Pos.CENTER_LEFT);
hero.getChildren().add(heroText);
        // =====================================================
        // BOOKED TRIPS DATA
        // =====================================================

        List<Booking> travelerBookings = getTravelerBookings();
        int upcomingBookingCount = travelerBookings.size();

        // =====================================================
        // STATS
        // =====================================================

        HBox stats =
                new HBox(18);

        stats.setFillHeight(true);

        stats.getChildren().addAll(

                statCard(
                        "—",
                        "Trips Completed"
                ),

                statCard(
                        String.valueOf(upcomingBookingCount),
                        "Booked Trips"
                ),

                statCard(
                        "—",
                        "Saved Places"
                ),

                statCard(
                        "—",
                        "Community Activity"
                )
        );

        // =====================================================
        // LOWER SECTION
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

        VBox bookingStatus =
                createBookingStatusCard();

        VBox quickActions =
                createQuickActions();

        right.getChildren().addAll(
                bookingStatus,
                quickActions
        );

        right.setPrefWidth(330);
        right.setMinWidth(300);

        lower.getChildren().addAll(
                left,
                right
        );

        VBox travelInsights =
                createTravelInsights();

        root.getChildren().addAll(
                hero,
                stats,
                lower,
                travelInsights
        );

        ScrollPane scroll =
                new ScrollPane();

        scroll.setContent(root);

        scroll.setFitToWidth(true);
        scroll.setFitToHeight(false);
        scroll.setPannable(false);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-background:transparent;"
                        + "-fx-border-color:transparent;"
        );

        return scroll;
    }

    // =========================================================
    // UPCOMING TRIP
    // =========================================================

    private VBox createUpcomingCard() {

        VBox box =
                new VBox(16);

        Label heading =
                label(
                        "YOUR BOOKED TRIPS",
                        13,
                        WHITE,
                        true
                );

        box.getChildren().add(heading);

        List<Booking> bookings = getTravelerBookings();

        if (bookings.isEmpty()) {
            Label emptyTitle =
                    label(
                            "No booked trips yet",
                            18,
                            WHITE,
                            true
                    );

            Label emptyDescription =
                    label(
                            "Your confirmed trips will appear here after you make a booking.",
                            12,
                            MUTED,
                            false
                    );

            Button explore =
                    outlineButton(
                            "Explore Trips"
                    );

            explore.setOnAction(
                    e -> navigate("Explore")
            );

            box.getChildren().addAll(
                    emptyTitle,
                    emptyDescription,
                    explore
            );
        } else {
            TripDao tripDao = new TripDao();

            int shown = 0;
            for (Booking booking : bookings) {
                if (shown >= 3) break;

                Trip trip = tripDao.getById(booking.getTripId());
                if (trip == null) continue;

                box.getChildren().add(
                        createBookedTripRow(trip, booking)
                );
                shown++;
            }

            if (shown == 0) {
                box.getChildren().add(
                        label(
                                "Booked trip details could not be loaded.",
                                12,
                                MUTED,
                                false
                        )
                );
            }
        }

        box.setPadding(
                new Insets(25)
        );

        box.setStyle(
                cardStyle()
        );

        return box;
    }

    private VBox createBookedTripRow(Trip trip, Booking booking) {

        VBox row = new VBox(10);

        HBox content = new HBox(18);
        content.setAlignment(Pos.CENTER_LEFT);

        ImageView image = loadTripImage(trip, 180, 115);

        VBox details = new VBox(7);
        HBox.setHgrow(details, Priority.ALWAYS);

        Label name = label(
                safeText(trip.getTripName(), "Trip"),
                20,
                WHITE,
                true
        );

        Label date = label(
                safeText(trip.getTripDate(), "Date not specified")
                        + "   •   "
                        + safeText(trip.getDuration(), "Duration not specified"),
                12,
                MUTED,
                false
        );

        Label location = label(
                "⌖  " + safeText(trip.getLocation(), "Location not specified"),
                12,
                TEXT,
                false
        );

        Label bookingInfo = label(
                "Booked for " + booking.getTravelerCount()
                        + " traveler" + (booking.getTravelerCount() == 1 ? "" : "s")
                        + "  •  ₹" + String.format("%.0f", booking.getTotalAmount())
                        + "  •  " + safeText(booking.getStatus(), "CONFIRMED"),
                12,
                GREEN_BRIGHT,
                true
        );

        Button detailsButton = outlineButton(
                "View Trip Details"
        );

        detailsButton.setOnAction(e -> {
            if (HomeStage.homeStage == null) return;

            HomeStage.homeStage.setScene(
                    new TripDetailsView()
                            .getTripDetailsViewScene(
                                    trip,
                                    () -> HomeStage.homeStage.setScene(scene)
                            )
            );
        });

        details.setMaxWidth(Double.MAX_VALUE);
        details.getChildren().addAll(
                name,
                date,
                location,
                bookingInfo,
                detailsButton
        );

        content.getChildren().addAll(
                image,
                details
        );

        row.getChildren().add(content);
        row.setPadding(new Insets(14));
        row.setStyle(
                "-fx-background-color:" + CARD_2 + ";"
                        + "-fx-background-radius:14;"
                        + "-fx-border-color:" + BORDER + ";"
                        + "-fx-border-radius:14;"
        );

        return row;
    }

    private List<Booking> getTravelerBookings() {

        LoggedInUser user = getCurrentUser();

        if (user == null || user.getUid() == null
                || user.getUid().trim().isEmpty()) {
            return new ArrayList<>();
        }

        return new BookingDao().getByTravelerUid(
                user.getUid().trim()
        );
    }

    private ImageView loadTripImage(Trip trip, double width, double height) {

        String imageUrl = null;

        if (trip != null && trip.getImageUrls() != null) {
            for (String url : trip.getImageUrls()) {
                if (url != null && !url.trim().isEmpty()) {
                    imageUrl = url.trim();
                    break;
                }
            }
        }

        if (imageUrl == null) {
            return loadImage(
                    "/assets/images/rajmachi.jpeg",
                    width,
                    height
            );
        }

        try {
            Image image = new Image(
                    imageUrl,
                    width,
                    height,
                    true,
                    true,
                    true
            );

            ImageView view = new ImageView(image);
            view.setFitWidth(width);
            view.setFitHeight(height);
            view.setPreserveRatio(true);
            view.setSmooth(true);
            view.setCache(true);
            return view;
        } catch (Exception e) {
            return loadImage(
                    "/assets/images/rajmachi.jpeg",
                    width,
                    height
            );
        }
    }

    private String safeText(String value, String fallback) {
        return value == null || value.trim().isEmpty()
                ? fallback
                : value.trim();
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
                        "Explore all →",
                        13,
                        GREEN,
                        true
                );

        viewAll.setOnMouseClicked(
                e -> navigate("Explore")
        );

        header.getChildren().addAll(
                title,
                spacer,
                viewAll
        );

        VBox emptyCard =
                new VBox(8);

        emptyCard.setPadding(
                new Insets(20)
        );

        emptyCard.setStyle(
                cardStyle()
        );

        emptyCard.getChildren().addAll(

                label(
                        "Recommendations will appear here",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Trip recommendations will be personalized when travel data is connected.",
                        11,
                        MUTED,
                        false
                )
        );

        root.getChildren().addAll(
                header,
                emptyCard
        );

        return root;
    }

    // =========================================================
    // BOOKING STATUS
    // =========================================================

    private VBox createBookingStatusCard() {

        VBox box =
                new VBox(15);

        box.getChildren().addAll(

                label(
                        "BOOKING STATUS",
                        13,
                        WHITE,
                        true
                ),

                label(
                        "No active bookings",
                        17,
                        WHITE,
                        true
                ),

                label(
                        "Your booking details and trip updates will appear here.",
                        12,
                        MUTED,
                        false
                )
        );

        Button bookings =
                outlineButton(
                        "My Bookings"
                );

        bookings.setOnAction(
                e -> navigate("My Bookings")
        );

        box.getChildren().add(
                bookings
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
    // QUICK ACTIONS
    // =========================================================

    private VBox createQuickActions() {

        VBox box =
                new VBox(12);

        Label title =
                label(
                        "QUICK ACTIONS",
                        13,
                        WHITE,
                        true
                );

        Button explore =
                primaryButton(
                        "Explore Trips"
                );

        explore.setMaxWidth(
                Double.MAX_VALUE
        );

        explore.setOnAction(
                e -> navigate("Explore")
        );

        Button marketplace =
                outlineButton(
                        "Open Marketplace"
                );

        marketplace.setMaxWidth(
                Double.MAX_VALUE
        );

        marketplace.setOnAction(
                e -> navigate("Marketplace")
        );

        Button chat =
                outlineButton(
                        "Open Chat"
                );

        chat.setMaxWidth(
                Double.MAX_VALUE
        );

        chat.setOnAction(
                e -> navigate("Chat")
        );

        box.getChildren().addAll(
                title,
                explore,
                marketplace,
                chat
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
    // TRAVEL INSIGHTS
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
                        "Travel History",
                        "No data yet",
                        "Completed trips will appear here"
                ),

                insightCard(
                        "⌖",
                        "Saved Places",
                        "No data yet",
                        "Your saved destinations will appear here"
                ),

                insightCard(
                        "★",
                        "Traveler Profile",
                        getTravelerName(),
                        "Your activity will build your travel profile"
                )
        );

        root.getChildren().addAll(
                title,
                cards
        );

        return root;
    }

    // =========================================================
    // INSIGHT CARD
    // =========================================================

    private VBox insightCard(
            String icon,
            String title,
            String value,
            String subtitle
    ) {

        VBox box =
                new VBox(9);

        box.getChildren().addAll(

                label(
                        icon,
                        22,
                        GREEN_BRIGHT,
                        true
                ),

                label(
                        title,
                        11,
                        MUTED,
                        false
                ),

                label(
                        value,
                        17,
                        WHITE,
                        true
                ),

                label(
                        subtitle,
                        11,
                        MUTED,
                        false
                )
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

        box.setMinHeight(100);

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
    // NAVIGATION
    // =========================================================

    private void navigate(String key) {

        if (HomeStage.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard" ->
                    HomeStage.homeStage.setScene(
                            getTravelerDashboardScene(
                                    dashboardCallback
                            )
                    );

            case "Explore" ->
                    HomeStage.homeStage.setScene(
                            new ExploreView()
                                    .getExploreViewScene(
                                            () ->
                                                    HomeStage.homeStage.setScene(
                                                            scene
                                                    )
                                    )
                    );

            case "My Bookings" ->
                    HomeStage.homeStage.setScene(
                            new MyBookingsView()
                                    .getMyBookingsViewScene(
                                            () ->
                                                    HomeStage.homeStage.setScene(
                                                            scene
                                                    )
                                    )
                    );

            case "Marketplace" ->
                    HomeStage.homeStage.setScene(
                            new MarketplaceView()
                                    .getMarketplaceViewScene(
                                            () ->
                                                    HomeStage.homeStage.setScene(
                                                            scene
                                                    )
                                    )
                    );

            case "Chat" ->
                    HomeStage.homeStage.setScene(
                            new ChatView()
                                    .getChatViewScene(
                                            () ->
                                                    HomeStage.homeStage.setScene(
                                                            scene
                                                    )
                                    )
                    );

            case "AI Assistant" ->
                    HomeStage.homeStage.setScene(
                            new AIAssistantView()
                                    .getAIAssistantViewScene(
                                            () ->
                                                    HomeStage.homeStage.setScene(
                                                            scene
                                                    )
                                    )
                    );

            case "Support" ->
                    HomeStage.homeStage.setScene(
                            new SupportView()
                                    .getSupportViewScene(
                                            () ->
                                                    HomeStage.homeStage.setScene(
                                                            scene
                                                    )
                                    )
                    );

            case "Profile" ->
                    HomeStage.homeStage.setScene(
                            new TravelerProfileView()
                                    .getTravelerProfileViewScene(
                                            () ->
                                                    HomeStage.homeStage.setScene(
                                                            scene
                                                    )
                                    )
                    );

            case "Notification" ->
                    HomeStage.homeStage.setScene(
                            new TravelerNotificationView()
                                    .getTravelerNotificationViewScene(
                                            () ->
                                                    HomeStage.homeStage.setScene(
                                                            scene
                                                    )
                                    )
                    );

            case "Trip Details" ->
                    HomeStage.homeStage.setScene(
                            new TripDetailsView()
                                    .getTripDetailsViewScene(
                                            () ->
                                                    HomeStage.homeStage.setScene(
                                                            scene
                                                    )
                                    )
                    );

            case "Logout" ->
                     Login.logout();


            default ->
                    System.out.println(
                            "Unknown Traveler navigation key: "
                                    + key
                    );
        }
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

        l.setWrapText(true);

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

        b.setPrefHeight(48);

        b.setPadding(
                new Insets(0, 23, 0, 23)
        );

        b.setFont(
                Font.font(
                        "System",
                        FontWeight.BOLD,
                        13
                )
        );

        String normal =
                "-fx-background-color:" + ORANGE + ";"
                        + "-fx-background-radius:12;"
                        + "-fx-text-fill:white;"
                        + "-fx-cursor:hand;";

        String hover =
                "-fx-background-color:" + ORANGE_LIGHT + ";"
                        + "-fx-background-radius:12;"
                        + "-fx-text-fill:white;"
                        + "-fx-cursor:hand;";

        b.setStyle(normal);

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

        b.setPrefHeight(43);

        b.setPadding(
                new Insets(0, 18, 0, 18)
        );

        b.setFont(
                Font.font(
                        "System",
                        FontWeight.BOLD,
                        12
                )
        );

        b.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-border-color:" + GREEN_BRIGHT + ";"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:9;"
                        + "-fx-background-radius:9;"
                        + "-fx-text-fill:" + GREEN_BRIGHT + ";"
                        + "-fx-cursor:hand;"
        );

        return b;
    }

    // =========================================================
    // CARD STYLE
    // =========================================================

    public static String cardStyle() {

        return "-fx-background-color:" + CARD + ";"
                + "-fx-border-color:" + BORDER + ";"
                + "-fx-border-width:1;"
                + "-fx-border-radius:18;"
                + "-fx-background-radius:18;";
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

                return new ImageView();
            }

            Image image =
                    new Image(stream);

            ImageView view =
                    new ImageView(image);

            view.setFitWidth(width);
            view.setFitHeight(height);
            view.setPreserveRatio(true);

            return view;

        } catch (Exception e) {

            return new ImageView();
        }
    }
}
