package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

public class PartnerDashboard extends BorderPane {

    // =========================================================
    // COLORS
    // =========================================================

    public static final String BG = "#080F0C";
    public static final String SIDEBAR = "#0B1210";
    public static final String CARD = "#0D1914";
    public static final String CARD_2 = "#111C18";
    public static final String BORDER = "#20372A";

    public static final String GREEN = "#A8D52A";
    public static final String GREEN_DARK = "#263D0C";

    public static final String ORANGE = "#FF7818";
    public static final String ORANGE_LIGHT = "#FF9A4D";

    public static final String WHITE = "#F2EAE1";
    public static final String TEXT = "#F2EAE1";
    public static final String MUTED = "#A69E95";

    // =========================================================
    // CONTENT
    // =========================================================

    private final StackPane content = new StackPane();

    private final Label title = new Label();
    private final Label subtitle = new Label();

    private final Map<String, Button> navButtons =
            new LinkedHashMap<>();

    // =========================================================
    // SHARED PROFILE IMAGE
    // =========================================================

    /*
     * IMPORTANT:
     * Top Bar आणि Profile Page दोन्ही हीच Image वापरतील.
     */
    private Image profileImage;

    /*
     * Top Bar मधला ImageView.
     * Upload केल्यावर हा update होईल.
     */
    private ImageView topProfileImage;

    /*
     * Default avatar.
     */
    private StackPane topAvatarBox;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public PartnerDashboard() {

        setStyle(
                "-fx-background-color:" + BG + ";"
        );

        setLeft(
                createSidebar()
        );

        setCenter(
                createWorkspace()
        );

        showHome();
    }

    // =========================================================
    // SIDEBAR
    // =========================================================

    private VBox createSidebar() {

        VBox sidebar = new VBox(6);

        sidebar.setPrefWidth(275);
        sidebar.setMinWidth(275);
        sidebar.setMaxWidth(275);

        sidebar.setPadding(
                new Insets(
                        26,
                        18,
                        20,
                        18
                )
        );

        sidebar.setStyle(
                "-fx-background-color:" + SIDEBAR + ";" +
                "-fx-border-color:#18251F;" +
                "-fx-border-width:0 1 0 0;"
        );

        // =====================================================
        // LOGO
        // =====================================================

        StackPane logoBox = new StackPane();

        logoBox.setPrefHeight(72);

        ImageView logo = image(
                "/assets/images/logo-yt.png",
                170,
                58
        );

        logoBox.getChildren().add(logo);

        sidebar.getChildren().add(logoBox);

        // =====================================================
        // FIND WORK
        // =====================================================

        Button findWork = actionButton(
                "+   Find New Work",
                ORANGE,
                Color.WHITE
        );

        findWork.setPrefHeight(52);

        findWork.setOnAction(
                e -> showFindOrganizers()
        );

        sidebar.getChildren().add(
                padded(
                        findWork,
                        8,
                        10,
                        24,
                        10
                )
        );

        // =====================================================
        // SECTION
        // =====================================================

        Label section = label(
                "PARTNER",
                10,
                "#66736C",
                true
        );

        section.setPadding(
                new Insets(
                        12,
                        0,
                        6,
                        12
                )
        );

        sidebar.getChildren().add(section);

        // =====================================================
        // NAVIGATION
        // =====================================================

        addNav(sidebar, "Dashboard", "▦");
        addNav(sidebar, "My Services", "◆");
        addNav(sidebar, "Portfolio", "▣");
        addNav(sidebar, "Find Organizers", "♟");
        addNav(sidebar, "Find Brands", "◆");
        addNav(sidebar, "Requests", "✦");
        addNav(sidebar, "Projects", "◈");
        addNav(sidebar, "Messages", "◉");
        addNav(sidebar, "Calendar", "◎");
        addNav(sidebar, "Earnings", "₹");
        addNav(sidebar, "Reviews", "★");
        addNav(sidebar, "Analytics", "▥");

        // =====================================================
        // SPACER
        // =====================================================

        Region spacer = new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        sidebar.getChildren().add(spacer);

        // =====================================================
        // SETTINGS
        // =====================================================

        Button settings = navButton(
                "⚙",
                "Settings"
        );

        navButtons.put(
                "Settings",
                settings
        );

        settings.setOnAction(
                e -> showSettings()
        );

        sidebar.getChildren().add(settings);

        // =====================================================
        // SUPPORT
        // =====================================================

        Button support = navButton(
                "?",
                "Support"
        );

        navButtons.put(
                "Support",
                support
        );

        support.setOnAction(
                e -> showSupport()
        );

        sidebar.getChildren().add(support);

        // =====================================================
        // LOGOUT
        // =====================================================

        Button logout = navButton(
                "↪",
                "Logout"
        );

        navButtons.put(
                "Logout",
                logout
        );

        logout.setOnAction(
                e -> showLogout()
        );

        sidebar.getChildren().add(logout);

        // =====================================================
        // FOOTER
        // =====================================================

        sidebar.getChildren().add(
                label(
                        "YatraSetu • Partner Workspace",
                        10,
                        "#66736C",
                        false
                )
        );

        return sidebar;
    }

