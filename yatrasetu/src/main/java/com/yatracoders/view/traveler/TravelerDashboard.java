package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class TravelerDashboard extends BorderPane {

    private static final String BG = "#07130F";
    private static final String CARD = "#0D2119";
    private static final String BORDER = "#193B2C";
    private static final String WHITE = "#F4F7F3";
    private static final String MUTED = "#8EA49A";
    private static final String GREEN = "#30E36B";
    private static final String ORANGE = "#F28B35";

    public TravelerDashboard() {

        setStyle("-fx-background-color:" + BG + ";");

        setTop(createHeader());

        ScrollPane scroll = new ScrollPane();
        scroll.setFitToWidth(true);
        scroll.setStyle(
                "-fx-background:#07130F;" +
                "-fx-background-color:#07130F;"
        );

        VBox content = new VBox(22);
        content.setPadding(new Insets(28, 34, 40, 34));

        content.getChildren().addAll(
                createWelcome(),
                createStats(),
                createUpcomingTrip(),
                createLowerSection()
        );

        scroll.setContent(content);

        setCenter(scroll);
    }

    private HBox createHeader() {

        HBox bar = new HBox(18);
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setPadding(new Insets(20, 30, 16, 30));

        Label title = new Label("Traveler Dashboard");

        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:48px;" +
                "-fx-font-weight:bold;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        TextField search = new TextField();
        search.setPromptText("Search trips, treks...");
        search.setPrefWidth(250);

        search.setStyle(
                "-fx-background-color:#0E241B;" +
                "-fx-text-fill:#F4F7F3;" +
                "-fx-prompt-text-fill:#657D72;" +
                "-fx-background-radius:20;" +
                "-fx-border-color:#1A3B2C;" +
                "-fx-border-radius:20;" +
                "-fx-padding:9 16;"
        );

        Button notification = new Button("🔔");
        notification.setStyle(
                "-fx-background-color:#102A20;" +
                "-fx-background-radius:20;" +
                "-fx-text-fill:white;"
        );

        Label profile = new Label("A");
        profile.setAlignment(Pos.CENTER);
        profile.setPrefSize(38, 38);

        profile.setStyle(
                "-fx-background-color:#30E36B;" +
                "-fx-background-radius:20;" +
                "-fx-text-fill:#06120D;" +
                "-fx-font-weight:bold;"
        );

        bar.getChildren().addAll(
                title,
                spacer,
                search,
                notification,
                profile
        );

        return bar;
    }

    private VBox createWelcome() {

        VBox box = new VBox(8);

        Label small = new Label("GOOD EVENING, TRAVELER");

        small.setStyle(
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );

        Label title = new Label(
                "Ready for your next adventure?"
        );

        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:30px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle = new Label(
                "Discover unforgettable places, connect with fellow explorers, and plan your next journey."
        );

        subtitle.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:13px;"
        );

        box.getChildren().addAll(
                small,
                title,
                subtitle
        );

        return box;
    }

    private HBox createStats() {

        HBox row = new HBox(14);

        row.getChildren().addAll(
                statCard("12", "Trips Completed", "↗ 24%"),
                statCard("04", "Upcoming Trips", "Next: Rajmachi"),
                statCard("18", "Saved Places", "Explore more"),
                statCard("07", "Community Posts", "↗ 12%")
        );

        return row;
    }

    private VBox statCard(
            String value,
            String title,
            String footer
    ) {

        VBox card = new VBox(7);

        card.setPadding(new Insets(18));
        card.setPrefHeight(110);

        HBox.setHgrow(card, Priority.ALWAYS);

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:14;"
        );

        Label number = new Label(value);

        number.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:25px;" +
                "-fx-font-weight:bold;"
        );

        Label label = new Label(title);

        label.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:11px;"
        );

        Label bottom = new Label(footer);

        bottom.setStyle(
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-font-size:10px;"
        );

        card.getChildren().addAll(
                number,
                label,
                bottom
        );

        return card;
    }

    private VBox createUpcomingTrip() {

        VBox section = new VBox(12);

        Label heading = sectionTitle(
                "YOUR NEXT ADVENTURE"
        );

        HBox card = new HBox(18);

        card.setPadding(new Insets(16));

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:16;"
        );

        ImageView image = loadImage(
                "/assets/images/rajmachi.jpeg",
                250,
                150
        );

        VBox info = new VBox(10);
        HBox.setHgrow(info, Priority.ALWAYS);

        Label tag = new Label("UPCOMING • 18 AUG 2026");

        tag.setStyle(
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );

        Label name = new Label(
                "Rajmachi Fort Monsoon Trek"
        );

        name.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:21px;" +
                "-fx-font-weight:bold;"
        );

        Label details = new Label(
                "📍 Lonavala, Maharashtra    •    👥 12 Travelers"
        );

        details.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:12px;"
        );

        ProgressBar progress = new ProgressBar(0.68);
        progress.setMaxWidth(Double.MAX_VALUE);

        Label progressText = new Label(
                "Trip preparation 68%"
        );

        progressText.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:10px;"
        );

        Button view = new Button("View Trip");

        view.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-text-fill:#1A1008;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:9;" +
                "-fx-padding:9 18;"
        );

        info.getChildren().addAll(
                tag,
                name,
                details,
                progressText,
                progress,
                view
        );

        card.getChildren().addAll(
                image,
                info
        );

        section.getChildren().addAll(
                heading,
                card
        );

        return section;
    }

    private HBox createLowerSection() {

        HBox row = new HBox(18);

        row.getChildren().addAll(
                createWeatherCard(),
                createRecommendedTrips(),
                createChecklist()
        );

        return row;
    }

    private VBox createWeatherCard() {

        VBox card = baseCard(260);

        Label title = sectionTitle("TODAY'S WEATHER");

        Label temp = new Label("24°C");

        temp.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:34px;" +
                "-fx-font-weight:bold;"
        );

        Label place = new Label(
                "Lonavala • Cloudy"
        );

        place.setStyle(
                "-fx-text-fill:" + MUTED + ";"
        );

        Label rain = new Label(
                "🌧  72% chance of rain"
        );

        rain.setStyle(
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-font-size:11px;"
        );

        Label wind = new Label(
                "Wind 14 km/h   •   Humidity 81%"
        );

        wind.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:10px;"
        );

        card.getChildren().addAll(
                title,
                temp,
                place,
                rain,
                wind
        );

        return card;
    }

    private VBox createRecommendedTrips() {

        VBox card = baseCard(340);

        Label title = sectionTitle(
                "RECOMMENDED FOR YOU"
        );

        HBox trip = miniTrip(
                "/assets/images/harihar.jpeg",
                "Harihar Fort Trek",
                "Nashik • ₹1,499"
        );

        HBox trip2 = miniTrip(
                "/assets/images/konkan.jpeg",
                "Konkan Coastal Escape",
                "Konkan • ₹4,999"
        );

        card.getChildren().addAll(
                title,
                trip,
                trip2
        );

        return card;
    }

    private HBox miniTrip(
            String path,
            String name,
            String detail
    ) {

        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);

        ImageView image =
                loadImage(path, 72, 55);

        VBox text = new VBox(4);

        Label title = new Label(name);

        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        Label sub = new Label(detail);

        sub.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:10px;"
        );

        text.getChildren().addAll(
                title,
                sub
        );

        row.getChildren().addAll(
                image,
                text
        );

        return row;
    }

    private VBox createChecklist() {

        VBox card = baseCard(250);

        Label title = sectionTitle(
                "TREK PREPARATION"
        );

        card.getChildren().addAll(
                title,
                check("Trekking shoes", true),
                check("Rain jacket", true),
                check("First-aid kit", false),
                check("Water bottle", false),
                check("Power bank", false)
        );

        return card;
    }

    private HBox check(
            String text,
            boolean completed
    ) {

        HBox row = new HBox(8);
        row.setAlignment(Pos.CENTER_LEFT);

        Label icon = new Label(
                completed ? "✓" : "○"
        );

        icon.setStyle(
                "-fx-text-fill:" +
                (completed ? GREEN : MUTED) +
                ";"
        );

        Label label = new Label(text);

        label.setStyle(
                "-fx-text-fill:" +
                (completed ? "#A9B9B1" : WHITE) +
                ";"
        );

        row.getChildren().addAll(
                icon,
                label
        );

        return row;
    }

    private VBox baseCard(double width) {

        VBox card = new VBox(10);

        card.setPrefWidth(width);
        card.setPadding(new Insets(18));

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:14;"
        );

        return card;
    }

    private Label sectionTitle(String text) {

        Label label = new Label(text);

        label.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }

    private ImageView loadImage(
            String path,
            double width,
            double height
    ) {

        try {

            Image image = new Image(
                    getClass()
                            .getResourceAsStream(path)
            );

            ImageView view =
                    new ImageView(image);

            view.setFitWidth(width);
            view.setFitHeight(height);
            view.setPreserveRatio(false);

            return view;

        } catch (Exception e) {

            Region placeholder = new Region();

            placeholder.setPrefSize(
                    width,
                    height
            );

            return new ImageView();
        }
    }
}