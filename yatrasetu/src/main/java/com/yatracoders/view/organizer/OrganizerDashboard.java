package com.yatracoders.view.organizer;

import com.yatracoders.view.HomeStage;


import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.Trip;
import com.yatracoders.controller.OrganizerTripController;

import java.util.List;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class OrganizerDashboard {

    private Scene scene;

    private final LoggedInUser currentUser;

    private final String organizerName;

    private final OrganizerTripController tripController = new OrganizerTripController();

    public OrganizerDashboard(String string) {

        currentUser = Login.getCurrentUser();

        if (currentUser != null
                && currentUser.getDisplayName() != null
                && !currentUser.getDisplayName().trim().isEmpty()) {

            organizerName = currentUser.getDisplayName().trim();

        } else {

            organizerName = "Organizer";
        }
    }

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getOrganizerDashboardScene(Runnable callback) {

        Sidebar.SceneHolder holder =
                new Sidebar.SceneHolder();

        holder.setNavigator(this::navigate);

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";"
        );

        root.setLeft(
                new Sidebar().createSidebar(
                        holder,
                        "Organizer",
                        "Dashboard"
                )
        );

        root.setTop(
                new TopBar().createTopBar(
                        holder,
                        "Dashboard",
                        "Welcome, " + organizerName
                )
        );

        VBox content =
                createDashboardContent();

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
                "-fx-background-color:transparent;"
                        + "-fx-background:transparent;"
                        + "-fx-border-color:transparent;"
        );

        root.setCenter(scroll);

        scene = new Scene(
                root,
                HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
        );

        return scene;
    }

    // =========================================================
    // CONTENT
    // =========================================================

    private VBox createDashboardContent() {

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(24, 28, 40, 28)
        );

        content.setFillWidth(true);

        content.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";"
        );

        // =====================================================
        // WELCOME
        // =====================================================

        Label heading =
                label(
                        "Welcome back, " + organizerName,
                        26,
                        Sidebar.WHITE,
                        true
                );

        Label subtitle =
                label(
                        "Manage your trips and grow your travel business.",
                        12,
                        Sidebar.MUTED,
                        false
                );

        // =====================================================
        // PROFILE CARD
        // =====================================================

        VBox identityCard = card();

        HBox identity = new HBox(15);

        identity.setAlignment(Pos.CENTER_LEFT);

        Label avatar =
                new Label(getInitials(organizerName));

        VBox organizerInfo = new VBox(5);

        Label nameLabel =
                label(
                        organizerName,
                        18,
                        Sidebar.WHITE,
                        true
                );

        String email = currentUser != null
                && currentUser.getEmail() != null
                ? currentUser.getEmail()
                : "";

        Label emailLabel =
                label(
                        email,
                        11,
                        Sidebar.MUTED,
                        false
                );

        Label roleLabel =
                label(
                        "Organizer",
                        11,
                        Sidebar.GREEN,
                        true
                );

        organizerInfo.getChildren().addAll(
                nameLabel,
                roleLabel,
                emailLabel
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button profile =
                actionButton("View Profile");

        profile.setOnAction(
                e -> navigate("Profile")
        );

        identity.getChildren().addAll(
                avatar,
                organizerInfo,
                spacer,
                profile
        );

        identityCard.getChildren().add(identity);

        // =====================================================
        // STATS
        // Live Firestore trip data
        // =====================================================

        List<Trip> organizerTrips = tripController.getOrganizerTrips(
                currentUser != null ? currentUser.getUid() : "");

        long activeTripsCount = organizerTrips.stream()
                .filter(t -> t.getStatus() != null
                        && t.getStatus().name().equals("PUBLISHED"))
                .count();

        long confirmedTravelersCount = organizerTrips.stream()
                .mapToLong(Trip::getBookedSeats)
                .sum();

        GridPane stats = new GridPane();

        stats.setHgap(14);
        stats.setVgap(14);

        VBox activeTrips =
                statCard(
                        "Active Trips",
                        String.valueOf(activeTripsCount),
                        "Published trips currently active"
                );

        VBox travelers =
                statCard(
                        "Confirmed Travelers",
                        String.valueOf(confirmedTravelersCount),
                        "Across your trips"
                );

        VBox requests =
                statCard(
                        "Pending Requests",
                        "--",
                        "No live data yet"
                );

        VBox earnings =
                statCard(
                        "Earnings",
                        "--",
                        "No live data yet"
                );

        stats.add(activeTrips, 0, 0);
        stats.add(travelers, 1, 0);
        stats.add(requests, 2, 0);
        stats.add(earnings, 3, 0);

        for (int i = 0; i < 4; i++) {

            GridPane.setHgrow(
                    stats.getChildren().get(i),
                    Priority.ALWAYS
            );
        }

        // =====================================================
        // TRIPS
        // =====================================================

        VBox tripsCard = card();

        Label tripsTitle =
                label(
                        "TRIPS",
                        12,
                        Sidebar.MUTED,
                        true
                );

        Label tripsEmpty =
                label(
                        "Your active and upcoming trips will appear here.",
                        13,
                        Sidebar.TEXT,
                        false
                );

        Button manageTrips =
                actionButton("Manage Trips");

        manageTrips.setOnAction(
                e -> navigate("Trips")
        );

        tripsCard.getChildren().addAll(
                tripsTitle,
                tripsEmpty,
                manageTrips
        );

        // =====================================================
        // CUSTOM REQUESTS
        // =====================================================

        VBox requestsCard = card();

        Label requestsTitle =
                label(
                        "CUSTOM TRIP REQUESTS",
                        12,
                        Sidebar.MUTED,
                        true
                );

        Label requestsEmpty =
                label(
                        "New traveler requests will appear here.",
                        13,
                        Sidebar.TEXT,
                        false
                );

        Button exploreServices =
                actionButton(
                        "Explore Services & Brands"
                );

        exploreServices.setOnAction(
                e -> navigate(
                        "Explore Services & Brands"
                )
        );

        requestsCard.getChildren().addAll(
                requestsTitle,
                requestsEmpty,
                exploreServices
        );

        // =====================================================
        // RECENT ACTIVITY
        // =====================================================

        VBox activityCard = card();

        activityCard.getChildren().addAll(

                label(
                        "RECENT ACTIVITY",
                        12,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        "Your recent bookings, messages and trip updates will appear here.",
                        13,
                        Sidebar.TEXT,
                        false
                )
        );

        // =====================================================
        // QUICK ACTIONS
        // =====================================================

        Label quickTitle =
                label(
                        "QUICK ACTIONS",
                        12,
                        Sidebar.MUTED,
                        true
                );

        HBox quickActions =
                new HBox(10);

        Button tripsButton =
                actionButton("Manage Trips");

        tripsButton.setOnAction(
                e -> navigate("Trips")
        );

        Button exploreButton =
                actionButton("Explore Services");

        exploreButton.setOnAction(
                e -> navigate(
                        "Explore Services & Brands"
                )
        );

        Button chatButton =
                actionButton("Open Chat");

        chatButton.setOnAction(
                e -> navigate("Chat")
        );

        Button subscriptionButton =
                actionButton("Subscription");

        subscriptionButton.setOnAction(
                e -> navigate("Subscription")
        );

        quickActions.getChildren().addAll(
                tripsButton,
                exploreButton,
                chatButton,
                subscriptionButton
        );

        // =====================================================
        // ADD ALL
        // =====================================================

        content.getChildren().addAll(
                heading,
                subtitle,
                identityCard,
                stats,
                tripsCard,
                requestsCard,
                activityCard,
                quickTitle,
                quickActions
        );

        return content;
    }


    // =========================================================
    // STAT CARD
    // =========================================================

    private VBox statCard(
            String title,
            String value,
            String note
    ) {

        VBox box = card();

        box.setMinHeight(115);

        box.getChildren().addAll(

                label(
                        title,
                        11,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        value,
                        25,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        note,
                        11,
                        Sidebar.TEXT,
                        false
                )
        );

        return box;
    }

    // =========================================================
    // CARD
    // =========================================================

    private VBox card() {

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(18)
        );

        box.setMaxWidth(
                Double.MAX_VALUE
        );

        box.setStyle(
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-background-radius:16;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:16;"
        );

        return box;
    }

    // =========================================================
    // BUTTON
    // =========================================================

    private Button actionButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(42);

        button.setStyle(
                "-fx-background-color:"
                        + Sidebar.ORANGE
                        + ";"
                        + "-fx-text-fill:white;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:8 16;"
                        + "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // LABEL
    // =========================================================

    private Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label =
                new Label(
                        text == null ? "" : text
                );

        label.setWrapText(true);

        label.setStyle(
                "-fx-text-fill:"
                        + color
                        + ";"
                        + "-fx-font-size:"
                        + size
                        + "px;"
                        + "-fx-font-weight:"
                        + (bold
                        ? "bold"
                        : "normal")
                        + ";"
        );

        return label;
    }

    // =========================================================
    // INITIALS
    // =========================================================

    private String getInitials(
            String name
    ) {

        if (
                name == null
                        || name.trim().isEmpty()
        ) {

            return "OR";
        }

        String[] parts =
                name.trim().split("\\s+");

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
                        getOrganizerDashboardScene(
                                () -> HomeStage.homeStage.setScene(scene)
                        )
                );

                break;

            case "Trips":

                HomeStage.homeStage.setScene(
                        new OrganizerTripsView()
                                .getOrganizerTripsViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Explore Services & Brands":

                HomeStage.homeStage.setScene(
                        new OrganizerExploreServices_Brands()
                                .getExploreViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Chat":

                HomeStage.homeStage.setScene(
                        new OrganizerChatView()
                                .getOrganizerChatViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Subscription":

                HomeStage.homeStage.setScene(
                        new OrganizerSubscriptionView()
                                .getOrganizerSubscriptionViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        new OrganizerProfileView()
                                .getOrganizerProfileViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new OrganizerNotificationView()
                                .getOrganizerNotificationViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Support":

                HomeStage.homeStage.setScene(
                        new OrganizerSupportView()
                                .getSupportViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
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
            Runnable callback
    ) {

        if (callback != null) {
            callback.run();
        }
    }
}
