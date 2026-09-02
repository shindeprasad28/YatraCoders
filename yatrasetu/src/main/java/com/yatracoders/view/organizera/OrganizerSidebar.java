package com.yatracoders.view.organizera;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class OrganizerSidebar {

    private final OrganizerNavigation navigation =
            new OrganizerNavigation();

    private VBox sidebar;

    public VBox createSidebar(SceneHolder sceneHolder, String activePage) {

        sidebar = new VBox(5);

        sidebar.setPrefWidth(245);
        sidebar.setMinWidth(245);
        sidebar.setMaxWidth(245);

        sidebar.setPadding(
                new Insets(10, 16, 20, 16)
        );

        sidebar.setStyle(
                "-fx-background-color:" + OrganizerDashboard.SIDEBAR + ";" +
                "-fx-border-color:" + OrganizerDashboard.BORDER + ";" +
                "-fx-border-width:0 1 0 0;"
        );

        StackPane logoBox = new StackPane();
        logoBox.setPrefHeight(50);

        ImageView logo = OrganizerDashboard.image(
                "/assets/images/logo-yt.png",
                200,
                300
        );

        logoBox.getChildren().add(logo);
        sidebar.getChildren().add(logoBox);

        Button create = OrganizerDashboard.primaryButton(
                "+   Create New Trek"
        );

        create.setPrefHeight(52);
        create.setOnAction(
                e -> navigation.showCreateTrek(sceneHolder.getScene())
        );

        sidebar.getChildren().add(
                padded(create, 8, 10, 24, 10)
        );

        Label section = OrganizerDashboard.label(
                "ORGANIZER",
                10,
                "#00d70e",
                true
        );

        section.setPadding(
                new Insets(12, 0, 6, 12)
        );

        sidebar.getChildren().add(section);

        addNavigationButton(
                "Dashboard",
                "▦",
                () -> navigation.showHome(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "My Treks",
                "▣",
                () -> navigation.showMyTreks(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "Bookings",
                "◈",
                () -> navigation.showBookings(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "Community",
                "♧",
                () -> navigation.showCommunity(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "Trip Operations",
                "▤",
                () -> navigation.showTripOperations(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "Chats",
                "◉",
                () -> navigation.showPrivateChats(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "Marketing & Brands",
                "◆",
                () -> navigation.showMarketingBrands(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "Subscription",
                "★",
                () -> navigation.showSubscription(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "Analytics",
                "▥",
                () -> navigation.showAnalytics(sceneHolder.getScene())
        , activePage);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        sidebar.getChildren().add(spacer);

        addNavigationButton(
                "Settings",
                "⚙",
                () -> navigation.showSettings(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "Support",
                "?",
                () -> navigation.showSupport(sceneHolder.getScene())
        , activePage);

        addNavigationButton(
                "Logout",
                "↪",
                () -> navigation.showLogout(sceneHolder.getScene())
        , activePage);

        sidebar.getChildren().add(
                OrganizerDashboard.label(
                        "YatraSetu • Organizer Workspace",
                        10,
                        "#66736C",
                        false
                )
        );

        return sidebar;
    }

    private void addNavigationButton(
            String text,
            String icon,
            Runnable action,
            String activePage
    ) {

        Button button = new Button();

        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(47);
        button.setCursor(Cursor.HAND);

        HBox row = new HBox(15);
        row.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = OrganizerDashboard.label(
                icon,
                18,
                OrganizerDashboard.MUTED,
                true
        );

        iconLabel.setMinWidth(28);
        iconLabel.setAlignment(Pos.CENTER);

        Label textLabel = OrganizerDashboard.label(
                text,
                14,
                OrganizerDashboard.TEXT,
                true
        );

        row.getChildren().addAll(
                iconLabel,
                textLabel
        );

        button.setGraphic(row);

        if (text.equals(activePage)) {
            button.setStyle(
                    "-fx-background-color:" + OrganizerDashboard.ORANGE + ";" +
                    "-fx-background-radius:10;" +
                    "-fx-border-color:" + OrganizerDashboard.ORANGE_LIGHT + ";" +
                    "-fx-border-width:1;" +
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

        button.setOnAction(
                e -> action.run()
        );

        sidebar.getChildren().add(button);
    }

    private VBox padded(
            Button button,
            double top,
            double right,
            double bottom,
            double left
    ) {
        VBox box = new VBox(button);
        box.setPadding(
                new Insets(top, right, bottom, left)
        );
        return box;
    }

    public void setActivePage(String page) {
        // Active state is intentionally kept simple.
        // Individual navigation still uses the common Stage and Scene.
    }

    public static class SceneHolder {

        private Scene scene;

        public SceneHolder() {
        }

        public void setScene(Scene scene) {
            this.scene = scene;
        }

        public Scene getScene() {
            return scene;
        }
    }
}
