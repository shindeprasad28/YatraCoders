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
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class TravelerPublicProfileView {

private final String personName;
private final String personType;
private final String tripName;
private final Runnable backAction;

private Scene scene;

private static final String BG = Sidebar.BG;
private static final String CARD = Sidebar.CARD;
private static final String BORDER = Sidebar.BORDER;
private static final String WHITE = Sidebar.WHITE;
private static final String TEXT = Sidebar.TEXT;
private static final String MUTED = Sidebar.MUTED;
private static final String ORANGE = Sidebar.ORANGE;

public TravelerPublicProfileView(
        String personName,
        String personType,
        String tripName,
        Runnable backAction
) {

    this.personName =
            safe(personName, "Profile");

    this.personType =
            safe(personType, "Organizer");

    this.tripName =
            safe(tripName, "Travel Experience");

    this.backAction =
            backAction;
}

// =========================================================
// SCENE
// =========================================================

public Scene getScene() {

    Sidebar.SceneHolder sceneHolder =
            new Sidebar.SceneHolder();

    sceneHolder.setNavigator(
            this::navigate
    );

    BorderPane root =
            new BorderPane();

    root.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";"
    );

    // =====================================================
    // SIDEBAR
    // =====================================================

    root.setLeft(
            new Sidebar()
                    .createSidebar(
                            sceneHolder,
                            "Traveler",
                            "Explore"
                    )
    );

    // =====================================================
    // TOP BAR
    // =====================================================

    root.setTop(
            new TopBar()
                    .createTopBar(
                            sceneHolder,
                            "Profile",
                            personName
                    )
    );

    // =====================================================
    // CONTENT
    // =====================================================

    VBox content =
            new VBox(20);

    content.setPadding(
            new Insets(
                    28,
                    32,
                    40,
                    32
            )
    );

    content.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";"
    );

    // =====================================================
    // BACK BUTTON
    // =====================================================

    Button topBackButton =
            new Button(
                    "← Back to Explore"
            );

    topBackButton.setStyle(
            secondaryButtonStyle()
    );

    topBackButton.setOnAction(
            e -> back()
    );

    // =====================================================
    // PROFILE CARD
    // =====================================================

    VBox profileCard =
            new VBox(22);

    profileCard.setPadding(
            new Insets(24)
    );

    profileCard.setMaxWidth(
            1000
    );

    profileCard.setStyle(
            "-fx-background-color:" +
                    CARD +
                    ";" +
                    "-fx-background-radius:18;" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:18;"
    );

    // =====================================================
    // PROFILE HEADER
    // =====================================================

    HBox header =
            new HBox(18);

    header.setAlignment(
            Pos.CENTER_LEFT
    );

    Label avatar =
            createAvatar(
                    personType
            );

    VBox identity =
            new VBox(6);

    Label nameLabel =
            label(
                    personName,
                    24,
                    WHITE,
                    true
            );

    Label typeBadge =
            createTypeBadge(
                    personType
            );

    Label categoryLabel =
            label(
                    getCategory(),
                    12,
                    MUTED,
                    false
            );

    Label locationLabel =
            label(
                    "⌖ Maharashtra, India",
                    11,
                    MUTED,
                    false
            );

    identity.getChildren().addAll(
            nameLabel,
            typeBadge,
            categoryLabel,
            locationLabel
    );

    Region spacer =
            new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );

    Button chatButton =
            new Button(
                    "Chat"
            );

    chatButton.setMinWidth(120);

    chatButton.setPrefHeight(42);

    chatButton.setStyle(
            primaryButtonStyle()
    );

    chatButton.setOnAction(
            e -> openChat()
    );

    header.getChildren().addAll(
            avatar,
            identity,
            spacer,
            chatButton
    );

    // =====================================================
    // ABOUT
    // =====================================================

    VBox aboutSection =
            new VBox(8);

    aboutSection.getChildren().addAll(

            label(
                    "About",
                    17,
                    WHITE,
                    true
            ),

            label(
                    getDescription(),
                    12,
                    MUTED,
                    false
            )
    );

    // =====================================================
    // PROFILE DETAILS
    // =====================================================

    VBox detailsSection =
            new VBox(12);

    detailsSection.getChildren().add(
            label(
                    "Profile Details",
                    17,
                    WHITE,
                    true
            )
    );

    HBox detailsRow =
            new HBox(14);

    VBox typeCard =
            detailCard(
                    "Profile Type",
                    personType
            );

    VBox categoryCard =
            detailCard(
                    "Category",
                    getCategory()
            );

    VBox tripCard =
            detailCard(
                    "Related Trip",
                    tripName
            );

    HBox.setHgrow(
            typeCard,
            Priority.ALWAYS
    );

    HBox.setHgrow(
            categoryCard,
            Priority.ALWAYS
    );

    HBox.setHgrow(
            tripCard,
            Priority.ALWAYS
    );

    detailsRow.getChildren().addAll(
            typeCard,
            categoryCard,
            tripCard
    );

    detailsSection.getChildren().add(
            detailsRow
    );

    // =====================================================
    // SERVICE / OFFERING
    // =====================================================

    VBox serviceSection =
            new VBox(8);

    serviceSection.getChildren().addAll(

            label(
                    "Service / Offering",
                    17,
                    WHITE,
                    true
            ),

            infoBox(
                    getServiceText()
            )
    );

    // =====================================================
    // COLLABORATION / CONNECTION
    // =====================================================

    VBox collaborationSection =
            createCollaborationSection();

    // =====================================================
    // BOTTOM ACTIONS
    // =====================================================

    HBox bottomActions =
            new HBox(12);

    bottomActions.setAlignment(
            Pos.CENTER_RIGHT
    );

    Button backButton =
            new Button(
                    "Back"
            );

    backButton.setStyle(
            secondaryButtonStyle()
    );

    backButton.setOnAction(
            e -> back()
    );

    Button startChatButton =
            new Button(
                    "Start Chat"
            );

    startChatButton.setStyle(
            primaryButtonStyle()
    );

    startChatButton.setOnAction(
            e -> openChat()
    );

    bottomActions.getChildren().addAll(
            backButton,
            startChatButton
    );

    // =====================================================
    // ADD TO PROFILE CARD
    // =====================================================

    profileCard.getChildren().addAll(
            header,
            divider(),
            aboutSection,
            detailsSection,
            serviceSection,
            collaborationSection,
            divider(),
            bottomActions
    );

    content.getChildren().addAll(
            topBackButton,
            profileCard
    );

    // =====================================================
    // SCROLL
    // =====================================================

    ScrollPane scroll =
            new ScrollPane(
                    content
            );

    scroll.setFitToWidth(
            true
    );

    scroll.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
    );

    scroll.setVbarPolicy(
            ScrollPane.ScrollBarPolicy.AS_NEEDED
    );

    scroll.setPannable(
            true
    );

    scroll.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-background:" +
                    BG +
                    ";" +
                    "-fx-border-color:transparent;"
    );

    root.setCenter(
            scroll
    );

    scene =
            new Scene(
                    root,
                    HomeStage.homeStage.getWidth(),
                    HomeStage.homeStage.getHeight()
            );

    return scene;
}

