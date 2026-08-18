package com.yatracoders.view.admin;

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
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

public class AdminDashboard extends BorderPane {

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
    public static final String RED = "#FF5C5C";

    private final StackPane content = new StackPane();
    private final Label title = new Label();
    private final Label subtitle = new Label();
    private final Map<String, Button> navButtons = new LinkedHashMap<>();

    public AdminDashboard() {
        setStyle("-fx-background-color:" + BG + ";");
        setLeft(createSidebar());
        setCenter(createWorkspace());
        showHome();
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(5);
        sidebar.setPrefWidth(275);
        sidebar.setMinWidth(275);
        sidebar.setMaxWidth(275);
        sidebar.setPadding(new Insets(26, 18, 20, 18));
        sidebar.setStyle(
                "-fx-background-color:" + SIDEBAR + ";" +
                "-fx-border-color:#18251F;" +
                "-fx-border-width:0 1 0 0;"
        );

        StackPane logoBox = new StackPane();
        logoBox.setPrefHeight(72);
        ImageView logo = image("/assets/images/logo-yt.png", 170, 58);
        logoBox.getChildren().add(logo);
        sidebar.getChildren().add(logoBox);

        Button quick = actionButton("+   Review Pending Items", ORANGE, Color.WHITE);
        quick.setPrefHeight(52);
        quick.setOnAction(e -> showRequests());
        sidebar.getChildren().add(padded(quick, 8, 10, 22, 10));

        Label section = label("ADMIN", 10, "#66736C", true);
        section.setPadding(new Insets(10, 0, 6, 12));
        sidebar.getChildren().add(section);

        addNav(sidebar, "Dashboard", "▦");
        addNav(sidebar, "Users", "●");
        addNav(sidebar, "Organizers", "♟");
        addNav(sidebar, "Partners", "◆");
        addNav(sidebar, "Brands", "◈");
        addNav(sidebar, "Sponsorships", "★");
        addNav(sidebar, "Subscriptions", "◫");
        addNav(sidebar, "Community & Chat", "◉");
        addNav(sidebar, "Campaigns", "◍");
        addNav(sidebar, "Requests", "✦");
        addNav(sidebar, "Reports", "▤");
        addNav(sidebar, "Reviews", "★");
        addNav(sidebar, "Messages", "◉");
        addNav(sidebar, "Payments", "₹");
        addNav(sidebar, "Analytics", "▥");
        addNav(sidebar, "Notifications", "◔");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        sidebar.getChildren().add(spacer);

        addNav(sidebar, "Settings", "⚙");
        addNav(sidebar, "Support", "?");
        addNav(sidebar, "Logout", "↪");

        sidebar.getChildren().add(label("YatraSetu • Admin Workspace", 10, "#66736C", false));
        return sidebar;
    }

    private void addNav(VBox sidebar, String text, String icon) {
        Button button = navButton(icon, text);
        navButtons.put(text, button);
        sidebar.getChildren().add(button);
    }

    private Button navButton(String icon, String text) {
        Button button = new Button();
        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(44);
        button.setCursor(Cursor.HAND);

        HBox row = new HBox(15);
        row.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = label(icon, 18, MUTED, true);
        iconLabel.setMinWidth(28);
        iconLabel.setAlignment(Pos.CENTER);

        Label textLabel = label(text, 13, TEXT, true);
        row.getChildren().addAll(iconLabel, textLabel);

        button.setGraphic(row);
        button.setOnAction(e -> navigate(text));
        applyNavStyle(button, false);
        return button;
    }

