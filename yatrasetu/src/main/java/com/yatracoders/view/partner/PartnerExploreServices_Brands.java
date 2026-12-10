package com.yatracoders.view.partner;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.dao.OrganizerDao;
import com.yatracoders.dao.BrandDao;
import com.yatracoders.model.Organizer;
import com.yatracoders.model.Brand;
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
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class PartnerExploreServices_Brands {


private Scene scene;
private final OrganizerDao organizerDao = new OrganizerDao();
private final BrandDao brandDao = new BrandDao();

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
                    HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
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
    // =====================================================
    // FIRESTORE PROFILE CARDS
    // =====================================================

    FlowPane cards = new FlowPane();
    cards.setHgap(30);
    cards.setVgap(18);
    cards.setPrefWrapLength(900);

    loadOrganizerCards(cards);
    loadBrandCards(cards);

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
        String type,
        String profileId,
        String description
) {
    return ExploreCard.createCard(
            imagePath, badge, name, location, category, service,
            "View Profile",
            () -> openProfileView(imagePath, name, type, category, location,
                    description, profileId, this::showCurrentScene),
            "Connect",
            () -> openProfileView(imagePath, name, type, category, location,
                    description, profileId, this::showCurrentScene)
    );
}

// =========================================================
// FIRESTORE PROFILE LOADING
// =========================================================

private void loadOrganizerCards(FlowPane cards) {
    java.util.List<Organizer> organizers = organizerDao.getAllApprovedOrganizers();

    if (organizers == null || organizers.isEmpty()) {
        cards.getChildren().add(emptyMessage("No organizer profiles found in Firestore."));
        return;
    }

    for (Organizer organizer : organizers) {
        if (organizer == null || isBlank(organizer.getUid())) continue;

        String name = firstNonBlank(organizer.getOrganizationName(),
                organizer.getOwnerName(), "Organizer");
        String location = firstNonBlank(organizer.getLocation(), "Location not specified");
        String category = firstNonBlank(organizer.getSpecialization(),
                organizer.getOrganizationType(), "Travel Organizer");
        String service = buildOrganizerServiceText(organizer);
        String image = firstNonBlank(organizer.getProfileImageUrl(),
                "/assets/images/adventure_service.jpeg");

        cards.getChildren().add(createProfileCard(
                image, "ORGANIZER", name, location, category, service,
                "Organizer", organizer.getUid(),
                firstNonBlank(organizer.getBio(), service)));
    }
}

private void loadBrandCards(FlowPane cards) {
    java.util.List<Brand> brands = brandDao.getAllAvailable();
    if (brands == null || brands.isEmpty()) return;

    for (Brand brand : brands) {
        if (brand == null || isBlank(brand.getUid())) continue;

        String name = firstNonBlank(brand.getBusinessName(),
                brand.getContactName(), "Brand");
        String location = firstNonBlank(brand.getLocation(), "Location not specified");
        String category = firstNonBlank(brand.getIndustry(), "Travel Brand");
        String service = firstNonBlank(brand.getDescription(),
                category + " collaboration");
        String image = firstNonBlank(brand.getProfileImageUrl(),
                "/assets/images/travel_brand.jpeg");

        cards.getChildren().add(createProfileCard(
                image, "BRAND", name, location, category, service,
                "Brand", brand.getUid(), service));
    }
}

private String buildOrganizerServiceText(Organizer organizer) {
    String specialization = firstNonBlank(organizer.getSpecialization(),
            organizer.getOrganizationType(), "Travel services");
    String experience = firstNonBlank(organizer.getExperience(), "");
    return experience.isEmpty() ? specialization : specialization + " • " + experience;
}

private Label emptyMessage(String text) {
    Label label = ExploreCard.label(text, 13, Sidebar.MUTED, false);
    label.setPadding(new Insets(20));
    return label;
}

private boolean isBlank(String value) {
    return value == null || value.trim().isEmpty();
}

private String firstNonBlank(String... values) {
    if (values != null) {
        for (String value : values) {
            if (!isBlank(value)) return value.trim();
        }
    }
    return "";
}

// =========================================================
// FILTER CHIP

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

    VBox hero = new VBox();
    hero.setPrefHeight(300);
    hero.setMaxWidth(Double.MAX_VALUE);

    StackPane banner = new StackPane();
    banner.setPrefHeight(300);
    banner.setMaxWidth(Double.MAX_VALUE);

    banner.setStyle(
            "-fx-background-color:" + Sidebar.CARD +
                    ";-fx-background-radius:28;" +
                    "-fx-border-color:" + Sidebar.BORDER +
                    ";-fx-border-width:1;" +
                    "-fx-border-radius:28;");

    // Brands + Travel Partners + Organizers collaboration banner
    ImageView background = ExploreCard.loadImage(
            "/assets/images/travel_partners_banner.png",
            1250,
            300);

    background.setPreserveRatio(false);
    background.setOpacity(1.0);

//     background.fitWidthProperty().bind(
//             banner.widthProperty());

//     background.fitHeightProperty().bind(
//             banner.heightProperty());

    Rectangle imageClip = new Rectangle();

    imageClip.widthProperty().bind(
            banner.widthProperty());

    imageClip.heightProperty().bind(
            banner.heightProperty());

    imageClip.setArcWidth(56);
    imageClip.setArcHeight(56);

    background.setClip(imageClip);

    banner.getChildren().add(background);

    banner.setOnMouseEntered(event -> {
        banner.setScaleX(1.01);
        banner.setScaleY(1.01);
    });

    banner.setOnMouseExited(event -> {
        banner.setScaleX(1.0);
        banner.setScaleY(1.0);
    });

    hero.getChildren().add(banner);

    return hero;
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
        String description,
        String profileId,
        Runnable callback
) {
    if (HomeStage.homeStage == null || isBlank(profileId)) return;

    HomeStage.homeStage.setScene(
            new PartnerExploreProfileView()
                    .getPartnerExploreProfileViewScene(
                            profileId,
                            name,
                            type,
                            category,
                            location,
                            description,
                            imagePath,
                            callback
                    )
    );}

// =========================================================
// STYLES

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

    if (HomeStage.homeStage == null) {
        return;
    }

    switch (key) {

        case "Dashboard":

            HomeStage.homeStage.setScene(
                    new PartnerDashboard(key)
                            .getPartnerDashboardScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Services":

            HomeStage.homeStage.setScene(
                    new PartnerServicesView()
                            .getPartnerServicesViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Explore Organizer & Brand":
        case "Explore Services & Brands":
            HomeStage.homeStage.setScene(
                    new PartnerExploreServices_Brands()
                            .getExploreViewScene(this::showCurrentScene)
            );
            break;

        case "Chat":

            HomeStage.homeStage.setScene(
                    new PartnerChatView()
                            .getPartnerChatViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Subscription":

            HomeStage.homeStage.setScene(
                    new PartnerSubscriptionView()
                            .getPartnerSubscriptionViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Profile":

            HomeStage.homeStage.setScene(
                    new PartnerProfileView()
                            .getPartnerProfileViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Notification":

            HomeStage.homeStage.setScene(
                    new PartnerNotificationView()
                            .getPartnerNotificationViewScene(
                                    this::showCurrentScene
                            )
            );

            break;

        case "Support":

            HomeStage.homeStage.setScene(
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
            HomeStage.homeStage != null
                    &&
                    scene != null
    ) {

        HomeStage.homeStage.setScene(
                scene
        );
    }
}


}
