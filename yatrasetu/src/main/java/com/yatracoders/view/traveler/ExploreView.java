package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.dao.TripDao;
import com.yatracoders.model.Trip;
import com.yatracoders.view.common.ExploreCard;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.ArrayList;

public class ExploreView {

private final TripDao tripDao = new TripDao();
private Scene scene;

private Runnable callBackScene;

// =========================================================
// EXPLORE SCENE
// =========================================================

public Scene getExploreViewScene(
        Runnable callBackScene
) {

    this.callBackScene =
            callBackScene;

    Sidebar.SceneHolder sceneHolder =
            new Sidebar.SceneHolder();

    sceneHolder.setNavigator(
            this::navigate
    );

    BorderPane pageRoot =
            new BorderPane();

    pageRoot.setStyle(
            "-fx-background-color:" +
                    Sidebar.BG +
                    ";"
    );

    pageRoot.setLeft(
            new Sidebar()
                    .createSidebar(
                            sceneHolder,
                            "Traveler",
                            "Explore"
                    )
    );

    pageRoot.setTop(
            new TopBar()
                    .createTopBar(
                            sceneHolder,
                            "Explore",
                            "Trips, tours, treks and adventure experiences"
                    )
    );

    VBox contentWrapper =
            new VBox();

    contentWrapper.setFillWidth(true);

    contentWrapper.setMaxWidth(
            Double.MAX_VALUE
    );

    contentWrapper.setMaxHeight(
            Double.MAX_VALUE
    );

    contentWrapper.setStyle(
            "-fx-background-color:" +
                    Sidebar.BG +
                    ";"
    );

    VBox root =
            createExploreContent();

    ScrollPane scrollPane =
            new ScrollPane(
                    root
            );

    scrollPane.setFitToWidth(true);

    scrollPane.setFitToHeight(false);

    scrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
    );

    scrollPane.setVbarPolicy(
            ScrollPane.ScrollBarPolicy.AS_NEEDED
    );

    scrollPane.setPannable(true);

    scrollPane.setStyle(
            "-fx-background-color:" +
                    Sidebar.BG +
                    ";" +
                    "-fx-background:" +
                    Sidebar.BG +
                    ";" +
                    "-fx-border-color:transparent;"
    );

    VBox.setVgrow(
            scrollPane,
            Priority.ALWAYS
    );

    contentWrapper.getChildren().add(
            scrollPane
    );

    pageRoot.setCenter(
            contentWrapper
    );

    scene =
            new Scene(
                    pageRoot,
                   HomeStage.homeStage.getWidth(),
                    HomeStage.homeStage.getHeight()
            );

    return scene;
}

// =========================================================
// EXPLORE CONTENT
// =========================================================

private VBox createExploreContent() {

    VBox root = new VBox(25);

    root.setPadding(new Insets(5, 10, 40, 10));
    root.setFillWidth(true);
    root.setMaxWidth(Double.MAX_VALUE);
    root.setMinHeight(1000);
    root.setStyle("-fx-background-color:" + Sidebar.BG + ";");

    HBox searchBox = new HBox(10);
    searchBox.setAlignment(Pos.CENTER_LEFT);

    TextField search = new TextField();
    search.setPromptText("Search treks, tours, destinations...");
    search.setPrefHeight(46);
    search.setPrefWidth(520);
    search.setStyle(inputStyle());

    Button searchButton = new Button("Search");
    searchButton.setPrefHeight(46);
    searchButton.setPrefWidth(105);
    searchButton.setStyle(primarySearchButtonStyle());

    HBox filters = new HBox(10);
    filters.setAlignment(Pos.CENTER_LEFT);

    Label all = chip("All");
    Label treks = chip("Treks");
    Label tours = chip("Tours");
    Label camping = chip("Camping");
    Label weekend = chip("Weekend");
    Label monsoon = chip("Monsoon");

    filters.getChildren().addAll(all, treks, tours, camping, weekend, monsoon);

    Label heading = ExploreCard.label(
            "Popular Adventures", 22, Sidebar.WHITE, true);

    FlowPane cards = new FlowPane();
    cards.setHgap(30);
    cards.setVgap(18);
    cards.setPrefWrapLength(900);

    Runnable refresh = () -> {
        String query = search.getText() == null
                ? ""
                : search.getText().trim().toLowerCase();

        String activeType = getActiveFilter(
                all, treks, tours, camping, weekend, monsoon);

        cards.getChildren().clear();

        List<Trip> trips = tripDao.getPublishedTrips();

        for (Trip trip : trips) {
            if (!matchesSearch(trip, query)
                    || !matchesFilter(trip, activeType)) {
                continue;
            }

            cards.getChildren().add(createTripCard(trip));
        }

        if (cards.getChildren().isEmpty()) {
            Label empty = ExploreCard.label(
                    trips.isEmpty()
                            ? "No published trips are available yet."
                            : "No trips match your search or filter.",
                    14,
                    Sidebar.MUTED,
                    false);
            empty.setPadding(new Insets(20, 0, 20, 0));
            cards.getChildren().add(empty);
        }
    };

    searchButton.setOnAction(e -> refresh.run());
    search.setOnAction(e -> refresh.run());

    Label[] filterLabels = {
            all, treks, tours, camping, weekend, monsoon
    };

    for (Label filter : filterLabels) {
        filter.setOnMouseClicked(e -> {
            for (Label other : filterLabels) {
                setFilterActive(other, false);
            }
            setFilterActive(filter, true);
            refresh.run();
        });
    }

    setFilterActive(all, true);

    VBox featured = createDynamicFeaturedTrip();

    searchBox.getChildren().addAll(search, searchButton);

    root.getChildren().addAll(
            searchBox,
            filters,
            featured,
            heading,
            cards
    );

    refresh.run();

    return root;
}

