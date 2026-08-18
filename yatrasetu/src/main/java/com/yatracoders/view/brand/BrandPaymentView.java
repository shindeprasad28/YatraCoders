package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class BrandPaymentView extends VBox {

    private final BrandDashboard dashboard;

    public BrandPaymentView(
            BrandDashboard dashboard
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
                BrandDashboard.BG +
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
                BrandDashboard.outlineButton(
                        "← Back to Earnings"
                );

        back.setOnAction(
                e -> dashboard.showEarnings()
        );

        Button settings =
                BrandDashboard.outlineButton(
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
                BrandDashboard.sectionTitle(
                        "Payments",
                        "View your payment history and payout activity."
                )
        );

        // =====================================================
        // PAYMENT SUMMARY
        // =====================================================

        HBox stats = new HBox(16);

        stats.getChildren().addAll(

                BrandDashboard.statCard(
                        "AVAILABLE",
                        "₹5,400",
                        "Ready for payout"
                ),

                BrandDashboard.statCard(
                        "PENDING",
                        "₹8,200",
                        "Processing"
                ),

                BrandDashboard.statCard(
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
                BrandDashboard.card();

        history.getChildren().add(
                BrandDashboard.label(
                        "Payment History",
                        20,
                        BrandDashboard.TEXT,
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
                BrandDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                BrandDashboard.BORDER +
                ";" +
                "-fx-border-radius:12;"
        );

        VBox info = new VBox(4);

        info.getChildren().addAll(

                BrandDashboard.label(
                        project,
                        14,
                        BrandDashboard.TEXT,
                        true
                ),

                BrandDashboard.label(
                        date,
                        11,
                        BrandDashboard.MUTED,
                        false
                )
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