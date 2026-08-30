package com.yatracoders.view.partner;

import com.yatracoders.config.DemoAuthStore;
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

public class PartnerDashboard {

    private Scene scene;

    private final DemoAuthStore.User currentUser;

    private final String partnerName;

    public PartnerDashboard(String string) {

        currentUser = Login.getCurrentUser();

        if (
                currentUser != null
                        && currentUser.getDisplayName() != null
                        && !currentUser.getDisplayName().trim().isEmpty()
        ) {

            partnerName =
                    currentUser.getDisplayName().trim();

        } else {

            partnerName = "Partner";
        }
    }

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getPartnerDashboardScene(
            Runnable callback
    ) {

        Sidebar.SceneHolder holder =
                new Sidebar.SceneHolder();

        holder.setNavigator(
                this::navigate
        );

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        root.setLeft(
                new Sidebar()
                        .createSidebar(
                                holder,
                                "Partner",
                                "Dashboard"
                        )
        );

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "Dashboard",
                                "Welcome, " + partnerName
                        )
        );

        ScrollPane scroll =
                new ScrollPane(
                        createDashboardContent()
                );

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

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    }

    // =========================================================
    // CONTENT
    // =========================================================

    private VBox createDashboardContent() {

        int totalServices =
                PartnerServicesView.getTotalServices();

        int activeServices =
                PartnerServicesView.getActiveServices();

        int inactiveServices =
                PartnerServicesView.getInactiveServices();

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

        content.setFillWidth(true);

        content.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        // =====================================================
        // WELCOME
        // =====================================================

        VBox welcomeBox =
                new VBox(5);

        welcomeBox.getChildren().addAll(

                label(
                        "Welcome back, " + partnerName,
                        26,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "Manage your services and grow your travel business partnerships.",
                        12,
                        Sidebar.MUTED,
                        false
                )
        );

        // =====================================================
        // PARTNER PROFILE SUMMARY
        // =====================================================

        VBox identityCard =
                card();

        HBox identity =
                new HBox(15);

        identity.setAlignment(
                Pos.CENTER_LEFT
        );

        Label avatar =
                new Label(
                        getInitials(
                                partnerName
                        )
                );

        avatar.setPrefSize(
                58,
                58
        );

        avatar.setAlignment(
                Pos.CENTER
        );

        avatar.setStyle(
                "-fx-background-color:"
                        + Sidebar.ORANGE
                        + ";"
                        + "-fx-text-fill:white;"
                        + "-fx-font-size:19px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:30;"
        );

        VBox partnerInfo =
                new VBox(5);

        String email =
                currentUser != null
                        && currentUser.getEmail() != null
                        ? currentUser.getEmail()
                        : "";

        partnerInfo.getChildren().addAll(

                label(
                        partnerName,
                        18,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "Partner Account",
                        11,
                        Sidebar.GREEN,
                        true
                ),

                label(
                        email,
                        11,
                        Sidebar.MUTED,
                        false
                )
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button profileButton =
                actionButton(
                        "View Profile"
                );

        profileButton.setOnAction(
                e -> navigate(
                        "Profile"
                )
        );

        identity.getChildren().addAll(
                avatar,
                partnerInfo,
                spacer,
                profileButton
        );

        identityCard.getChildren().add(
                identity
        );

        // =====================================================
        // SERVICE STATS
        // =====================================================

        Label statsTitle =
                label(
                        "SERVICE OVERVIEW",
                        12,
                        Sidebar.MUTED,
                        true
                );

        GridPane stats =
                new GridPane();

        stats.setHgap(14);
        stats.setVgap(14);

        VBox totalCard =
                statCard(
                        "Total Services",
                        String.valueOf(
                                totalServices
                        ),
                        "All your services"
                );

        VBox activeCard =
                statCard(
                        "Active Services",
                        String.valueOf(
                                activeServices
                        ),
                        "Currently available"
                );

        VBox inactiveCard =
                statCard(
                        "Inactive Services",
                        String.valueOf(
                                inactiveServices
                        ),
                        "Currently unavailable"
                );

        VBox serviceStatusCard =
                statCard(
                        "Service Status",
                        totalServices == 0
                                ? "New"
                                : activeServices > 0
                                ? "Live"
                                : "Inactive",
                        totalServices == 0
                                ? "Add your first service"
                                : "Manage your offerings"
                );

        stats.add(
                totalCard,
                0,
                0
        );

        stats.add(
                activeCard,
                1,
                0
        );

        stats.add(
                inactiveCard,
                2,
                0
        );

        stats.add(
                serviceStatusCard,
                3,
                0
        );

        for (
                int i = 0;
                i < 4;
                i++
        ) {

            GridPane.setHgrow(
                    stats.getChildren().get(i),
                    Priority.ALWAYS
            );
        }

        // =====================================================
        // MY SERVICES
        // =====================================================

        VBox servicesCard =
                card();

        HBox servicesHeader =
                new HBox();

        servicesHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox servicesText =
                new VBox(5);

        servicesText.getChildren().addAll(

                label(
                        "MY SERVICES",
                        12,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        totalServices == 0
                                ? "You have not added any services yet. Create your first travel service."
                                : "You currently manage "
                                + totalServices
                                + " service"
                                + (
                                totalServices == 1
                                        ? "."
                                        : "s."
                        ),
                        13,
                        Sidebar.TEXT,
                        false
                )
        );

        Region servicesSpacer =
                new Region();

        HBox.setHgrow(
                servicesSpacer,
                Priority.ALWAYS
        );

        Button manageServices =
                actionButton(
                        totalServices == 0
                                ? "Add Service"
                                : "Manage Services"
                );

        manageServices.setOnAction(
                e -> navigate(
                        "Services"
                )
        );

        servicesHeader.getChildren().addAll(
                servicesText,
                servicesSpacer,
                manageServices
        );

        servicesCard.getChildren().add(
                servicesHeader
        );

        // =====================================================
        // PARTNERSHIP EXPLORATION
        // =====================================================

        VBox exploreCard =
                card();

        HBox exploreHeader =
                new HBox();

        exploreHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox exploreText =
                new VBox(5);

        exploreText.getChildren().addAll(

                label(
                        "EXPLORE OPPORTUNITIES",
                        12,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        "Discover organizers and brands and explore potential collaboration opportunities.",
                        13,
                        Sidebar.TEXT,
                        false
                )
        );

        Region exploreSpacer =
                new Region();

        HBox.setHgrow(
                exploreSpacer,
                Priority.ALWAYS
        );

        Button exploreButton =
                actionButton(
                        "Explore"
                );

        exploreButton.setOnAction(
                e -> navigate(
                        "Explore Organizer & Brand"
                )
        );

        exploreHeader.getChildren().addAll(
                exploreText,
                exploreSpacer,
                exploreButton
        );

        exploreCard.getChildren().add(
                exploreHeader
        );

        // =====================================================
        // RECENT ACTIVITY
        // =====================================================

        VBox activityCard =
                card();

        activityCard.getChildren().addAll(

                label(
                        "RECENT ACTIVITY",
                        12,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        totalServices == 0
                                ? "No recent service activity yet."
                                : activeServices
                                + " active service"
                                + (
                                activeServices == 1
                                        ? " is"
                                        : "s are"
                        )
                                + " currently available.",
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

        Button servicesButton =
                actionButton(
                        "Manage Services"
                );

        servicesButton.setOnAction(
                e -> navigate(
                        "Services"
                )
        );

        Button exploreQuickButton =
                actionButton(
                        "Explore Opportunities"
                );

        exploreQuickButton.setOnAction(
                e -> navigate(
                        "Explore Organizer & Brand"
                )
        );

        Button chatButton =
                actionButton(
                        "Open Chat"
                );

        chatButton.setOnAction(
                e -> navigate(
                        "Chat"
                )
        );

        Button profileQuickButton =
                actionButton(
                        "My Profile"
                );

        profileQuickButton.setOnAction(
                e -> navigate(
                        "Profile"
                )
        );

        quickActions.getChildren().addAll(
                servicesButton,
                exploreQuickButton,
                chatButton,
                profileQuickButton
        );

        content.getChildren().addAll(
                welcomeBox,
                identityCard,
                statsTitle,
                stats,
                servicesCard,
                exploreCard,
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

        VBox box =
                card();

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
                        text == null
                                ? ""
                                : text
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
                        + (
                        bold
                                ? "bold"
                                : "normal"
                )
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

            return "PA";
        }

        String[] parts =
                name.trim().split(
                        "\\s+"
                );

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

        if (Login.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":

                Login.homeStage.setScene(
                        getPartnerDashboardScene(
                                () -> Login.homeStage.setScene(
                                        scene
                                )
                        )
                );

                break;

            case "Services":

                Login.homeStage.setScene(
                        new PartnerServicesView()
                                .getPartnerServicesViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Explore Organizer & Brand":

                Login.homeStage.setScene(
                        new PartnerExploreServices_Brands()
                                .getExploreViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Chat":

                Login.homeStage.setScene(
                        new PartnerChatView()
                                .getPartnerChatViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Subscription":

                Login.homeStage.setScene(
                        new PartnerSubscriptionView()
                                .getPartnerSubscriptionViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new PartnerProfileView()
                                .getPartnerProfileViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new PartnerNotificationView()
                                .getPartnerNotificationViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Support":

                Login.homeStage.setScene(
                        new PartnerSupportView()
                                .getSupportViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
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