package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;

import com.yatracoders.controller.TravelerController;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.Traveler;

import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;


import java.io.File;

public class TravelerProfileView {

    private Scene scene;

    private Runnable callbackScene;

    // =========================================================
    // PROFILE DATA
    // =========================================================

    private static String fullName =
            "Aniket Birajdar";

    private static String email =
            "aniket@example.com";

    private static String phone =
            "+91 98765 43210";

    private static String location =
            "Maharashtra, India";

    private static String bio =
            "Adventure traveler • Trekking • Exploring new places";

    // =========================================================
    // PAYMENT DETAILS
    // =========================================================

    private static String paymentMethod =
            "UPI";

    private static String upiId =
            "aniket@upi";

    private static String cardLastFour =
            "4242";

    private static String cardType =
            "Visa";

    private static String billingName =
            "Aniket Birajdar";

    private static String billingAddress =
            "Maharashtra, India";

    private static Image profileImage;

    public static Image getProfileImage() {
        return profileImage;
    }

    // =========================================================
    // COLORS
    // =========================================================

    private static final String BG =
            Sidebar.BG;

    private static final String CARD =
            Sidebar.CARD;

    private static final String BORDER =
            Sidebar.BORDER;

    private static final String WHITE =
            Sidebar.WHITE;

    private static final String TEXT =
            Sidebar.TEXT;

    private static final String MUTED =
            Sidebar.MUTED;

    private static final String GREEN =
            "#39E86A";

