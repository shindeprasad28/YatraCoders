package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class ExploreView extends ScrollPane {

    private final VBox root = new VBox(25);

    public ExploreView(Runnable openTrip) {

        // =====================================================
        // ROOT CONTENT
        // =====================================================

        root.setPadding(
                new Insets(5, 10, 40, 10)
        );

        root.setSpacing(25);

        root.setFillWidth(true);

        root.setStyle(
                "-fx-background-color:" +
                TravelerDashboard.BG + ";"
        );

        // =====================================================
        // SEARCH
        // =====================================================

        TextField search = new TextField();

        search.setPromptText(
                "Search treks, tours, destinations..."
        );

        search.setPrefHeight(48);

        search.setMaxWidth(
                Double.MAX_VALUE
        );

        search.setStyle(
                "-fx-background-color:#0B241B;" +
                "-fx-background-radius:12;" +
                "-fx-border-color:#164B38;" +
                "-fx-border-radius:12;" +
                "-fx-text-fill:#F5F4EE;" +
                "-fx-prompt-text-fill:#71847B;" +
                "-fx-padding:0 18;"
        );

        // =====================================================
        // FILTERS
        // =====================================================

        HBox filters = new HBox(10);

        filters.setAlignment(
                Pos.CENTER_LEFT
        );

        filters.getChildren().addAll(
                chip("All"),
                chip("Treks"),
                chip("Tours"),
                chip("Camping"),
                chip("Weekend"),
                chip("Monsoon")
        );

        // =====================================================
        // FEATURED ADVENTURE
        // =====================================================

        VBox featured =
                featuredTrip(openTrip);

        // =====================================================
        // POPULAR ADVENTURES
        // =====================================================

        Label heading =
                TravelerDashboard.label(
                        "Popular Adventures",
                        22,
                        TravelerDashboard.WHITE,
                        true
                );

        // =====================================================
        // CARDS
        // =====================================================

        FlowPane cards = new FlowPane();

        cards.setHgap(50);
        cards.setVgap(18);

        cards.setPrefWrapLength(900);

        cards.getChildren().addAll(

                tripCard(
                        "/assets/images/rajmachi.jpeg",
                        "Rajmachi Night Trek",
                        "Lonavala",
                        "₹1,499",
                        openTrip
                ),

                tripCard(
                        "/assets/images/harihar.jpeg",
                        "Harihar Fort Trek",
                        "Nashik",
                        "₹1,299",
                        openTrip
                ),

                tripCard(
                        "/assets/images/konkan.jpeg",
                        "Konkan Coastal Camp",
                        "Konkan",
                        "₹2,199",
                        openTrip
                )
        );

        root.getChildren().addAll(
                search,
                filters,
                featured,
                heading,
                cards
        );

        // =====================================================
        // SCROLLPANE
        // =====================================================

        setContent(root);

        setFitToWidth(true);
        setFitToHeight(false);

        setHbarPolicy(
                ScrollBarPolicy.NEVER
        );

        setVbarPolicy(
                ScrollBarPolicy.AS_NEEDED
        );

        setPannable(true);

        setMaxWidth(
                Double.MAX_VALUE
        );

        setMaxHeight(
                Double.MAX_VALUE
        );

        setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );
    }

    // =========================================================
    // FILTER CHIP
    // =========================================================

    private Label chip(String text) {

        Label l =
                TravelerDashboard.label(
                        text,
                        12,
                        TravelerDashboard.TEXT,
                        true
                );

        l.setPadding(
                new Insets(
                        11,
                        18,
                        11,
                        18
                )
        );

        l.setStyle(
                "-fx-background-color:#0B241B;" +
                "-fx-border-color:#164B38;" +
                "-fx-border-radius:20;" +
                "-fx-background-radius:20;" +
                "-fx-cursor:hand;"
        );

        return l;
    }

    // =========================================================
    // FEATURED TRIP
    // =========================================================

    private VBox featuredTrip(
            Runnable openTrip
    ) {

        VBox box = new VBox();

        box.setMaxWidth(
                Double.MAX_VALUE
        );

        box.setPrefHeight(260);

        box.setMinHeight(260);

        box.setMaxHeight(260);

        // -----------------------------------------------------
        // IMAGE
        // -----------------------------------------------------

        ImageView image =
                TravelerDashboard.loadImage(
                        "/assets/images/rajmachi.jpeg",
                        1000,
                        260
                );

        image.setPreserveRatio(false);

        // IMPORTANT:
        // Image full featured-card width घेईल

        StackPane imagePane =
                new StackPane();

        imagePane.setPrefHeight(260);
        imagePane.setMinHeight(260);

        imagePane.setMaxHeight(260);

        imagePane.setMaxWidth(
                Double.MAX_VALUE
        );

        image.fitWidthProperty().bind(
                imagePane.widthProperty()
        );

        image.fitHeightProperty().bind(
                imagePane.heightProperty()
        );

        image.setPreserveRatio(false);

        // -----------------------------------------------------
        // DARK OVERLAY
        // -----------------------------------------------------

        Region darkOverlay =
                new Region();

        darkOverlay.setStyle(
                "-fx-background-color:" +
                "rgba(0,0,0,0.48);"
        );

        darkOverlay.setMaxWidth(
                Double.MAX_VALUE
        );

        darkOverlay.setMaxHeight(
                Double.MAX_VALUE
        );

        // -----------------------------------------------------
        // TEXT
        // -----------------------------------------------------

        VBox text =
                new VBox(9);

        text.setPadding(
                new Insets(28)
        );

        text.setAlignment(
                Pos.BOTTOM_LEFT
        );

        text.setMaxWidth(
                600
        );

        Label tag =
                TravelerDashboard.label(
                        "FEATURED ADVENTURE",
                        11,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                );

        Label title =
                TravelerDashboard.label(
                        "Rajmachi Night Trek",
                        29,
                        TravelerDashboard.WHITE,
                        true
                );

        Label desc =
                TravelerDashboard.label(
                        "A misty night adventure through the Sahyadri ranges.",
                        13,
                        TravelerDashboard.TEXT,
                        false
                );

        Button button =
                TravelerDashboard.primaryButton(
                        "View Adventure  →"
                );

        button.setOnAction(
                e -> openTrip.run()
        );

        text.getChildren().addAll(
                tag,
                title,
                desc,
                button
        );

        // -----------------------------------------------------
        // ADD TO IMAGE
        // -----------------------------------------------------

        imagePane.getChildren().addAll(
                image,
                darkOverlay,
                text
        );

        StackPane.setAlignment(
                text,
                Pos.BOTTOM_LEFT
        );

        // -----------------------------------------------------
        // CARD
        // -----------------------------------------------------

        box.getChildren().add(
                imagePane
        );

        box.setStyle(
                "-fx-background-color:#0B241B;" +
                "-fx-border-color:#164B38;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:18;" +
                "-fx-background-radius:18;"
        );

        return box;
    }

    // =========================================================
    // TRIP CARD
    // =========================================================

    private VBox tripCard(
            String imagePath,
            String name,
            String location,
            String price,
            Runnable action
    ) {

        VBox card =
                new VBox(12);

        ImageView img =
                TravelerDashboard.loadImage(
                        imagePath,
                        280,
                        160
                );

        img.setFitWidth(280);
        img.setFitHeight(160);

        img.setPreserveRatio(false);

        Label n =
                TravelerDashboard.label(
                        name,
                        16,
                        TravelerDashboard.WHITE,
                        true
                );

        Label loc =
                TravelerDashboard.label(
                        "⌖ " + location,
                        12,
                        TravelerDashboard.MUTED,
                        false
                );

        Label p =
                TravelerDashboard.label(
                        price,
                        15,
                        TravelerDashboard.ORANGE_LIGHT,
                        true
                );

        Button b =
                TravelerDashboard.outlineButton(
                        "View Details"
                );

        b.setOnAction(
                e -> action.run()
        );

        VBox details =
                new VBox(
                        6,
                        n,
                        loc,
                        p,
                        b
                );

        details.setPadding(
                new Insets(15)
        );

        card.getChildren().addAll(
                img,
                details
        );

        card.setPrefWidth(280);
        card.setMinWidth(280);

        card.setStyle(
                TravelerDashboard.cardStyle()
        );

        return card;
    }
}