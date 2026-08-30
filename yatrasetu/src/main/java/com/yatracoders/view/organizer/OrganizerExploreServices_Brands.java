package com.yatracoders.view.organizer;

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

public class OrganizerExploreServices_Brands {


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

    pageRoot.setLeft(
            new Sidebar()
                    .createSidebar(
                            sceneHolder,
                            "Organizer",
                            "Explore Services & Brands"
                    )
    );

    // =====================================================
    // TOP BAR
    // =====================================================

    pageRoot.setTop(
            new TopBar()
                    .createTopBar(
                            sceneHolder,
                            "Explore Services & Brands",
                            "Discover brands and services for your trips"
                    )
    );

    // =====================================================
    // CONTENT
    // =====================================================

    VBox root =
            createExploreContent();

    ScrollPane scrollPane =
            new ScrollPane(
                    root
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

    scrollPane.setStyle(
            "-fx-background-color:" +
                    Sidebar.BG +
                    ";" +
                    "-fx-background:" +
                    Sidebar.BG +
                    ";" +
                    "-fx-border-color:transparent;"
    );

    VBox contentWrapper =
            new VBox(
                    scrollPane
            );

    contentWrapper.setStyle(
            "-fx-background-color:" +
                    Sidebar.BG +
                    ";"
    );

    VBox.setVgrow(
            scrollPane,
            Priority.ALWAYS
    );

    pageRoot.setCenter(
            contentWrapper
    );

    // =====================================================
    // SCENE
    // =====================================================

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

    root.setFillWidth(
            true
    );

    root.setMinHeight(
            1000
    );

    root.setStyle(
            "-fx-background-color:" +
                    Sidebar.BG +
                    ";"
    );

    // =====================================================
    // SEARCH
    // =====================================================

    HBox searchBox =
            new HBox(10);

    searchBox.setAlignment(
            Pos.CENTER_LEFT
    );

    TextField search =
            new TextField();

    search.setPromptText(
            "Search brands, services, partners..."
    );

    search.setPrefHeight(
            46
    );

    search.setPrefWidth(
            520
    );

    search.setStyle(
            inputStyle()
    );

    Button searchButton =
            new Button(
                    "Search"
            );

    searchButton.setPrefHeight(
            46
    );

    searchButton.setPrefWidth(
            105
    );

    searchButton.setStyle(
            searchButtonStyle()
    );

    searchButton.setOnAction(
            e -> System.out.println(
                    "Searching: " +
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

    // =====================================================
    // FILTERS
    // =====================================================

    HBox filters =
            new HBox(10);

    filters.setAlignment(
            Pos.CENTER_LEFT
    );

    filters.getChildren().addAll(
            chip("All"),
            chip("Brands"),
            chip("Services"),
            chip("Travel Gear"),
            chip("Transport"),
            chip("Accommodation")
    );

    // =====================================================
    // FEATURED
    // =====================================================

    VBox featured =
            featuredProfile();

    // =====================================================
    // HEADING
    // =====================================================

    Label heading =
            ExploreCard.label(
                    "Popular Brands & Services",
                    22,
                    Sidebar.WHITE,
                    true
            );

    // =====================================================
    // COMMON CARDS
    // =====================================================

    FlowPane cards =
            new FlowPane();

    cards.setHgap(
            30
    );

    cards.setVgap(
            18
    );

    cards.setPrefWrapLength(
            900
    );

    cards.getChildren().add(
            createProfileCard(
                    "/assets/images/travel_brand.jpeg",
                    "BRAND",
                    "Mountain Gear Co.",
                    "Mumbai",
                    "Outdoor Travel Brand",
                    "Travel Gear",
                    "Brand"
            )
    );

    cards.getChildren().add(
            createProfileCard(
                    "/assets/images/transport.jpeg",
                    "SERVICE",
                    "Western Trails",
                    "Pune",
                    "Travel Service",
                    "Transport",
                    "Service"
            )
    );

    cards.getChildren().add(
            createProfileCard(
                    "/assets/images/trailpro.jpeg",
                    "BRAND",
                    "TrailPro",
                    "Pune",
                    "Outdoor Brand",
                    "Adventure Gear",
                    "Brand"
            )
    );

    cards.getChildren().add(
            createProfileCard(
                    "/assets/images/adventure_service.jpeg",
                    "SERVICE",
                    "Sahyadri Adventure",
                    "Nashik",
                    "Adventure Service",
                    "Trekking Support",
                    "Service"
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
// COMMON PROFILE CARD
// =========================================================

private VBox createProfileCard(
        String imagePath,
        String badge,
        String name,
        String location,
        String category,
        String service,
        String type
) {

    String profileId =
            createProfileId(
                    type,
                    name
            );

    String description =
            createDescription(
                    name,
                    type,
                    category,
                    service
            );

    return ExploreCard.createCard(
            imagePath,
            badge,
            name,
            location,
            category,
            service,

            "View Profile",

            () -> openProfileView(
                    profileId,
                    name,
                    type,
                    category,
                    location,
                    description,
                    () -> showExploreScene()
            ),

            "Connect",

            () -> openProfileView(
                    profileId,
                    name,
                    type,
                    category,
                    location,
                    description,
                    () -> showExploreScene()
            )
    );
}

// =========================================================
// FILTER CHIP
// =========================================================

private Label chip(
        String text
) {

    Label label =
            ExploreCard.label(
                    text,
                    12,
                    Sidebar.TEXT,
                    true
            );

    label.setPadding(
            new Insets(
                    11,
                    18,
                    11,
                    18
            )
    );

    label.setStyle(
            "-fx-background-color:#0B241B;" +
                    "-fx-border-color:#164B38;" +
                    "-fx-border-radius:20;" +
                    "-fx-background-radius:20;" +
                    "-fx-cursor:hand;" +
                    "-fx-text-fill:" +
                    Sidebar.TEXT +
                    ";"
    );

    return label;
}

// =========================================================
// FEATURED PROFILE
// =========================================================

private VBox featuredProfile() {

    VBox box =
            new VBox();

    box.setPrefHeight(
            260
    );

    ImageView image =
            ExploreCard.loadImage(
                    "/assets/images/travel_brand.jpeg",
                    1000,
                    260
            );

    StackPane imagePane =
            new StackPane();

    imagePane.setPrefHeight(
            260
    );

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
                    "FEATURED BRAND",
                    11,
                    Sidebar.GREEN,
                    true
            );

    Label title =
            ExploreCard.label(
                    "Mountain Gear Co.",
                    29,
                    Sidebar.WHITE,
                    true
            );

    Label desc =
            ExploreCard.label(
                    "Outdoor travel gear and trekking essentials for adventure trips.",
                    13,
                    Sidebar.TEXT,
                    false
            );

    Button button =
            ExploreCard.createPrimaryButton(
                    "View Profile  →"
            );

    button.setOnAction(
            e -> openProfileView(
                    "brand_mountain_gear_co",
                    "Mountain Gear Co.",
                    "Brand",
                    "Outdoor Travel Brand",
                    "Mumbai",
                    "Outdoor travel gear and trekking essentials for adventure trips.",
                    () -> showExploreScene()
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
                    "-fx-border-width:1;" +
                    "-fx-border-radius:18;" +
                    "-fx-background-radius:18;"
    );

    return box;
}

// =========================================================
// OPEN PROFILE
// =========================================================

private void openProfileView(
        String profileId,
        String name,
        String type,
        String category,
        String location,
        String description,
        Runnable callback
) {

    if (Login.homeStage == null) {
        return;
    }

    OrganizerExploreProfileView profileView =
            new OrganizerExploreProfileView();

    Login.homeStage.setScene(
            profileView.getOrganizerExploreProfileViewScene(
                    profileId,
                    name,
                    type,
                    category,
                    location,
                    description,
                    callback
            )
    );
}

// =========================================================
// CREATE PROFILE ID
// =========================================================

private String createProfileId(
        String type,
        String name
) {

    String safeType =
            type == null
                    ? "profile"
                    : type
                            .trim()
                            .toLowerCase()
                            .replaceAll(
                                    "[^a-z0-9]+",
                                    "_"
                            );

    String safeName =
            name == null
                    ? "unknown"
                    : name
                            .trim()
                            .toLowerCase()
                            .replaceAll(
                                    "[^a-z0-9]+",
                                    "_"
                            );

    return safeType +
            "_" +
            safeName;
}

// =========================================================
// CREATE DESCRIPTION
// =========================================================

private String createDescription(
        String name,
        String type,
        String category,
        String service
) {

    String safeName =
            name == null || name.trim().isEmpty()
                    ? "This profile"
                    : name.trim();

    String safeType =
            type == null || type.trim().isEmpty()
                    ? "travel"
                    : type.trim().toLowerCase();

    String safeCategory =
            category == null || category.trim().isEmpty()
                    ? "travel solutions"
                    : category.trim();

    String safeService =
            service == null || service.trim().isEmpty()
                    ? "travel services"
                    : service.trim();

    return safeName +
            " is a " +
            safeType +
            " offering " +
            safeCategory +
            " with a focus on " +
            safeService +
            " and collaboration opportunities.";
}

// =========================================================
// SHOW EXPLORE SCENE
// =========================================================

private void showExploreScene() {

    if (Login.homeStage != null && scene != null) {
        Login.homeStage.setScene(scene);
        return;
    }

    if (callBackScene != null) {
        callBackScene.run();
    }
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

private String searchButtonStyle() {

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

        case "Dashboard":

            Login.homeStage.setScene(
                    new OrganizerDashboard(key)
                            .getOrganizerDashboardScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Trips":

            Login.homeStage.setScene(
                    new OrganizerTripsView()
                            .getOrganizerTripsViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Explore Services & Brands":

            break;

        case "Chat":

            Login.homeStage.setScene(
                    new OrganizerChatView()
                            .getOrganizerChatViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Subscription":

            Login.homeStage.setScene(
                    new OrganizerSubscriptionView()
                            .getOrganizerSubscriptionViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Profile":

            Login.homeStage.setScene(
                    new OrganizerProfileView()
                            .getOrganizerProfileViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Notification":

            Login.homeStage.setScene(
                    new OrganizerNotificationView()
                            .getOrganizerNotificationViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Support":

            Login.homeStage.setScene(
                    new OrganizerSupportView()
                            .getSupportViewScene(
                                    this::showExploreScene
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


}
