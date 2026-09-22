package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.model.Trip;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TripDetailsView {

    private Scene scene;

    private Trip trip;
    private String imagePath;
    private String tripName;
    private String location;
    private String price;
    private String duration;
    private String organizerName;
    private String organizerType;
    private String organizerUid;

    // =========================================================
    // FIRESTORE TRIP METHOD
    // =========================================================

    public Scene getTripDetailsViewScene(
            Trip trip,
            Runnable callBackScene
    ) {

        if (trip == null) {
            return getTripDetailsViewScene(callBackScene);
        }

        this.trip = trip;
        this.organizerUid = trip.getOrganizerUid();

        return getTripDetailsViewScene(
                firstImage(trip),
                safe(trip.getTripName(), "Trip"),
                safe(trip.getLocation(), "Location not specified"),
                formatPrice(trip.getPrice()),
                safe(trip.getDuration(), "Duration not specified"),
                safe(trip.getOrganizerName(), "Organizer"),
                "Organizer",
                callBackScene
        );
    }

    // =========================================================
    // OLD COMPATIBLE METHOD
    // =========================================================

    public Scene getTripDetailsViewScene(
            Runnable callBackScene
    ) {

        return getTripDetailsViewScene(
                "/assets/images/rajmachi.jpeg",
                "Rajmachi Night Trek",
                "Lonavala",
                "₹1,499",
                "2 Days",
                "Sahyadri Trails",
                "Organizer",
                callBackScene
        );
    }

    // =========================================================
    // DYNAMIC TRIP DETAILS SCENE
    // =========================================================

    public Scene getTripDetailsViewScene(
            String imagePath,
            String tripName,
            String location,
            String price,
            String duration,
            String organizerName,
            String organizerType,
            Runnable callBackScene
    ) {

        this.imagePath = imagePath;
        this.tripName = tripName;
        this.location = location;
        this.price = price;
        this.duration = duration;
        this.organizerName = organizerName;
        this.organizerType = organizerType;

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                this::navigate
        );

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        Sidebar sidebar =
                new Sidebar();

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Traveler",
                        "Explore"
                )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        TopBar topBar =
                new TopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Trip Details",
                        "Review an adventure before booking"
                )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        VBox content =
                new VBox(18);

        content.setPadding(
                new Insets(25)
        );

        content.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";"
        );

        // =====================================================
        // TRIP IMAGES PROVIDED BY ORGANIZER
        // =====================================================

        VBox imageBox = new VBox(10);
        imageBox.setPrefHeight(300);
        imageBox.setStyle(
                "-fx-background-color:" + Sidebar.CARD + ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:18;"
        );

        HBox imageRow = new HBox(10);
        imageRow.setAlignment(Pos.CENTER_LEFT);

        if (trip != null
                && trip.getImageUrls() != null
                && !trip.getImageUrls().isEmpty()) {

            for (String url : trip.getImageUrls()) {
                if (url == null || url.trim().isEmpty()) {
                    continue;
                }

                ImageView image = createRemoteImage(
                        url.trim(), 250, 260);
                imageRow.getChildren().add(image);
            }
        }

        if (imageRow.getChildren().isEmpty()) {
            ImageView placeholder = TravelerDashboard.loadImage(
                    imagePath, 1000, 300);
            placeholder.setFitWidth(1000);
            placeholder.setFitHeight(300);
            placeholder.setPreserveRatio(false);
            imageRow.getChildren().add(placeholder);
        }

        ScrollPane imageScroll = new ScrollPane(imageRow);
        imageScroll.setFitToHeight(true);
        imageScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        imageScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        imageScroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        imageBox.getChildren().add(imageScroll);

        // =====================================================
        // MAIN TRIP CARD
        // =====================================================

        VBox tripCard =
                card();

        Label tripTitle =
                label(
                        tripName,
                        26,
                        Sidebar.WHITE,
                        true
                );

        Label tripLocation =
                label(
                        "⌖ " + location,
                        13,
                        Sidebar.MUTED,
                        false
                );

        Label tripPrice =
                label(
                        price + " per person",
                        18,
                        "#FF841D",
                        true
                );

        Label tripDuration =
                label(
                        "Duration: " + duration,
                        13,
                        Sidebar.TEXT,
                        false
                );

        Label descriptionTitle =
                label(
                        "DESCRIPTION",
                        11,
                        Sidebar.MUTED,
                        true
                );

        Label description =
                label(
                        safe(trip != null ? trip.getDescription() : null,
                                getDescription()),
                        13,
                        Sidebar.TEXT,
                        false
                );

        tripCard.getChildren().addAll(
                tripTitle,
                tripLocation,
                tripPrice,
                tripDuration,
                descriptionTitle,
                description
        );

        // =====================================================
        // ITINERARY
        // =====================================================

        VBox itineraryCard =
                card();

        itineraryCard.getChildren().add(
                label(
                        "ITINERARY / TRIP DETAILS",
                        16,
                        Sidebar.WHITE,
                        true
                )
        );

        addItinerary(itineraryCard);

        // =====================================================
        // ORGANIZER
        // =====================================================

        VBox organizerCard =
                card();

        Label organizerTitle =
                label(
                        "ORGANIZER",
                        11,
                        Sidebar.MUTED,
                        true
                );

        Label organizer =
                label(
                        organizerName,
                        19,
                        Sidebar.WHITE,
                        true
                );

        Label organizerInfo =
                label(
                        organizerType +
                        " • Trip provided by " +
                        safe(organizerName, "the organizer"),
                        12,
                        Sidebar.TEXT,
                        false
                );

        organizerCard.getChildren().addAll(
                organizerTitle,
                organizer,
                organizerInfo
        );

        // =====================================================
        // ACTION BUTTONS
        // =====================================================

        HBox actions =
                new HBox(12);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button bookNow =
                primaryButton(
                        "Book Now"
                );

        // =====================================================
        // OPEN SEPARATE BOOKING CLASS
        // =====================================================

        bookNow.setOnAction(
                e -> openTripBooking()
        );

        Button viewProfile =
                outlineButton(
                        "View Organizer Profile"
                );

        viewProfile.setOnAction(
                e -> openOrganizerProfile()
        );

        Button back =
                outlineButton(
                        "Back"
                );

        back.setOnAction(
                e -> {

                    if (callBackScene != null) {
                        callBackScene.run();
                    }
                }
        );

        actions.getChildren().addAll(
                bookNow,
                viewProfile,
                back
        );

        content.getChildren().addAll(
                imageBox,
                tripCard,
                itineraryCard,
                organizerCard,
                actions
        );

        // =====================================================
        // SCROLL
        // =====================================================

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setPannable(true);

        scroll.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";" +
                "-fx-background:" +
                Sidebar.BG +
                ";" +
                "-fx-border-color:transparent;"
        );

        pageRoot.setCenter(
                scroll
        );

        scene =
                new Scene(
                        pageRoot,
                        HomeStage.homeStage.getWidth(),
                    HomeStage.homeStage.getHeight()
                );

        return scene;
    }

    // =========================================================
    // OPEN TRIP BOOKING
    // =========================================================

    private void openTripBooking() {

        if (HomeStage.homeStage == null) {
            return;
        }

        TripBookingView bookingView =
                new TripBookingView();

        HomeStage.homeStage.setScene(
                bookingView.getTripBookingViewScene(
                        trip,
                        () -> HomeStage.homeStage.setScene(
                                scene
                        )
                )
        );
    }

    // =========================================================
    // DESCRIPTION
    // =========================================================

    private String getDescription() {

        if (trip != null) {
            return safe(
                    trip.getDescription(),
                    "A carefully planned YatraSetu adventure experience."
            );
        }

        return "A carefully planned YatraSetu adventure experience "
                + "with an organizer and fellow travelers.";
    }

    // =========================================================
    // ITINERARY
    // =========================================================

    private void addItinerary(VBox parent) {

        if (trip != null && trip.getItinerary() != null
                && !trip.getItinerary().trim().isEmpty()) {

            String[] lines = trip.getItinerary().split("\\R");

            int day = 1;

            for (String line : lines) {
                String value = line.trim();

                if (value.isEmpty()) {
                    continue;
                }

                addItineraryItem(
                        parent,
                        value.matches("(?i)^day\\s*\\d+.*")
                                ? value.split(":", 2)[0].trim()
                                : "Day " + day,
                        value.matches("(?i)^day\\s*\\d+.*")
                                && value.contains(":")
                                ? value.substring(value.indexOf(':') + 1).trim()
                                : value
                );

                day++;
            }

            return;
        }

        addItineraryItem(
                parent,
                "Trip",
                "Detailed itinerary will be provided by the organizer."
        );
    }

    // =========================================================
    // ITINERARY ITEM
    // =========================================================

    private void addItineraryItem(
            VBox parent,
            String day,
            String details
    ) {

        VBox item =
                new VBox(4);

        item.getChildren().addAll(
                label(
                        day,
                        13,
                        "#39E86A",
                        true
                ),
                label(
                        details,
                        12,
                        Sidebar.TEXT,
                        false
                )
        );

        parent.getChildren().add(
                item
        );
    }

    // =========================================================
    // ORGANIZER PROFILE
    // =========================================================

    private void openOrganizerProfile() {

        if (HomeStage.homeStage == null) {
            return;
        }

        HomeStage.homeStage.setScene(
                new OrganizerProfileView(
                        organizerUid,
                        organizerName,
                        organizerType,
                        trip != null
                                ? safe(trip.getTripType(), "Travel Organizer")
                                : "Travel Organizer",
                        trip != null
                                ? safe(trip.getLocation(), "Not specified")
                                : "Not specified",
                        trip != null
                                ? safe(trip.getDescription(),
                                        "No organizer description available.")
                                : "No organizer description available.",
                        trip != null
                                ? "Trip organizer • " +
                                  safe(trip.getDifficulty(),
                                          "Adventure experiences")
                                : "Adventure experiences",
                        () -> HomeStage.homeStage.setScene(scene)
                ).getOrganizerProfileViewScene()
        );
    }

    private ImageView createRemoteImage(
            String url,
            double width,
            double height
    ) {
        ImageView view = new ImageView();

        try {
            Image image = new Image(url, width, height, true, true, true);
            view.setImage(image);
        } catch (Exception ignored) {
            ImageView fallback =
                    TravelerDashboard.loadImage(
                            "/assets/images/rajmachi.jpeg",
                            width,
                            height
                    );
            return fallback;
        }

        view.setFitWidth(width);
        view.setFitHeight(height);
        view.setPreserveRatio(false);
        return view;
    }

    private String firstImage(Trip trip) {
        if (trip != null
                && trip.getImageUrls() != null) {
            for (String url : trip.getImageUrls()) {
                if (url != null && !url.trim().isEmpty()) {
                    return url.trim();
                }
            }
        }
        return "/assets/images/rajmachi.jpeg";
    }

    private String formatPrice(double value) {
        return String.format(java.util.Locale.US, "₹%,.2f", value);
    }

    private String safe(String value, String fallback) {
        return value == null || value.trim().isEmpty()
                ? fallback
                : value.trim();
    }

    // =========================================================
    // CARD
    // =========================================================

    private VBox card() {

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(20)
        );

        box.setMaxWidth(
                Double.MAX_VALUE
        );

        box.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:16;"
        );

        return box;
    }

    // =========================================================
    // LABEL
    // =========================================================

    private Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label =
                new Label(text);

        label.setWrapText(true);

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

    // =========================================================
    // PRIMARY BUTTON
    // =========================================================

    private Button primaryButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(43);

        button.setStyle(
                "-fx-background-color:#FF841D;" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-padding:8 16;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // OUTLINE BUTTON
    // =========================================================

    private Button outlineButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(43);

        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:#39E86A;" +
                "-fx-border-color:#39E86A;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-padding:8 16;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        return button;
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
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Explore":

                HomeStage.homeStage.setScene(
                        new ExploreView()
                                .getExploreViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "My Bookings":

                HomeStage.homeStage.setScene(
                        new MyBookingsView()
                                .getMyBookingsViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Marketplace":

                HomeStage.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Chat":

                HomeStage.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        () -> HomeStage.homeStage.setScene(scene),
                                        trip.getOrganizerUid(),
                                        trip.getOrganizerName()
                                )
                );

                break;

            case "Map":

                HomeStage.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "AI Assistant":

                HomeStage.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Support":

                HomeStage.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Logout":

            Login.logout();
                

                break;

            default:

                System.out.println(
                        "Unknown Trip Details navigation key: " +
                        key
                );
        }
    }

    // =========================================================
    // BACK
    // =========================================================

    public void back(
            Runnable callBackScene
    ) {

        if (callBackScene != null) {
            callBackScene.run();
        }
    }
}
