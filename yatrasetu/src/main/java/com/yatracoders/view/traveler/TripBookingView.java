package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.PaymentQRController;
import com.yatracoders.dao.BookingDao;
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
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.Locale;
import java.util.UUID;

public class TripBookingView {

    private Scene scene;

    private String imagePath;
    private String tripName;
    private String location;
    private String price;
    private String duration;
    private String organizerName;
    private String organizerType;
    private String tripId;
    private Trip bookingTrip;

    private Runnable callbackScene;

    private int travelerCount = 1;
    private double pricePerPerson = 0;

    private Label travelerCountLabel;
    private Label travelerPriceLabel;
    private Label totalAmountLabel;

    private final BookingDao bookingDao =
            new BookingDao();

    // =========================================================
    // COLORS
    // =========================================================

    private static final String GREEN = "#39E86A";
    private static final String ORANGE = "#FF841D";

    // =========================================================
    // FIRESTORE TRIP BOOKING SCENE
    // =========================================================

    public Scene getTripBookingViewScene(
            Trip trip,
            Runnable callbackScene
    ) {

        this.bookingTrip = trip;
        this.tripId =
                trip == null
                        ? null
                        : trip.getTripId();

        if (trip == null) {

            return getTripBookingViewScene(
                    "/assets/images/rajmachi.jpeg",
                    "Trip",
                    "Location not specified",
                    "₹0.00",
                    "Duration not specified",
                    "Organizer",
                    "Organizer",
                    callbackScene
            );
        }

        return getTripBookingViewScene(
                firstImage(trip),
                safe(
                        trip.getTripName(),
                        "Trip"
                ),
                safe(
                        trip.getLocation(),
                        "Location not specified"
                ),
                formatCurrency(
                        trip.getPrice()
                ),
                safe(
                        trip.getDuration(),
                        "Duration not specified"
                ),
                safe(
                        trip.getOrganizerName(),
                        "Organizer"
                ),
                "Organizer",
                callbackScene
        );
    }

    // =========================================================
    // MAIN BOOKING SCENE
    // =========================================================

