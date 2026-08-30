package com.yatracoders.view.common;

import com.yatracoders.view.Login;
import com.yatracoders.view.traveler.TravelerDashboard;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import java.util.LinkedHashMap;
import java.util.Map;

public class PaymentView {

    // =========================================================
    // COLORS
    // =========================================================

    private static final String BG =
            TravelerDashboard.BG;

    private static final String CARD =
            TravelerDashboard.CARD;

    private static final String CARD_2 =
            TravelerDashboard.CARD_2;

    private static final String BORDER =
            TravelerDashboard.BORDER;

    private static final String GREEN =
            TravelerDashboard.GREEN;

    private static final String GREEN_BRIGHT =
            TravelerDashboard.GREEN_BRIGHT;

    private static final String ORANGE_LIGHT =
            TravelerDashboard.ORANGE_LIGHT;

    private static final String WHITE =
            TravelerDashboard.WHITE;

    private static final String TEXT =
            TravelerDashboard.TEXT;

    private static final String MUTED =
            TravelerDashboard.MUTED;


    // =========================================================
    // PAYMENT DATA
    // =========================================================

    private final double amount;

    private final String paymentTitle;

    private final String paymentDescription;

    private final Runnable onPaymentSuccess;

    private final Runnable onBack;

    private Scene scene;

    private VBox methodContent;

    private ComboBox<String> paymentMethod;

    private Button payButton;

    private Label selectedMethodLabel;


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public PaymentView(
            double amount,
            String paymentTitle,
            String paymentDescription,
            Runnable onPaymentSuccess,
            Runnable onBack
    ) {

        this.amount = amount;

        this.paymentTitle = paymentTitle;

        this.paymentDescription = paymentDescription;

        this.onPaymentSuccess = onPaymentSuccess;

        this.onBack = onBack;
    }


    // =========================================================
    // GET PAYMENT SCENE
    // =========================================================

    public Scene getPaymentScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        VBox page =
                new VBox(22);

        page.setPadding(
                new Insets(
                        35,
                        45,
                        45,
                        45
                )
        );

        page.setMaxWidth(
                900
        );


        // =====================================================
        // HEADER
        // =====================================================

        HBox header =
                new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox headerText =
                new VBox(6);

        Label eyebrow =
                TravelerDashboard.label(
                        "SECURE PLATFORM PAYMENT",
                        11,
                        GREEN_BRIGHT,
                        true
                );

        Label title =
                TravelerDashboard.label(
                        paymentTitle,
                        28,
                        WHITE,
                        true
                );

        Label description =
                TravelerDashboard.label(
                        paymentDescription,
                        13,
                        MUTED,
                        false
                );

        description.setWrapText(true);

