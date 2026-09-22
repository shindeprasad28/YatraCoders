package com.yatracoders.view.common;

import com.yatracoders.view.HomeStage;

import com.yatracoders.model.UserRole;
import com.yatracoders.view.Login;
import com.yatracoders.view.traveler.TravelerDashboard;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/** Common dummy payment page used by Trip and Marketplace flows. */
public class PaymentView {

    private final double amount;
    private final String paymentTitle;
    private final String paymentDescription;
    private final String receiverId;
    private final UserRole receiverRole;
    private final String paymentType;
    private final String referenceId;
    private final Runnable onPaymentSuccess;
    private final Runnable onBack;

    private Scene scene;
    private ComboBox<String> paymentMethod;
    private TextField transactionField;
    private Label methodHelp;

    private String selectedPaymentMethod = "";
    private String transactionId = "";

    public PaymentView(double amount, String paymentTitle, String paymentDescription,
                       Runnable onPaymentSuccess, Runnable onBack) {
        this(amount, paymentTitle, paymentDescription, null, null, null, null,
                onPaymentSuccess, onBack);
    }

    public PaymentView(double amount, String paymentTitle, String paymentDescription,
                       String receiverId, UserRole receiverRole, Object paymentType,
                       String referenceId, Runnable onPaymentSuccess, Runnable onBack) {
        this.amount = amount;
        this.paymentTitle = safe(paymentTitle, "Payment");
        this.paymentDescription = safe(paymentDescription, "Complete your payment securely.");
        this.receiverId = receiverId;
        this.receiverRole = receiverRole;
        this.paymentType = paymentType == null ? "PAYMENT" : String.valueOf(paymentType);
        this.referenceId = referenceId;
        this.onPaymentSuccess = onPaymentSuccess;
        this.onBack = onBack;
    }

