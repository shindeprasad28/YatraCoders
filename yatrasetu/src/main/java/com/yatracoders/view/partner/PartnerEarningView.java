package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class PartnerEarningView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerEarningView(PartnerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(20);
        setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        setStyle(
                "-fx-background-color:" +
                PartnerDashboard.BG +
                ";"
        );

        buildUI();
    }

    // =========================================================
    // UI
    // =========================================================

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header =
                PartnerDashboard.sectionTitle(
                        "Earnings Overview",
                        "Track your earnings, payments and payouts."
                );

        getChildren().add(header);

        // =====================================================
        // STAT CARDS
        // =====================================================

        HBox stats = new HBox(16);

        stats.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox total =
                PartnerDashboard.statCard(
                        "TOTAL EARNINGS",
                        "₹48,500",
                        "All-time earnings"
                );

        VBox thisMonth =
                PartnerDashboard.statCard(
                        "THIS MONTH",
                        "₹12,800",
                        "Current month"
                );

        VBox pending =
                PartnerDashboard.statCard(
                        "PENDING",
                        "₹5,400",
                        "Awaiting payment"
                );

        VBox paid =
                PartnerDashboard.statCard(
                        "PAID",
                        "₹43,100",
                        "Successfully received"
                );

        stats.getChildren().addAll(
                total,
                thisMonth,
                pending,
                paid
        );

        getChildren().add(stats);

        // =====================================================
        // PAYMENT SECTION
        // =====================================================

        VBox paymentCard =
                PartnerDashboard.card();

        Label paymentTitle =
                PartnerDashboard.label(
                        "Payments & Payouts",
                        20,
                        PartnerDashboard.TEXT,
                        true
                );

        Label paymentDescription =
                PartnerDashboard.label(
                        "View payment history, payout status and manage your payment details.",
                        12,
                        PartnerDashboard.MUTED,
                        false
                );

        // =====================================================
        // BUTTONS
        // =====================================================

        Button viewPayments =
                PartnerDashboard.primaryButton(
                        "View Payments"
                );

        viewPayments.setPrefHeight(44);
        viewPayments.setPrefWidth(160);

        viewPayments.setOnAction(
                e -> dashboard.showPayment()
        );

        Button paymentSettings =
                PartnerDashboard.outlineButton(
                        "Payment Settings"
                );

        paymentSettings.setPrefHeight(44);
        paymentSettings.setPrefWidth(170);

        paymentSettings.setOnAction(
                e -> dashboard.showPaymentSettings()
        );

        HBox buttons = new HBox(12);

        buttons.setAlignment(
                Pos.CENTER_LEFT
        );

        buttons.getChildren().addAll(
                viewPayments,
                paymentSettings
        );

        paymentCard.getChildren().addAll(
                paymentTitle,
                paymentDescription,
                buttons
        );

        getChildren().add(paymentCard);

        // =====================================================
        // RECENT EARNINGS
        // =====================================================

        VBox recentCard =
                PartnerDashboard.card();

        Label recentTitle =
                PartnerDashboard.label(
                        "Recent Earnings",
                        20,
                        PartnerDashboard.TEXT,
                        true
                );

        recentCard.getChildren().add(
                recentTitle
        );

        recentCard.getChildren().add(
                earningRow(
                        "Wedding Photography",
                        "Organizer Project",
                        "₹15,000",
                        "Paid"
                )
        );

        recentCard.getChildren().add(
                earningRow(
                        "Event Management",
                        "Corporate Event",
                        "₹12,500",
                        "Paid"
                )
        );

        recentCard.getChildren().add(
                earningRow(
                        "Video Production",
                        "Brand Campaign",
                        "₹8,000",
                        "Pending"
                )
        );

        recentCard.getChildren().add(
                earningRow(
                        "Travel Content",
                        "Travel Organizer",
                        "₹6,500",
                        "Paid"
                )
        );

        getChildren().add(recentCard);
    }

    // =========================================================
    // EARNING ROW
    // =========================================================

    private HBox earningRow(
            String project,
            String client,
            String amount,
            String status
    ) {

        HBox row = new HBox(16);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(
                        14,
                        12,
                        14,
                        12
                )
        );

        row.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                PartnerDashboard.BORDER +
                ";" +
                "-fx-border-radius:12;"
        );

        VBox info = new VBox(3);

        Label projectLabel =
                PartnerDashboard.label(
                        project,
                        14,
                        PartnerDashboard.TEXT,
                        true
                );

        Label clientLabel =
                PartnerDashboard.label(
                        client,
                        11,
                        PartnerDashboard.MUTED,
                        false
                );

        info.getChildren().addAll(
                projectLabel,
                clientLabel
        );

        HBox.setHgrow(
                info,
                Priority.ALWAYS
        );

        Label amountLabel =
                PartnerDashboard.label(
                        amount,
                        15,
                        PartnerDashboard.TEXT,
                        true
                );

        String statusColor =
                status.equalsIgnoreCase("Paid")
                        ? PartnerDashboard.GREEN
                        : PartnerDashboard.ORANGE;

        Label statusLabel =
                PartnerDashboard.label(
                        status,
                        11,
                        statusColor,
                        true
                );

        row.getChildren().addAll(
                info,
                amountLabel,
                statusLabel
        );

        return row;
    }
}