        headerText.getChildren().addAll(
                eyebrow,
                title,
                description
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button back =
                TravelerDashboard.outlineButton(
                        "← Back"
                );

        back.setOnAction(
                e -> goBack()
        );

        header.getChildren().addAll(
                headerText,
                spacer,
                back
        );


        // =====================================================
        // PAYMENT SUMMARY
        // =====================================================

        VBox summary =
                new VBox(10);

        summary.setPadding(
                new Insets(22)
        );

        summary.setStyle(
                TravelerDashboard.cardStyle()
        );

        Label summaryTitle =
                TravelerDashboard.label(
                        "Payment Summary",
                        18,
                        WHITE,
                        true
                );

        HBox amountRow =
                new HBox();

        amountRow.setAlignment(
                Pos.CENTER_LEFT
        );

        Label amountText =
                TravelerDashboard.label(
                        "Amount Payable",
                        13,
                        MUTED,
                        false
                );

        Region amountSpacer =
                new Region();

        HBox.setHgrow(
                amountSpacer,
                Priority.ALWAYS
        );

        Label amountValue =
                TravelerDashboard.label(
                        money(amount),
                        25,
                        GREEN_BRIGHT,
                        true
                );

        amountRow.getChildren().addAll(
                amountText,
                amountSpacer,
                amountValue
        );

        Label platformInfo =
                TravelerDashboard.label(
                        "✓ Your payment is securely received by YatraSetu Platform.",
                        12,
                        GREEN_BRIGHT,
                        false
                );

        Label platformInfo2 =
                TravelerDashboard.label(
                        "Payment is processed through the platform and linked to this transaction.",
                        11,
                        MUTED,
                        false
                );

        summary.getChildren().addAll(
                summaryTitle,
                amountRow,
                platformInfo,
                platformInfo2
        );


        // =====================================================
        // PAYMENT METHOD CARD
        // =====================================================

        VBox paymentCard =
                new VBox(16);

        paymentCard.setPadding(
                new Insets(24)
        );

        paymentCard.setStyle(
                TravelerDashboard.cardStyle()
        );

        Label methodTitle =
                TravelerDashboard.label(
                        "Choose Payment Method",
                        19,
                        WHITE,
                        true
                );

        Label methodSubtitle =
                TravelerDashboard.label(
                        "Select your preferred payment method.",
                        12,
                        MUTED,
                        false
                );

        paymentMethod =
                new ComboBox<>();

        paymentMethod.getItems().addAll(
                "UPI",
                "Card",
                "Net Banking",
                "QR Payment"
        );

        paymentMethod.setValue(
                "UPI"
        );

        paymentMethod.setPrefHeight(46);

        paymentMethod.setMaxWidth(
                Double.MAX_VALUE
        );

        paymentMethod.setStyle(
                inputStyle()
        );


        // =====================================================
        // SELECTED METHOD
        // =====================================================

        selectedMethodLabel =
                TravelerDashboard.label(
                        "Selected: UPI",
                        12,
                        GREEN_BRIGHT,
                        true
                );


        // =====================================================
        // DYNAMIC PAYMENT CONTENT
        // =====================================================

        methodContent =
                new VBox(15);

        updatePaymentMethodUI(
                "UPI"
        );

        paymentMethod.setOnAction(
                e -> updatePaymentMethodUI(
                        paymentMethod.getValue()
                )
        );


        // =====================================================
        // PAY BUTTON
        // =====================================================

        payButton =
                TravelerDashboard.primaryButton(
                        "Pay " + money(amount) + " →"
                );

        payButton.setMaxWidth(
                Double.MAX_VALUE
        );

        payButton.setPrefHeight(
                48
        );

        payButton.setOnAction(
                e -> processPayment()
        );


        paymentCard.getChildren().addAll(
                methodTitle,
                methodSubtitle,
                fieldLabel("Payment Method"),
                paymentMethod,
                selectedMethodLabel,
                methodContent,
                payButton
        );


        // =====================================================
        // SECURITY
        // =====================================================

        VBox security =
                new VBox(8);

        security.setPadding(
                new Insets(18)
        );

        security.setStyle(
                "-fx-background-color:" + CARD_2 + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;"
        );

        security.getChildren().addAll(

                TravelerDashboard.label(
                        "🔒 Secure Platform Transaction",
                        14,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "This payment is being made to YatraSetu Platform for your selected transaction.",
                        12,
                        TEXT,
                        false
                ),

                TravelerDashboard.label(
                        "Always verify the displayed platform payment details before completing payment.",
                        11,
                        ORANGE_LIGHT,
                        false
                )
        );


        page.getChildren().addAll(
                header,
                summary,
                paymentCard,
                security
        );


        ScrollPane scroll =
                new ScrollPane(page);

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        root.setCenter(scroll);

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    }


    // =========================================================
    // UPDATE PAYMENT METHOD UI
    // =========================================================

    private void updatePaymentMethodUI(
            String method
    ) {

        if (method == null) {
            return;
        }

        methodContent.getChildren().clear();

        selectedMethodLabel.setText(
                "Selected: " + method
        );

        switch (method) {

            case "UPI" ->
                    buildUPIUI();

            case "Card" ->
                    buildCardUI();

            case "Net Banking" ->
                    buildNetBankingUI();

            case "QR Payment" ->
                    buildQRPaymentUI();

            default ->
                    buildUPIUI();
        }
    }


    // =========================================================
    // UPI UI
    // =========================================================

    private void buildUPIUI() {

        VBox box =
                new VBox(12);

        box.setPadding(
                new Insets(18)
        );

        box.setStyle(
                methodBoxStyle()
        );

        Label title =
                TravelerDashboard.label(
                        "UPI Payment",
                        16,
                        WHITE,
                        true
                );

        Label description =
                TravelerDashboard.label(
                        "Enter your UPI ID to continue with the payment.",
                        12,
                        MUTED,
                        false
                );

        TextField upiId =
                new TextField();

        upiId.setPromptText(
                "yourname@upi"
        );

        upiId.setPrefHeight(44);

        upiId.setStyle(
                inputStyle()
        );

        VBox platformDetails =
                platformDetailsBox(
                        "Payment To: YatraSetu Platform",
                        "Platform UPI ID: yatrasetu@upi",
                        "Amount: " + money(amount)
                );

        box.getChildren().addAll(
                title,
                description,
                fieldLabel("Your UPI ID"),
                upiId,
                platformDetails
        );

        methodContent.getChildren().add(
                box
        );
    }


