package com.yatracoders.view.common;

import com.yatracoders.view.HomeStage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import java.util.function.Consumer;

import com.yatracoders.view.Login;

public class ExploreProfileView {

    public static class ProfileData {

        private final String profileId;
        private final String name;
        private final String type;
        private final String category;
        private final String location;
        private final String description;
        private final String service;
        private  String profileImageUrl;

        public ProfileData(
                String profileId,
                String name,
                String type,
                String category,
                String location,
                String description,
                String service,
                String profileImageUrl
        ) {
            this.profileId = safe(profileId, "");
            this.name = safe(name, "Profile");
            this.type = safe(type, "Profile");
            this.category = safe(category, "Not specified");
            this.location = safe(location, "Not specified");
            this.description = safe(
                    description,
                    "No description available."
            );
            this.service = safe(
                    service,
                    "Not specified"
            );
            this.profileImageUrl = profileImageUrl;
        }

        public ProfileData(
                String profileId,
                String name,
                String type,
                String category,
                String location,
                String description,
                String service
        ) {

            this.profileId = safe(profileId, "");
            this.name = safe(name, "Profile");
            this.type = safe(type, "Profile");
            this.category = safe(category, "Not specified");
            this.location = safe(location, "Not specified");
            this.description = safe(
                    description,
                    "No description available."
            );
            this.service = safe(
                
                    service,
                    "Not specified"
            );
        }

        public String getProfileId() {
            return profileId;
        }

        public String getName() {
            return name;
        }

        public String getType() {
            return type;
        }

        public String getCategory() {
            return category;
        }

        public String getLocation() {
            return location;
        }

        public String getDescription() {
            return description;
        }

        public String getService() {
            return service;
        }

        public String getProfileImageUrl() {
            return profileImageUrl;
        }

        public void setProfileImageUrl(String profileImageUrl) {
            this.profileImageUrl = profileImageUrl;
        }

        private static String safe(
                String value,
                String defaultValue
        ) {

            if (value == null || value.trim().isEmpty()) {
                return defaultValue;
            }

            return value.trim();
        }
    }

public Scene getExploreProfileViewScene(
        String role,
        String activeMenu,
        ProfileData data,
        Runnable backAction,
        Runnable chatAction,
        Consumer<String> navigationHandler
){

        ProfileData safeData = data;

        if (safeData == null) {
            safeData = new ProfileData(
                    "",
                    "Profile",
                    "Profile",
                    "Not specified",
                    "Not specified",
                    "No description available.",
                    "Not specified"
            );
        }

        final ProfileData finalData = safeData;

        Sidebar.SceneHolder holder =
                new Sidebar.SceneHolder();

        if (navigationHandler != null) {
            holder.setNavigator(navigationHandler);
        }

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";"
        );

        root.setLeft(
                new Sidebar().createSidebar(
                        holder,
                        safe(role, "Traveler"),
                        safe(activeMenu, "Explore")
                )
        );

        root.setTop(
                new TopBar().createTopBar(
                        holder,
                        "Profile",
                        finalData.getName()
                )
        );

        VBox content = new VBox(20);

        content.setPadding(
                new Insets(28, 32, 40, 32)
        );

