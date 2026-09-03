package com.yatracoders.view.traveler;

import com.yatracoders.view.Login;
import com.yatracoders.dao.BookingDao;
import com.yatracoders.model.Booking;
import com.yatracoders.model.Trip;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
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

    private VBox paymentDynamicBox;

    private final BookingDao bookingDao = new BookingDao();

    // =========================================================
    // COLORS
    // =========================================================

    private static final String GREEN = "#39E86A";
    private static final String ORANGE = "#FF841D";

    // =========================================================
    // BOOKING SCENE
    // =========================================================

    // =========================================================
    // FIRESTORE TRIP BOOKING METHOD
    // =========================================================

    public Scene getTripBookingViewScene(
            Trip trip,
            Runnable callbackScene
    ) {
        this.bookingTrip = trip;
        this.tripId = trip == null ? null : trip.getTripId();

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
                safe(trip.getTripName(), "Trip"),
                safe(trip.getLocation(), "Location not specified"),
                formatCurrency(trip.getPrice()),
                safe(trip.getDuration(), "Duration not specified"),
                safe(trip.getOrganizerName(), "Organizer"),
                "Organizer",
                callbackScene
        );
    }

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
                parsePrice(
                        price
                );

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
                        "⌖ " + location +
                        "   •   " + duration +
                        "   •   " + organizerName,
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
                createCountButton(
                        "−"
                );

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
                createCountButton(
                        "+"
                );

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
                createLabel(
                        "1",
                        14,
                        Sidebar.WHITE,
                        true
                ),
                1,
                1
        );

        Label dynamicTravelerValue =
                (Label) amountGrid.getChildren().get(
                        amountGrid.getChildren().size() - 1
                );

        // Better dynamic update through listener reference
        dynamicTravelerValue.setText("1");

        bookingCard.getChildren().addAll(
                travelerRow,
                amountGrid,
                totalLabel,
                totalAmountLabel
        );

        // =====================================================
        // PAYMENT
        // =====================================================

        VBox paymentCard =
                createCard();

        paymentCard.getChildren().add(
                createLabel(
                        "PAYMENT DETAILS",
                        12,
                        Sidebar.MUTED,
                        true
                )
        );

        Label paymentInfo =
                createLabel(
                        "Select a payment method. Your payment is made securely to the YatraSetu platform.",
                        12,
                        Sidebar.TEXT,
                        false
                );

        ComboBox<String> paymentMethod =
                new ComboBox<>();

        paymentMethod.getItems().addAll(
                "UPI",
                "Credit / Debit Card",
                "Net Banking",
                "YatraSetu Platform Account",
                "QR Payment"
        );

        paymentMethod.setValue(
                "UPI"
        );

        paymentMethod.setMaxWidth(
                Double.MAX_VALUE
        );

        paymentMethod.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";" +
                "-fx-text-fill:" +
                Sidebar.WHITE +
                ";" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:13px;"
        );

        paymentDynamicBox =
                new VBox(12);

        paymentCard.getChildren().addAll(
                paymentInfo,
                fieldLabel("Payment Method"),
                paymentMethod,
                paymentDynamicBox
        );

        // =====================================================
        // INITIAL PAYMENT FORM
        // =====================================================

        updatePaymentForm(
                "UPI"
        );

        // =====================================================
        // DYNAMIC PAYMENT METHOD CHANGE
        // =====================================================

        paymentMethod.setOnAction(
                e -> updatePaymentForm(
                        paymentMethod.getValue()
                )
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

                    if (fullNameField.getText().trim().isEmpty()
                            || emailField.getText().trim().isEmpty()
                            || phoneField.getText().trim().isEmpty()) {

                        showAlert(
                                Alert.AlertType.WARNING,
                                "Incomplete Details",
                                "Please enter your name, email and phone number."
                        );

                        return;
                    }

                    String selectedMethod =
                            paymentMethod.getValue();

                    double total =
                            pricePerPerson * travelerCount;

                    if (bookingTrip != null && tripId != null && !tripId.isBlank()) {
                        if (Login.getCurrentUser() == null) {
                            showAlert(
                                    Alert.AlertType.WARNING,
                                    "Login Required",
                                    "Please log in as a traveler before booking a trip."
                            );
                            return;
                        }

                        Booking booking = new Booking();
                        booking.setTripId(tripId);
                        booking.setOrganizerUid(bookingTrip.getOrganizerUid());
                        booking.setTravelerUid(Login.getCurrentUser().getUid());
                        booking.setTravelerName(fullNameField.getText().trim());
                        booking.setTravelerEmail(emailField.getText().trim());
                        booking.setTravelerPhone(phoneField.getText().trim());
                        booking.setTravelerCount(travelerCount);
                        booking.setTotalAmount(total);
                        booking.setPaymentMethod(selectedMethod);

                        if (!bookingDao.createBooking(booking)) {
                            showAlert(
                                    Alert.AlertType.ERROR,
                                    "Booking Failed",
                                    "The booking could not be created. The trip may have no seats left or the connection may have failed."
                            );
                            return;
                        }
                    }

                    showAlert(
                            Alert.AlertType.INFORMATION,
                            "Booking Successful",
                            "Your booking request has been created successfully.\n\n"
                                    + "Trip: " + tripName + "\n"
                                    + "Travelers: " + travelerCount + "\n"
                                    + "Payment Method: " + selectedMethod + "\n"
                                    + "Amount Paid to YatraSetu: "
                                    + formatCurrency(total)
                    );

                    System.out.println(
                            "=================================="
                    );

                    System.out.println(
                            "YATRASETU BOOKING CREATED"
                    );

                    System.out.println(
                            "Trip: " + tripName
                    );

                    System.out.println(
                            "Travelers: " + travelerCount
                    );

                    System.out.println(
                            "Payment Method: " + selectedMethod
                    );

                    System.out.println(
                            "Amount: " +
                            formatCurrency(total)
                    );

                    System.out.println(
                            "=================================="
                    );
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
                        1400,
                        850
                );

        // =====================================================
        // TRAVELER COUNT LIVE UPDATE
        // =====================================================

        final Label finalDynamicTravelerValue =
                dynamicTravelerValue;

        // Store count label update using helper-style listeners
        setupTravelerCountSync(
                countNumber,
                finalDynamicTravelerValue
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
                            newValue +
                            (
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
                    travelerCount +
                    (
                            travelerCount == 1
                                    ? " Traveler"
                                    : " Travelers"
                    )
            );
        }

        double total =
                pricePerPerson * travelerCount;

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
    // DYNAMIC PAYMENT FORM
    // =========================================================

    private void updatePaymentForm(
            String paymentMethod
    ) {

        if (paymentDynamicBox == null) {
            return;
        }

        paymentDynamicBox.getChildren().clear();

        if (paymentMethod == null) {
            return;
        }

        switch (paymentMethod) {

            // =================================================
            // UPI
            // =================================================

            case "UPI":

                Label upiInfo =
                        createLabel(
                                "Pay securely to the official YatraSetu platform UPI account.",
                                12,
                                GREEN,
                                false
                        );

                Label upiId =
                        createLabel(
                                "Platform UPI ID: yatrasetu@upi",
                                14,
                                Sidebar.WHITE,
                                true
                        );

                TextField travelerUpi =
                        createStyledField(
                                "Enter your UPI ID"
                        );

                paymentDynamicBox.getChildren().addAll(
                        upiInfo,
                        upiId,
                        fieldLabel("Your UPI ID"),
                        travelerUpi
                );

                break;

            // =================================================
            // CARD
            // =================================================

            case "Credit / Debit Card":

                Label cardInfo =
                        createLabel(
                                "Enter your card details to complete payment through YatraSetu.",
                                12,
                                GREEN,
                                false
                        );

                TextField cardNumber =
                        createStyledField(
                                "Card Number"
                        );

                TextField cardHolder =
                        createStyledField(
                                "Card Holder Name"
                        );

                HBox cardRow =
                        new HBox(12);

                TextField expiry =
                        createStyledField(
                                "MM/YY"
                        );

                TextField cvv =
                        createStyledField(
                                "CVV"
                        );

                HBox.setHgrow(
                        expiry,
                        Priority.ALWAYS
                );

                HBox.setHgrow(
                        cvv,
                        Priority.ALWAYS
                );

                cardRow.getChildren().addAll(
                        expiry,
                        cvv
                );

                paymentDynamicBox.getChildren().addAll(
                        cardInfo,
                        fieldLabel("Card Number"),
                        cardNumber,
                        fieldLabel("Card Holder Name"),
                        cardHolder,
                        fieldLabel("Expiry / CVV"),
                        cardRow
                );

                break;

            // =================================================
            // NET BANKING
            // =================================================

            case "Net Banking":

                Label bankInfo =
                        createLabel(
                                "Choose your bank. Payment will be processed through the YatraSetu payment gateway.",
                                12,
                                GREEN,
                                false
                        );

                ComboBox<String> bankCombo =
                        new ComboBox<>();

                bankCombo.getItems().addAll(
                        "State Bank of India",
                        "HDFC Bank",
                        "ICICI Bank",
                        "Axis Bank",
                        "Bank of Baroda",
                        "Kotak Mahindra Bank"
                );

                bankCombo.setPromptText(
                        "Select Your Bank"
                );

                bankCombo.setMaxWidth(
                        Double.MAX_VALUE
                );

                bankCombo.setStyle(
                        "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-background-radius:8;" +
                        "-fx-border-radius:8;"
                );

                paymentDynamicBox.getChildren().addAll(
                        bankInfo,
                        fieldLabel("Select Bank"),
                        bankCombo
                );

                break;

            // =================================================
            // PLATFORM ACCOUNT
            // =================================================

            case "YatraSetu Platform Account":

                Label accountInfo =
                        createLabel(
                                "Direct platform payment details. This payment goes to YatraSetu, not directly to the organizer.",
                                12,
                                GREEN,
                                false
                        );

                Label accountName =
                        createLabel(
                                "Account Name: YatraSetu Travel Platform",
                                14,
                                Sidebar.WHITE,
                                true
                        );

                Label accountNumber =
                        createLabel(
                                "Account Number: 123456789012",
                                14,
                                Sidebar.WHITE,
                                true
                        );

                Label ifsc =
                        createLabel(
                                "IFSC Code: YSET0001234",
                                14,
                                Sidebar.WHITE,
                                true
                        );

                Label accountUpi =
                        createLabel(
                                "UPI ID: yatrasetu@upi",
                                14,
                                Sidebar.WHITE,
                                true
                        );

                paymentDynamicBox.getChildren().addAll(
                        accountInfo,
                        accountName,
                        accountNumber,
                        ifsc,
                        accountUpi
                );

                break;

            // =================================================
            // QR PAYMENT
            // =================================================

            case "QR Payment":

                VBox qrBox =
                        new VBox(10);

                qrBox.setAlignment(
                        Pos.CENTER_LEFT
                );

                qrBox.setPadding(
                        new Insets(15)
                );

                qrBox.setStyle(
                        "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-border-color:" +
                        GREEN +
                        ";" +
                        "-fx-border-radius:12;" +
                        "-fx-background-radius:12;"
                );

                Label qrTitle =
                        createLabel(
                                "YATRASETU PLATFORM QR PAYMENT",
                                14,
                                GREEN,
                                true
                        );

                Label qrIcon =
                        createLabel(
                                "▣",
                                65,
                                Sidebar.WHITE,
                                true
                        );

                Label qrAmount =
                        createLabel(
                                "Amount to Pay: " +
                                formatCurrency(
                                        pricePerPerson * travelerCount
                                ),
                                17,
                                ORANGE,
                                true
                        );

                Label qrUpi =
                        createLabel(
                                "Scan using any UPI app and pay to: yatrasetu@upi",
                                12,
                                Sidebar.TEXT,
                                false
                        );

                qrBox.getChildren().addAll(
                        qrTitle,
                        qrIcon,
                        qrAmount,
                        qrUpi
                );

                paymentDynamicBox.getChildren().add(
                        qrBox
                );

                break;

            default:

                paymentDynamicBox.getChildren().add(
                        createLabel(
                                "Select a payment method.",
                                12,
                                Sidebar.MUTED,
                                false
                        )
                );

                break;
        }
    }

    // =========================================================
    // PARSE PRICE
    // =========================================================

    private String firstImage(Trip trip) {
        if (trip != null && trip.getImageUrls() != null && !trip.getImageUrls().isEmpty()) {
            String url = trip.getImageUrls().get(0);
            if (url != null && !url.isBlank()) return url;
        }
        return "/assets/images/rajmachi.jpeg";
    }

    private String safe(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value.trim();
    }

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

        return "₹" +
                String.format(
                        Locale.US,
                        "%,.0f",
                        amount
                );
    }

    // =========================================================
    // CARD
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
                "-fx-background-color:" +
                Sidebar.BG +
                ";" +
                "-fx-text-fill:" +
                Sidebar.WHITE +
                ";" +
                "-fx-prompt-text-fill:" +
                Sidebar.MUTED +
                ";" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-padding:0 12;"
        );

        return field;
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

        Label label =
                new Label(text);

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
                "-fx-background-color:" +
                Sidebar.BG +
                ";" +
                "-fx-text-fill:" +
                GREEN +
                ";" +
                "-fx-border-color:" +
                GREEN +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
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
                "-fx-background-color:" +
                ORANGE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-font-size:13px;" +
                "-fx-background-radius:10;" +
                "-fx-padding:9 18;" +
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

        button.setPrefHeight(
                45
        );

        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" +
                GREEN +
                ";" +
                "-fx-border-color:" +
                GREEN +
                ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-padding:9 18;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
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
                new Alert(
                        type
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
                        "Unknown Booking navigation key: " +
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