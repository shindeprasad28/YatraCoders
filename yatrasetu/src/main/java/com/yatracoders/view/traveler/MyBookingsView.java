package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.dao.BookingDao;
import com.yatracoders.dao.TripDao;
import com.yatracoders.model.Booking;
import com.yatracoders.model.Trip;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class MyBookingsView {

    private Scene scene;

    // =========================================================
    // DAO
    // =========================================================

    private final BookingDao bookingDao =
            new BookingDao();

    private final TripDao tripDao =
            new TripDao();

    // =========================================================
    // DATA
    // =========================================================

    private final List<BookingDisplay> bookings =
            new ArrayList<>();

    private VBox bookingsContainer;

    private Label pageMessage;

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getMyBookingsViewScene(
            Runnable callBackScene
    ) {

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                this::navigate
        );

        // =====================================================
        // ROOT
        // =====================================================

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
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
                        "My Bookings"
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
                        "My Bookings",
                        "Trips, tours, treks and adventure experiences"
                )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        VBox content =
                createContent();

        content.setMaxWidth(
                Double.MAX_VALUE
        );

        content.setFillWidth(
                true
        );

        // =====================================================
        // SCROLL
        // =====================================================

        ScrollPane scroll =
                new ScrollPane();

        scroll.setContent(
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

        scroll.setMaxWidth(
                Double.MAX_VALUE
        );

        scroll.setMaxHeight(
                Double.MAX_VALUE
        );

        scroll.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-background:transparent;"
                        + "-fx-border-color:transparent;"
        );

        scroll.setPrefViewportWidth(
                1000
        );

        scroll.setPrefViewportHeight(
                700
        );

        pageRoot.setCenter(
                scroll
        );

        // =====================================================
        // SCENE
        // =====================================================

        scene =
                new Scene(
                        pageRoot,
                          HomeStage.homeStage.getWidth(),
                    HomeStage.homeStage.getHeight()
                );

        // =====================================================
        // LOAD BOOKINGS
        // =====================================================

        loadBookings();

        return scene;
    }

    // =========================================================
    // CONTENT
    // =========================================================

    private VBox createContent() {

        VBox root =
                new VBox(22);

        root.setPadding(
                new Insets(
                        25,
                        30,
                        50,
                        30
                )
        );

        root.setFillWidth(
                true
        );

        root.setMaxWidth(
                Double.MAX_VALUE
        );

        root.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        // =====================================================
        // HEADER
        // =====================================================

        Label heading =
                createLabel(
                        "Your Bookings",
                        24,
                        Sidebar.WHITE,
                        true
                );

        Label subtitle =
                createLabel(
                        "View the trips you have successfully booked.",
                        12,
                        Sidebar.MUTED,
                        false
                );

        VBox header =
                new VBox(
                        5,
                        heading,
                        subtitle
                );

        // =====================================================
        // MESSAGE
        // =====================================================

        pageMessage =
                createLabel(
                        "",
                        13,
                        Sidebar.MUTED,
                        false
                );

        pageMessage.setWrapText(
                true
        );

        // =====================================================
        // BOOKINGS CONTAINER
        // =====================================================

        bookingsContainer =
                new VBox(14);

        bookingsContainer.setFillWidth(
                true
        );

        bookingsContainer.setMaxWidth(
                Double.MAX_VALUE
        );

        root.getChildren().addAll(
                header,
                pageMessage,
                bookingsContainer
        );

        return root;
    }

    // =========================================================
    // LOAD BOOKINGS FROM FIRESTORE
    // =========================================================

    private void loadBookings() {

        bookings.clear();

        if (pageMessage == null
                || bookingsContainer == null) {

            return;
        }

        // =====================================================
        // LOGIN CHECK
        // =====================================================

        if (Login.getCurrentUser() == null) {

            pageMessage.setText(
                    "Please log in to view your bookings."
            );

            showEmptyState(
                    "Login required",
                    "Please log in to see your booked trips."
            );

            return;
        }

        // =====================================================
        // TRAVELER UID
        // =====================================================

        String travelerUid =
                Login.getCurrentUser()
                        .getUid();

        if (travelerUid == null
                || travelerUid.trim().isEmpty()) {

            pageMessage.setText(
                    "Traveler account information is unavailable."
            );

            showEmptyState(
                    "Account information unavailable",
                    "We could not identify the logged-in traveler."
            );

            return;
        }

        // =====================================================
        // LOADING
        // =====================================================

        pageMessage.setText(
                "Loading your bookings..."
        );

        bookingsContainer
                .getChildren()
                .clear();

        ProgressIndicator progress =
                new ProgressIndicator();

        progress.setPrefSize(
                35,
                35
        );

        Label loadingLabel =
                createLabel(
                        "Fetching your bookings from Firestore...",
                        12,
                        Sidebar.MUTED,
                        false
                );

        VBox loading =
                new VBox(
                        10,
                        progress,
                        loadingLabel
                );

        loading.setAlignment(
                Pos.CENTER
        );

        loading.setPadding(
                new Insets(35)
        );

        bookingsContainer.getChildren().add(
                loading
        );

        // =====================================================
        // FIRESTORE
        // =====================================================

        try {

            List<Booking> storedBookings =
                    bookingDao.getByTravelerUid(
                            travelerUid
                    );

            if (storedBookings == null
                    || storedBookings.isEmpty()) {

                pageMessage.setText(
                        "No bookings found."
                );

                showEmptyState(
                        "No booked trips",
                        "Once you complete a trip booking, it will appear here."
                );

                return;
            }

            // =================================================
            // LOAD BOOKING + TRIP
            // =================================================

            for (Booking booking :
                    storedBookings) {

                if (booking == null) {
                    continue;
                }

                // -------------------------------------------------
                // DO NOT SHOW CANCELLED BOOKINGS
                // -------------------------------------------------

                String status =
                        booking.getStatus();

                if (status != null
                        && status.trim()
                        .equalsIgnoreCase(
                                "CANCELLED"
                        )) {

                    continue;
                }

                Trip trip = null;

                String tripId =
                        booking.getTripId();

                if (tripId != null
                        && !tripId.trim().isEmpty()) {

                    trip =
                            tripDao.getById(
                                    tripId
                            );
                }

                bookings.add(
                        new BookingDisplay(
                                booking,
                                trip
                        )
                );
            }

            // =================================================
            // SORT NEWEST FIRST
            // =================================================

            bookings.sort(
                    new Comparator<BookingDisplay>() {

                        @Override
                        public int compare(
                                BookingDisplay first,
                                BookingDisplay second
                        ) {

                            return Long.compare(
                                    second.booking.getBookedAt(),
                                    first.booking.getBookedAt()
                            );
                        }
                    }
            );

            if (bookings.isEmpty()) {

                pageMessage.setText(
                        "No active bookings found."
                );

                showEmptyState(
                        "No active bookings",
                        "Cancelled bookings are not displayed here."
                );

                return;
            }

            pageMessage.setText(
                    bookings.size()
                            + (
                            bookings.size() == 1
                                    ? " booking found."
                                    : " bookings found."
                    )
            );

            renderBookings();

        } catch (Exception e) {

            e.printStackTrace();

            pageMessage.setText(
                    "Unable to load bookings."
            );

            showErrorState();
        }
    }

    // =========================================================
    // RENDER BOOKINGS
    // =========================================================

    private void renderBookings() {

        bookingsContainer
                .getChildren()
                .clear();

        for (BookingDisplay item :
                bookings) {

            bookingsContainer.getChildren().add(
                    createBookingCard(
                            item
                    )
            );
        }
    }

    // =========================================================
    // BOOKING CARD
    // =========================================================

    private VBox createBookingCard(
            BookingDisplay item
    ) {

        Booking booking =
                item.booking;

        Trip trip =
                item.trip;

        // =====================================================
        // TRIP INFORMATION
        // =====================================================

        String tripName =
                trip != null
                        ? safe(
                        trip.getTripName(),
                        "Trip"
                )
                        : "Trip";

        String location =
                trip != null
                        ? safe(
                        trip.getLocation(),
                        "Location not available"
                )
                        : "Location not available";

        String date =
                trip != null
                        ? safe(
                        trip.getTripDate(),
                        "Date not available"
                )
                        : "Date not available";

        String duration =
                trip != null
                        ? safe(
                        trip.getDuration(),
                        "Duration not available"
                )
                        : "Duration not available";

        String organizer =
                trip != null
                        ? safe(
                        trip.getOrganizerName(),
                        "Organizer"
                )
                        : safe(
                        booking.getOrganizerUid(),
                        "Organizer"
                );

        String status =
                normalizeStatus(
                        booking.getStatus()
                );

        // =====================================================
        // CARD
        // =====================================================

        VBox card =
                new VBox(15);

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

        // =====================================================
        // TOP
        // =====================================================

        HBox top =
                new HBox(12);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox tripInfo =
                new VBox(5);

        Label name =
                createLabel(
                        tripName,
                        18,
                        Sidebar.WHITE,
                        true
                );

        Label place =
                createLabel(
                        "⌖ " + location,
                        12,
                        Sidebar.MUTED,
                        false
                );

        tripInfo.getChildren().addAll(
                name,
                place
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                new Label(
                        status
                );

        statusLabel.setStyle(
                statusStyle(
                        status
                )
        );

        top.getChildren().addAll(
                tripInfo,
                spacer,
                statusLabel
        );

        // =====================================================
        // DETAILS
        // =====================================================

        HBox details =
                new HBox(40);

        details.setAlignment(
                Pos.CENTER_LEFT
        );

        details.getChildren().addAll(

                createDetail(
                        "DATE",
                        date
                ),

                createDetail(
                        "DURATION",
                        duration
                ),

                createDetail(
                        "TRAVELERS",
                        String.valueOf(
                                booking.getTravelerCount()
                        )
                ),

                createDetail(
                        "AMOUNT",
                        formatCurrency(
                                booking.getTotalAmount()
                        )
                ),

                createDetail(
                        "ORGANIZER",
                        organizer
                )
        );

        // =====================================================
        // BOOKING ID
        // =====================================================

        Label bookingId =
                createLabel(
                        "Booking ID: "
                                + safe(
                                booking.getBookingId(),
                                "Not available"
                        ),
                        11,
                        Sidebar.MUTED,
                        false
                );

        // =====================================================
        // VIEW DETAILS BUTTON ONLY
        // =====================================================

        Button detailsButton =
                createOutlineButton(
                        "View Details"
                );

        detailsButton.setOnAction(
                event -> openBookingDetails(
                        booking,
                        trip
                )
        );

        HBox actions =
                new HBox(
                        detailsButton
                );

        card.getChildren().addAll(
                top,
                details,
                bookingId,
                actions
        );

        return card;
    }

    // =========================================================
    // OPEN DETAILS PAGE
    // =========================================================

    private void openBookingDetails(
            Booking booking,
            Trip trip
    ) {

        if (HomeStage.homeStage == null) {
            return;
        }

        MyBookingDetailsView detailsView =
                new MyBookingDetailsView(
                        booking,
                        trip,
                        () ->
                                HomeStage.homeStage.setScene(
                                        scene
                                )
                );

        HomeStage.homeStage.setScene(
                detailsView.getScene()
        );
    }

    // =========================================================
    // EMPTY STATE
    // =========================================================

    private void showEmptyState(
            String title,
            String message
    ) {

        bookingsContainer
                .getChildren()
                .clear();

        VBox empty =
                new VBox(8);

        empty.setPadding(
                new Insets(30)
        );

        empty.setAlignment(
                Pos.CENTER_LEFT
        );

        empty.setStyle(
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:16;"
                        + "-fx-background-radius:16;"
        );

        empty.getChildren().addAll(

                createLabel(
                        title,
                        18,
                        Sidebar.WHITE,
                        true
                ),

                createLabel(
                        message,
                        12,
                        Sidebar.MUTED,
                        false
                )
        );

        bookingsContainer
                .getChildren()
                .add(
                        empty
                );
    }

    // =========================================================
    // ERROR STATE
    // =========================================================

    private void showErrorState() {

        bookingsContainer
                .getChildren()
                .clear();

        VBox error =
                new VBox(10);

        error.setPadding(
                new Insets(25)
        );

        error.setStyle(
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:16;"
                        + "-fx-background-radius:16;"
        );

        Label title =
                createLabel(
                        "Unable to load bookings",
                        18,
                        Sidebar.WHITE,
                        true
                );

        Label message =
                createLabel(
                        "Please check your Firebase connection and try again.",
                        12,
                        Sidebar.MUTED,
                        false
                );

        Button retry =
                createPrimaryButton(
                        "Retry"
                );

        retry.setOnAction(
                event -> loadBookings()
        );

        error.getChildren().addAll(
                title,
                message,
                retry
        );

        bookingsContainer
                .getChildren()
                .add(
                        error
                );
    }

    // =========================================================
    // DETAIL
    // =========================================================

    private VBox createDetail(
            String title,
            String value
    ) {

        VBox box =
                new VBox(4);

        Label titleLabel =
                createLabel(
                        title,
                        9,
                        Sidebar.MUTED,
                        true
                );

        Label valueLabel =
                createLabel(
                        value,
                        12,
                        Sidebar.TEXT,
                        true
                );

        valueLabel.setWrapText(
                true
        );

        box.getChildren().addAll(
                titleLabel,
                valueLabel
        );

        return box;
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

    private String statusStyle(
            String status
    ) {

        if ("CONFIRMED".equalsIgnoreCase(status)) {

            return
                    "-fx-background-color:#163B27;"
                            + "-fx-text-fill:#39E86A;"
                            + "-fx-padding:6 10;"
                            + "-fx-background-radius:20;"
                            + "-fx-font-size:10px;"
                            + "-fx-font-weight:bold;";
        }

        if ("COMPLETED".equalsIgnoreCase(status)) {

            return
                    "-fx-background-color:#24342C;"
                            + "-fx-text-fill:#A9B7B0;"
                            + "-fx-padding:6 10;"
                            + "-fx-background-radius:20;"
                            + "-fx-font-size:10px;"
                            + "-fx-font-weight:bold;";
        }

        return
                "-fx-background-color:#24342C;"
                        + "-fx-text-fill:#A9B7B0;"
                        + "-fx-padding:6 10;"
                        + "-fx-background-radius:20;"
                        + "-fx-font-size:10px;"
                        + "-fx-font-weight:bold;";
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
    // PRIMARY BUTTON
    // =========================================================

    private Button createPrimaryButton(
            String text
    ) {

        Button button =
                new Button(
                        text
                );

        button.setPrefHeight(
                40
        );

        button.setStyle(
                "-fx-background-color:#FF841D;"
                        + "-fx-text-fill:white;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:8 15;"
                        + "-fx-cursor:hand;"
        );

        return button;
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
                40
        );

        button.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-text-fill:#39E86A;"
                        + "-fx-border-color:#39E86A;"
                        + "-fx-border-radius:10;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:8 15;"
                        + "-fx-font-weight:bold;"
                        + "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // ALERT
    // =========================================================

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message
    ) {

        Alert alert =
                new Alert(type);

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

                // Already on this page.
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

    // =========================================================
    // DISPLAY MODEL
    // =========================================================

    private static class BookingDisplay {

        private final Booking booking;

        private final Trip trip;

        private BookingDisplay(
                Booking booking,
                Trip trip
        ) {

            this.booking = booking;

            this.trip = trip;
        }
    }
}
