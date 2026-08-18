package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class PartnerProjectView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerProjectView(PartnerDashboard dashboard) {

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

        Label title = PartnerDashboard.label(
                "Projects",
                24,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Manage your organizer and brand projects.",
                12,
                PartnerDashboard.MUTED,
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
                PartnerDashboard.primaryButton("All");

        Button activeButton =
                PartnerDashboard.outlineButton("Active");

        Button pendingButton =
                PartnerDashboard.outlineButton("Pending");

        Button completedButton =
                PartnerDashboard.outlineButton("Completed");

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

        VBox card = PartnerDashboard.card();

        // =====================================================
        // TOP ROW
        // =====================================================

        HBox top = new HBox(12);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox info = new VBox(4);

        Label name = PartnerDashboard.label(
                projectName,
                16,
                PartnerDashboard.WHITE,
                true
        );

        Label clientLabel = PartnerDashboard.label(
                client + " • " + clientType,
                11,
                PartnerDashboard.MUTED,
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

        Label statusLabel = PartnerDashboard.label(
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

                PartnerDashboard.label(
                        "SERVICE",
                        9,
                        PartnerDashboard.MUTED,
                        true
                ),

                PartnerDashboard.label(
                        service,
                        12,
                        PartnerDashboard.WHITE,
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

                PartnerDashboard.label(
                        "PROJECT VALUE",
                        9,
                        PartnerDashboard.MUTED,
                        true
                ),

                PartnerDashboard.label(
                        amount,
                        15,
                        PartnerDashboard.GREEN,
                        true
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button viewButton =
                PartnerDashboard.outlineButton(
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
                return PartnerDashboard.GREEN;

            case "Pending":
                return PartnerDashboard.ORANGE;

            case "Completed":
                return PartnerDashboard.MUTED;

            default:
                return PartnerDashboard.WHITE;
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

                PartnerDashboard.label(
                        projectName,
                        22,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        "Client: " + client,
                        12,
                        PartnerDashboard.MUTED,
                        false
                ),

                PartnerDashboard.label(
                        "Client Type: " + clientType,
                        12,
                        PartnerDashboard.MUTED,
                        false
                ),

                PartnerDashboard.label(
                        "Service: " + service,
                        12,
                        PartnerDashboard.MUTED,
                        false
                ),

                PartnerDashboard.label(
                        "Project Value: " + amount,
                        14,
                        PartnerDashboard.GREEN,
                        true
                ),

                PartnerDashboard.label(
                        "Status: " + status,
                        12,
                        statusColor(status),
                        true
                )
        );

        Button back =
                PartnerDashboard.outlineButton(
                        "Back to Projects"
                );

        back.setOnAction(
                e -> dashboard.showProjects()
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