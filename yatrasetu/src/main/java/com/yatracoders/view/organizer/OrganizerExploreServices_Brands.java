package com.yatracoders.view.organizer;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.ExploreCard;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import com.yatracoders.dao.PartnerServiceDao;
import com.yatracoders.dao.PartnerDao;
import com.yatracoders.dao.BrandDao;
import com.yatracoders.model.PartnerService;
import com.yatracoders.model.Partner;
import com.yatracoders.model.Brand;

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
import javafx.scene.shape.Rectangle;

public class OrganizerExploreServices_Brands {


private Scene scene;

private Runnable callBackScene;

// Partner services loaded from Firestore
private final PartnerServiceDao partnerServiceDao =
        new PartnerServiceDao();

private final PartnerDao partnerDao =
        new PartnerDao();

private final BrandDao brandDao =
        new BrandDao();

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

    loadPartnerAndBrandProfileCards(cards);

    // =====================================================
    // PARTNER SERVICES FROM FIRESTORE
    // =====================================================

    Label servicesHeading =
            ExploreCard.label(
                    "Partner Services",
                    22,
                    Sidebar.WHITE,
                    true
            );

    FlowPane serviceCards =
            new FlowPane();

    serviceCards.setHgap(30);
    serviceCards.setVgap(18);
    serviceCards.setPrefWrapLength(900);

    loadPartnerServiceCards(serviceCards);

    root.getChildren().addAll(
            searchBox,
            filters,
            featured,
            heading,
            cards,
            servicesHeading,
            serviceCards
    );

    return root;
}

// =========================================================
// COMMON PROFILE CARD
// =========================================================

// =========================================================
// PARTNER SERVICES FROM FIRESTORE
// =========================================================

    private void loadPartnerAndBrandProfileCards(FlowPane cards) {
        boolean found = false;

        try {
            java.util.List<Partner> partnerList = partnerDao.getAllAvailable();
            if (partnerList != null) {
                for (Partner partner : partnerList) {
                    if (partner == null) continue;
                    String name = safe(partner.getBusinessName(), safe(partner.getContactName(), "Partner"));
                    String image = safe(partner.getProfileImageUrl(), "/assets/images/adventure_service.jpeg");
                    cards.getChildren().add(createProfileCard(
                            image, "PARTNER", name,
                            safe(partner.getLocation(), "Location not specified"),
                            "Travel Partner", "Partner Services", "Partner"));
                    found = true;
                }
            }
        } catch (Exception e) { e.printStackTrace(); }

        try {
            java.util.List<Brand> brandList = brandDao.getAllAvailable();
            if (brandList != null) {
                for (Brand brand : brandList) {
                    if (brand == null) continue;
                    String name = safe(brand.getBusinessName(), safe(brand.getContactName(), "Brand"));
                    String image = safe(brand.getProfileImageUrl(), "/assets/images/travel_brand.jpeg");
                    cards.getChildren().add(createProfileCard(
                            image, "BRAND", name,
                            safe(brand.getLocation(), "Location not specified"),
                            safe(brand.getBrandCategory(), "Travel Brand"),
                            safe(brand.getIndustry(), "Brand Services"), "Brand"));
                    found = true;
                }
            }
        } catch (Exception e) { e.printStackTrace(); }

        if (!found) {
            cards.getChildren().add(emptyServiceMessage(
                    "No partner or brand profiles are currently available."));
        }
    }

private void loadPartnerServiceCards(FlowPane serviceCards) {

    java.util.List<PartnerService> services =
            partnerServiceDao.getAllPublished();

    if (services == null || services.isEmpty()) {
        serviceCards.getChildren().add(
                emptyServiceMessage(
                        "No partner services are currently available."
                )
        );
        return;
    }

    for (PartnerService service : services) {

        if (service == null) {
            continue;
        }

        String partnerName = safe(
                service.getPartnerName(),
                "Partner"
        );

        String serviceName = safe(
                service.getName(),
                "Travel Service"
        );

        String location = safe(
                service.getLocation(),
                "Location not specified"
        );

        String category = safe(
                service.getCategory(),
                safe(service.getServiceType(), "Travel Service")
        );

        String duration = safe(
                service.getDuration(),
                "Flexible duration"
        );

        String priceText =
                service.getPrice() > 0
                        ? "₹" + service.getPrice()
                                + " / "
                                + safe(service.getPricingUnit(), "booking")
                        : "Price on request";

        String secondary =
                duration + " • " + priceText;

        java.util.List<String> images =
                service.getImageUrls();

        if (images == null || images.isEmpty()) {
            images = java.util.List.of(
                    "/assets/images/adventure_service.jpeg"
            );
        }

        String description = safe(
                service.getDescription(),
                category + " service offered by " + partnerName + "."
        );

        serviceCards.getChildren().add(
                ExploreCard.createCard(
                        images,
                        "SERVICE",
                        serviceName,
                        location,
                        category,
                        secondary,
                        "View Partner",
                        () -> openProfileView(
                                safe(service.getPartnerUid(), ""),
                                partnerName,
                                "Partner",
                                category,
                                location,
                                description,
                                () -> showExploreScene()
                        ),
                        "Connect",
                        () -> openProfileView(
                                safe(service.getPartnerUid(), ""),
                                partnerName,
                                "Partner",
                                category,
                                location,
                                description,
                                () -> showExploreScene()
                        )
                )
        );
    }
}

