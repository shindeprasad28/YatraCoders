package com.yatracoders.view.common;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.awt.Desktop;
import java.net.URI;

/** Window which launches Razorpay's hosted checkout, including its UPI QR code. */
public class PaymentQRView {
    private Stage stage; private String paymentUrl; private Label status; private Button payButton;
    private Runnable onCancelled; private Runnable onPayInBrowser;
    public void onCancelled(Runnable callback) { onCancelled = callback; }
    public void onPayInBrowser(Runnable callback) { onPayInBrowser = callback; }

    public void show(Stage owner, int amountPaise, String description) {
        stage = new Stage(); stage.initOwner(owner); stage.initModality(Modality.APPLICATION_MODAL); stage.setTitle("Secure Razorpay Payment");
        Label title = new Label("Complete your payment securely"); title.setStyle("-fx-font-size:20px;-fx-font-weight:bold;");
        Label amount = new Label(String.format("Amount: ₹%,.2f", amountPaise / 100.0));
        Label detail = new Label(description == null ? "" : description); detail.setWrapText(true);
        Label help = new Label("Razorpay will display a UPI QR code in your browser. This window confirms payment automatically."); help.setWrapText(true);
        status = new Label("Preparing secure payment link…"); status.setWrapText(true);
        payButton = new Button("Open Razorpay & Pay"); payButton.setDisable(true); payButton.setDefaultButton(true);
        payButton.setOnAction(e -> { if (onPayInBrowser != null) onPayInBrowser.run(); });
        Button cancel = new Button("Cancel"); cancel.setOnAction(e -> { if (onCancelled != null) onCancelled.run(); });
        VBox root = new VBox(14, title, amount, detail, help, status, payButton, cancel);
        root.setPadding(new Insets(28)); root.setAlignment(Pos.CENTER_LEFT); root.setPrefWidth(430);
        stage.setScene(new Scene(root)); stage.setOnCloseRequest(e -> { if (onCancelled != null) onCancelled.run(); }); stage.show();
    }
    public void setPaymentUrl(String url) { paymentUrl = url; payButton.setDisable(false); }
    public void setStatus(String text, boolean error) { status.setText(text); status.setStyle(error ? "-fx-text-fill:#c62828;" : "-fx-text-fill:#2e7d32;"); }
    public void openPaymentUrl() {
        try {
            if (paymentUrl == null || !Desktop.isDesktopSupported()) { setStatus("Unable to open the payment page on this device.", true); return; }
            Desktop.getDesktop().browse(new URI(paymentUrl)); setStatus("Waiting for Razorpay to confirm payment…", false);
        } catch (Exception exception) { setStatus("Could not open payment page: " + exception.getMessage(), true); }
    }
    public void close() { if (stage != null) stage.close(); }
}
