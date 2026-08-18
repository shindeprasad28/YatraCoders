package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class BrandCampaignView extends VBox {

    private final BrandDashboard dashboard;

    public BrandCampaignView(BrandDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(20);
        setPadding(new Insets(24, 32, 80, 36));

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = BrandDashboard.label(
                "Campaigns",
                24,
                BrandDashboard.WHITE,
                true
        );

        Label subtitle = BrandDashboard.label(
                "Manage your organizer and brand campaigns.",
                12,
                BrandDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // FILTERS
        // =====================================================

        HBox filters = new HBox(10);

        Button allButton =
                BrandDashboard.primaryButton("All");

        Button activeButton =
                BrandDashboard.outlineButton("Active");

        Button pendingButton =
                BrandDashboard.outlineButton("Pending");

        Button completedButton =
                BrandDashboard.outlineButton("Completed");

        filters.getChildren().addAll(
                allButton,
                activeButton,
                pendingButton,
                completedButton
        );

        // =====================================================
        // PROJECT LIST
        // =====================================================

        VBox projectList = new VBox(12);

        projectList.getChildren().addAll(

                projectCard(
                        "Manali Trek Photography",
                        "Yatra Adventures",
                        "Organizer",
                        "Travel Photography",
                        "₹8,000",
                        "Active"
                ),

                projectCard(
                        "Himalayan Adventure Campaign",
                        "MountainPro",
                        "Brand",
                        "Photography + Reels",
                        "₹25,000",
                        "Active"
                ),

                projectCard(
                        "Ladakh Group Trip",
                        "YatraSetu Organizer",
                        "Organizer",
                        "Professional Trek Guide",
                        "₹12,500",
                        "Pending"
                ),

                projectCard(
                        "Winter Travel Campaign",
                        "TravelGear India",
                        "Brand",
                        "Content Creation",
                        "₹18,000",
                        "Completed"
                )
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                filters,
                projectList
        );
    }

    // =========================================================
    // PROJECT CARD
    // =========================================================

    private VBox projectCard(
            String projectName,
            String client,
            String clientType,
            String service,
            String amount,
            String status
    ) {

        VBox card = BrandDashboard.card();

        // =====================================================
        // TOP ROW
        // =====================================================

        HBox top = new HBox(12);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox info = new VBox(4);

        Label name = BrandDashboard.label(
                projectName,
                16,
                BrandDashboard.WHITE,
                true
        );

        Label clientLabel = BrandDashboard.label(
                client + " • " + clientType,
                11,
                BrandDashboard.MUTED,
                false
        );

        info.getChildren().addAll(
                name,
                clientLabel
        );

        HBox.setHgrow(
                info,
                Priority.ALWAYS
        );

        Label statusLabel = BrandDashboard.label(
                status,
                11,
                statusColor(status),
                true
        );

        top.getChildren().addAll(
                info,
                statusLabel
        );

        // =====================================================
        // SERVICE
        // =====================================================

        VBox serviceBox = new VBox(4);

        serviceBox.getChildren().addAll(

                BrandDashboard.label(
                        "SERVICE",
                        9,
                        BrandDashboard.MUTED,
                        true
                ),

                BrandDashboard.label(
                        service,
                        12,
                        BrandDashboard.WHITE,
                        false
                )
        );

        // =====================================================
        // BOTTOM ROW
        // =====================================================

        HBox bottom = new HBox(12);

        bottom.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox amountBox = new VBox(3);

        amountBox.getChildren().addAll(

                BrandDashboard.label(
                        "PROJECT VALUE",
                        9,
                        BrandDashboard.MUTED,
                        true
                ),

                BrandDashboard.label(
                        amount,
                        15,
                        BrandDashboard.GREEN,
                        true
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button viewButton =
                BrandDashboard.outlineButton(
                        "View Project"
                );

        viewButton.setOnAction(
                e -> showProjectDetails(
                        projectName,
                        client,
                        clientType,
                        service,
                        amount,
                        status
                )
        );

        bottom.getChildren().addAll(
                amountBox,
                spacer,
                viewButton
        );

        card.getChildren().addAll(
                top,
                serviceBox,
                bottom
        );

        return card;
    }

    // =========================================================
    // STATUS COLOR
    // =========================================================

    private String statusColor(
            String status
    ) {

        switch (status) {

            case "Active":
                return BrandDashboard.GREEN;

            case "Pending":
                return BrandDashboard.ORANGE;

            case "Completed":
                return BrandDashboard.MUTED;

            default:
                return BrandDashboard.WHITE;
        }
    }

    // =========================================================
    // PROJECT DETAILS
    // =========================================================

    private void showProjectDetails(
            String projectName,
            String client,
            String clientType,
            String service,
            String amount,
            String status
    ) {

        VBox details =
                new VBox(12);

        details.setPadding(
                new Insets(20)
        );

        details.getChildren().addAll(

                BrandDashboard.label(
                        projectName,
                        22,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        "Client: " + client,
                        12,
                        BrandDashboard.MUTED,
                        false
                ),

                BrandDashboard.label(
                        "Client Type: " + clientType,
                        12,
                        BrandDashboard.MUTED,
                        false
                ),

                BrandDashboard.label(
                        "Service: " + service,
                        12,
                        BrandDashboard.MUTED,
                        false
                ),

                BrandDashboard.label(
                        "Project Value: " + amount,
                        14,
                        BrandDashboard.GREEN,
                        true
                ),

                BrandDashboard.label(
                        "Status: " + status,
                        12,
                        statusColor(status),
                        true
                )
        );

        Button back =
                BrandDashboard.outlineButton(
                        "Back to Campaigns"
                );

        back.setOnAction(
                e -> dashboard.showCampaigns()
        );

        details.getChildren().add(
                back
        );

        setSpacing(10);
        getChildren().setAll(
                details
        );
    }
}