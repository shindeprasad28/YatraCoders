package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class BrandHomeView extends VBox {

    private final BrandDashboard dashboard;

    public BrandHomeView(BrandDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(22);
        setPadding(new Insets(24, 32, 80, 36));

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = BrandDashboard.label(
                "Welcome back, Brand",
                25,
                BrandDashboard.WHITE,
                true
        );

        Label subtitle = BrandDashboard.label(
                "Manage your products, sponsorships, requests and business opportunities.",
                13,
                BrandDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // STATS
        // =====================================================

        HBox stats = new HBox(14);

        stats.getChildren().addAll(

                BrandDashboard.statCard(
                        "ACTIVE PRODUCTS",
                        "08",
                        "Products currently available"
                ),

                BrandDashboard.statCard(
                        "SPONSORSHIP REQUESTS",
                        "05",
                        "Organizer sponsorship requests"
                ),

                BrandDashboard.statCard(
                        "CAMPAIGNS",
                        "03",
                        "Active brand sponsorships"
                ),

                BrandDashboard.statCard(
                        "EARNINGS",
                        "₹42K",
                        "This month's earnings"
                )
        );

        // =====================================================
        // QUICK ACTIONS
        // =====================================================

        VBox quickCard = BrandDashboard.card();

        quickCard.getChildren().add(
                BrandDashboard.label(
                        "Quick Actions",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        HBox actions = new HBox(12);

        Button addService =
                BrandDashboard.primaryButton(
                        "+ Add Service"
                );

        Button findOrganizers =
                BrandDashboard.outlineButton(
                        "Find Organizers"
                );

        Button brandProducts =
                BrandDashboard.outlineButton(
                        "Offer to Brands"
                );

        Button requests =
                BrandDashboard.outlineButton(
                        "View Requests"
                );

        addService.setOnAction(
                e -> dashboard.showProducts()
        );

        findOrganizers.setOnAction(
                e -> dashboard.showFindOrganizers()
        );

        brandProducts.setOnAction(
                e -> dashboard.showFindPartners()
        );

        requests.setOnAction(
                e -> dashboard.showRequests()
        );

        actions.getChildren().addAll(
                addService,
                findOrganizers,
                brandProducts,
                requests
        );

        quickCard.getChildren().add(actions);

        // =====================================================
        // TWO COLUMN AREA
        // =====================================================

        HBox mainArea = new HBox(18);

        // =====================================================
        // RECENT REQUESTS
        // =====================================================

        VBox requestCard = BrandDashboard.card();

        HBox requestHeader = new HBox();

        Label requestTitle = BrandDashboard.label(
                "Recent Requests",
                18,
                BrandDashboard.WHITE,
                true
        );

        javafx.scene.layout.Region requestSpacer =
                new javafx.scene.layout.Region();

        HBox.setHgrow(
                requestSpacer,
                Priority.ALWAYS
        );

        Button viewAll =
                BrandDashboard.outlineButton(
                        "View All"
                );

        viewAll.setOnAction(
                e -> dashboard.showRequests()
        );

        requestHeader.getChildren().addAll(
                requestTitle,
                requestSpacer,
                viewAll
        );

        requestCard.getChildren().add(
                requestHeader
        );

        requestCard.getChildren().addAll(

                requestRow(
                        "Manali Trek",
                        "Organizer",
                        "Travel photography",
                        "Pending"
                ),

                requestRow(
                        "Himalayan Adventure",
                        "Organizer",
                        "Professional guide",
                        "Accepted"
                ),

                requestRow(
                        "MountainPro",
                        "Brand",
                        "Campaign photography",
                        "Pending"
                ),

                requestRow(
                        "YatraSetu Events",
                        "Organizer",
                        "Video production",
                        "Completed"
                )
        );

        HBox.setHgrow(
                requestCard,
                Priority.ALWAYS
        );

        // =====================================================
        // MY SERVICES
        // =====================================================

        VBox serviceCard = BrandDashboard.card();

        serviceCard.getChildren().add(
                BrandDashboard.label(
                        "My Products",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        serviceCard.getChildren().addAll(

                serviceRow(
                        "Travel Photography",
                        "₹8,000 / trip",
                        "Active"
                ),

                serviceRow(
                        "Trek Guide",
                        "₹2,500 / day",
                        "Active"
                ),

                serviceRow(
                        "Drone Videography",
                        "₹12,000 / project",
                        "Active"
                ),

                serviceRow(
                        "Travel Reels",
                        "₹5,000 / reel",
                        "Draft"
                )
        );

        HBox.setHgrow(
                serviceCard,
                Priority.ALWAYS
        );

        mainArea.getChildren().addAll(
                requestCard,
                serviceCard
        );

        // =====================================================
        // COLLABORATION INFORMATION
        // =====================================================

        VBox collaborationCard =
                BrandDashboard.card();

        collaborationCard.getChildren().add(
                BrandDashboard.label(
                        "How Brand Collaborations Work",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        collaborationCard.getChildren().addAll(

                infoRow(
                        "01",
                        "Approach Organizers",
                        "Find organizers and directly offer your products."
                ),

                infoRow(
                        "02",
                        "Receive Requests",
                        "Organizers can also send service requests to you."
                ),

                infoRow(
                        "03",
                        "Work With Brands",
                        "Offer your photography, video, guide or creative products directly to brands."
                ),

                infoRow(
                        "04",
                        "Complete Projects",
                        "Accept projects, complete the work and track your earnings."
                )
        );

        // =====================================================
        // BOTTOM ACTION
        // =====================================================

        HBox bottom = new HBox();

        bottom.setAlignment(
                Pos.CENTER_RIGHT
        );

        Button profile =
                BrandDashboard.outlineButton(
                        "Manage Brand Profile"
                );

        profile.setOnAction(
                e -> dashboard.showProfile()
        );

        bottom.getChildren().add(
                profile
        );

        // =====================================================
        // ADD EVERYTHING
        // =====================================================

        getChildren().addAll(
                header,
                stats,
                quickCard,
                mainArea,
                collaborationCard,
                bottom
        );
    }

    // =========================================================
    // REQUEST ROW
    // =========================================================

    private HBox requestRow(
            String name,
            String type,
            String service,
            String status
    ) {

        HBox row = new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(12)
        );

        row.setStyle(
                "-fx-background-color:" +
                BrandDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" +
                BrandDashboard.BORDER +
                ";" +
                "-fx-border-radius:10;"
        );

        VBox info = new VBox(3);

        info.getChildren().addAll(

                BrandDashboard.label(
                        name,
                        13,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        type + " • " + service,
                        10,
                        BrandDashboard.MUTED,
                        false
                )
        );

        javafx.scene.layout.Region spacer =
                new javafx.scene.layout.Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                BrandDashboard.label(
                        status,
                        10,
                        status.equals("Accepted")
                                ? BrandDashboard.GREEN
                                : status.equals("Pending")
                                ? BrandDashboard.ORANGE
                                : BrandDashboard.MUTED,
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
    // SERVICE ROW
    // =========================================================

    private HBox serviceRow(
            String service,
            String price,
            String status
    ) {

        HBox row = new HBox(10);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox info = new VBox(3);

        info.getChildren().addAll(

                BrandDashboard.label(
                        service,
                        12,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        price,
                        10,
                        BrandDashboard.MUTED,
                        false
                )
        );

        javafx.scene.layout.Region spacer =
                new javafx.scene.layout.Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                BrandDashboard.label(
                        status,
                        10,
                        status.equals("Active")
                                ? BrandDashboard.GREEN
                                : BrandDashboard.MUTED,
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
    // INFO ROW
    // =========================================================

    private HBox infoRow(
            String number,
            String title,
            String description
    ) {

        HBox row = new HBox(14);

        row.setAlignment(
                Pos.TOP_LEFT
        );

        Label numberLabel =
                BrandDashboard.label(
                        number,
                        13,
                        BrandDashboard.ORANGE,
                        true
                );

        numberLabel.setMinWidth(
                28
        );

        VBox text = new VBox(3);

        text.getChildren().addAll(

                BrandDashboard.label(
                        title,
                        13,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        description,
                        11,
                        BrandDashboard.MUTED,
                        false
                )
        );

        row.getChildren().addAll(
                numberLabel,
                text
        );

        return row;
    }
}