package com.yatracoders.view.organizer;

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

    public VBox createSidebar(
            SceneHolder sceneHolder,
            String activePage
    ) {

        sidebar = new VBox(5);

        sidebar.setPrefWidth(285);
        sidebar.setMinWidth(285);
        sidebar.setMaxWidth(285);
        sidebar.setPadding(
                new Insets(12, 16, 14, 16)
        );

        sidebar.setStyle(
                "-fx-background-color:" + OrganizerDashboard.SIDEBAR + ";" +
                "-fx-border-color:" + OrganizerDashboard.BORDER + ";" +
                "-fx-border-width:0 1 0 0;"
        );

        StackPane logoBox = new StackPane();
        logoBox.setPrefHeight(92);
        logoBox.setMinHeight(92);
        logoBox.setMaxHeight(92);

        ImageView logo = OrganizerDashboard.image(
                "/assets/images/logo-yt.png",
                205,
                80
        );

        logo.setFitWidth(205);
        logo.setFitHeight(80);
        logo.setPreserveRatio(true);

        logoBox.getChildren().add(logo);
        sidebar.getChildren().add(logoBox);

        Button create = OrganizerDashboard.primaryButton(
                "+   Create New Trek"
        );

        create.setPrefHeight(54);
        create.setMinHeight(54);
        create.setMaxWidth(Double.MAX_VALUE);
        create.setOnAction(
                e -> navigation.showCreateTrek(
                        sceneHolder.getScene()
                )
        );

        sidebar.getChildren().add(
                padded(create, 2, 14, 24, 14)
        );

        Label section = OrganizerDashboard.label(
                "ORGANIZER",
                11,
                "#00D70E",
                true
        );

        section.setPadding(
                new Insets(6, 0, 7, 14)
        );

        sidebar.getChildren().add(section);

        addNavigationButton(
                "Dashboard",
                "▦",
                () -> navigation.showHome(sceneHolder.getScene()),
                activePage
        );

        addNavigationButton(
                "My Treks",
                "▣",
                () -> navigation.showMyTreks(sceneHolder.getScene()),
                activePage
        );

        addNavigationButton(
                "Bookings",
                "◈",
                () -> navigation.showBookings(sceneHolder.getScene()),
                activePage
        );

        addNavigationButton(
                "Community",
                "♧",
                () -> navigation.showCommunity(sceneHolder.getScene()),
                activePage
        );

        addNavigationButton(
                "Trip Operations",
                "▤",
                () -> navigation.showTripOperations(sceneHolder.getScene()),
                activePage
        );

        addNavigationButton(
                "Chats",
                "◉",
                () -> navigation.showPrivateChats(sceneHolder.getScene()),
                activePage
        );

        addNavigationButton(
                "Marketing & Brands",
                "◆",
                () -> navigation.showMarketingBrands(sceneHolder.getScene()),
                activePage
        );

        addNavigationButton(
                "Subscription",
                "★",
                () -> navigation.showSubscription(sceneHolder.getScene()),
                activePage
        );

        addNavigationButton(
                "Analytics",
                "▥",
                () -> navigation.showAnalytics(sceneHolder.getScene()),
                activePage
        );

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        sidebar.getChildren().add(spacer);

        GridPane bottomMenu = new GridPane();
        bottomMenu.setHgap(7);
        bottomMenu.setVgap(7);
        bottomMenu.setPadding(new Insets(8, 0, 4, 0));

        Button settings = createBottomButton(
                "⚙",
                "Settings",
                () -> navigation.showSettings(sceneHolder.getScene()),
                activePage
        );

        Button support = createBottomButton(
                "?",
                "Support",
                () -> navigation.showSupport(sceneHolder.getScene()),
                activePage
        );

        Button logout = createBottomButton(
                "↪",
                "Logout",
                () -> navigation.showLogout(sceneHolder.getScene()),
                activePage
        );

        bottomMenu.add(settings, 0, 0);
        bottomMenu.add(support, 1, 0);
        bottomMenu.add(logout, 0, 1);

        ColumnConstraints first = new ColumnConstraints();
        first.setPercentWidth(50);
        first.setHgrow(Priority.ALWAYS);

        ColumnConstraints second = new ColumnConstraints();
        second.setPercentWidth(50);
        second.setHgrow(Priority.ALWAYS);

        bottomMenu.getColumnConstraints().addAll(
                first,
                second
        );

        sidebar.getChildren().add(bottomMenu);

        sidebar.getChildren().add(
                OrganizerDashboard.label(
                        "YatraSetu • Organizer Workspace",
                        9,
                        "#66736C",
                        false
                )
        );

        return sidebar;
    }

    private Button createBottomButton(
            String icon,
            String text,
            Runnable action,
            String activePage
    ) {

        Button button = new Button();

        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(42);
        button.setMinHeight(42);
        button.setCursor(Cursor.HAND);

        HBox row = new HBox(8);
        row.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = OrganizerDashboard.label(
                icon,
                15,
                OrganizerDashboard.MUTED,
                true
        );
        iconLabel.setMinWidth(20);
        iconLabel.setAlignment(Pos.CENTER);

        Label textLabel = OrganizerDashboard.label(
                text,
                12,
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
                    "-fx-background-radius:8;" +
                    "-fx-border-color:" + OrganizerDashboard.ORANGE_LIGHT + ";" +
                    "-fx-border-radius:8;"
            );
        } else {
            button.setStyle(
                    "-fx-background-color:#0D1914;" +
                    "-fx-background-radius:8;" +
                    "-fx-border-color:" + OrganizerDashboard.BORDER + ";" +
                    "-fx-border-radius:8;"
            );
        }

        button.setOnAction(
                e -> action.run()
        );

        return button;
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
        button.setMinHeight(47);
        button.setCursor(Cursor.HAND);

        HBox row = new HBox(15);
        row.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = OrganizerDashboard.label(
                icon,
                17,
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
                    "-fx-background-radius:9;" +
                    "-fx-border-color:" + OrganizerDashboard.ORANGE_LIGHT + ";" +
                    "-fx-border-width:1;" +
                    "-fx-border-radius:9;"
            );
        } else {
            button.setStyle(
                    "-fx-background-color:transparent;" +
                    "-fx-background-radius:9;" +
                    "-fx-border-color:transparent;" +
                    "-fx-border-width:0;"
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
        // Active state is created when the Scene is built.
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
