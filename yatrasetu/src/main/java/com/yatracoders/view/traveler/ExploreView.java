package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class ExploreView extends BorderPane {

    public ExploreView() {

        setStyle("-fx-background-color:#07130F;");

        VBox content = new VBox(22);
        content.setPadding(new Insets(30));

        Label title = new Label("Explore Trips & Treks");

        title.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Label sub = new Label(
                "Find your next adventure from verified organizers."
        );

        sub.setStyle("-fx-text-fill:#8EA49A;");

        TextField search =
                new TextField();

        search.setPromptText(
                "Search destination, trek or experience..."
        );

        search.setStyle(
                "-fx-background-color:#0D2119;" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:#637970;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#193B2C;" +
                "-fx-border-radius:10;" +
                "-fx-padding:12;"
        );

        FlowPane grid = new FlowPane(18, 18);

        grid.getChildren().addAll(
                tripCard(
                        "/assets/images/rajmachi.jpeg",
                        "Rajmachi Fort Trek",
                        "Lonavala",
                        "₹1,299"
                ),
                tripCard(
                        "/assets/images/harihar.jpeg",
                        "Harihar Fort Trek",
                        "Nashik",
                        "₹1,499"
                ),
                tripCard(
                        "/assets/images/konkan.jpeg",
                        "Konkan Coastal Escape",
                        "Konkan",
                        "₹4,999"
                )
        );

        content.getChildren().addAll(
                title,
                sub,
                search,
                grid
        );

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle(
                "-fx-background:#07130F;" +
                "-fx-background-color:#07130F;"
        );

        setCenter(scroll);
    }

    private VBox tripCard(
            String imagePath,
            String title,
            String location,
            String price
    ) {

        VBox card = new VBox(10);

        card.setPrefWidth(280);
        card.setPadding(new Insets(12));

        card.setStyle(
                "-fx-background-color:#0D2119;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#193B2C;" +
                "-fx-border-radius:14;"
        );

        ImageView image;

        try {

            image = new ImageView(
                    new Image(
                            getClass()
                                    .getResourceAsStream(imagePath)
                    )
            );

        } catch (Exception e) {

            image = new ImageView();
        }

        image.setFitWidth(256);
        image.setFitHeight(145);

        Label name = new Label(title);

        name.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );

        Label loc = new Label(
                "📍 " + location
        );

        loc.setStyle(
                "-fx-text-fill:#8EA49A;" +
                "-fx-font-size:11px;"
        );

        Label cost = new Label(
                price + " / person"
        );

        cost.setStyle(
                "-fx-text-fill:#30E36B;" +
                "-fx-font-weight:bold;"
        );

        Button view = new Button("View Details");

        view.setStyle(
                "-fx-background-color:#F28B35;" +
                "-fx-text-fill:#1A1008;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;"
        );

        card.getChildren().addAll(
                image,
                name,
                loc,
                cost,
                view
        );

        return card;
    }
}