private VBox createDynamicFeaturedTrip() {

    List<Trip> trips = tripDao.getPublishedTrips();

    if (trips.isEmpty()) {
        VBox empty = new VBox();
        empty.setPrefHeight(140);
        empty.setAlignment(Pos.CENTER_LEFT);
        empty.setPadding(new Insets(25));
        empty.setStyle(
                "-fx-background-color:" + Sidebar.CARD + ";" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:18;" +
                "-fx-background-radius:18;"
        );
        empty.getChildren().add(
                ExploreCard.label(
                        "Publish a trip to feature it here.",
                        14,
                        Sidebar.MUTED,
                        false
                )
        );
        return empty;
    }

    return featuredTrip(trips.get(0));
}

private VBox featuredTrip(Trip trip) {

    VBox box = new VBox();
    box.setPrefHeight(260);

    String imagePath = firstImage(trip);

    ImageView image = ExploreCard.loadImage(
            imagePath, 1000, 260);

    StackPane imagePane = new StackPane();
    imagePane.setPrefHeight(260);

    image.fitWidthProperty().bind(imagePane.widthProperty());
    image.fitHeightProperty().bind(imagePane.heightProperty());

    Region overlay = new Region();
    overlay.setStyle("-fx-background-color:rgba(0,0,0,0.48);");
    overlay.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

    VBox text = new VBox(9);
    text.setPadding(new Insets(28));
    text.setAlignment(Pos.BOTTOM_LEFT);

    Label tag = ExploreCard.label(
            safe(trip.getTripType(), "ADVENTURE").toUpperCase(),
            11, Sidebar.GREEN, true);

    Label title = ExploreCard.label(
            safe(trip.getTripName(), "Trip"),
            29, Sidebar.WHITE, true);

    Label desc = ExploreCard.label(
            safe(trip.getDescription(),
                    "Adventure experience provided by the organizer."),
            13, Sidebar.TEXT, false);
    desc.setWrapText(true);

    Button button = ExploreCard.createPrimaryButton(
            "View Adventure  →");

    button.setOnAction(e -> openTripDetails(trip));

    text.getChildren().addAll(tag, title, desc, button);

    imagePane.getChildren().addAll(image, overlay, text);
    StackPane.setAlignment(text, Pos.BOTTOM_LEFT);

    box.getChildren().add(imagePane);

    box.setStyle(
            "-fx-background-color:" + Sidebar.CARD + ";" +
            "-fx-border-color:" + Sidebar.BORDER + ";" +
            "-fx-border-radius:18;" +
            "-fx-background-radius:18;"
    );

    return box;
}

// =========================================================
// COMMON TRIP CARD
// =========================================================

private VBox createTripCard(Trip trip) {

    return ExploreCard.createCard(
            validTripImages(trip),
            safe(trip.getTripType(), "ADVENTURE").toUpperCase(),
            safe(trip.getTripName(), "Untitled Trip"),
            safe(trip.getLocation(), "Location not specified"),
            formatPrice(trip.getPrice()),
            safe(trip.getDuration(), "Duration not specified"),
            "View Details",
            () -> openTripDetails(trip),
            "View Profile",
            () -> openOrganizerProfile(trip)
    );
}

private List<String> validTripImages(Trip trip) {

    List<String> images = new ArrayList<>();

    if (trip != null && trip.getImageUrls() != null) {
        for (String url : trip.getImageUrls()) {
            if (url != null && !url.trim().isEmpty()) {
                images.add(url.trim());
            }
        }
    }

    return images;
}

private String firstImage(Trip trip) {

    if (trip != null
            && trip.getImageUrls() != null
            && !trip.getImageUrls().isEmpty()) {

        for (String url : trip.getImageUrls()) {
            if (url != null && !url.trim().isEmpty()) {
                return url.trim();
            }
        }
    }

    return "/assets/images/rajmachi.jpeg";
}

private boolean matchesSearch(Trip trip, String query) {

    if (query == null || query.isEmpty()) {
        return true;
    }

    String searchable =
            safe(trip.getTripName(), "") + " " +
            safe(trip.getLocation(), "") + " " +
            safe(trip.getTripType(), "") + " " +
            safe(trip.getDescription(), "") + " " +
            safe(trip.getOrganizerName(), "");

    return searchable.toLowerCase().contains(query);
}

