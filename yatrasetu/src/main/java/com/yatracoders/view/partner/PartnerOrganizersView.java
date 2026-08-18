package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PartnerOrganizersView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerOrganizersView(PartnerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = PartnerDashboard.label(
                "Find Organizers",
                24,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Discover organizers and offer your professional services.",
                12,
                PartnerDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // SEARCH
        // =====================================================

        HBox searchRow = new HBox(10);

        TextField searchField = new TextField();

        searchField.setPromptText(
                "Search organizers, destinations or trek names..."
        );

        searchField.setPrefHeight(42);
        searchField.setMaxWidth(Double.MAX_VALUE);

        searchField.setStyle(
                PartnerDashboard.inputStyle()
        );

        HBox.setHgrow(
                searchField,
                Priority.ALWAYS
        );

        Button searchButton =
                PartnerDashboard.primaryButton(
                        "Search"
                );

        searchButton.setPrefHeight(42);

        searchRow.getChildren().addAll(
                searchField,
                searchButton
        );

        // =====================================================
        // FILTERS
        // =====================================================

        HBox filters = new HBox(10);

        ComboBox<String> location =
                new ComboBox<>();

        location.getItems().addAll(
                "All Locations",
                "Himachal Pradesh",
                "Uttarakhand",
                "Maharashtra",
                "Rajasthan",
                "Goa",
                "Kashmir"
        );

        location.setValue(
                "All Locations"
        );

        ComboBox<String> category =
                new ComboBox<>();

        category.getItems().addAll(
                "All Categories",
                "Trekking",
                "Adventure",
                "Travel",
                "Camping",
                "Bike Trips",
                "Group Tours"
        );

        category.setValue(
                "All Categories"
        );

        styleComboBox(location);
        styleComboBox(category);

        filters.getChildren().addAll(
                location,
                category
        );

        // =====================================================
        // ORGANIZER LIST
        // =====================================================

        VBox organizerList = new VBox(12);

        organizerList.getChildren().addAll(

                organizerCard(
                        "YatraSetu Adventures",
                        "Manali, Himachal Pradesh",
                        "Trekking • Adventure • Group Trips",
                        "24 Active Treks",
                        "4.8",
                        "12"
                ),

                organizerCard(
                        "Mountain Trails India",
                        "Dehradun, Uttarakhand",
                        "Trekking • Camping • Expeditions",
                        "18 Active Treks",
                        "4.7",
                        "9"
                ),

                organizerCard(
                        "WanderPeak Travels",
                        "Pune, Maharashtra",
                        "Bike Trips • Camping • Travel",
                        "11 Active Treks",
                        "4.6",
                        "7"
                ),

                organizerCard(
                        "Himalayan Escape",
                        "Shimla, Himachal Pradesh",
                        "Trekking • Snow Adventures",
                        "16 Active Treks",
                        "4.9",
                        "14"
                )
        );

        // =====================================================
        // INFO CARD
        // =====================================================

        VBox infoCard =
                PartnerDashboard.card();

        infoCard.getChildren().addAll(

                PartnerDashboard.label(
                        "How approaching organizers works",
                        17,
                        PartnerDashboard.WHITE,
                        true
                ),

                infoRow(
                        "01",
                        "Choose an organizer",
                        "Find an organizer whose trips match your professional service."
                ),

                infoRow(
                        "02",
                        "Offer your service",
                        "Send a collaboration request with the service you want to provide."
                ),

                infoRow(
                        "03",
                        "Discuss the project",
                        "Once the organizer accepts, you can discuss pricing, dates and requirements."
                ),

                infoRow(
                        "04",
                        "Complete the collaboration",
                        "Complete the assigned work and track the project from your dashboard."
                )
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                searchRow,
                filters,
                organizerList,
                infoCard
        );
    }

    // =========================================================
    // ORGANIZER CARD
    // =========================================================

    private VBox organizerCard(
            String name,
            String location,
            String services,
            String treks,
            String rating,
            String collaborations
    ) {

        VBox card =
                PartnerDashboard.card();

        HBox top = new HBox(14);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        // =====================================================
        // AVATAR
        // =====================================================

        StackPane avatar =
                new StackPane();

        avatar.setPrefSize(
                54,
                54
        );

        avatar.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.ORANGE +
                ";" +
                "-fx-background-radius:50%;"
        );

        String firstLetter =
                name.substring(0, 1).toUpperCase();

        avatar.getChildren().add(
                PartnerDashboard.label(
                        firstLetter,
                        20,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        // =====================================================
        // ORGANIZER INFO
        // =====================================================

        VBox info = new VBox(4);

        info.getChildren().addAll(

                PartnerDashboard.label(
                        name,
                        16,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        location,
                        11,
                        PartnerDashboard.MUTED,
                        false
                ),

                PartnerDashboard.label(
                        services,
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

        Button approach =
                PartnerDashboard.primaryButton(
                        "Approach"
                );

        approach.setOnAction(
                e -> approachOrganizer(name)
        );

        top.getChildren().addAll(
                avatar,
                info,
                spacer,
                approach
        );

        // =====================================================
        // STATS
        // =====================================================

        HBox stats =
                new HBox(25);

        stats.setPadding(
                new Insets(12, 0, 0, 68)
        );

        stats.getChildren().addAll(

                smallStat(
                        "Treks",
                        treks
                ),

                smallStat(
                        "Rating",
                        "★ " + rating
                ),

                smallStat(
                        "Collaborations",
                        collaborations
                )
        );

        card.getChildren().addAll(
                top,
                stats
        );

        return card;
    }

    // =========================================================
    // SMALL STAT
    // =========================================================

    private VBox smallStat(
            String title,
            String value
    ) {

        VBox box = new VBox(2);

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
                        PartnerDashboard.WHITE,
                        true
                )
        );

        return box;
    }

    // =========================================================
    // INFO ROW
    // =========================================================

    private HBox infoRow(
            String number,
            String title,
            String description
    ) {

        HBox row = new HBox(12);

        row.setAlignment(
                Pos.TOP_LEFT
        );

        Label numberLabel =
                PartnerDashboard.label(
                        number,
                        12,
                        PartnerDashboard.ORANGE,
                        true
                );

        numberLabel.setMinWidth(
                28
        );

        VBox text =
                new VBox(3);

        text.getChildren().addAll(

                PartnerDashboard.label(
                        title,
                        12,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        description,
                        10,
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

    // =========================================================
    // APPROACH ORGANIZER
    // =========================================================

    private void approachOrganizer(
            String organizerName
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Approach Organizer"
        );

        dialog.setHeaderText(
                "Send collaboration request to " +
                organizerName
        );

        VBox box = new VBox(12);

        box.setPadding(
                new Insets(15)
        );

        ComboBox<String> service =
                new ComboBox<>();

        service.getItems().addAll(
                "Travel Photography",
                "Videography",
                "Drone Photography",
                "Professional Guide",
                "Travel Reels",
                "Social Media Content"
        );

        service.setPromptText(
                "Select your service"
        );

        styleComboBox(service);

        TextField price =
                new TextField();

        price.setPromptText(
                "Expected price"
        );

        price.setStyle(
                PartnerDashboard.inputStyle()
        );

        TextArea message =
                new TextArea();

        message.setPromptText(
                "Write a short collaboration message..."
        );

        message.setPrefRowCount(
                5
        );

        message.setWrapText(
                true
        );

        message.setStyle(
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
                        "Expected Price",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),

                price,

                PartnerDashboard.label(
                        "Message",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),

                message
        );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        ButtonType.CANCEL,
                        ButtonType.OK
                );

        dialog.getDialogPane()
                .setContent(
                        box
                );

        Button ok =
                (Button) dialog.getDialogPane()
                        .lookupButton(
                                ButtonType.OK
                        );

        ok.addEventFilter(
                javafx.event.ActionEvent.ACTION,
                event -> {

                    if (
                            service.getValue() == null ||
                            service.getValue().isEmpty()
                    ) {

                        showAlert(
                                "Approach Organizer",
                                "Please select a service."
                        );

                        event.consume();
                        return;
                    }

                    if (
                            message.getText()
                                    .trim()
                                    .isEmpty()
                    ) {

                        showAlert(
                                "Approach Organizer",
                                "Please write a collaboration message."
                        );

                        event.consume();
                    }
                }
        );

        dialog.showAndWait().ifPresent(
                result -> {

                    if (result == ButtonType.OK) {

                        showAlert(
                                "Request Sent",
                                "Your collaboration request has been sent to "
                                        + organizerName + "."
                        );
                    }
                }
        );
    }

    // =========================================================
    // COMBO BOX STYLE
    // =========================================================

    private void styleComboBox(
            ComboBox<String> combo
    ) {

        combo.setPrefHeight(
                40
        );

        combo.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.CARD_2 +
                ";" +
                "-fx-text-fill:" +
                PartnerDashboard.WHITE +
                ";" +
                "-fx-border-color:" +
                PartnerDashboard.BORDER +
                ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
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

        alert.setTitle(
                title
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }
}