    public Scene getPaymentScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + TravelerDashboard.BG + ";");

        VBox page = new VBox(18);
        page.setPadding(new Insets(30, 42, 42, 42));
        page.setMaxWidth(900);

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        VBox titleBox = new VBox(5);
        titleBox.getChildren().addAll(
                label("SECURE PAYMENT", 11, TravelerDashboard.GREEN_BRIGHT, true),
                label(paymentTitle, 27, TravelerDashboard.WHITE, true),
                label(paymentDescription, 13, TravelerDashboard.MUTED, false)
        );
        Region hs = new Region();
        HBox.setHgrow(hs, Priority.ALWAYS);
        Button back = TravelerDashboard.outlineButton("← Back");
        back.setOnAction(e -> goBack());
        header.getChildren().addAll(titleBox, hs, back);

        VBox receiverCard = card();
        receiverCard.getChildren().addAll(
                label("PAYMENT RECIPIENT", 11, TravelerDashboard.MUTED, true),
                label(receiverRole == UserRole.BRAND ? "Brand Payment" : "YatraSetu Payment", 16, TravelerDashboard.WHITE, true),
                label(paymentDescription, 12, TravelerDashboard.TEXT, false),
                label("Reference: " + safe(referenceId, "N/A"), 11, TravelerDashboard.MUTED, false),
                label("Amount: " + money(amount), 20, TravelerDashboard.GREEN_BRIGHT, true)
        );

        VBox methodCard = card();
        methodCard.getChildren().add(label("SELECT PAYMENT METHOD", 11, TravelerDashboard.MUTED, true));

        paymentMethod = new ComboBox<>();
        paymentMethod.getItems().addAll("UPI", "Credit / Debit Card", "Net Banking", "QR Payment");
        paymentMethod.setValue("UPI");
        paymentMethod.setPrefHeight(44);
        paymentMethod.setMaxWidth(Double.MAX_VALUE);
        paymentMethod.setStyle(inputStyle());

        methodHelp = label("Enter your UPI ID to continue.", 12, TravelerDashboard.MUTED, false);
        transactionField = new TextField();
        transactionField.setPromptText("UPI ID");
        transactionField.setPrefHeight(44);
        transactionField.setStyle(inputStyle());

        paymentMethod.setOnAction(e -> updateMethodFields());
        methodCard.getChildren().addAll(paymentMethod, methodHelp, transactionField);

        VBox amountCard = card();
        amountCard.getChildren().addAll(
                label("PAYMENT SUMMARY", 11, TravelerDashboard.MUTED, true),
                summaryRow("Payment Type", paymentType),
                summaryRow("Receiver Role", receiverRole == null ? "PLATFORM" : receiverRole.name()),
                summaryRow("Amount Payable", money(amount))
        );

        Button pay = TravelerDashboard.primaryButton("Pay " + money(amount) + " →");
        pay.setMaxWidth(Double.MAX_VALUE);
        pay.setOnAction(e -> completePayment());

        page.getChildren().addAll(header, receiverCard, methodCard, amountCard, pay);
        root.setCenter(page);

        scene = new Scene(root, HomeStage.homeStage.getWidth(),
                    HomeStage.homeStage.getHeight());
        updateMethodFields();
        return scene;
    }

    private void updateMethodFields() {
        if (paymentMethod == null || transactionField == null || methodHelp == null) return;
        String method = paymentMethod.getValue();
        if ("UPI".equals(method)) {
            methodHelp.setText("Enter your UPI ID to continue.");
            transactionField.setPromptText("UPI ID");
        } else if ("Credit / Debit Card".equals(method)) {
            methodHelp.setText("Enter card details for this dummy payment.");
            transactionField.setPromptText("Card Number");
        } else if ("Net Banking".equals(method)) {
            methodHelp.setText("Enter bank/customer reference for this dummy payment.");
            transactionField.setPromptText("Bank Reference");
        } else {
            methodHelp.setText("Scan/confirm the displayed QR payment in your real gateway later.");
            transactionField.setPromptText("QR Reference (optional)");
        }
    }

    private void completePayment() {
        if (amount <= 0) {
            alert(Alert.AlertType.ERROR, "Invalid Amount", "Payment amount must be greater than zero.");
            return;
        }
        String method = paymentMethod.getValue();
        String input = transactionField.getText() == null ? "" : transactionField.getText().trim();
        if (!"QR Payment".equals(method) && input.isEmpty()) {
            alert(Alert.AlertType.WARNING, "Details Required", "Please enter the requested payment detail.");
            return;
        }

        selectedPaymentMethod = method;
        transactionId = (input.isEmpty() ? "QR" : input) + "-" + System.currentTimeMillis();

        alert(Alert.AlertType.INFORMATION, "Payment Successful",
                "Payment completed successfully.\n\nAmount: " + money(amount)
                        + "\nReceiver: " + paymentDescription);
        if (onPaymentSuccess != null) onPaymentSuccess.run();
    }

    public String getSelectedPaymentMethod() { return selectedPaymentMethod; }
    public String getTransactionId() { return transactionId; }
    public String getReceiverId() { return receiverId; }
    public UserRole getReceiverRole() { return receiverRole; }
    public String getReferenceId() { return referenceId; }

    private void goBack() {
        if (onBack != null) onBack.run();
        else if (HomeStage.homeStage != null) HomeStage.homeStage.hide();
    }

    private VBox card() {
        VBox box = new VBox(9);
        box.setPadding(new Insets(18));
        box.setStyle(TravelerDashboard.cardStyle());
        return box;
    }

    private HBox summaryRow(String title, String value) {
        HBox row = new HBox(10);
        Label left = label(title, 12, TravelerDashboard.MUTED, false);
        Region sp = new Region();
        HBox.setHgrow(sp, Priority.ALWAYS);
        Label right = label(value, 13, TravelerDashboard.WHITE, true);
        row.getChildren().addAll(left, sp, right);
        return row;
    }

    private Label label(String text, double size, String color, boolean bold) {
        Label label = new Label(text == null ? "" : text);
        label.setWrapText(true);
        label.setStyle("-fx-text-fill:" + color + ";-fx-font-size:" + size + "px;"
                + (bold ? "-fx-font-weight:bold;" : ""));
        return label;
    }

    private String inputStyle() {
        return "-fx-background-color:" + TravelerDashboard.CARD + ";"
                + "-fx-border-color:" + TravelerDashboard.BORDER + ";"
                + "-fx-border-radius:10;-fx-background-radius:10;"
                + "-fx-text-fill:" + TravelerDashboard.WHITE + ";"
                + "-fx-prompt-text-fill:" + TravelerDashboard.MUTED + ";"
                + "-fx-padding:10 13;";
    }

    private String money(double value) {
        return String.format("₹%,.2f", value);
    }

    private String safe(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value.trim();
    }

    private void alert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
