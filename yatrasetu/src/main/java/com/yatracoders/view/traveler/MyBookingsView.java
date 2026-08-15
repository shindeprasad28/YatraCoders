package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class MyBookingsView extends ScrollPane {

    private final VBox root = new VBox(20);

    public MyBookingsView(Runnable openTrip) {

        // =====================================================
        // ROOT CONTENT
        // =====================================================

        root.setSpacing(20);

        root.setPadding(
                new Insets(5, 10, 40, 10)
        );

        root.setFillWidth(true);

        root.setStyle(
                "-fx-background-color:" +
                TravelerDashboard.BG + ";"
        );

        // =====================================================
        // TABS
        // =====================================================

        HBox tabs = new HBox(10);

        tabs.getChildren().addAll(
                tab("Upcoming"),
                tab("Completed"),
                tab("Requests")
        );

        // =====================================================
        // UPCOMING BOOKING
        // =====================================================

        VBox upcoming =
                booking(
                        "/assets/images/harihar.jpeg",
                        "Harihar Fort Trek",
                        "24 August • 2 Days",
                        "Confirmed",
                        TravelerDashboard.GREEN_BRIGHT,
                        openTrip
                );

        // =====================================================
        // PENDING BOOKING
        // =====================================================

        VBox pending =
                booking(
                        "/assets/images/konkan.jpeg",
                        "Konkan Coastal Camp",
                        "12 September • 3 Days",
                        "Pending",
                        TravelerDashboard.ORANGE_LIGHT,
                        openTrip
                );

        // =====================================================
        // EXTRA BOOKINGS
        // =====================================================

        VBox rajmachi =
                booking(
                        "/assets/images/rajmachi.jpeg",
                        "Rajmachi Night Trek",
                        "28 September • 2 Days",
                        "Confirmed",
                        TravelerDashboard.GREEN_BRIGHT,
                        openTrip
                );

        VBox monsoon =
                booking(
                        "/assets/images/harihar.jpeg",
                        "Harihar Monsoon Trek",
                        "5 October • 1 Day",
                        "Pending",
                        TravelerDashboard.ORANGE_LIGHT,
                        openTrip
                );

        // =====================================================
        // ADD CONTENT
        // =====================================================

        root.getChildren().addAll(
                tabs,
                upcoming,
                pending,
                rajmachi,
                monsoon
        );

        // =====================================================
        // SCROLL PANE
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
    // TAB
    // =========================================================

    private Label tab(String text) {

        Label l =
                TravelerDashboard.label(
                        text,
                        13,
                        TravelerDashboard.TEXT,
                        true
                );

        l.setPadding(
                new Insets(
                        12,
                        20,
                        12,
                        20
                )
        );

        l.setStyle(
                "-fx-background-color:#0B241B;" +
                "-fx-border-color:#164B38;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );

        return l;
    }

    // =========================================================
    // BOOKING CARD
    // =========================================================

    private VBox booking(
            String image,
            String name,
            String date,
            String status,
            String statusColor,
            Runnable action
    ) {

        VBox card =
                new VBox();

        card.setMaxWidth(
                Double.MAX_VALUE
        );

        // =====================================================
        // ROW
        // =====================================================

        HBox row =
                new HBox(20);

        row.setFillHeight(true);

        // =====================================================
        // IMAGE
        // =====================================================

        ImageView img =
                TravelerDashboard.loadImage(
                        image,
                        210,
                        130
                );

        img.setFitWidth(210);
        img.setFitHeight(130);

        img.setPreserveRatio(false);

        // =====================================================
        // INFO
        // =====================================================

        VBox info =
                new VBox(9);

        info.setMaxWidth(
                Double.MAX_VALUE
        );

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

        HBox.setHgrow(
                info,
                Priority.ALWAYS
        );

        // =====================================================
        // ADD ROW
        // =====================================================

        row.getChildren().addAll(
                img,
                info
        );

        // =====================================================
        // CARD
        // =====================================================

        card.getChildren().add(
                row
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