package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class OrganizerSettingsView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;

    // =========================================================
    // PROFILE
    // =========================================================

    private final TextField nameField =
            new TextField();

    private final TextField emailField =
            new TextField();

    private final TextField phoneField =
            new TextField();

    private final TextArea bioField =
            new TextArea();

    // =========================================================
    // NOTIFICATIONS
    // =========================================================

    private final CheckBox bookingNotifications =
            new CheckBox("Booking notifications");

    private final CheckBox requestNotifications =
            new CheckBox("Custom trip request notifications");

    private final CheckBox messageNotifications =
            new CheckBox("Traveler message notifications");

    private final CheckBox brandNotifications =
            new CheckBox("Brand sponsorship notifications");

    private final CheckBox communityNotifications =
            new CheckBox("Community notifications");

    private final CheckBox paymentNotifications =
            new CheckBox("Payment notifications");

    private final CheckBox emailNotifications =
            new CheckBox("Email notifications");

    private final CheckBox inAppNotifications =
            new CheckBox("In-app notifications");

    // =========================================================
    // BOOKING / TREK PREFERENCES
    // =========================================================

    private final ComboBox<String> bookingApprovalBox =
            new ComboBox<>();

    private final ComboBox<String> cancellationPolicyBox =
            new ComboBox<>();

    private final Spinner<Integer> minGroupSize =
            new Spinner<>(
                    1,
                    100,
                    1
            );

    private final Spinner<Integer> maxGroupSize =
            new Spinner<>(
                    1,
                    100,
                    20
            );

    // =========================================================
    // PRIVACY
    // =========================================================

    private final ComboBox<String> messagePermissionBox =
            new ComboBox<>();

    private final CheckBox showPhone =
            new CheckBox(
                    "Show my phone number on organizer profile"
            );

    private final CheckBox showEmail =
            new CheckBox(
                    "Show my email address on organizer profile"
            );

    // =========================================================
    // LANGUAGE / REGIONAL
    // =========================================================

    private final ComboBox<String> languageBox =
            new ComboBox<>();

    private final ComboBox<String> currencyBox =
            new ComboBox<>();

    private final ComboBox<String> timezoneBox =
            new ComboBox<>();

    // =========================================================
    // STATUS
    // =========================================================

    private final Label saveStatus =
            new Label();

    // =========================================================
    // CONSTRUCTOR
    // =========================================================


    // =========================================================
    // BUILD UI
    // =========================================================


    // =========================================================
    // FIELD
    // =========================================================

    private VBox field(
            String labelText,
            Control control
    ) {

        VBox box =
                new VBox(
                        6
                );

        Label label =
                OrganizerDashboard.label(
                        labelText,
                        11,
                        OrganizerDashboard.MUTED,
                        true
                );

        control.setMaxWidth(
                Double.MAX_VALUE
        );

        if (control instanceof TextField) {

            TextField field =
                    (TextField) control;

            field.setPrefHeight(
                    40
            );

            field.setStyle(
                    OrganizerDashboard.inputStyle()
            );
        }

        if (control instanceof TextArea) {

            TextArea area =
                    (TextArea) control;

            area.setStyle(
                    OrganizerDashboard.inputStyle()
            );
        }

        if (control instanceof ComboBox) {

            control.setStyle(
                    "-fx-background-color:" +
                            OrganizerDashboard.CARD_2 +
                            ";" +
                            "-fx-text-fill:" +
                            OrganizerDashboard.WHITE +
                            ";" +
                            "-fx-border-color:" +
                            OrganizerDashboard.BORDER +
                            ";" +
                            "-fx-border-radius:10;" +
                            "-fx-background-radius:10;"
            );
        }

        if (control instanceof Spinner) {

            control.setStyle(
                    "-fx-background-color:" +
                            OrganizerDashboard.CARD_2 +
                            ";" +
                            "-fx-border-color:" +
                            OrganizerDashboard.BORDER +
                            ";" +
                            "-fx-border-radius:10;" +
                            "-fx-background-radius:10;"
            );
        }

        box.getChildren().addAll(
                label,
                control
        );

        return box;
    }

    // =========================================================
    // TEXT AREA STYLE
    // =========================================================

    private void styleTextArea(
            TextArea area
    ) {

        area.setStyle(
                OrganizerDashboard.inputStyle()
        );
    }

    // =========================================================
    // CHECKBOX STYLE
    // =========================================================

    private void styleCheckBox(
            CheckBox checkBox
    ) {

        checkBox.setStyle(
                "-fx-text-fill:" +
                        OrganizerDashboard.WHITE +
                        ";" +
                        "-fx-font-size:13px;"
        );

        checkBox.setPadding(
                new Insets(
                        6,
                        0,
                        6,
                        0
                )
        );
    }

    // =========================================================
    // SAVE
    // =========================================================

    private void saveSettings() {

        String name =
                nameField
                        .getText()
                        .trim();

        String email =
                emailField
                        .getText()
                        .trim();

        if (name.isEmpty()) {

            showError(
                    "Organizer name cannot be empty."
            );

            return;
        }

        if (
                email.isEmpty()
                        ||
                !email.contains("@")
        ) {

            showError(
                    "Please enter a valid email address."
            );

            return;
        }

        if (
                minGroupSize.getValue()
                        >
                maxGroupSize.getValue()
        ) {

            showError(
                    "Minimum group size cannot be greater than maximum group size."
            );

            return;
        }

        saveStatus.setText(
                "✓ Settings saved successfully"
        );

        saveStatus.setTextFill(
                Color.web(
                        OrganizerDashboard.GREEN
                )
        );
    }

    // =========================================================
    // RESET
    // =========================================================

    private void resetSettings() {

        nameField.setText(
                "Organizer"
        );

        emailField.setText(
                "organizer@yatracoders.com"
        );

        phoneField.setText(
                "+91 9876543210"
        );

        bioField.setText(
                "Travel organizer at YatraSetu."
        );

        bookingApprovalBox.setValue(
                "Manual approval"
        );

        cancellationPolicyBox.setValue(
                "Moderate"
        );

        minGroupSize
                .getValueFactory()
                .setValue(
                        1
                );

        maxGroupSize
                .getValueFactory()
                .setValue(
                        20
                );

        messagePermissionBox.setValue(
                "Everyone"
        );

        showPhone.setSelected(
                false
        );

        showEmail.setSelected(
                false
        );

        languageBox.setValue(
                "English"
        );

        currencyBox.setValue(
                "INR (₹)"
        );

        timezoneBox.setValue(
                "India Standard Time (IST)"
        );

        bookingNotifications.setSelected(
                true
        );

        requestNotifications.setSelected(
                true
        );

        messageNotifications.setSelected(
                true
        );

        brandNotifications.setSelected(
                true
        );

        communityNotifications.setSelected(
                true
        );

        paymentNotifications.setSelected(
                true
        );

        emailNotifications.setSelected(
                true
        );

        inAppNotifications.setSelected(
                true
        );

        saveStatus.setText(
                "Settings reset"
        );

        saveStatus.setTextFill(
                Color.web(
                        OrganizerDashboard.MUTED
                )
        );
    }

    // =========================================================
    // DEACTIVATE
    // =========================================================

    private void confirmDeactivate() {

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Deactivate Account"
        );

        alert.setHeaderText(
                "Deactivate organizer account?"
        );

        alert.setContentText(
                "Your organizer account will be temporarily disabled."
        );

        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (
                                    result ==
                                            ButtonType.OK
                            ) {

                                showInfo(
                                        "Account Deactivated",
                                        "Account deactivation can be connected to the database here."
                                );
                            }
                        }
                );
    }

    // =========================================================
    // DELETE
    // =========================================================

    private void confirmDelete() {

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Delete Account"
        );

        alert.setHeaderText(
                "Permanently delete organizer account?"
        );

        alert.setContentText(
                "This action cannot be undone."
        );

        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (
                                    result ==
                                            ButtonType.OK
                            ) {

                                showInfo(
                                        "Delete Account",
                                        "Account deletion can be connected to the database here."
                                );
                            }
                        }
                );
    }

    // =========================================================
    // ERROR
    // =========================================================

    private void showError(
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(
                "Settings"
        );

        alert.setHeaderText(
                "Unable to save settings"
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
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


    public Scene getOrganizerSettingsViewScene(Runnable callBackScene) {

        VBox root = new VBox();

// Same page spacing as other Organizer views
        root.setSpacing(20);

        // Same page padding
        root.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        root.setFillWidth(true);


        callBack = callBackScene;


        // -----------------------------------------------------
        // HEADER
        // -----------------------------------------------------

        Label smallTitle =
                OrganizerDashboard.label(
                        "ORGANIZER ACCOUNT",
                        11,
                        OrganizerDashboard.GREEN,
                        true
                );

        Label title =
                OrganizerDashboard.label(
                        "Settings",
                        30,
                        OrganizerDashboard.WHITE,
                        true
                );

        Label description =
                OrganizerDashboard.label(
                        "Manage your profile, security, notifications, booking preferences and privacy.",
                        14,
                        OrganizerDashboard.MUTED,
                        false
                );

        VBox header =
                new VBox(
                        5,
                        smallTitle,
                        title,
                        description
                );

        // -----------------------------------------------------
        // PROFILE
        // -----------------------------------------------------

        VBox profileCard =
                OrganizerDashboard.card();

        profileCard.setSpacing(8);

        profileCard.getChildren().add(
                OrganizerDashboard.label(
                        "Profile",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        nameField.setText(
                "Organizer"
        );

        emailField.setText(
                "organizer@yatracoders.com"
        );

        phoneField.setText(
                "+91 9876543210"
        );

        bioField.setText(
                "Travel organizer at YatraSetu."
        );

        bioField.setPrefRowCount(
                4
        );

        bioField.setWrapText(
                true
        );

        styleTextArea(
                bioField
        );

        profileCard.getChildren().addAll(

                field(
                        "Organizer Name",
                        nameField
                ),

                field(
                        "Email Address",
                        emailField
                ),

                field(
                        "Phone Number",
                        phoneField
                ),

                field(
                        "Organizer Bio",
                        bioField
                )
        );

        // -----------------------------------------------------
        // ACCOUNT & SECURITY
        // -----------------------------------------------------

        VBox securityCard =
                OrganizerDashboard.card();

        securityCard.setSpacing(8);

        securityCard.getChildren().add(
                OrganizerDashboard.label(
                        "Account & Security",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        Label passwordInfo =
                OrganizerDashboard.label(
                        "Keep your organizer account secure with a strong password.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                );

        Button changePassword =
                OrganizerDashboard.outlineButton(
                        "Change Password"
                );

        Button changeEmail =
                OrganizerDashboard.outlineButton(
                        "Change Email"
                );

        CheckBox twoFactor =
                new CheckBox(
                        "Enable two-factor authentication"
                );

        styleCheckBox(
                twoFactor
        );

        securityCard.getChildren().addAll(
                passwordInfo,
                changePassword,
                changeEmail,
                twoFactor
        );

        changePassword.setOnAction(
                e -> showInfo(
                        "Change Password",
                        "Password change screen can be connected here."
                )
        );

        changeEmail.setOnAction(
                e -> showInfo(
                        "Change Email",
                        "Email change screen can be connected here."
                )
        );

        // -----------------------------------------------------
        // NOTIFICATIONS
        // -----------------------------------------------------

        VBox notificationCard =
                OrganizerDashboard.card();

        notificationCard.setSpacing(8);

        notificationCard.getChildren().add(
                OrganizerDashboard.label(
                        "Notifications",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        bookingNotifications.setSelected(
                true
        );

        requestNotifications.setSelected(
                true
        );

        messageNotifications.setSelected(
                true
        );

        brandNotifications.setSelected(
                true
        );

        communityNotifications.setSelected(
                true
        );

        paymentNotifications.setSelected(
                true
        );

        emailNotifications.setSelected(
                true
        );

        inAppNotifications.setSelected(
                true
        );

        styleCheckBox(
                bookingNotifications
        );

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
                communityNotifications
        );

        styleCheckBox(
                paymentNotifications
        );

        styleCheckBox(
                emailNotifications
        );

        styleCheckBox(
                inAppNotifications
        );

        notificationCard.getChildren().addAll(
                bookingNotifications,
                requestNotifications,
                messageNotifications,
                brandNotifications,
                communityNotifications,
                paymentNotifications,
                emailNotifications,
                inAppNotifications
        );

        // -----------------------------------------------------
        // TREK / BOOKING PREFERENCES
        // -----------------------------------------------------

        VBox bookingCard =
                OrganizerDashboard.card();

        bookingCard.setSpacing(8);

        bookingCard.getChildren().add(
                OrganizerDashboard.label(
                        "Trek & Booking Preferences",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        bookingApprovalBox.getItems().addAll(
                "Manual approval",
                "Automatic approval"
        );

        bookingApprovalBox.setValue(
                "Manual approval"
        );

        cancellationPolicyBox.getItems().addAll(
                "Flexible",
                "Moderate",
                "Strict"
        );

        cancellationPolicyBox.setValue(
                "Moderate"
        );

        minGroupSize.setEditable(
                true
        );

        maxGroupSize.setEditable(
                true
        );

        bookingCard.getChildren().addAll(

                field(
                        "Booking Approval",
                        bookingApprovalBox
                ),

                field(
                        "Cancellation Policy",
                        cancellationPolicyBox
                ),

                field(
                        "Minimum Group Size",
                        minGroupSize
                ),

                field(
                        "Maximum Group Size",
                        maxGroupSize
                )
        );

        // -----------------------------------------------------
        // PRIVACY
        // -----------------------------------------------------

        VBox privacyCard =
                OrganizerDashboard.card();

        privacyCard.setSpacing(8);

        privacyCard.getChildren().add(
                OrganizerDashboard.label(
                        "Privacy",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        messagePermissionBox.getItems().addAll(
                "Everyone",
                "Confirmed travelers only",
                "Nobody"
        );

        messagePermissionBox.setValue(
                "Everyone"
        );

        showPhone.setSelected(
                false
        );

        showEmail.setSelected(
                false
        );

        styleCheckBox(
                showPhone
        );

        styleCheckBox(
                showEmail
        );

        privacyCard.getChildren().addAll(

                field(
                        "Who can message me?",
                        messagePermissionBox
                ),

                showPhone,

                showEmail
        );

        // -----------------------------------------------------
        // LANGUAGE & REGIONAL
        // -----------------------------------------------------

        VBox regionalCard =
                OrganizerDashboard.card();

        regionalCard.setSpacing(8);

        regionalCard.getChildren().add(
                OrganizerDashboard.label(
                        "Language & Regional",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        languageBox.getItems().addAll(
                "English",
                "Hindi",
                "Marathi"
        );

        languageBox.setValue(
                "English"
        );

        currencyBox.getItems().addAll(
                "INR (₹)",
                "USD ($)",
                "EUR (€)"
        );

        currencyBox.setValue(
                "INR (₹)"
        );

        timezoneBox.getItems().addAll(
                "India Standard Time (IST)",
                "UTC",
                "Eastern Time (ET)",
                "Central European Time (CET)"
        );

        timezoneBox.setValue(
                "India Standard Time (IST)"
        );

        regionalCard.getChildren().addAll(

                field(
                        "Language",
                        languageBox
                ),

                field(
                        "Currency",
                        currencyBox
                ),

                field(
                        "Time Zone",
                        timezoneBox
                )
        );

        // -----------------------------------------------------
        // DANGER ZONE
        // -----------------------------------------------------

        VBox dangerCard =
                OrganizerDashboard.card();

        dangerCard.setSpacing(8);

        dangerCard.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.CARD +
                        ";" +
                        "-fx-background-radius:18;" +
                        "-fx-border-color:#5A2A20;" +
                        "-fx-border-radius:18;"
        );

        dangerCard.getChildren().add(
                OrganizerDashboard.label(
                        "Danger Zone",
                        18,
                        OrganizerDashboard.ORANGE_LIGHT,
                        true
                )
        );

        Label dangerText =
                OrganizerDashboard.label(
                        "These actions can affect your organizer account permanently.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                );

        Button deactivateButton =
                OrganizerDashboard.outlineButton(
                        "Deactivate Account"
                );

        Button deleteButton =
                OrganizerDashboard.outlineButton(
                        "Delete Account"
                );

        dangerCard.getChildren().addAll(
                dangerText,
                deactivateButton,
                deleteButton
        );

        deactivateButton.setOnAction(
                e -> confirmDeactivate()
        );

        deleteButton.setOnAction(
                e -> confirmDelete()
        );

        // -----------------------------------------------------
        // ACTIONS
        // -----------------------------------------------------

        Button saveButton =
                OrganizerDashboard.primaryButton(
                        "Save Settings"
                );

        Button resetButton =
                OrganizerDashboard.outlineButton(
                        "Reset"
                );

        Button backButton =
                OrganizerDashboard.outlineButton(
                        "← Back to Dashboard"
                );

        saveButton.setOnAction(
                e -> saveSettings()
        );

        resetButton.setOnAction(
                e -> resetSettings()
        );

        backButton.setOnAction(
                e -> navigation.showHome(scene)
        );

        saveStatus.setText(
                ""
        );

        saveStatus.setStyle(
                "-fx-text-fill:" +
                        OrganizerDashboard.GREEN +
                        ";" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;"
        );

        HBox actions =
                new HBox(
                        12,
                        saveButton,
                        resetButton,
                        backButton,
                        saveStatus
                );

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        // -----------------------------------------------------
        // ADD EVERYTHING
        // -----------------------------------------------------

        root.getChildren().addAll(
                header,
                profileCard,
                securityCard,
                notificationCard,
                bookingCard,
                privacyCard,
                regionalCard,
                dangerCard,
                actions
        );
    
        OrganizerSidebar.SceneHolder sceneHolder =
                new OrganizerSidebar.SceneHolder();

        OrganizerSidebar sidebar =
                new OrganizerSidebar();

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Settings"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Settings",
                        "Manage organizer account and application preferences."
                )
        );

        pageRoot.setCenter(
                root
        );

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        sceneHolder.setScene(
                scene
        );

        return scene;
    }
}
