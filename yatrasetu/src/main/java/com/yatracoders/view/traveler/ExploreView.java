package com.yatracoders.view.traveler;

import com.yatracoders.view.Login;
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

public class ExploreView {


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
                    1400,
                    850
            );

    return scene;
}

// =========================================================
// EXPLORE CONTENT
// =========================================================

private VBox createExploreContent() {

    VBox root =
            new VBox(25);

    root.setPadding(
            new Insets(
                    5,
                    10,
                    40,
                    10
            )
    );

    root.setFillWidth(true);

    root.setMinHeight(1000);

    root.setStyle(
            "-fx-background-color:" +
                    Sidebar.BG +
                    ";"
    );

    HBox searchBox =
            new HBox(10);

    searchBox.setAlignment(
            Pos.CENTER_LEFT
    );

    TextField search =
            new TextField();

    search.setPromptText(
            "Search treks, tours, destinations..."
    );

    search.setPrefHeight(46);

    search.setPrefWidth(520);

    search.setStyle(
            inputStyle()
    );

    Button searchButton =
            new Button(
                    "Search"
            );

    searchButton.setPrefHeight(46);

    searchButton.setPrefWidth(105);

    searchButton.setStyle(
            primarySearchButtonStyle()
    );

    searchButton.setOnAction(
            e -> System.out.println(
                    "Searching for: " +
                            search.getText()
                                    .trim()
            )
    );

    search.setOnAction(
            e -> searchButton.fire()
    );

    searchBox.getChildren().addAll(
            search,
            searchButton
    );

    HBox filters =
            new HBox(10);

    filters.setAlignment(
            Pos.CENTER_LEFT
    );

    filters.getChildren().addAll(
            chip("All"),
            chip("Treks"),
            chip("Tours"),
            chip("Camping"),
            chip("Weekend"),
            chip("Monsoon")
    );

    VBox featured =
            featuredTrip();

    Label heading =
            ExploreCard.label(
                    "Popular Adventures",
                    22,
                    Sidebar.WHITE,
                    true
            );

    FlowPane cards =
            new FlowPane();

    cards.setHgap(30);

    cards.setVgap(18);

    cards.setPrefWrapLength(900);

    // =====================================================
    // COMMON CARDS
    // =====================================================

    cards.getChildren().add(
            createTripCard(
                    "/assets/images/rajmachi.jpeg",
                    "FEATURED TREK",
                    "Rajmachi Night Trek",
                    "Lonavala",
                    "₹1,499",
                    "2 Days",
                    "Sahyadri Trails",
                    "Organizer"
            )
    );

    cards.getChildren().add(
            createTripCard(
                    "/assets/images/harihar.jpeg",
                    "TREK",
                    "Harihar Fort Trek",
                    "Nashik",
                    "₹1,299",
                    "1 Day",
                    "Nashik Adventure",
                    "Organizer"
            )
    );

    cards.getChildren().add(
            createTripCard(
                    "/assets/images/konkan.jpeg",
                    "CAMPING",
                    "Konkan Coastal Camp",
                    "Konkan",
                    "₹2,199",
                    "3 Days",
                    "Konkan Explorers",
                    "Organizer"
            )
    );

    cards.getChildren().add(
            createTripCard(
                    "/assets/images/goa_image.jpeg",
                    "TOUR",
                    "Goa Beach",
                    "Goa",
                    "₹10,000",
                    "10 Days",
                    "Sky Venture",
                    "Organizer"
            )
    );

    root.getChildren().addAll(
            searchBox,
            filters,
            featured,
            heading,
            cards
    );

    return root;
}

// =========================================================
// COMMON TRIP CARD
// =========================================================

