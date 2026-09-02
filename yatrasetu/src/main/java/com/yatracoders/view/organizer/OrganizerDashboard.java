package com.yatracoders.view.organizer;

import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.geometry.*;
import java.io.InputStream;

public class OrganizerDashboard {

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
        public static final String TEXT = "#ffffff";
        public static final String MUTED = "#A69E95";

        private Scene scene;
        private String currentPage = "Dashboard";
        private String currentSubtitle = "Manage your adventures, community and partnerships.";

        public String getCurrentPage() {
                return currentPage;
        }

        public String getCurrentSubtitle() {
                return currentSubtitle;
        }

        /**
         * Compatibility method for views that were originally displayed as
         * overlays. In the Scene-based navigation structure, closing an
         * overlay means returning to the organizer dashboard.
         */
        public void closeTopOverlay() {
                showHome();
        }

        private void setCurrentPage(String page, String subtitle) {
                this.currentPage = page;
                this.currentSubtitle = subtitle;
        }

        private void openScene(Scene nextScene) {
                scene = nextScene;

                if (OrganizerApp.homeStage != null) {
                        OrganizerApp.homeStage.setScene(scene);
                }
        }

        // private void openScene(
        // String page,
        // String subtitle,
        // Scene nextScene
        // ) {
        // currentPage = page;
        // currentSubtitle = subtitle;
        // scene = nextScene;

        // if (OrganizerApp.homeStage != null) {
        // OrganizerApp.homeStage.setScene(scene);
        // }
        // }

        private <T> T prepare(T view) {
                if (view instanceof OrganizerHomeView v)
                        v.setDashboard(this);
                if (view instanceof CreateTrekView v)
                        v.setDashboard(this);
                if (view instanceof MyTreksView v)
                        v.setDashboard(this);
                if (view instanceof OrganizerBookingsView v)
                        v.setDashboard(this);
                if (view instanceof OrganizerCommunityView v)
                        v.setDashboard(this);
                if (view instanceof BrandRequestsView v)
                        v.setDashboard(this);
                if (view instanceof OrganizerChatsView v)
                        v.setDashboard(this);
                if (view instanceof CustomTripRequestsView v)
                        v.setDashboard(this);
                if (view instanceof FreelancerProfileView v)
                        v.setDashboard(this);
                if (view instanceof MarketingBrandsView v)
                        v.setDashboard(this);
                if (view instanceof BrandProfileView v)
                        v.setDashboard(this);
                if (view instanceof BrandsPartnersView v)
                        v.setDashboard(this);
                if (view instanceof MarketingView v)
                        v.setDashboard(this);
                if (view instanceof SubscriptionView v)
                        v.setDashboard(this);
                if (view instanceof OrganizerAnalyticsView v)
                        v.setDashboard(this);
                if (view instanceof OrganizerSettingsView v)
                        v.setDashboard(this);
                if (view instanceof OrganizerSupportView v)
                        v.setDashboard(this);
                if (view instanceof OrganizerLogoutView v)
                        v.setDashboard(this);
                if (view instanceof OrganizerNotificationView v)
                        v.setDashboard(this);
                if (view instanceof OrganizerProfileView v)
                        v.setDashboard(this);
                if (view instanceof TripGroupsView v)
                        v.setDashboard(this);
                if (view instanceof TripGroupChatView v)
                        v.setDashboard(this);
                if (view instanceof TripOperationsView v)
                        v.setDashboard(this);
                if (view instanceof UserManagementView v)
                        v.setDashboard(this);
                if (view instanceof CustomTripChatView v)
                        v.setDashboard(this);
                if (view instanceof FreelancerPartnersView v)
                        v.setDashboard(this);
                if (view instanceof BrandDiscoveryView v)
                        v.setDashboard(this);
                if (view instanceof QuoteManagementView v)
                        v.setDashboard(this);
                return view;
        }

        public void showHome() {

                setCurrentPage(
                                "Dashboard",
                                "Manage your adventures, community and partnerships.");

                OrganizerHomeView view = prepare(new OrganizerHomeView());

                openScene(
                                view.getOrganizerHomeViewScene(() -> showHome()));
        }

        public void showCreateTrek() {

                setCurrentPage(
                                "Create New Trek",
                                "Create, upload images and publish your next adventure.");

                CreateTrekView view = prepare(new CreateTrekView());

                openScene(
                                view.getCreateTrekViewScene(() -> showHome()));
        }

