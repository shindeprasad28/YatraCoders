package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PartnerBrandView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerBrandView(PartnerDashboard dashboard) {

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
                "Brand Services",
                24,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Offer your professional services to brands and manage brand collaborations.",
                12,
                PartnerDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // INTRO CARD
        // =====================================================

        VBox intro = PartnerDashboard.card();

        intro.getChildren().addAll(

                PartnerDashboard.label(
                        "Work Directly With Brands",
                        18,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        "As a Partner, you can approach brands and offer services such as photography, videography, "
                        + "travel content, social media promotion, guiding and other professional services.",
                        12,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // BRAND OPPORTUNITIES
        // =====================================================

        Label opportunityTitle = PartnerDashboard.label(
                "Available Brand Opportunities",
                18,
                PartnerDashboard.WHITE,
                true
        );

        VBox opportunities = new VBox(12);

        opportunities.getChildren().addAll(

                brandCard(
                        "MountainPro",
                        "Travel Photography Campaign",
                        "Photography",
                        "₹15,000",
                        "Mumbai / Manali",
                        "Open"
                ),

                brandCard(
                        "AdventureX",
                        "Adventure Reel & Video Campaign",
                        "Videography",
                        "₹25,000",
                        "Himachal Pradesh",
                        "Open"
                ),

                brandCard(
                        "WildTrail",
                        "Trekking Gear Promotion",
                        "Content Creation",
                        "₹12,000",
                        "Uttarakhand",
                        "Open"
                ),

                brandCard(
                        "TravelNest",
                        "Travel Influencer Collaboration",
                        "Social Media",
                        "₹10,000",
                        "Pan India",
                        "Open"
                )
        );

        // =====================================================
        // MY BRAND COLLABORATIONS
        // =====================================================

        Label collaborationTitle = PartnerDashboard.label(
                "My Brand Collaborations",
                18,
                PartnerDashboard.WHITE,
                true
        );

        VBox collaborations = new VBox(12);

        collaborations.getChildren().addAll(

                collaborationCard(
                        "MountainPro",
                        "Travel Photography",
                        "₹15,000",
                        "In Progress"
                ),

                collaborationCard(
                        "GoExplore",
                        "Social Media Content",
                        "₹8,000",
                        "Completed"
                ),

                collaborationCard(
                        "PeakGear",
                        "Product Photography",
                        "₹12,500",
                        "Pending"
                )
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        HBox actions = new HBox(12);

        Button addService =
                PartnerDashboard.primaryButton(
                        "+ Add Brand Service"
                );

        Button profile =
                PartnerDashboard.outlineButton(
                        "Update Service Profile"
                );

        addService.setOnAction(
                e -> showAddBrandService()
        );

        profile.setOnAction(
                e -> dashboard.showProfile()
        );

        actions.getChildren().addAll(
                addService,
                profile
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                intro,
                opportunityTitle,
                opportunities,
                collaborationTitle,
                collaborations,
                actions
        );
    }

    // =========================================================
    // BRAND OPPORTUNITY CARD
    // =========================================================

    private VBox brandCard(
            String brand,
            String project,
            String service,
            String budget,
            String location,
            String status
    ) {

        VBox card = PartnerDashboard.card();

        HBox top = new HBox();

        VBox info = new VBox(4);

        info.getChildren().addAll(

                PartnerDashboard.label(
                        brand,
                        15,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        project,
                        12,
                        PartnerDashboard.TEXT,
                        true
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                PartnerDashboard.label(
                        "● " + status,
                        11,
                        PartnerDashboard.GREEN,
                        true
                );

        top.getChildren().addAll(
                info,
                spacer,
                statusLabel
        );

        HBox details = new HBox(20);

        details.getChildren().addAll(

                detail(
                        "SERVICE",
                        service
                ),

                detail(
                        "BUDGET",
                        budget
                ),

                detail(
                        "LOCATION",
                        location
                )
        );

        HBox buttons = new HBox(10);

        Button view =
                PartnerDashboard.outlineButton(
                        "View Details"
                );

        Button approach =
                PartnerDashboard.primaryButton(
                        "Approach Brand"
                );

        approach.setOnAction(
                e -> approachBrand(brand, project)
        );

        view.setOnAction(
                e -> showProjectDetails(
                        brand,
                        project,
                        service,
                        budget,
                        location
                )
        );

        buttons.getChildren().addAll(
                view,
                approach
        );

        card.getChildren().addAll(
                top,
                details,
                buttons
        );

        return card;
    }

    // =========================================================
    // COLLABORATION CARD
    // =========================================================

    private VBox collaborationCard(
            String brand,
            String service,
            String budget,
            String status
    ) {

        VBox card = PartnerDashboard.card();

        HBox row = new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox info = new VBox(4);

        info.getChildren().addAll(

                PartnerDashboard.label(
                        brand,
                        14,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        service,
                        11,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        VBox right = new VBox(4);

        right.setAlignment(
                Pos.CENTER_RIGHT
        );

        right.getChildren().addAll(

                PartnerDashboard.label(
                        budget,
                        13,
                        PartnerDashboard.GREEN,
                        true
                ),

                PartnerDashboard.label(
                        status,
                        10,
                        status.equals("Completed")
                                ? PartnerDashboard.GREEN
                                : status.equals("In Progress")
                                ? PartnerDashboard.ORANGE
                                : PartnerDashboard.MUTED,
                        true
                )
        );

        row.getChildren().addAll(
                info,
                spacer,
                right
        );

        card.getChildren().add(row);

        return card;
    }

    // =========================================================
    // DETAIL
    // =========================================================

    private VBox detail(
            String title,
            String value
    ) {

        VBox box = new VBox(3);

        box.getChildren().addAll(

                PartnerDashboard.label(
                        title,
                        9,
                        PartnerDashboard.MUTED,
                        true
                ),

                PartnerDashboard.label(
                        value,
                        11,
                        PartnerDashboard.TEXT,
                        true
                )
        );

        return box;
    }

    // =========================================================
    // APPROACH BRAND
    // =========================================================

    private void approachBrand(
            String brand,
            String project
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Approach Brand"
        );

        dialog.setHeaderText(
                "Send Service Proposal to " + brand
        );

        VBox box = new VBox(12);

        box.setPadding(
                new Insets(15)
        );

        Label projectLabel =
                PartnerDashboard.label(
                        "Project: " + project,
                        12,
                        PartnerDashboard.WHITE,
                        true
                );

        TextArea message =
                new TextArea();

        message.setPromptText(
                "Write your proposal, experience and service details..."
        );

        message.setPrefRowCount(6);
        message.setWrapText(true);

        message.setStyle(
                PartnerDashboard.inputStyle()
        );

        box.getChildren().addAll(
                projectLabel,
                message
        );

        dialog.getDialogPane().setContent(
                box
        );

        ButtonType send =
                new ButtonType(
                        "Send Proposal",
                        ButtonBar.ButtonData.OK_DONE
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        send,
                        ButtonType.CANCEL
                );

        dialog.showAndWait().ifPresent(
                result -> {

                    if (result == send) {

                        showAlert(
                                "Proposal Sent",
                                "Your service proposal has been sent to "
                                        + brand + "."
                        );
                    }
                }
        );
    }

    // =========================================================
    // PROJECT DETAILS
    // =========================================================

    private void showProjectDetails(
            String brand,
            String project,
            String service,
            String budget,
            String location
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Brand Opportunity"
        );

        alert.setHeaderText(
                brand + " • " + project
        );

        alert.setContentText(
                "Service: " + service
                        + "\nBudget: " + budget
                        + "\nLocation: " + location
                        + "\n\nYou can approach this brand with your service proposal."
        );

        alert.showAndWait();
    }

    // =========================================================
    // ADD BRAND SERVICE
    // =========================================================

    private void showAddBrandService() {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Add Brand Service"
        );

        dialog.setHeaderText(
                "Create a service that brands can hire"
        );

        VBox box = new VBox(10);

        box.setPadding(
                new Insets(15)
        );

        TextField service =
                new TextField();

        service.setPromptText(
                "Service name"
        );

        TextField price =
                new TextField();

        price.setPromptText(
                "Starting price"
        );

        TextArea description =
                new TextArea();

        description.setPromptText(
                "Describe your service..."
        );

        description.setWrapText(true);

        service.setStyle(
                PartnerDashboard.inputStyle()
        );

        price.setStyle(
                PartnerDashboard.inputStyle()
        );

        description.setStyle(
                PartnerDashboard.inputStyle()
        );

        box.getChildren().addAll(
                PartnerDashboard.label(
                        "Service",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),
                service,

                PartnerDashboard.label(
                        "Starting Price",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),
                price,

                PartnerDashboard.label(
                        "Description",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),
                description
        );

        dialog.getDialogPane().setContent(
                box
        );

        ButtonType save =
                new ButtonType(
                        "Publish Service",
                        ButtonBar.ButtonData.OK_DONE
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        save,
                        ButtonType.CANCEL
                );

        dialog.showAndWait().ifPresent(
                result -> {

                    if (result == save) {

                        if (service.getText().trim().isEmpty()) {

                            showAlert(
                                    "Brand Service",
                                    "Please enter a service name."
                            );

                            return;
                        }

                        showAlert(
                                "Service Published",
                                "Your brand service has been added successfully."
                        );
                    }
                }
        );
    }

    // =========================================================
    // ALERT
    // =========================================================

    private void showAlert(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}