package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class PartnerHomeView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerHomeView(PartnerDashboard dashboard) {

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

        Label title = PartnerDashboard.label(
                "Welcome back, Partner",
                25,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Manage your services, collaborations, requests and partnerships.",
                13,
                PartnerDashboard.MUTED,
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

                PartnerDashboard.statCard(
                        "ACTIVE SERVICES",
                        "08",
                        "Services currently available"
                ),

                PartnerDashboard.statCard(
                        "ORGANIZER REQUESTS",
                        "05",
                        "Requests waiting for response"
                ),

                PartnerDashboard.statCard(
                        "BRAND PROJECTS",
                        "03",
                        "Active brand collaborations"
                ),

                PartnerDashboard.statCard(
                        "EARNINGS",
                        "₹42K",
                        "This month's earnings"
                )
        );

        // =====================================================
        // QUICK ACTIONS
        // =====================================================

        VBox quickCard = PartnerDashboard.card();

        quickCard.getChildren().add(
                PartnerDashboard.label(
                        "Quick Actions",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        HBox actions = new HBox(12);

        Button addService =
                PartnerDashboard.primaryButton(
                        "+ Add Service"
                );

        Button findOrganizers =
                PartnerDashboard.outlineButton(
                        "Find Organizers"
                );

        Button brandServices =
                PartnerDashboard.outlineButton(
                        "Offer to Brands"
                );

        Button requests =
                PartnerDashboard.outlineButton(
                        "View Requests"
                );

        addService.setOnAction(
                e -> dashboard.showServices()
        );

        findOrganizers.setOnAction(
                e -> dashboard.showFindOrganizers()
        );

        brandServices.setOnAction(
                e -> dashboard.showFindBrands()
        );

        requests.setOnAction(
                e -> dashboard.showRequests()
        );

        actions.getChildren().addAll(
                addService,
                findOrganizers,
                brandServices,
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

        VBox requestCard = PartnerDashboard.card();

        HBox requestHeader = new HBox();

        Label requestTitle = PartnerDashboard.label(
                "Recent Requests",
                18,
                PartnerDashboard.WHITE,
                true
        );

        javafx.scene.layout.Region requestSpacer =
                new javafx.scene.layout.Region();

        HBox.setHgrow(
                requestSpacer,
                Priority.ALWAYS
        );

        Button viewAll =
                PartnerDashboard.outlineButton(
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

        VBox serviceCard = PartnerDashboard.card();

        serviceCard.getChildren().add(
                PartnerDashboard.label(
                        "My Services",
                        18,
                        PartnerDashboard.WHITE,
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
                PartnerDashboard.card();

        collaborationCard.getChildren().add(
                PartnerDashboard.label(
                        "How Partner Collaborations Work",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        collaborationCard.getChildren().addAll(

                infoRow(
                        "01",
                        "Approach Organizers",
                        "Find organizers and directly offer your services."
                ),

                infoRow(
                        "02",
                        "Receive Requests",
                        "Organizers can also send service requests to you."
                ),

                infoRow(
                        "03",
                        "Work With Brands",
                        "Offer your photography, video, guide or creative services directly to brands."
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
                PartnerDashboard.outlineButton(
                        "Manage Partner Profile"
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
                PartnerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" +
                PartnerDashboard.BORDER +
                ";" +
                "-fx-border-radius:10;"
        );

        VBox info = new VBox(3);

        info.getChildren().addAll(

                PartnerDashboard.label(
                        name,
                        13,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        type + " • " + service,
                        10,
                        PartnerDashboard.MUTED,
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
                PartnerDashboard.label(
                        status,
                        10,
                        status.equals("Accepted")
                                ? PartnerDashboard.GREEN
                                : status.equals("Pending")
                                ? PartnerDashboard.ORANGE
                                : PartnerDashboard.MUTED,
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

                PartnerDashboard.label(
                        service,
                        12,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        price,
                        10,
                        PartnerDashboard.MUTED,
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
                PartnerDashboard.label(
                        status,
                        10,
                        status.equals("Active")
                                ? PartnerDashboard.GREEN
                                : PartnerDashboard.MUTED,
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
                PartnerDashboard.label(
                        number,
                        13,
                        PartnerDashboard.ORANGE,
                        true
                );

        numberLabel.setMinWidth(
                28
        );

        VBox text = new VBox(3);

        text.getChildren().addAll(

                PartnerDashboard.label(
                        title,
                        13,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        description,
                        11,
                        PartnerDashboard.MUTED,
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