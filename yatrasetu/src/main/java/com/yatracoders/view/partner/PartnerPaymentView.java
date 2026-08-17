package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class PartnerPaymentView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerPaymentView(
            PartnerDashboard dashboard
    ) {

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
    // BUILD UI
    // =========================================================

    private void buildUI() {

        // =====================================================
        // TOP ACTIONS
        // =====================================================

        HBox topActions = new HBox(12);

        topActions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button back =
                PartnerDashboard.outlineButton(
                        "← Back to Earnings"
                );

        back.setOnAction(
                e -> dashboard.showEarnings()
        );

        Button settings =
                PartnerDashboard.outlineButton(
                        "Payment Settings"
                );

        settings.setOnAction(
                e -> dashboard.showPaymentSettings()
        );

        topActions.getChildren().addAll(
                back,
                settings
        );

        getChildren().add(topActions);

        // =====================================================
        // HEADER
        // =====================================================

        getChildren().add(
                PartnerDashboard.sectionTitle(
                        "Payments",
                        "View your payment history and payout activity."
                )
        );

        // =====================================================
        // PAYMENT SUMMARY
        // =====================================================

        HBox stats = new HBox(16);

        stats.getChildren().addAll(

                PartnerDashboard.statCard(
                        "AVAILABLE",
                        "₹5,400",
                        "Ready for payout"
                ),

                PartnerDashboard.statCard(
                        "PENDING",
                        "₹8,200",
                        "Processing"
                ),

                PartnerDashboard.statCard(
                        "TOTAL PAID",
                        "₹43,100",
                        "Successfully paid"
                )
        );

        getChildren().add(stats);

        // =====================================================
        // PAYMENT HISTORY
        // =====================================================

        VBox history =
                PartnerDashboard.card();

        history.getChildren().add(
                PartnerDashboard.label(
                        "Payment History",
                        20,
                        PartnerDashboard.TEXT,
                        true
                )
        );

        history.getChildren().add(
                paymentRow(
                        "Wedding Photography",
                        "15 June 2026",
                        "₹15,000",
                        "Paid"
                )
        );

        history.getChildren().add(
                paymentRow(
                        "Corporate Event",
                        "02 June 2026",
                        "₹12,500",
                        "Paid"
                )
        );

        history.getChildren().add(
                paymentRow(
                        "Brand Campaign",
                        "28 May 2026",
                        "₹8,000",
                        "Pending"
                )
        );

        history.getChildren().add(
                paymentRow(
                        "Travel Content",
                        "17 May 2026",
                        "₹6,500",
                        "Paid"
                )
        );

        getChildren().add(history);
    }

    // =========================================================
    // PAYMENT ROW
    // =========================================================

    private HBox paymentRow(
            String project,
            String date,
            String amount,
            String status
    ) {

        HBox row = new HBox(16);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(14)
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

        VBox info = new VBox(4);

        info.getChildren().addAll(

                PartnerDashboard.label(
                        project,
                        14,
                        PartnerDashboard.TEXT,
                        true
                ),

                PartnerDashboard.label(
                        date,
                        11,
                        PartnerDashboard.MUTED,
                        false
                )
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