// =========================================================
// AVATAR
// =========================================================

private Label createAvatar(
        String type
) {

    String safeType =
            type == null
                    ? ""
                    : type.toUpperCase();

    String icon = "👤";

    if (
            safeType.contains(
                    "ORGANIZER"
            )
    ) {

        icon = "⛰";

    } else if (
            safeType.contains(
                    "BRAND"
            )
    ) {

        icon = "🏷";

    } else if (
            safeType.contains(
                    "PARTNER"
            )
            ||
            safeType.contains(
                    "SERVICE"
            )
    ) {

        icon = "🤝";

    } else if (
            safeType.contains(
                    "TRAVELER"
            )
    ) {

        icon = "🧭";
    }

    Label avatar =
            new Label(icon);

    avatar.setPrefSize(
            80,
            80
    );

    avatar.setMinSize(
            80,
            80
    );

    avatar.setMaxSize(
            80,
            80
    );

    avatar.setAlignment(
            Pos.CENTER
    );

    avatar.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-background-radius:40;" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:40;" +
                    "-fx-font-size:30px;"
    );

    return avatar;
}

// =========================================================
// TYPE BADGE
// =========================================================

private Label createTypeBadge(
        String type
) {

    Label badge =
            new Label(
                    safe(
                            type,
                            "Profile"
                    )
            );

    badge.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-text-fill:" +
                    ORANGE +
                    ";" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:20;" +
                    "-fx-background-radius:20;" +
                    "-fx-padding:5 11;" +
                    "-fx-font-size:10px;" +
                    "-fx-font-weight:bold;"
    );

    return badge;
}

