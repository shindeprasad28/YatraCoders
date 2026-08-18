package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class BrandSponsorshipView extends VBox {

    private final BrandDashboard dashboard;

    public BrandSponsorshipView(BrandDashboard brandDashboard) {
        this.dashboard = brandDashboard;
        buildUI();
    }

    private void buildUI() {

        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = BrandDashboard.label(
                "Sponsorships",
                24,
                BrandDashboard.WHITE,
                true
        );

        Label subtitle = BrandDashboard.label(
                "Create sponsorship opportunities and manage organizer sponsorship collaborations.",
                12,
                BrandDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // INTRO CARD
        // =====================================================

        VBox intro = BrandDashboard.card();

        intro.getChildren().addAll(

                BrandDashboard.label(
                        "Sponsorship Opportunities",
                        18,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        "As a Partner, you can approach organizers and offer services such as photography, videography, "
                                + "travel content, social media promotion, guiding and other professional services.",
                        12,
                        BrandDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // AVAILABLE OPPORTUNITIES
        // =====================================================

        Label opportunityTitle = BrandDashboard.label(
                "Available Sponsorship Opportunities",
                18,
                BrandDashboard.WHITE,
                true
        );

        VBox opportunities = new VBox(12);

        opportunities.getChildren().addAll(

                organizerCard(
                        "MountainPro",
                        "Travel Photography Campaign",
                        "Photography",
                        "₹15,000",
                        "Mumbai / Manali",
                        "Open"
                ),

                organizerCard(
                        "AdventureX",
                        "Adventure Reel & Video Campaign",
                        "Videography",
                        "₹25,000",
                        "Himachal Pradesh",
                        "Open"
                ),

                organizerCard(
                        "WildTrail",
                        "Trekking Gear Promotion",
                        "Content Creation",
                        "₹12,000",
                        "Uttarakhand",
                        "Open"
                ),

                organizerCard(
                        "TravelNest",
                        "Travel Influencer Collaboration",
                        "Social Media",
                        "₹10,000",
                        "Pan India",
                        "Open"
                )
        );

        // =====================================================
        // MY COLLABORATIONS
        // =====================================================

        Label collaborationTitle = BrandDashboard.label(
                "My Organizer Collaborations",
                18,
                BrandDashboard.WHITE,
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
                BrandDashboard.primaryButton(
                        "+ Add Organizer Service"
                );

        Button profile =
                BrandDashboard.outlineButton(
                        "Update Service Profile"
                );

        addService.setOnAction(
                e -> showAddOrganizerService()
        );

        profile.setOnAction(
                e -> dashboard.showProfile()
        );

        actions.getChildren().addAll(
                addService,
                profile
        );

        // =====================================================
        // MAIN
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
    // OPPORTUNITY CARD
    // =========================================================

    private VBox organizerCard(
            String organizer,
            String project,
            String service,
            String budget,
            String location,
            String status
    ) {

        VBox card = BrandDashboard.card();

        HBox top = new HBox();

        VBox info = new VBox(4);

        info.getChildren().addAll(

                BrandDashboard.label(
                        organizer,
                        15,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        project,
                        12,
                        BrandDashboard.TEXT,
                        true
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                BrandDashboard.label(
                        "● " + status,
                        11,
                        BrandDashboard.GREEN,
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
                BrandDashboard.outlineButton(
                        "View Details"
                );

        Button approach =
                BrandDashboard.primaryButton(
                        "Approach Organizer"
                );

        approach.setOnAction(
                e -> approachOrganizer(
                        organizer,
                        project
                )
        );

        view.setOnAction(
                e -> showProjectDetails(
                        organizer,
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
            String organizer,
            String service,
            String budget,
            String status
    ) {

        VBox card = BrandDashboard.card();

        HBox row = new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox info = new VBox(4);

        info.getChildren().addAll(

                BrandDashboard.label(
                        organizer,
                        14,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        service,
                        11,
                        BrandDashboard.MUTED,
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

        String statusColor;

        if (status.equals("Completed")) {
            statusColor = BrandDashboard.GREEN;
        } else if (status.equals("In Progress")) {
            statusColor = BrandDashboard.ORANGE;
        } else {
            statusColor = BrandDashboard.MUTED;
        }

        right.getChildren().addAll(

                BrandDashboard.label(
                        budget,
                        13,
                        BrandDashboard.GREEN,
                        true
                ),

                BrandDashboard.label(
                        status,
                        10,
                        statusColor,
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

                BrandDashboard.label(
                        title,
                        9,
                        BrandDashboard.MUTED,
                        true
                ),

                BrandDashboard.label(
                        value,
                        11,
                        BrandDashboard.TEXT,
                        true
                )
        );

        return box;
    }

    // =========================================================
    // APPROACH ORGANIZER
    // =========================================================

    private void approachOrganizer(
            String organizer,
            String project
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Approach Organizer"
        );

        dialog.setHeaderText(
                "Send Service Proposal to " + organizer
        );

        VBox box = new VBox(12);

        box.setPadding(
                new Insets(15)
        );

        Label projectLabel =
                BrandDashboard.label(
                        "Project: " + project,
                        12,
                        BrandDashboard.WHITE,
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
                BrandDashboard.inputStyle()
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
                                        + organizer + "."
                        );
                    }
                }
        );
    }

    // =========================================================
    // PROJECT DETAILS
    // =========================================================

    private void showProjectDetails(
            String organizer,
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
                "Organizer Opportunity"
        );

        alert.setHeaderText(
                organizer + " • " + project
        );

        alert.setContentText(
                "Service: " + service
                        + "\nBudget: " + budget
                        + "\nLocation: " + location
                        + "\n\nYou can approach this organizer with your service proposal."
        );

        alert.showAndWait();
    }

    // =========================================================
    // ADD ORGANIZER SERVICE
    // =========================================================

    private void showAddOrganizerService() {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Add Organizer Service"
        );

        dialog.setHeaderText(
                "Create a service that organizers can hire"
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
                BrandDashboard.inputStyle()
        );

        price.setStyle(
                BrandDashboard.inputStyle()
        );

        description.setStyle(
                BrandDashboard.inputStyle()
        );

        box.getChildren().addAll(

                BrandDashboard.label(
                        "Service",
                        11,
                        BrandDashboard.MUTED,
                        true
                ),

                service,

                BrandDashboard.label(
                        "Starting Price",
                        11,
                        BrandDashboard.MUTED,
                        true
                ),

                price,

                BrandDashboard.label(
                        "Description",
                        11,
                        BrandDashboard.MUTED,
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
                                    "Organizer Service",
                                    "Please enter a service name."
                            );

                            return;
                        }

                        showAlert(
                                "Service Published",
                                "Your organizer service has been added successfully."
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