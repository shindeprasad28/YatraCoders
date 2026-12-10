package com.yatracoders.view.organizer;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.OrganizerController;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.Organizer;
import com.yatracoders.view.Login;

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

public class OrganizerProfileView {

    private Scene scene;

    private Runnable callbackScene;

    // =========================================================
    // ORGANIZER PROFILE DATA
    // =========================================================

    private static String organizationName =
        
            "Sahyadri Adventure Tours";

    private static String ownerName =
            "Rajesh Patil";

    private static String email =
            "sahyadriadventure@example.com";

    private static String phone =
            "+91 98765 43210";

    private static String location =
            "Pune, Maharashtra";

    private static String organizationType =
            "Adventure Travel Organizer";

    private static String specialization =
            "Trekking • Camping • Adventure Tours";

    private static String experience =
            "8 Years";

    private static String registrationNumber =
            "YTS-ORG-2026-00124";

    private static String bio =
            "Professional adventure travel organizer specializing in trekking, camping and customized group trips across Maharashtra.";

    // =========================================================
    // PAYMENT DETAILS
    // =========================================================

    private static String accountHolderName =
            "Sahyadri Adventure Tours";

    private static String bankName =
            "State Bank of India";

    private static String accountNumber =
            "XXXX XXXX 4821";

    private static String ifscCode =
            "SBIN0001234";

    private static String upiId =
            "sahyadriadventure@upi";

    private static String paymentStatus =
            "Verified";

    private static Image profileImage;
    private static String profileImageUrl;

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

    public Scene getOrganizerProfileViewScene(
            Runnable callBackScene
    ) {

        this.callbackScene = callBackScene;

        

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                key -> navigate(key, callBackScene)
        );

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        Sidebar sidebar =
                new Sidebar();

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Organizer",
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
                        "Manage your YatraSetu organizer profile"
                )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        VBox content =
                createProfileContent();

        ScrollPane scroll =
                new ScrollPane(content);

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setPannable(true);

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        pageRoot.setCenter(scroll);

        scene =
                new Scene(
                        pageRoot,
                        HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
                );

        return scene;
    }

    // =========================================================
    // AUTH STORE SYNC
    // =========================================================
    private void syncFromCurrentUser() {

    LoggedInUser currentUser =
            Login.getCurrentUser();

    if (currentUser == null) {
        return;
    }

    OrganizerController organizerController =
            new OrganizerController();

    Organizer organizer =
            organizerController.getOrganizer(
                    currentUser.getUid()
            );

    if (organizer == null) {
        return;
    }

    // =====================================================
    // ONLY SIGNUP / ORGANIZER MODEL DATA
    // =====================================================

    if (organizer.getOrganizationName() != null
            && !organizer.getOrganizationName()
                    .trim()
                    .isEmpty()) {

        organizationName =
                organizer.getOrganizationName().trim();
    }

    if (organizer.getOwnerName() != null
            && !organizer.getOwnerName()
                    .trim()
                    .isEmpty()) {

        ownerName =
                organizer.getOwnerName().trim();
    }

    if (organizer.getEmail() != null
            && !organizer.getEmail()
                    .trim()
                    .isEmpty()) {

        email =
                organizer.getEmail().trim();
    }

    if (organizer.getPhone() != null
            && !organizer.getPhone()
                    .trim()
                    .isEmpty()) {

        phone =
                organizer.getPhone().trim();
    }

    if (organizer.getLocation() != null
            && !organizer.getLocation()
                    .trim()
                    .isEmpty()) {

        location =
                organizer.getLocation().trim();
    }

    if (organizer.getOrganizationType() != null
            && !organizer.getOrganizationType()
                    .trim()
                    .isEmpty()) {

        organizationType =
                organizer.getOrganizationType().trim();
    }

    if (organizer.getSpecialization() != null
            && !organizer.getSpecialization()
                    .trim()
                    .isEmpty()) {

        specialization =
                organizer.getSpecialization().trim();
    }

    if (organizer.getExperience() != null
            && !organizer.getExperience()
                    .trim()
                    .isEmpty()) {

        experience =
                organizer.getExperience().trim();
    }

    if (organizer.getRegistrationNumber() != null
            && !organizer.getRegistrationNumber()
                    .trim()
                    .isEmpty()) {

        registrationNumber =
                organizer.getRegistrationNumber().trim();
    }

    if (organizer.getBio() != null
            && !organizer.getBio()
                    .trim()
                    .isEmpty()) {

        bio =
                organizer.getBio().trim();
    }
}
  