    // =========================================================
    // CARD UI
    // =========================================================

    private void buildCardUI() {

        VBox box =
                new VBox(12);

        box.setPadding(
                new Insets(18)
        );

        box.setStyle(
                methodBoxStyle()
        );

        Label title =
                TravelerDashboard.label(
                        "Card Payment",
                        16,
                        WHITE,
                        true
                );

        Label description =
                TravelerDashboard.label(
                        "Use your debit or credit card.",
                        12,
                        MUTED,
                        false
                );

        TextField cardNumber =
                new TextField();

        cardNumber.setPromptText(
                "Card Number"
        );

        cardNumber.setPrefHeight(44);

        cardNumber.setStyle(
                inputStyle()
        );

        HBox row =
                new HBox(12);

        TextField expiry =
                new TextField();

        expiry.setPromptText(
                "MM/YY"
        );

        expiry.setPrefHeight(44);

        expiry.setStyle(
                inputStyle()
        );

        TextField cvv =
                new TextField();

        cvv.setPromptText(
                "CVV"
        );

        cvv.setPrefHeight(44);

        cvv.setStyle(
                inputStyle()
        );

        HBox.setHgrow(
                expiry,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                cvv,
                Priority.ALWAYS
        );

        row.getChildren().addAll(
                expiry,
                cvv
        );

        VBox platformDetails =
                platformDetailsBox(
                        "Merchant: YatraSetu Platform",
                        "Transaction Amount: " + money(amount),
                        "Secure platform card checkout"
                );

        box.getChildren().addAll(
                title,
                description,
                fieldLabel("Card Number"),
                cardNumber,
                fieldLabel("Expiry / CVV"),
                row,
                platformDetails
        );

        methodContent.getChildren().add(
                box
        );
    }


    // =========================================================
    // NET BANKING UI
    // =========================================================

    private void buildNetBankingUI() {

        VBox box =
                new VBox(12);

        box.setPadding(
                new Insets(18)
        );

        box.setStyle(
                methodBoxStyle()
        );

        Label title =
                TravelerDashboard.label(
                        "Net Banking",
                        16,
                        WHITE,
                        true
                );

        Label description =
                TravelerDashboard.label(
                        "Choose your bank and continue securely.",
                        12,
                        MUTED,
                        false
                );

        ComboBox<String> bank =
                new ComboBox<>();

        bank.getItems().addAll(
                "State Bank of India",
                "HDFC Bank",
                "ICICI Bank",
                "Axis Bank",
                "Bank of Baroda",
                "Other Bank"
        );

        bank.setPromptText(
                "Select Bank"
        );

        bank.setPrefHeight(44);

        bank.setMaxWidth(
                Double.MAX_VALUE
        );

        bank.setStyle(
                inputStyle()
        );

        VBox platformDetails =
                platformDetailsBox(
                        "Beneficiary: YatraSetu Platform",
                        "Account No: 123456789012",
                        "IFSC: YTRA0001234",
                        "Amount: " + money(amount)
                );

        box.getChildren().addAll(
                title,
                description,
                fieldLabel("Select Your Bank"),
                bank,
                platformDetails
        );

        methodContent.getChildren().add(
                box
        );
    }


    // =========================================================
    // QR PAYMENT UI
    // =========================================================

    private void buildQRPaymentUI() {

        VBox box =
                new VBox(15);

        box.setPadding(
                new Insets(18)
        );

        box.setAlignment(
                Pos.CENTER
        );

        box.setStyle(
                methodBoxStyle()
        );

        Label title =
                TravelerDashboard.label(
                        "Scan & Pay",
                        16,
                        WHITE,
                        true
                );

        Label description =
                TravelerDashboard.label(
                        "Scan the YatraSetu Platform QR code using any UPI application.",
                        12,
                        MUTED,
                        false
                );

        ImageView qrImage =
                loadQRImage();

        VBox platformDetails =
                platformDetailsBox(
                        "Payee: YatraSetu Platform",
                        "UPI ID: yatrasetu@upi",
                        "Amount: " + money(amount)
                );

        Label note =
                TravelerDashboard.label(
                        "After completing payment, click the Pay button below.",
                        11,
                        ORANGE_LIGHT,
                        false
                );

        box.getChildren().addAll(
                title,
                description,
                qrImage,
                platformDetails,
                note
        );

        methodContent.getChildren().add(
                box
        );
    }


