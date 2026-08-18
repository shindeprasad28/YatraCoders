package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;

import java.io.File;

public class PartnerProfileView extends VBox {

    private final PartnerDashboard dashboard;

    // =========================================================
    // PROFILE IMAGE
    // =========================================================

    private final StackPane profileImageBox =
            new StackPane();

    private ImageView profileImageView;

    // =========================================================
    // BASIC INFORMATION
    // =========================================================

    private final TextField nameField =
            new TextField();

    private final TextField emailField =
            new TextField();

    private final TextField phoneField =
            new TextField();

    private final TextField locationField =
            new TextField();

    private final TextField roleField =
            new TextField();

    private final TextField partnerIdField =
            new TextField();

    // =========================================================
    // PROFESSIONAL INFORMATION
    // =========================================================

    private final TextField categoryField =
            new TextField();

    private final TextField experienceField =
            new TextField();

    private final TextField skillsField =
            new TextField();

    private final TextField languagesField =
            new TextField();

    private final TextField serviceAreaField =
            new TextField();

    private final TextArea aboutField =
            new TextArea();

    // =========================================================
    // PROFESSIONAL LINKS
    // =========================================================

    private final TextField websiteField =
            new TextField();

    private final TextField instagramField =
            new TextField();

    private final TextField linkedinField =
            new TextField();

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public PartnerProfileView(
            PartnerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        setSpacing(18);

        setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        setMaxWidth(
                Double.MAX_VALUE
        );

        buildUI();

        /*
         * Dashboard मध्ये आधीपासून image असेल
         * तर Profile page वर दाखव.
         */
        refreshProfileImage();
    }

    // =========================================================
    // BUILD UI
    // =========================================================

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title =
                PartnerDashboard.label(
                        "Partner Profile",
                        22,
                        PartnerDashboard.WHITE,
                        true
                );

        Label subtitle =
                PartnerDashboard.label(
                        "Manage your personal and professional partner information.",
                        12,
                        PartnerDashboard.MUTED,
                        false
                );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // PROFILE SUMMARY
        // =====================================================

        VBox summaryCard =
                PartnerDashboard.card();

        HBox summary =
                new HBox(18);

        summary.setAlignment(
                Pos.CENTER_LEFT
        );

        // =====================================================
        // PROFILE AVATAR
        // =====================================================

        createProfileImageBox();

        VBox imageSection =
                new VBox(8);

        imageSection.setAlignment(
                Pos.CENTER
        );

        Button changePhoto =
                PartnerDashboard.outlineButton(
                        "Change Photo"
                );

        changePhoto.setPrefHeight(38);

        changePhoto.setOnAction(
                e -> chooseProfileImage()
        );

        imageSection.getChildren().addAll(
                profileImageBox,
                changePhoto
        );

        // =====================================================
        // PROFILE INFORMATION
        // =====================================================

        VBox profileInfo =
                new VBox(5);

        Label profileName =
                PartnerDashboard.label(
                        "Aniket",
                        20,
                        PartnerDashboard.WHITE,
                        true
                );

        Label profileRole =
                PartnerDashboard.label(
                        "Freelancer Partner",
                        12,
                        PartnerDashboard.ORANGE,
                        true
                );

        Label profileLocation =
                PartnerDashboard.label(
                        "Pune, Maharashtra",
                        11,
                        PartnerDashboard.MUTED,
                        false
                );