private VBox createTripCard(
        String imagePath,
        String badge,
        String name,
        String location,
        String price,
        String duration,
        String organizerName,
        String organizerType
) {

    return ExploreCard.createCard(
            imagePath,
            badge,
            name,
            location,
            price,
            duration,
            "View Details",
            () -> openTripDetails(
                    imagePath,
                    name,
                    location,
                    price,
                    duration,
                    organizerName,
                    organizerType
            ),
            "View Profile",
            () -> openOrganizerProfile(
                    organizerName,
                    organizerType,
                    name
            )
    );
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
// FEATURED TRIP
// =========================================================

private VBox featuredTrip() {

    VBox box =
            new VBox();

    box.setPrefHeight(260);

    ImageView image =
            ExploreCard.loadImage(
                    "/assets/images/rajmachi.jpeg",
                    1000,
                    260
            );

    StackPane imagePane =
            new StackPane();

    imagePane.setPrefHeight(260);

    image.fitWidthProperty().bind(
            imagePane.widthProperty()
    );

    image.fitHeightProperty().bind(
            imagePane.heightProperty()
    );

    Region overlay =
            new Region();

    overlay.setStyle(
            "-fx-background-color:rgba(0,0,0,0.48);"
    );

    overlay.setMaxSize(
            Double.MAX_VALUE,
            Double.MAX_VALUE
    );

    VBox text =
            new VBox(9);

    text.setPadding(
            new Insets(28)
    );

    text.setAlignment(
            Pos.BOTTOM_LEFT
    );

    Label tag =
            ExploreCard.label(
                    "FEATURED ADVENTURE",
                    11,
                    Sidebar.GREEN,
                    true
            );

    Label title =
            ExploreCard.label(
                    "Rajmachi Night Trek",
                    29,
                    Sidebar.WHITE,
                    true
            );

    Label desc =
            ExploreCard.label(
                    "A misty night adventure through the Sahyadri ranges.",
                    13,
                    Sidebar.TEXT,
                    false
            );

    Button button =
            ExploreCard.createPrimaryButton(
                    "View Adventure  →"
            );

    button.setOnAction(
            e -> openTripDetails(
                    "/assets/images/rajmachi.jpeg",
                    "Rajmachi Night Trek",
                    "Lonavala",
                    "₹1,499",
                    "2 Days",
                    "Sahyadri Trails",
                    "Organizer"
            )
    );

    text.getChildren().addAll(
            tag,
            title,
            desc,
            button
    );

    imagePane.getChildren().addAll(
            image,
            overlay,
            text
    );

    StackPane.setAlignment(
            text,
            Pos.BOTTOM_LEFT
    );

    box.getChildren().add(
            imagePane
    );

    box.setStyle(
            "-fx-background-color:" +
                    Sidebar.CARD +
                    ";" +
                    "-fx-border-color:" +
                    Sidebar.BORDER +
                    ";" +
                    "-fx-border-radius:18;" +
                    "-fx-background-radius:18;"
    );

    return box;
}

// =========================================================
// OPEN TRIP DETAILS
// =========================================================

private void openTripDetails(
        String imagePath,
        String tripName,
        String location,
        String price,
        String duration,
        String organizerName,
        String organizerType
) {

    if (Login.homeStage == null) {
        return;
    }

    Login.homeStage.setScene(
            new TripDetailsView()
                    .getTripDetailsViewScene(
                            imagePath,
                            tripName,
                            location,
                            price,
                            duration,
                            organizerName,
                            organizerType,
                            () -> Login.homeStage.setScene(
                                    scene
                            )
                    )
    );
}

// =========================================================
// OPEN ORGANIZER PROFILE
// =========================================================

private void openOrganizerProfile(
        String organizerName,
        String organizerType,
        String tripName
) {

    if (Login.homeStage == null) {
        return;
    }

    TravelerPublicProfileView profileView =
            new TravelerPublicProfileView(
                    organizerName,
                    organizerType,
                    tripName,
                    () -> Login.homeStage.setScene(
                            scene
                    )
            );

    Login.homeStage.setScene(
            profileView.getScene()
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

    if (Login.homeStage == null) {
        return;
    }

    switch (key) {

        case "Dashboard" ->
                Login.homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

        case "Explore" -> {
        }

        case "My Bookings" ->
                Login.homeStage.setScene(
                        new MyBookingsView()
                                .getMyBookingsViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

        case "Marketplace" ->
                Login.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

        case "Chat" ->
                Login.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

        case "Map" ->
                Login.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

        case "AI Assistant" ->
                Login.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

        case "Support" ->
                Login.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

        case "Profile" ->
                Login.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        () -> Login.homeStage.setScene(scene)
                                )
                );

        case "Notification" ->
                Login.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        () -> Login.homeStage.setScene(scene)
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
