package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class TravelerSidebar extends VBox {

    private final Consumer<String> navigation;

    public TravelerSidebar(Consumer<String> navigation) {

        this.navigation = navigation;

        setPrefWidth(225);
        setMinWidth(225);
        setMaxWidth(225);

        setPadding(new Insets(24, 14, 18, 14));
        setSpacing(8);

        setStyle(
                "-fx-background-color:#0B1F18;" +
                "-fx-border-color:#18382B;" +
                "-fx-border-width:0 1 0 0;"
        );

        build();
    }

    private void build() {

        VBox brand = new VBox(4);
        brand.setPadding(new Insets(0, 8, 22, 8));

        ImageView logo = createLogo();

        Label appName = new Label("YatraSetu");
        appName.setStyle(
                "-fx-text-fill:#F5F7F4;" +
                "-fx-font-size:21px;" +
                "-fx-font-weight:bold;"
        );

        Label tagline = new Label("Let's Explore Together");
        tagline.setStyle(
                "-fx-text-fill:#8EA69B;" +
                "-fx-font-size:10px;"
        );

        brand.getChildren().addAll(logo, appName, tagline);

        getChildren().add(brand);

        Label menu = sectionTitle("TRAVEL");
        getChildren().add(menu);

        getChildren().addAll(
                navButton("⌂", "Dashboard", "dashboard", true),
                navButton("⌕", "Explore", "explore", false),
                navButton("▣", "My Bookings", "bookings", false),
                navButton("◈", "Marketplace", "marketplace", false),
                navButton("◎", "Community", "community", false)
        );

        Label plan = sectionTitle("PLAN & SUPPORT");
        VBox.setMargin(plan, new Insets(20, 0, 0, 0));

        getChildren().add(plan);

        getChildren().addAll(
                navButton("✦", "AI Assistant", "ai", false),
                navButton("⚙", "Settings", "settings", false),
                navButton("?", "Support", "support", false)
        );

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        getChildren().add(spacer);

        VBox profile = new VBox(4);
        profile.setPadding(new Insets(12));
        profile.setStyle(
                "-fx-background-color:#102A21;" +
                "-fx-background-radius:12;" +
                "-fx-border-color:#1A4635;" +
                "-fx-border-radius:12;"
        );

        Label name = new Label("Traveler");
        name.setStyle(
                "-fx-text-fill:#F4F7F4;" +
                "-fx-font-weight:bold;"
        );

        Label status = new Label("● Explorer account");
        status.setStyle(
                "-fx-text-fill:#30E36B;" +
                "-fx-font-size:10px;"
        );

        profile.getChildren().addAll(name, status);

        getChildren().add(profile);
    }

    private ImageView createLogo() {

        try {

            Image image = new Image(
                    getClass()
                            .getResourceAsStream(
                                    "/assets/images/logo-yt.png"
                            )
            );

            ImageView view = new ImageView(image);
            view.setFitWidth(54);
            view.setFitHeight(54);
            view.setPreserveRatio(true);

            return view;

        } catch (Exception e) {

            return new ImageView();
        }
    }

    private Label sectionTitle(String text) {

        Label label = new Label(text);

        label.setPadding(
                new Insets(8, 8, 5, 8)
        );

        label.setStyle(
                "-fx-text-fill:#5F8274;" +
                "-fx-font-size:9px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }

    private Button navButton(
            String icon,
            String text,
            String key,
            boolean active
    ) {

        Label iconLabel = new Label(icon);

        iconLabel.setStyle(
                "-fx-font-size:17px;" +
                "-fx-text-fill:" +
                (active ? "#30E36B" : "#91A69D") +
                ";"
        );

        Label textLabel = new Label(text);

        textLabel.setStyle(
                "-fx-font-size:13px;" +
                "-fx-font-weight:" +
                (active ? "bold" : "normal") +
                ";" +
                "-fx-text-fill:" +
                (active ? "#F5F8F5" : "#AABAB3") +
                ";"
        );

        javafx.scene.layout.HBox content =
                new javafx.scene.layout.HBox(12);

        content.setAlignment(Pos.CENTER_LEFT);
        content.getChildren().addAll(iconLabel, textLabel);

        Button button = new Button();
        button.setGraphic(content);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(42);
        button.setAlignment(Pos.CENTER_LEFT);

        if (active) {

            button.setStyle(
                    "-fx-background-color:#163D2C;" +
                    "-fx-background-radius:10;" +
                    "-fx-border-color:#245C42;" +
                    "-fx-border-radius:10;"
            );

        } else {

            button.setStyle(
                    "-fx-background-color:transparent;" +
                    "-fx-background-radius:10;"
            );

            button.setOnMouseEntered(e ->
                    button.setStyle(
                            "-fx-background-color:#102A21;" +
                            "-fx-background-radius:10;"
                    )
            );

            button.setOnMouseExited(e ->
                    button.setStyle(
                            "-fx-background-color:transparent;" +
                            "-fx-background-radius:10;"
                    )
            );
        }

        button.setOnAction(e -> navigation.accept(key));

        return button;
    }
}