package com.yatracoders.view.traveler;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TripDetailsView {

    private Scene scene;

    private String imagePath;
    private String tripName;
    private String location;
    private String price;
    private String duration;
    private String organizerName;
    private String organizerType;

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
        // TRIP IMAGE
        // =====================================================

        ImageView tripImage =
                TravelerDashboard.loadImage(
                        imagePath,
                        1000,
                        300
                );

        tripImage.setFitWidth(1000);
        tripImage.setFitHeight(300);
        tripImage.setPreserveRatio(false);

        VBox imageBox =
                new VBox();

        imageBox.setPrefHeight(300);

        imageBox.getChildren().add(
                tripImage
        );

        imageBox.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:18;"
        );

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
                        getDescription(),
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

        addItinerary(
                itineraryCard
        );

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
                        " • ★ 4.8 • 126 completed trips • 92% response rate",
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
                        1400,
                        850
                );

        return scene;
    }

    // =========================================================
    // OPEN TRIP BOOKING
    // =========================================================

    private void openTripBooking() {

        if (Login.homeStage == null) {
            return;
        }

        TripBookingView bookingView =
                new TripBookingView();

        Login.homeStage.setScene(
                bookingView.getTripBookingViewScene(
                        imagePath,
                        tripName,
                        location,
                        price,
                        duration,
                        organizerName,
                        organizerType,
                        () -> Login.homeStage.setScene(
                                scene
                        )
                )
        );
    }

    // =========================================================
    // DESCRIPTION
    // =========================================================

    private String getDescription() {

        if ("Rajmachi Night Trek".equals(tripName)) {

            return "A misty night adventure through the Sahyadri ranges. "
                    + "Experience Rajmachi Fort, beautiful mountain views "
                    + "and a memorable trekking experience with the group.";
        }

        if ("Harihar Fort Trek".equals(tripName)) {

            return "Explore the famous Harihar Fort near Nashik. "
                    + "The trek includes the iconic rock-cut steps, "
                    + "fort exploration and scenic Sahyadri views.";
        }

        if ("Konkan Coastal Camp".equals(tripName)) {

            return "Enjoy a coastal adventure across Konkan with camping, "
                    + "nature exploration and group activities near the sea.";
        }

        return "A carefully planned YatraSetu adventure experience "
                + "with an organizer and fellow travelers.";
    }

    // =========================================================
    // ITINERARY
    // =========================================================

    private void addItinerary(
            VBox parent
    ) {

        if ("Rajmachi Night Trek".equals(tripName)) {

            addItineraryItem(
                    parent,
                    "Day 1",
                    "Lonavala arrival → Trek briefing → Night trek → Camping"
            );

            addItineraryItem(
                    parent,
                    "Day 2",
                    "Rajmachi Fort exploration → Breakfast → Descend → Return"
            );

        } else if ("Harihar Fort Trek".equals(tripName)) {

            addItineraryItem(
                    parent,
                    "Day 1",
                    "Nashik arrival → Trek briefing → Harihar Fort trek → "
                            + "Fort exploration → Return"
            );

        } else if ("Konkan Coastal Camp".equals(tripName)) {

            addItineraryItem(
                    parent,
                    "Day 1",
                    "Konkan arrival → Beach exploration → Camp setup → "
                            + "Evening activities"
            );

            addItineraryItem(
                    parent,
                    "Day 2",
                    "Coastal sightseeing → Local exploration → Group activities"
            );

            addItineraryItem(
                    parent,
                    "Day 3",
                    "Breakfast → Beach time → Pack up → Return journey"
            );

        } else {

            addItineraryItem(
                    parent,
                    "Trip",
                    "Detailed itinerary will be provided by the organizer."
            );
        }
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

        if (Login.homeStage == null) {
            return;
        }

        TravelerPublicProfileView profileView =
                new TravelerPublicProfileView(
                        organizerName,
                        organizerType,
                        tripName,
                        () -> Login.homeStage.setScene(
                                scene
                        )
                );

        Login.homeStage.setScene(
                profileView.getScene()
        );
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

        if (Login.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":

                Login.homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

                break;

            case "Explore":

                Login.homeStage.setScene(
                        new ExploreView()
                                .getExploreViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

                break;

            case "My Bookings":

                Login.homeStage.setScene(
                        new MyBookingsView()
                                .getMyBookingsViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

                break;

            case "Marketplace":

                Login.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

                break;

            case "Chat":

                Login.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

                break;

            case "Map":

                Login.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

                break;

            case "AI Assistant":

                Login.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

                break;

            case "Support":

                Login.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        () -> Login.homeStage.setScene(scene)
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