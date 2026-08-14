package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CommunityView extends BorderPane {

    public CommunityView() {

        setStyle("-fx-background-color:#07130F;");

        VBox content = new VBox(18);
        content.setPadding(new Insets(30));

        Label title = new Label("Traveler Community");

        title.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        TabPane tabs = new TabPane();

        tabs.getTabs().addAll(
                feedTab("For You"),
                feedTab("Following")
        );

        content.getChildren().addAll(
                title,
                tabs
        );

        setCenter(content);
    }

    private Tab feedTab(String name) {

        VBox feed = new VBox(14);

        feed.getChildren().addAll(
                post(
                        "Rahul Patil",
                        "Just completed Rajmachi during monsoon. The views were incredible! 🌧️🥾",
                        "124 likes • 18 comments"
                ),
                post(
                        "Sneha Joshi",
                        "Looking for recommendations for a beginner-friendly trek near Pune.",
                        "56 likes • 12 comments"
                )
        );

        Tab tab = new Tab(name);
        tab.setClosable(false);
        tab.setContent(feed);

        return tab;
    }

    private VBox post(
            String user,
            String message,
            String stats
    ) {

        VBox card = new VBox(10);

        card.setPadding(new Insets(18));

        card.setStyle(
                "-fx-background-color:#0D2119;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#193B2C;" +
                "-fx-border-radius:14;"
        );

        Label name = new Label(user);

        name.setStyle(
                "-fx-text-fill:#30E36B;" +
                "-fx-font-weight:bold;"
        );

        Label text = new Label(message);

        text.setWrapText(true);

        text.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:14px;"
        );

        Label bottom = new Label(stats);

        bottom.setStyle(
                "-fx-text-fill:#7F978C;" +
                "-fx-font-size:10px;"
        );

        card.getChildren().addAll(
                name,
                text,
                bottom
        );

        return card;
    }
}