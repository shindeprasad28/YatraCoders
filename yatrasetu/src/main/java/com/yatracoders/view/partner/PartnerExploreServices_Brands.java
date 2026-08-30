package com.yatracoders.view.partner;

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
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class PartnerExploreServices_Brands {


private Scene scene;

// =========================================================
// EXPLORE SCENE
// =========================================================

public Scene getExploreViewScene(
        Runnable callBackScene
) {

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
                            "Partner",
                            "Explore Organizer & Brand"
                    )
    );

    // =====================================================
    // TOP BAR
    // =====================================================

    pageRoot.setTop(
            new TopBar()
                    .createTopBar(
                            sceneHolder,
                            "Explore Organizers & Brands",
                            "Discover organizers and brands for collaboration"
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

    javafx.scene.layout.HBox searchBox =
            new javafx.scene.layout.HBox(10);

    searchBox.setAlignment(
            Pos.CENTER_LEFT
    );

    TextField search =
            new TextField();

    search.setPromptText(
            "Search organizers and brands..."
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

    javafx.scene.layout.HBox filters =
            new javafx.scene.layout.HBox(10);

    filters.setAlignment(
            Pos.CENTER_LEFT
    );

    filters.getChildren().addAll(
            chip("All"),
            chip("Organizers"),
            chip("Brands"),
            chip("Adventure"),
            chip("Trekking"),
            chip("Travel Gear")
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
                    "Popular Organizers & Brands",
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

    // =====================================================
    // ORGANIZERS
    // =====================================================

    cards.getChildren().add(
            createProfileCard(
                    "/assets/images/adventure_service.jpeg",
                    "ORGANIZER",
                    "Sahyadri Trekkers",
                    "Nashik",
                    "Adventure & Trekking",
                    "Trekking",
                    "Organizer"
            )
    );

    cards.getChildren().add(
            createProfileCard(
                    "/assets/images/transport.jpeg",
                    "ORGANIZER",
                    "Western Trails",
                    "Pune",
                    "Nature & Camping",
                    "Adventure Trips",
                    "Organizer"
            )
    );

    // =====================================================
    // BRANDS
    // =====================================================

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
                    "/assets/images/trailpro.jpeg",
                    "BRAND",
                    "TrailPro",
                    "Pune",
                    "Adventure Equipment",
                    "Adventure Gear",
                    "Brand"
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

    return ExploreCard.createCard(
            imagePath,
            badge,
            name,
            location,
            category,
            service,
            "View Profile",
            () -> openProfileView(
                    imagePath,
                    name,
                    type,
                    category,
                    location,
                    service,
                    () -> showCurrentScene()
            ),
            "Connect",
            () -> openProfileView(
                    imagePath,
                    name,
                    type,
                    category,
                    location,
                    service,
                    () -> showCurrentScene()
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
            "-fx-background-color:" +
                    Sidebar.CARD +
                    ";" +
                    "-fx-border-color:" +
                    Sidebar.BORDER +
                    ";" +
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
                    "/assets/images/adventure_service.jpeg",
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
                    "FEATURED ORGANIZER",
                    11,
                    Sidebar.GREEN_BRIGHT,
                    true
            );

    Label title =
            ExploreCard.label(
                    "Sahyadri Trekkers",
                    29,
                    Sidebar.WHITE,
                    true
            );

    Label desc =
            ExploreCard.label(
                    "Connect with an experienced adventure organizer for trekking, camping and travel collaborations.",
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
                    "/assets/images/adventure_service.jpeg",
                    "Sahyadri Trekkers",
                    "Organizer",
                    "Adventure & Trekking",
                    "Nashik",
                    "Trekking",
                    () -> showCurrentScene()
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
        String imagePath,
        String name,
        String type,
        String category,
        String location,
        String service,
        Runnable callback
) {

    if (Login.homeStage == null) {
        return;
    }

    String profileId =
            name.toLowerCase()
                    .replace(" ", "_");

    String description =
            service +
                    " solutions and collaboration opportunities for travel businesses.";

    Login.homeStage.setScene(
            new PartnerExploreProfileView()
                    .getPartnerExploreProfileViewScene(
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
// STYLES
// =========================================================

private String inputStyle() {

    return
            "-fx-background-color:" +
                    Sidebar.CARD +
                    ";" +
                    "-fx-background-radius:12;" +
                    "-fx-border-color:" +
                    Sidebar.BORDER +
                    ";" +
                    "-fx-border-radius:12;" +
                    "-fx-text-fill:" +
                    Sidebar.WHITE +
                    ";" +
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
                    new PartnerDashboard(key)
                            .getPartnerDashboardScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Services":

            Login.homeStage.setScene(
                    new PartnerServicesView()
                            .getPartnerServicesViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Explore Organizer & Brand":

            break;

        case "Chat":

            Login.homeStage.setScene(
                    new PartnerChatView()
                            .getPartnerChatViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Subscription":

            Login.homeStage.setScene(
                    new PartnerSubscriptionView()
                            .getPartnerSubscriptionViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Profile":

            Login.homeStage.setScene(
                    new PartnerProfileView()
                            .getPartnerProfileViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Notification":

            Login.homeStage.setScene(
                    new PartnerNotificationView()
                            .getPartnerNotificationViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Support":

            Login.homeStage.setScene(
                    new PartnerSupportView()
                            .getSupportViewScene(
                                    this::showCurrentScene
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
// SHOW CURRENT SCENE
// =========================================================

private void showCurrentScene() {

    if (
            Login.homeStage != null
                    &&
                    scene != null
    ) {

        Login.homeStage.setScene(
                scene
        );
    }
}


}
