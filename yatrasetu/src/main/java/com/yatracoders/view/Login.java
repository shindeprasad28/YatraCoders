package com.yatracoders.view;


import com.yatracoders.config.FirebaseLoginService;
import com.yatracoders.dao.FirebaseUserDao;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.view.admin.AdminDashboard;
import com.yatracoders.view.admin.AdminProfileView;
import com.yatracoders.view.brand.BrandDashboard;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.organizer.OrganizerDashboard;
import com.yatracoders.view.partner.PartnerDashboard;
import com.yatracoders.view.traveler.TravelerDashboard;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * YatraSetu Authentication Entry Screen.
 *
 * Authentication:
 * Firebase Authentication
 *
 * User Data:
 * Cloud Firestore
 */
public class Login extends javafx.application.Application {

    public static Stage homeStage;

    private static LoggedInUser currentUser;

    private static final String GREEN_DARK = "#04140F";
    private static final String GREEN_CARD = "#0B241B";
    private static final String BORDER = "#194D3A";
    private static final String ORANGE = "#FF841D";
    private static final String WHITE = "#F5F4EE";
    private static final String MUTED = "#8FA39A";

    @Override
    public void start(Stage stage) {

        homeStage = stage;

        showLoginScene();

        homeStage.setTitle(
                "YatraSetu — Let's Explore Together"
        );

        homeStage.setMinWidth(1100);
        homeStage.setMinHeight(720);
        homeStage.setResizable(true);

        homeStage.show();
    }

    /**
     * Current Firebase logged-in user.
     */
    public static LoggedInUser getCurrentUser() {
        return currentUser;
    }

    /**
     * Logout current user.
     */
    public static void logout() {

        currentUser = null;

        showLoginScene();
    }

    /**
     * Show Login Scene.
     */
    public static void showLoginScene() {

        if (homeStage == null) {
            return;
        }

        homeStage.setScene(
                new LoginView().getLoginScene()
        );
    }

    /**
     * Open Signup Role Selection.
     */
    private static void openSignup() {

        if (homeStage == null) {
            return;
        }

        homeStage.setScene(
                new SignupView().getRoleSelectionScene()
        );
    }

    /**
     * Opens profile according to current user's role.
     */
    public static void openCurrentUserProfile() {

        if (homeStage == null || currentUser == null) {
            return;
        }

        switch (currentUser.getRole()) {

            case TRAVELER:
                homeStage.setScene(
                        new com.yatracoders.view.traveler.TravelerProfileView()
                                .getTravelerProfileViewScene(null)
                );
                break;

            case ORGANIZER:
                homeStage.setScene(
                        new com.yatracoders.view.organizer.OrganizerProfileView()
                                .getOrganizerProfileViewScene(null)
                );
                break;

            case PARTNER:
                homeStage.setScene(
                        new com.yatracoders.view.partner.PartnerProfileView()
                                .getPartnerProfileViewScene(null)
                );
                break;

            case BRAND:
                homeStage.setScene(
                        new com.yatracoders.view.brand.BrandProfileView()
                                .getBrandProfileViewScene(null)
                );
                break;

            case ADMIN:
                homeStage.setScene(
                        new AdminProfileView()
                                .getAdminProfileViewScene(null)
                );
                break;

            default:
                break;
        }
    }