    private Node createWorkspace() {
        BorderPane workspace = new BorderPane();
        workspace.setStyle("-fx-background-color:" + BG + ";");
        workspace.setTop(createTopBar());

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );
        workspace.setCenter(scroll);
        return workspace;
    }

    private HBox createTopBar() {
        HBox top = new HBox(18);
        top.setAlignment(Pos.CENTER_LEFT);
        top.setPadding(new Insets(24, 32, 18, 36));
        top.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-border-color:#17241F;" +
                "-fx-border-width:0 0 1 0;"
        );

        VBox heading = new VBox(4);
        title.setStyle("-fx-text-fill:" + TEXT + ";-fx-font-size:22px;-fx-font-weight:bold;");
        subtitle.setStyle("-fx-text-fill:" + MUTED + ";-fx-font-size:13px;");
        heading.getChildren().addAll(title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        TextField search = new TextField();
        search.setPromptText("Search users, brands, campaigns...");
        search.setPrefWidth(310);
        search.setPrefHeight(44);
        styleInput(search);

        Button notification = actionButton("◔", CARD_2, Color.web(TEXT));
        notification.setPrefSize(44, 44);
        notification.setOnAction(e -> showNotifications());

        Label avatar = label("A", 14, WHITE, true);
        StackPane avatarBox = new StackPane();
        avatarBox.setPrefSize(42, 42);
        avatarBox.setStyle("-fx-background-color:" + ORANGE + ";-fx-background-radius:50%;");
        avatarBox.getChildren().add(avatar);

        VBox user = new VBox(
                1,
                label("Administrator", 12, TEXT, true),
                label("Platform Admin", 10, MUTED, false)
        );

        HBox profile = new HBox(9, avatarBox, user);
        profile.setAlignment(Pos.CENTER_LEFT);
        profile.setCursor(Cursor.HAND);
        profile.setOnMouseClicked(e -> showSettings());

        top.getChildren().addAll(heading, spacer, search, notification, profile);
        return top;
    }

    private void navigate(String page) {
        switch (page) {
            case "Dashboard" -> showHome();
            case "Users" -> showUsers();
            case "Organizers" -> showOrganizers();
            case "Partners" -> showPartners();
            case "Brands" -> showBrands();
            case "Sponsorships" -> showSponsorships();
            case "Subscriptions" -> showSubscriptions();
            case "Community & Chat" -> showCommunityChat();
            case "Campaigns" -> showCampaigns();
            case "Requests" -> showRequests();
            case "Reports" -> showReports();
            case "Reviews" -> showReviews();
            case "Messages" -> showMessages();
            case "Payments" -> showPayments();
            case "Analytics" -> showAnalytics();
            case "Notifications" -> showNotifications();
            case "Settings" -> showSettings();
            case "Support" -> showSupport();
            case "Logout" -> showLogout();
            default -> showHome();
        }
    }

    public void showHome() {
        setPage("Dashboard", "Monitor YatraSetu users, activity, approvals and platform performance.", new AdminHomeView(this));
    }

    public void showUsers() {
        setPage("Users", "Manage registered users, roles, account status and platform access.", new AdminUsersView(this));
    }

    public void showOrganizers() {
        setPage("Organizers", "Review organizer profiles, verification and activity.", new AdminOrganizersView(this));
    }

    public void showPartners() {
        setPage("Partners", "Manage partner profiles, services and verification.", new AdminPartnersView(this));
    }

    public void showBrands() {
        setPage("Brands", "Manage brand profiles, products and business verification.", new AdminBrandsView(this));
    }

    public void showSponsorships() {
        setPage("Sponsorships", "Monitor sponsorship opportunities and organizer-brand-partner collaborations.", new AdminSponsorshipsView(this));
    }

    public void showSubscriptions() {
        setPage("Subscriptions", "Manage Partner and Brand subscription plans, memberships, renewals and billing controls.", new AdminSubscriptionsView(this));
    }

    public void showCommunityChat() {
        setPage("Community & Chat", "Control traveler community and moderate all platform chat activity.", new AdminCommunityControlView(this));
    }

    public void showCampaigns() {
        setPage("Campaigns", "Monitor active, upcoming and completed campaigns.", new AdminCampaignsView(this));
    }

    public void showRequests() {
        setPage("Requests", "Review pending approvals, service requests and collaboration requests.", new AdminRequestsView(this));
    }

    public void showReports() {
        setPage("Reports", "Review complaints, abuse reports and platform issues.", new AdminReportsView(this));
    }

    public void showReviews() {
        setPage("Reviews", "Monitor ratings, feedback and reported reviews.", new AdminReviewsView(this));
    }

    public void showMessages() {
        setPage("Messages", "Manage support conversations and platform communications.", new AdminMessagesView(this));
    }

    public void showPayments() {
        setPage("Payments", "Monitor transactions, payouts, refunds and payment activity.", new AdminPaymentsView(this));
    }

    public void showAnalytics() {
        setPage("Analytics", "Track platform growth, engagement, campaigns and revenue.", new AdminAnalyticsView(this));
    }

    public void showNotifications() {
        setPage("Notifications", "Manage system alerts and admin announcements.", new AdminNotificationView(this));
    }

    public void showSettings() {
        setPage("Settings", "Manage administrator profile, security and platform settings.", new AdminSettingsView(this));
    }

    public void showSupport() {
        setPage("Support", "Manage support tickets, FAQs and user assistance.", new AdminSupportView(this));
    }

    public void showLogout() {
        setPage("Logout", "Sign out from the YatraSetu administration workspace.", new AdminLogoutView(this));
    }

    private void setPage(String page, String sub, Node view) {
        title.setText(page);
        subtitle.setText(sub);

        for (Map.Entry<String, Button> entry : navButtons.entrySet()) {
            applyNavStyle(entry.getValue(), entry.getKey().equals(page));
        }
        content.getChildren().setAll(view);
    }

    private void applyNavStyle(Button button, boolean active) {
        if (active) {
            button.setStyle(
                    "-fx-background-color:" + ORANGE + ";" +
                    "-fx-background-radius:10;" +
                    "-fx-border-color:" + ORANGE_LIGHT + ";" +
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

    public static Label label(String text, double size, String color, boolean bold) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-text-fill:" + color + ";" +
                "-fx-font-size:" + size + "px;" +
                (bold ? "-fx-font-weight:bold;" : "")
        );
        label.setWrapText(true);
        return label;
    }

    public static VBox page() {
        VBox root = new VBox(18);
        root.setPadding(new Insets(24, 32, 80, 36));
        return root;
    }

    public static VBox card() {
        VBox box = new VBox(14);
        box.setPadding(new Insets(18));
        box.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:18;"
        );
        return box;
    }

    public static Button primaryButton(String text) {
        return actionButton(text, ORANGE, Color.WHITE);
    }

    public static Button outlineButton(String text) {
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

    public static Button actionButton(String text, String background, Color foreground) {
        Button button = new Button(text);
        button.setStyle(
                "-fx-background-color:" + background + ";" +
                "-fx-text-fill:" + colorString(foreground) + ";" +
                "-fx-background-radius:10;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );
        return button;
    }

    public static VBox statCard(String title, String value, String sub) {
        VBox c = card();
        c.setPrefWidth(210);
        c.getChildren().addAll(
                label(title, 10, MUTED, true),
                label(value, 28, TEXT, true),
                label(sub, 11, MUTED, false)
        );
        return c;
    }

    public static VBox sectionTitle(String title, String sub) {
        return new VBox(
                4,
                label(title, 21, TEXT, true),
                label(sub, 12, MUTED, false)
        );
    }

    public static ImageView image(String path, double width, double height) {
        InputStream input = AdminDashboard.class.getResourceAsStream(path);
        if (input == null) return new ImageView();

        Image image = new Image(input);
        ImageView view = new ImageView(image);
        view.setFitWidth(width);
        view.setFitHeight(height);
        view.setPreserveRatio(true);
        view.setSmooth(true);
        return view;
    }

    public static String inputStyle() {
        return
                "-fx-background-color:" + CARD_2 + ";" +
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-prompt-text-fill:" + MUTED + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-padding:10 13;";
    }

    public static void styleInput(TextInputControl input) {
        input.setStyle(inputStyle());
    }

    private static String colorString(Color color) {
        return color.toString().replace("0x", "#");
    }

    private static VBox padded(Node node, double top, double right, double bottom, double left) {
        VBox box = new VBox(node);
        box.setPadding(new Insets(top, right, bottom, left));
        return box;
    }
}