    // =========================================================
    // ADD NAV
    // =========================================================

    private void addNav(
            VBox sidebar,
            String text,
            String icon
    ) {

        Button button = navButton(
                icon,
                text
        );

        navButtons.put(
                text,
                button
        );

        sidebar.getChildren().add(button);
    }

    // =========================================================
    // NAV BUTTON
    // =========================================================

    private Button navButton(
            String icon,
            String text
    ) {

        Button button = new Button();

        button.setMaxWidth(
                Double.MAX_VALUE
        );

        button.setPrefHeight(47);

        button.setCursor(
                Cursor.HAND
        );

        HBox row = new HBox(15);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        Label iconLabel = label(
                icon,
                18,
                MUTED,
                true
        );

        iconLabel.setMinWidth(28);

        iconLabel.setAlignment(
                Pos.CENTER
        );

        Label textLabel = label(
                text,
                14,
                TEXT,
                true
        );

        row.getChildren().addAll(
                iconLabel,
                textLabel
        );

        button.setGraphic(row);

        button.setOnAction(
                e -> navigate(text)
        );

        applyNavStyle(
                button,
                false
        );

        return button;
    }

    // =========================================================
    // WORKSPACE
    // =========================================================

    private Node createWorkspace() {

        BorderPane workspace = new BorderPane();

        workspace.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        workspace.setTop(
                createTopBar()
        );

        ScrollPane scroll = new ScrollPane(
                content
        );

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        workspace.setCenter(scroll);

        return workspace;
    }

    // =========================================================
    // TOP BAR
    // =========================================================

    private HBox createTopBar() {

        HBox top = new HBox(18);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        top.setPadding(
                new Insets(
                        24,
                        32,
                        18,
                        36
                )
        );

        top.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-border-color:#17241F;" +
                "-fx-border-width:0 0 1 0;"
        );

        VBox heading = new VBox(4);

        title.setStyle(
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        subtitle.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:13px;"
        );

        heading.getChildren().addAll(
                title,
                subtitle
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        // =====================================================
        // SEARCH
        // =====================================================

        TextField search = new TextField();

        search.setPromptText(
                "Search services, organizers, brands..."
        );

        search.setPrefWidth(310);
        search.setPrefHeight(44);

        styleInput(search);

        // =====================================================
        // NOTIFICATION
        // =====================================================

        Button notification = actionButton(
                "◔",
                CARD_2,
                Color.web(TEXT)
        );

        notification.setPrefSize(
                44,
                44
        );

        notification.setOnAction(
                e -> showNotifications()
        );

        // =====================================================
        // PROFILE
        // =====================================================

        topAvatarBox = new StackPane();

        topAvatarBox.setPrefSize(
                42,
                42
        );

        topAvatarBox.setMinSize(
                42,
                42
        );

        topAvatarBox.setMaxSize(
                42,
                42
        );

        topAvatarBox.setStyle(
                "-fx-background-color:" +
                ORANGE +
                ";" +
                "-fx-background-radius:50%;"
        );

        /*
         * Default avatar letter.
         */
        Label defaultAvatar = label(
                "A",
                14,
                WHITE,
                true
        );

        topAvatarBox.getChildren().add(
                defaultAvatar
        );

        /*
         * जर आधी profile image set असेल
         * तर Top Bar ला लगेच दाखव.
         */
        if (profileImage != null) {
            updateTopProfileImage();
        }

        VBox user = new VBox(
                1,
                label(
                        "Partner",
                        12,
                        TEXT,
                        true
                ),
                label(
                        "Freelancer",
                        10,
                        MUTED,
                        false
                )
        );

        HBox profile = new HBox(
                9,
                topAvatarBox,
                user
        );

        profile.setAlignment(
                Pos.CENTER_LEFT
        );

        profile.setCursor(
                Cursor.HAND
        );

        profile.setOnMouseClicked(
                e -> showProfile()
        );

        top.getChildren().addAll(
                heading,
                spacer,
                search,
                notification,
                profile
        );

        return top;
    }