    /**
     * Opens correct dashboard according to role.
     */
    private static void openDashboard(
            LoggedInUser user
    ) {

        if (homeStage == null || user == null) {
            return;
        }

        currentUser = user;

        switch (user.getRole()) {

            case TRAVELER:

                homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(null)
                );
                break;

            case ORGANIZER:

                homeStage.setScene(
                        new OrganizerDashboard(
                                user.getDisplayName()
                        ).getOrganizerDashboardScene(null)
                );
                break;

            case PARTNER:

                /*
                 * तुझ्या existing PartnerDashboard constructor
                 * प्रमाणे हा code ठेवला आहे.
                 */
                homeStage.setScene(
                        new PartnerDashboard(
                                user.getDisplayName()
                        ).getPartnerDashboardScene(null)
                );
                break;

            case BRAND:

                homeStage.setScene(
                        new BrandDashboard()
                                .getBrandDashboardScene(null)
                );
                break;

            case ADMIN:

                homeStage.setScene(
                        new AdminDashboard()
                                .getAdminDashboardScene(null)
                );
                break;

            default:
                break;
        }
    }

    /**
     * Login UI.
     */
    private static class LoginView {

        private Scene scene;

        Scene getLoginScene() {

            BorderPane root = new BorderPane();

            root.setStyle(
                    "-fx-background-color:" + GREEN_DARK + ";"
            );

            HBox page = new HBox(0);

            page.setFillHeight(true);

            page.getChildren().add(
                    createBrandPanel()
            );

            page.getChildren().add(
                    createSignInPanel()
            );

            HBox.setHgrow(
                    page.getChildren().get(1),
                    Priority.ALWAYS
            );

            root.setCenter(page);

            scene = new Scene(
                    root,
                    1440,
                    900
            );

            return scene;
        }

        /**
         * Left Brand Panel.
         */
        private VBox createBrandPanel() {

            VBox panel = new VBox(0);

            panel.setPrefWidth(620);
            panel.setMinWidth(500);

            panel.setStyle(
                    "-fx-background-color:" + Sidebar.BG + ";" +
                    "-fx-border-color:" + BORDER + ";" +
                    "-fx-border-width:0 1 0 0;"
            );

            StackPane visual = new StackPane();

            VBox.setVgrow(
                    visual,
                    Priority.ALWAYS
            );

            ImageView heroImage = loadImage(
                    "/assets/images/traveler.jpeg",
                    720,
                    900
            );

            heroImage.setPreserveRatio(false);
            heroImage.setOpacity(0.62);

            Region overlay = new Region();

            overlay.setStyle(
                    "-fx-background-color:" +
                    "linear-gradient(to bottom, " +
                    "rgba(4,20,15,0.30), " +
                    "rgba(4,20,15,0.96));"
            );

            VBox content = new VBox(0);

            content.setPadding(
                    new Insets(42, 48, 40, 48)
            );

            content.setMaxWidth(620);

            HBox logoRow = new HBox(12);

            logoRow.setAlignment(
                    Pos.CENTER_LEFT
            );

            ImageView logo = loadLogo(
                    300,
                    400
            );

            logoRow.getChildren().add(
                    logo
            );

            Region topGap = new Region();

            VBox.setVgrow(
                    topGap,
                    Priority.ALWAYS
            );

            VBox hero = new VBox(16);

            hero.setMaxWidth(500);

            hero.getChildren().addAll(

                    text(
                            "Travel is better\nwhen shared.",
                            43,
                            WHITE,
                            true
                    ),

                    text(
                            "Discover places. Find people. Create experiences.\n" +
                            "YatraSetu brings the entire travel community together.",
                            14,
                            "#D2DED8",
                            false
                    ),

                    gap(8),

                    createFeatureRow(
                            "01",
                            "DISCOVER",
                            "Find trips, destinations and experiences."
                    ),

                    createFeatureRow(
                            "02",
                            "CONNECT",
                            "Meet travelers, organizers and trusted partners."
                    ),

                    createFeatureRow(
                            "03",
                            "EXPERIENCE",
                            "Plan, book and manage your journey together."
                    )
            );

            Region bottomGap = new Region();

            VBox.setVgrow(
                    bottomGap,
                    Priority.ALWAYS
            );

            Label quote = text(
                    "\"Let's explore together — one journey at a time.\"",
                    11,
                    "#D2DED8",
                    false
            );

            content.getChildren().addAll(
                    logoRow,
                    topGap,
                    hero,
                    bottomGap,
                    quote,
                    gap(10),
                    text(
                            "YATRASETU  •  PREMIUM TRAVEL COMMUNITY",
                            8,
                            MUTED,
                            true
                    )
            );

            visual.getChildren().addAll(
                    heroImage,
                    overlay,
                    content
            );

            panel.getChildren().add(
                    visual
            );

            return panel;
        }

        private HBox createFeatureRow(
                String icon,
                String title,
                String desc
        ) {

            HBox row = new HBox(13);

            row.setAlignment(
                    Pos.CENTER_LEFT
            );

            Label iconLabel = text(
                    icon,
                    18,
                    ORANGE,
                    true
            );

            iconLabel.setMinWidth(24);

            VBox copy = new VBox(3);

            copy.getChildren().addAll(
                    text(
                            title,
                            13,
                            WHITE,
                            true
                    ),

                    text(
                            desc,
                            11,
                            MUTED,
                            false
                    )
            );

            row.getChildren().addAll(
                    iconLabel,
                    copy
            );

            return row;
        }

        /**
         * Right Login Panel.
         */
        private VBox createSignInPanel() {

            StackPane area = new StackPane();

            area.setPadding(
                    new Insets(32)
            );

            area.setStyle(
                    "-fx-background-color:" +
                    GREEN_DARK +
                    ";"
            );

            VBox card = new VBox(0);

            card.setMaxWidth(500);
            card.setMinWidth(400);

            card.setPadding(
                    new Insets(38)
            );

            card.setStyle(
                    "-fx-background-color:" +
                    GREEN_CARD +
                    ";" +

                    "-fx-background-radius:22;" +

                    "-fx-border-color:" +
                    BORDER +
                    ";" +

                    "-fx-border-radius:22;"
            );

            Label eyebrow = text(
                    "WELCOME BACK",
                    10,
                    ORANGE,
                    true
            );

            Label title = text(
                    "Sign in to YatraSetu",
                    30,
                    WHITE,
                    true
            );

            Label subtitle = text(
                    "Access your travel dashboard and continue your journey.",
                    12,
                    MUTED,
                    false
            );

            subtitle.setWrapText(true);

            VBox fields = new VBox(8);

            fields.setPadding(
                    new Insets(28, 0, 0, 0)
            );

            TextField email = new TextField();

            email.setPromptText(
                    "Enter your email address"
            );

            email.setPrefHeight(48);
            email.setStyle(inputStyle());

            PasswordField password =
                    new PasswordField();

            password.setPromptText(
                    "Enter your password"
            );

            password.setPrefHeight(48);
            password.setStyle(inputStyle());

            fields.getChildren().addAll(

                    fieldLabel(
                            "EMAIL ADDRESS"
                    ),

                    email,

                    gap(5),

                    fieldLabel(
                            "PASSWORD"
                    ),

                    password
            );

            HBox options = new HBox();

            options.setAlignment(
                    Pos.CENTER_LEFT
            );

            options.setPadding(
                    new Insets(10, 0, 0, 0)
            );

            CheckBox remember =
                    new CheckBox("Remember me");

            remember.setStyle(
                    "-fx-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-font-size:11px;"
            );

            Region push = new Region();

            HBox.setHgrow(
                    push,
                    Priority.ALWAYS
            );

            Hyperlink forgot =
                    new Hyperlink(
                            "Forgot password?"
                    );

            forgot.setStyle(
                    "-fx-text-fill:" +
                    ORANGE +
                    ";" +
                    "-fx-font-size:11px;" +
                    "-fx-padding:0;"
            );

            forgot.setOnAction(e ->
                    showMessage(
                            "Password Reset",
                            "Password reset functionality will be connected with Firebase here."
                    )
            );

            options.getChildren().addAll(
                    remember,
                    push,
                    forgot
            );

            Label status = text(
                    "",
                    11,
                    "#FF7B72",
                    false
            );

            status.setWrapText(true);

            status.setPadding(
                    new Insets(12, 0, 0, 0)
            );

            Button signIn =
                    primaryButton("Sign In");

            signIn.setMaxWidth(
                    Double.MAX_VALUE
            );

            signIn.setPrefHeight(50);

            signIn.setOnAction(e ->
                    authenticate(
                            email,
                            password,
                            status
                    )
            );

            password.setOnAction(e ->
                    authenticate(
                            email,
                            password,
                            status
                    )
            );

            HBox divider = new HBox(10);

            divider.setAlignment(
                    Pos.CENTER
            );

            divider.setPadding(
                    new Insets(22, 0, 18, 0)
            );

            Region l = line();
            Region r = line();

            HBox.setHgrow(
                    l,
                    Priority.ALWAYS
            );

            HBox.setHgrow(
                    r,
                    Priority.ALWAYS
            );

            divider.getChildren().addAll(
                    l,
                    text(
                            "OR",
                            9,
                            MUTED,
                            true
                    ),
                    r
            );

            HBox newUser = new HBox(5);

            newUser.setAlignment(
                    Pos.CENTER
            );

            newUser.getChildren().addAll(

                    text(
                            "New to YatraSetu?",
                            11,
                            MUTED,
                            false
                    ),

                    linkButton(
                            "Create an account",
                            e -> openSignup()
                    )
            );

            card.getChildren().addAll(

                    eyebrow,
                    gap(7),

                    title,
                    gap(5),

                    subtitle,

                    fields,

                    options,

                    status,

                    gap(12),

                    signIn,

                    divider,

                    newUser
            );

            area.getChildren().add(
                    card
            );

            VBox wrapper = new VBox(area);

            VBox.setVgrow(
                    area,
                    Priority.ALWAYS
            );

            return wrapper;
        }

        /**
         * Firebase Authentication + Firestore Login.
         */
        private void authenticate(
                TextField email,
                PasswordField password,
                Label status
        ) {

            String userEmail =
                    email.getText().trim();

            String userPassword =
                    password.getText();

            if (userEmail.isEmpty()
                    || userPassword.isEmpty()) {

                setError(
                        status,
                        "Please enter both email address and password."
                );

                return;
            }

            if (!userEmail.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
            )) {

                setError(
                        status,
                        "Please enter a valid email address."
                );

                return;
            }

            try {

                setLoading(
                        status,
                        "Signing in..."
                );

                /*
                 * STEP 1
                 * Firebase Authentication
                 */
                FirebaseLoginService loginService =
                        new FirebaseLoginService();

                FirebaseLoginService.FirebaseLoginResponse
                        firebaseUser =
                        loginService.signIn(
                                userEmail,
                                userPassword
                        );

                /*
                 * STEP 2
                 * Firebase Auth मधून UID मिळाला.
                 */
                String uid =
                        firebaseUser.getUid();

                /*
                 * STEP 3
                 * Firestore मधून role user शोधा.
                 */
                FirebaseUserDao userDao =
                        new FirebaseUserDao();

                LoggedInUser user =
                        userDao.findUserByUid(uid);

                if (user == null) {

                    setError(
                            status,
                            "Your account was authenticated, but user profile was not found in Firestore."
                    );

                    return;
                }

                /*
                 * STEP 4
                 * Account Status check.
                 */
                if (user.getStatus()
                        == AccountStatus.PENDING) {

                    setError(
                            status,
                            "Your " +
                            user.getRole()
                                    .name()
                                    .toLowerCase() +
                            " account is pending Admin verification."
                    );

                    return;
                }

                if (user.getStatus()
                        != AccountStatus.ACTIVE) {

                    setError(
                            status,
                            "Your account is currently not active. Please contact YatraSetu support."
                    );

                    return;
                }

                /*
                 * STEP 5
                 * Open correct dashboard.
                 */
                openDashboard(user);

            } catch (Exception ex) {

                ex.printStackTrace();

                String message =
                        ex.getMessage();

                if (message == null
                        || message.trim().isEmpty()) {

                    message =
                            "Login failed. Please try again.";
                }

                setError(
                        status,
                        message
                );
            }
        }
    }

    private static void setError(
            Label status,
            String message
    ) {

        status.setText(message);

        status.setStyle(
                "-fx-text-fill:#FF7B72;" +
                "-fx-font-size:11px;"
        );
    }

    private static void setLoading(
            Label status,
            String message
    ) {

        status.setText(message);

        status.setStyle(
                "-fx-text-fill:" +
                ORANGE +
                ";" +
                "-fx-font-size:11px;"
        );
    }

    private static ImageView loadImage(
            String path,
            double width,
            double height
    ) {

        try {

            Image image = new Image(
                    Login.class.getResourceAsStream(path)
            );

            ImageView view =
                    new ImageView(image);

            view.setFitWidth(width);
            view.setFitHeight(height);

            view.setPreserveRatio(true);

            return view;

        } catch (Exception ex) {

            return new ImageView();
        }
    }

    private static ImageView loadLogo(
            double width,
            double height
    ) {

        try {

            Image image = new Image(
                    Login.class.getResourceAsStream(
                            "/assets/images/logo-yt.png"
                    )
            );

            ImageView view =
                    new ImageView(image);

            view.setFitWidth(width);
            view.setFitHeight(height);

            view.setPreserveRatio(true);

            return view;

        } catch (Exception ex) {

            return new ImageView();
        }
    }

    private static Label text(
            String value,
            double size,
            String color,
            boolean bold
    ) {

        Label label =
                new Label(value);

        label.setWrapText(true);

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
                        : "normal") +
                ";"
        );

        return label;
    }

    private static Label fieldLabel(
            String value
    ) {

        return text(
                value,
                9,
                MUTED,
                true
        );
    }

    private static Region gap(
            double height
    ) {

        Region r = new Region();

        r.setMinHeight(height);
        r.setPrefHeight(height);

        return r;
    }

    private static Region line() {

        Region r = new Region();

        r.setPrefHeight(1);

        r.setStyle(
                "-fx-background-color:" +
                BORDER +
                ";"
        );

        return r;
    }

    private static String inputStyle() {

        return
                "-fx-background-color:#071B14;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:" + MUTED + ";" +
                "-fx-font-size:12px;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-padding:0 14;";
    }

    private static Button primaryButton(
            String value
    ) {

        Button button =
                new Button(value);

        button.setStyle(
                "-fx-background-color:" +
                ORANGE +
                ";" +

                "-fx-text-fill:white;" +

                "-fx-font-size:13px;" +

                "-fx-font-weight:bold;" +

                "-fx-background-radius:11;" +

                "-fx-cursor:hand;"
        );

        return button;
    }

    private static Hyperlink linkButton(
            String value,
            javafx.event.EventHandler<
                    javafx.event.ActionEvent
                    > handler
    ) {

        Hyperlink hyperlink =
                new Hyperlink(value);

        hyperlink.setStyle(
                "-fx-text-fill:" +
                ORANGE +
                ";" +

                "-fx-font-size:11px;" +

                "-fx-font-weight:bold;" +

                "-fx-padding:0;"
        );

        hyperlink.setOnAction(handler);

        return hyperlink;
    }

    private static void showMessage(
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
}