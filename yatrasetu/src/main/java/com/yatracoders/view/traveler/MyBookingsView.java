package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class MyBookingsView extends VBox {

    public MyBookingsView(Runnable openTrip) {

        setSpacing(20);
        setPadding(new Insets(5, 0, 30, 0));

        HBox tabs = new HBox(10);

        tabs.getChildren().addAll(
                tab("Upcoming"),
                tab("Completed"),
                tab("Requests")
        );

        VBox upcoming =
                booking(
                        "/assets/images/harihar.jpeg",
                        "Harihar Fort Trek",
                        "24 August • 2 Days",
                        "Confirmed",
                        TravelerDashboard.GREEN_BRIGHT,
                        openTrip
                );

        VBox pending =
                booking(
                        "/assets/images/konkan.jpeg",
                        "Konkan Coastal Camp",
                        "12 September • 3 Days",
                        "Pending",
                        TravelerDashboard.ORANGE_LIGHT,
                        openTrip
                );

        getChildren().addAll(
                tabs,
                upcoming,
                pending
        );
    }

    private Label tab(String text) {

        Label l =
                TravelerDashboard.label(
                        text,
                        13,
                        TravelerDashboard.TEXT,
                        true
                );

        l.setPadding(
                new Insets(12, 20, 12, 20)
        );

        l.setStyle(
                "-fx-background-color:#0B241B;" +
                "-fx-border-color:#164B38;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );

        return l;
    }

    private VBox booking(
            String image,
            String name,
            String date,
            String status,
            String statusColor,
            Runnable action
    ) {

        VBox card = new VBox();

        HBox row = new HBox(20);

        ImageView img =
                TravelerDashboard.loadImage(
                        image,
                        210,
                        130
                );

        VBox info = new VBox(9);

        Label title =
                TravelerDashboard.label(
                        name,
                        20,
                        TravelerDashboard.WHITE,
                        true
                );

        Label d =
                TravelerDashboard.label(
                        date,
                        13,
                        TravelerDashboard.MUTED,
                        false
                );

        Label s =
                TravelerDashboard.label(
                        "● " + status,
                        12,
                        statusColor,
                        true
                );

        Button details =
                TravelerDashboard.outlineButton(
                        "View Trip"
                );

        details.setOnAction(
                e -> action.run()
        );

        info.getChildren().addAll(
                title,
                d,
                s,
                details
        );

        row.getChildren().addAll(
                img,
                info
        );

        card.getChildren().add(row);

        card.setPadding(
                new Insets(22)
        );

        card.setStyle(
                TravelerDashboard.cardStyle()
        );

        return card;
    }
}