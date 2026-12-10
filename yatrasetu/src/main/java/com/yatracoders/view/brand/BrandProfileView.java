package com.yatracoders.view.brand;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.BrandController;
import com.yatracoders.model.Brand;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;

import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;

public class BrandProfileView {

    private Scene scene;

    private Runnable callbackScene;

    private final BrandController brandController =
            new BrandController();

    private Brand currentBrand;

    private Image profileImage;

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

    public Scene getBrandProfileViewScene(
            Runnable callback
    ) {

        this.callbackScene = callback;

        loadCurrentBrand();

        Sidebar.SceneHolder holder =
                new Sidebar.SceneHolder();

        holder.setNavigator(
                key -> navigate(
                        key,
                        callback
                )
        );

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                        BG +
                        ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        Sidebar sidebar =
                new Sidebar();

        root.setLeft(
                sidebar.createSidebar(
                        holder,
                        "Brand",
                        "Profile"
                )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        TopBar topBar =
                new TopBar();

        root.setTop(
                topBar.createTopBar(
                        holder,
                        "Profile",
                        "Manage your YatraSetu brand profile"
                )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        ScrollPane scroll =
                new ScrollPane(
                        createProfileContent()
                );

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

        root.setCenter(scroll);

        scene =
                new Scene(
                        root,
                        HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
                );

        return scene;
    }

    // =========================================================
    // LOAD CURRENT LOGGED-IN BRAND
    // =========================================================

    private void loadCurrentBrand() {

        currentBrand = null;
        profileImage = null;

        try {

            if (Login.getCurrentUser() == null
                    || isEmpty(
                    Login.getCurrentUser().getUid()
            )) {

                return;
            }

            String uid =
                    Login.getCurrentUser()
                            .getUid()
                            .trim();

            currentBrand =
                    brandController.getByUid(uid);

            if (currentBrand != null) {

                loadProfileImage(
                        currentBrand.getProfileImageUrl()
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
            currentBrand = null;
        }
    }

    // =========================================================
    // GET CURRENT UID
    // =========================================================

    private String getCurrentBrandUid() {

        try {

            if (Login.getCurrentUser() == null) {
                return null;
            }

            String uid =
                    Login.getCurrentUser()
                            .getUid();

            return isEmpty(uid)
                    ? null
                    : uid.trim();

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }

    // =========================================================
    // CREATE EMPTY BRAND IF NEEDED
    // =========================================================

    private Brand getEditableBrand() {

        String uid =
                getCurrentBrandUid();

        if (isEmpty(uid)) {
            return null;
        }

        if (currentBrand == null) {

            currentBrand =
                    new Brand();

            currentBrand.setUid(uid);
        }

        return currentBrand;
    }

    // =========================================================
    // PROFILE CONTENT
    // =========================================================

    private VBox createProfileContent() {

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

        Brand brand =
                getEditableBrand();

        if (brand == null) {

            VBox errorCard =
                    createCard();

            errorCard.getChildren().addAll(

                    createLabel(
                            "Brand Profile Not Available",
                            20,
                            WHITE,
                            true
                    ),

                    createLabel(
                            "Please login again to load your Brand profile.",
                            13,
                            MUTED,
                            false
                    )
            );

            content.getChildren().add(
                    errorCard
            );

            return content;
        }

        // =====================================================
        // PROFILE HEADER
        // =====================================================

        VBox profileCard =
                createCard();

        HBox header =
                new HBox(20);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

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
                                                
                                brand.getBusinessName()
                                        
                                ));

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



        Button changePhoto =
                new Button(
                        "Change Logo"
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
                        imageView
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
                        getValue(
                                brand.getBusinessName(),
                                "Brand"
                        ),
                        25,
                        WHITE,
                        true
                );

        Label role =
                createLabel(
                        "YatraSetu Brand",
                        13,
                        GREEN,
                        true
                );

        Label locationLabel =
                createLabel(
                        "📍 " +
                                getValue(
                                        brand.getLocation(),
                                        "Location not added"
                                ),
                        12,
                        MUTED,
                        false
                );

        Label categoryLabel =
                createLabel(
                        getValue(
                                brand.getBrandCategory(),
                                "Brand category not added"
                        ),
                        12,
                        TEXT,
                        false
                );

        identity.getChildren().addAll(
                name,
                role,
                locationLabel,
                categoryLabel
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
                e -> showEditProfileDialog()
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
        // BRAND INFORMATION
        // =====================================================

        VBox brandInfoCard =
                createCard();

        brandInfoCard.getChildren().addAll(

                createLabel(
                        "BRAND INFORMATION",
                        12,
                        MUTED,
                        true
                ),

                createInfoGroup(
                        "Contact Person",
                        getValue(
                                brand.getContactName(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "Industry",
                        getValue(
                                brand.getIndustry(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "Brand Category",
                        getValue(
                                brand.getBrandCategory(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "Partnership Focus",
                        getValue(
                                brand.getPartnershipFocus(),
                                "Not added"
                        )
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
                        "Business Email",
                        getValue(
                                brand.getEmail(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "Business Phone",
                        getValue(
                                brand.getPhone(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "Location",
                        getValue(
                                brand.getLocation(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "Website",
                        getValue(
                                brand.getWebsite(),
                                "Not added"
                        )
                )
        );

        // =====================================================
        // BRAND VERIFICATION
        // =====================================================

        VBox verificationCard =
                createCard();

        boolean verified =
                brand.isVerifiedByAdmin();

        String verificationText =
                verified
                        ? "✓ Verified Brand"
                        : "⏳ Verification Pending";

        String verificationColor =
                verified
                        ? GREEN
                        : ORANGE;

        verificationCard.getChildren().addAll(

                createLabel(
                        "BRAND VERIFICATION",
                        12,
                        MUTED,
                        true
                ),

                createInfoGroup(
                        "Registration Number",
                        getValue(
                                brand.getRegistrationNumber(),
                                "Not added"
                        )
                ),

                createLabel(
                        "Verification Status",
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        verificationText,
                        14,
                        verificationColor,
                        true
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
                        "Manage your payment details for brand campaigns, collaborations and settlements",
                        11,
                        TEXT,
                        false
                ),

                createInfoGroup(
                        "Account Holder Name",
                        getValue(
                                brand.getAccountHolderName(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "Bank Name",
                        getValue(
                                brand.getBankName(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "Account Number",
                        getValue(
                                brand.getAccountNumber(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "IFSC Code",
                        getValue(
                                brand.getIfscCode(),
                                "Not added"
                        )
                ),

                createInfoGroup(
                        "UPI ID",
                        getValue(
                                brand.getUpiId(),
                                "Not added"
                        )
                ),

                createLabel(
                        "Payment Verification Status",
                        11,
                        MUTED,
                        false
                ),

                createLabel(
                        "✓ " +
                                getValue(
                                        brand.getPaymentStatus(),
                                        "Pending"
                                ),
                        14,
                        brand.getPaymentStatus() != null
                                && brand.getPaymentStatus()
                                .equalsIgnoreCase("Verified")
                                ? GREEN
                                : ORANGE,
                        true
                )
        );

        // =====================================================
        // BRAND STATS
        // =====================================================
        // No Product / Campaign / Order DAO is available
        // in the current requested files.

        HBox stats =
                new HBox(14);

        stats.getChildren().addAll(

                statCard(
                        "0",
                        "Active Campaigns"
                ),

                statCard(
                        "0",
                        "Partner Connections"
                ),

                statCard(
                        "₹0",
                        "Campaign Investment"
                ),

                statCard(
                        "—",
                        "Brand Rating"
                )
        );

        // =====================================================
        // ABOUT BRAND
        // =====================================================

        VBox aboutCard =
                createCard();

        aboutCard.getChildren().addAll(

                createLabel(
                        "ABOUT BRAND",
                        12,
                        MUTED,
                        true
                ),

                createLabel(
                        getValue(
                                brand.getDescription(),
                                "No brand description added yet."
                        ),
                        13,
                        TEXT,
                        false
                )
        );

        content.getChildren().addAll(
                profileCard,
                brandInfoCard,
                contactCard,
                verificationCard,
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
            ImageView imageView
    ) {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Select Brand Logo"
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

        try {

            profileImage =
                    new Image(
                            file.toURI().toString()
                    );

            // Update the preview immediately
            TopBar.setProfileImage(profileImage);

            imageView.setImage(profileImage);

            // Save the selected image reference in Firestore
            Brand brand = getEditableBrand();
            if (brand != null) {
                brand.setProfileImageUrl(file.toURI().toString());

                boolean saved = saveCurrentBrand(brand);

                if (!saved) {
                    showError(
                            "Save Failed",
                            "Brand logo could not be saved to Firestore."
                    );
                    return;
                }

                currentBrand = brand;
            }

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

        } catch (Exception e) {

            e.printStackTrace();

            showError(
                    "Image Error",
                    "Unable to load selected logo."
            );
        }
    }

    // =========================================================
    // LOAD PROFILE IMAGE
    // =========================================================

    private void loadProfileImage(
            String imageUrl
    ) {

        if (isEmpty(imageUrl)) {
            return;
        }

        try {

            profileImage =
                    new Image(
                            imageUrl,
                            true
                    );

            TopBar.setProfileImage(
                    profileImage
            );

        } catch (Exception e) {

            System.out.println(
                    "Unable to load brand profile image"
            );
        }
    }

    // =========================================================
    // EDIT PROFILE
    // =========================================================

    private void showEditProfileDialog() {

        Brand brand =
                getEditableBrand();

        if (brand == null) {

            showError(
                    "Profile Error",
                    "Current logged-in Brand was not found."
            );

            return;
        }

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Edit Brand Profile"
        );

        dialog.setHeaderText(
                "Update your brand and payment information"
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

        TextField brandNameField =
                new TextField(
                        safeValue(
                                brand.getBusinessName()
                        )
                );

        TextField contactPersonField =
                new TextField(
                        safeValue(
                                brand.getContactName()
                        )
                );

        TextField emailField =
                new TextField(
                        safeValue(
                                brand.getEmail()
                        )
                );

        TextField phoneField =
                new TextField(
                        safeValue(
                                brand.getPhone()
                        )
                );

        TextField locationField =
                new TextField(
                        safeValue(
                                brand.getLocation()
                        )
                );

        TextField industryField =
                new TextField(
                        safeValue(
                                brand.getIndustry()
                        )
                );

        TextField categoryField =
                new TextField(
                        safeValue(
                                brand.getBrandCategory()
                        )
                );

        TextField websiteField =
                new TextField(
                        safeValue(
                                brand.getWebsite()
                        )
                );

        TextField registrationField =
                new TextField(
                        safeValue(
                                brand.getRegistrationNumber()
                        )
                );

        TextField partnershipFocusField =
                new TextField(
                        safeValue(
                                brand.getPartnershipFocus()
                        )
                );

        TextArea bioField =
                new TextArea(
                        safeValue(
                                brand.getDescription()
                        )
                );

        bioField.setPrefRowCount(4);
        bioField.setWrapText(true);

        TextField accountHolderField =
                new TextField(
                        safeValue(
                                brand.getAccountHolderName()
                        )
                );

        TextField bankNameField =
                new TextField(
                        safeValue(
                                brand.getBankName()
                        )
                );

        TextField accountNumberField =
                new TextField(
                        safeValue(
                                brand.getAccountNumber()
                        )
                );

        TextField ifscField =
                new TextField(
                        safeValue(
                                brand.getIfscCode()
                        )
                );

        TextField upiField =
                new TextField(
                        safeValue(
                                brand.getUpiId()
                        )
                );

        form.getChildren().addAll(

                createFormLabel("Brand Name"),
                brandNameField,

                createFormLabel("Contact Person"),
                contactPersonField,

                createFormLabel("Business Email"),
                emailField,

                createFormLabel("Business Phone"),
                phoneField,

                createFormLabel("Location"),
                locationField,

                createFormLabel("Industry"),
                industryField,

                createFormLabel("Brand Category"),
                categoryField,

                createFormLabel("Website"),
                websiteField,

                createFormLabel("Registration Number"),
                registrationField,

                createFormLabel("Partnership Focus"),
                partnershipFocusField,

                createFormLabel("About Brand"),
                bioField,

                new Separator(),

                createLabel(
                        "PAYMENT DETAILS",
                        13,
                        GREEN,
                        true
                ),

                createFormLabel("Account Holder Name"),
                accountHolderField,

                createFormLabel("Bank Name"),
                bankNameField,

                createFormLabel("Account Number"),
                accountNumberField,

                createFormLabel("IFSC Code"),
                ifscField,

                createFormLabel("UPI ID"),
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

                        brand.setBusinessName(
                                getFieldValue(
                                        brandNameField
                                )
                        );

                        brand.setContactName(
                                getFieldValue(
                                        contactPersonField
                                )
                        );

                        brand.setEmail(
                                getFieldValue(
                                        emailField
                                )
                        );

                        brand.setPhone(
                                getFieldValue(
                                        phoneField
                                )
                        );

                        brand.setLocation(
                                getFieldValue(
                                        locationField
                                )
                        );

                        brand.setIndustry(
                                getFieldValue(
                                        industryField
                                )
                        );

                        brand.setBrandCategory(
                                getFieldValue(
                                        categoryField
                                )
                        );

                        brand.setWebsite(
                                getFieldValue(
                                        websiteField
                                )
                        );

                        brand.setRegistrationNumber(
                                getFieldValue(
                                        registrationField
                                )
                        );

                        brand.setPartnershipFocus(
                                getFieldValue(
                                        partnershipFocusField
                                )
                        );

                        brand.setDescription(
                                bioField.getText()
                                        .trim()
                        );

                        brand.setAccountHolderName(
                                getFieldValue(
                                        accountHolderField
                                )
                        );

                        brand.setBankName(
                                getFieldValue(
                                        bankNameField
                                )
                        );

                        brand.setAccountNumber(
                                getFieldValue(
                                        accountNumberField
                                )
                        );

                        brand.setIfscCode(
                                getFieldValue(
                                        ifscField
                                )
                        );

                        brand.setUpiId(
                                getFieldValue(
                                        upiField
                                )
                        );

                        boolean success =
                                saveCurrentBrand(brand);

                        if (success) {

                            showSuccess(
                                    "Profile Saved",
                                    "Your Brand profile has been updated successfully."
                            );

                            refreshProfile();
                        }
                    }

                    return button;
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // SAVE CURRENT BRAND
    // =========================================================

    private boolean saveCurrentBrand(
            Brand brand
    ) {

        String uid =
                getCurrentBrandUid();

        if (isEmpty(uid)) {

            showError(
                    "Save Failed",
                    "Current logged-in Brand UID was not found."
            );

            return false;
        }

        brand.setUid(uid);

        boolean success;

        if (brandController.exists(uid)) {

            success =
                    brandController.update(brand);

        } else {

            if (isEmpty(brand.getBusinessName())
                    || isEmpty(brand.getEmail())) {

                showError(
                        "Required Fields",
                        "Brand Name and Business Email are required."
                );

                return false;
            }

            success =
                    brandController.register(brand);
        }

        if (!success) {

            showError(
                    "Save Failed",
                    "Brand profile could not be saved to Firestore."
            );

            return false;
        }

        currentBrand =
                brandController.getByUid(uid);

        if (currentBrand == null) {
            currentBrand = brand;
        }

        return true;
    }

    // =========================================================
    // FORM HELPERS
    // =========================================================

    private String getFieldValue(
            TextField field
    ) {

        return field.getText() == null
                ? ""
                : field.getText().trim();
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

        if (HomeStage.homeStage == null) {
            return;
        }

        scene =
                getBrandProfileViewScene(
                        callbackScene
                );

        HomeStage.homeStage.setScene(scene);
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
                        text == null
                                ? ""
                                : text
        );

        label.setWrapText(true);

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

        if (isEmpty(name)) {
            return "BR";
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
    // HELPERS
    // =========================================================

    private boolean isEmpty(
            String value
    ) {

        return value == null
                || value.trim().isEmpty();
    }

    private String getValue(
            String value,
            String defaultValue
    ) {

        return isEmpty(value)
                ? defaultValue
                : value.trim();
    }

    private String safeValue(
            String value
    ) {

        return value == null
                ? ""
                : value;
    }

    // =========================================================
    // ALERTS
    // =========================================================

    private void showError(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(title);
        alert.setHeaderText(null);

        alert.setContentText(
                message == null
                        ? "Something went wrong."
                        : message
        );

        alert.showAndWait();
    }

    private void showSuccess(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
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
                        new BrandDashboard()
                                .getBrandDashboardScene(
                                        callback
                                )
                );

                break;

            case "Products":
                HomeStage.homeStage.setScene(
                        new BrandProductsView()
                                .getBrandProductsViewScene(
                                        callback
                                )
                );

                break;

            case "Explore Organizer & Partner":
            case "Explore Organizer & Brands":
            case "Explore Orgnizer & Brand":

                HomeStage.homeStage.setScene(
                        new BrandExploreOrganizersPartners()
                                .getBrandExploreScene(
                                        callback
                                )
                );

                break;

            case "Chat":

                HomeStage.homeStage.setScene(
                        new BrandChatView()
                                .getBrandChatViewScene(
                                        callback
                                )
                );

                break;

            case "Subscription":

                HomeStage.homeStage.setScene(
                        new BrandSubscriptionView()
                                .getBrandSubscriptionViewScene(
                                        callback
                                )
                );

                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        getBrandProfileViewScene(
                                callback
                        )
                );

                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new BrandNotificationView()
                                .getBrandNotificationViewScene(
                                        callback
                                )
                );

                break;

            case "Support":

                HomeStage.homeStage.setScene(
                        new BrandSupportView()
                                .getSupportViewScene(
                                        callback
                                )
                );

                break;

            case "Logout":

                currentBrand = null;
                profileImage = null;

                Login.logout();

                break;

            default:

                System.out.println(
                        "Unknown Brand navigation key: " +
                                key
                );

                break;
        }
    }

    // =========================================================
    // BACK
    // =========================================================

    public void back(
            Runnable callback
    ) {

        if (callback != null) {
            callback.run();
        }
    }
}
