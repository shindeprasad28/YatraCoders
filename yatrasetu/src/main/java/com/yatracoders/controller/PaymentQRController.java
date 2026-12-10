package com.yatracoders.controller;

import com.google.gson.JsonObject;
import com.yatracoders.service.RazorpayService;
import com.yatracoders.view.common.PaymentQRView;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.stage.Stage;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Starts a Razorpay-hosted payment link and waits for a verified paid status.
 */
public class PaymentQRController {
    private final RazorpayService razorpayService = new RazorpayService();
    private Timer pollTimer;
    private String paymentLinkId;
    private PaymentQRView view;
    private Runnable onPaymentSuccess;
    private boolean closed;

    public void setOnPaymentSuccess(Runnable onPaymentSuccess) {
        this.onPaymentSuccess = onPaymentSuccess;
    }

    /** Razorpay's payment-link ID, available after the hosted link is created. */
    public String getPaymentLinkId() {
        return paymentLinkId;
    }

    public void show(Stage owner, double amountRupees, String referenceId, String description) {
        if (amountRupees <= 0)
            throw new IllegalArgumentException("Payment amount must be greater than zero.");
        closed = false;
        int amountPaise = (int) Math.round(amountRupees * 100);
        view = new PaymentQRView();
        view.onCancelled(this::close);
        view.onPayInBrowser(this::openHostedCheckout);
        view.show(owner, amountPaise, description);
        createPaymentLink(amountPaise, referenceId, description);
    }

    private void createPaymentLink(int amountPaise, String referenceId, String description) {
        Task<JsonObject> task = new Task<>() {
            @Override
            protected JsonObject call() throws Exception {
                return razorpayService.createPaymentLinkFull(referenceId, amountPaise, description);
            }
        };
        task.setOnSucceeded(event -> {
            if (closed)
                return;
            JsonObject response = task.getValue();
            if (response != null && response.has("id") && response.has("short_url")) {
                paymentLinkId = response.get("id").getAsString();
                view.setPaymentUrl(response.get("short_url").getAsString());
                view.setStatus("Open Razorpay to scan the QR code and complete payment.", false);
                startPolling();
            } else
                view.setStatus("Razorpay could not create a payment link.", true);
        });
        task.setOnFailed(event -> {
            if (!closed)
                view.setStatus("Could not start payment: " + safeMessage(task.getException()), true);
        });
        Thread thread = new Thread(task, "razorpay-link-creation");
        thread.setDaemon(true);
        thread.start();
    }

    private void openHostedCheckout() {
        if (view != null)
            view.openPaymentUrl();
    }

    private void startPolling() {
        stopPolling();
        pollTimer = new Timer("razorpay-payment-status", true);
        pollTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                try {
                    String status = razorpayService.getPaymentLinkStatus(paymentLinkId);
                    Platform.runLater(() -> handleStatus(status));
                } catch (Exception ignored) {
                    /* keep an in-progress payment open on transient failures */ }
            }
        }, 2_000, 2_000);
    }

    private void handleStatus(String status) {
        if ("paid".equalsIgnoreCase(status)) {
            stopPolling();
            if (view != null)
                view.setStatus("Payment confirmed by Razorpay.", false);
            close();
            if (onPaymentSuccess != null)
                onPaymentSuccess.run();
        } else if ("expired".equalsIgnoreCase(status) || "cancelled".equalsIgnoreCase(status)) {
            stopPolling();
            if (view != null)
                view.setStatus("This payment link " + status + ". Please try again.", true);
        }
    }

    private void close() {
        if (closed)
            return;
        closed = true;
        stopPolling();
        if (view != null)
            view.close();
    }

    private void stopPolling() {
        if (pollTimer != null) {
            pollTimer.cancel();
            pollTimer = null;
        }
    }

    private String safeMessage(Throwable exception) {
        return exception == null || exception.getMessage() == null ? "unknown error" : exception.getMessage();
    }
}
