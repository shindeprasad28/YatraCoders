package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.LoggedInUser;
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
import java.util.HashMap;
import java.util.Map;

public class AdminProfileView {


private Scene scene;
private Runnable callbackScene;

private final Firestore db;

// =========================================================
// ADMIN PROFILE DATA
// =========================================================

private String adminName = "Platform Administrator";
private String email = "";
private String phone = "";
private String location = "";
private String adminId = "";
private String description = "";

private static Image profileImage;

public AdminProfileView() {

    this.db = FirebaseConfig.getFirebaseStore();
}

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

public Scene getAdminProfileViewScene(
        Runnable callBackScene
) {

    this.callbackScene =
            callBackScene;

    // Firebase मधून actual admin data load
    syncFromCurrentUser();

    Sidebar.SceneHolder sceneHolder =
            new Sidebar.SceneHolder();

    sceneHolder.setNavigator(
            this::navigate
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
                    "Admin",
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
                    "Manage your YatraSetu administrator profile"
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
// SYNC FROM FIREBASE
// =========================================================

private void syncFromCurrentUser() {

    LoggedInUser user =
            Login.getCurrentUser();

    if (user == null) {
        return;
    }

    try {

        DocumentSnapshot document =
                db.collection("admins")
                        .document(user.getUid())
                        .get()
                        .get();

        if (!document.exists()) {

            adminName =
                    getValue(
                            user.getDisplayName(),
                            "Platform Administrator"
                    );

            email =
                    getValue(
                            user.getEmail(),
                            ""
                    );

            adminId =
                    user.getUid();

            return;
        }

        adminName =
                getFirestoreString(
                        document,
                        "fullName",
                        getValue(
                                user.getDisplayName(),
                                "Platform Administrator"
                        )
                );

        if (adminName.isEmpty()) {

            adminName =
                    getFirestoreString(
                            document,
                            "name",
                            getValue(
                                    user.getDisplayName(),
                                    "Platform Administrator"
                            )
                    );
        }

        email =
                getFirestoreString(
                        document,
                        "email",
                        getValue(
                                user.getEmail(),
                                ""
                        )
                );

        phone =
                getFirestoreString(
                        document,
                        "phone",
                        ""
                );

        location =
                getFirestoreString(
                        document,
                        "location",
                        ""
                );

        adminId =
                getFirestoreString(
                        document,
                        "adminId",
                        user.getUid()
                );

        description =
                getFirestoreString(
                        document,
                        "description",
                        ""
                );

    } catch (Exception e) {

        e.printStackTrace();

        adminName =
                getValue(
                        user.getDisplayName(),
                        "Platform Administrator"
                );

        email =
                getValue(
                        user.getEmail(),
                        ""
                );

        adminId =
                user.getUid();
    }
}

// =========================================================
// SAVE TO FIREBASE
// =========================================================

private boolean syncToCurrentUser() {

    LoggedInUser user =
            Login.getCurrentUser();

    if (user == null) {

        showAlert(
                Alert.AlertType.ERROR,
                "Profile Error",
                "No logged-in administrator found."
        );

        return false;
    }

    try {

        Map<String, Object> adminData =
                new HashMap<>();

        adminData.put(
                "fullName",
                adminName
        );

        adminData.put(
                "name",
                adminName
        );

        adminData.put(
                "email",
                email
        );

        adminData.put(
                "phone",
                phone
        );

        adminData.put(
                "location",
                location
        );

        adminData.put(
                "adminId",
                adminId
        );

        adminData.put(
                "description",
                description
        );

        adminData.put(
                "uid",
                user.getUid()
        );

        adminData.put(
                "role",
                "ADMIN"
        );

        adminData.put(
                "status",
                "ACTIVE"
        );

        db.collection("admins")
                .document(user.getUid())
                .set(adminData)
                .get();

        // Current session सुद्धा update करणे
        user.setDisplayName(
                adminName
        );

        user.setEmail(
                email
        );

        return true;

    } catch (Exception e) {

        e.printStackTrace();

        showAlert(
                Alert.AlertType.ERROR,
                "Save Failed",
                "Administrator profile could not be saved to Firebase.\n\n"
                        + e.getMessage()
        );

        return false;
    }
}

// =========================================================
// FIRESTORE HELPER
// =========================================================

private String getFirestoreString(
        DocumentSnapshot document,
        String fieldName,
        String defaultValue
) {

    String value =
            document.getString(
                    fieldName
            );

    if (value == null
            || value.trim().isEmpty()) {

        return defaultValue == null
                ? ""
                : defaultValue.trim();
    }

    return value.trim();
}

private String getValue(
        String value,
        String defaultValue
) {

    if (value == null
            || value.trim().isEmpty()) {

        return defaultValue;
    }

    return value.trim();
}

// =========================================================
// CREATE PROFILE CONTENT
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

    Label initials =
            new Label(
                    getInitials(
                            adminName
                    )
            );

    initials.setStyle(
            "-fx-text-fill:white;" +
                    "-fx-font-size:30px;" +
                    "-fx-font-weight:bold;"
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

    // =====================================================
    // ADMIN IDENTITY
    // =====================================================

    VBox identity =
            new VBox(7);

    Label name =
            new Label(
                    adminName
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
                    "Super Administrator • YatraSetu"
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
                    location.isEmpty()
                            ? "📍 Location not added"
                            : "📍 " + location
            );

    locationLabel.setStyle(
            "-fx-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-font-size:12px;"
    );

    Label idLabel =
            new Label(
                    "Admin ID: " +
                            adminId
            );

    idLabel.setStyle(
            "-fx-text-fill:" +
                    TEXT +
                    ";" +
                    "-fx-font-size:12px;"
    );

    identity.getChildren().addAll(
            name,
            role,
            locationLabel,
            idLabel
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
    // PERSONAL INFORMATION
    // =====================================================

    VBox personalCard =
            createCard();

    personalCard.getChildren().addAll(

            createLabel(
                    "PERSONAL INFORMATION",
                    12,
                    MUTED,
                    true
            ),

            createLabel(
                    "Administrator Name",
                    11,
                    MUTED,
                    false
            ),

            createLabel(
                    adminName,
                    14,
                    WHITE,
                    true
            ),

            createLabel(
                    "Administrator ID",
                    11,
                    MUTED,
                    false
            ),

            createLabel(
                    adminId,
                    14,
                    WHITE,
                    true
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

            createLabel(
                    "Administrator Email",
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
                    "Phone Number",
                    11,
                    MUTED,
                    false
            ),

            createLabel(
                    phone.isEmpty()
                            ? "Not added"
                            : phone,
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
                    location.isEmpty()
                            ? "Not added"
                            : location,
                    14,
                    WHITE,
                    true
            )
    );

    // =====================================================
    // ADMINISTRATOR ACCESS
    // =====================================================

    VBox accessCard =
            createCard();

    accessCard.getChildren().addAll(

            createLabel(
                    "ADMINISTRATOR ACCESS",
                    12,
                    MUTED,
                    true
            ),

            createLabel(
                    "Account Role",
                    11,
                    MUTED,
                    false
            ),

            createLabel(
                    "Super Administrator",
                    14,
                    GREEN,
                    true
            ),

            createLabel(
                    "Access Level",
                    11,
                    MUTED,
                    false
            ),

            createLabel(
                    "Full Platform Access",
                    14,
                    GREEN,
                    true
            ),

            createLabel(
                    "Account Permissions",
                    11,
                    MUTED,
                    false
            ),

            createLabel(
                    "Users • Payments • Support • Community • Analytics • Notifications",
                    13,
                    TEXT,
                    false
            )
    );

    // =====================================================
    // ABOUT
    // =====================================================

    VBox aboutCard =
            createCard();

    aboutCard.getChildren().addAll(

            createLabel(
                    "ABOUT ADMINISTRATOR",
                    12,
                    MUTED,
                    true
            ),

            createLabel(
                    description.isEmpty()
                            ? "No administrator description added yet."
                            : description,
                    13,
                    TEXT,
                    false
            )
    );

    // =====================================================
    // ACCOUNT STATUS
    // =====================================================

    VBox statusCard =
            createCard();

    statusCard.getChildren().addAll(

            createLabel(
                    "ACCOUNT STATUS",
                    12,
                    MUTED,
                    true
            ),

            createLabel(
                    "Administrator Account",
                    11,
                    MUTED,
                    false
            ),

            createLabel(
                    "● Active",
                    14,
                    GREEN,
                    true
            ),

            createLabel(
                    "Verification Status",
                    11,
                    MUTED,
                    false
            ),

            createLabel(
                    "Verified Administrator",
                    14,
                    GREEN,
                    true
            )
    );

    // =====================================================
    // FINAL CONTENT
    // =====================================================

    content.getChildren().addAll(
            profileCard,
            personalCard,
            contactCard,
            accessCard,
            aboutCard,
            statusCard
    );

    return content;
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
            "Select Administrator Profile Photo"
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

private void showEditProfileDialog() {

    Dialog<ButtonType> dialog =
            new Dialog<>();

    dialog.setTitle(
            "Edit Administrator Profile"
    );

    dialog.setHeaderText(
            "Update your administrator information"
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

    TextField nameField =
            new TextField(
                    adminName
            );

    nameField.setPromptText(
            "Administrator Name"
    );

    TextField emailField =
            new TextField(
                    email
            );

    emailField.setPromptText(
            "Administrator Email"
    );

    TextField phoneField =
            new TextField(
                    phone
            );

    phoneField.setPromptText(
            "Phone Number"
    );

    TextField locationField =
            new TextField(
                    location
            );

    locationField.setPromptText(
            "Location"
    );

    TextField adminIdField =
            new TextField(
                    adminId
            );

    adminIdField.setPromptText(
            "Administrator ID"
    );

    TextArea descriptionField =
            new TextArea(
                    description
            );

    descriptionField.setPromptText(
            "Tell us about the administrator profile."
    );

    descriptionField.setPrefRowCount(
            5
    );

    descriptionField.setWrapText(
            true
    );

    form.getChildren().addAll(

            createLabel(
                    "Administrator Name",
                    11,
                    MUTED,
                    true
            ),

            nameField,

            createLabel(
                    "Administrator Email",
                    11,
                    MUTED,
                    true
            ),

            emailField,

            createLabel(
                    "Phone Number",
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
                    "Administrator ID",
                    11,
                    MUTED,
                    true
            ),

            adminIdField,

            createLabel(
                    "About Administrator",
                    11,
                    MUTED,
                    true
            ),

            descriptionField
    );

    ScrollPane formScroll =
            new ScrollPane(
                    form
            );

    formScroll.setFitToWidth(
            true
    );

    formScroll.setPrefHeight(
            520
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

                    String newName =
                            nameField.getText().trim();

                    if (newName.isEmpty()) {

                        showAlert(
                                Alert.AlertType.WARNING,
                                "Validation Error",
                                "Administrator name cannot be empty."
                        );

                        return null;
                    }

                    adminName =
                            newName;

                    email =
                            emailField
                                    .getText()
                                    .trim();

                    phone =
                            phoneField
                                    .getText()
                                    .trim();

                    location =
                            locationField
                                    .getText()
                                    .trim();

                    adminId =
                            adminIdField
                                    .getText()
                                    .trim();

                    description =
                            descriptionField
                                    .getText()
                                    .trim();

                    boolean saved =
                            syncToCurrentUser();

                    if (saved) {

                        showAlert(
                                Alert.AlertType.INFORMATION,
                                "Profile Updated",
                                "Administrator profile has been successfully saved to Firebase."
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
// REFRESH PROFILE
// =========================================================

private void refreshProfile() {

    if (scene == null
            || HomeStage.homeStage == null) {

        return;
    }

    Scene newScene =
            getAdminProfileViewScene(
                    callbackScene
            );

    scene =
            newScene;

    HomeStage.homeStage.setScene(
            scene
    );
}

// =========================================================
// ALERT
// =========================================================

private void showAlert(
        Alert.AlertType type,
        String title,
        String message
) {

    Alert alert =
            new Alert(type);

    alert.setTitle(title);

    alert.setHeaderText(
            null
    );

    alert.setContentText(
            message
    );

    alert.showAndWait();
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
                    text == null
                            ? ""
                            : text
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

    if (name == null
            || name.trim().isEmpty()) {

        return "AD";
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
        String key
) {

    if (HomeStage.homeStage == null) {
        return;
    }

    switch (key) {

        case "Dashboard":

            HomeStage.homeStage.setScene(
                    new AdminDashboard()
                            .getAdminDashboardScene(
                                    callbackScene
                            )
            );

            break;


        /*    case "Users" ->
                    HomeStage.homeStage.setScene(
                            new AdminUserManagementView()
                                    .getAdminUserManagementViewScene(
                                            () -> HomeStage.homeStage.setScene(scene)
                                    )
                    );
                    */

        case "Payments":

            HomeStage.homeStage.setScene(
                    new AdminPaymentManagementView()
                            .getAdminPaymentManagementViewScene(
                                    callbackScene
                            )
            );

            break;

        case "Travel Chat Controlls":

            HomeStage.homeStage.setScene(
                    new AdminTravelerChatManagementView()
                            .getAdminTravelerChatControlScene(
                                    callbackScene
                            )
            );

            break;

        case "Support/Ticekts":

            HomeStage.homeStage.setScene(
                    new AdminSupportManagementView()
                            .getAdminSupportManagementViewScene(
                                    callbackScene
                            )
            );

            break;

        case "Analytics":

            HomeStage.homeStage.setScene(
                    new AdminAnalyticsView()
                            .getAdminAnalyticsViewScene(
                                    callbackScene
                            )
            );

            break;

        case "About Us":

            HomeStage.homeStage.setScene(
                    new AboutUsView()
                            .getAboutUsViewScene(
                                    callbackScene
                            )
            );

            break;

        case "Notification":
        case "Notifications":

            HomeStage.homeStage.setScene(
                    new AdminNotificationView()
                            .getAdminNotificationViewScene(
                                    callbackScene
                            )
            );

            break;

        case "Profile":

            HomeStage.homeStage.setScene(
                    getAdminProfileViewScene(
                            callbackScene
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
