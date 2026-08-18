package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PartnerPaymentSettingsView extends VBox {

    private final PartnerDashboard dashboard;

    private TextField accountName;
    private TextField accountNumber;
    private TextField ifsc;
    private TextField upiId;

    public PartnerPaymentSettingsView(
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

        HBox actions = new HBox(12);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button back =
                PartnerDashboard.outlineButton(
                        "← Back to Earnings"
                );

        back.setOnAction(
                e -> dashboard.showEarnings()
        );

        Button payments =
                PartnerDashboard.outlineButton(
                        "View Payments"
                );

        payments.setOnAction(
                e -> dashboard.showPayment()
        );

        actions.getChildren().addAll(
                back,
                payments
        );

        getChildren().add(actions);

        // =====================================================
        // HEADER
        // =====================================================

        getChildren().add(
                PartnerDashboard.sectionTitle(
                        "Payment Settings",
                        "Manage your bank account and UPI payment details."
                )
        );

        // =====================================================
        // BANK DETAILS
        // =====================================================

        VBox bankCard =
                PartnerDashboard.card();

        bankCard.getChildren().add(
                PartnerDashboard.label(
                        "Bank Account",
                        20,
                        PartnerDashboard.TEXT,
                        true
                )
        );

        accountName =
                input(
                        "Account Holder Name",
                        "Enter account holder name"
                );

        accountNumber =
                input(
                        "Account Number",
                        "Enter account number"
                );

        ifsc =
                input(
                        "IFSC Code",
                        "Enter IFSC code"
                );

        ComboBox<String> bankType =
                new ComboBox<>();

        bankType.getItems().addAll(
                "Savings Account",
                "Current Account"
        );

        bankType.setValue(
                "Savings Account"
        );

        bankType.setPrefHeight(44);
        bankType.setMaxWidth(
                Double.MAX_VALUE
        );

        bankType.setStyle(
                PartnerDashboard.inputStyle()
        );

        bankCard.getChildren().addAll(
                field(
                        "Account Holder",
                        accountName
                ),
                field(
                        "Account Number",
                        accountNumber
                ),
                field(
                        "IFSC Code",
                        ifsc
                ),
                field(
                        "Account Type",
                        bankType
                )
        );

        getChildren().add(bankCard);

        // =====================================================
        // UPI
        // =====================================================

        VBox upiCard =
                PartnerDashboard.card();

        upiCard.getChildren().add(
                PartnerDashboard.label(
                        "UPI Details",
                        20,
                        PartnerDashboard.TEXT,
                        true
                )
        );

        upiId =
                input(
                        "UPI ID",
                        "example@upi"
                );

        upiCard.getChildren().add(
                field(
                        "UPI ID",
                        upiId
                )
        );

        getChildren().add(upiCard);

        // =====================================================
        // SAVE
        // =====================================================

        HBox saveBox = new HBox();

        saveBox.setAlignment(
                Pos.CENTER_RIGHT
        );

        Button save =
                PartnerDashboard.primaryButton(
                        "Save Payment Details"
                );

        save.setPrefHeight(46);
        save.setPrefWidth(200);

        save.setOnAction(
                e -> saveDetails()
        );

        saveBox.getChildren().add(save);

        getChildren().add(saveBox);
    }

    // =========================================================
    // INPUT
    // =========================================================

    private TextField input(
            String label,
            String prompt
    ) {

        TextField field = new TextField();

        field.setPromptText(prompt);
        field.setPrefHeight(44);

        field.setStyle(
                PartnerDashboard.inputStyle()
        );

        return field;
    }

    // =========================================================
    // FIELD
    // =========================================================

    private VBox field(
            String labelText,
            javafx.scene.Node input
    ) {

        VBox box = new VBox(6);

        Label label =
                PartnerDashboard.label(
                        labelText,
                        11,
                        PartnerDashboard.MUTED,
                        true
                );

        box.getChildren().addAll(
                label,
                input
        );

        return box;
    }

    // =========================================================
    // SAVE
    // =========================================================

    private void saveDetails() {

        // सध्या UI-only implementation.
        // Database/Firebase/API जोडताना इथे save logic ठेव.

        System.out.println(
                "Payment details saved."
        );

        System.out.println(
                "Account Holder: " +
                accountName.getText()
        );

        System.out.println(
                "Account Number: " +
                accountNumber.getText()
        );

        System.out.println(
                "IFSC: " +
                ifsc.getText()
        );

        System.out.println(
                "UPI: " +
                upiId.getText()
        );
    }
}