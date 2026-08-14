package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class TripDetailsView extends VBox {

    public TripDetailsView(
            Runnable bookAction,
            Runnable backAction
    ) {

        setSpacing(22);
        setPadding(new Insets(5, 0, 40, 0));

        ImageView hero =
                TravelerDashboard.loadImage(
                        "/assets/images/harihar.jpeg",
                        1100,
                        300
                );

        hero.setPreserveRatio(false);

        Label title =
                TravelerDashboard.label(
                        "Harihar Fort Trek",
                        30,
                        TravelerDashboard.WHITE,
                        true
                );

        Label location =
                TravelerDashboard.label(
                        "⌖ Nashik, Maharashtra   •   2 Days   •   Moderate",
                        13,
                        TravelerDashboard.MUTED,
                        false
                );

        Label description =
                TravelerDashboard.label(
                        "Experience one of Maharashtra's most iconic fort treks. " +
                        "The famous rock-cut steps, misty Sahyadri views and " +
                        "sunrise from the summit make this a memorable adventure.",
                        14,
                        TravelerDashboard.TEXT,
                        false
                );

        HBox info = new HBox(15);

        info.getChildren().addAll(
                infoCard("Duration", "2 Days"),
                infoCard("Difficulty", "Moderate"),
                infoCard("Group", "12 Explorers"),
                infoCard("Starting", "₹1,299")
        );

        VBox itinerary =
                new VBox(13);

        itinerary.setPadding(
                new Insets(22)
        );

        itinerary.setStyle(
                TravelerDashboard.cardStyle()
        );

        itinerary.getChildren().addAll(
                TravelerDashboard.label(
                        "ITINERARY",
                        12,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),
                TravelerDashboard.label(
                        "Day 1 — Arrival • Trek Start • Camp",
                        14,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Day 2 — Sunrise • Summit • Descent • Return",
                        14,
                        TravelerDashboard.WHITE,
                        true
                )
        );

        HBox actions = new HBox(12);

        Button book =
                TravelerDashboard.primaryButton(
                        "Book This Adventure  →"
                );

        book.setOnAction(
                e -> bookAction.run()
        );

        Button back =
                TravelerDashboard.outlineButton(
                        "← Back"
                );

        back.setOnAction(
                e -> backAction.run()
        );

        actions.getChildren().addAll(
                book,
                back
        );

        getChildren().addAll(
                hero,
                title,
                location,
                description,
                info,
                itinerary,
                actions
        );
    }

    private VBox infoCard(
            String title,
            String value
    ) {

        VBox box = new VBox(5);

        box.setPadding(
                new Insets(16)
        );

        box.setStyle(
                TravelerDashboard.cardStyle()
        );

        box.getChildren().addAll(
                TravelerDashboard.label(
                        title,
                        10,
                        TravelerDashboard.MUTED,
                        false
                ),
                TravelerDashboard.label(
                        value,
                        15,
                        TravelerDashboard.WHITE,
                        true
                )
        );

        HBox.setHgrow(
                box,
                Priority.ALWAYS
        );

        return box;
    }
}