        content.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";"
        );

        Button topBackButton =
                new Button("← Back to Explore");

        topBackButton.setStyle(
                secondaryButtonStyle()
        );

        topBackButton.setOnAction(e -> {
            if (backAction != null) {
                backAction.run();
            }
        });

        VBox profileCard = new VBox(22);

        profileCard.setPadding(new Insets(24));
        profileCard.setMaxWidth(1000);

        profileCard.setStyle(
                "-fx-background-color:" + Sidebar.CARD + ";"
                        + "-fx-background-radius:18;"
                        + "-fx-border-color:" + Sidebar.BORDER + ";"
                        + "-fx-border-radius:18;"
        );

        HBox header = new HBox(18);

        header.setAlignment(Pos.CENTER_LEFT);

        Region avatar = createAvatar(
                finalData.getType(),
                finalData.getProfileImageUrl()
        );

        VBox identity = new VBox(6);

        Label nameLabel = label(
                finalData.getName(),
                24,
                Sidebar.WHITE,
                true
        );

        Label typeBadge =
                createTypeBadge(finalData.getType());

        Label categoryLabel = label(
                finalData.getCategory(),
                12,
                Sidebar.MUTED,
                false
        );

        Label locationLabel = label(
                "⌖ " + finalData.getLocation(),
                11,
                Sidebar.MUTED,
                false
        );

        identity.getChildren().addAll(
                nameLabel,
                typeBadge,
                categoryLabel,
                locationLabel
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button chatButton =
                new Button("Chat");

        chatButton.setMinWidth(120);
        chatButton.setPrefHeight(42);

        chatButton.setStyle(
                primaryButtonStyle()
        );

        chatButton.setOnAction(e -> {
            if (chatAction != null) {
                chatAction.run();
            }
        });

        header.getChildren().addAll(
                avatar,
                identity,
                spacer,
                chatButton
        );

        VBox aboutSection = new VBox(8);

        aboutSection.getChildren().addAll(
                label(
                        "About",
                        17,
                        Sidebar.WHITE,
                        true
                ),
                label(
                        finalData.getDescription(),
                        12,
                        Sidebar.MUTED,
                        false
                )
        );

        VBox detailsSection = new VBox(12);

        detailsSection.getChildren().add(
                label(
                        "Profile Details",
                        17,
                        Sidebar.WHITE,
                        true
                )
        );

        HBox detailsRow = new HBox(14);

        VBox typeCard = detailCard(
                "Profile Type",
                finalData.getType()
        );

        VBox categoryCard = detailCard(
                "Category",
                finalData.getCategory()
        );

        VBox locationCard = detailCard(
                "Location",
                finalData.getLocation()
        );

        HBox.setHgrow(typeCard, Priority.ALWAYS);
        HBox.setHgrow(categoryCard, Priority.ALWAYS);
        HBox.setHgrow(locationCard, Priority.ALWAYS);

        detailsRow.getChildren().addAll(
                typeCard,
                categoryCard,
                locationCard
        );

        detailsSection.getChildren().add(
                detailsRow
        );

        VBox serviceSection = new VBox(8);

        serviceSection.getChildren().addAll(
                label(
                        "Service / Offering",
                        17,
                        Sidebar.WHITE,
                        true
                ),
                infoBox(
                        finalData.getService()
                )
        );

        VBox collaborationSection =
                createCollaborationSection(
                        finalData.getType()
                );

        HBox bottomActions = new HBox(12);

        bottomActions.setAlignment(
                Pos.CENTER_RIGHT
        );

        Button backButton =
                new Button("Back");

        backButton.setStyle(
                secondaryButtonStyle()
        );

        backButton.setOnAction(e -> {
            if (backAction != null) {
                backAction.run();
            }
        });

        Button startChatButton =
                new Button("Start Chat");

        startChatButton.setStyle(
                primaryButtonStyle()
        );

        startChatButton.setOnAction(e -> {
            if (chatAction != null) {
                chatAction.run();
            }
        });

        bottomActions.getChildren().addAll(
                backButton,
                startChatButton
        );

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
                "-fx-background-color:" + Sidebar.BG + ";"
                        + "-fx-background:" + Sidebar.BG + ";"
                        + "-fx-border-color:transparent;"
        );

        root.setCenter(scroll);

        return new Scene(
                root,
                HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
        );
    }

    /**
     * Builds the avatar node. If a valid profileImageUrl is supplied,
     * attempts to load and render it as a circular image. Falls back
     * to the icon-based avatar if the URL is missing, blank, or the
     * image fails to load.
     */
    private Region createAvatar(String type, String imageUrl) {

        if (imageUrl != null && !imageUrl.trim().isEmpty()) {

            try {
                Image image = new Image(
                        imageUrl.trim(),
                        80,
                        80,
                        false,
                        true,
                        true // load in background so a slow/bad URL doesn't freeze the UI
                );

                StackPane framedAvatar = new StackPane();

                framedAvatar.setPrefSize(80, 80);
                framedAvatar.setMinSize(80, 80);
                framedAvatar.setMaxSize(80, 80);

                framedAvatar.setStyle(
                        "-fx-background-color:" + Sidebar.BG + ";"
                                + "-fx-background-radius:40;"
                                + "-fx-border-color:" + Sidebar.BORDER + ";"
                                + "-fx-border-radius:40;"
                );

                ImageView imageView = new ImageView(image);

                imageView.setFitWidth(80);
                imageView.setFitHeight(80);
                imageView.setPreserveRatio(false);
                imageView.setSmooth(true);

                Circle clip = new Circle(40, 40, 40);
                imageView.setClip(clip);

                framedAvatar.getChildren().add(imageView);

                // If loading fails (bad URL, network error, unsupported
                // format), swap back to the icon-based avatar in place.
                image.errorProperty().addListener((obs, wasError, isError) -> {
                    if (isError) {
                        framedAvatar.getChildren().setAll(
                                buildIconAvatarContent(type)
                        );
                    }
                });

                // Handles the case where the error already occurred
                // synchronously (e.g. malformed URL) before the listener
                // was attached.
                if (image.isError()) {
                    framedAvatar.getChildren().setAll(
                            buildIconAvatarContent(type)
                    );
                }

                return framedAvatar;

            } catch (Exception e) {
                return createIconAvatar(type);
            }
        }

        return createIconAvatar(type);
    }

    private Label createIconAvatar(String type) {

        Label avatar = buildIconAvatarContent(type);

        avatar.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";"
                        + "-fx-background-radius:40;"
                        + "-fx-border-color:" + Sidebar.BORDER + ";"
                        + "-fx-border-radius:40;"
                        + "-fx-font-size:30px;"
        );

        return avatar;
    }

    private Label buildIconAvatarContent(String type) {

        String safeType =
                type == null ? "" : type.toUpperCase();

        String icon = "👤";

        if (safeType.contains("ORGANIZER")) {
            icon = "⛰";
        } else if (safeType.contains("BRAND")) {
            icon = "🏷";
        } else if (
                safeType.contains("PARTNER")
                        || safeType.contains("SERVICE")
        ) {
            icon = "🤝";
        } else if (safeType.contains("TRAVELER")) {
            icon = "🧭";
        }

        Label avatar = new Label(icon);

        avatar.setPrefSize(80, 80);
        avatar.setMinSize(80, 80);
        avatar.setMaxSize(80, 80);

        avatar.setAlignment(Pos.CENTER);

        return avatar;
    }

    private Label createTypeBadge(String type) {

        Label badge = new Label(
                safe(type, "Profile")
        );

        badge.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";"
                        + "-fx-text-fill:" + Sidebar.ORANGE + ";"
                        + "-fx-border-color:" + Sidebar.BORDER + ";"
                        + "-fx-border-radius:20;"
                        + "-fx-background-radius:20;"
                        + "-fx-padding:5 11;"
                        + "-fx-font-size:10px;"
                        + "-fx-font-weight:bold;"
        );

        return badge;
    }

    private VBox detailCard(
            String title,
            String value
    ) {

        VBox card = new VBox(6);

        card.setPadding(new Insets(14));
        card.setPrefWidth(240);

        card.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";"
                        + "-fx-background-radius:12;"
                        + "-fx-border-color:" + Sidebar.BORDER + ";"
                        + "-fx-border-radius:12;"
        );

        card.getChildren().addAll(
                label(
                        title,
                        10,
                        Sidebar.MUTED,
                        false
                ),
                label(
                        value,
                        12,
                        Sidebar.WHITE,
                        true
                )
        );

        return card;
    }

    private VBox infoBox(String text) {

        VBox box = new VBox();

        box.setPadding(new Insets(14));

        box.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";"
                        + "-fx-background-radius:12;"
                        + "-fx-border-color:" + Sidebar.BORDER + ";"
                        + "-fx-border-radius:12;"
        );

        box.getChildren().add(
                label(
                        text,
                        12,
                        Sidebar.TEXT,
                        false
                )
        );

        return box;
    }

    private VBox createCollaborationSection(
            String type
    ) {

        VBox box = new VBox(12);

        box.getChildren().add(
                label(
                        "Collaboration",
                        17,
                        Sidebar.WHITE,
                        true
                )
        );

        String safeType =
                type == null ? "" : type.toUpperCase();

        if (safeType.contains("BRAND")) {

            box.getChildren().addAll(
                    collaborationRow(
                            "Product Collaboration",
                            "Discuss travel products, supplies and business opportunities."
                    ),
                    collaborationRow(
                            "Campaign Opportunities",
                            "Connect to discuss promotions and travel campaigns."
                    ),
                    collaborationRow(
                            "Business Communication",
                            "Use chat to discuss business requirements and opportunities."
                    )
            );

        } else if (safeType.contains("ORGANIZER")) {

            box.getChildren().addAll(
                    collaborationRow(
                            "Trip Collaboration",
                            "Discuss upcoming trips and travel requirements."
                    ),
                    collaborationRow(
                            "Custom Trip Requirements",
                            "Connect directly to discuss custom travel requirements."
                    ),
                    collaborationRow(
                            "Business Communication",
                            "Use chat to discuss pricing, availability and collaboration."
                    )
            );

        } else {

            box.getChildren().addAll(
                    collaborationRow(
                            "Service Collaboration",
                            "Discuss transport, stays, guides and other travel services."
                    ),
                    collaborationRow(
                            "Availability & Pricing",
                            "Connect to discuss service availability and pricing."
                    ),
                    collaborationRow(
                            "Business Communication",
                            "Use chat to discuss your requirements and opportunities."
                    )
            );
        }

        return box;
    }

    private HBox collaborationRow(
            String title,
            String description
    ) {

        HBox row = new HBox(12);

        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(12));

        row.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";"
                        + "-fx-background-radius:11;"
                        + "-fx-border-color:" + Sidebar.BORDER + ";"
                        + "-fx-border-radius:11;"
        );

        Label icon = new Label("●");

        icon.setStyle(
                "-fx-text-fill:" + Sidebar.ORANGE + ";"
                        + "-fx-font-size:14px;"
        );

        VBox textBox = new VBox(4);

        textBox.getChildren().addAll(
                label(
                        title,
                        12,
                        Sidebar.WHITE,
                        true
                ),
                label(
                        description,
                        10,
                        Sidebar.MUTED,
                        false
                )
        );

        row.getChildren().addAll(
                icon,
                textBox
        );

        return row;
    }

    private Region divider() {

        Region divider = new Region();

        divider.setPrefHeight(1);
        divider.setMaxWidth(Double.MAX_VALUE);

        divider.setStyle(
                "-fx-background-color:" + Sidebar.BORDER + ";"
        );

        return divider;
    }

    private Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label = new Label(
                text == null ? "" : text
        );

        label.setWrapText(true);

        label.setStyle(
                "-fx-text-fill:" + color + ";"
                        + "-fx-font-size:" + size + "px;"
                        + "-fx-font-weight:"
                        + (bold ? "bold" : "normal")
                        + ";"
        );

        return label;
    }

    private String primaryButtonStyle() {

        return "-fx-background-color:" + Sidebar.ORANGE + ";"
                + "-fx-text-fill:white;"
                + "-fx-font-weight:bold;"
                + "-fx-background-radius:10;"
                + "-fx-padding:10 18;"
                + "-fx-cursor:hand;";
    }

    private String secondaryButtonStyle() {

        return "-fx-background-color:" + Sidebar.BG + ";"
                + "-fx-text-fill:" + Sidebar.WHITE + ";"
                + "-fx-border-color:" + Sidebar.BORDER + ";"
                + "-fx-border-radius:10;"
                + "-fx-background-radius:10;"
                + "-fx-padding:10 18;"
                + "-fx-cursor:hand;";
    }

    private static String safe(
            String value,
            String defaultValue
    ) {

        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }

        return value.trim();
    }
}
