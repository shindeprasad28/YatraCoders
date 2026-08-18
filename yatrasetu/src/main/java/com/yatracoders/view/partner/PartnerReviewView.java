package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PartnerReviewView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerReviewView(PartnerDashboard dashboard) {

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

        header.getChildren().addAll(

                PartnerDashboard.label(
                        "Reviews & Ratings",
                        23,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        "See what organizers and brands say about your work.",
                        12,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // OVERALL RATING
        // =====================================================

        HBox ratingSection = new HBox(18);

        VBox ratingCard = PartnerDashboard.card();

        ratingCard.setPrefWidth(230);

        ratingCard.getChildren().addAll(

                PartnerDashboard.label(
                        "Overall Rating",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),

                PartnerDashboard.label(
                        "4.8 ★",
                        32,
                        PartnerDashboard.ORANGE,
                        true
                ),

                PartnerDashboard.label(
                        "Based on 27 reviews",
                        11,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        VBox ratingBreakdown = PartnerDashboard.card();

        HBox.setHgrow(
                ratingBreakdown,
                Priority.ALWAYS
        );

        ratingBreakdown.getChildren().add(
                PartnerDashboard.label(
                        "Rating Breakdown",
                        16,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        ratingBreakdown.getChildren().addAll(
                ratingRow("5 ★", "22 reviews"),
                ratingRow("4 ★", "3 reviews"),
                ratingRow("3 ★", "1 review"),
                ratingRow("2 ★", "1 review"),
                ratingRow("1 ★", "0 reviews")
        );

        ratingSection.getChildren().addAll(
                ratingCard,
                ratingBreakdown
        );

        // =====================================================
        // FILTER
        // =====================================================

        HBox filterBar = new HBox(10);

        filterBar.setAlignment(
                Pos.CENTER_LEFT
        );

        Label filterLabel = PartnerDashboard.label(
                "Filter:",
                12,
                PartnerDashboard.MUTED,
                true
        );

        ComboBox<String> filter =
                new ComboBox<>();

        filter.getItems().addAll(
                "All Reviews",
                "Organizer Reviews",
                "Brand Reviews",
                "5 Star",
                "4 Star",
                "3 Star"
        );

        filter.setValue(
                "All Reviews"
        );

        filter.setPrefWidth(180);

        filter.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.CARD_2 +
                ";" +
                "-fx-text-fill:" +
                PartnerDashboard.WHITE +
                ";" +
                "-fx-border-color:" +
                PartnerDashboard.BORDER +
                ";" +
                "-fx-background-radius:9;" +
                "-fx-border-radius:9;"
        );

        filterBar.getChildren().addAll(
                filterLabel,
                filter
        );

        // =====================================================
        // REVIEWS
        // =====================================================

        VBox reviews = new VBox(12);

        reviews.getChildren().addAll(

                reviewCard(
                        "Rahul Sharma",
                        "Organizer",
                        "5.0 ★",
                        "Amazing experience working together. The photography quality was excellent and the delivery was on time.",
                        "2 days ago"
                ),

                reviewCard(
                        "MountainPro",
                        "Brand",
                        "4.8 ★",
                        "Professional, creative and very easy to work with. The campaign photos turned out really well.",
                        "5 days ago"
                ),

                reviewCard(
                        "Priya Travel Co.",
                        "Organizer",
                        "4.5 ★",
                        "Great guide and photographer. Communication was smooth throughout the trip.",
                        "1 week ago"
                ),

                reviewCard(
                        "YatraSetu Events",
                        "Organizer",
                        "5.0 ★",
                        "Highly recommended partner. Very professional and cooperative.",
                        "2 weeks ago"
                )
        );

        // =====================================================
        // BACK BUTTON
        // =====================================================

        Button back =
                PartnerDashboard.outlineButton(
                        "Back to Dashboard"
                );

        back.setOnAction(
                e -> dashboard.showHome()
        );

        HBox bottom = new HBox(back);

        bottom.setAlignment(
                Pos.CENTER_RIGHT
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                ratingSection,
                filterBar,
                reviews,
                bottom
        );
    }

    // =========================================================
    // RATING ROW
    // =========================================================

    private HBox ratingRow(
            String stars,
            String reviews
    ) {

        HBox row = new HBox(10);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        Label starLabel =
                PartnerDashboard.label(
                        stars,
                        12,
                        PartnerDashboard.ORANGE,
                        true
                );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label reviewLabel =
                PartnerDashboard.label(
                        reviews,
                        11,
                        PartnerDashboard.MUTED,
                        false
                );

        row.getChildren().addAll(
                starLabel,
                spacer,
                reviewLabel
        );

        return row;
    }

    // =========================================================
    // REVIEW CARD
    // =========================================================

    private VBox reviewCard(
            String name,
            String type,
            String rating,
            String message,
            String time
    ) {

        VBox card = PartnerDashboard.card();

        HBox top = new HBox(10);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label avatar =
                PartnerDashboard.label(
                        name.substring(0, 1),
                        13,
                        PartnerDashboard.WHITE,
                        true
                );

        StackPane avatarBox =
                new StackPane();

        avatarBox.setPrefSize(
                40,
                40
        );

        avatarBox.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.ORANGE +
                ";" +
                "-fx-background-radius:50%;"
        );

        avatarBox.getChildren().add(
                avatar
        );

        VBox user = new VBox(2);

        user.getChildren().addAll(

                PartnerDashboard.label(
                        name,
                        13,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        type,
                        10,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        VBox ratingBox = new VBox(2);

        ratingBox.setAlignment(
                Pos.CENTER_RIGHT
        );

        ratingBox.getChildren().addAll(

                PartnerDashboard.label(
                        rating,
                        13,
                        PartnerDashboard.ORANGE,
                        true
                ),

                PartnerDashboard.label(
                        time,
                        10,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        top.getChildren().addAll(
                avatarBox,
                user,
                spacer,
                ratingBox
        );

        Label messageLabel =
                PartnerDashboard.label(
                        message,
                        12,
                        PartnerDashboard.MUTED,
                        false
                );

        messageLabel.setMaxWidth(
                Double.MAX_VALUE
        );

        card.getChildren().addAll(
                top,
                messageLabel
        );

        return card;
    }
}