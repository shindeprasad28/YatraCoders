package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class OrganizerHomeView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    // =========================================================
    // REQUEST ROW
    // =========================================================

    private HBox requestRow(
            String brand,
            String request,
            String status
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
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;"
        );

        VBox info =
                new VBox(3);

        info.getChildren().addAll(

                OrganizerDashboard.label(
                        brand,
                        13,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        request,
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        String statusColor =
                status.equalsIgnoreCase(
                        "Accepted"
                )
                        ? OrganizerDashboard.GREEN
                        : OrganizerDashboard.ORANGE_LIGHT;

        Label statusLabel =
                OrganizerDashboard.label(
                        "* " + status,
                        10,
                        statusColor,
                        true
                );

        row.getChildren().addAll(
                info,
                spacer,
                statusLabel
        );

        return row;
    }

    // =========================================================
    // NEGOTIATION ROW
    // =========================================================

    private HBox negotiationRow(
            String traveler,
            String trip,
            String status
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
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;"
        );

        VBox info =
                new VBox(3);

        info.getChildren().addAll(

                OrganizerDashboard.label(
                        traveler,
                        13,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        trip,
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                OrganizerDashboard.label(
                        status,
                        10,
                        OrganizerDashboard.GREEN,
                        true
                );

        row.getChildren().addAll(
                info,
                spacer,
                statusLabel
        );

        return row;
    }

    // =========================================================
    // MINI CARD
    // =========================================================

    private VBox miniCard(
            String title,
            String value
    ) {

        VBox box =
                new VBox(4);

        box.setPadding(
                new Insets(12)
        );

        box.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;"
        );

        box.getChildren().addAll(

                OrganizerDashboard.label(
                        title,
                        9,
                        OrganizerDashboard.MUTED,
                        true
                ),

                OrganizerDashboard.label(
                        value,
                        21,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        HBox.setHgrow(
                box,
                Priority.ALWAYS
        );

        return box;
    }

    // =========================================================
    // FULL WIDTH
    // =========================================================

    private void makeFullWidth(
            Button... buttons
    ) {

        for (
                Button button :
                buttons
        ) {

            button.setMaxWidth(
                    Double.MAX_VALUE
            );
        }
    }


    public Scene getHomePageScene(Runnable callBackScene) {

        VBox root = new VBox();

root.setSpacing(20);

        root.setPadding(
                new Insets(
                        24,
                        32,
                        32,
                        36
                )
        );

        root.setFillWidth(true);


        callBack = callBackScene;


        // =====================================================
        // HEADER
        // =====================================================

        VBox header =
                new VBox(10);

        header.getChildren().addAll(

                OrganizerDashboard.label(
                        "Plan. Partner. Grow.",
                        30,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Manage your treks, marketing, partnerships and traveler community.",
                        14,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // STATS
        // =====================================================

        HBox stats =
                new HBox(14);

        stats.getChildren().addAll(

                OrganizerDashboard.statCard(
                        "ACTIVE TREKS",
                        "12",
                        "Currently published"
                ),

                OrganizerDashboard.statCard(
                        "BRAND REQUESTS",
                        "7",
                        "3 require action"
                ),

                OrganizerDashboard.statCard(
                        "PARTNERS",
                        "18",
                        "Freelancers connected"
                ),

                OrganizerDashboard.statCard(
                        "MONTHLY REVENUE",
                        "₹84,500",
                        "+18% this month"
                )
        );

        for (javafx.scene.Node card : stats.getChildren()) {
            HBox.setHgrow(
                    card,
                    Priority.ALWAYS
            );
        }

        // =====================================================
        // QUICK ACTIONS
        // =====================================================

        VBox quickActions =
                OrganizerDashboard.card();

        quickActions.setPrefWidth(
                350
        );

        quickActions.getChildren().add(
                OrganizerDashboard.label(
                        "Quick Actions",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        Button createTrek =
                OrganizerDashboard.primaryButton(
                        "+ Create New Trek"
                );

        Button marketingBrands =
                OrganizerDashboard.outlineButton(
                        "Marketing & Brands"
                );

        Button requests =
                OrganizerDashboard.outlineButton(
                        "Brand Requests"
                );

        Button community =
                OrganizerDashboard.outlineButton(
                        "Manage Community"
                );

        Button customChats =
                OrganizerDashboard.outlineButton(
                        "Custom Trip Chats"
                );

        Button tripOperations =
                OrganizerDashboard.outlineButton(
                        "Trip Operations"
                );

        makeFullWidth(
                createTrek,
                marketingBrands,
                requests,
                community,
                customChats,
                tripOperations
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        createTrek.setOnAction(
                e -> navigation.showCreateTrek(scene)
        );

        marketingBrands.setOnAction(
                e -> navigation.showMarketingBrands(scene)
        );

        requests.setOnAction(
                e -> navigation.showRequests(scene)
        );

        community.setOnAction(
                e -> navigation.showCommunity(scene)
        );

        customChats.setOnAction(
                e -> navigation.showCustomNegotiations(scene)
        );

        tripOperations.setOnAction(
                e -> navigation.showTripOperationsView(scene)
        );

        quickActions.getChildren().addAll(

                createTrek,
                marketingBrands,
                requests,
                community,
                customChats,
                tripOperations
        );

        // =====================================================
        // BRAND REQUESTS
        // =====================================================

        VBox requestBox =
                OrganizerDashboard.card();

        requestBox.getChildren().add(
                OrganizerDashboard.label(
                        "Recent Brand Requests",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        requestBox.getChildren().addAll(

                requestRow(
                        "WildTrail India",
                        "Trek sponsorship",
                        "Pending"
                ),

                requestRow(
                        "MountainPro",
                        "Gear partnership",
                        "Pending"
                ),

                requestRow(
                        "TravelSphere",
                        "Event collaboration",
                        "Accepted"
                ),

                requestRow(
                        "ExploreMax",
                        "Travel campaign",
                        "Pending"
                )
        );

        Button viewRequests =
                OrganizerDashboard.outlineButton(
                        "View All Requests ->"
                );

        viewRequests.setMaxWidth(
                Double.MAX_VALUE
        );

        viewRequests.setOnAction(
                e -> navigation.showRequests(scene)
        );

        requestBox.getChildren().add(
                viewRequests
        );

        HBox.setHgrow(
                requestBox,
                Priority.ALWAYS
        );

        // =====================================================
        // MAIN ROW
        // =====================================================

        HBox mainRow =
                new HBox(18);

        mainRow.getChildren().addAll(
                quickActions,
                requestBox
        );

        // =====================================================
        // ORGANIZER COMMUNITY
        // =====================================================

        VBox communityBox =
                OrganizerDashboard.card();

        communityBox.getChildren().addAll(

                OrganizerDashboard.label(
                        "Organizer Community",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Community created by you for your travelers.",
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        HBox communityStats =
                new HBox(15);

        communityStats.getChildren().addAll(

                miniCard(
                        "MEMBERS",
                        "248"
                ),

                miniCard(
                        "DISCUSSIONS",
                        "36"
                ),

                miniCard(
                        "EVENTS",
                        "8"
                )
        );

        Button openCommunity =
                OrganizerDashboard.outlineButton(
                        "Open Community"
                );

        openCommunity.setMaxWidth(
                Double.MAX_VALUE
        );

        openCommunity.setOnAction(
                e -> navigation.showCommunity(scene)
        );

        communityBox.getChildren().addAll(
                communityStats,
                openCommunity
        );

        // =====================================================
        // CUSTOM TRIP NEGOTIATION
        // =====================================================

        VBox customBox =
                OrganizerDashboard.card();

        customBox.getChildren().addAll(

                OrganizerDashboard.label(
                        "Custom Trip Negotiation",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Private chat with travelers before confirming a custom trip.",
                        11,
                        OrganizerDashboard.MUTED,
                        false
                ),

                negotiationRow(
                        "Rahul Patil",
                        "Ladakh Custom Trek",
                        "Negotiating"
                ),

                negotiationRow(
                        "Sneha Joshi",
                        "Valley of Flowers",
                        "New Message"
                ),

                negotiationRow(
                        "Amit Shah",
                        "Spiti Adventure",
                        "Waiting"
                )
        );

        Button openChats =
                OrganizerDashboard.outlineButton(
                        "Open Private Chats"
                );

        openChats.setMaxWidth(
                Double.MAX_VALUE
        );

        openChats.setOnAction(
                e -> navigation.showCustomNegotiations(scene)
        );

        customBox.getChildren().add(
                openChats
        );

        // =====================================================
        // SUBSCRIPTION
        // =====================================================

        VBox subscription =
                OrganizerDashboard.card();

        subscription.getChildren().addAll(

                OrganizerDashboard.label(
                        "Subscription",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "PRO ORGANIZER",
                        12,
                        OrganizerDashboard.GREEN,
                        true
                ),

                OrganizerDashboard.label(
                        "Your organizer plan is currently active.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        Button manageSubscription =
                OrganizerDashboard.outlineButton(
                        "Manage Subscription"
                );

        manageSubscription.setMaxWidth(
                Double.MAX_VALUE
        );

        manageSubscription.setOnAction(
                e -> navigation.showSubscription(scene)
        );

        subscription.getChildren().add(
                manageSubscription
        );

        // =====================================================
        // FINAL UI
        // =====================================================

        root.getChildren().addAll(

                header,
                stats,
                mainRow,
                communityBox,
                customBox,
                subscription
        );
    
        OrganizerSidebar.SceneHolder sceneHolder =
                new OrganizerSidebar.SceneHolder();

        OrganizerSidebar sidebar =
                new OrganizerSidebar();

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Dashboard"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Dashboard",
                        "Overview of your organizer workspace and activity."
                )
        );

        pageRoot.setCenter(
                root
        );

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        sceneHolder.setScene(
                scene
        );

        return scene;
    }
}
