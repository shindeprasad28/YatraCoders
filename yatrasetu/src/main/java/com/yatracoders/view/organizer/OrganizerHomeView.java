package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class OrganizerHomeView extends VBox {

    private final OrganizerDashboard dashboard;

    public OrganizerHomeView(
            OrganizerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        // =====================================================
        // PAGE SPACING
        // =====================================================

        setSpacing(20);

        setPadding(
                new Insets(
                        24,
                        32,
                        32,
                        36
                )
        );

        setFillWidth(true);

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header =
                new VBox(10);

        header.getChildren().addAll(

                OrganizerDashboard.label(
                        "ORGANIZER CONTROL CENTER",
                        11,
                        OrganizerDashboard.ORANGE_LIGHT,
                        true
                ),

                OrganizerDashboard.label(
                        "Plan. Partner. Grow.",
                        30,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Manage your treks, operations, marketing and traveler community.",
                        14,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        getChildren().add(
                header
        );

        // =====================================================
        // TOP STATISTICS
        // =====================================================

        HBox stats =
                new HBox(14);

        VBox activeTreks =
                OrganizerDashboard.statCard(
                        "ACTIVE TREKS",
                        "12",
                        "Currently published"
                );

        VBox activeCampaigns =
                OrganizerDashboard.statCard(
                        "ACTIVE CAMPAIGNS",
                        "8",
                        "Currently running"
                );

        VBox brandRequests =
                OrganizerDashboard.statCard(
                        "BRAND REQUESTS",
                        "7",
                        "3 require action"
                );

        VBox monthlyRevenue =
                OrganizerDashboard.statCard(
                        "MONTHLY REVENUE",
                        "₹84,500",
                        "+18% this month"
                );

        stats.getChildren().addAll(
                activeTreks,
                activeCampaigns,
                brandRequests,
                monthlyRevenue
        );

        for (
                javafx.scene.Node card :
                stats.getChildren()
        ) {

            HBox.setHgrow(
                    card,
                    Priority.ALWAYS
            );
        }

        getChildren().add(
                stats
        );

        // =====================================================
        // QUICK ACTIONS
        // =====================================================

        VBox quickActions =
                OrganizerDashboard.card();

        quickActions.setPrefWidth(
                350
        );

        quickActions.setMinWidth(
                320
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

        Button tripOperations =
                OrganizerDashboard.outlineButton(
                        "Trip Operations"
                );

        Button marketingBrands =
                OrganizerDashboard.outlineButton(
                        "Marketing & Brands"
                );

        Button requests =
                OrganizerDashboard.outlineButton(
                        "Custom Trip Requests"
                );

        Button community =
                OrganizerDashboard.outlineButton(
                        "Manage Community"
                );

        Button chats =
                OrganizerDashboard.outlineButton(
                        "Open Chats"
                );

        makeFullWidth(
                createTrek,
                tripOperations,
                marketingBrands,
                requests,
                community,
                chats
        );

        // =====================================================
        // QUICK ACTION EVENTS
        // =====================================================

        createTrek.setOnAction(
                e -> dashboard.showCreateTrek()
        );

        tripOperations.setOnAction(
                e -> dashboard.showTripOperations()
        );

        marketingBrands.setOnAction(
                e -> dashboard.showMarketingBrands()
        );

        requests.setOnAction(
                e -> dashboard.showCustomRequests()
        );

        community.setOnAction(
                e -> dashboard.showCommunity()
        );

        chats.setOnAction(
                e -> dashboard.showChats()
        );

        quickActions.getChildren().addAll(

                createTrek,
                tripOperations,
                marketingBrands,
                requests,
                community,
                chats
        );

        // =====================================================
        // MARKETING & BRANDS
        // =====================================================

        VBox marketingBox =
                OrganizerDashboard.card();

        marketingBox.setMaxWidth(
                Double.MAX_VALUE
        );

        marketingBox.getChildren().addAll(

                OrganizerDashboard.label(
                        "Marketing & Brands",
                        20,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Manage campaigns, brand sponsorships and creative partners from one workspace.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // -----------------------------------------------------
        // MARKETING STATISTICS
        // -----------------------------------------------------

        HBox marketingStats =
                new HBox(12);

        marketingStats.getChildren().addAll(

                miniCard(
                        "ACTIVE CAMPAIGNS",
                        "8"
                ),

                miniCard(
                        "BRAND REQUESTS",
                        "7"
                ),

                miniCard(
                        "CREATIVE PARTNERS",
                        "18"
                ),

                miniCard(
                        "PARTNERSHIPS",
                        "5"
                )
        );

        // -----------------------------------------------------
        // BRAND REQUEST PREVIEW
        // -----------------------------------------------------

        marketingBox.getChildren().add(
                marketingStats
        );

        marketingBox.getChildren().add(
                marketingRow(
                        "WildTrail India",
                        "Trek Sponsorship",
                        "Pending"
                )
        );

        marketingBox.getChildren().add(
                marketingRow(
                        "MountainPro",
                        "Gear Partnership",
                        "Pending"
                )
        );

        marketingBox.getChildren().add(
                marketingRow(
                        "TravelSphere",
                        "Event Collaboration",
                        "Accepted"
                )
        );

        Button openMarketing =
                OrganizerDashboard.primaryButton(
                        "Open Marketing & Brands"
                );

        openMarketing.setMaxWidth(
                Double.MAX_VALUE
        );

        openMarketing.setOnAction(
                e -> dashboard.showMarketingBrands()
        );

        marketingBox.getChildren().add(
                openMarketing
        );

        // =====================================================
        // MAIN ROW
        // =====================================================

        HBox mainRow =
                new HBox(18);

        mainRow.setFillHeight(
                true
        );

        mainRow.getChildren().addAll(
                quickActions,
                marketingBox
        );

        HBox.setHgrow(
                marketingBox,
                Priority.ALWAYS
        );

        getChildren().add(
                mainRow
        );

        // =====================================================
        // TRIP OPERATIONS
        // =====================================================

        VBox tripOperationsBox =
                OrganizerDashboard.card();

        tripOperationsBox.setMaxWidth(
                Double.MAX_VALUE
        );

        tripOperationsBox.getChildren().addAll(

                OrganizerDashboard.label(
                        "Trip Operations",
                        20,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Manage active trips, current tour groups, explorers and custom trip requests.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // -----------------------------------------------------
        // OPERATION STATISTICS
        // -----------------------------------------------------

        HBox operationStats =
                new HBox(12);

        operationStats.getChildren().addAll(

                miniCard(
                        "ACTIVE TRIPS",
                        "12"
                ),

                miniCard(
                        "UPCOMING",
                        "6"
                ),

                miniCard(
                        "ONGOING",
                        "3"
                ),

                miniCard(
                        "ACTIVE GROUPS",
                        "4"
                )
        );

        tripOperationsBox.getChildren().add(
                operationStats
        );

        // -----------------------------------------------------
        // ACTIVE TRIP PREVIEW
        // -----------------------------------------------------

        tripOperationsBox.getChildren().add(
                operationRow(
                        "Rajmachi Night Trek",
                        "12 Travelers",
                        "Ongoing"
                )
        );

        tripOperationsBox.getChildren().add(
                operationRow(
                        "Harihar Fort Sunrise",
                        "8 Travelers",
                        "Upcoming"
                )
        );

        tripOperationsBox.getChildren().add(
                operationRow(
                        "Konkan Coastal Escape",
                        "5 Travelers",
                        "Upcoming"
                )
        );

        Button openTripOperations =
                OrganizerDashboard.primaryButton(
                        "Open Trip Operations"
                );

        openTripOperations.setMaxWidth(
                Double.MAX_VALUE
        );

        openTripOperations.setOnAction(
                e -> dashboard.showTripOperations()
        );

        tripOperationsBox.getChildren().add(
                openTripOperations
        );

        getChildren().add(
                tripOperationsBox
        );

        // =====================================================
        // ORGANIZER COMMUNITY
        // =====================================================

        VBox communityBox =
                OrganizerDashboard.card();

        communityBox.setMaxWidth(
                Double.MAX_VALUE
        );

        communityBox.getChildren().addAll(

                OrganizerDashboard.label(
                        "Organizer Community",
                        20,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Community created by you for your travelers.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        HBox communityStats =
                new HBox(12);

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
                e -> dashboard.showCommunity()
        );

        communityBox.getChildren().addAll(
                communityStats,
                openCommunity
        );

        getChildren().add(
                communityBox
        );

        // =====================================================
        // CUSTOM TRIP NEGOTIATION
        // =====================================================

        VBox customBox =
                OrganizerDashboard.card();

        customBox.setMaxWidth(
                Double.MAX_VALUE
        );

        customBox.getChildren().addAll(

                OrganizerDashboard.label(
                        "Custom Trip Negotiation",
                        20,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Private traveler ↔ organizer conversations before confirming a custom trip.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        customBox.getChildren().add(
                negotiationRow(
                        "Rahul Patil",
                        "Ladakh Custom Trek",
                        "Negotiating"
                )
        );

        customBox.getChildren().add(
                negotiationRow(
                        "Sneha Joshi",
                        "Valley of Flowers",
                        "New Message"
                )
        );

        customBox.getChildren().add(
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

        // Unified Chats section
        openChats.setOnAction(
                e -> dashboard.showChats()
        );

        customBox.getChildren().add(
                openChats
        );

        getChildren().add(
                customBox
        );

        // =====================================================
        // SUBSCRIPTION
        // =====================================================

        VBox subscription =
                OrganizerDashboard.card();

        subscription.setMaxWidth(
                Double.MAX_VALUE
        );

        subscription.getChildren().addAll(

                OrganizerDashboard.label(
                        "Subscription",
                        20,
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
                e -> dashboard.showSubscription()
        );

        subscription.getChildren().add(
                manageSubscription
        );

        getChildren().add(
                subscription
        );
    }

    // =========================================================
    // MARKETING ROW
    // =========================================================

    private HBox marketingRow(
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
                new VBox(4);

        info.getChildren().addAll(

                OrganizerDashboard.label(
                        brand,
                        14,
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
                        status,
                        11,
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
    // TRIP OPERATION ROW
    // =========================================================

    private HBox operationRow(
            String trip,
            String travelers,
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
                new VBox(4);

        info.getChildren().addAll(

                OrganizerDashboard.label(
                        trip,
                        14,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        travelers,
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

        String statusColor;

        if (
                status.equalsIgnoreCase(
                        "Ongoing"
                )
        ) {

            statusColor =
                    OrganizerDashboard.GREEN;

        } else {

            statusColor =
                    OrganizerDashboard.ORANGE_LIGHT;
        }

        Label statusLabel =
                OrganizerDashboard.label(
                        status,
                        11,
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
                new VBox(4);

        info.getChildren().addAll(

                OrganizerDashboard.label(
                        traveler,
                        14,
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
                        11,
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

        box.setMinWidth(
                120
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
                        10,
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
    // FULL WIDTH BUTTONS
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
}