// =========================================================
// DETAIL CARD
// =========================================================

private VBox detailCard(
        String title,
        String value
) {

    VBox card =
            new VBox(6);

    card.setPadding(
            new Insets(14)
    );

    card.setPrefWidth(
            240
    );

    card.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-background-radius:12;" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:12;"
    );

    card.getChildren().addAll(

            label(
                    title,
                    10,
                    MUTED,
                    false
            ),

            label(
                    value,
                    12,
                    WHITE,
                    true
            )
    );

    return card;
}

// =========================================================
// INFO BOX
// =========================================================

private VBox infoBox(
        String text
) {

    VBox box =
            new VBox();

    box.setPadding(
            new Insets(14)
    );

    box.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-background-radius:12;" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:12;"
    );

    box.getChildren().add(
            label(
                    text,
                    12,
                    TEXT,
                    false
            )
    );

    return box;
}

// =========================================================
// COLLABORATION SECTION
// =========================================================

private VBox createCollaborationSection() {

    VBox box =
            new VBox(12);

    box.getChildren().add(
            label(
                    "Connect & Collaborate",
                    17,
                    WHITE,
                    true
            )
    );

    String type =
            personType.toUpperCase();

    if (
            type.contains(
                    "ORGANIZER"
            )
    ) {

        box.getChildren().addAll(

                collaborationRow(
                        "Trip Discussion",
                        "Connect directly to discuss the trip, itinerary and travel requirements."
                ),

                collaborationRow(
                        "Custom Trip Request",
                        "Discuss your custom travel requirements and personalized trip plans."
                ),

                collaborationRow(
                        "Travel Communication",
                        "Use private chat to ask questions and communicate with the organizer."
                )
        );

    } else if (
            type.contains(
                    "BRAND"
            )
    ) {

        box.getChildren().addAll(

                collaborationRow(
                        "Brand Information",
                        "Connect to learn more about products and travel-related offerings."
                ),

                collaborationRow(
                        "Product Discussion",
                        "Discuss products, supplies and travel requirements."
                ),

                collaborationRow(
                        "Direct Communication",
                        "Use chat to connect directly with this brand."
                )
        );

    } else {

        box.getChildren().addAll(

                collaborationRow(
                        "Service Discussion",
                        "Connect to discuss available travel services."
                ),

                collaborationRow(
                        "Availability & Details",
                        "Ask about availability, pricing and service details."
                ),

                collaborationRow(
                        "Direct Communication",
                        "Use private chat to discuss your requirements."
                )
        );
    }

    return box;
}

// =========================================================
// COLLABORATION ROW
// =========================================================

private HBox collaborationRow(
        String title,
        String description
) {

    HBox row =
            new HBox(12);

    row.setAlignment(
            Pos.CENTER_LEFT
    );

    row.setPadding(
            new Insets(12)
    );

    row.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-background-radius:11;" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:11;"
    );

    Label icon =
            new Label("●");

    icon.setStyle(
            "-fx-text-fill:" +
                    ORANGE +
                    ";" +
                    "-fx-font-size:14px;"
    );

    VBox textBox =
            new VBox(4);

    textBox.getChildren().addAll(

            label(
                    title,
                    12,
                    WHITE,
                    true
            ),

            label(
                    description,
                    10,
                    MUTED,
                    false
            )
    );

    row.getChildren().addAll(
            icon,
            textBox
    );

    return row;
}

// =========================================================
// DIVIDER
// =========================================================

private Region divider() {

    Region divider =
            new Region();

    divider.setPrefHeight(1);

    divider.setMaxWidth(
            Double.MAX_VALUE
    );

    divider.setStyle(
            "-fx-background-color:" +
                    BORDER +
                    ";"
    );

    return divider;
}

// =========================================================
// OPEN CHAT
// =========================================================