    // =========================================================
    // QR IMAGE
    // =========================================================

    private ImageView loadQRImage() {

        ImageView imageView =
                new ImageView();

        try {

            Image image =
                    new Image(
                            getClass()
                                    .getResourceAsStream(
                                            "/assets/images/payment_qr.png"
                                    )
                    );

            imageView.setImage(
                    image
            );

        } catch (Exception ignored) {

            imageView.setImage(null);
        }

        imageView.setFitWidth(
                180
        );

        imageView.setFitHeight(
                180
        );

        imageView.setPreserveRatio(
                true
        );

        imageView.setStyle(
                "-fx-border-color:" + GREEN_BRIGHT + ";" +
                "-fx-border-width:2;" +
                "-fx-padding:8;"
        );

        return imageView;
    }


    // =========================================================
    // PLATFORM DETAILS BOX
    // =========================================================

    private VBox platformDetailsBox(
            String... details
    ) {

        VBox box =
                new VBox(6);

        box.setPadding(
                new Insets(14)
        );

        box.setStyle(
                "-fx-background-color:" + CARD_2 + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );

        Label heading =
                TravelerDashboard.label(
                        "YatraSetu Platform Payment Details",
                        12,
                        GREEN_BRIGHT,
                        true
                );

        box.getChildren().add(
                heading
        );

        for (String detail : details) {

            box.getChildren().add(
                    TravelerDashboard.label(
                            detail,
                            12,
                            TEXT,
                            false
                    )
            );
        }

        return box;
    }


    // =========================================================
    // PROCESS PAYMENT
    // =========================================================

    private void processPayment() {

        String method =
                paymentMethod.getValue();

        if (
                method == null
                ||
                method.isBlank()
        ) {

            showInfo(
                    "Payment Method Required",
                    "Please select a payment method."
            );

            return;
        }

        Alert confirmation =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        confirmation.setTitle(
                "Confirm Payment"
        );

        confirmation.setHeaderText(
                "Confirm your payment"
        );

        confirmation.setContentText(
                "Payment Method: "
                        + method
                        + "\nAmount: "
                        + money(amount)
                        + "\nPay To: YatraSetu Platform"
                        + "\n\nDo you want to continue?"
        );

        ButtonType payNow =
                new ButtonType(
                        "Pay Now",
                        ButtonBar.ButtonData.OK_DONE
                );

        confirmation.getButtonTypes().setAll(
                payNow,
                ButtonType.CANCEL
        );

        confirmation.showAndWait()
                .ifPresent(
                        result -> {

                            if (result == payNow) {

                                showPaymentSuccess(
                                        method
                                );
                            }
                        }
                );
    }


    // =========================================================
    // PAYMENT SUCCESS
    // =========================================================

    private void showPaymentSuccess(
            String method
    ) {

        Alert success =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        success.setTitle(
                "Payment Successful"
        );

        success.setHeaderText(
                "✓ Payment Successful"
        );

        success.setContentText(
                "Amount: "
                        + money(amount)
                        + "\nPayment Method: "
                        + method
                        + "\nReceived By: YatraSetu Platform"
                        + "\n\nYour transaction has been completed successfully."
        );

        success.showAndWait();

        if (onPaymentSuccess != null) {

            onPaymentSuccess.run();
        }
    }


    // =========================================================
    // BACK
    // =========================================================

    private void goBack() {

        if (onBack != null) {

            onBack.run();
        }
    }


    // =========================================================
    // STYLE
    // =========================================================

    private String methodBoxStyle() {

        return
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;";
    }


    private String inputStyle() {

        return
                "-fx-background-color:" + CARD_2 + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:" + MUTED + ";" +
                "-fx-padding:10 13;";
    }


    private Label fieldLabel(
            String text
    ) {

        return TravelerDashboard.label(
                text,
                11,
                MUTED,
                true
        );
    }


    // =========================================================
    // MONEY
    // =========================================================

    private String money(
            double value
    ) {

        return String.format(
                "₹%,.0f",
                value
        );
    }


    // =========================================================
    // INFO
    // =========================================================

    private void showInfo(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }
}