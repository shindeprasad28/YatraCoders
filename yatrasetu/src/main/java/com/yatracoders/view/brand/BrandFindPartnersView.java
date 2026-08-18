package com.yatracoders.view.brand;

import com.yatracoders.view.partner.PartnerDashboard;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class BrandFindPartnersView extends VBox {

    private final PartnerDashboard dashboard;

    private final TextField searchField = new TextField();
    private final ComboBox<String> categoryBox = new ComboBox<>();

    public BrandFindPartnersView(BrandDashboard dashboard2) {
        this.dashboard = new PartnerDashboard();
        //TODO Auto-generated constructor stub
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = PartnerDashboard.label(
                "Find Partners",
                24,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Discover professional partners and approach them for brand services.",
                12,
                PartnerDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // SEARCH / FILTER
        // =====================================================

        HBox filters = new HBox(12);

        filters.setAlignment(Pos.CENTER_LEFT);

        searchField.setPromptText(
                "Search partners..."
        );

        searchField.setPrefHeight(42);
        searchField.setPrefWidth(330);

        searchField.setStyle(
                PartnerDashboard.inputStyle()
        );

        categoryBox.getItems().addAll(
                "Partner Categories",
                "Travel",
                "Adventure",
                "Outdoor",
                "Photography",
                "Fashion",
                "Food",
                "Technology",
                "Fitness"
        );

        categoryBox.setValue(
                "Partner Categories"
        );

        categoryBox.setPrefHeight(42);
        categoryBox.setPrefWidth(180);

        categoryBox.setStyle(
                PartnerDashboard.inputStyle()
        );

        Button searchButton =
                PartnerDashboard.primaryButton(
                        "Search"
                );

        searchButton.setPrefHeight(42);

        searchButton.setOnAction(
                e -> searchPartners()
        );

        filters.getChildren().addAll(
                searchField,
                categoryBox,
                searchButton
        );

        // =====================================================
        // BRAND CARDS
        // =====================================================

        FlowPane brandGrid = new FlowPane();

        brandGrid.setHgap(16);
        brandGrid.setVgap(16);
        brandGrid.setPrefWrapLength(950);

        brandGrid.getChildren().addAll(

                brandCard(
                        "MountainPro",
                        "Adventure & Outdoor",
                        "Outdoor equipment, trekking gear and adventure products.",
                        "Looking for trekking creators and travel partners."
                ),

                brandCard(
                        "TravelNest",
                        "Travel",
                        "Travel products and experiences for explorers.",
                        "Interested in travel creators and local partners."
                ),

                brandCard(
                        "GoCam",
                        "Photography",
                        "Action cameras and photography accessories.",
                        "Looking for photographers and adventure creators."
                ),

                brandCard(
                        "UrbanPeak",
                        "Fashion",
                        "Outdoor and travel clothing brand.",
                        "Searching for travel and lifestyle partners."
                ),

                brandCard(
                        "FitTrail",
                        "Fitness",
                        "Fitness and outdoor activity products.",
                        "Looking for trekking and fitness professionals."
                ),

                brandCard(
                        "ExploreX",
                        "Adventure",
                        "Adventure experiences and travel equipment.",
                        "Open for collaboration with travel professionals."
                )
        );

        // =====================================================
        // INFO CARD
        // =====================================================

        VBox info = PartnerDashboard.card();

        Label infoTitle = PartnerDashboard.label(
                "How Partner Partnerships Work",
                17,
                PartnerDashboard.WHITE,
                true
        );

        Label infoText = PartnerDashboard.label(
                "Find a suitable brand, review their partnership requirements " +
                "and send an approach. If the brand accepts, you can discuss " +
                "services, pricing and collaboration details.",
                12,
                PartnerDashboard.MUTED,
                false
        );

        infoText.setWrapText(true);

        info.getChildren().addAll(
                infoTitle,
                infoText
        );

        getChildren().addAll(
                header,
                filters,
                brandGrid,
                info
        );
    }

    // =========================================================
    // BRAND CARD
    // =========================================================

    private VBox brandCard(
            String name,
            String category,
            String description,
            String requirement
    ) {

        VBox card = PartnerDashboard.card();

        card.setPrefWidth(300);
        card.setMinHeight(235);

        // =====================================================
        // BRAND HEADER
        // =====================================================

        HBox brandHeader = new HBox(12);

        brandHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        StackPane logoBox = new StackPane();

        logoBox.setPrefSize(
                52,
                52
        );

        logoBox.setMinSize(
                52,
                52
        );

        logoBox.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.GREEN_DARK +
                ";" +
                "-fx-background-radius:14;"
        );

        Label logo = PartnerDashboard.label(
                name.substring(0, 1),
                21,
                PartnerDashboard.GREEN,
                true
        );

        logoBox.getChildren().add(
                logo
        );

        VBox brandInfo = new VBox(3);

        Label nameLabel = PartnerDashboard.label(
                name,
                15,
                PartnerDashboard.WHITE,
                true
        );

        Label categoryLabel = PartnerDashboard.label(
                category,
                10,
                PartnerDashboard.ORANGE,
                true
        );

        brandInfo.getChildren().addAll(
                nameLabel,
                categoryLabel
        );

        brandHeader.getChildren().addAll(
                logoBox,
                brandInfo
        );

        // =====================================================
        // DESCRIPTION
        // =====================================================

        Label descriptionLabel =
                PartnerDashboard.label(
                        description,
                        11,
                        PartnerDashboard.MUTED,
                        false
                );

        descriptionLabel.setWrapText(true);

        // =====================================================
        // REQUIREMENT
        // =====================================================

        VBox requirementBox = new VBox(4);

        Label requirementTitle =
                PartnerDashboard.label(
                        "Partnership Need",
                        10,
                        PartnerDashboard.MUTED,
                        true
                );

        Label requirementLabel =
                PartnerDashboard.label(
                        requirement,
                        11,
                        PartnerDashboard.TEXT,
                        false
                );

        requirementLabel.setWrapText(true);

        requirementBox.getChildren().addAll(
                requirementTitle,
                requirementLabel
        );

        // =====================================================
        // BUTTONS
        // =====================================================

        HBox actions = new HBox(8);

        Button viewButton =
                PartnerDashboard.outlineButton(
                        "View"
                );

        Button approachButton =
                PartnerDashboard.primaryButton(
                        "Approach"
                );

        HBox.setHgrow(
                viewButton,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                approachButton,
                Priority.ALWAYS
        );

        viewButton.setMaxWidth(
                Double.MAX_VALUE
        );

        approachButton.setMaxWidth(
                Double.MAX_VALUE
        );

        viewButton.setOnAction(
                e -> showPartnerDetails(
                        name,
                        category,
                        description,
                        requirement
                )
        );

        approachButton.setOnAction(
                e -> approachPartner(name)
        );

        actions.getChildren().addAll(
                viewButton,
                approachButton
        );

        card.getChildren().addAll(
                brandHeader,
                descriptionLabel,
                requirementBox,
                actions
        );

        return card;
    }

    // =====================================================
    // SEARCH
    // =====================================================

    private void searchPartners() {

        String search =
                searchField.getText()
                        .trim();

        String category =
                categoryBox.getValue();

        String message;

        if (search.isEmpty()) {

            message =
                    "Showing partners from: " +
                    category;

        } else {

            message =
                    "Searching for \"" +
                    search +
                    "\" in " +
                    category +
                    ".";
        }

        showAlert(
                "Partner Search",
                message
        );
    }

    // =====================================================
    // BRAND DETAILS
    // =====================================================

    private void showPartnerDetails(
            String name,
            String category,
            String description,
            String requirement
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Partner Details"
        );

        alert.setHeaderText(
                name
        );

        alert.setContentText(
                "Category: " +
                category +
                "\n\n" +
                description +
                "\n\n" +
                "Partnership Need:\n" +
                requirement
        );

        alert.showAndWait();
    }

    // =====================================================
    // APPROACH BRAND
    // =====================================================

    private void approachPartner(
            String brandName
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Approach Partner"
        );

        alert.setHeaderText(
                "Approach " + brandName
        );

        alert.setContentText(
                "Do you want to send a partnership approach to " +
                brandName +
                "?"
        );

        ButtonType send =
                new ButtonType(
                        "Send Approach"
                );

        ButtonType cancel =
                new ButtonType(
                        "Cancel",
                        ButtonBar.ButtonData.CANCEL_CLOSE
                );

        alert.getButtonTypes().setAll(
                send,
                cancel
        );

        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (result == send) {

                                showAlert(
                                        "Approach Sent",
                                        "Your partnership approach has been sent to " +
                                        brandName +
                                        "."
                                );
                            }
                        }
                );
    }

    // =====================================================
    // ALERT
    // =====================================================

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