private void openChat() {

    ChatView chatView =
            new ChatView();

    Scene chatScene =
            chatView.getChatViewScene(
                    this::back
            );

    HomeStage.homeStage.setScene(
            chatScene
    );

    String profileId =
            personName
                    .toLowerCase()
                    .replaceAll(
                            "\\s+",
                            "_"
                    );

    chatView.openOrCreatePrivateChat(
            personName,
            personType
                    + " • "
                    + tripName,
            profileId
    );
}

// =========================================================
// PROFILE DATA
// =========================================================

private String getCategory() {

    String type =
            personType.toUpperCase();

    if (
            type.contains(
                    "ORGANIZER"
            )
    ) {

        return "Adventure & Travel Organizer";
    }

    if (
            type.contains(
                    "BRAND"
            )
    ) {

        return "Travel & Outdoor Brand";
    }

    if (
            type.contains(
                    "PARTNER"
            )
    ) {

        return "Travel Service Partner";
    }

    return "Travel Profile";
}

private String getDescription() {

    String type =
            personType.toUpperCase();

    if (
            type.contains(
                    "ORGANIZER"
            )
    ) {

        return personName
                + " specializes in planning and managing travel experiences, "
                + "treks and adventure journeys. Connect directly to discuss "
                + "this trip and your travel requirements.";
    }

    if (
            type.contains(
                    "BRAND"
            )
    ) {

        return personName
                + " provides travel-related products, outdoor gear and "
                + "business offerings for the travel community.";
    }

    if (
            type.contains(
                    "PARTNER"
            )
    ) {

        return personName
                + " provides travel-related services and support for "
                + "trips, travelers and organizers.";
    }

    return "No detailed profile description available.";
}

private String getServiceText() {

    String type =
            personType.toUpperCase();

    if (
            type.contains(
                    "ORGANIZER"
            )
    ) {

        return "Trip planning, trekking experiences, group travel, "
                + "custom trip requirements and direct travel communication.";
    }

    if (
            type.contains(
                    "BRAND"
            )
    ) {

        return "Travel products, outdoor gear, campaigns and "
                + "travel-related product collaboration.";
    }

    return "Travel services, availability information, pricing "
            + "discussion and direct communication.";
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
                    text == null
                            ? ""
                            : text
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
// BUTTON STYLES
// =========================================================

private String primaryButtonStyle() {

    return
            "-fx-background-color:" +
                    ORANGE +
                    ";" +
                    "-fx-text-fill:white;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:10;" +
                    "-fx-padding:10 18;" +
                    "-fx-cursor:hand;";
}

private String secondaryButtonStyle() {

    return
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:10;" +
                    "-fx-background-radius:10;" +
                    "-fx-padding:10 18;" +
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
                    new TravelerDashboard()
                            .getTravelerDashboardScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Explore":
            HomeStage.homeStage.setScene(
                    new ExploreView()
                            .getExploreViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "My Bookings":
            HomeStage.homeStage.setScene(
                    new MyBookingsView()
                            .getMyBookingsViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Marketplace":
            HomeStage.homeStage.setScene(
                    new MarketplaceView()
                            .getMarketplaceViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Chat":
            HomeStage.homeStage.setScene(
                    new ChatView()
                            .getChatViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Map":
            HomeStage.homeStage.setScene(
                    new MapView()
                            .getMapViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "AI Assistant":
            HomeStage.homeStage.setScene(
                    new AIAssistantView()
                            .getAIAssistantViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Support":
            HomeStage.homeStage.setScene(
                    new SupportView()
                            .getSupportViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Profile":
            HomeStage.homeStage.setScene(
                    new TravelerProfileView()
                            .getTravelerProfileViewScene(
                                    this::showCurrentScene
                            )
            );
            break;

        case "Notification":
            HomeStage.homeStage.setScene(
                    new TravelerNotificationView()
                            .getTravelerNotificationViewScene(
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
// BACK
// =========================================================

private void back() {

    if (backAction != null) {
        backAction.run();
        return;
    }

    if (HomeStage.homeStage != null) {

        HomeStage.homeStage.setScene(
                new ExploreView()
                        .getExploreViewScene(
                                this::showCurrentScene
                        )
        );
    }
}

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

// =========================================================
// SAFE
// =========================================================

private String safe(
        String value,
        String defaultValue
) {

    if (
            value == null
            ||
            value.trim().isEmpty()
    ) {

        return defaultValue;
    }

    return value.trim();
}


}