        public void showMyTreks() {

                setCurrentPage(
                                "My Treks",
                                "Manage published and upcoming adventures.");

                MyTreksView view = prepare(new MyTreksView());

                openScene(
                                view.getMyTreksViewScene(() -> showHome()));
        }

        public void showBookings() {

                setCurrentPage(
                                "Bookings",
                                "Manage confirmed travelers and payments.");

                OrganizerBookingsView view = prepare(new OrganizerBookingsView());

                openScene(
                                view.getOrganizerBookingsViewScene(() -> showHome()));
        }

        public void showCommunity() {

                setCurrentPage(
                                "Community",
                                "Your community is created and managed by you.");

                OrganizerCommunityView view = prepare(new OrganizerCommunityView());

                openScene(
                                view.getOrganizerCommunityViewScene(() -> showHome()));
        }

        public void showRequests() {

                setCurrentPage(
                                "Brand Requests",
                                "Review sponsorship and collaboration requests from brands.");

                BrandRequestsView view = prepare(new BrandRequestsView());

                openScene(
                                view.getBrandRequestsViewScene(() -> showHome()));
        }

        public void showCustomNegotiations() {

                setCurrentPage(
                                "Chats",
                                "Private traveler conversations and custom trip negotiations.");

                OrganizerChatsView view = prepare(new OrganizerChatsView());

                openScene(
                                view.getOrganizerChatsViewScene(() -> showHome()));
        }

        public void showCustomRequests() {

                setCurrentPage(
                                "Custom Requests",
                                "Review requests and start private negotiations.");

                CustomTripRequestsView view = prepare(new CustomTripRequestsView());

                openScene(
                                view.getCustomTripRequestsViewScene(() -> showHome()));
        }

        public void showFreelancerProfile() {

                setCurrentPage(
                                "Freelancer Profile",
                                "View freelancer profile, portfolio and professional details.");

                FreelancerProfileView view = prepare(new FreelancerProfileView());

                openScene(
                                view.getFreelancerProfileViewScene(() -> showHome()));
        }

        public void showPrivateChats() {
                showCustomNegotiations();
        }

        public void showChats() {
                showCustomNegotiations();
        }

        public void showTripGroups() {

                setCurrentPage(
                                "Trip Groups",
                                "Manage groups created after confirmed bookings.");

                TripGroupsView view = prepare(new TripGroupsView());

                openScene(
                                view.getTripGroupsViewScene(() -> showHome()));
        }

        public void showTripOperations() {

                setCurrentPage(
                                "Trip Operations",
                                "Manage active trips, explorers and custom trip requests.");

                TripOperationsView view = prepare(new TripOperationsView());

                openScene(
                                view.getTripOperationsViewScene(() -> showHome()));
        }

        public void showTripOperationsView() {
                showTripOperations();
        }

        public void showMarketingBrands() {

                setCurrentPage(
                                "Marketing & Brands",
                                "Create campaigns, discover brands and manage marketing partnerships.");

                MarketingBrandsView view = prepare(new MarketingBrandsView());

                view.setInitialSection("marketing");

                openScene(
                                view.getMarketingBrandsViewScene(() -> showHome()));
        }

        public void showBrandProfile(String brandName) {

                setCurrentPage(
                                "Brand Profile",
                                "View brand products, campaigns and partnership details.");

                BrandProfileView view = prepare(new BrandProfileView());

                view.setBrandName(brandName);

                openScene(
                                view.getBrandProfileViewScene(() -> showBrandsPartners()));
        }

        public void showBrandsPartners() {

                setCurrentPage(
                                "Marketing & Brands",
                                "Discover brands and manage marketing partnerships.");

                MarketingBrandsView view = prepare(new MarketingBrandsView());

                view.setInitialSection("brands");

                openScene(
                                view.getMarketingBrandsViewScene(() -> showHome()));
        }

        public void showUserManagement() {

                setCurrentPage(
                                "Trip Operations",
                                "Manage explorers and custom trip requests.");

                UserManagementView view = prepare(new UserManagementView());

                openScene(
                                view.getUserManagementViewScene(() -> showTripOperations()));
        }

        public void showCustomTripChat(
                        String traveler,
                        String destination,
                        String group,
                        String budget,
                        String status) {

                setCurrentPage(
                                "Chats",
                                "Private custom trip negotiation with " + traveler + ".");

                OrganizerChatsView view = prepare(new OrganizerChatsView());

                view.setChatContext(
                                traveler,
                                destination,
                                group,
                                budget,
                                status);

                openScene(
                                view.getOrganizerChatsViewScene(() -> showCustomRequests()));
        }

