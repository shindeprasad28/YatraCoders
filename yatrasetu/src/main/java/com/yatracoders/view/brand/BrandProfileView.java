package com.yatracoders.view.brand;

import com.yatracoders.controller.BrandController;
import com.yatracoders.model.Brand;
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

public class BrandProfileView {


private Scene scene;

private Runnable callbackScene;

private final BrandController brandController =
        new BrandController();

private Brand currentBrand;

private String currentBrandUid;

// =========================================================
// BRAND PROFILE DATA
// =========================================================

private static String brandName =
        "AdventureX Gear";

private static String contactPerson =
        "Amit Sharma";

private static String email =
        "partnerships@adventurex.com";

private static String phone =
        "+91 98765 12345";

private static String location =
        "Pune, Maharashtra";

private static String industry =
        "Adventure & Outdoor Equipment";

private static String brandCategory =
        "Travel Gear & Adventure Products";

private static String website =
        "www.adventurex.com";

private static String registrationNumber =
        "YTS-BRAND-2026-00421";

private static String partnershipFocus =
        "Trekking • Camping • Outdoor Events • Travel Communities";

private static String bio =
        "AdventureX Gear is an outdoor lifestyle brand focused on connecting with travel organizers, adventure communities and partners through meaningful brand collaborations.";

// =========================================================
// PAYMENT DETAILS
// =========================================================

private static String accountHolderName =
        "AdventureX Gear Pvt. Ltd.";

private static String bankName =
        "HDFC Bank";

private static String accountNumber =
        "XXXX XXXX 7358";

private static String ifscCode =
        "HDFC0001234";

private static String upiId =
        "adventurex@hdfcbank";

private static String paymentStatus =
        "Verified";

private static Image profileImage;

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

public Scene getBrandProfileViewScene(
        Runnable callback
) {

    this.callbackScene = callback;

    syncFromCurrentUser();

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

    VBox content =
            createProfileContent();

    ScrollPane scroll =
            new ScrollPane(
                    content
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

    root.setCenter(
            scroll
    );

    scene =
            new Scene(
                    root,
                    1400,
                    850
            );

    return scene;
}

// =========================================================
// AUTH + FIRESTORE SYNC
// =========================================================

private void syncFromCurrentUser() {

    try {

        String uid =
                getCurrentBrandUid();

        if (isEmpty(uid)) {

            System.out.println(
                    "Brand UID not found"
            );

            return;
        }

        currentBrandUid =
                uid;

        Brand brand =
                brandController.getByUid(
                        uid
                );

        if (brand == null) {

            System.out.println(
                    "Brand document not found for UID: " +
                            uid
            );

            return;
        }

        currentBrand =
                brand;

        // BASIC DATA
        brandName =
                valueOrDefault(
                        brand.getBusinessName(),
                        brandName
                );

        contactPerson =
                valueOrDefault(
                        brand.getContactName(),
                        contactPerson
                );

        email =
                valueOrDefault(
                        brand.getEmail(),
                        email
                );

        phone =
                valueOrDefault(
                        brand.getPhone(),
                        phone
                );

        location =
                valueOrDefault(
                        brand.getLocation(),
                        location
                );

        bio =
                valueOrDefault(
                        brand.getDescription(),
                        bio
                );

        // BRAND DETAILS
        industry =
                valueOrDefault(
                        brand.getIndustry(),
                        industry
                );

        brandCategory =
                valueOrDefault(
                        brand.getBrandCategory(),
                        brandCategory
                );

        website =
                valueOrDefault(
                        brand.getWebsite(),
                        website
                );

        registrationNumber =
                valueOrDefault(
                        brand.getRegistrationNumber(),
                        registrationNumber
                );

        partnershipFocus =
                valueOrDefault(
                        brand.getPartnershipFocus(),
                        partnershipFocus
                );

        // PAYMENT
        accountHolderName =
                valueOrDefault(
                        brand.getAccountHolderName(),
                        accountHolderName
                );

        bankName =
                valueOrDefault(
                        brand.getBankName(),
                        bankName
                );

        accountNumber =
                valueOrDefault(
                        brand.getAccountNumber(),
                        accountNumber
                );

        ifscCode =
                valueOrDefault(
                        brand.getIfscCode(),
                        ifscCode
                );

        upiId =
                valueOrDefault(
                        brand.getUpiId(),
                        upiId
                );

        paymentStatus =
                valueOrDefault(
                        brand.getPaymentStatus(),
                        paymentStatus
                );

        // PROFILE IMAGE
        loadProfileImage(
                brand.getProfileImageUrl()
        );

    } catch (Exception e) {

        e.printStackTrace();
    }
}

// =========================================================
// UI -> FIRESTORE
// =========================================================

private boolean syncToCurrentUser() {

    try {

        String uid =
                getCurrentBrandUid();

        if (isEmpty(uid)) {

            showError(
                    "Unable to save profile",
                    "Current logged-in Brand UID was not found."
            );

            return false;
        }

        currentBrandUid =
                uid;

        Brand brand =
                brandController.getByUid(
                        uid
                );

        // =================================================
        // CREATE IF NOT FOUND
        // =================================================

        if (brand == null) {

            brand =
                    new Brand();

            brand.setUid(
                    uid
            );
        }

        // =================================================
        // UPDATE ALL PROFILE DATA
        // =================================================

        brand.setBusinessName(
                brandName
        );

        brand.setContactName(
                contactPerson
        );

        brand.setEmail(
                email
        );

        brand.setPhone(
                phone
        );

        brand.setLocation(
                location
        );

        brand.setDescription(
                bio
        );

        brand.setIndustry(
                industry
        );

        brand.setBrandCategory(
                brandCategory
        );

        brand.setWebsite(
                website
        );

        brand.setRegistrationNumber(
                registrationNumber
        );

        brand.setPartnershipFocus(
                partnershipFocus
        );

        brand.setAccountHolderName(
                accountHolderName
        );

        brand.setBankName(
                bankName
        );

        brand.setAccountNumber(
                accountNumber
        );

        brand.setIfscCode(
                ifscCode
        );

        brand.setUpiId(
                upiId
        );

        brand.setPaymentStatus(
                paymentStatus
        );

        // Existing image URL remains unchanged.
        // Local image selection is only UI memory currently.
        if (currentBrand != null
                && notEmpty(
                        currentBrand.getProfileImageUrl()
                )) {

            brand.setProfileImageUrl(
                    currentBrand.getProfileImageUrl()
            );
        }

        currentBrand =
                brand;

        boolean success =
                brandController.update(
                        brand
                );

        if (success) {

            currentBrand =
                    brand;

            System.out.println(
                    "Brand profile saved successfully"
            );

            return true;
        }

        showError(
                "Save Failed",
                "Brand profile could not be saved to Firestore."
        );

        return false;

    } catch (Exception e) {

        e.printStackTrace();

        showError(
                "Save Failed",
                e.getMessage()
        );

        return false;
    }
}

// =========================================================
// GET CURRENT LOGGED-IN BRAND UID
// =========================================================

private String getCurrentBrandUid() {

    if (notEmpty(currentBrandUid)) {

        return currentBrandUid;
    }

    /*
     * IMPORTANT:
     *
     * Login.java मध्ये खालील field असणे आवश्यक आहे:
     *
     * public static String currentUserUid;
     *
     * Login successful झाल्यावर Firebase/Auth UID:
     *
     * Login.currentUserUid = uid;
     *
     * असे set झाले पाहिजे.
     */

    try {

        if (notEmpty(Login.getCurrentUser().getUid())) {

            return Login.getCurrentUser().getUid();
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return null;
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

    imageView.setFitWidth(110);
    imageView.setFitHeight(110);
    imageView.setPreserveRatio(false);

    Label initials =
            createLabel(
                    getInitials(brandName),
                    30,
                    WHITE,
                    true
            );

    if (profileImage != null) {

        imageView.setImage(
                profileImage
        );

        imageContainer.getChildren().add(
                imageView
        );

    } else {

        imageContainer.getChildren().add(
                initials
        );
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
                    brandName,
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
                    "📍 " + location,
                    12,
                    MUTED,
                    false
            );

    Label categoryLabel =
            createLabel(
                    brandCategory,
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
                    contactPerson
            ),

            createInfoGroup(
                    "Industry",
                    industry
            ),

            createInfoGroup(
                    "Brand Category",
                    brandCategory
            ),

            createInfoGroup(
                    "Partnership Focus",
                    partnershipFocus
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
                    email
            ),

            createInfoGroup(
                    "Business Phone",
                    phone
            ),

            createInfoGroup(
                    "Location",
                    location
            ),

            createInfoGroup(
                    "Website",
                    website
            )
    );

    // =====================================================
    // BRAND VERIFICATION
    // =====================================================

    VBox verificationCard =
            createCard();

    boolean verified =
            currentBrand != null
                    && currentBrand.isVerifiedByAdmin();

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
                    registrationNumber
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

            createLabel(
                    "Payment Verification Status",
                    11,
                    MUTED,
                    false
            ),

            createLabel(
                    "✓ " + paymentStatus,
                    14,
                    GREEN,
                    true
            )
    );

    // =====================================================
    // BRAND STATS
    // =====================================================

    HBox stats =
            new HBox(14);

    stats.getChildren().addAll(

            statCard(
                    "24",
                    "Active Campaigns"
            ),

            statCard(
                    "86",
                    "Partner Connections"
            ),

            statCard(
                    "₹8.5L",
                    "Campaign Investment"
            ),

            statCard(
                    "4.9 ★",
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
                    bio,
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
                    Login.homeStage
            );

    if (file == null) {
        return;
    }

    try {

        profileImage =
                new Image(
                        file.toURI().toString()
                );

        TopBar.setProfileImage(
                profileImage
        );

        imageView.setImage(
                profileImage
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

        /*
         * NOTE:
         * Local image Firebase मध्ये upload करण्यासाठी
         * Firebase Storage implementation आवश्यक आहे.
         *
         * सध्या selected image current application session
         * मध्ये दिसेल.
         */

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

        Image image =
                new Image(
                        imageUrl,
                        true
                );

        profileImage =
                image;

        TopBar.setProfileImage(
                image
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

    // =====================================================
    // BRAND FIELDS
    // =====================================================

    TextField brandNameField =
            new TextField(
                    brandName
            );

    TextField contactPersonField =
            new TextField(
                    contactPerson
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

    TextField industryField =
            new TextField(
                    industry
            );

    TextField categoryField =
            new TextField(
                    brandCategory
            );

    TextField websiteField =
            new TextField(
                    website
            );

    TextField registrationField =
            new TextField(
                    registrationNumber
            );

    TextField partnershipFocusField =
            new TextField(
                    partnershipFocus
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
            new ScrollPane(
                    form
            );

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

                    brandName =
                            getValue(
                                    brandNameField,
                                    brandName
                            );

                    contactPerson =
                            getValue(
                                    contactPersonField,
                                    contactPerson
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

                    industry =
                            getValue(
                                    industryField,
                                    industry
                            );

                    brandCategory =
                            getValue(
                                    categoryField,
                                    brandCategory
                            );

                    website =
                            getValue(
                                    websiteField,
                                    website
                            );

                    registrationNumber =
                            getValue(
                                    registrationField,
                                    registrationNumber
                            );

                    partnershipFocus =
                            getValue(
                                    partnershipFocusField,
                                    partnershipFocus
                            );

                    String newBio =
                            bioField.getText().trim();

                    if (!newBio.isEmpty()) {

                        bio =
                                newBio;
                    }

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

                    // Do not automatically mark as Verified.
                    // Actual status is preserved from database.
                    if (isEmpty(paymentStatus)) {

                        paymentStatus =
                                "Pending";
                    }

                    boolean success =
                            syncToCurrentUser();

                    if (success) {

                        refreshProfile();
                    }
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

    if (scene == null
            || Login.homeStage == null) {

        return;
    }

    scene =
            getBrandProfileViewScene(
                    callbackScene
            );

    Login.homeStage.setScene(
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

private boolean notEmpty(
        String value
) {

    return !isEmpty(value);
}

private String valueOrDefault(
        String value,
        String defaultValue
) {

    return notEmpty(value)
            ? value
            : defaultValue;
}

// =========================================================
// ERROR ALERT
// =========================================================

private void showError(
        String title,
        String message
) {

    Alert alert =
            new Alert(
                    Alert.AlertType.ERROR
            );

    alert.setTitle(
            title
    );

    alert.setHeaderText(
            null
    );

    alert.setContentText(
            message == null
                    ? "Something went wrong."
                    : message
    );

    alert.showAndWait();
}

// =========================================================
// NAVIGATION
// =========================================================

private void navigate(
        String key,
        Runnable callback
) {

    if (Login.homeStage == null) {
        return;
    }

    switch (key) {

        case "Dashboard":

            Login.homeStage.setScene(
                    new BrandDashboard()
                            .getBrandDashboardScene(
                                    callback
                            )
            );

            break;

        case "Campaigns":

            Login.homeStage.setScene(
                    new BrandProductsCampaignsView()
                            .getBrandProductsCampaignsViewScene(
                                    callback
                            )
            );

            break;

        case "Products / Campaigns":

            Login.homeStage.setScene(
                    new BrandProductsCampaignsView()
                            .getBrandProductsCampaignsViewScene(
                                    callback
                            )
            );

            break;

        case "Explore Organizer & Brands":

            Login.homeStage.setScene(
                    new BrandExploreOrganizersPartners()
                            .getBrandExploreScene(
                                    callback
                            )
            );

            break;

        case "Explore Orgnizer & Brand":

            Login.homeStage.setScene(
                    new BrandExploreOrganizersPartners()
                            .getBrandExploreScene(
                                    callback
                            )
            );

            break;

        case "Chat":

            Login.homeStage.setScene(
                    new BrandChatView()
                            .getBrandChatViewScene(
                                    callback
                            )
            );

            break;

        case "Subscription":

            Login.homeStage.setScene(
                    new BrandSubscriptionView()
                            .getBrandSubscriptionViewScene(
                                    callback
                            )
            );

            break;

        case "Profile":

            Login.homeStage.setScene(
                    getBrandProfileViewScene(
                            callback
                    )
            );

            break;

        case "Notification":

            Login.homeStage.setScene(
                    new BrandNotificationView()
                            .getBrandNotificationViewScene(
                                    callback
                            )
            );

            break;

        case "Support":

            Login.homeStage.setScene(
                    new BrandSupportView()
                            .getSupportViewScene(
                                    callback
                            )
            );

            break;

        case "Logout":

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
