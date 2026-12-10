package com.yatracoders.view.partner;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.controller.PartnerController;
import com.yatracoders.model.Partner;
import com.yatracoders.model.LoggedInUser;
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

public class PartnerProfileView {

        private Scene scene;
        private Runnable callbackScene;

        // =========================================================
        // PARTNER PROFILE DATA
        // These fields exactly match Partner fields in SignupView
        // =========================================================

        private static String businessName = "YatraSetu Travel Services";

        private static String contactName = "";

        private static String email = "";

        private static String phone = "";

        private static String location = "";

        private static String description = "";

        private static Image profileImage;

        private static String profileImageUrl = "";

        public static Image getProfileImage() {
                return profileImage;
        }

        // =========================================================
        // COLORS
        // =========================================================

        private static final String BG = Sidebar.BG;

        private static final String CARD = Sidebar.CARD;

        private static final String BORDER = Sidebar.BORDER;

        private static final String WHITE = Sidebar.WHITE;

        private static final String TEXT = Sidebar.TEXT;

        private static final String MUTED = Sidebar.MUTED;

        private static final String GREEN = "#39E86A";

        private static final String ORANGE = "#FF841D";

        // =========================================================
        // SCENE
        // =========================================================

        public Scene getPartnerProfileViewScene(
                        Runnable callBackScene) {

                this.callbackScene = callBackScene;

                Sidebar.SceneHolder sceneHolder = new Sidebar.SceneHolder();

                sceneHolder.setNavigator(
                                key -> navigate(
                                                key,
                                                callBackScene));

                BorderPane pageRoot = new BorderPane();

                pageRoot.setStyle(
                                "-fx-background-color:" +
                                                BG +
                                                ";");

                // =====================================================
                // SIDEBAR
                // =====================================================

                Sidebar sidebar = new Sidebar();

                pageRoot.setLeft(
                                sidebar.createSidebar(
                                                sceneHolder,
                                                "Partner",
                                                "Profile"));

                // =====================================================
                // TOP BAR
                // =====================================================

                TopBar topBar = new TopBar();

                pageRoot.setTop(
                                topBar.createTopBar(
                                                sceneHolder,
                                                "Profile",
                                                "Manage your YatraSetu partner profile"));

                // =====================================================
                // CONTENT
                // =====================================================

                VBox content = createProfileContent();

                ScrollPane scroll = new ScrollPane(content);

                scroll.setFitToWidth(true);

                scroll.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scroll.setVbarPolicy(
                                ScrollPane.ScrollBarPolicy.AS_NEEDED);

                scroll.setPannable(true);

                scroll.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-background:transparent;" +
                                                "-fx-border-color:transparent;");

                pageRoot.setCenter(scroll);

                scene = new Scene(
                                pageRoot,
                                HomeStage.homeStage.getWidth(),
                                HomeStage.homeStage.getHeight());

