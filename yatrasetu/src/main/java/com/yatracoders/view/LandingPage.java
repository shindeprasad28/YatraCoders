package com.yatracoders.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class LandingPage extends Application {

    // =========================
    // COLORS
    // =========================

    private static final String BACKGROUND = "#0F1413";
    private static final String DARK_BACKGROUND = "#0A0F0E";
    private static final String ORANGE = "#F47A20";
    private static final String GREEN = "#A7D638";
    private static final String TEXT = "#DFE3E1";
    private static final String MUTED = "#DEC1B1";

    // =========================
    // START APPLICATION
    // =========================

    @Override
    public void start(Stage primaryStage) {

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color: " + BACKGROUND + ";"
        );

        // Navbar
        root.setTop(createNavbar());

        // Main Landing Page
        root.setCenter(createHero());

        // Footer
        root.setBottom(createFooter());

        // Scene
        Scene scene = new Scene(
                root,
                1200,
                720
        );

        // Primary Stage
        primaryStage.setTitle(
                "YatraSetu - Premium AI Travel Concierge"
        );

        primaryStage.setScene(scene);

        primaryStage.setMinWidth(1200);
        primaryStage.setMinHeight(720);

        primaryStage.show();
    }

    // =========================
    // NAVBAR
    // =========================

    private HBox createNavbar() {

        HBox navbar = new HBox();

        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setSpacing(25);
        navbar.setPadding(
                new Insets(14, 60, 14, 60)
        );

        navbar.setStyle(
                "-fx-background-color: rgba(15,20,19,0.96);" +
                "-fx-border-color: #202725;" +
                "-fx-border-width: 0 0 1 0;"
        );

        // -------------------------
        // LOGO
        // -------------------------

        Label logoIcon = new Label("✦");

        logoIcon.setTextFill(
                Color.web(GREEN)
        );

        logoIcon.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        18
                )
        );

        Label yatra = new Label("Yatra");

        yatra.setTextFill(
                Color.web(ORANGE)
        );

        yatra.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        16
                )
        );

        Label setu = new Label("Setu");

        setu.setTextFill(
                Color.web(GREEN)
        );

        setu.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        16
                )
        );

        HBox logo = new HBox(
                2,
                logoIcon,
                yatra,
                setu
        );

        logo.setAlignment(
                Pos.CENTER_LEFT
        );

        logo.setMinWidth(145);

        // -------------------------
        // NAVIGATION
        // -------------------------

        Button home = navigationButton(
                "Home",
                true
        );

        Button trips = navigationButton(
                "Trips & Treks",
                false
        );

        Button about = navigationButton(
                "About",
                false
        );

        Button team = navigationButton(
                "Our Team",
                false
        );

        Button contact = navigationButton(
                "Contact",
                false
        );

        HBox navigation = new HBox(
                28,
                home,
                trips,
                about,
                team,
                contact
        );

        navigation.setAlignment(
                Pos.CENTER
        );

        // -------------------------
        // SPACER
        // -------------------------

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        // -------------------------
        // SEARCH BUTTON
        // -------------------------

        Button searchButton = iconButton("⌕");

        searchButton.setOnAction(event -> {

            System.out.println(
                    "Search clicked"
            );

        });

        // -------------------------
        // GET STARTED
        // -------------------------

        Button getStarted = orangeButton(
                "Get Started",
                13,
                10,
                22
        );

        getStarted.setOnAction(event -> {

            System.out.println(
                    "Get Started clicked"
            );

        });

        // -------------------------
        // ACTIONS
        // -------------------------

        HBox actions = new HBox(
                10,
                searchButton,
                getStarted
        );

        actions.setAlignment(
                Pos.CENTER_RIGHT
        );

        // -------------------------
        // ADD TO NAVBAR
        // -------------------------

        navbar.getChildren().addAll(
                logo,
                navigation,
                spacer,
                actions
        );

        return navbar;
    }

    // =========================
    // HERO SECTION
    // =========================

    private VBox createHero() {

        VBox hero = new VBox(18);

        hero.setAlignment(
                Pos.CENTER
        );

        hero.setPadding(
                new Insets(
                        70,
                        40,
                        70,
                        40
                )
        );

        // -------------------------
        // AI BADGE
        // -------------------------

        Label badge = new Label(
                "◉  AI-POWERED ITINERARIES"
        );

        badge.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        12
                )
        );

        badge.setTextFill(
                Color.web(GREEN)
        );

        badge.setPadding(
                new Insets(
                        8,
                        16,
                        8,
                        16
                )
        );

        badge.setStyle(
                "-fx-background-color: rgba(167,214,56,0.08);" +
                "-fx-border-color: rgba(167,214,56,0.35);" +
                "-fx-border-radius: 20;" +
                "-fx-background-radius: 20;"
        );

        // -------------------------
        // HEADING
        // -------------------------

        Label explore = new Label(
                "Explore The"
        );

        explore.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        68
                )
        );

        explore.setTextFill(
                Color.web(TEXT)
        );

        Label world = new Label(
                "World"
        );

        world.setFont(
                Font.font(
                        "Georgia",
                        FontWeight.NORMAL,
                        68
                )
        );

        world.setTextFill(
                Color.web(ORANGE)
        );

        world.setStyle(
                "-fx-font-style: italic;"
        );

        HBox firstHeading = new HBox(
                14,
                explore,
                world
        );

        firstHeading.setAlignment(
                Pos.CENTER
        );

        Label secondHeading = new Label(
                "Like Never Before"
        );

        secondHeading.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        68
                )
        );

        secondHeading.setTextFill(
                Color.web(GREEN)
        );

        // -------------------------
        // DESCRIPTION
        // -------------------------

        Label description = new Label(
                "Curated adventures, luxury escapes, and weekend getaways crafted for modern\n" +
                "explorers. Let our AI concierge build your perfect journey."
        );

        description.setFont(
                Font.font(
                        "Arial",
                        16
                )
        );

        description.setTextFill(
                Color.web(MUTED)
        );

        description.setTextAlignment(
                TextAlignment.CENTER
        );

        description.setAlignment(
                Pos.CENTER
        );

        // -------------------------
        // HERO BUTTONS
        // -------------------------

        Button startButton = orangeButton(
                "Get Started   →",
                17,
                17,
                30
        );

        startButton.setOnAction(event -> {

            System.out.println(
                    "Start your journey clicked"
            );

        });

        Button upcomingButton = outlineButton(
                "▣   Upcoming Trips"
        );

        upcomingButton.setOnAction(event -> {

            System.out.println(
                    "Upcoming Trips clicked"
            );

        });

        HBox buttons = new HBox(
                22,
                startButton,
                upcomingButton
        );

        buttons.setAlignment(
                Pos.CENTER
        );

        // -------------------------
        // ADD HERO COMPONENTS
        // -------------------------

        hero.getChildren().addAll(
                badge,
                firstHeading,
                secondHeading,
                description,
                buttons
        );

        return hero;
    }

    // =========================
    // FOOTER
    // =========================

    private HBox createFooter() {

        HBox footer = new HBox();

        footer.setAlignment(
                Pos.CENTER
        );

        footer.setPadding(
                new Insets(
                        20,
                        60,
                        20,
                        60
                )
        );

        footer.setStyle(
                "-fx-background-color: " +
                DARK_BACKGROUND + ";" +
                "-fx-border-color: #1E2724;" +
                "-fx-border-width: 1 0 0 0;"
        );

        Label brand = new Label(
                "✦  YatraSetu"
        );

        brand.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        18
                )
        );

        brand.setTextFill(
                Color.web(TEXT)
        );

        Region leftSpacer = new Region();

        HBox.setHgrow(
                leftSpacer,
                Priority.ALWAYS
        );

        Label privacy = footerLabel(
                "Privacy Policy"
        );

        Label terms = footerLabel(
                "Terms of Service"
        );

        Label faq = footerLabel(
                "FAQ"
        );

        Label careers = footerLabel(
                "Careers"
        );

        HBox links = new HBox(
                25,
                privacy,
                terms,
                faq,
                careers
        );

        links.setAlignment(
                Pos.CENTER
        );

        Region rightSpacer = new Region();

        HBox.setHgrow(
                rightSpacer,
                Priority.ALWAYS
        );

        Label copyright = new Label(
                "© 2026 YatraSetu. All rights reserved."
        );

        copyright.setFont(
                Font.font(
                        "Arial",
                        13
                )
        );

        copyright.setTextFill(
                Color.web(GREEN)
        );

        footer.getChildren().addAll(
                brand,
                leftSpacer,
                links,
                rightSpacer,
                copyright
        );

        return footer;
    }

    // =========================
    // NAVIGATION BUTTON STYLE
    // =========================

    private Button navigationButton(
            String text,
            boolean active
    ) {

        Button button = new Button(text);

        button.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        16
                )
        );

        button.setPadding(
                new Insets(
                        8,
                        2,
                        8,
                        2
                )
        );

        if (active) {

            button.setTextFill(
                    Color.web("#FFB68C")
            );

            button.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-border-color: transparent transparent " +
                    ORANGE + " transparent;" +
                    "-fx-border-width: 0 0 2 0;"
            );

        } else {

            button.setTextFill(
                    Color.web("#B8BFBC")
            );

            button.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-cursor: hand;"
            );

        }

        return button;
    }

    // =========================
    // ICON BUTTON
    // =========================

    private Button iconButton(
            String text
    ) {

        Button button = new Button(text);

        button.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        21
                )
        );

        button.setTextFill(
                Color.web(TEXT)
        );

        button.setMinSize(
                38,
                38
        );

        button.setMaxSize(
                38,
                38
        );

        button.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-background-radius: 50%;" +
                "-fx-cursor: hand;"
        );

        return button;
    }

    // =========================
    // ORANGE BUTTON
    // =========================

    private Button orangeButton(
            String text,
            int fontSize,
            int vertical,
            int horizontal
    ) {

        Button button = new Button(text);

        button.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        fontSize
                )
        );

        button.setTextFill(
                Color.WHITE
        );

        button.setPadding(
                new Insets(
                        vertical,
                        horizontal,
                        vertical,
                        horizontal
                )
        );

        button.setStyle(
                "-fx-background-color: " +
                ORANGE + ";" +
                "-fx-background-radius: 30;" +
                "-fx-cursor: hand;"
        );

        return button;
    }

    // =========================
    // OUTLINE BUTTON
    // =========================

    private Button outlineButton(
            String text
    ) {

        Button button = new Button(text);

        button.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        16
                )
        );

        button.setTextFill(
                Color.web(TEXT)
        );

        button.setPadding(
                new Insets(
                        17,
                        28,
                        17,
                        28
                )
        );

        button.setStyle(
                "-fx-background-color: #0C1B15;" +
                "-fx-border-color: #31413A;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 32;" +
                "-fx-background-radius: 32;" +
                "-fx-cursor: hand;"
        );

        return button;
    }

    // =========================
    // FOOTER LABEL
    // =========================

    private Label footerLabel(
            String text
    ) {

        Label label = new Label(text);

        label.setFont(
                Font.font(
                        "Arial",
                        12
                )
        );

        label.setTextFill(
                Color.web(MUTED)
        );

        return label;
    }
}