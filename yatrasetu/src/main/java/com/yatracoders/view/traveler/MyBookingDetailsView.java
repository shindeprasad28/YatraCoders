package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.model.Booking;
import com.yatracoders.model.Trip;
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
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Locale;

public class MyBookingDetailsView {

    // =========================================================
    // DATA
    // =========================================================

    private final Booking booking;

    private final Trip trip;

    private final Runnable onBack;

    // =========================================================
    // SCENE
    // =========================================================

    private Scene scene;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public MyBookingDetailsView(
            Booking booking,
            Trip trip,
            Runnable onBack
    ) {

        this.booking = booking;

        this.trip = trip;

        this.onBack = onBack;
    }

    // =========================================================
    // GET SCENE
    // =========================================================

    public Scene getScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                this::navigate
        );

        Sidebar sidebar =
                new Sidebar();

        root.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Traveler",
                        "My Bookings"
                )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        TopBar topBar =
                new TopBar();

        root.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Booking Details",
                        "Complete information about your booked trip"
                )
        );

        // =====================================================
        // MAIN CONTENT
        // =====================================================

        VBox content =
                createContent();

        content.setFillWidth(
                true
        );

        content.setMaxWidth(
                Double.MAX_VALUE
        );

        // =====================================================
        // SCROLL
        // =====================================================

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setFitToHeight(
                false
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
                "-fx-background-color:transparent;"
                        + "-fx-background:transparent;"
                        + "-fx-border-color:transparent;"
        );

        root.setCenter(
                scroll
        );

        // =====================================================
        // SCENE
        // =====================================================

        scene =
                new Scene(
                        root,
                        HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
                );

        return scene;
    }

    // =========================================================
    // CONTENT
    // =========================================================

    private VBox createContent() {

        VBox root =
                new VBox(20);

        root.setPadding(
                new Insets(
                        25,
                        30,
                        50,
                        30
                )
        );

        root.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        // =====================================================
        // HEADER
        // =====================================================

        HBox header =
                new HBox(12);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox titleBox =
                new VBox(5);

        Label title =
                createLabel(
                        getTripName(),
                        26,
                        Sidebar.WHITE,
                        true
                );

        Label subtitle =
                createLabel(
                        "Your booked trip details",
                        12,
                        Sidebar.MUTED,
                        false
                );

        titleBox.getChildren().addAll(
                title,
                subtitle
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button back =
                createOutlineButton(
                        "← Back to My Bookings"
                );

        back.setOnAction(
                event -> {

                    if (onBack != null) {

                        onBack.run();

                    } else if (
                            HomeStage.homeStage != null
                    ) {

                        HomeStage.homeStage.setScene(
                                new MyBookingsView()
                                        .getMyBookingsViewScene(
                                                null
                                        )
                        );
                    }
                }
        );

        header.getChildren().addAll(
                titleBox,
                spacer,
                back
        );

        // =====================================================
        // TRIP HERO
        // =====================================================

        VBox heroCard =
                createCard();

        HBox hero =
                new HBox(20);

        hero.setAlignment(
                Pos.CENTER_LEFT
        );

        ImageView imageView =
                createTripImage();

        VBox heroInfo =
                new VBox(10);

        Label tripTitle =
                createLabel(
                        getTripName(),
                        24,
                        Sidebar.WHITE,
                        true
                );

        Label location =
                createLabel(
                        "⌖ "
                                + getLocation(),
                        13,
                        Sidebar.MUTED,
                        false
                );

        Label organizer =
                createLabel(
                        "Organizer: "
                                + getOrganizer(),
                        13,
                        Sidebar.TEXT,
                        true
                );

        Label date =
                createLabel(
                        "Date: "
                                + getTripDate(),
                        13,
                        Sidebar.TEXT,
                        false
                );

        Label duration =
                createLabel(
                        "Duration: "
                                + getDuration(),
                        13,
                        Sidebar.TEXT,
                        false
                );

        heroInfo.getChildren().addAll(
                tripTitle,
                location,
                organizer,
                date,
                duration
        );

        hero.getChildren().addAll(
                imageView,
                heroInfo
        );

        heroCard.getChildren().add(
                hero
        );

        // =====================================================
        // BOOKING INFORMATION
        // =====================================================

        VBox bookingCard =
                createCard();

        bookingCard.getChildren().add(
                createSectionTitle(
                        "BOOKING INFORMATION"
                )
        );

        bookingCard.getChildren().addAll(

                infoRow(
                        "Booking ID",
                        safe(
                                booking.getBookingId(),
                                "Not available"
                        )
                ),

                infoRow(
                        "Booking Status",
                        normalizeStatus(
                                booking.getStatus()
                        )
                ),

                infoRow(
                        "Trip ID",
                        safe(
                                booking.getTripId(),
                                "Not available"
                        )
                ),

                infoRow(
                        "Organizer UID",
                        safe(
                                booking.getOrganizerUid(),
                                "Not available"
                        )
                ),

                infoRow(
                        "Number of Travelers",
                        String.valueOf(
                                booking.getTravelerCount()
                        )
                ),

                infoRow(
                        "Total Amount",
                        formatCurrency(
                                booking.getTotalAmount()
                        )
                ),

                infoRow(
                        "Payment Method",
                        safe(
                                booking.getPaymentMethod(),
                                "Common Payment"
                        )
                )
        );

        // =====================================================
        // TRAVELER INFORMATION
        // =====================================================

        VBox travelerCard =
                createCard();

        travelerCard.getChildren().add(
                createSectionTitle(
                        "TRAVELER INFORMATION"
                )
        );

        travelerCard.getChildren().addAll(

                infoRow(
                        "Name",
                        safe(
                                booking.getTravelerName(),
                                "Not available"
                        )
                ),

                infoRow(
                        "Email",
                        safe(
                                booking.getTravelerEmail(),
                                "Not available"
                        )
                ),

                infoRow(
                        "Phone",
                        safe(
                                booking.getTravelerPhone(),
                                "Not available"
                        )
                )
        );

        // =====================================================
        // TRIP INFORMATION
        // =====================================================

        VBox tripCard =
                createCard();

        tripCard.getChildren().add(
                createSectionTitle(
                        "TRIP INFORMATION"
                )
        );

        tripCard.getChildren().addAll(

                infoRow(
                        "Trip Name",
                        getTripName()
                ),

                infoRow(
                        "Location",
                        getLocation()
                ),

                infoRow(
                        "Date",
                        getTripDate()
                ),

                infoRow(
                        "Duration",
                        getDuration()
                ),

                infoRow(
                        "Pickup Point",
                        getPickupPoint()
                ),

                infoRow(
                        "Organizer",
                        getOrganizer()
                )
        );

        // =====================================================
        // AMOUNT
        // =====================================================

        VBox amountCard =
                createCard();

        amountCard.setAlignment(
                Pos.CENTER_LEFT
        );

        Label amountTitle =
                createLabel(
                        "TOTAL PAID",
                        11,
                        Sidebar.MUTED,
                        true
                );

        Label amount =
                createLabel(
                        formatCurrency(
                                booking.getTotalAmount()
                        ),
                        28,
                        Sidebar.ORANGE,
                        true
                );

        Label amountNote =
                createLabel(
                        "Payment recorded for this trip booking.",
                        12,
                        Sidebar.MUTED,
                        false
                );

        amountCard.getChildren().addAll(
                amountTitle,
                amount,
                amountNote
        );

        // =====================================================
        // ADD
        // =====================================================

        root.getChildren().addAll(
                header,
                heroCard,
                bookingCard,
                travelerCard,
                tripCard,
                amountCard
        );

        return root;
    }

    // =========================================================
    // HERO IMAGE
    // =========================================================

    private ImageView createTripImage() {

        ImageView view =
                new ImageView();

        view.setFitWidth(
                230
        );

        view.setFitHeight(
                150
        );

        view.setPreserveRatio(
                false
        );

        String imageUrl =
                getPrimaryImage();

        try {

            if (imageUrl != null
                    && !imageUrl.isBlank()) {

                Image image =
                        new Image(
                                imageUrl,
                                230,
                                150,
                                false,
                                true,
                                true
                        );

                view.setImage(
                        image
                );
            }

        } catch (Exception ignored) {
            // Keep empty image view.
        }

        view.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-background-radius:12;"
        );

        return view;
    }

    // =========================================================
    // PRIMARY IMAGE
    // =========================================================

    private String getPrimaryImage() {

        if (trip == null) {

            return null;
        }

        List<String> images =
                trip.getImageUrls();

        if (images == null
                || images.isEmpty()) {

            return null;
        }

        for (String image :
                images) {

            if (image != null
                    && !image.isBlank()) {

                return image;
            }
        }

        return null;
    }

    // =========================================================
    // INFO ROW
    // =========================================================

    private HBox infoRow(
            String title,
            String value
    ) {

        HBox row =
                new HBox(15);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        Label left =
                createLabel(
                        title,
                        12,
                        Sidebar.MUTED,
                        true
                );

        left.setMinWidth(
                180
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label right =
                createLabel(
                        value,
                        13,
                        Sidebar.WHITE,
                        true
                );

        right.setWrapText(
                true
        );

        row.getChildren().addAll(
                left,
                spacer,
                right
        );

        return row;
    }

    // =========================================================
    // CARD
    // =========================================================

    private VBox createCard() {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(20)
        );

        card.setMaxWidth(
                Double.MAX_VALUE
        );

        card.setStyle(
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:16;"
                        + "-fx-background-radius:16;"
        );

        return card;
    }

    // =========================================================
    // SECTION TITLE
    // =========================================================

    private Label createSectionTitle(
            String text
    ) {

        return createLabel(
                text,
                11,
                Sidebar.MUTED,
                true
        );
    }

    // =========================================================
    // TRIP DATA HELPERS
    // =========================================================

    private String getTripName() {

        if (trip == null) {
            return "Trip";
        }

        return safe(
                trip.getTripName(),
                "Trip"
        );
    }

    private String getLocation() {

        if (trip == null) {
            return "Location not available";
        }

        return safe(
                trip.getLocation(),
                "Location not available"
        );
    }

    private String getTripDate() {

        if (trip == null) {
            return "Date not available";
        }

        return safe(
                trip.getTripDate(),
                "Date not available"
        );
    }

    private String getDuration() {

        if (trip == null) {
            return "Duration not available";
        }

        return safe(
                trip.getDuration(),
                "Duration not available"
        );
    }

    private String getPickupPoint() {

        if (trip == null) {
            return "Pickup point not available";
        }

        return safe(
                trip.getPickupPoint(),
                "Pickup point not available"
        );
    }

    private String getOrganizer() {

        if (trip != null) {

            return safe(
                    trip.getOrganizerName(),
                    safe(
                            booking.getOrganizerUid(),
                            "Organizer"
                    )
            );
        }

        return safe(
                booking.getOrganizerUid(),
                "Organizer"
        );
    }

    // =========================================================
    // STATUS
    // =========================================================

    private String normalizeStatus(
            String status
    ) {

        if (status == null
                || status.trim().isEmpty()) {

            return "CONFIRMED";
        }

        return status
                .trim()
                .toUpperCase(
                        Locale.US
                );
    }

    // =========================================================
    // CURRENCY
    // =========================================================

    private String formatCurrency(
            double amount
    ) {

        return "₹"
                + String.format(
                Locale.US,
                "%,.0f",
                amount
        );
    }

    // =========================================================
    // SAFE
    // =========================================================

    private String safe(
            String value,
            String fallback
    ) {

        return value == null
                || value.trim().isEmpty()
                ? fallback
                : value.trim();
    }

    // =========================================================
    // LABEL
    // =========================================================

    private Label createLabel(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label result =
                new Label(
                        text
                );

        result.setWrapText(
                true
        );

        result.setStyle(
                "-fx-text-fill:"
                        + color
                        + ";"
                        + "-fx-font-size:"
                        + size
                        + "px;"
                        + "-fx-font-weight:"
                        + (
                        bold
                                ? "bold"
                                : "normal"
                )
                        + ";"
        );

        return result;
    }

    // =========================================================
    // OUTLINE BUTTON
    // =========================================================

    private Button createOutlineButton(
            String text
    ) {

        Button button =
                new Button(
                        text
                );

        button.setPrefHeight(
                42
        );

        button.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-text-fill:#39E86A;"
                        + "-fx-border-color:#39E86A;"
                        + "-fx-border-radius:10;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:8 16;"
                        + "-fx-font-weight:bold;"
                        + "-fx-cursor:hand;"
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

            case "Dashboard" -> {

                HomeStage.homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );
            }

            case "Explore" -> {

                HomeStage.homeStage.setScene(
                        new ExploreView()
                                .getExploreViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );
            }

            case "My Bookings" -> {

                if (onBack != null) {

                    onBack.run();

                } else {

                    HomeStage.homeStage.setScene(
                            new MyBookingsView()
                                    .getMyBookingsViewScene(
                                            null
                                    )
                    );
                }
            }

            case "Marketplace" -> {

                HomeStage.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );
            }

            case "Chat" -> {

                HomeStage.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );
            }

            case "Map" -> {

                HomeStage.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );
            }

            case "AI Assistant" -> {

                HomeStage.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );
            }

            case "Support" -> {

                HomeStage.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );
            }

            case "Profile" -> {

                HomeStage.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );
            }

            case "Notification" -> {

                HomeStage.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );
            }

            case "Logout" -> {

                Login.logout();
            }

            default -> {

                System.out.println(
                        "Unknown navigation key: "
                                + key
                );
            }
        }
    }
}
