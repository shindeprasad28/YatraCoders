package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class BrandReviewView extends VBox {

    private final BrandDashboard dashboard;

    public BrandReviewView(BrandDashboard dashboard) {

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

                BrandDashboard.label(
                        "Reviews & Ratings",
                        23,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        "See what organizers and partners say about your work.",
                        12,
                        BrandDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // OVERALL RATING
        // =====================================================

        HBox ratingSection = new HBox(18);

        VBox ratingCard = BrandDashboard.card();

        ratingCard.setPrefWidth(230);

        ratingCard.getChildren().addAll(

                BrandDashboard.label(
                        "Overall Rating",
                        11,
                        BrandDashboard.MUTED,
                        true
                ),

                BrandDashboard.label(
                        "4.8 ★",
                        32,
                        BrandDashboard.ORANGE,
                        true
                ),

                BrandDashboard.label(
                        "Based on 27 reviews",
                        11,
                        BrandDashboard.MUTED,
                        false
                )
        );

        VBox ratingBreakdown = BrandDashboard.card();

        HBox.setHgrow(
                ratingBreakdown,
                Priority.ALWAYS
        );

        ratingBreakdown.getChildren().add(
                BrandDashboard.label(
                        "Rating Breakdown",
                        16,
                        BrandDashboard.WHITE,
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

        Label filterLabel = BrandDashboard.label(
                "Filter:",
                12,
                BrandDashboard.MUTED,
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
                BrandDashboard.CARD_2 +
                ";" +
                "-fx-text-fill:" +
                BrandDashboard.WHITE +
                ";" +
                "-fx-border-color:" +
                BrandDashboard.BORDER +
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
                BrandDashboard.outlineButton(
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
                BrandDashboard.label(
                        stars,
                        12,
                        BrandDashboard.ORANGE,
                        true
                );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label reviewLabel =
                BrandDashboard.label(
                        reviews,
                        11,
                        BrandDashboard.MUTED,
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

        VBox card = BrandDashboard.card();

        HBox top = new HBox(10);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label avatar =
                BrandDashboard.label(
                        name.substring(0, 1),
                        13,
                        BrandDashboard.WHITE,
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
                BrandDashboard.ORANGE +
                ";" +
                "-fx-background-radius:50%;"
        );

        avatarBox.getChildren().add(
                avatar
        );

        VBox user = new VBox(2);

        user.getChildren().addAll(

                BrandDashboard.label(
                        name,
                        13,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        type,
                        10,
                        BrandDashboard.MUTED,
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

                BrandDashboard.label(
                        rating,
                        13,
                        BrandDashboard.ORANGE,
                        true
                ),

                BrandDashboard.label(
                        time,
                        10,
                        BrandDashboard.MUTED,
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
                BrandDashboard.label(
                        message,
                        12,
                        BrandDashboard.MUTED,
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