    private static final String ORANGE =
            "#FF841D";

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getTravelerProfileViewScene(
            Runnable callBackScene
    ) {

        this.callbackScene =
                callBackScene;

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                key -> navigate(
                        key,
                        callBackScene
                )
        );

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        Sidebar sidebar =
                new Sidebar();

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Traveler",
                        "Profile"
                )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        TopBar topBar =
                new TopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Profile",
                        "Manage your YatraSetu traveler profile"
                )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        VBox content =
                createProfileContent();

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setPannable(
                true
        );

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        pageRoot.setCenter(
                scroll
        );

        scene =
                new Scene(
                        pageRoot,
                       HomeStage.homeStage.getWidth(),
                    HomeStage.homeStage.getHeight()
                );

        return scene;
    }

 
    // =========================================================
    // SYNC TO CURRENT USER
    // =========================================================

         private void syncFromCurrentUser() {


                LoggedInUser currentUser =
                        Login.getCurrentUser();

                if (currentUser == null) {
                return;
                }

                TravelerController travelerController =
                        new TravelerController();

                Traveler traveler =
                        travelerController.getTraveler(
                                currentUser.getUid()
                        );

                // =====================================================
                // FALLBACK DATA FROM LOGGED IN USER
                // =====================================================

                if (currentUser.getDisplayName() != null
                        && !currentUser.getDisplayName()
                                .trim()
                                .isEmpty()) {

                fullName =
                        currentUser.getDisplayName()
                                .trim();
                }

                if (currentUser.getEmail() != null
                        && !currentUser.getEmail()
                                .trim()
                                .isEmpty()) {

                email =
                        currentUser.getEmail()
                                .trim();
                }

                // =====================================================
                // TRAVELER NOT FOUND
                // =====================================================

                if (traveler == null) {
                return;
                }

                // =====================================================
                // LOAD ACTUAL TRAVELER SIGNUP DATA
                // =====================================================

                if (traveler.getFullName() != null
                        && !traveler.getFullName()
                                .trim()
                                .isEmpty()) {

                fullName =
                        traveler.getFullName()
                                .trim();
                }

                if (traveler.getEmail() != null
                        && !traveler.getEmail()
                                .trim()
                                .isEmpty()) {

                email =
                        traveler.getEmail()
                                .trim();
                }

                if (traveler.getPhone() != null
                        && !traveler.getPhone()
                                .trim()
                                .isEmpty()) {

                phone =
                        traveler.getPhone()
                                .trim();
                }

                if (traveler.getLocation() != null
                        && !traveler.getLocation()
                                .trim()
                                .isEmpty()) {

                location =
                        traveler.getLocation()
                                .trim();
                }

                if (traveler.getBio() != null
                        && !traveler.getBio()
                                .trim()
                                .isEmpty()) {

                bio =
                        traveler.getBio()
                                .trim();
                }
        }

    // =========================================================
    // SYNC TO CURRENT USER
    // =========================================================
    private void syncToCurrentUser() {


LoggedInUser currentUser =
        Login.getCurrentUser();

if (currentUser == null) {
    return;
}

TravelerController travelerController =
        new TravelerController();

Traveler traveler =
        travelerController.getTraveler(
                currentUser.getUid()
        );

if (traveler == null) {
    return;
}

// =====================================================
// UPDATE TRAVELER OBJECT
// =====================================================

traveler.setFullName(fullName);
traveler.setEmail(email);
traveler.setPhone(phone);
traveler.setLocation(location);
traveler.setBio(bio);

// =====================================================
// SAVE THROUGH CONTROLLER
// =====================================================

travelerController.updateTraveler(
        traveler
);


}

    // =========================================================
    // PROFILE CONTENT
    // =========================================================

    private VBox createProfileContent() {

        syncFromCurrentUser();

        VBox content =
                new VBox(18);

        content.setPadding(
                new Insets(28)
        );

        content.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );

        // =====================================================
        // PROFILE HEADER CARD
        // =====================================================

        VBox profileCard =
                new VBox(18);

        profileCard.setPadding(
                new Insets(24)
        );

        profileCard.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:16;"
        );

        HBox header =
                new HBox(20);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        // =====================================================
        // PROFILE IMAGE
        // =====================================================

        StackPane imageContainer =
                new StackPane();

        imageContainer.setPrefSize(
                110,
                110
        );

        imageContainer.setMinSize(
                110,
                110
        );

        imageContainer.setMaxSize(
                110,
                110
        );

        imageContainer.setStyle(
                "-fx-background-color:" +
                ORANGE +
                ";" +
                "-fx-background-radius:55;"
        );

        ImageView imageView =
                new ImageView();

        imageView.setFitWidth(
                110
        );

        imageView.setFitHeight(
                110
        );

        imageView.setPreserveRatio(
                false
        );

        imageView.setStyle(
                "-fx-background-radius:55;"
        );

        Label initials =
                new Label(
                        getInitials(
                                fullName
                        )
                );

        initials.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:32px;" +
                "-fx-font-weight:bold;"
        );

        imageContainer.getChildren().add(
                initials
        );

        // =====================================================
        // CHANGE PHOTO
        // =====================================================

        Button changePhoto =
                new Button(
                        "Change Photo"
                );

        changePhoto.setStyle(
                "-fx-background-color:" +
                BG +
                ";" +
                "-fx-text-fill:" +
                GREEN +
                ";" +
                "-fx-border-color:" +
                GREEN +
                ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-padding:7 12;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        changePhoto.setOnAction(
                e -> selectProfileImage(
                        imageContainer,
                        imageView,
                        initials
                )
        );

        VBox photoBox =
                new VBox(8);

        photoBox.setAlignment(
                Pos.CENTER
        );

        photoBox.getChildren().addAll(
                imageContainer,
                changePhoto
        );

        // =====================================================
        // IDENTITY
        // =====================================================

        VBox identity =
                new VBox(7);

        Label name =
                new Label(
                        fullName
                );

        name.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:25px;" +
                "-fx-font-weight:bold;"
        );

        Label role =
                new Label(
                        "Traveler"
                );

        role.setStyle(
                "-fx-text-fill:" +
                GREEN +
                ";" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        Label locationLabel =
                new Label(
                        "📍 " + location
                );

        locationLabel.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:12px;"
        );

        Label bioLabel =
                new Label(
                        bio
                );

        bioLabel.setWrapText(
                true
        );

        bioLabel.setStyle(
                "-fx-text-fill:" +
                TEXT +
                ";" +
                "-fx-font-size:12px;"
        );

        identity.getChildren().addAll(
                name,
                role,
                locationLabel,
                bioLabel
        );

        HBox.setHgrow(
                identity,
                Priority.ALWAYS
        );

        // =====================================================
        // EDIT BUTTON
        // =====================================================

        Button edit =
                new Button(
                        "✎ Edit Profile"
                );

        edit.setStyle(
                "-fx-background-color:" +
                ORANGE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-padding:10 16;" +
                "-fx-cursor:hand;"
        );

        edit.setOnAction(
                e -> showEditProfileDialog(
                        imageContainer,
                        imageView,
                        initials
                )
        );

        header.getChildren().addAll(
                photoBox,
                identity,
                edit
        );

        profileCard.getChildren().add(
                header
        );

        // =====================================================
        // ACCOUNT INFORMATION
        // =====================================================

        VBox infoCard =
                createCard();

        infoCard.getChildren().addAll(

                createLabel(
                        "ACCOUNT INFORMATION",
                        12,
                        MUTED,
                        true
                ),

                createLabel(
                        "Email",
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        email,
                        14,
                        WHITE,
                        true
                ),

                createLabel(
                        "Phone",
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        phone,
                        14,
                        WHITE,
                        true
                ),

                createLabel(
                        "Location",
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        location,
                        14,
                        WHITE,
                        true
                )
        );

        // =====================================================
        // TRAVEL STATS
        // =====================================================

        HBox stats =
                new HBox(14);

        stats.getChildren().addAll(

                statCard(
                        "12",
                        "Trips Completed"
                ),

                statCard(
                        "8",
                        "Places Explored"
                ),

                statCard(
                        "4.9 ★",
                        "Traveler Rating"
                )
        );

        // =====================================================
        // PAYMENT DETAILS
        // =====================================================

        VBox paymentCard =
                createCard();

        paymentCard.getChildren().addAll(

                createLabel(
                        "PAYMENT DETAILS",
                        12,
                        MUTED,
                        true
                ),

                createLabel(
                        "Preferred Payment Method",
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        paymentMethod,
                        14,
                        WHITE,
                        true
                )
        );

        // =====================================================
        // UPI DETAILS
        // =====================================================

        if (upiId != null &&
                !upiId.trim().isEmpty()) {

            paymentCard.getChildren().addAll(

                    createLabel(
                            "UPI ID",
                            11,
                            MUTED,
                            false
                    ),

                    createLabel(
                            upiId,
                            14,
                            WHITE,
                            true
                    )
            );
        }

        // =====================================================
        // CARD DETAILS
        // =====================================================

        if (cardLastFour != null &&
                !cardLastFour.trim().isEmpty()) {

            String maskedCard =
                    "•••• •••• •••• " +
                    cardLastFour;

            paymentCard.getChildren().addAll(

                    createLabel(
                            "Saved Card",
                            11,
                            MUTED,
                            false
                    ),

                    createLabel(
                            cardType +
                            "  " +
                            maskedCard,
                            14,
                            WHITE,
                            true
                    )
            );
        }

        // =====================================================
        // BILLING DETAILS
        // =====================================================

        paymentCard.getChildren().addAll(

                createLabel(
                        "Billing Name",
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        billingName,
                        14,
                        WHITE,
                        true
                ),

                createLabel(
                        "Billing Address",
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        billingAddress,
                        14,
                        WHITE,
                        true
                )
        );

        // =====================================================
        // BIO
        // =====================================================

        VBox aboutCard =
                createCard();

        aboutCard.getChildren().addAll(

                createLabel(
                        "ABOUT TRAVELER",
                        12,
                        MUTED,
                        true
                ),

                createLabel(
                        bio,
                        13,
                        TEXT,
                        false
                )
        );

        // =====================================================
        // FINAL CONTENT
        // =====================================================

        content.getChildren().addAll(
                profileCard,
                infoCard,
                stats,
                paymentCard,
                aboutCard
        );

        return content;
    }

    // =========================================================
    // SELECT PROFILE IMAGE
    // =========================================================

    private void selectProfileImage(
            StackPane imageContainer,
            ImageView imageView,
            Label initials
    ) {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Select Profile Photo"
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
                        HomeStage.homeStage
                );

        if (file == null) {
            return;
        }

        Image image =
                new Image(
                        file.toURI().toString()
                );

        profileImage =
                image;

        TopBar.setProfileImage(
                image
        );

        imageView.setImage(
                image
        );

        imageView.setFitWidth(
                110
        );

        imageView.setFitHeight(
                110
        );

        imageView.setPreserveRatio(
                false
        );

        imageContainer.getChildren().clear();

        imageContainer.getChildren().add(
                imageView
        );

        imageContainer.setStyle(
                "-fx-background-color:" +
                BG +
                ";" +
                "-fx-background-radius:55;"
        );
    }

    // =========================================================
    // EDIT PROFILE
    // =========================================================

    private void showEditProfileDialog(
            StackPane imageContainer,
            ImageView imageView,
            Label initials
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Edit Traveler Profile"
        );

        dialog.setHeaderText(
                "Update your traveler information"
        );

        ButtonType saveButton =
                new ButtonType(
                        "Save Changes",
                        ButtonBar.ButtonData.OK_DONE
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        saveButton,
                        ButtonType.CANCEL
                );

        VBox form =
                new VBox(12);

        form.setPadding(
                new Insets(20)
        );

        // =====================================================
        // BASIC PROFILE FIELDS
        // =====================================================

        TextField nameField =
                new TextField(
                        fullName
                );

        nameField.setPromptText(
                "Full Name"
        );

        TextField emailField =
                new TextField(
                        email
                );

        emailField.setPromptText(
                "Email"
        );

        TextField phoneField =
                new TextField(
                        phone
                );

        phoneField.setPromptText(
                "Phone"
        );

        TextField locationField =
                new TextField(
                        location
                );

        locationField.setPromptText(
                "Location"
        );

        TextArea bioField =
                new TextArea(
                        bio
                );

        bioField.setPromptText(
                "Bio"
        );

        bioField.setPrefRowCount(
                3
        );

        // =====================================================
        // PAYMENT FIELDS
        // =====================================================

        ComboBox<String> paymentMethodField =
                new ComboBox<>();

        paymentMethodField.getItems().addAll(
                "UPI",
                "Credit Card",
                "Debit Card",
                "Net Banking"
        );

        paymentMethodField.setValue(
                paymentMethod
        );

        TextField upiField =
                new TextField(
                        upiId
                );

        upiField.setPromptText(
                "UPI ID"
        );

        TextField cardTypeField =
                new TextField(
                        cardType
                );

        cardTypeField.setPromptText(
                "Card Type"
        );

        TextField cardNumberField =
                new TextField(
                        cardLastFour
                );

        cardNumberField.setPromptText(
                "Last 4 digits of card"
        );

        TextField billingNameField =
                new TextField(
                        billingName
                );

        billingNameField.setPromptText(
                "Billing Name"
        );

        TextArea billingAddressField =
                new TextArea(
                        billingAddress
                );

        billingAddressField.setPromptText(
                "Billing Address"
        );

        billingAddressField.setPrefRowCount(
                2
        );

        // =====================================================
        // FORM
        // =====================================================

        form.getChildren().addAll(

                createLabel(
                        "Full Name",
                        11,
                        MUTED,
                        true
                ),

                nameField,

                createLabel(
                        "Email",
                        11,
                        MUTED,
                        true
                ),

                emailField,

                createLabel(
                        "Phone",
                        11,
                        MUTED,
                        true
                ),

                phoneField,

                createLabel(
                        "Location",
                        11,
                        MUTED,
                        true
                ),

                locationField,

                createLabel(
                        "Bio",
                        11,
                        MUTED,
                        true
                ),

                bioField,

                // -------------------------------------------------
                // PAYMENT SECTION
                // -------------------------------------------------

                createLabel(
                        "PAYMENT DETAILS",
                        12,
                        GREEN,
                        true
                ),

                createLabel(
                        "Preferred Payment Method",
                        11,
                        MUTED,
                        true
                ),

                paymentMethodField,

                createLabel(
                        "UPI ID",
                        11,
                        MUTED,
                        true
                ),

                upiField,

                createLabel(
                        "Card Type",
                        11,
                        MUTED,
                        true
                ),

                cardTypeField,

                createLabel(
                        "Card Last 4 Digits",
                        11,
                        MUTED,
                        true
                ),

                cardNumberField,

                createLabel(
                        "Billing Name",
                        11,
                        MUTED,
                        true
                ),

                billingNameField,

                createLabel(
                        "Billing Address",
                        11,
                        MUTED,
                        true
                ),

                billingAddressField
        );

        // =====================================================
        // FORM SCROLL
        // =====================================================

        ScrollPane formScroll =
                new ScrollPane(
                        form
                );

        formScroll.setFitToWidth(
                true
        );

        formScroll.setPrefHeight(
                600
        );

        formScroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-border-color:transparent;"
        );

        dialog.getDialogPane()
                .setContent(
                        formScroll
                );

        dialog.getDialogPane()
                .setStyle(
                        "-fx-background-color:" +
                        CARD +
                        ";"
                );

        // =====================================================
        // SAVE BUTTON STYLE
        // =====================================================

        Button save =
                (Button) dialog
                        .getDialogPane()
                        .lookupButton(
                                saveButton
                        );

        save.setStyle(
                "-fx-background-color:" +
                ORANGE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;"
        );

        // =====================================================
        // RESULT
        // =====================================================

        dialog.setResultConverter(
                button -> {

                    if (button == saveButton) {

                        // =================================================
                        // PROFILE
                        // =================================================

                        if (!nameField
                                .getText()
                                .trim()
                                .isEmpty()) {

                            fullName =
                                    nameField
                                            .getText()
                                            .trim();
                        }

                        if (!emailField
                                .getText()
                                .trim()
                                .isEmpty()) {

                            email =
                                    emailField
                                            .getText()
                                            .trim();
                        }

                        if (!phoneField
                                .getText()
                                .trim()
                                .isEmpty()) {

                            phone =
                                    phoneField
                                            .getText()
                                            .trim();
                        }

                        if (!locationField
                                .getText()
                                .trim()
                                .isEmpty()) {

                            location =
                                    locationField
                                            .getText()
                                            .trim();
                        }

                        bio =
                                bioField
                                        .getText()
                                        .trim();

                        // =================================================
                        // PAYMENT
                        // =================================================

                        if (paymentMethodField
                                .getValue() != null) {

                            paymentMethod =
                                    paymentMethodField
                                            .getValue();
                        }

                        upiId =
                                upiField
                                        .getText()
                                        .trim();

                        cardType =
                                cardTypeField
                                        .getText()
                                        .trim();

                        cardLastFour =
                                cardNumberField
                                        .getText()
                                        .trim();

                        if (cardLastFour.length() > 4) {

                            cardLastFour =
                                    cardLastFour.substring(
                                            cardLastFour.length() - 4
                                    );
                        }

                        billingName =
                                billingNameField
                                        .getText()
                                        .trim();

                        billingAddress =
                                billingAddressField
                                        .getText()
                                        .trim();

                        // =================================================
                        // SAVE
                        // =================================================

                        syncToCurrentUser();

                        refreshProfile();
                    }

                    return button;
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // REFRESH PROFILE
    // =========================================================

    private void refreshProfile() {

        if (scene == null) {
            return;
        }

        Scene newScene =
                getTravelerProfileViewScene(
                        callbackScene
                );

        scene =
                newScene;

        HomeStage.homeStage.setScene(
                scene
        );
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    private VBox statCard(
            String value,
            String title
    ) {

        VBox card =
                createCard();

        HBox.setHgrow(
                card,
                Priority.ALWAYS
        );

        Label valueLabel =
                createLabel(
                        value,
                        22,
                        ORANGE,
                        true
                );

        Label titleLabel =
                createLabel(
                        title,
                        11,
                        MUTED,
                        false
                );

        card.getChildren().addAll(
                valueLabel,
                titleLabel
        );

        return card;
    }

    // =========================================================
    // CARD
    // =========================================================

    private VBox createCard() {

        VBox box =
                new VBox(8);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:16;"
        );

        return box;
    }

    // =========================================================
    // LABEL
    // =========================================================

    private Label createLabel(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label =
                new Label(
                        text
                );

        label.setWrapText(
                true
        );

        label.setStyle(
                "-fx-text-fill:" +
                color +
                ";" +
                "-fx-font-size:" +
                size +
                "px;" +
                "-fx-font-weight:" +
                (
                        bold
                                ? "bold"
                                : "normal"
                ) +
                ";"
        );

        return label;
    }

    // =========================================================
    // INITIALS
    // =========================================================

    private String getInitials(
            String name
    ) {

        if (name == null ||
                name.trim().isEmpty()) {

            return "TR";
        }

        String[] parts =
                name.trim()
                        .split("\\s+");

        if (parts.length == 1) {

            return parts[0]
                    .substring(
                            0,
                            Math.min(
                                    2,
                                    parts[0].length()
                            )
                    )
                    .toUpperCase();
        }

        return (
                parts[0].charAt(0)
                        + ""
                        + parts[1].charAt(0)
        ).toUpperCase();
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(
            String key,
            Runnable callback
    ) {

        switch (key) {

            case "Dashboard":

                HomeStage.homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        callback
                                )
                );

                break;

            case "Explore":

                HomeStage.homeStage.setScene(
                        new ExploreView()
                                .getExploreViewScene(
                                        callback
                                )
                );

                break;

            case "My Bookings":

                HomeStage.homeStage.setScene(
                        new MyBookingsView()
                                .getMyBookingsViewScene(
                                        callback
                                )
                );

                break;

            case "Marketplace":

                HomeStage.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        callback
                                )
                );

                break;

            case "Chat":

                HomeStage.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        callback
                                )
                );

                break;

            case "Map":

                HomeStage.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        callback
                                )
                );

                break;

            case "AI Assistant":

                HomeStage.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        callback
                                )
                );

                break;

            case "Support":

                HomeStage.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        callback
                                )
                );

                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        getTravelerProfileViewScene(
                                callback
                        )
                );

                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        callback
                                )
                );

                break;

            case "Logout":

                Login.logout();


                break;

            default:

                break;
        }
    }

    // =========================================================
    // BACK
    // =========================================================

    public void back(
            Runnable callBackScene
    ) {

        if (callBackScene != null) {
            callBackScene.run();
        }
    }
}
