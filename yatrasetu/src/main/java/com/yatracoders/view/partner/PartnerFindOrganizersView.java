package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/**
 * Partner - Find Organizers
 *
 * Partner स्वतः organizers शोधू शकतो आणि
 * organizer ला approach/request पाठवू शकतो.
 */
public class PartnerFindOrganizersView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerFindOrganizersView(PartnerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));

        setStyle(
                "-fx-background-color:" +
                PartnerDashboard.BG + ";"
        );

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = PartnerDashboard.label(
                "Find Organizers",
                22,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Discover organizers and approach them for travel projects.",
                12,
                PartnerDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // SEARCH BAR
        // =====================================================

        HBox searchRow = new HBox(10);

        searchRow.setAlignment(
                Pos.CENTER_LEFT
        );

        TextField searchField = new TextField();

        searchField.setPromptText(
                "Search organizer, location or trek..."
        );

        searchField.setPrefHeight(42);
        searchField.setPrefWidth(430);

        searchField.setStyle(
                PartnerDashboard.inputStyle()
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
        // ORGANIZER LIST
        // =====================================================

        VBox organizerList =
                new VBox(12);

        organizerList.getChildren().addAll(

                organizerCard(
                        "Rahul Sharma",
                        "Adventure Trek Organizer",
                        "Manali • Himachal Pradesh",
                        "Trekking • Camping • Adventure",
                        "4.8",
                        "12 Active Treks"
                ),

                organizerCard(
                        "Priya Patil",
                        "Travel & Trek Organizer",
                        "Pune • Maharashtra",
                        "Trekking • Road Trips • Nature",
                        "4.7",
                        "8 Active Treks"
                ),

                organizerCard(
                        "Amit Verma",
                        "Mountain Expedition Organizer",
                        "Dehradun • Uttarakhand",
                        "Mountaineering • Trekking • Expeditions",
                        "4.9",
                        "15 Active Treks"
                ),

                organizerCard(
                        "Sneha Kulkarni",
                        "Community Travel Organizer",
                        "Mumbai • Maharashtra",
                        "Group Trips • Community • Camping",
                        "4.6",
                        "6 Active Treks"
                )
        );

        // =====================================================
        // INFO CARD
        // =====================================================

        VBox infoCard = PartnerDashboard.card();

        Label infoTitle = PartnerDashboard.label(
                "How it works",
                16,
                PartnerDashboard.WHITE,
                true
        );

        Label infoText = PartnerDashboard.label(
                "Find an organizer, view their profile and send an approach request. "
                + "You can offer your services such as photography, guiding, content creation "
                + "or other professional partner services.",
                12,
                PartnerDashboard.MUTED,
                false
        );

        infoText.setWrapText(true);

        infoCard.getChildren().addAll(
                infoTitle,
                infoText
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                searchRow,
                organizerList,
                infoCard
        );
    }

    // =========================================================
    // ORGANIZER CARD
    // =========================================================

    private VBox organizerCard(
            String name,
            String role,
            String location,
            String services,
            String rating,
            String treks
    ) {

        VBox card =
                PartnerDashboard.card();

        card.setSpacing(12);

        // =====================================================
        // TOP ROW
        // =====================================================

        HBox top =
                new HBox(14);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        // Avatar

        StackPane avatar =
                new StackPane();

        avatar.setPrefSize(
                52,
                52
        );

        avatar.setMinSize(
                52,
                52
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
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        // =====================================================
        // ORGANIZER DETAILS
        // =====================================================

        VBox details =
                new VBox(3);

        Label nameLabel =
                PartnerDashboard.label(
                        name,
                        15,
                        PartnerDashboard.WHITE,
                        true
                );

        Label roleLabel =
                PartnerDashboard.label(
                        role,
                        11,
                        PartnerDashboard.MUTED,
                        false
                );

        Label locationLabel =
                PartnerDashboard.label(
                        location,
                        11,
                        PartnerDashboard.MUTED,
                        false
                );

        details.getChildren().addAll(
                nameLabel,
                roleLabel,
                locationLabel
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        // =====================================================
        // RATING
        // =====================================================

        VBox ratingBox =
                new VBox(2);

        ratingBox.setAlignment(
                Pos.CENTER_RIGHT
        );

        Label ratingLabel =
                PartnerDashboard.label(
                        "★ " + rating,
                        13,
                        PartnerDashboard.GREEN,
                        true
                );

        Label trekLabel =
                PartnerDashboard.label(
                        treks,
                        10,
                        PartnerDashboard.MUTED,
                        false
                );

        ratingBox.getChildren().addAll(
                ratingLabel,
                trekLabel
        );

        top.getChildren().addAll(
                avatar,
                details,
                spacer,
                ratingBox
        );

        // =====================================================
        // SERVICES
        // =====================================================

        Label serviceLabel =
                PartnerDashboard.label(
                        services,
                        11,
                        PartnerDashboard.MUTED,
                        false
                );

        // =====================================================
        // ACTIONS
        // =====================================================

        HBox actions =
                new HBox(10);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button viewProfile =
                PartnerDashboard.outlineButton(
                        "View Profile"
                );

        Button approach =
                PartnerDashboard.primaryButton(
                        "Approach Organizer"
                );

        viewProfile.setOnAction(
                e -> showOrganizerProfile(name)
        );

        approach.setOnAction(
                e -> approachOrganizer(name)
        );

        actions.getChildren().addAll(
                viewProfile,
                approach
        );

        // =====================================================
        // CARD
        // =====================================================

        card.getChildren().addAll(
                top,
                serviceLabel,
                actions
        );

        return card;
    }

    // =========================================================
    // ORGANIZER PROFILE
    // =========================================================

    private void showOrganizerProfile(
            String organizerName
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Organizer Profile"
        );

        alert.setHeaderText(
                organizerName
        );

        alert.setContentText(
                "Organizer profile will show:\n\n"
                + "• Organizer information\n"
                + "• Active treks\n"
                + "• Previous trips\n"
                + "• Ratings and reviews\n"
                + "• Location\n"
                + "• Services\n"
                + "• Contact / approach option"
        );

        alert.showAndWait();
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
                "Send an approach request to "
                + organizerName
        );

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(10)
        );

        Label serviceLabel =
                PartnerDashboard.label(
                        "Your Service",
                        11,
                        PartnerDashboard.MUTED,
                        true
                );

        ComboBox<String> service =
                new ComboBox<>();

        service.getItems().addAll(
                "Photography",
                "Videography",
                "Tour Guide",
                "Content Creation",
                "Social Media Promotion",
                "Graphic Design",
                "Other Professional Service"
        );

        service.setValue(
                "Photography"
        );

        service.setMaxWidth(
                Double.MAX_VALUE
        );

        TextArea message =
                new TextArea();

        message.setPromptText(
                "Write your approach message..."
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
                serviceLabel,
                service,
                message
        );

        dialog.getDialogPane().setContent(
                box
        );

        ButtonType sendButton =
                new ButtonType(
                        "Send Request",
                        ButtonBar.ButtonData.OK_DONE
                );

        ButtonType cancelButton =
                new ButtonType(
                        "Cancel",
                        ButtonBar.ButtonData.CANCEL_CLOSE
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        sendButton,
                        cancelButton
                );

        dialog.setResultConverter(
                button -> {

                    if (button == sendButton) {

                        if (
                                message.getText()
                                        .trim()
                                        .isEmpty()
                        ) {

                            Alert warning =
                                    new Alert(
                                            Alert.AlertType.WARNING
                                    );

                            warning.setTitle(
                                    "Approach Organizer"
                            );

                            warning.setHeaderText(
                                    null
                            );

                            warning.setContentText(
                                    "Please write an approach message."
                            );

                            warning.showAndWait();

                            return null;
                        }

                        Alert success =
                                new Alert(
                                        Alert.AlertType.INFORMATION
                                );

                        success.setTitle(
                                "Request Sent"
                        );

                        success.setHeaderText(
                                "Approach Request Sent"
                        );

                        success.setContentText(
                                "Your "
                                + service.getValue()
                                + " service request has been sent to "
                                + organizerName
                                + "."
                        );

                        success.showAndWait();
                    }

                    return null;
                }
        );

        dialog.showAndWait();
    }
}