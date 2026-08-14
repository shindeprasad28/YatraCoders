package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MyBookingsView extends BorderPane {

    public MyBookingsView() {

        setStyle("-fx-background-color:#07130F;");

        VBox content = new VBox(20);
        content.setPadding(new Insets(30));

        Label title = title("My Bookings");

        TabPane tabs = new TabPane();

        tabs.getTabs().addAll(
                tab("Upcoming", upcoming()),
                tab("Completed", completed()),
                tab("Cancelled", cancelled())
        );

        content.getChildren().addAll(
                title,
                tabs
        );

        setCenter(content);
    }

    private Tab tab(
            String name,
            VBox content
    ) {

        Tab tab = new Tab(name);
        tab.setClosable(false);
        tab.setContent(content);

        return tab;
    }

    private VBox upcoming() {

        VBox box = new VBox(14);

        box.getChildren().addAll(
                booking(
                        "Rajmachi Fort Monsoon Trek",
                        "18 Aug 2026",
                        "Confirmed",
                        "#30E36B"
                ),
                booking(
                        "Harihar Fort Adventure",
                        "02 Sep 2026",
                        "Payment Held",
                        "#F28B35"
                )
        );

        return box;
    }

    private VBox completed() {

        VBox box = new VBox(14);

        box.getChildren().add(
                booking(
                        "Kalsubai Sunrise Trek",
                        "12 Jun 2026",
                        "Completed",
                        "#30E36B"
                )
        );

        return box;
    }

    private VBox cancelled() {

        VBox box = new VBox(14);

        box.getChildren().add(
                booking(
                        "Torna Weekend Trek",
                        "20 May 2026",
                        "Cancelled",
                        "#E56B6F"
                )
        );

        return box;
    }

    private HBox booking(
            String trip,
            String date,
            String status,
            String statusColor
    ) {

        HBox card = new HBox(20);

        card.setPadding(new Insets(18));

        card.setStyle(
                "-fx-background-color:#0D2119;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#193B2C;" +
                "-fx-border-radius:14;"
        );

        VBox details = new VBox(7);

        Label name = new Label(trip);

        name.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        Label dateLabel = new Label(
                "📅 " + date
        );

        dateLabel.setStyle(
                "-fx-text-fill:#8EA49A;"
        );

        Label badge = new Label(status);

        badge.setStyle(
                "-fx-text-fill:" + statusColor + ";" +
                "-fx-font-weight:bold;"
        );

        details.getChildren().addAll(
                name,
                dateLabel,
                badge
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button detailsButton =
                new Button("View Details");

        detailsButton.setStyle(
                "-fx-background-color:#173A2A;" +
                "-fx-text-fill:#F4F7F3;" +
                "-fx-background-radius:8;"
        );

        card.getChildren().addAll(
                details,
                spacer,
                detailsButton
        );

        return card;
    }

    private Label title(String text) {

        Label label = new Label(text);

        label.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }
}