        public void showBrands() {
                showBrandsPartners();
        }

        public void showPartners() {
                showMarketingBrands();
        }

        public void showSubscription() {

                setCurrentPage(
                                "Subscription",
                                "Manage your Organizer subscription.");

                SubscriptionView view = prepare(new SubscriptionView());

                openScene(
                                view.getSubscriptionViewScene(() -> showHome()));
        }

        public void showAnalytics() {

                setCurrentPage(
                                "Analytics",
                                "Track your organizer business performance.");

                OrganizerAnalyticsView view = prepare(new OrganizerAnalyticsView());

                openScene(
                                view.getOrganizerAnalyticsViewScene(() -> showHome()));
        }

        public void showSettings() {

                setCurrentPage(
                                "Settings",
                                "Manage your organizer account, preferences and workspace settings.");

                OrganizerSettingsView view = prepare(new OrganizerSettingsView());

                openScene(
                                view.getOrganizerSettingsViewScene(() -> showHome()));
        }

        public void showSupport() {

                setCurrentPage(
                                "Support",
                                "Get help, contact YatraSetu support and find useful resources.");

                OrganizerSupportView view = prepare(new OrganizerSupportView());

                openScene(
                                view.getOrganizerSupportViewScene(() -> showHome()));
        }

        public void showLogout() {

                setCurrentPage(
                                "Logout",
                                "Sign out from your organizer account.");

                OrganizerLogoutView view = prepare(new OrganizerLogoutView());

                openScene(
                                view.getOrganizerLogoutViewScene(() -> showHome()));
        }

        public void showNotificationView() {

                setCurrentPage(
                                "Notifications",
                                "Recent organizer updates.");

                OrganizerNotificationView view = prepare(new OrganizerNotificationView());

                openScene(
                                view.getOrganizerNotificationViewScene(() -> showHome()));
        }

        public void showProfileView() {

                setCurrentPage(
                                "Organizer Profile",
                                "View and manage your organizer account information.");

                OrganizerProfileView view = prepare(new OrganizerProfileView());

                openScene(
                                view.getOrganizerProfileViewScene(() -> showHome()));
        }

        public Scene getOrganizerDashboardScene() {
                showHome();
                return scene;
        }