    public Scene getTripBookingViewScene(
            String imagePath,
            String tripName,
            String location,
            String price,
            String duration,
            String organizerName,
            String organizerType,
            Runnable callbackScene
    ) {

        this.imagePath = imagePath;
        this.tripName = tripName;
        this.location = location;
        this.price = price;
        this.duration = duration;
        this.organizerName = organizerName;
        this.organizerType = organizerType;
        this.callbackScene = callbackScene;

        pricePerPerson =
                parsePrice(price);

        travelerCount = 1;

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
                        "Book Trip",
                        "Complete your trip booking securely on YatraSetu"
                )
        );

        // =====================================================
        // MAIN CONTENT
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
        // TRIP SUMMARY
        // =====================================================

        VBox tripSummaryCard =
                createCard();

        Label summaryTitle =
                createLabel(
                        "TRIP SUMMARY",
                        12,
                        Sidebar.MUTED,
                        true
                );

        Label tripTitle =
                createLabel(
                        tripName,
                        24,
                        Sidebar.WHITE,
                        true
                );

        Label tripInfo =
                createLabel(
                        "⌖ " + location
                                + "   •   "
                                + duration
                                + "   •   "
                                + organizerName,
                        13,
                        Sidebar.TEXT,
                        false
                );

        tripSummaryCard.getChildren().addAll(
                summaryTitle,
                tripTitle,
                tripInfo
        );

        // =====================================================
        // TRAVELER DETAILS
        // =====================================================

        VBox travelerDetailsCard =
                createCard();

        travelerDetailsCard.getChildren().add(
                createLabel(
                        "TRAVELER DETAILS",
                        12,
                        Sidebar.MUTED,
                        true
                )
        );

        TextField fullNameField =
                createStyledField(
                        "Full Name"
                );

        TextField emailField =
                createStyledField(
                        "Email Address"
                );

        TextField phoneField =
                createStyledField(
                        "Phone Number"
                );

        TextField emergencyField =
                createStyledField(
                        "Emergency Contact Number"
                );

        travelerDetailsCard.getChildren().addAll(
                fieldLabel("Full Name"),
                fullNameField,
                fieldLabel("Email Address"),
                emailField,
                fieldLabel("Phone Number"),
                phoneField,
                fieldLabel("Emergency Contact"),
                emergencyField
        );

        // =====================================================
        // TRAVELER COUNT + AMOUNT
        // =====================================================

        VBox bookingCard =
                createCard();

        bookingCard.getChildren().add(
                createLabel(
                        "BOOKING DETAILS",
                        12,
                        Sidebar.MUTED,
                        true
                )
        );

        HBox travelerRow =
                new HBox(12);

        travelerRow.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox travelerText =
                new VBox(4);

        Label travelerTitle =
                createLabel(
                        "Number of Travelers",
                        15,
                        Sidebar.WHITE,
                        true
                );

        travelerCountLabel =
                createLabel(
                        "1 Traveler",
                        12,
                        Sidebar.MUTED,
                        false
                );

        travelerText.getChildren().addAll(
                travelerTitle,
                travelerCountLabel
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button minusButton =
                createCountButton("−");

        Label countNumber =
                createLabel(
                        "1",
                        17,
                        Sidebar.WHITE,
                        true
                );

        countNumber.setMinWidth(40);

        countNumber.setAlignment(
                Pos.CENTER
        );

        Button plusButton =
                createCountButton("+");

        minusButton.setOnAction(
                e -> {

                    if (travelerCount > 1) {

                        travelerCount--;

                        countNumber.setText(
                                String.valueOf(
                                        travelerCount
                                )
                        );

                        updateAmount();
                    }
                }
        );

        plusButton.setOnAction(
                e -> {

                    travelerCount++;

                    countNumber.setText(
                            String.valueOf(
                                    travelerCount
                            )
                    );

                    updateAmount();
                }
        );

        travelerRow.getChildren().addAll(
                travelerText,
                spacer,
                minusButton,
                countNumber,
                plusButton
        );

        // =====================================================
        // AMOUNT SUMMARY
        // =====================================================

        GridPane amountGrid =
                new GridPane();

        amountGrid.setHgap(15);
        amountGrid.setVgap(12);

        Label priceLabel =
                createLabel(
                        "Price per traveler",
                        13,
                        Sidebar.MUTED,
                        false
                );

        travelerPriceLabel =
                createLabel(
                        formatCurrency(
                                pricePerPerson
                        ),
                        14,
                        Sidebar.WHITE,
                        true
                );

        Label travelersLabel =
                createLabel(
                        "Travelers",
                        13,
                        Sidebar.MUTED,
                        false
                );

        Label dynamicTravelerValue =
                createLabel(
                        "1",
                        14,
                        Sidebar.WHITE,
                        true
                );

        Label totalLabel =
                createLabel(
                        "TOTAL AMOUNT",
                        15,
                        Sidebar.WHITE,
                        true
                );

        totalAmountLabel =
                createLabel(
                        formatCurrency(
                                pricePerPerson
                        ),
                        22,
                        ORANGE,
                        true
                );

        amountGrid.add(
                priceLabel,
                0,
                0
        );

        amountGrid.add(
                travelerPriceLabel,
                1,
                0
        );

        amountGrid.add(
                travelersLabel,
                0,
                1
        );

        amountGrid.add(
                dynamicTravelerValue,
                1,
                1
        );

        setupTravelerCountSync(
                countNumber,
                dynamicTravelerValue
        );

        bookingCard.getChildren().addAll(
                travelerRow,
                amountGrid,
                totalLabel,
                totalAmountLabel
        );

        // =====================================================
        // PAYMENT INFORMATION
        // =====================================================

        VBox paymentCard =
                createCard();

        Label paymentTitle =
                createLabel(
                        "PAYMENT INFORMATION",
                        12,
                        Sidebar.MUTED,
                        true
                );

        Label paymentInfo =
                createLabel(
                        "Payment will be completed on the secure common payment page.",
                        13,
                        Sidebar.TEXT,
                        false
                );

        paymentInfo.setWrapText(true);

        VBox receiverBox =
                new VBox(6);

        receiverBox.setPadding(
                new Insets(14)
        );

        receiverBox.setStyle(
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:10;" +
                        "-fx-background-radius:10;"
        );

        String receiverName =
                safe(
                        organizerName,
                        "Organizer"
                );

        Label recipientLabel =
                createLabel(
                        "Payment To",
                        11,
                        Sidebar.MUTED,
                        true
                );

        Label recipientValue =
                createLabel(
                        receiverName,
                        15,
                        Sidebar.WHITE,
                        true
                );

        Label transactionType =
                createLabel(
                        "Transaction Type: Trip Booking",
                        12,
                        GREEN,
                        true
                );

        Label amountInfo =
                createLabel(
                        "Amount: "
                                + formatCurrency(
                                        pricePerPerson
                                                * travelerCount
                                ),
                        13,
                        ORANGE,
                        true
                );

        Label paymentNote =
                createLabel(
                        "Payment method will be selected on the next payment page.",
                        11,
                        Sidebar.MUTED,
                        false
                );

        paymentNote.setWrapText(true);

        receiverBox.getChildren().addAll(
                recipientLabel,
                recipientValue,
                transactionType,
                amountInfo,
                paymentNote
        );

        paymentCard.getChildren().addAll(
                paymentTitle,
                paymentInfo,
                receiverBox
        );

        // =====================================================
        // BOOKING ACTIONS
        // =====================================================

        HBox actions =
                new HBox(12);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button confirmBooking =
                primaryButton(
                        "Confirm & Pay"
                );

        confirmBooking.setOnAction(
                e -> {

                    // =================================================
                    // VALIDATION
                    // =================================================

                    if (fullNameField.getText()
                            .trim()
                            .isEmpty()
                            || emailField.getText()
                            .trim()
                            .isEmpty()
                            || phoneField.getText()
                            .trim()
                            .isEmpty()) {

                        showAlert(
                                Alert.AlertType.WARNING,
                                "Incomplete Details",
                                "Please enter your name, email and phone number."
                        );

                        return;
                    }

                    // =================================================
                    // LOGIN CHECK
                    // =================================================

                    if (Login.getCurrentUser() == null) {

                        showAlert(
                                Alert.AlertType.WARNING,
                                "Login Required",
                                "Please log in as a traveler before booking a trip."
                        );

                        return;
                    }

                    // =================================================
                    // TRIP CHECK
                    // =================================================

                    if (bookingTrip == null
                            || tripId == null
                            || tripId.isBlank()) {

                        showAlert(
                                Alert.AlertType.ERROR,
                                "Trip Error",
                                "Trip information is unavailable."
                        );

                        return;
                    }

                    // =================================================
                    // ORGANIZER CHECK
                    // =================================================

                    String organizerUid =
                            bookingTrip.getOrganizerUid();

                    if (organizerUid == null
                            || organizerUid.isBlank()) {

                        showAlert(
                                Alert.AlertType.ERROR,
                                "Organizer Not Found",
                                "This trip does not have a valid organizer."
                        );

                        return;
                    }

                    // =================================================
                    // TOTAL
                    // =================================================

                    double total =
                            pricePerPerson
                                    * travelerCount;

                    if (total <= 0) {

                        showAlert(
                                Alert.AlertType.ERROR,
                                "Invalid Amount",
                                "The booking amount is invalid."
                        );

                        return;
                    }

                    // =================================================
                    // GENERATE BOOKING ID
                    // =================================================

                    String bookingId =
                            "BOOK-"
                                    + UUID.randomUUID()
                                    .toString()
                                    .replace(
                                            "-",
                                            ""
                                    )
                                    .substring(
                                            0,
                                            16
                                    )
                                    .toUpperCase();

                    // =================================================
                    // CREATE BOOKING OBJECT
                    // =================================================

                    Booking booking =
                            new Booking();

                    booking.setBookingId(
                            bookingId
                    );

                    booking.setTripId(
                            tripId
                    );

                    booking.setOrganizerUid(
                            organizerUid
                    );

                    booking.setTravelerUid(
                            Login.getCurrentUser()
                                    .getUid()
                    );

                    booking.setTravelerName(
                            fullNameField
                                    .getText()
                                    .trim()
                    );

                    booking.setTravelerEmail(
                            emailField
                                    .getText()
                                    .trim()
                    );

                    booking.setTravelerPhone(
                            phoneField
                                    .getText()
                                    .trim()
                    );

                    booking.setTravelerCount(
                            travelerCount
                    );

                    booking.setTotalAmount(
                            total
                    );

                    booking.setPaymentMethod("RAZORPAY_QR");

                    PaymentQRController paymentController = new PaymentQRController();
                    paymentController.setOnPaymentSuccess(() -> {
                        try {
                            boolean bookingCreated = bookingDao.createBookingWithId(booking, bookingId);
                            if (!bookingCreated) {
                                showAlert(Alert.AlertType.ERROR, "Booking Failed",
                                        "Payment was successful, but the trip booking could not be created.");
                                return;
                            }
                            showAlert(Alert.AlertType.INFORMATION, "Booking Successful",
                                    "Your trip has been booked successfully.\n\nBooking ID: " + bookingId
                                            + "\nTrip: " + tripName + "\nTravelers: " + travelerCount
                                            + "\nAmount Paid: " + formatCurrency(total));
                            if (callbackScene != null) callbackScene.run();
                        } catch (Exception ex) {
                            ex.printStackTrace();
                            showAlert(Alert.AlertType.ERROR, "Booking Error",
                                    "Payment was confirmed, but the booking could not be created.");
                        }
                    });
                    try {
                        paymentController.show(HomeStage.homeStage, total, bookingId,
                                "Trip booking: " + tripName);
                    } catch (IllegalArgumentException ex) {
                        showAlert(Alert.AlertType.ERROR, "Payment Error", ex.getMessage());
                    }
                }
        );

        Button back =
                outlineButton(
                        "Back to Trip Details"
                );

        back.setOnAction(
                e -> {

                    if (callbackScene != null) {

                        callbackScene.run();
                    }
                }
        );

        actions.getChildren().addAll(
                confirmBooking,
                back
        );

        // =====================================================
        // FINAL CONTENT
        // =====================================================

        content.getChildren().addAll(
                tripSummaryCard,
                travelerDetailsCard,
                bookingCard,
                paymentCard,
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

        updateAmount();

        return scene;
    }

    // =========================================================
    // COUNT SYNC
    // =========================================================

    private void setupTravelerCountSync(
            Label countNumber,
            Label amountGridTravelerValue
    ) {

        countNumber.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    amountGridTravelerValue.setText(
                            newValue
                    );

                    travelerCountLabel.setText(
                            newValue
                                    + (
                                    "1".equals(newValue)
                                            ? " Traveler"
                                            : " Travelers"
                            )
                    );

                    updateAmount();
                }
        );
    }

    // =========================================================
    // UPDATE AMOUNT
    // =========================================================

    private void updateAmount() {

        if (travelerCountLabel != null) {

            travelerCountLabel.setText(
                    travelerCount
                            + (
                            travelerCount == 1
                                    ? " Traveler"
                                    : " Travelers"
                    )
            );
        }

        double total =
                pricePerPerson
                        * travelerCount;

        if (travelerPriceLabel != null) {

            travelerPriceLabel.setText(
                    formatCurrency(
                            pricePerPerson
                    )
            );
        }

        if (totalAmountLabel != null) {

            totalAmountLabel.setText(
                    formatCurrency(
                            total
                    )
            );
        }
    }

    // =========================================================
    // FIRST IMAGE
    // =========================================================

    private String firstImage(
            Trip trip
    ) {

        if (trip != null
                && trip.getImageUrls() != null
                && !trip.getImageUrls().isEmpty()) {

            String url =
                    trip.getImageUrls()
                            .get(0);

            if (url != null
                    && !url.isBlank()) {

                return url;
            }
        }

        return "/assets/images/rajmachi.jpeg";
    }

    // =========================================================
    // SAFE STRING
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
    // PARSE PRICE
    // =========================================================

    private double parsePrice(
            String price
    ) {

        if (price == null) {
            return 0;
        }

        try {

            String numeric =
                    price.replaceAll(
                            "[^0-9.]",
                            ""
                    );

            if (numeric.isEmpty()) {
                return 0;
            }

            return Double.parseDouble(
                    numeric
            );

        } catch (Exception e) {

            return 0;
        }
    }

    // =========================================================
    // FORMAT CURRENCY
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
    // CREATE CARD
    // =========================================================

    private VBox createCard() {

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(20)
        );

        box.setMaxWidth(
                Double.MAX_VALUE
        );

        box.setStyle(
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-background-radius:16;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:16;"
        );

        return box;
    }

    // =========================================================
    // FIELD LABEL
    // =========================================================

    private Label fieldLabel(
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
    // CREATE TEXT FIELD
    // =========================================================

    private TextField createStyledField(
            String prompt
    ) {

        TextField field =
                new TextField();

        field.setPromptText(
                prompt
        );

        field.setPrefHeight(42);

        field.setMaxWidth(
                Double.MAX_VALUE
        );

        field.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-prompt-text-fill:"
                        + Sidebar.MUTED
                        + ";"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:8;"
                        + "-fx-background-radius:8;"
                        + "-fx-padding:0 12;"
        );

        return field;
    }

    // =========================================================
    // CREATE LABEL
    // =========================================================

    private Label createLabel(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label =
                new Label(text);

        label.setWrapText(
                true
        );

        label.setStyle(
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

        return label;
    }

    // =========================================================
    // COUNT BUTTON
    // =========================================================

    private Button createCountButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefSize(
                38,
                38
        );

        button.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-text-fill:"
                        + GREEN
                        + ";"
                        + "-fx-border-color:"
                        + GREEN
                        + ";"
                        + "-fx-border-radius:8;"
                        + "-fx-background-radius:8;"
                        + "-fx-font-size:18px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // PRIMARY BUTTON
    // =========================================================

    private Button primaryButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(
                45
        );

        button.setStyle(
                "-fx-background-color:"
                        + ORANGE
                        + ";"
                        + "-fx-text-fill:white;"
                        + "-fx-font-weight:bold;"
                        + "-fx-font-size:13px;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:9 18;"
                        + "-fx-cursor:hand;"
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

        button.setPrefHeight(
                45
        );

        button.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-text-fill:"
                        + GREEN
                        + ";"
                        + "-fx-border-color:"
                        + GREEN
                        + ";"
                        + "-fx-border-radius:10;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:9 18;"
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

            case "Dashboard":

                HomeStage.homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Explore":

                HomeStage.homeStage.setScene(
                        new ExploreView()
                                .getExploreViewScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "My Bookings":

                HomeStage.homeStage.setScene(
                        new MyBookingsView()
                                .getMyBookingsViewScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Marketplace":

                HomeStage.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Chat":

                HomeStage.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Map":

                HomeStage.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "AI Assistant":

                HomeStage.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Support":

                HomeStage.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        () ->
                                                HomeStage.homeStage.setScene(
                                                        scene
                                                )
                                )
                );

                break;

            case "Logout":

                Login.logout();

                break;

            default:

                System.out.println(
                        "Unknown Booking navigation key: "
                                + key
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