private Label emptyServiceMessage(String message) {

    Label label =
            ExploreCard.label(
                    message,
                    13,
                    Sidebar.TEXT,
                    false
            );

    label.setPadding(
            new Insets(18)
    );

    return label;
}

private String safe(String value, String fallback) {
    if (value == null || value.trim().isEmpty()) {
        return fallback;
    }
    return value.trim();
}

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


// FEATURED PROFILE / HERO BANNER
// =========================================================

// private VBox featuredProfile() {

//     VBox hero = new VBox();
//     hero.setPrefHeight(260);
//     hero.setMaxWidth(Double.MAX_VALUE);

//     StackPane banner = new StackPane();
//     banner.setPrefHeight(260);
//     banner.setMaxWidth(Double.MAX_VALUE);

//     banner.setStyle(
//             "-fx-background-color:" + Sidebar.CARD +
//                     ";-fx-background-radius:28;" +
//                     "-fx-border-color:" + Sidebar.BORDER +
//                     ";-fx-border-width:1;" +
//                     "-fx-border-radius:28;");

//     // Brands + Travel Partners + Organizers collaboration banner
//     ImageView background = ExploreCard.loadImage(
//             "/assets/images/travel_partners_banner.png",
//             1000,
//             260);

//     background.setPreserveRatio(false);
//     background.setOpacity(1.0);

//     Rectangle imageClip = new Rectangle();
//     imageClip.widthProperty().bind(
//             banner.widthProperty());
//     imageClip.heightProperty().bind(
//             banner.heightProperty());

//     imageClip.setArcWidth(56);
//     imageClip.setArcHeight(56);

//     background.setClip(imageClip);

//     StackPane.setAlignment(
//             background,
//             Pos.CENTER);

//     banner.getChildren().add(background);

//     banner.setOnMouseEntered(event -> {
//         banner.setScaleX(1.01);
//         banner.setScaleY(1.01);
//     });

//     banner.setOnMouseExited(event -> {
//         banner.setScaleX(1.0);
//         banner.setScaleY(1.0);
//     });

//     hero.getChildren().add(banner);

//     return hero;
// }

private VBox featuredProfile() {

    VBox hero = new VBox();
    hero.setPrefHeight(260);
    hero.setMaxWidth(Double.MAX_VALUE);

    StackPane banner = new StackPane();
    banner.setPrefWidth(1000);
    banner.setPrefHeight(260);

    banner.setStyle(
            "-fx-background-color:" + Sidebar.CARD +
                    ";-fx-background-radius:28;" +
                    "-fx-border-color:" + Sidebar.BORDER +
                    ";-fx-border-width:1;" +
                    "-fx-border-radius:28;");

    // Brands + Travel Partners + Organizers collaboration banner
    ImageView background = ExploreCard.loadImage(
            "/assets/images/travel_partners_banner.png",
            1000,
            260);

    // Fit image exactly inside hero banner
    background.setFitWidth(1000);
    background.setFitHeight(260);
    background.setPreserveRatio(false);
    background.setOpacity(1.0);

    // Rounded image clipping
    Rectangle imageClip = new Rectangle(
            1000,
            260);

    imageClip.setArcWidth(56);
    imageClip.setArcHeight(56);

    background.setClip(imageClip);

    StackPane.setAlignment(
            background,
            Pos.CENTER);

    banner.getChildren().add(background);

    // Hover effect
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
        String profileId,
        String name,
        String type,
        String category,
        String location,
        String description,
        Runnable callback
) {

    if (HomeStage.homeStage == null) {
        return;
    }

    OrganizerExploreProfileView profileView =
            new OrganizerExploreProfileView();

    HomeStage.homeStage.setScene(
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

    if (HomeStage.homeStage != null && scene != null) {
        HomeStage.homeStage.setScene(scene);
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

    if (HomeStage.homeStage == null) {
        return;
    }

    switch (key) {

        case "Dashboard":

            HomeStage.homeStage.setScene(
                    new OrganizerDashboard(key)
                            .getOrganizerDashboardScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Trips":

            HomeStage.homeStage.setScene(
                    new OrganizerTripsView()
                            .getOrganizerTripsViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Explore Services & Brands":

            break;

        case "Chat":

            HomeStage.homeStage.setScene(
                    new OrganizerChatView()
                            .getOrganizerChatViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Subscription":

            HomeStage.homeStage.setScene(
                    new OrganizerSubscriptionView()
                            .getOrganizerSubscriptionViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Profile":

            HomeStage.homeStage.setScene(
                    new OrganizerProfileView()
                            .getOrganizerProfileViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Notification":

            HomeStage.homeStage.setScene(
                    new OrganizerNotificationView()
                            .getOrganizerNotificationViewScene(
                                    this::showExploreScene
                            )
            );

            break;

        case "Support":

            HomeStage.homeStage.setScene(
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
