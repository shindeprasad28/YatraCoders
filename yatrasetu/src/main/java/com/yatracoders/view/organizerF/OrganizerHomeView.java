package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class OrganizerHomeView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    // =========================================================
    // REQUEST ROW
    // =========================================================

    private static HBox requestRow(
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

    private static HBox negotiationRow(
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

    private static VBox miniCard(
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

    private static void makeFullWidth(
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

    public Scene getOrganizerHomeViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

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
                e -> {
            Login.homeStage.setScene(
                new CreateTrekView().getCreateTrekViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        marketingBrands.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new MarketingBrandsView().getMarketingBrandsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        requests.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new BrandRequestsView().getBrandRequestsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        community.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new OrganizerCommunityView().getOrganizerCommunityViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        customChats.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new OrganizerChatsView().getOrganizerChatsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        tripOperations.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new TripOperationsView().getTripOperationsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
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
                e -> {
            Login.homeStage.setScene(
                new BrandRequestsView().getBrandRequestsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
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
                e -> {
            Login.homeStage.setScene(
                new OrganizerCommunityView().getOrganizerCommunityViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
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
                e -> {
            Login.homeStage.setScene(
                new OrganizerChatsView().getOrganizerChatsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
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
                e -> {
            Login.homeStage.setScene(
                new SubscriptionView().getSubscriptionViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        subscription.getChildren().add(
                manageSubscription
        );

        // =====================================================
        // FINAL UI
        // =====================================================

        viewRoot.getChildren().addAll(

                header,
                stats,
                mainRow,
                communityBox,
                customBox,
                subscription
        );

            viewRoot.setSpacing(20);

        viewRoot.setPadding(
                new Insets(
                        24,
                        32,
                        32,
                        36
                )
        );

        viewRoot.setFillWidth(true);
built = true;
        }
BorderPane root =
                new BorderPane();

        root.setLeft(
                OrganizerSidebar.createSidebar()
        );

        OrganizerSidebar.setActivePage(
                "Dashboard"
        );

        root.setCenter(
                viewRoot
        );

        root.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    
    
    }


    public Scene getHomePageScene(Runnable callBackScene) {
        callBack = callBackScene;
        return getOrganizerHomeViewScene();
    }


    private void back() {
        if (callBack != null) {
            callBack.run();
        }
    }

}