private boolean matchesFilter(Trip trip, String filter) {

    if ("All".equals(filter)) {
        return true;
    }

    String type = safe(trip.getTripType(), "").toLowerCase();

    switch (filter) {
        case "Treks":
            return type.contains("trek");
        case "Tours":
            return type.contains("tour");
        case "Camping":
            return type.contains("camp");
        case "Weekend":
            return safe(trip.getDuration(), "")
                    .toLowerCase()
                    .contains("2")
                    || safe(trip.getDuration(), "")
                    .toLowerCase()
                    .contains("3");
        case "Monsoon":
            return type.contains("monsoon")
                    || safe(trip.getDescription(), "")
                    .toLowerCase()
                    .contains("monsoon");
        default:
            return true;
    }
}

private String getActiveFilter(Label... labels) {

    for (Label label : labels) {
        if (label.getStyle().contains("background-color:#163B27")) {
            return label.getText();
        }
    }

    return "All";
}

private void setFilterActive(Label label, boolean active) {

    label.setStyle(
            active
                    ? "-fx-background-color:#163B27;" +
                      "-fx-border-color:#39E86A;" +
                      "-fx-border-radius:20;" +
                      "-fx-background-radius:20;" +
                      "-fx-cursor:hand;" +
                      "-fx-text-fill:" + Sidebar.WHITE + ";"
                    : "-fx-background-color:#0B241B;" +
                      "-fx-border-color:#164B38;" +
                      "-fx-border-radius:20;" +
                      "-fx-background-radius:20;" +
                      "-fx-cursor:hand;" +
                      "-fx-text-fill:" + Sidebar.TEXT + ";"
    );
}

private String formatPrice(double price) {
    return String.format(java.util.Locale.US, "₹%,.2f", price);
}

private String safe(String value, String fallback) {
    return value == null || value.trim().isEmpty()
            ? fallback
            : value.trim();
}

// =========================================================
// FILTER CHIP
// =========================================================

private Label chip(
        String text
) {

    Label chip =
            ExploreCard.label(
                    text,
                    12,
                    Sidebar.TEXT,
                    true
            );

    chip.setPadding(
            new Insets(
                    11,
                    18,
                    11,
                    18
            )
    );

    chip.setStyle(
            "-fx-background-color:#0B241B;" +
                    "-fx-border-color:#164B38;" +
                    "-fx-border-radius:20;" +
                    "-fx-background-radius:20;" +
                    "-fx-cursor:hand;" +
                    "-fx-text-fill:" +
                    Sidebar.TEXT +
                    ";"
    );

    return chip;
}

// =========================================================
// OPEN TRIP DETAILS
// =========================================================

private void openTripDetails(Trip trip) {

    if (HomeStage.homeStage == null || trip == null) {
        return;
    }

    HomeStage.homeStage.setScene(
            new TripDetailsView()
                    .getTripDetailsViewScene(
                            trip,
                            () -> HomeStage.homeStage.setScene(scene)
                    )
    );
}

private void openOrganizerProfile(Trip trip) {

    if (HomeStage.homeStage == null || trip == null) {
        return;
    }

    HomeStage.homeStage.setScene(
            new OrganizerProfileView(
                    trip.getOrganizerUid(),
                    trip.getOrganizerName(),
                    "Organizer",
                    safe(trip.getTripType(), "Travel Organizer"),
                    safe(trip.getLocation(), "Not specified"),
                    safe(trip.getDescription(),
                            "No organizer description available."),
                    "Trip organizer • " +
                            safe(trip.getDifficulty(), "Adventure experiences"),
                    () -> HomeStage.homeStage.setScene(scene)
            ).getOrganizerProfileViewScene()
    );
}

// =========================================================
// STYLES
// =========================================================

private String inputStyle() {

    return
            "-fx-background-color:#0B241B;" +
                    "-fx-background-radius:12;" +
                    "-fx-border-color:#164B38;" +
                    "-fx-border-radius:12;" +
                    "-fx-text-fill:#F5F4EE;" +
                    "-fx-prompt-text-fill:#71847B;" +
                    "-fx-padding:0 16;" +
                    "-fx-font-size:13px;";
}

private String primarySearchButtonStyle() {

    return
            "-fx-background-color:" +
                    Sidebar.ORANGE +
                    ";" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:13px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:12;" +
                    "-fx-padding:0 18;" +
                    "-fx-cursor:hand;";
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

        case "Dashboard" ->
                HomeStage.homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

        case "Explore" -> {
        }

        case "My Bookings" ->
                HomeStage.homeStage.setScene(
                        new MyBookingsView()
                                .getMyBookingsViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

        case "Marketplace" ->
                HomeStage.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

        case "Chat" ->
                HomeStage.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

        case "Map" ->
                HomeStage.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

        case "AI Assistant" ->
                HomeStage.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

        case "Support" ->
                HomeStage.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

        case "Profile" ->
                HomeStage.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

        case "Notification" ->
                HomeStage.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

        case "Logout" ->
                 Login.logout();

        default ->
                System.out.println(
                        "Unknown Explore navigation key: " + key
                );
    }
}

public void back(
        Runnable callBackScene
) {

    if (callBackScene != null) {
        callBackScene.run();
    }
}


}