    // =========================================================
    // PROFILE IMAGE GETTER
    // =========================================================

    public Image getProfileImage() {
        return profileImage;
    }

    // =========================================================
    // PROFILE IMAGE SETTER
    // =========================================================

    public void setProfileImage(Image image) {

        this.profileImage = image;

        updateTopProfileImage();
    }

    // =========================================================
    // UPDATE TOP BAR PROFILE IMAGE
    // =========================================================

    private void updateTopProfileImage() {

        if (topAvatarBox == null) {
            return;
        }

        if (profileImage == null) {
            return;
        }

        topProfileImage = new ImageView(
                profileImage
        );

        topProfileImage.setFitWidth(42);
        topProfileImage.setFitHeight(42);

        topProfileImage.setPreserveRatio(false);

        /*
         * Circle clip.
         */
        javafx.scene.shape.Circle clip =
                new javafx.scene.shape.Circle(
                        21,
                        21,
                        21
                );

        topProfileImage.setClip(clip);

        topAvatarBox.getChildren().clear();

        topAvatarBox.getChildren().add(
                topProfileImage
        );
    }

    // =========================================================
    // OPEN PROFILE IMAGE CHOOSER
    // =========================================================

    public void chooseProfileImage() {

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

        setProfileImage(image);

        /*
         * Profile page open असेल तर refresh कर.
         */
        if (content.getChildren().size() > 0) {

            Node current =
                    content.getChildren().get(0);

            if (current instanceof PartnerProfileView) {

                ((PartnerProfileView) current)
                        .refreshProfileImage();
            }
        }
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(String page) {

        switch (page) {

            case "Dashboard":
                showHome();
                break;

            case "My Services":
                showServices();
                break;

            case "Portfolio":
                showPortfolio();
                break;

            case "Find Organizers":
                showFindOrganizers();
                break;

            case "Find Brands":
                showFindBrands();
                break;

            case "Requests":
                showRequests();
                break;

            case "Projects":
                showProjects();
                break;

            case "Messages":
                showMessages();
                break;

            case "Calendar":
                showCalendar();
                break;

            case "Earnings":
                showEarnings();
                break;

            case "Reviews":
                showReviews();
                break;

            case "Analytics":
                showAnalytics();
                break;

            case "Settings":
                showSettings();
                break;

            case "Support":
                showSupport();
                break;

            case "Logout":
                showLogout();
                break;

            default:
                showHome();
                break;
        }
    }

    // =========================================================
    // HOME
    // =========================================================

    public void showHome() {

        setPage(
                "Dashboard",
                "Manage your services, organizers, brands and projects.",
                new PartnerHomeView(this)
        );
    }

    // =========================================================
    // SERVICES
    // =========================================================

    public void showServices() {

        setPage(
                "My Services",
                "Create and manage the services you provide.",
                new PartnerServicesView(this)
        );
    }

    // =========================================================
    // PORTFOLIO
    // =========================================================

    public void showPortfolio() {

        setPage(
                "Portfolio",
                "Showcase your work, skills and previous projects.",
                new PartnerPortfolioView(this)
        );
    }

    // =========================================================
    // FIND ORGANIZERS
    // =========================================================

    public void showFindOrganizers() {

        setPage(
                "Find Organizers",
                "Discover organizers looking for professional partners.",
                new PartnerFindOrganizersView(this)
        );
    }

    // =========================================================
    // FIND BRANDS
    // =========================================================

    public void showFindBrands() {

        setPage(
                "Find Brands",
                "Discover brands that need your professional services.",
                new PartnerFindBrandsView(this)
        );
    }

    // =========================================================
    // REQUESTS
    // =========================================================

    public void showRequests() {

        setPage(
                "Requests",
                "Manage incoming and outgoing work requests.",
                new PartnerRequestView(this)
        );
    }

    // =========================================================
    // PROJECTS
    // =========================================================

    public void showProjects() {

        setPage(
                "Projects",
                "Track your active, upcoming and completed projects.",
                new PartnerProjectView(this)
        );
    }

    // =========================================================
    // MESSAGES
    // =========================================================

    public void showMessages() {

        setPage(
                "Messages",
                "Chat with organizers, brands and clients.",
                new PartnerMessagesView(this)
        );
    }

    // =========================================================
    // CALENDAR
    // =========================================================

    public void showCalendar() {

        setPage(
                "Calendar",
                "Manage project schedules, meetings and deadlines.",
                new PartnerCalendarView(this)
        );
    }

    // =========================================================
    // EARNINGS
    // =========================================================

    public void showEarnings() {

        setPage(
                "Earnings",
                "Track your income, payouts, payments and financial activity.",
                new PartnerEarningView(this)
        );
    }

    // =========================================================
    // PAYMENT
    // =========================================================

    public void showPayment() {

        title.setText(
                "Payment"
        );

        subtitle.setText(
                "Manage your payments, payouts and payment history."
        );

        clearNavSelection();

        content.getChildren().setAll(
                new PartnerPaymentView(this)
        );
    }

    // =========================================================
    // PAYMENT SETTINGS
    // =========================================================

    public void showPaymentSettings() {

        title.setText(
                "Payment Settings"
        );

        subtitle.setText(
                "Manage your bank account and UPI payment details."
        );

        clearNavSelection();

        content.getChildren().setAll(
                new PartnerPaymentSettingsView(this)
        );
    }

    // =========================================================
    // REVIEWS
    // =========================================================

    public void showReviews() {

        setPage(
                "Reviews",
                "View feedback and ratings from your clients.",
                new PartnerReviewView(this)
        );
    }

    // =========================================================
    // ANALYTICS
    // =========================================================

    public void showAnalytics() {

        setPage(
                "Analytics",
                "Track your partner business performance.",
                new PartnerAnalyticsView(this)
        );
    }

    // =========================================================
    // NOTIFICATIONS
    // =========================================================

    public void showNotifications() {

        title.setText(
                "Notifications"
        );

        subtitle.setText(
                "Recent partner updates and activity."
        );

        clearNavSelection();

        content.getChildren().setAll(
                new PartnerNotificationView(this)
        );
    }

    // =========================================================
    // PROFILE
    // =========================================================

    public void showProfile() {

        title.setText(
                "Profile"
        );

        subtitle.setText(
                "View and manage your partner account."
        );

        clearNavSelection();

        content.getChildren().setAll(
                new PartnerProfileView(this)
        );
    }

    // =========================================================
    // SETTINGS
    // =========================================================

    public void showSettings() {

        setPage(
                "Settings",
                "Manage your partner account and workspace settings.",
                new PartnerSettingsView(this)
        );
    }

    // =========================================================
    // SUPPORT
    // =========================================================

    public void showSupport() {

        title.setText(
                "Support"
        );

        subtitle.setText(
                "Get help from YatraSetu support."
        );

        clearNavSelection();

        content.getChildren().setAll(
                new PartnerSupportView(this)
        );
    }

    // =========================================================
    // LOGOUT
    // =========================================================

    public void showLogout() {

        title.setText(
                "Logout"
        );

        subtitle.setText(
                "Sign out from your partner account."
        );

        clearNavSelection();

        content.getChildren().setAll(
                new PartnerLogoutView(this)
        );
    }

    // =========================================================
    // SET PAGE
    // =========================================================

    private void setPage(
            String page,
            String sub,
            Node view
    ) {

        title.setText(page);
        subtitle.setText(sub);

        for (
                Map.Entry<String, Button> entry :
                navButtons.entrySet()
        ) {

            boolean active =
                    entry.getKey().equals(page);

            applyNavStyle(
                    entry.getValue(),
                    active
            );
        }

        content.getChildren().setAll(view);
    }

    // =========================================================
    // CLEAR NAV SELECTION
    // =========================================================

    private void clearNavSelection() {

        for (Button button : navButtons.values()) {

            applyNavStyle(
                    button,
                    false
            );
        }
    }

    // =========================================================
    // NAV STYLE
    // =========================================================

    private void applyNavStyle(
            Button button,
            boolean active
    ) {

        if (active) {

            button.setStyle(
                    "-fx-background-color:" +
                    ORANGE +
                    ";" +
                    "-fx-background-radius:10;" +
                    "-fx-border-color:" +
                    ORANGE_LIGHT +
                    ";" +
                    "-fx-border-width:0 4 0 0;" +
                    "-fx-border-radius:10;" +
                    "-fx-cursor:hand;"
            );

        } else {

            button.setStyle(
                    "-fx-background-color:transparent;" +
                    "-fx-background-radius:10;" +
                    "-fx-border-color:transparent;" +
                    "-fx-border-width:0;" +
                    "-fx-cursor:hand;"
            );
        }
    }

    // =========================================================
    // LABEL
    // =========================================================

    public static Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label = new Label(text);

        label.setStyle(
                "-fx-text-fill:" +
                color +
                ";" +
                "-fx-font-size:" +
                size +
                "px;" +
                (
                        bold
                                ? "-fx-font-weight:bold;"
                                : ""
                )
        );

        label.setWrapText(true);

        return label;
    }