                return scene;
        }

        // =========================================================
        // SYNC FROM CURRENT USER
        // =========================================================
        private void syncFromCurrentUser() {

                LoggedInUser currentUser = Login.getCurrentUser();

                if (currentUser == null) {
                        return;
                }

                PartnerController partnerController = new PartnerController();

                Partner partner = partnerController.getPartner(
                                currentUser.getUid());

                if (partner == null) {
                        return;
                }

                // =====================================================
                // PARTNER PROFILE DATA
                // =====================================================

                if (partner.getBusinessName() != null
                                && !partner.getBusinessName()
                                                .trim()
                                                .isEmpty()) {

                        businessName = partner.getBusinessName().trim();
                }

                if (partner.getContactName() != null
                                && !partner.getContactName()
                                                .trim()
                                                .isEmpty()) {

                        contactName = partner.getContactName().trim();
                }

                if (partner.getEmail() != null
                                && !partner.getEmail()
                                                .trim()
                                                .isEmpty()) {

                        email = partner.getEmail().trim();
                }

                if (partner.getPhone() != null
                                && !partner.getPhone()
                                                .trim()
                                                .isEmpty()) {

                        phone = partner.getPhone().trim();
                }

                if (partner.getLocation() != null
                                && !partner.getLocation()
                                                .trim()
                                                .isEmpty()) {

                        location = partner.getLocation().trim();
                }

                if (partner.getDescription() != null
                                && !partner.getDescription()
                                                .trim()
                                                .isEmpty()) {

                        description = partner.getDescription().trim();
                }

                // =====================================================
                // PROFILE IMAGE FROM DATABASE
                // =====================================================

                if (partner.getProfileImageUrl() != null
                                && !partner.getProfileImageUrl()
                                                .trim()
                                                .isEmpty()) {

                        try {

                                profileImageUrl = partner.getProfileImageUrl().trim();
                                profileImage = new Image(
                                                profileImageUrl,
                                                true);

                        } catch (Exception e) {

                                e.printStackTrace();

                                profileImage = null;
                                profileImageUrl = "";
                        }

                } else {

                        profileImage = null;
                        profileImageUrl = "";
                }
        }

        private void syncToCurrentUser() {

                LoggedInUser currentUser = Login.getCurrentUser();

                if (currentUser == null) {
                        return;
                }

                PartnerController partnerController = new PartnerController();

                // =====================================================
                // GET EXISTING PARTNER
                // =====================================================

                Partner partner = partnerController.getPartner(
                                currentUser.getUid());

                if (partner == null) {
                        return;
                }

                // =====================================================
                // UPDATE ONLY PARTNER PROFILE FIELDS
                // =====================================================

                partner.setBusinessName(
                                businessName);

                partner.setContactName(
                                contactName);

                partner.setEmail(
                                email);

                partner.setPhone(
                                phone);

                partner.setLocation(
                                location);

                partner.setDescription(
                                description);

                // Persist this partner's selected photo URL in Firestore.
                partner.setProfileImageUrl(profileImageUrl);

                // =====================================================
                // KEEP ADMIN / SYSTEM FIELDS SAFE
                // =====================================================

                /*
                 * हे fields बदलायचे नाहीत:
                 *
                 * uid
                 * role
                 * status
                 * verifiedByAdmin
                 * createdAt
                 *
                 * त्यामुळे Admin verification सुरक्षित राहील.
                 */

                // =====================================================
                // UPDATE FIRESTORE
                // =====================================================

                boolean updated = partnerController.update(
                                partner);

                if (!updated) {

                        Alert alert = new Alert(
                                        Alert.AlertType.ERROR);

                        alert.setTitle(
                                        "Update Failed");

                        alert.setHeaderText(
                                        null);

                        alert.setContentText(
                                        "Unable to update partner profile.");

                        alert.showAndWait();

                        return;
                }
        }

        // =========================================================
        // CREATE PROFILE CONTENT
        // =========================================================

        private VBox createProfileContent() {

                syncFromCurrentUser();

                VBox content = new VBox(18);

                content.setPadding(
                                new Insets(28));

                content.setStyle(
                                "-fx-background-color:" +
                                                BG +
                                                ";");

                // =====================================================
                // PROFILE HEADER CARD
                // =====================================================

                VBox profileCard = new VBox(18);

                profileCard.setPadding(
                                new Insets(24));

                profileCard.setStyle(
                                "-fx-background-color:" +
                                                CARD +
                                                ";" +
                                                "-fx-background-radius:16;" +
                                                "-fx-border-color:" +
                                                BORDER +
                                                ";" +
                                                "-fx-border-radius:16;");

                HBox header = new HBox(20);

                header.setAlignment(
                                Pos.CENTER_LEFT);

                // =====================================================
                // PROFILE IMAGE
                // =====================================================

                StackPane imageContainer = new StackPane();

                imageContainer.setPrefSize(
                                150,
                                150);

                imageContainer.setMinSize(
                                150,
                                150);

                imageContainer.setMaxSize(
                                150,
                                150);

                imageContainer.setStyle(
                                "-fx-background-color:" +
                                                CARD +
                                                ";" +
                                                "-fx-background-radius:50;" +
                                                "-fx-border-color:" +
                                                BORDER +
                                                ";" +
                                                "-fx-border-width:1;" +
                                                "-fx-border-radius:75;");

                ImageView imageView = new ImageView();

                imageView.setFitWidth(
                                150);

                imageView.setFitHeight(
                                150);

                imageView.setPreserveRatio(
                                true);

                imageView.setSmooth(
                                true);

                Label initials = new Label(
                                getInitials(
                                                businessName));

                initials.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-size:28px;" +
                                                "-fx-font-weight:bold;");

                if (profileImage != null) {

                        imageView.setImage(
                                        profileImage);

                        imageContainer.getChildren().add(
                                        imageView);

                } else {

                        imageContainer.getChildren().add(
                                        initials);
                }

                // =====================================================
                // CHANGE PHOTO
                // =====================================================

                Button changePhoto = new Button(
                                "Change Photo");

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
                                                "-fx-cursor:hand;");

                changePhoto.setOnAction(
                                e -> selectProfileImage(
                                                imageContainer,
                                                imageView,
                                                initials));

                VBox photoBox = new VBox(8);

                photoBox.setAlignment(
                                Pos.CENTER);

                photoBox.getChildren().addAll(
                                imageContainer,
                                changePhoto);

                // =====================================================
                // PARTNER IDENTITY
                // =====================================================

                VBox identity = new VBox(7);

                Label name = new Label(
                                businessName);

                name.setStyle(
                                "-fx-text-fill:" +
                                                WHITE +
                                                ";" +
                                                "-fx-font-size:25px;" +
                                                "-fx-font-weight:bold;");

                Label role = new Label(
                                "YatraSetu Partner");

                role.setStyle(
                                "-fx-text-fill:" +
                                                GREEN +
                                                ";" +
                                                "-fx-font-size:13px;" +
                                                "-fx-font-weight:bold;");

                Label locationLabel = new Label(
                                location.isEmpty()
                                                ? "📍 Location not added"
                                                : "📍 " + location);

                locationLabel.setStyle(
                                "-fx-text-fill:" +
                                                MUTED +
                                                ";" +
                                                "-fx-font-size:12px;");

                Label contactLabel = new Label(
                                contactName.isEmpty()
                                                ? ""
                                                : "Contact: " + contactName);

                contactLabel.setStyle(
                                "-fx-text-fill:" +
                                                TEXT +
                                                ";" +
                                                "-fx-font-size:12px;");

                identity.getChildren().addAll(
                                name,
                                role,
                                locationLabel,
                                contactLabel);

                HBox.setHgrow(
                                identity,
                                Priority.ALWAYS);

                // =====================================================
                // EDIT BUTTON
                // =====================================================

                Button edit = new Button(
                                "✎ Edit Profile");

                edit.setStyle(
                                "-fx-background-color:" +
                                                ORANGE +
                                                ";" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:10;" +
                                                "-fx-padding:10 16;" +
                                                "-fx-cursor:hand;");

                edit.setOnAction(
                                e -> showEditProfileDialog(
                                                imageContainer,
                                                imageView,
                                                initials));

                header.getChildren().addAll(
                                photoBox,
                                identity,
                                edit);

                profileCard.getChildren().add(
                                header);

                // =====================================================
                // BUSINESS INFORMATION
                // =====================================================

                VBox businessCard = createCard();

                businessCard.getChildren().addAll(

                                createLabel(
                                                "BUSINESS INFORMATION",
                                                12,
                                                MUTED,
                                                true),

                                createLabel(
                                                "Business Name",
                                                11,
                                                MUTED,
                                                false),

                                createLabel(
                                                businessName,
                                                14,
                                                WHITE,
                                                true),

                                createLabel(
                                                "Contact Person",
                                                11,
                                                MUTED,
                                                false),

                                createLabel(
                                                contactName,
                                                14,
                                                WHITE,
                                                true));

                // =====================================================
                // CONTACT INFORMATION
                // =====================================================

                VBox contactCard = createCard();

                contactCard.getChildren().addAll(

                                createLabel(
                                                "CONTACT INFORMATION",
                                                12,
                                                MUTED,
                                                true),

                                createLabel(
                                                "Business Email",
                                                11,
                                                MUTED,
                                                false),

                                createLabel(
                                                email,
                                                14,
                                                WHITE,
                                                true),

                                createLabel(
                                                "Phone Number",
                                                11,
                                                MUTED,
                                                false),

                                createLabel(
                                                phone,
                                                14,
                                                WHITE,
                                                true),

                                createLabel(
                                                "Business Location",
                                                11,
                                                MUTED,
                                                false),

                                createLabel(
                                                location,
                                                14,
                                                WHITE,
                                                true));

                // =====================================================
                // ABOUT
                // =====================================================

                VBox aboutCard = createCard();

                aboutCard.getChildren().addAll(

                                createLabel(
                                                "ABOUT BUSINESS",
                                                12,
                                                MUTED,
                                                true),

                                createLabel(
                                                description.isEmpty()
                                                                ? "No business description added yet."
                                                                : description,
                                                13,
                                                TEXT,
                                                false));

                // =====================================================
                // PARTNER STATUS
                // =====================================================

                VBox statusCard = createCard();

                statusCard.getChildren().addAll(

                                createLabel(
                                                "ACCOUNT STATUS",
                                                12,
                                                MUTED,
                                                true),

                                createLabel(
                                                "Partner Account",
                                                11,
                                                MUTED,
                                                false),

                                createLabel(
                                                "YatraSetu Partner",
                                                14,
                                                GREEN,
                                                true));

                // =====================================================
                // FINAL CONTENT
                // =====================================================

                content.getChildren().addAll(
                                profileCard,
                                businessCard,
                                contactCard,
                                aboutCard,
                                statusCard);

                return content;
        }

        // =========================================================
        // SELECT PROFILE IMAGE
        // =========================================================

        private void selectProfileImage(
                        StackPane imageContainer,
                        ImageView imageView,
                        Label initials) {

                FileChooser chooser = new FileChooser();

                chooser.setTitle(
                                "Select Partner Profile Photo");

                chooser.getExtensionFilters().add(
                                new FileChooser.ExtensionFilter(
                                                "Image Files",
                                                "*.png",
                                                "*.jpg",
                                                "*.jpeg",
                                                "*.webp"));

                File file = chooser.showOpenDialog(
                                HomeStage.homeStage);

                if (file == null) {
                        return;
                }

                Image image = new Image(
                                file.toURI().toString());

                profileImage = image;
                profileImageUrl = file.toURI().toString();

                TopBar.setProfileImage(
                                image);

                imageView.setImage(
                                image);

                imageView.setFitWidth(
                                110);

                imageView.setFitHeight(
                                110);

                imageView.setPreserveRatio(
                                false);

                imageContainer.getChildren().clear();

                imageContainer.getChildren().add(
                                imageView);

                imageContainer.setStyle(
                                "-fx-background-color:" +
                                                BG +
                                                ";" +
                                                "-fx-background-radius:55;");
        }

        // =========================================================
        // EDIT PROFILE
        // Same fields as Partner Signup
        // =========================================================

        private void showEditProfileDialog(
                        StackPane imageContainer,
                        ImageView imageView,
                        Label initials) {

                Dialog<ButtonType> dialog = new Dialog<>();

                dialog.setTitle(
                                "Edit Partner Profile");

                dialog.setHeaderText(
                                "Update your business information");

                ButtonType saveButton = new ButtonType(
                                "Save Changes",
                                ButtonBar.ButtonData.OK_DONE);

                dialog.getDialogPane()
                                .getButtonTypes()
                                .addAll(
                                                saveButton,
                                                ButtonType.CANCEL);

                VBox form = new VBox(12);

                form.setPadding(
                                new Insets(20));

                TextField businessField = new TextField(
                                businessName);

                businessField.setPromptText(
                                "Business Name");

                TextField contactField = new TextField(
                                contactName);

                contactField.setPromptText(
                                "Contact Person");

                TextField emailField = new TextField(
                                email);

                emailField.setPromptText(
                                "Business Email");

                TextField phoneField = new TextField(
                                phone);

                phoneField.setPromptText(
                                "Phone Number");

                TextField locationField = new TextField(
                                location);

                locationField.setPromptText(
                                "Business Location");

                TextArea descriptionField = new TextArea(
                                description);

                descriptionField.setPromptText(
                                "Tell us about your business and what you offer.");

                descriptionField.setPrefRowCount(
                                5);

                descriptionField.setWrapText(
                                true);

                form.getChildren().addAll(

                                createLabel(
                                                "Business Name",
                                                11,
                                                MUTED,
                                                true),

                                businessField,

                                createLabel(
                                                "Contact Person",
                                                11,
                                                MUTED,
                                                true),

                                contactField,

                                createLabel(
                                                "Business Email",
                                                11,
                                                MUTED,
                                                true),

                                emailField,

                                createLabel(
                                                "Phone Number",
                                                11,
                                                MUTED,
                                                true),

                                phoneField,

                                createLabel(
                                                "Business Location",
                                                11,
                                                MUTED,
                                                true),

                                locationField,

                                createLabel(
                                                "About Business",
                                                11,
                                                MUTED,
                                                true),

                                descriptionField);

                ScrollPane formScroll = new ScrollPane(
                                form);

                formScroll.setFitToWidth(
                                true);

                formScroll.setPrefHeight(
                                520);

                formScroll.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-border-color:transparent;");

                dialog.getDialogPane()
                                .setContent(
                                                formScroll);

                dialog.getDialogPane()
                                .setStyle(
                                                "-fx-background-color:" +
                                                                CARD +
                                                                ";");

                Button save = (Button) dialog
                                .getDialogPane()
                                .lookupButton(
                                                saveButton);

                save.setStyle(
                                "-fx-background-color:" +
                                                ORANGE +
                                                ";" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                dialog.setResultConverter(
                                button -> {

                                        if (button == saveButton) {

                                                businessName = businessField
                                                                .getText()
                                                                .trim();

                                                contactName = contactField
                                                                .getText()
                                                                .trim();

                                                email = emailField
                                                                .getText()
                                                                .trim();

                                                phone = phoneField
                                                                .getText()
                                                                .trim();

                                                location = locationField
                                                                .getText()
                                                                .trim();

                                                description = descriptionField
                                                                .getText()
                                                                .trim();

                                                syncToCurrentUser();

                                                refreshProfile();
                                        }

                                        return button;
                                });

                dialog.showAndWait();
        }

        // =========================================================
        // REFRESH PROFILE
        // =========================================================

        private void refreshProfile() {

                if (scene == null
                                || HomeStage.homeStage == null) {

                        return;
                }

                Scene newScene = getPartnerProfileViewScene(
                                callbackScene);

                scene = newScene;

                HomeStage.homeStage.setScene(
                                scene);
        }

        // =========================================================
        // CARD
        // =========================================================

        private VBox createCard() {

                VBox box = new VBox(8);

                box.setPadding(
                                new Insets(20));

                box.setStyle(
                                "-fx-background-color:" +
                                                CARD +
                                                ";" +
                                                "-fx-background-radius:16;" +
                                                "-fx-border-color:" +
                                                BORDER +
                                                ";" +
                                                "-fx-border-radius:16;");

                return box;
        }

        // =========================================================
        // LABEL
        // =========================================================

        private Label createLabel(
                        String text,
                        double size,
                        String color,
                        boolean bold) {

                Label label = new Label(
                                text == null ? "" : text);

                label.setWrapText(
                                true);

                label.setStyle(
                                "-fx-text-fill:" +
                                                color +
                                                ";" +
                                                "-fx-font-size:" +
                                                size +
                                                "px;" +
                                                "-fx-font-weight:" +
                                                (bold
                                                                ? "bold"
                                                                : "normal")
                                                +
                                                ";");

                return label;
        }

        // =========================================================
        // INITIALS
        // =========================================================

        private String getInitials(
                        String name) {

                if (name == null ||
                                name.trim().isEmpty()) {

                        return "PA";
                }

                String[] parts = name.trim()
                                .split("\\s+");

                if (parts.length == 1) {

                        return parts[0]
                                        .substring(
                                                        0,
                                                        Math.min(
                                                                        2,
                                                                        parts[0].length()))
                                        .toUpperCase();
                }

                return (parts[0].charAt(0)
                                + ""
                                + parts[1].charAt(0)).toUpperCase();
        }

        // =========================================================
        // NAVIGATION
        // =========================================================

        private void navigate(
                        String key,
                        Runnable callback) {

                if (HomeStage.homeStage == null) {
                        return;
                }

                switch (key) {

                        case "Dashboard":

                                HomeStage.homeStage.setScene(
                                                new PartnerDashboard(key)
                                                                .getPartnerDashboardScene(
                                                                                callback));

                                break;

                        case "Services":

                                HomeStage.homeStage.setScene(
                                                new PartnerServicesView()
                                                                .getPartnerServicesViewScene(
                                                                                callback));

                                break;

                        case "Explore Services & Brands":

                                HomeStage.homeStage.setScene(
                                                new PartnerExploreServices_Brands()
                                                                .getExploreViewScene(
                                                                                callback));

                                break;

                        case "Chat":

                                HomeStage.homeStage.setScene(
                                                new PartnerChatView()
                                                                .getPartnerChatViewScene(
                                                                                callback));

                                break;

                        case "Subscription":

                                HomeStage.homeStage.setScene(
                                                new PartnerSubscriptionView()
                                                                .getPartnerSubscriptionViewScene(
                                                                                callback));

                                break;

                        case "Profile":

                                HomeStage.homeStage.setScene(
                                                getPartnerProfileViewScene(
                                                                callback));

                                break;

                        case "Notification":

                                HomeStage.homeStage.setScene(
                                                new PartnerNotificationView()
                                                                .getPartnerNotificationViewScene(
                                                                                callback));

                                break;

                        case "Support":

                                HomeStage.homeStage.setScene(
                                                new PartnerSupportView()
                                                                .getSupportViewScene(
                                                                                callback));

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
                        Runnable callBackScene) {

                if (callBackScene != null) {
                        callBackScene.run();
                }
        }

}
