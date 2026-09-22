package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class MapView {

    private Scene scene;

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getMapViewScene(Runnable callBackScene) {

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                this::navigate
        );

        // =====================================================
        // ROOT
        // =====================================================

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        Sidebar sidebar =
                new Sidebar();

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Traveler",
                        "Map"
                )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        TopBar topBar =
                new TopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Map",
                        "Explore destinations and trip locations"
                )
        );

        // =====================================================
        // MAIN CONTENT
        // =====================================================

        VBox content =
                createMapContent();

        ScrollPane scrollPane =
                new ScrollPane(
                        content
                );

        scrollPane.setFitToWidth(
                true
        );

        scrollPane.setFitToHeight(
                false
        );

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setPannable(
                true
        );

        scrollPane.setMaxWidth(
                Double.MAX_VALUE
        );

        scrollPane.setMaxHeight(
                Double.MAX_VALUE
        );

        scrollPane.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        pageRoot.setCenter(
                scrollPane
        );

        // =====================================================
        // SCENE
        // =====================================================

        scene =
                new Scene(
                        pageRoot,
                       HomeStage.homeStage.getWidth(),
                    HomeStage.homeStage.getHeight()
                );

        return scene;
    }

    // =========================================================
    // MAP CONTENT
    // =========================================================

    private VBox createMapContent() {

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(
                        24,
                        28,
                        40,
                        28
                )
        );

        content.setFillWidth(
                true
        );

        content.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";"
        );

        // =====================================================
        // SEARCH BAR
        // =====================================================

        HBox searchBox =
                new HBox(10);

        searchBox.setAlignment(
                Pos.CENTER_LEFT
        );

        TextField search =
                new TextField();

        search.setPromptText(
                "Search destinations, treks, routes..."
        );

        search.setPrefHeight(
                46
        );

        search.setMaxWidth(
                600
        );

        search.setStyle(
                "-fx-background-color:#0B241B;" +
                "-fx-text-fill:" +
                Sidebar.WHITE +
                ";" +
                "-fx-prompt-text-fill:" +
                Sidebar.MUTED +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:12;" +
                "-fx-padding:0 16;"
        );

        Button searchButton =
                new Button(
                        "Search"
                );

        searchButton.setPrefHeight(
                46
        );

        searchButton.setStyle(
                "-fx-background-color:#FF841D;" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-padding:0 20;" +
                "-fx-cursor:hand;"
        );

        searchBox.getChildren().addAll(
                search,
                searchButton
        );

        // =====================================================
        // MAP OVERVIEW
        // =====================================================

        VBox mapOverview =
                createMapOverview();

        // =====================================================
        // POPULAR DESTINATIONS
        // =====================================================

        Label destinationsHeading =
                label(
                        "Popular Destinations",
                        21,
                        Sidebar.WHITE,
                        true
                );

        FlowPane destinationCards =
                new FlowPane();

        destinationCards.setHgap(
                16
        );

        destinationCards.setVgap(
                16
        );

        destinationCards.setPrefWrapLength(
                1000
        );

        destinationCards.getChildren().addAll(

                destinationCard(
                        "Rajmachi",
                        "Lonavala",
                        "Night Trek",
                        "₹1,499"
                ),

                destinationCard(
                        "Harihar Fort",
                        "Nashik",
                        "Fort Trek",
                        "₹1,299"
                ),

                destinationCard(
                        "Konkan",
                        "Ratnagiri",
                        "Coastal Camp",
                        "₹2,199"
                ),

                destinationCard(
                        "Torna Fort",
                        "Pune",
                        "Weekend Trek",
                        "₹999"
                )
        );

        // =====================================================
        // UPCOMING ROUTES
        // =====================================================

        Label routesHeading =
                label(
                        "Upcoming Routes",
                        21,
                        Sidebar.WHITE,
                        true
                );

        VBox routes =
                new VBox(12);

        routes.getChildren().addAll(

                routeCard(
                        "Pune → Lonavala → Rajmachi",
                        "06:00 AM",
                        "7 km",
                        "Rajmachi Night Trek"
                ),

                routeCard(
                        "Nashik → Harihar Fort",
                        "05:30 AM",
                        "6 km",
                        "Harihar Fort Trek"
                ),

                routeCard(
                        "Pune → Ratnagiri → Konkan",
                        "07:00 AM",
                        "Coastal Route",
                        "Konkan Coastal Camp"
                )
        );

        // =====================================================
        // TRIP LOCATION
        // =====================================================

        VBox tripLocation =
                createTripLocationCard();

        // =====================================================
        // ROUTE SUMMARY
        // =====================================================

        VBox routeSummary =
                createRouteSummary();

        // =====================================================
        // NEARBY ADVENTURE POINTS
        // =====================================================

        Label nearbyHeading =
                label(
                        "Nearby Adventure Points",
                        21,
                        Sidebar.WHITE,
                        true
                );

        FlowPane nearby =
                new FlowPane();

        nearby.setHgap(
                16
        );

        nearby.setVgap(
                16
        );

        nearby.setPrefWrapLength(
                1000
        );

        nearby.getChildren().addAll(

                nearbyCard(
                        "Camping",
                        "Rajmachi Base Camp",
                        "Lonavala"
                ),

                nearbyCard(
                        "View Point",
                        "Duke's Nose",
                        "Khandala"
                ),

                nearbyCard(
                        "Fort",
                        "Lohagad Fort",
                        "Lonavala"
                ),

                nearbyCard(
                        "Waterfall",
                        "Kune Falls",
                        "Khandala"
                )
        );

        // =====================================================
        // ADD ALL
        // =====================================================

        content.getChildren().addAll(

                searchBox,

                mapOverview,

                destinationsHeading,

                destinationCards,

                routesHeading,

                routes,

                tripLocation,

                routeSummary,

                nearbyHeading,

                nearby
        );

        return content;
    }

    // =========================================================
    // MAP OVERVIEW
    // =========================================================

    private VBox createMapOverview() {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(22)
        );

        card.setPrefHeight(
                230
        );

        card.setMinHeight(
                230
        );

        card.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:18;"
        );

        Label title =
                label(
                        "Travel Map",
                        22,
                        Sidebar.WHITE,
                        true
                );

        Label subtitle =
                label(
                        "Explore YatraSetu destinations and planned travel routes",
                        12,
                        Sidebar.MUTED,
                        false
                );

        // -----------------------------------------------------
        // MAP PLACEHOLDER
        // -----------------------------------------------------

        StackPanePlaceholder map =
                new StackPanePlaceholder();

        map.setPrefHeight(
                120
        );

        map.setMaxWidth(
                Double.MAX_VALUE
        );

        map.setStyle(
                "-fx-background-color:#102D22;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#164B38;" +
                "-fx-border-radius:14;"
        );

        VBox mapContent =
                new VBox(6);

        mapContent.setAlignment(
                Pos.CENTER
        );

        Label pin =
                label(
                        "📍",
                        28,
                        Sidebar.WHITE,
                        false
                );

        Label locations =
                label(
                        "Rajmachi   •   Harihar   •   Konkan   •   Torna",
                        12,
                        Sidebar.TEXT,
                        true
                );

        Label mapInfo =
                label(
                        "Interactive map integration can be connected later",
                        10,
                        Sidebar.MUTED,
                        false
                );

        mapContent.getChildren().addAll(
                pin,
                locations,
                mapInfo
        );

        map.getChildren().add(
                mapContent
        );

        card.getChildren().addAll(
                title,
                subtitle,
                map
        );

        return card;
    }

    // =========================================================
    // DESTINATION CARD
    // =========================================================

    private VBox destinationCard(
            String name,
            String location,
            String type,
            String price
    ) {

        VBox card =
                new VBox(8);

        card.setPadding(
                new Insets(16)
        );

        card.setPrefWidth(
                240
        );

        card.setMinWidth(
                240
        );

        card.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-background-radius:15;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:15;"
        );

        Label nameLabel =
                label(
                        name,
                        17,
                        Sidebar.WHITE,
                        true
                );

        Label locationLabel =
                label(
                        "⌖ " + location,
                        12,
                        Sidebar.MUTED,
                        false
                );

        Label typeLabel =
                label(
                        type,
                        11,
                        "#39E86A",
                        true
                );

        Label priceLabel =
                label(
                        "From " + price,
                        13,
                        "#FF841D",
                        true
                );

        Region spacer =
                new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        Button details =
                new Button(
                        "View Details"
                );

        details.setMaxWidth(
                Double.MAX_VALUE
        );

        details.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:#39E86A;" +
                "-fx-border-color:#39E86A;" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-padding:8;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        card.getChildren().addAll(
                nameLabel,
                locationLabel,
                typeLabel,
                priceLabel,
                spacer,
                details
        );

        return card;
    }

    // =========================================================
    // ROUTE CARD
    // =========================================================

    private VBox routeCard(
            String route,
            String pickup,
            String distance,
            String trip
    ) {

        VBox card =
                new VBox(7);

        card.setPadding(
                new Insets(17)
        );

        card.setMaxWidth(
                Double.MAX_VALUE
        );

        card.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        HBox top =
                new HBox(10);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label routeLabel =
                label(
                        route,
                        15,
                        Sidebar.WHITE,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label pickupLabel =
                label(
                        pickup,
                        12,
                        "#FF841D",
                        true
                );

        top.getChildren().addAll(
                routeLabel,
                spacer,
                pickupLabel
        );

        Label tripLabel =
                label(
                        trip,
                        12,
                        "#39E86A",
                        true
                );

        Label distanceLabel =
                label(
                        "Estimated distance: " + distance,
                        11,
                        Sidebar.MUTED,
                        false
                );

        card.getChildren().addAll(
                top,
                tripLabel,
                distanceLabel
        );

        return card;
    }

    // =========================================================
    // TRIP LOCATION
    // =========================================================

    private VBox createTripLocationCard() {

        VBox card =
                new VBox(10);

        card.setPadding(
                new Insets(20)
        );

        card.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:16;"
        );

        Label heading =
                label(
                        "Current Trip Location",
                        19,
                        Sidebar.WHITE,
                        true
                );

        Label route =
                label(
                        "Pune → Lonavala → Rajmachi",
                        14,
                        Sidebar.TEXT,
                        true
                );

        Label pickup =
                label(
                        "Pickup: Pune • 06:00 AM",
                        12,
                        Sidebar.MUTED,
                        false
                );

        Label destination =
                label(
                        "Destination: Rajmachi Base Village",
                        12,
                        Sidebar.MUTED,
                        false
                );

        Label status =
                label(
                        "● Upcoming",
                        12,
                        "#39E86A",
                        true
                );

        card.getChildren().addAll(
                heading,
                route,
                pickup,
                destination,
                status
        );

        return card;
    }

    // =========================================================
    // ROUTE SUMMARY
    // =========================================================

    private VBox createRouteSummary() {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(20)
        );

        card.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:16;"
        );

        Label heading =
                label(
                        "Route Summary",
                        19,
                        Sidebar.WHITE,
                        true
                );

        HBox route =
                new HBox(12);

        route.setAlignment(
                Pos.CENTER_LEFT
        );

        route.getChildren().addAll(

                routePoint(
                        "Pune",
                        "06:00 AM"
                ),

                routeLine(),

                routePoint(
                        "Lonavala",
                        "08:00 AM"
                ),

                routeLine(),

                routePoint(
                        "Rajmachi",
                        "10:00 AM"
                )
        );

        card.getChildren().addAll(
                heading,
                route
        );

        return card;
    }

    // =========================================================
    // ROUTE POINT
    // =========================================================

    private VBox routePoint(
            String place,
            String time
    ) {

        VBox box =
                new VBox(4);

        box.setAlignment(
                Pos.CENTER
        );

        Label dot =
                label(
                        "●",
                        16,
                        "#39E86A",
                        true
                );

        Label placeLabel =
                label(
                        place,
                        12,
                        Sidebar.WHITE,
                        true
                );

        Label timeLabel =
                label(
                        time,
                        10,
                        Sidebar.MUTED,
                        false
                );

        box.getChildren().addAll(
                dot,
                placeLabel,
                timeLabel
        );

        return box;
    }

    // =========================================================
    // ROUTE LINE
    // =========================================================

    private Region routeLine() {

        Region line =
                new Region();

        line.setPrefHeight(
                2
        );

        line.setPrefWidth(
                100
        );

        line.setStyle(
                "-fx-background-color:#164B38;"
        );

        HBox.setHgrow(
                line,
                Priority.ALWAYS
        );

        return line;
    }

    // =========================================================
    // NEARBY CARD
    // =========================================================

    private VBox nearbyCard(
            String category,
            String name,
            String location
    ) {

        VBox card =
                new VBox(7);

        card.setPadding(
                new Insets(16)
        );

        card.setPrefWidth(
                230
        );

        card.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        Label categoryLabel =
                label(
                        category.toUpperCase(),
                        10,
                        "#39E86A",
                        true
                );

        Label nameLabel =
                label(
                        name,
                        15,
                        Sidebar.WHITE,
                        true
                );

        Label locationLabel =
                label(
                        "⌖ " + location,
                        11,
                        Sidebar.MUTED,
                        false
                );

        card.getChildren().addAll(
                categoryLabel,
                nameLabel,
                locationLabel
        );

        return card;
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
                        text
                );

        label.setWrapText(
                true
        );

        label.setStyle(
                "-fx-text-fill:" +
                color +
                ";" +
                "-fx-font-size:" +
                size +
                "px;" +
                "-fx-font-weight:" +
                (
                        bold
                                ? "bold"
                                : "normal"
                ) +
                ";"
        );

        return label;
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(
            String key
    ) {

        switch (key) {

            case "Dashboard":

                HomeStage.homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Explore":

                HomeStage.homeStage.setScene(
                        new ExploreView()
                                .getExploreViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "My Bookings":

                HomeStage.homeStage.setScene(
                        new MyBookingsView()
                                .getMyBookingsViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Marketplace":

                HomeStage.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Chat":

                HomeStage.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Map":

                // Already on Map.
                break;

            case "AI Assistant":

                HomeStage.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

         

            case "Support":

                HomeStage.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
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
            Runnable callBackScene
    ) {

        if (callBackScene != null) {

            callBackScene.run();
        }
    }

    // =========================================================
    // SIMPLE MAP PLACEHOLDER
    // =========================================================
    //
    // Temporary UI container.
    // Later this can be replaced by an actual map component
    // without changing the rest of MapView.
    //

    private static class StackPanePlaceholder
            extends javafx.scene.layout.StackPane {

        StackPanePlaceholder() {
            super();
        }
    }
}