    // =========================================================
    // PAGE
    // =========================================================

    public static VBox page() {

        VBox root = new VBox(18);

        root.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        return root;
    }

    // =========================================================
    // CARD
    // =========================================================

    public static VBox card() {

        VBox box = new VBox(14);

        box.setPadding(
                new Insets(18)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:18;"
        );

        return box;
    }

    // =========================================================
    // PRIMARY BUTTON
    // =========================================================

    public static Button primaryButton(
            String text
    ) {

        return actionButton(
                text,
                ORANGE,
                Color.WHITE
        );
    }

    // =========================================================
    // OUTLINE BUTTON
    // =========================================================

    public static Button outlineButton(
            String text
    ) {

        Button button = new Button(text);

        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + ORANGE + ";" +
                "-fx-border-color:" + ORANGE + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // ACTION BUTTON
    // =========================================================

    public static Button actionButton(
            String text,
            String background,
            Color foreground
    ) {

        Button button = new Button(text);

        button.setStyle(
                "-fx-background-color:" +
                background +
                ";" +
                "-fx-text-fill:" +
                colorString(foreground) +
                ";" +
                "-fx-background-radius:10;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    public static VBox statCard(
            String title,
            String value,
            String sub
    ) {

        VBox c = card();

        c.setPrefWidth(210);

        c.getChildren().addAll(

                label(
                        title,
                        10,
                        MUTED,
                        true
                ),

                label(
                        value,
                        28,
                        TEXT,
                        true
                ),

                label(
                        sub,
                        11,
                        MUTED,
                        false
                )
        );

        return c;
    }

    // =========================================================
    // SECTION TITLE
    // =========================================================

    public static VBox sectionTitle(
            String title,
            String sub
    ) {

        return new VBox(
                4,

                label(
                        title,
                        21,
                        TEXT,
                        true
                ),

                label(
                        sub,
                        12,
                        MUTED,
                        false
                )
        );
    }

    // =========================================================
    // IMAGE
    // =========================================================

    public static ImageView image(
            String path,
            double width,
            double height
    ) {

        InputStream input =
                PartnerDashboard.class
                        .getResourceAsStream(path);

        if (input == null) {
            return new ImageView();
        }

        Image image = new Image(input);

        ImageView view = new ImageView(image);

        view.setFitWidth(width);
        view.setFitHeight(height);

        view.setPreserveRatio(true);
        view.setSmooth(true);

        return view;
    }

    // =========================================================
    // INPUT STYLE
    // =========================================================

    public static String inputStyle() {

        return
                "-fx-background-color:" +
                CARD_2 +
                ";" +
                "-fx-text-fill:" +
                TEXT +
                ";" +
                "-fx-prompt-text-fill:" +
                MUTED +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-padding:10 13;";
    }

    private void styleInput(
            TextInputControl input
    ) {

        input.setStyle(
                inputStyle()
        );
    }

    // =========================================================
    // COLOR STRING
    // =========================================================

    private static String colorString(
            Color color
    ) {

        return color
                .toString()
                .replace(
                        "0x",
                        "#"
                );
    }

    // =========================================================
    // PADDING
    // =========================================================

    private static VBox padded(
            Node node,
            double top,
            double right,
            double bottom,
            double left
    ) {

        VBox box = new VBox(node);

        box.setPadding(
                new Insets(
                        top,
                        right,
                        bottom,
                        left
                )
        );

        return box;
    }

    // =========================================================
    // CLOSE TOP OVERLAY
    // =========================================================

    public void closeTopOverlay() {

        showHome();
    }
}