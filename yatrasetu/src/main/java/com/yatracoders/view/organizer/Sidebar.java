package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class Sidebar {

    public static class SceneHolder {

        private final OrganizerDashboard dashboard;

        public SceneHolder(OrganizerDashboard dashboard) {
            this.dashboard = dashboard;
        }

        public void navigate(String page) {
            switch (page) {
                case "Dashboard" -> dashboard.showHome();
                case "My Treks" -> dashboard.showMyTreks();
                case "Bookings" -> dashboard.showBookings();
                case "Community" -> dashboard.showCommunity();
                case "Trip Operations" -> dashboard.showTripOperations();
                case "Chats" -> dashboard.showChats();
                case "Marketing & Brands" -> dashboard.showMarketingBrands();
                case "Subscription" -> dashboard.showSubscription();
                case "Analytics" -> dashboard.showAnalytics();
                case "Settings" -> dashboard.showSettings();
                case "Support" -> dashboard.showSupport();
                case "Logout" -> dashboard.showLogout();
                default -> dashboard.showHome();
            }
        }

        public OrganizerDashboard getDashboard() {
            return dashboard;
        }
    }

    public static VBox createSidebar(
            SceneHolder sceneHolder,
            String activePage
    ) {
        VBox sidebar = new VBox(6);

        sidebar.setPrefWidth(245);
        sidebar.setMinWidth(245);
        sidebar.setMaxWidth(245);
        sidebar.setPadding(new Insets(12, 14, 18, 14));
        sidebar.setFillWidth(true);

        sidebar.setStyle(
                "-fx-background-color:" + OrganizerDashboard.SIDEBAR + ";" +
                "-fx-border-color:" + OrganizerDashboard.BORDER + ";" +
                "-fx-border-width:0 1 0 0;"
        );

        // =========================================================
        // YATRASETU LOGO
        // =========================================================
        VBox logoBox = new VBox();
        logoBox.setAlignment(Pos.CENTER);
        logoBox.setPadding(new Insets(4, 2, 14, 2));

        // InputStream logoStream = getClass().getResourceAsStream(
        //         "assets\\images\\yatrasetu_logo.png"
        // );
        Image logoStream = new Image("assets\\images\\yatrasetu_logo.png");

        if (logoStream != null) {
            ImageView logo = new ImageView(logoStream);
            logo.setPreserveRatio(true);
            logo.setFitWidth(205);
            logo.setFitHeight(105);
            logoBox.getChildren().add(logo);
        }

        sidebar.getChildren().add(logoBox);

        Region separator = new Region();
        separator.setMinHeight(1);
        separator.setPrefHeight(1);
        separator.setMaxHeight(1);
        separator.setStyle("-fx-background-color:" + OrganizerDashboard.BORDER + ";");
        sidebar.getChildren().add(separator);

        // =========================================================
        // MAIN NAVIGATION
        // =========================================================
        VBox navigation = new VBox(5);
        navigation.setFillWidth(true);

        addNav(navigation, sceneHolder, "Dashboard", "▦", activePage);
        addNav(navigation, sceneHolder, "My Treks", "▣", activePage);
        addNav(navigation, sceneHolder, "Bookings", "◈", activePage);
        addNav(navigation, sceneHolder, "Community", "♧", activePage);
        addNav(navigation, sceneHolder, "Trip Operations", "◫", activePage);
        addNav(navigation, sceneHolder, "Chats", "◉", activePage);
        addNav(navigation, sceneHolder, "Marketing & Brands", "✦", activePage);
        addNav(navigation, sceneHolder, "Subscription", "◇", activePage);
        addNav(navigation, sceneHolder, "Analytics", "◒", activePage);
        addNav(navigation, sceneHolder, "Settings", "⚙", activePage);
        addNav(navigation, sceneHolder, "Support", "?", activePage);

        VBox.setVgrow(navigation, Priority.ALWAYS);
        sidebar.getChildren().add(navigation);

        // Logout remains visually separated from the main navigation.
        Region bottomSpacer = new Region();
        VBox.setVgrow(bottomSpacer, Priority.ALWAYS);
        sidebar.getChildren().add(bottomSpacer);

        addNav(sidebar, sceneHolder, "Logout", "↪", activePage);

        return sidebar;
    }

    private static void addNav(
            VBox sidebar,
            SceneHolder holder,
            String text,
            String icon,
            String activePage
    ) {
        Button button = new Button();
        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(44);
        button.setMinHeight(44);
        button.setCursor(Cursor.HAND);

        HBox row = new HBox(12);
        row.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = OrganizerDashboard.label(
                icon,
                16,
                OrganizerDashboard.MUTED,
                true
        );
        iconLabel.setMinWidth(26);
        iconLabel.setAlignment(Pos.CENTER);

        Label textLabel = OrganizerDashboard.label(
                text,
                13,
                OrganizerDashboard.TEXT,
                true
        );

        Region activeDot = new Region();
        activeDot.setMinSize(5, 5);
        activeDot.setPrefSize(5, 5);
        activeDot.setMaxSize(5, 5);
        activeDot.setStyle("-fx-background-color:" + OrganizerDashboard.ORANGE + ";-fx-background-radius:3;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        row.getChildren().addAll(iconLabel, textLabel, spacer, activeDot);
        button.setGraphic(row);

        boolean active = isActive(text, activePage);
        applyStyle(button, iconLabel, textLabel, active, activeDot);

        button.setOnAction(e -> {
            // Immediately show the selected state before the new Scene is built.
            applyStyle(button, iconLabel, textLabel, true, activeDot);
            holder.navigate(text);
        });

        button.setOnMouseEntered(e -> {
            if (!isActive(text, holder.getDashboard().getCurrentPage())) {
                button.setStyle(
                        "-fx-background-color:" + OrganizerDashboard.CARD_2 + ";" +
                        "-fx-background-radius:10;" +
                        "-fx-border-color:transparent;"
                );
            }
        });

        button.setOnMouseExited(e -> {
            boolean currentActive = isActive(
                    text,
                    holder.getDashboard().getCurrentPage()
            );
            applyStyle(button, iconLabel, textLabel, currentActive, activeDot);
        });

        sidebar.getChildren().add(button);
    }

    private static boolean isActive(String navText, String page) {
        if (page == null || page.isBlank()) {
            return "Dashboard".equals(navText);
        }

        if (navText.equals(page)) {
            return true;
        }

        return switch (page) {
            case "Create New Trek", "My Trek Details", "Edit Trek" ->
                    "My Treks".equals(navText);
            case "Brand Requests", "Brand Profile", "Brands & Partners", "Brand Discovery",
                 "Freelancer Profile", "Freelancer Partners", "Marketing", "Marketing Tools" ->
                    "Marketing & Brands".equals(navText);
            case "Trip Groups", "Trip Group Chat", "Custom Requests", "Custom Trip Chat",
                 "User Management" -> "Trip Operations".equals(navText);
            case "Notification", "Profile" -> "Dashboard".equals(navText);
            default -> false;
        };
    }

    private static void applyStyle(
            Button button,
            Label iconLabel,
            Label textLabel,
            boolean active,
            Region activeDot
    ) {
        activeDot.setOpacity(active ? 1.0 : 0.0);

        if (active) {
            button.setStyle(
                    "-fx-background-color:" + OrganizerDashboard.ORANGE + ";" +
                    "-fx-background-radius:10;" +
                    "-fx-border-color:" + OrganizerDashboard.ORANGE_LIGHT + ";" +
                    "-fx-border-width:0 4 0 0;" +
                    "-fx-border-radius:10;" +
                    "-fx-padding:0 12 0 10;"
            );
            iconLabel.setTextFill(Color.WHITE);
            textLabel.setTextFill(Color.WHITE);
        } else {
            button.setStyle(
                    "-fx-background-color:transparent;" +
                    "-fx-background-radius:10;" +
                    "-fx-border-color:transparent;" +
                    "-fx-padding:0 12 0 10;"
            );
            iconLabel.setTextFill(Color.web(OrganizerDashboard.MUTED));
            textLabel.setTextFill(Color.web(OrganizerDashboard.TEXT));
        }
    }
}
