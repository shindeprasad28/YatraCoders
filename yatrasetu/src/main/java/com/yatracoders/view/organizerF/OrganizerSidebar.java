package com.yatracoders.view.organizerF;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.LinkedHashMap;
import java.util.Map;

public class OrganizerSidebar {

    private static final Map<String, Button> navButtons =
            new LinkedHashMap<>();

    public static VBox createSidebar() {

        VBox sidebar = new VBox(5);

        sidebar.setPrefWidth(245);
        sidebar.setMinWidth(245);
        sidebar.setMaxWidth(245);

        sidebar.setPadding(
                new Insets(10, 16, 20, 16)
        );

        sidebar.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.SIDEBAR + ";" +
                "-fx-border-color:" +
                OrganizerDashboard.BORDER + ";" +
                "-fx-border-width:0 1 0 0;"
        );

        StackPane logoBox = new StackPane();
        logoBox.setPrefHeight(50);

        ImageView logo =
                OrganizerDashboard.image(
                        "/assets/images/logo-yt.png",
                        200,
                        300
                );

        logoBox.getChildren().add(logo);
        sidebar.getChildren().add(logoBox);

        Button create =
                OrganizerDashboard.actionButton(
                        "+   Create New Trek",
                        OrganizerDashboard.ORANGE,
                        Color.WHITE
                );

        create.setPrefHeight(52);

        create.setOnAction(e -> {

            Login.homeStage.setScene(
                new CreateTrekView().getCreateTrekViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(
                padded(create, 8, 10, 24, 10)
        );

        Label section =
                OrganizerDashboard.label(
                        "ORGANIZER",
                        10,
                        "#00d70e",
                        true
                );

        section.setPadding(
                new Insets(12, 0, 6, 12)
        );

        sidebar.getChildren().add(section);

        // Dashboard
        Button dashboardButton =
                navButton("▦", "Dashboard");

        navButtons.put("Dashboard", dashboardButton);

        dashboardButton.setOnAction(e -> {

            Scene homePageScene =
                    new OrganizerHomeView().getHomePageScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()));
            Login.homeStage.setScene(
                        homePageScene
                );
        });

        sidebar.getChildren().add(dashboardButton);

        // My Treks
        Button myTreksButton =
                navButton("▣", "My Treks");

        navButtons.put("My Treks", myTreksButton);

        myTreksButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new MyTreksView().getMyTreksViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(myTreksButton);

        // Bookings
        Button bookingsButton =
                navButton("◈", "Bookings");

        navButtons.put("Bookings", bookingsButton);

        bookingsButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new OrganizerBookingsView().getOrganizerBookingsViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(bookingsButton);

        // Community
        Button communityButton =
                navButton("♧", "Community");

        navButtons.put("Community", communityButton);

        communityButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new OrganizerCommunityView().getOrganizerCommunityViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(communityButton);

        // Trip Operations
        Button tripOperationsButton =
                navButton("▤", "Trip Operations");

        navButtons.put("Trip Operations", tripOperationsButton);

        tripOperationsButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new TripOperationsView().getTripOperationsViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(tripOperationsButton);

        // Chats
        Button chatsButton =
                navButton("◉", "Chats");

        navButtons.put("Chats", chatsButton);

        chatsButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new OrganizerChatsView().getOrganizerChatsViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(chatsButton);

        // Marketing & Brands
        Button marketingButton =
                navButton("◆", "Marketing & Brands");

        navButtons.put(
                "Marketing & Brands",
                marketingButton
        );

        marketingButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new MarketingBrandsView().getMarketingBrandsViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(marketingButton);

        // Subscription
        Button subscriptionButton =
                navButton("★", "Subscription");

        navButtons.put("Subscription", subscriptionButton);

        subscriptionButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new SubscriptionView().getSubscriptionViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(subscriptionButton);

        // Analytics
        Button analyticsButton =
                navButton("▥", "Analytics");

        navButtons.put("Analytics", analyticsButton);

        analyticsButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new OrganizerAnalyticsView().getOrganizerAnalyticsViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(analyticsButton);

        Region spacer = new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        sidebar.getChildren().add(spacer);

        // Settings
        Button settingsButton =
                navButton("⚙", "Settings");

        navButtons.put("Settings", settingsButton);

        settingsButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new OrganizerSettingsView().getOrganizerSettingsViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(settingsButton);

        // Support
        Button supportButton =
                navButton("?", "Support");

        navButtons.put("Support", supportButton);

        supportButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new OrganizerSupportView().getOrganizerSupportViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(supportButton);

        // Logout
        Button logoutButton =
                navButton("↪", "Logout");

        logoutButton.setOnAction(e -> {

            Login.homeStage.setScene(
                new OrganizerLogoutView().getOrganizerLogoutViewScene(() -> Login.homeStage.setScene(Login.homeStage.getScene()))
        );
        });

        sidebar.getChildren().add(logoutButton);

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

    public static void setActivePage(String page) {

        for (
                Map.Entry<String, Button> entry :
                navButtons.entrySet()
        ) {

            boolean active =
                    entry.getKey().equals(page);

            if (active) {
                entry.getValue().setStyle(
                        "-fx-background-color:" +
                        OrganizerDashboard.ORANGE + ";" +
                        "-fx-background-radius:10;" +
                        "-fx-border-color:" +
                        OrganizerDashboard.ORANGE_LIGHT + ";" +
                        "-fx-border-width:0 4 0 0;" +
                        "-fx-border-radius:10;"
                );
            } else {
                entry.getValue().setStyle(
                        "-fx-background-color:transparent;" +
                        "-fx-background-radius:10;" +
                        "-fx-border-color:transparent;" +
                        "-fx-border-width:0;"
                );
            }
        }
    }

    private static Button navButton(
            String icon,
            String text
    ) {

        Button button = new Button();

        button.setMaxWidth(
                Double.MAX_VALUE
        );

        button.setPrefHeight(47);
        button.setCursor(Cursor.HAND);

        HBox row = new HBox(15);
        row.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel =
                OrganizerDashboard.label(
                        icon,
                        18,
                        OrganizerDashboard.MUTED,
                        true
                );

        iconLabel.setMinWidth(28);
        iconLabel.setAlignment(Pos.CENTER);

        Label textLabel =
                OrganizerDashboard.label(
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

        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:transparent;" +
                "-fx-border-width:0;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    private static VBox padded(
            Button button,
            double top,
            double right,
            double bottom,
            double left
    ) {

        VBox box = new VBox();

        box.setPadding(
                new Insets(
                        top,
                        right,
                        bottom,
                        left
                )
        );

        box.getChildren().add(button);

        return box;
    }
}
