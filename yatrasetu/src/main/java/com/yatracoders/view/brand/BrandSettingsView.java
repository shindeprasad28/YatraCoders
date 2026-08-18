package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class BrandSettingsView extends VBox {

    private final BrandDashboard dashboard;

    private final CheckBox requestNotifications =
            new CheckBox();

    private final CheckBox messageNotifications =
            new CheckBox();

    private final CheckBox brandNotifications =
            new CheckBox();

    private final CheckBox emailNotifications =
            new CheckBox();

    public BrandSettingsView(BrandDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = BrandDashboard.label(
                "Settings",
                24,
                BrandDashboard.WHITE,
                true
        );

        Label subtitle = BrandDashboard.label(
                "Manage your brand account, notifications and workspace preferences.",
                12,
                BrandDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // ACCOUNT SETTINGS
        // =====================================================

        VBox accountCard = BrandDashboard.card();

        accountCard.getChildren().add(
                BrandDashboard.label(
                        "Account Settings",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        TextField displayName =
                createField("Brand Name");

        displayName.setText("Aniket");

        TextField email =
                createField("Email Address");

        email.setText(
                "brand@yatracoders.com"
        );

        TextField phone =
                createField("Phone Number");

        phone.setText(
                "+91 9876543210"
        );

        accountCard.getChildren().addAll(
                field("Display Name", displayName),
                field("Email Address", email),
                field("Phone Number", phone)
        );

        // =====================================================
        // NOTIFICATION SETTINGS
        // =====================================================

        VBox notificationCard =
                BrandDashboard.card();

        notificationCard.getChildren().add(
                BrandDashboard.label(
                        "Notification Preferences",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        requestNotifications.setText(
                "New organizer requests"
        );

        messageNotifications.setText(
                "New private messages"
        );

        brandNotifications.setText(
                "New brand opportunities"
        );

        emailNotifications.setText(
                "Email notifications"
        );

        requestNotifications.setSelected(true);
        messageNotifications.setSelected(true);
        brandNotifications.setSelected(true);
        emailNotifications.setSelected(false);

        styleCheckBox(
                requestNotifications
        );

        styleCheckBox(
                messageNotifications
        );

        styleCheckBox(
                brandNotifications
        );

        styleCheckBox(
                emailNotifications
        );

        notificationCard.getChildren().addAll(
                notificationRow(
                        requestNotifications,
                        "Receive alerts when organizers send you service requests."
                ),

                notificationRow(
                        messageNotifications,
                        "Get notified when someone sends you a private message."
                ),

                notificationRow(
                        brandNotifications,
                        "Receive new opportunities from brands looking for brands."
                ),

                notificationRow(
                        emailNotifications,
                        "Receive important account updates through email."
                )
        );

        // =====================================================
        // PARTNER VISIBILITY
        // =====================================================

        VBox visibilityCard =
                BrandDashboard.card();

        visibilityCard.getChildren().add(
                BrandDashboard.label(
                        "Partner Visibility",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        CheckBox available =
                new CheckBox(
                        "Available for new projects"
                );

        available.setSelected(true);

        styleCheckBox(
                available
        );

        Label visibilityInfo =
                BrandDashboard.label(
                        "When enabled, organizers and brands can discover your profile and approach you for services.",
                        11,
                        BrandDashboard.MUTED,
                        false
                );

        visibilityInfo.setWrapText(true);

        visibilityCard.getChildren().addAll(
                available,
                visibilityInfo
        );

        // =====================================================
        // SECURITY
        // =====================================================

        VBox securityCard =
                BrandDashboard.card();

        securityCard.getChildren().add(
                BrandDashboard.label(
                        "Security",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        Button changePassword =
                BrandDashboard.outlineButton(
                        "Change Password"
                );

        Button logout =
                BrandDashboard.outlineButton(
                        "Logout"
                );

        changePassword.setOnAction(
                e -> showAlert(
                        "Change Password",
                        "Password change functionality can be connected to the authentication system."
                )
        );

        logout.setOnAction(
                e -> dashboard.showLogout()
        );

        HBox securityActions =
                new HBox(
                        10,
                        changePassword,
                        logout
                );

        securityCard.getChildren().add(
                securityActions
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        HBox actions = new HBox(10);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button save =
                BrandDashboard.primaryButton(
                        "Save Settings"
                );

        Button cancel =
                BrandDashboard.outlineButton(
                        "Cancel"
                );

        save.setOnAction(
                e -> saveSettings()
        );

        cancel.setOnAction(
                e -> dashboard.showHome()
        );

        actions.getChildren().addAll(
                save,
                cancel
        );

        // =====================================================
        // ADD EVERYTHING
        // =====================================================

        getChildren().addAll(
                header,
                accountCard,
                notificationCard,
                visibilityCard,
                securityCard,
                actions
        );
    }

    // =========================================================
    // FIELD
    // =========================================================

    private VBox field(
            String labelText,
            TextField field
    ) {

        VBox box = new VBox(6);

        Label label =
                BrandDashboard.label(
                        labelText,
                        11,
                        BrandDashboard.MUTED,
                        true
                );

        box.getChildren().addAll(
                label,
                field
        );

        return box;
    }

    // =========================================================
    // CREATE FIELD
    // =========================================================

    private TextField createField(
            String prompt
    ) {

        TextField field =
                new TextField();

        field.setPromptText(
                prompt
        );

        field.setPrefHeight(40);

        field.setMaxWidth(
                Double.MAX_VALUE
        );

        field.setStyle(
                BrandDashboard.inputStyle()
        );

        return field;
    }

    // =========================================================
    // NOTIFICATION ROW
    // =========================================================

    private VBox notificationRow(
            CheckBox checkBox,
            String description
    ) {

        VBox row = new VBox(4);

        row.setPadding(
                new Insets(8, 0, 8, 0)
        );

        Label descriptionLabel =
                BrandDashboard.label(
                        description,
                        10,
                        BrandDashboard.MUTED,
                        false
                );

        descriptionLabel.setWrapText(true);

        row.getChildren().addAll(
                checkBox,
                descriptionLabel
        );

        return row;
    }

    // =========================================================
    // CHECKBOX STYLE
    // =========================================================

    private void styleCheckBox(
            CheckBox checkBox
    ) {

        checkBox.setTextFill(
                javafx.scene.paint.Color.web(
                        BrandDashboard.WHITE
                )
        );

        checkBox.setStyle(
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:" +
                BrandDashboard.WHITE +
                ";"
        );

        checkBox.setCursor(
                javafx.scene.Cursor.HAND
        );
    }

    // =========================================================
    // SAVE
    // =========================================================

    private void saveSettings() {

        showAlert(
                "Settings Saved",
                "Your brand settings have been updated successfully."
        );
    }

    // =========================================================
    // ALERT
    // =========================================================

    private void showAlert(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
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
}