        public static Label label(
                        String text,
                        double size,
                        String color,
                        boolean bold) {

                Label label = new Label(text);

                label.setStyle(
                                "-fx-text-fill:" +
                                                color +
                                                ";" +
                                                "-fx-font-size:" +
                                                size +
                                                "px;" +
                                                (bold
                                                                ? "-fx-font-weight:bold;"
                                                                : ""));

                label.setWrapText(
                                true);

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
                                                36));

                return root;
        }

        // =========================================================
        // CARD
        // =========================================================

        public static VBox card() {

                VBox box = new VBox(14);

                box.setPadding(
                                new Insets(18));

                box.setStyle(
                                "-fx-background-color:" +
                                                CARD +
                                                ";" +
                                                "-fx-background-radius:18;" +
                                                "-fx-border-color:" +
                                                BORDER +
                                                ";" +
                                                "-fx-border-radius:18;");

                return box;
        }

        // =========================================================
        // PRIMARY BUTTON
        // =========================================================

        public static Button primaryButton(
                        String text) {

                Button button = actionButton(
                                text,
                                ORANGE,
                                Color.WHITE);

                addOrangeHover(
                                button);

                return button;
        }

        // =========================================================
        // OUTLINE BUTTON
        // =========================================================

        public static Button outlineButton(
                        String text) {

                Button button = new Button(text);

                button.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-text-fill:" + ORANGE + ";" +
                                                "-fx-border-color:" + ORANGE + ";" +
                                                "-fx-border-radius:9;" +
                                                "-fx-background-radius:9;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-cursor:hand;");

                addOrangeHover(
                                button);

                return button;
        }

        // =========================================================
        // ACTION BUTTON
        // =========================================================

        public static Button actionButton(
                        String text,
                        String background,
                        Color foreground) {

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
                                                "-fx-cursor:hand;");

                return button;
        }

        // =========================================================
        // ORANGE HOVER
        // =========================================================

        private static void addOrangeHover(
                        Button button) {

                String normal = "-fx-background-color:transparent;" +
                                "-fx-text-fill:" + ORANGE + ";" +
                                "-fx-border-color:" + ORANGE + ";" +
                                "-fx-border-radius:9;" +
                                "-fx-background-radius:9;" +
                                "-fx-font-weight:bold;" +
                                "-fx-cursor:hand;";

                String hover = "-fx-background-color:" + ORANGE + ";" +
                                "-fx-text-fill:#FFFFFF;" +
                                "-fx-border-color:" + ORANGE_LIGHT + ";" +
                                "-fx-border-radius:9;" +
                                "-fx-background-radius:9;" +
                                "-fx-font-weight:bold;" +
                                "-fx-cursor:hand;";

                button.setStyle(
                                normal);

                button.setOnMouseEntered(
                                e -> button.setStyle(
                                                hover));

                button.setOnMouseExited(
                                e -> button.setStyle(
                                                normal));

                button.setOnMousePressed(
                                e -> button.setStyle(
                                                hover));

                button.setOnMouseReleased(
                                e -> {

                                        if (button.isHover()) {

                                                button.setStyle(
                                                                hover);

                                        } else {

                                                button.setStyle(
                                                                normal);
                                        }
                                });
        }

        // =========================================================
        // STAT CARD
        // =========================================================

        public static VBox statCard(
                        String title,
                        String value,
                        String sub) {

                VBox c = card();

                c.setPrefWidth(
                                210);

                c.getChildren().addAll(

                                label(
                                                title,
                                                10,
                                                MUTED,
                                                true),

                                label(
                                                value,
                                                28,
                                                TEXT,
                                                true),

                                label(
                                                sub,
                                                11,
                                                MUTED,
                                                false));

                return c;
        }

        // =========================================================
        // SECTION TITLE
        // =========================================================

        public static VBox sectionTitle(
                        String title,
                        String sub) {

                return new VBox(
                                4,

                                label(
                                                title,
                                                21,
                                                TEXT,
                                                true),

                                label(
                                                sub,
                                                12,
                                                MUTED,
                                                false));
        }

        // =========================================================
        // IMAGE
        // =========================================================

        public static ImageView image(
                        String path,
                        double width,
                        double height) {

                InputStream input = OrganizerDashboard.class
                                .getResourceAsStream(path);

                if (input == null) {

                        return new ImageView();
                }

                Image image = new Image(input);

                ImageView view = new ImageView(image);

                view.setFitWidth(
                                width);

                view.setFitHeight(
                                height);

                view.setPreserveRatio(
                                true);

                view.setSmooth(
                                true);

                return view;
        }

        // =========================================================
        // TRIP IMAGE
        // =========================================================

        public static StackPane tripImage(
                        String path,
                        double width,
                        double height) {

                StackPane wrapper = new StackPane();

                wrapper.setPrefSize(
                                width,
                                height);

                InputStream input = OrganizerDashboard.class
                                .getResourceAsStream(path);

                if (input == null) {

                        wrapper.getChildren().add(
                                        label(
                                                        "IMAGE NOT FOUND",
                                                        11,
                                                        MUTED,
                                                        true));

                        wrapper.setStyle(
                                        "-fx-background-color:#172B21;" +
                                                        "-fx-background-radius:14;");

                        return wrapper;
                }

                ImageView view = new ImageView(
                                new Image(input));

                view.setFitWidth(
                                width);

                view.setFitHeight(
                                height);

                view.setPreserveRatio(
                                false);

                wrapper.getChildren().add(
                                view);

                return wrapper;
        }

        // =========================================================
        // INPUT STYLE
        // =========================================================

        public static ScrollPane verticalScroll(Node content) {
                ScrollPane scrollPane = new ScrollPane(content);

                scrollPane.setFitToWidth(true);
                scrollPane.setFitToHeight(false);
                scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
                scrollPane.setPannable(true);
                scrollPane.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-background:transparent;" +
                                                "-fx-border-color:transparent;");

                return scrollPane;
        }

        public static String inputStyle() {

                return "-fx-background-color:" +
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

        // =========================================================
        // STYLE INPUT
        // =========================================================

        public static void styleInput(
                        TextInputControl input) {

                input.setStyle(
                                inputStyle());
        }

        // =========================================================
        // COLOR STRING
        // =========================================================

        private static String colorString(
                        Color color) {

                return color
                                .toString()
                                .replace(
                                                "0x",
                                                "#");
        }

        // =========================================================
        // SIMPLE ALERT
        // =========================================================

        public static void showSimpleAlert(
                        String title,
                        String message) {

                Alert alert = new Alert(
                                Alert.AlertType.INFORMATION);

                alert.setTitle(
                                title);

                alert.setHeaderText(
                                null);

                alert.setContentText(
                                message);

                alert.showAndWait();
        }
}
