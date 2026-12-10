package com.yatracoders.view.common;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class Sidebar {

        public static final String BG = "#071B14";
        public static final String SIDEBAR = "#071B14";
        public static final String CARD = "#0B241B";
        public static final String CARD_2 = "#0E2B21";
        public static final String BORDER = "#164B38";

        public static final String ORANGE = "#FF841D";
        public static final String ORANGE_LIGHT = "#FF9A43";

        public static final String WHITE = "#F5F4EE";
        public static final String TEXT = "#D7D4C9";
        public static final String MUTED = "#8A9A92";

        public static final String GREEN_BRIGHT = "#39E86A";
        public static final String BLUE = "#4AA3FF";
        public static final String GREEN = "#1F8F62";

        public static class SceneHolder {

                private Consumer<String> navigator;

                public void setNavigator(Consumer<String> navigator) {
                        this.navigator = navigator;
                }

                public void navigate(String page) {
                        if (navigator != null) {
                                navigator.accept(page);
                        }
                }
        }

        public VBox createSidebar(
                        SceneHolder sceneHolder,
                        String role,
                        String activePage) {

                VBox sidebar = new VBox(8);

                sidebar.setPrefWidth(245);
                sidebar.setMinWidth(245);
                sidebar.setMaxWidth(245);

                sidebar.setPadding(new Insets(24, 16, 16, 16));

                sidebar.setStyle(
                                "-fx-background-color:" + SIDEBAR + ";" +
                                                "-fx-border-color:" + BORDER + ";" +
                                                "-fx-border-width:0 1 0 0;");

                // =========================================================
                // LOGO
                // =========================================================

                ImageView logo = new ImageView();

                try {
                        Image image = new Image(
                                        getClass().getResourceAsStream(
                                                        "/assets/images/logo-yt.png"));

                        logo.setImage(image);
                        logo.setFitWidth(200);
                        logo.setFitHeight(180);
                        logo.setPreserveRatio(true);

                } catch (Exception ignored) {
                }

                VBox brand = new VBox(2, logo);
                brand.setPadding(new Insets(0, 0, 12, 10));

                // =========================================================
                // ACTIVE ACCOUNT CARD
                // Only "Active account" is displayed.
                // No Traveler, Organizer, Brand, Partner or Admin name.
                // =========================================================

                // =========================================================
                // ACTIVE ACCOUNT CARD
                // Role name remains inside the Active account box
                // =========================================================

                VBox account = new VBox(4);

                account.setPadding(new Insets(14));

                account.setStyle(
                                "-fx-background-color:" + CARD + ";" +
                                                "-fx-background-radius:16;" +
                                                "-fx-border-color:" + BORDER + ";" +
                                                "-fx-border-radius:16;");

                Label name = new Label(role);

                name.setStyle(
                                "-fx-text-fill:" + WHITE + ";" +
                                                "-fx-font-size:14px;" +
                                                "-fx-font-weight:bold;");

                Label status = new Label("● Active account");

                status.setStyle(
                                "-fx-text-fill:" + GREEN_BRIGHT + ";" +
                                                "-fx-font-size:11px;");

                account.getChildren().addAll(name, status);
                // =========================================================
                // NAVIGATION
                // Role-wise headings are removed.
                // =========================================================

                VBox navigation = new VBox(8);

                String[][] links = linksFor(role);

                String normalizedActivePage = activePage == null ? "" : activePage.trim();

                if ("Products".equalsIgnoreCase(normalizedActivePage)) {
                        normalizedActivePage = "Products";
                }

                for (String[] item : links) {

                        navigation.getChildren().add(
                                        navButton(
                                                        item[1],
                                                        item[2],
                                                        normalizedActivePage.equalsIgnoreCase(item[2]),
                                                        sceneHolder));
                }

                // =========================================================
                // NAVIGATION SCROLL
                // =========================================================

                ScrollPane navigationScroll = new ScrollPane(navigation);

                navigationScroll.setFitToWidth(true);
                navigationScroll.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);
                navigationScroll.setVbarPolicy(
                                ScrollPane.ScrollBarPolicy.AS_NEEDED);
                navigationScroll.setPannable(true);

                navigationScroll.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-background:transparent;" +
                                                "-fx-border-color:transparent;");

                VBox.setVgrow(navigationScroll, Priority.ALWAYS);

                // =========================================================
                // SIDEBAR ORDER
                // Logo -> Active account -> Navigation
                // =========================================================

                sidebar.getChildren().addAll(
                                brand,
                                account,
                                navigationScroll);

                return sidebar;
        }

        // =============================================================
        // LOGIN-WISE NAVIGATION ITEMS
        // Role names are used internally only for selecting menus.
        // They are not displayed in the sidebar.
        // =============================================================

        private String[][] linksFor(String role) {

                return switch (role.toLowerCase()) {

                        case "traveler" -> new String[][] {
                                        { "TRAVELER", "⌂", "Dashboard" },
                                        { "TRAVELER", "⌕", "Explore" },
                                        { "TRAVELER", "▣", "My Bookings" },
                                        { "TRAVELER", "◈", "Marketplace" },
                                        { "TRAVELER", "◎", "Chat" },
                                        { "TRAVELER", "✦", "AI Assistant" },
                                        { "TRAVELER", "?", "Support" },
                                        { "TRAVELER", "↗", "Logout" }
                        };

                        case "organizer" -> new String[][] {
                                        { "ORGANIZER", "⌂", "Dashboard" },
                                        { "ORGANIZER", "▣", "Trips" },
                                        { "ORGANIZER", "⌕", "Explore Services & Brands" },
                                        { "ORGANIZER", "◎", "Chat" },
                                        { "ORGANIZER", "◇", "Subscription" },
                                        { "ORGANIZER", "?", "Support" },
                                        { "ORGANIZER", "↗", "Logout" }
                        };

                        case "brand" -> new String[][] {
                                        { "BRAND", "⌂", "Dashboard" },
                                        { "BRAND", "▣", "Products" },
                                        { "BRAND", "⌕", "Explore Organizer & Partner" },
                                        { "BRAND", "◎", "Chat" },
                                        { "BRAND", "◆", "Subscription" },
                                        { "BRAND", "?", "Support" },
                                        { "BRAND", "↗", "Logout" }
                        };

                        case "partner" -> new String[][] {
                                        { "PARTNER", "⌂", "Dashboard" },
                                        { "PARTNER", "▣", "Services" },
                                        { "PARTNER", "⌕", "Explore Organizer & Brand" },
                                        { "PARTNER", "◎", "Chat" },
                                        { "PARTNER", "◆", "Subscription" },
                                        { "PARTNER", "?", "Support" },
                                        { "PARTNER", "↗", "Logout" }
                        };

                        case "admin" -> new String[][] {
                                        { "ADMIN", "⌂", "Dashboard" },
                                        { "ADMIN", "●", "Users" },
                                        { "ADMIN", "▤", "Subscriptions" },
                                        { "ADMIN", "?", "Support/Tickets" },
                                        { "ADMIN", "📈", "Analytics" },
                                        { "ADMIN", "▣", "About Us" },
                                        { "ADMIN", "↗", "Logout" }
                        };

                        default -> new String[0][];
                };
        }

        // =============================================================
        // NAVIGATION BUTTON
        // =============================================================

        private Button navButton(
                        String icon,
                        String text,
                        boolean active,
                        SceneHolder holder) {

                Label iconLabel = new Label(icon);

                iconLabel.setStyle(
                                "-fx-font-size:19px;" +
                                                "-fx-text-fill:" +
                                                (active ? WHITE : "#A8C2B8") +
                                                ";");

                iconLabel.setMinWidth(28);

                Label textLabel = new Label(text);

                textLabel.setWrapText(true);

                textLabel.setStyle(
                                "-fx-font-size:14px;" +
                                                "-fx-text-fill:" +
                                                (active ? WHITE : TEXT) +
                                                ";");

                HBox box = new HBox(10, iconLabel, textLabel);

                box.setAlignment(Pos.CENTER_LEFT);

                Button button = new Button();

                button.setGraphic(box);
                button.setMaxWidth(Double.MAX_VALUE);
                button.setPrefHeight(48);
                button.setMinHeight(48);
                button.setAlignment(Pos.CENTER_LEFT);

                String normal = active
                                ? "-fx-background-color:" + ORANGE + ";" +
                                                "-fx-background-radius:12;" +
                                                "-fx-border-color:" + ORANGE_LIGHT + ";" +
                                                "-fx-border-radius:12;" +
                                                "-fx-padding:8 12;"

                                : "-fx-background-color:transparent;" +
                                                "-fx-background-radius:12;" +
                                                "-fx-border-color:transparent;" +
                                                "-fx-padding:8 12;";

                String hover = "-fx-background-color:" + CARD_2 + ";" +
                                "-fx-background-radius:12;" +
                                "-fx-border-color:" + BORDER + ";" +
                                "-fx-border-radius:12;" +
                                "-fx-padding:8 12;";

                button.setStyle(normal);

                button.setOnMouseEntered(e -> {
                        if (!active) {
                                button.setStyle(hover);
                        }
                });

                button.setOnMouseExited(e -> {
                        if (!active) {
                                button.setStyle(normal);
                        }
                });

                String routeKey = "Products".equalsIgnoreCase(text)
                                ? "Products"
                                : text;

                button.setOnAction(e -> holder.navigate(routeKey));

                return button;
        }
}
