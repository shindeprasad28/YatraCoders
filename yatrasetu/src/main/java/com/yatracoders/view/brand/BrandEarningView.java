package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class BrandEarningView extends VBox {

    private final BrandDashboard dashboard;

    public BrandEarningView(BrandDashboard dashboard) {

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
                BrandDashboard.BG +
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
                BrandDashboard.sectionTitle(
                        "Earnings Overview",
                        "Track sponsorship income, campaign earnings, payments and payouts."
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
                BrandDashboard.statCard(
                        "TOTAL EARNINGS",
                        "₹48,500",
                        "All-time earnings"
                );

        VBox thisMonth =
                BrandDashboard.statCard(
                        "THIS MONTH",
                        "₹12,800",
                        "Current month"
                );

        VBox pending =
                BrandDashboard.statCard(
                        "PENDING",
                        "₹5,400",
                        "Awaiting payment"
                );

        VBox paid =
                BrandDashboard.statCard(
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
                BrandDashboard.card();

        Label paymentTitle =
                BrandDashboard.label(
                        "Payments & Payouts",
                        20,
                        BrandDashboard.TEXT,
                        true
                );

        Label paymentDescription =
                BrandDashboard.label(
                        "View payment history, payout status and manage your payment details.",
                        12,
                        BrandDashboard.MUTED,
                        false
                );

        // =====================================================
        // BUTTONS
        // =====================================================

        Button viewPayments =
                BrandDashboard.primaryButton(
                        "View Payments"
                );

        viewPayments.setPrefHeight(44);
        viewPayments.setPrefWidth(160);

        viewPayments.setOnAction(
                e -> dashboard.showPayment()
        );

        Button paymentSettings =
                BrandDashboard.outlineButton(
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
                BrandDashboard.card();

        Label recentTitle =
                BrandDashboard.label(
                        "Recent Earnings",
                        20,
                        BrandDashboard.TEXT,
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
                BrandDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                BrandDashboard.BORDER +
                ";" +
                "-fx-border-radius:12;"
        );

        VBox info = new VBox(3);

        Label projectLabel =
                BrandDashboard.label(
                        project,
                        14,
                        BrandDashboard.TEXT,
                        true
                );

        Label clientLabel =
                BrandDashboard.label(
                        client,
                        11,
                        BrandDashboard.MUTED,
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
                BrandDashboard.label(
                        amount,
                        15,
                        BrandDashboard.TEXT,
                        true
                );

        String statusColor =
                status.equalsIgnoreCase("Paid")
                        ? BrandDashboard.GREEN
                        : BrandDashboard.ORANGE;

        Label statusLabel =
                BrandDashboard.label(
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