// =========================================================
// SYNC TO FIREBASE
// =========================================================

private void syncToCurrentUser() {

    LoggedInUser currentUser =
            Login.getCurrentUser();

    if (currentUser == null) {
        return;
    }

    // =====================================================
    // GET EXISTING ORGANIZER
    // =====================================================

    OrganizerController organizerController =
            new OrganizerController();

    Organizer organizer =
            organizerController.getOrganizer(
                    currentUser.getUid()
            );

    if (organizer == null) {
        return;
    }

    // =====================================================
    // UPDATE ONLY MODEL FIELDS
    // =====================================================

    organizer.setOrganizationName(
            organizationName
    );

    organizer.setOwnerName(
            ownerName
    );

    organizer.setEmail(
            email
    );

    organizer.setPhone(
            phone
    );

    organizer.setLocation(
            location
    );

    organizer.setOrganizationType(
            organizationType
    );

    organizer.setSpecialization(
            specialization
    );

    organizer.setExperience(
            experience
    );

    organizer.setRegistrationNumber(
            registrationNumber
    );

    organizer.setBio(
            bio
    );

    // =====================================================
    // PROFILE IMAGE
    // =====================================================

    if (profileImageUrl != null && !profileImageUrl.trim().isEmpty()) {
        organizer.setProfileImageUrl(profileImageUrl);
    }

    /*
     * सध्या profileImage ही JavaFX Image आहे.
     * ती थेट Firestore मध्ये save करता येत नाही.
     *
     * त्यामुळे Firebase Storage वापरल्यावर:
     *
     * organizer.setProfileImageUrl(imageUrl);
     *
     * असे करायचे.
     */

    // =====================================================
    // KEEP EXISTING ADMIN DATA SAFE
    // =====================================================

    /*
     * हे fields इथे बदलायचे नाहीत:
     *
     * organizer.setRole(...)
     * organizer.setStatus(...)
     * organizer.setVerifiedByAdmin(...)
     * organizer.setCreatedAt(...)
     *
     * कारण हे system/admin controlled fields आहेत.
     */

    // =====================================================
    // UPDATE FIREBASE
    // =====================================================

    boolean updated =
            organizerController.update(
                    organizer
            );

    if (!updated) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(
                "Update Failed"
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                "Unable to update organizer profile."
        );

        alert.showAndWait();

        return;
    }

    // =====================================================
    // UPDATE CURRENT LOGIN USER BASIC DATA
    // =====================================================

    /*
     * जर LoggedInUser मध्ये setter methods असतील तर:
     *
     * currentUser.setDisplayName(organizationName);
     * currentUser.setEmail(email);
     *
     * हे optional आहे.
     *
     * Main profile data आता Firestore मधून येत आहे.
     */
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
                "-fx-background-color:" + BG + ";"
        );

        // =====================================================
        // PROFILE HEADER
        // =====================================================

        VBox profileCard =
                new VBox(18);

        profileCard.setPadding(
                new Insets(24)
        );

        profileCard.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:16;"
        );

        HBox header =
                new HBox(20);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        // image container for profile image 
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
                                                organizationName));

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

       
        // Change Photo Button

        Button changePhoto =
                new Button(
                        "Change Photo"
                );

        changePhoto.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-border-color:" + GREEN + ";" +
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

        VBox identity =
                new VBox(7);

        Label name =
                createLabel(
                        organizationName,
                        25,
                        WHITE,
                        true
                );

        Label role =
                createLabel(
                        organizationType,
                        13,
                        GREEN,
                        true
                );

        Label locationLabel =
                createLabel(
                        "📍 " + location,
                        12,
                        MUTED,
                        false
                );

        Label specializationLabel =
                createLabel(
                        specialization,
                        12,
                        TEXT,
                        false
                );

        identity.getChildren().addAll(
                name,
                role,
                locationLabel,
                specializationLabel
        );

        HBox.setHgrow(
                identity,
                Priority.ALWAYS
        );

        Button edit =
                new Button(
                        "✎ Edit Profile"
                );

        edit.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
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
        // ORGANIZER INFORMATION
        // =====================================================

        VBox organizerCard =
                createCard();

        organizerCard.getChildren().addAll(

                createLabel(
                        "ORGANIZER INFORMATION",
                        12,
                        MUTED,
                        true
                ),

                createInfoGroup(
                        "Owner / Contact Person",
                        ownerName
                ),

                createInfoGroup(
                        "Organization Type",
                        organizationType
                ),

                createInfoGroup(
                        "Specialization",
                        specialization
                ),

                createInfoGroup(
                        "Experience",
                        experience
                )
        );

        // =====================================================
        // CONTACT INFORMATION
        // =====================================================

        VBox contactCard =
                createCard();

        contactCard.getChildren().addAll(

                createLabel(
                        "CONTACT INFORMATION",
                        12,
                        MUTED,
                        true
                ),

                createInfoGroup(
                        "Email",
                        email
                ),

                createInfoGroup(
                        "Phone",
                        phone
                ),

                createInfoGroup(
                        "Location",
                        location
                )
        );

        // =====================================================
        // REGISTRATION / VERIFICATION
        // =====================================================

        VBox registrationCard =
                createCard();

        registrationCard.getChildren().addAll(

                createLabel(
                        "ORGANIZER VERIFICATION",
                        12,
                        MUTED,
                        true
                ),

                createInfoGroup(
                        "Registration Number",
                        registrationNumber
                ),

                createLabel(
                        "Verification Status",
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        "✓ Verified Organizer",
                        14,
                        GREEN,
                        true
                )
        );

        // =====================================================
        // PAYMENT DETAILS
        // =====================================================

        VBox paymentCard =
                createCard();

        Label paymentTitle =
                createLabel(
                        "PAYMENT DETAILS",
                        12,
                        MUTED,
                        true
                );

        Label paymentSubtitle =
                createLabel(
                        "Manage your account details for trip settlements and payouts",
                        11,
                        TEXT,
                        false
                );

        Label paymentVerificationTitle =
                createLabel(
                        "Payment Verification Status",
                        11,
                        MUTED,
                        false
                );

        Label paymentVerification =
                createLabel(
                        "✓ " + paymentStatus,
                        14,
                        GREEN,
                        true
                );

        paymentCard.getChildren().addAll(
                paymentTitle,
                paymentSubtitle,
                createInfoGroup(
                        "Account Holder Name",
                        accountHolderName
                ),
                createInfoGroup(
                        "Bank Name",
                        bankName
                ),
                createInfoGroup(
                        "Account Number",
                        accountNumber
                ),
                createInfoGroup(
                        "IFSC Code",
                        ifscCode
                ),
                createInfoGroup(
                        "UPI ID",
                        upiId
                ),
                paymentVerificationTitle,
                paymentVerification
        );

        // =====================================================
        // ORGANIZER STATS
        // =====================================================

        HBox stats =
                new HBox(14);

        stats.getChildren().addAll(

                statCard(
                        "48",
                        "Trips Created"
                ),

                statCard(
                        "1,240",
                        "Travelers Served"
                ),

                statCard(
                        "4.8 ★",
                        "Organizer Rating"
                ),

                statCard(
                        "96%",
                        "Success Rate"
                )
        );

        // =====================================================
        // ABOUT
        // =====================================================

        VBox aboutCard =
                createCard();

        aboutCard.getChildren().addAll(

                createLabel(
                        "ABOUT ORGANIZER",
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

        content.getChildren().addAll(
                profileCard,
                organizerCard,
                contactCard,
                registrationCard,
                paymentCard,
                stats,
                aboutCard
        );

        return content;
    }

    // =========================================================
    // INFO GROUP
    // =========================================================

    private VBox createInfoGroup(
            String title,
            String value
    ) {

        VBox box =
                new VBox(4);

        box.getChildren().addAll(

                createLabel(
                        title,
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        value,
                        14,
                        WHITE,
                        true
                )
        );

        return box;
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
                "Select Organizer Profile Photo"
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

        profileImage = image;
        profileImageUrl = file.toURI().toString();

        TopBar.setProfileImage(image);

        LoggedInUser currentUser = Login.getCurrentUser();
        if (currentUser != null) {
            OrganizerController controller = new OrganizerController();
            Organizer organizer = controller.getOrganizer(currentUser.getUid());

            if (organizer != null) {
                organizer.setProfileImageUrl(profileImageUrl);
                boolean saved = controller.update(organizer);

                if (!saved) {
                    new Alert(Alert.AlertType.ERROR,
                            "Profile photo could not be saved to Firestore.")
                            .showAndWait();
                }
            }
        }

        imageView.setImage(
                image
        );

        imageView.setFitWidth(110);
        imageView.setFitHeight(110);
        imageView.setPreserveRatio(false);

        imageContainer.getChildren().clear();

        imageContainer.getChildren().add(
                imageView
        );

        imageContainer.setStyle(
                "-fx-background-color:" + BG + ";" +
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
                "Edit Organizer Profile"
        );

        dialog.setHeaderText(
                "Update your organizer and payment information"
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

        TextField organizationField =
                new TextField(
                        organizationName
                );

        TextField ownerField =
                new TextField(
                        ownerName
                );

        TextField emailField =
                new TextField(
                        email
                );

        TextField phoneField =
                new TextField(
                        phone
                );

        TextField locationField =
                new TextField(
                        location
                );

        TextField typeField =
                new TextField(
                        organizationType
                );

        TextField specializationField =
                new TextField(
                        specialization
                );

        TextField experienceField =
                new TextField(
                        experience
                );

        TextField registrationField =
                new TextField(
                        registrationNumber
                );

        TextArea bioField =
                new TextArea(
                        bio
                );

        bioField.setPrefRowCount(4);
        bioField.setWrapText(true);

        // =====================================================
        // PAYMENT FIELDS
        // =====================================================

        TextField accountHolderField =
                new TextField(
                        accountHolderName
                );

        TextField bankNameField =
                new TextField(
                        bankName
                );

        TextField accountNumberField =
                new TextField(
                        accountNumber
                );

        TextField ifscField =
                new TextField(
                        ifscCode
                );

        TextField upiField =
                new TextField(
                        upiId
                );

        form.getChildren().addAll(

                createFormLabel(
                        "Organization Name"
                ),
                organizationField,

                createFormLabel(
                        "Owner / Contact Person"
                ),
                ownerField,

                createFormLabel(
                        "Business Email"
                ),
                emailField,

                createFormLabel(
                        "Business Phone"
                ),
                phoneField,

                createFormLabel(
                        "Location"
                ),
                locationField,

                createFormLabel(
                        "Organization Type"
                ),
                typeField,

                createFormLabel(
                        "Specialization"
                ),
                specializationField,

                createFormLabel(
                        "Experience"
                ),
                experienceField,

                createFormLabel(
                        "Registration Number"
                ),
                registrationField,

                createFormLabel(
                        "About Organizer"
                ),
                bioField,

                new Separator(),

                createLabel(
                        "PAYMENT DETAILS",
                        13,
                        GREEN,
                        true
                ),

                createFormLabel(
                        "Account Holder Name"
                ),
                accountHolderField,

                createFormLabel(
                        "Bank Name"
                ),
                bankNameField,

                createFormLabel(
                        "Account Number"
                ),
                accountNumberField,

                createFormLabel(
                        "IFSC Code"
                ),
                ifscField,

                createFormLabel(
                        "UPI ID"
                ),
                upiField
        );

        ScrollPane formScroll =
                new ScrollPane(form);

        formScroll.setFitToWidth(true);

        formScroll.setPrefHeight(600);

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

        dialog.setResultConverter(
                button -> {

                    if (button == saveButton) {

                        organizationName =
                                getValue(
                                        organizationField,
                                        organizationName
                                );

                        ownerName =
                                getValue(
                                        ownerField,
                                        ownerName
                                );

                        email =
                                getValue(
                                        emailField,
                                        email
                                );

                        phone =
                                getValue(
                                        phoneField,
                                        phone
                                );

                        location =
                                getValue(
                                        locationField,
                                        location
                                );

                        organizationType =
                                getValue(
                                        typeField,
                                        organizationType
                                );

                        specialization =
                                getValue(
                                        specializationField,
                                        specialization
                                );

                        experience =
                                getValue(
                                        experienceField,
                                        experience
                                );

                        registrationNumber =
                                getValue(
                                        registrationField,
                                        registrationNumber
                                );

                        bio =
                                bioField
                                        .getText()
                                        .trim();

                        accountHolderName =
                                getValue(
                                        accountHolderField,
                                        accountHolderName
                                );

                        bankName =
                                getValue(
                                        bankNameField,
                                        bankName
                                );

                        accountNumber =
                                getValue(
                                        accountNumberField,
                                        accountNumber
                                );

                        ifscCode =
                                getValue(
                                        ifscField,
                                        ifscCode
                                );

                        upiId =
                                getValue(
                                        upiField,
                                        upiId
                                );

                        paymentStatus =
                                "Verified";

                        syncToCurrentUser();

                        refreshProfile();
                    }

                    return button;
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // GET FIELD VALUE
    // =========================================================

    private String getValue(
            TextField field,
            String oldValue
    ) {

        String value =
                field.getText().trim();

        return value.isEmpty()
                ? oldValue
                : value;
    }

    private Label createFormLabel(
            String text
    ) {

        return createLabel(
                text,
                11,
                MUTED,
                true
        );
    }

    // =========================================================
    // REFRESH
    // =========================================================

    private void refreshProfile() {

        if (scene == null ||
                HomeStage.homeStage == null) {
            return;
        }

        scene =
                getOrganizerProfileViewScene(
                        callbackScene
                );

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

        card.setMaxWidth(
                Double.MAX_VALUE
        );

        card.getChildren().addAll(

                createLabel(
                        value,
                        22,
                        ORANGE,
                        true
                ),

                createLabel(
                        title,
                        11,
                        MUTED,
                        false
                )
        );

        return card;
    }

    // =========================================================
    // CARD
    // =========================================================

    private VBox createCard() {

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" + BORDER + ";" +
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
                        text == null
                                ? ""
                                : text
                );

        label.setWrapText(true);

        label.setStyle(
                "-fx-text-fill:" + color + ";" +
                "-fx-font-size:" + size + "px;" +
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
            return "OR";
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

        if (HomeStage.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":

                HomeStage.homeStage.setScene(
                        new OrganizerDashboard(key)
                                .getOrganizerDashboardScene(
                                        callback
                                )
                );
                break;

            case "Trips":

                HomeStage.homeStage.setScene(
                        new OrganizerTripsView()
                                .getOrganizerTripsViewScene(
                                        callback
                                )
                );
                break;

            case "Explore Services & Brands":

                HomeStage.homeStage.setScene(
                        new OrganizerExploreServices_Brands()
                                .getExploreViewScene(
                                        callback
                                )
                );
                break;

            case "Chat":

                HomeStage.homeStage.setScene(
                        new OrganizerChatView()
                                .getOrganizerChatViewScene(
                                        callback
                                )
                );
                break;

            case "Subscription":

                HomeStage.homeStage.setScene(
                        new OrganizerSubscriptionView()
                                .getOrganizerSubscriptionViewScene(
                                        callback
                                )
                );
                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        getOrganizerProfileViewScene(
                                callback
                        )
                );
                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new OrganizerNotificationView()
                                .getOrganizerNotificationViewScene(
                                        callback
                                )
                );
                break;

            case "Support":

                HomeStage.homeStage.setScene(
                        new OrganizerSupportView()
                                .getSupportViewScene(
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