        profileInfo.getChildren().addAll(
                profileName,
                profileRole,
                profileLocation
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        summary.getChildren().addAll(
                imageSection,
                profileInfo,
                spacer
        );

        // =====================================================
        // VERIFIED BADGE
        // =====================================================

        Label verified =
                PartnerDashboard.label(
                        "✓ Verified Partner",
                        11,
                        PartnerDashboard.GREEN,
                        true
                );

        verified.setStyle(
                "-fx-text-fill:" +
                PartnerDashboard.GREEN +
                ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-color:" +
                PartnerDashboard.GREEN_DARK +
                ";" +
                "-fx-background-radius:10;" +
                "-fx-padding:7 12;"
        );

        summary.getChildren().add(
                verified
        );

        summaryCard.getChildren().add(
                summary
        );

        // =====================================================
        // ACCOUNT INFORMATION
        // =====================================================

        VBox accountCard =
                PartnerDashboard.card();

        accountCard.getChildren().add(
                PartnerDashboard.label(
                        "Account Information",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        nameField.setText(
                "Aniket"
        );

        emailField.setText(
                "partner@yatracoders.com"
        );

        phoneField.setText(
                "+91 9876543210"
        );

        locationField.setText(
                "Pune, Maharashtra"
        );

        roleField.setText(
                "Freelancer Partner"
        );

        partnerIdField.setText(
                "PTR-001"
        );

        roleField.setEditable(
                false
        );

        partnerIdField.setEditable(
                false
        );

        accountCard.getChildren().addAll(

                field(
                        "Full Name *",
                        nameField
                ),

                field(
                        "Email Address *",
                        emailField
                ),

                field(
                        "Phone Number *",
                        phoneField
                ),

                field(
                        "Location",
                        locationField
                ),

                field(
                        "Role",
                        roleField
                ),

                field(
                        "Partner ID",
                        partnerIdField
                )
        );

        // =====================================================
        // PROFESSIONAL INFORMATION
        // =====================================================

        VBox professionalCard =
                PartnerDashboard.card();

        professionalCard.getChildren().add(
                PartnerDashboard.label(
                        "Professional Information",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        categoryField.setText(
                "Event & Travel Services"
        );

        experienceField.setText(
                "3 Years"
        );

        skillsField.setText(
                "Event Planning, Travel Planning, Coordination"
        );

        languagesField.setText(
                "Marathi, Hindi, English"
        );

        serviceAreaField.setText(
                "Pune, Mumbai, Maharashtra"
        );

        aboutField.setText(
                "Professional partner helping organizers and brands "
                + "with event, travel and coordination services."
        );

        aboutField.setPrefRowCount(
                5
        );

        aboutField.setWrapText(
                true
        );

        professionalCard.getChildren().addAll(

                field(
                        "Professional Category",
                        categoryField
                ),

                field(
                        "Years of Experience",
                        experienceField
                ),

                field(
                        "Skills",
                        skillsField
                ),

                field(
                        "Languages",
                        languagesField
                ),

                field(
                        "Service Area",
                        serviceAreaField
                ),

                textAreaField(
                        "About",
                        aboutField
                )
        );

        // =====================================================
        // PROFESSIONAL LINKS
        // =====================================================

        VBox linksCard =
                PartnerDashboard.card();

        linksCard.getChildren().add(
                PartnerDashboard.label(
                        "Professional Links",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        websiteField.setPromptText(
                "https://yourwebsite.com"
        );

        instagramField.setPromptText(
                "https://instagram.com/username"
        );

        linkedinField.setPromptText(
                "https://linkedin.com/in/username"
        );

        linksCard.getChildren().addAll(

                field(
                        "Website",
                        websiteField
                ),

                field(
                        "Instagram",
                        instagramField
                ),

                field(
                        "LinkedIn",
                        linkedinField
                )
        );

        // =====================================================
        // ACCOUNT STATUS
        // =====================================================

        VBox statusCard =
                PartnerDashboard.card();

        statusCard.getChildren().add(
                PartnerDashboard.label(
                        "Account & Verification",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        statusCard.getChildren().addAll(

                statusRow(
                        "Account Status",
                        "● Active",
                        PartnerDashboard.GREEN
                ),

                statusRow(
                        "Email Verification",
                        "✓ Verified",
                        PartnerDashboard.GREEN
                ),

                statusRow(
                        "Phone Verification",
                        "✓ Verified",
                        PartnerDashboard.GREEN
                ),

                statusRow(
                        "Identity Verification",
                        "Pending",
                        PartnerDashboard.ORANGE
                ),

                statusRow(
                        "Service Visibility",
                        "● Public",
                        PartnerDashboard.GREEN
                )
        );

        // =====================================================
        // ACTION BUTTONS
        // =====================================================

        Button saveButton =
                PartnerDashboard.primaryButton(
                        "Save Profile"
                );

        Button closeButton =
                PartnerDashboard.outlineButton(
                        "Close"
                );

        saveButton.setPrefHeight(
                42
        );

        closeButton.setPrefHeight(
                42
        );

        saveButton.setOnAction(
                e -> saveProfile()
        );

        closeButton.setOnAction(
                e -> closeProfile()
        );

        HBox actions =
                new HBox(10);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        actions.getChildren().addAll(
                saveButton,
                closeButton
        );

        // =====================================================
        // ADD EVERYTHING
        // =====================================================

        getChildren().addAll(
                header,
                summaryCard,
                accountCard,
                professionalCard,
                linksCard,
                statusCard,
                actions
        );
    }

    // =========================================================
    // CREATE PROFILE IMAGE BOX
    // =========================================================

    private void createProfileImageBox() {

        profileImageBox.setPrefSize(
                90,
                90
        );

        profileImageBox.setMinSize(
                90,
                90
        );

        profileImageBox.setMaxSize(
                90,
                90
        );

        profileImageBox.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.ORANGE +
                ";" +
                "-fx-background-radius:50%;"
        );

        Label defaultAvatar =
                PartnerDashboard.label(
                        "A",
                        28,
                        PartnerDashboard.WHITE,
                        true
                );

        defaultAvatar.setAlignment(
                Pos.CENTER
        );

        profileImageBox.getChildren().clear();

        profileImageBox.getChildren().add(
                defaultAvatar
        );
    }

    // =========================================================
    // REFRESH PROFILE IMAGE
    // =========================================================

    public void refreshProfileImage() {

        Image image =
                dashboard.getProfileImage();

        if (image == null) {

            createProfileImageBox();

            return;
        }

        profileImageView =
                new ImageView(image);

        profileImageView.setFitWidth(
                90
        );

        profileImageView.setFitHeight(
                90
        );

        profileImageView.setPreserveRatio(
                false
        );

        profileImageView.setSmooth(
                true
        );

        Circle clip =
                new Circle(
                        45,
                        45,
                        45
                );

        profileImageView.setClip(
                clip
        );

        profileImageBox.getChildren().clear();

        profileImageBox.getChildren().add(
                profileImageView
        );
    }

    // =========================================================
    // CHOOSE PROFILE IMAGE
    // =========================================================

    private void chooseProfileImage() {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Choose Profile Image"
        );

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Image Files",
                        "*.png",
                        "*.jpg",
                        "*.jpeg",
                        "*.webp"
                )
        );

        File file =
                chooser.showOpenDialog(
                        getScene() == null
                                ? null
                                : getScene().getWindow()
                );

        if (file == null) {
            return;
        }

        Image image =
                new Image(
                        file.toURI().toString()
                );

        /*
         * सर्वात important line:
         *
         * Dashboard मध्ये image save होते.
         *
         * त्यामुळे Top Bar आणि Profile दोन्ही
         * same image वापरतात.
         */
        dashboard.setProfileImage(
                image
        );

        /*
         * Current Profile page सुद्धा लगेच update.
         */
        refreshProfileImage();
    }

    // =========================================================
    // FIELD
    // =========================================================

    private VBox field(
            String labelText,
            TextField field
    ) {

        VBox box =
                new VBox(6);

        Label label =
                PartnerDashboard.label(
                        labelText,
                        11,
                        PartnerDashboard.MUTED,
                        true
                );

        field.setPrefHeight(
                40
        );

        field.setMaxWidth(
                Double.MAX_VALUE
        );

        field.setStyle(
                PartnerDashboard.inputStyle()
        );

        box.getChildren().addAll(
                label,
                field
        );

        VBox.setVgrow(
                field,
                Priority.NEVER
        );

        return box;
    }

    // =========================================================
    // TEXT AREA FIELD
    // =========================================================

    private VBox textAreaField(
            String labelText,
            TextArea area
    ) {

        VBox box =
                new VBox(6);

        Label label =
                PartnerDashboard.label(
                        labelText,
                        11,
                        PartnerDashboard.MUTED,
                        true
                );

        area.setMaxWidth(
                Double.MAX_VALUE
        );

        area.setStyle(
                PartnerDashboard.inputStyle()
        );

        box.getChildren().addAll(
                label,
                area
        );

        return box;
    }

    // =========================================================
    // STATUS ROW
    // =========================================================

    private HBox statusRow(
            String title,
            String value,
            String color
    ) {

        HBox row =
                new HBox(10);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        Label titleLabel =
                PartnerDashboard.label(
                        title,
                        12,
                        PartnerDashboard.MUTED,
                        true
                );

        Label valueLabel =
                PartnerDashboard.label(
                        value,
                        12,
                        color,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        row.getChildren().addAll(
                titleLabel,
                spacer,
                valueLabel
        );

        return row;
    }

    // =========================================================
    // SAVE PROFILE
    // =========================================================

    private void saveProfile() {

        String name =
                nameField.getText().trim();

        String email =
                emailField.getText().trim();

        String phone =
                phoneField.getText().trim();

        String category =
                categoryField.getText().trim();

        String about =
                aboutField.getText().trim();

        // =====================================================
        // NAME
        // =====================================================

        if (name.isEmpty()) {

            showAlert(
                    "Profile",
                    "Full name cannot be empty."
            );

            return;
        }

        // =====================================================
        // EMAIL
        // =====================================================

        if (
                email.isEmpty()
                        ||
                !email.contains("@")
                        ||
                !email.contains(".")
        ) {

            showAlert(
                    "Profile",
                    "Please enter a valid email address."
            );

            return;
        }

        // =====================================================
        // PHONE
        // =====================================================

        if (phone.isEmpty()) {

            showAlert(
                    "Profile",
                    "Phone number cannot be empty."
            );

            return;
        }

        // =====================================================
        // CATEGORY
        // =====================================================

        if (category.isEmpty()) {

            showAlert(
                    "Profile",
                    "Please enter your professional category."
            );

            return;
        }

        // =====================================================
        // ABOUT
        // =====================================================

        if (about.isEmpty()) {

            showAlert(
                    "Profile",
                    "Please add a short description about yourself."
            );

            return;
        }

        // =====================================================
        // SUCCESS
        // =====================================================

        showAlert(
                "Profile Updated",
                "Your partner profile has been updated successfully."
        );
    }

    // =========================================================
    // CLOSE
    // =========================================================

    private void closeProfile() {

        dashboard.closeTopOverlay();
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