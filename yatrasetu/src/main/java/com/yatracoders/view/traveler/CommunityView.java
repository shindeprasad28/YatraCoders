package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CommunityView extends VBox {

    public CommunityView() {

        setSpacing(22);
        setPadding(new Insets(5, 0, 30, 0));

        HBox top = new HBox();

        VBox title = new VBox(5);

        title.getChildren().addAll(
                TravelerDashboard.label(
                        "Traveler Community",
                        25,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Stories, routes and adventures from fellow explorers.",
                        13,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button create =
                TravelerDashboard.primaryButton(
                        "+ Create Post"
                );

        top.getChildren().addAll(
                title,
                spacer,
                create
        );

        HBox tabs = new HBox(10);

        tabs.getChildren().addAll(
                tab("For You"),
                tab("Following"),
                tab("Saved")
        );

        VBox post1 =
                post(
                        "A misty morning at Harihar Fort",
                        "Rohan Mehta",
                        "The climb was challenging but the view from the top was absolutely worth it."
                );

        VBox post2 =
                post(
                        "Planning a Konkan weekend",
                        "Priya Sharma",
                        "Looking for two more travelers interested in a relaxed coastal camping weekend."
                );

        getChildren().addAll(
                top,
                tabs,
                post1,
                post2
        );
    }

    private Label tab(String text) {

        Label l =
                TravelerDashboard.label(
                        text,
                        12,
                        TravelerDashboard.TEXT,
                        true
                );

        l.setPadding(
                new Insets(11, 18, 11, 18)
        );

        l.setStyle(
                "-fx-background-color:#0B241B;" +
                "-fx-border-color:#164B38;" +
                "-fx-border-radius:20;" +
                "-fx-background-radius:20;"
        );

        return l;
    }

    private VBox post(
            String title,
            String author,
            String body
    ) {

        VBox card = new VBox(12);

        Label authorLabel =
                TravelerDashboard.label(
                        "● " + author,
                        12,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                );

        Label heading =
                TravelerDashboard.label(
                        title,
                        18,
                        TravelerDashboard.WHITE,
                        true
                );

        Label text =
                TravelerDashboard.label(
                        body,
                        13,
                        TravelerDashboard.TEXT,
                        false
                );

        Label actions =
                TravelerDashboard.label(
                        "♡  48     💬  12     ↗  Share     ♧ Save",
                        12,
                        TravelerDashboard.MUTED,
                        false
                );

        card.getChildren().addAll(
                authorLabel,
                heading,
                text,
                actions
        );

        card.setPadding(
                new Insets(22)
        );

        card.setStyle(
                TravelerDashboard.cardStyle()
        );

        return card;
    }
}