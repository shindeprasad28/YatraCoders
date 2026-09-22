package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class AboutUsView {


    private static final String BG = "#050908";
    private static final String SURFACE = "#0F1413";
    private static final String CARD = "#181D1B";
    private static final String CARD_LIGHT = "#1C211F";
    private static final String BORDER = "#303B34";

    private static final String WHITE = "#F5F7F6";
    private static final String TEXT = "#DCE5DF";
    private static final String MUTED = "#A8B4AC";

    private static final String ORANGE = "#FF8D43";
    private static final String ORANGE_LIGHT = "#FFB68C";
    private static final String LIME = "#A7D638";
    private static final String BLUE = "#55B9FF";

  
    private static final String YATRaseTU_LOGO =
            "/assets/images/yatracoders_logo.png";

    private static final String CORE2WEB_LOGO =
            "/assets/images/core2web_logo.png";

    private static final String SUPER_X_LOGO =
            "/assets/images/super_x_logo.png";

    private static final String SHASHI_SIR_IMAGE =
            "/assets/images/shashi_sir.png";

    private Scene scene;

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getAboutUsViewScene(Runnable callback) {

        Sidebar.SceneHolder holder =
                new Sidebar.SceneHolder();

        holder.setNavigator(this::navigate);

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        // Existing Admin Sidebar
        root.setLeft(
                new Sidebar().createSidebar(
                        holder,
                        "Admin",
                        "About Us"
                )
        );

        // Existing Admin TopBar
        root.setTop(
                new TopBar().createTopBar(
                        holder,
                        "About Us",
                        "Project Showcase & Dedication"
                )
        );

        ScrollPane scrollPane =
                new ScrollPane(createAboutUsContent());

        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-background:transparent;"
                        + "-fx-border-color:transparent;"
        );

        root.setCenter(scrollPane);

        scene = new Scene(
                root,
                HomeStage.homeStage != null
                        ? HomeStage.homeStage.getWidth()
                        : 1280,
                HomeStage.homeStage != null
                        ? HomeStage.homeStage.getHeight()
                        : 800
        );

        return scene;
    }

    // =========================================================
    // MAIN CONTENT
    // =========================================================

    private VBox createAboutUsContent() {

        VBox content = new VBox(45);

        content.setPadding(
                new Insets(35, 45, 60, 45)
        );

        content.setFillWidth(true);

        content.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        // =====================================================
        // TOP LOGOS
        // =====================================================

        HBox logosBox = new HBox(28);

        logosBox.setAlignment(Pos.CENTER);

        StackPane yatraLogoCard =
                logoCard(YATRaseTU_LOGO, 150, 62);

        StackPane core2webLogoCard =
                logoCard(CORE2WEB_LOGO, 190, 62);

        StackPane superXLogoCard =
                logoCard(SUPER_X_LOGO, 190, 62);

        logosBox.getChildren().addAll(
                yatraLogoCard,
                core2webLogoCard,
                superXLogoCard
        );

        // =====================================================
        // HERO SECTION
        // =====================================================

        HBox heroSection = new HBox(45);

        heroSection.setAlignment(Pos.CENTER);
        heroSection.setFillHeight(true);

        VBox heroText = createHeroText();

        VBox mentorCard = createMentorCard();

        HBox.setHgrow(heroText, Priority.ALWAYS);
        HBox.setHgrow(mentorCard, Priority.ALWAYS);

        heroSection.getChildren().addAll(
                heroText,
                mentorCard
        );

        // =====================================================
        // ABOUT PROJECT
        // =====================================================

        VBox aboutProjectCard =
                createAboutProjectCard();

        // =====================================================
        // OUR TEAM
        // =====================================================

        VBox teamSection =
                createTeamSection();

        // =====================================================
        // SPECIAL THANKS
        // =====================================================

        VBox specialThanksSection =
                createSpecialThanksSection();

        // =====================================================
        // FOOTER
        // =====================================================

        HBox footer =
                createFooter();

        content.getChildren().addAll(
                logosBox,
                heroSection,
                aboutProjectCard,
                teamSection,
                specialThanksSection,
                footer
        );

        return content;
    }

    // =========================================================
    // HERO TEXT
    // =========================================================

    private VBox createHeroText() {

        VBox box = new VBox(20);

        box.setAlignment(Pos.CENTER_LEFT);

        Label badge =
                pillLabel(
                        "PROJECT SHOWCASE & DEDICATION",
                        ORANGE
                );

        Label heading =
                label(
                        "Yatra Setu - One Platform,\nYour Journey - Our Connections,",
                        42,
                        WHITE,
                        true
                );

        heading.setLineSpacing(4);

        Label description =
                label(
                        "YatraSetu connects travelers, organizers, "
                                + "marketing partners, and brands in one "
                                + "unified platform.",
                        19,
                        TEXT,
                        false
                );

        description.setWrapText(true);
        description.setMaxWidth(600);

        HBox buttons = new HBox(14);

        Button meetTeamButton =
                primaryButton("Meet Our Team");

        Button mentorButton =
                secondaryButton("Mentor Tribute");

        buttons.getChildren().addAll(
                meetTeamButton,
                mentorButton
        );

        Region separator = new Region();

        separator.setPrefHeight(1);

        separator.setStyle(
                "-fx-background-color:" + BORDER + ";"
        );

        HBox highlights =
                new HBox(55);

        highlights.setAlignment(Pos.CENTER_LEFT);

        highlights.getChildren().addAll(
                highlightItem(
                        "JavaFX",
                        "CORE STACK",
                        ORANGE
                ),
                highlightItem(
                        "Super-X",
                        "BATCH COHORT",
                        BLUE
                ),
                highlightItem(
                        "100%",
                        "DEDICATION",
                        LIME
                )
        );

        box.getChildren().addAll(
                badge,
                heading,
                description,
                buttons,
                separator,
                highlights
        );

        return box;
    }

    // =========================================================
    // MENTOR CARD
    // =========================================================

    private VBox createMentorCard() {

        VBox card = new VBox(15);

        card.setAlignment(Pos.CENTER);

        card.setPadding(
                new Insets(24)
        );

        card.setMaxWidth(390);
        card.setPrefWidth(390);

        card.setStyle(
                "-fx-background-color:" + SURFACE + ";"
                        + "-fx-border-color:rgba(255,141,67,0.55);"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:18;"
                        + "-fx-background-radius:18;"
        );

        StackPane imageFrame =
                new StackPane();

        imageFrame.setPrefSize(300, 290);
        imageFrame.setMaxSize(300, 290);

        imageFrame.setStyle(
                "-fx-background-color:#111B35;"
                        + "-fx-border-color:#A45D2B;"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:18;"
                        + "-fx-background-radius:18;"
        );

        ImageView shashiImage =
                loadImage(
                        SHASHI_SIR_IMAGE,
                        300,
                        290
                );

        shashiImage.setPreserveRatio(true);

        imageFrame.getChildren().add(shashiImage);

        Label name =
                label(
                        "Mr. Shashi Bagal Sir",
                        25,
                        WHITE,
                        true
                );

        Label designation =
                pillLabel(
                        "MASTER MENTOR",
                        ORANGE
                );

        card.getChildren().addAll(
                imageFrame,
                name,
                designation
        );

        return card;
    }

    // =========================================================
    // ABOUT PROJECT
    // =========================================================

    private VBox createAboutProjectCard() {

        VBox card =
                createCard();

        card.setSpacing(18);

        Label sectionLabel =
                label(
                        "ABOUT PROJECT",
                        13,
                        LIME,
                        true
                );

        Label title =
                label(
                        "YatraSetu",
                        30,
                        WHITE,
                        true
                );

        Label description =
                label(
                        "YatraSetu is a travel platform designed to "
                                + "connect travelers, travel organizers, "
                                + "marketing partners, and brands in one "
                                + "integrated ecosystem.\n\n"

                                + "The platform helps travelers discover "
                                + "and explore treks, tours, destinations, "
                                + "and travel experiences. It allows "
                                + "travel organizers to manage trips, "
                                + "bookings, customers, and promotional "
                                + "activities through one centralized "
                                + "platform.\n\n"

                                + "YatraSetu also connects organizers with "
                                + "marketing partners such as photographers, "
                                + "videographers, graphic designers, content "
                                + "creators, and marketing agencies. These "
                                + "partners can provide creative and "
                                + "promotional services to help organizers "
                                + "grow their travel business.\n\n"

                                + "Brands can use YatraSetu to promote "
                                + "their products, collaborate with "
                                + "organizers, sponsor trips and events, "
                                + "and reach relevant travelers through "
                                + "targeted marketing campaigns.\n\n"

                                + "The main purpose of YatraSetu is to "
                                + "simplify travel discovery, trip management, "
                                + "marketing collaboration, brand promotion, "
                                + "and traveler communication through one "
                                + "user-friendly platform.",
                        17,
                        TEXT,
                        false
                );

        description.setWrapText(true);
        description.setLineSpacing(5);

        card.getChildren().addAll(
                sectionLabel,
                title,
                description
        );

        return card;
    }

    // =========================================================
    // TEAM SECTION
    // =========================================================

    private VBox createTeamSection() {

        VBox section = new VBox(22);

        Label smallTitle =
                label(
                        "CORE DEVELOPERS",
                        13,
                        ORANGE,
                        true
                );

        Label title =
                label(
                        "Meet Our Team",
                        32,
                        WHITE,
                        true
                );

        Label subtitle =
                label(
                        "The team behind the YatraSetu desktop platform.",
                        15,
                        MUTED,
                        false
                );

        GridPane teamGrid =
                new GridPane();

        teamGrid.setHgap(18);
        teamGrid.setVgap(18);

        ColumnConstraints column1 =
                new ColumnConstraints();

        ColumnConstraints column2 =
                new ColumnConstraints();

        ColumnConstraints column3 =
                new ColumnConstraints();

        ColumnConstraints column4 =
                new ColumnConstraints();

        column1.setPercentWidth(25);
        column2.setPercentWidth(25);
        column3.setPercentWidth(25);
        column4.setPercentWidth(25);

        teamGrid.getColumnConstraints().addAll(
                column1,
                column2,
                column3,
                column4
        );

        teamGrid.add(
                teamMemberCard("Prasad Shinde", "PS", ORANGE),
                0,
                0
        );

        teamGrid.add(
                teamMemberCard("Aniket Birajdar", "AB", LIME),
                1,
                0
        );

        teamGrid.add(
                teamMemberCard("Rohit Patil", "RP", BLUE),
                2,
                0
        );

        teamGrid.add(
                teamMemberCard("Darshan Pulate", "DP", ORANGE),
                3,
                0
        );

        section.getChildren().addAll(
                smallTitle,
                title,
                subtitle,
                teamGrid
        );

        return section;
    }

    // =========================================================
    // TEAM MEMBER CARD
    // =========================================================

    private VBox teamMemberCard(
            String name,
            String initials,
            String accent
    ) {

        VBox card = new VBox(13);

        card.setAlignment(Pos.CENTER);

        card.setPadding(
                new Insets(24, 12, 24, 12)
        );

        card.setMinHeight(155);

        card.setStyle(
                "-fx-background-color:" + SURFACE + ";"
                        + "-fx-border-color:" + BORDER + ";"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:12;"
                        + "-fx-background-radius:12;"
        );

        Label avatar =
                new Label(initials);

        avatar.setAlignment(Pos.CENTER);

        avatar.setPrefSize(58, 58);
        avatar.setMinSize(58, 58);
        avatar.setMaxSize(58, 58);

        avatar.setStyle(
                "-fx-background-color:#111B35;"
                        + "-fx-border-color:" + accent + ";"
                        + "-fx-border-width:2;"
                        + "-fx-border-radius:40;"
                        + "-fx-background-radius:40;"
                        + "-fx-text-fill:" + accent + ";"
                        + "-fx-font-size:19px;"
                        + "-fx-font-weight:bold;"
        );

        Label nameLabel =
                label(
                        name,
                        17,
                        WHITE,
                        true
                );

        nameLabel.setAlignment(Pos.CENTER);

        card.getChildren().addAll(
                avatar,
                nameLabel
        );

        addHoverEffect(card, accent);

        return card;
    }

    // =========================================================
    // SPECIAL THANKS SECTION
    // =========================================================

    private VBox createSpecialThanksSection() {

        VBox section = new VBox(20);

        VBox mainCard =
                createCard();

        mainCard.setAlignment(Pos.CENTER);

        mainCard.setSpacing(18);

        Label badge =
                pillLabel(
                        "SPECIAL MENTORSHIP TRIBUTE",
                        LIME
                );

        Label title =
                label(
                        "Special Thanks",
                        32,
                        WHITE,
                        true
                );

        Label message =
                label(
                        "We sincerely thank everyone who supported, "
                                + "guided, and encouraged us throughout "
                                + "the development of YatraSetu.",
                        17,
                        TEXT,
                        false
                );

        message.setWrapText(true);
        message.setAlignment(Pos.CENTER);
        message.setTextAlignment(
                javafx.scene.text.TextAlignment.CENTER
        );

        HBox logos =
                new HBox(18);

        logos.setAlignment(Pos.CENTER);

        logos.getChildren().addAll(
                logoCard(CORE2WEB_LOGO, 145, 55),
                logoCard(SUPER_X_LOGO, 145, 55),
                logoCard(YATRaseTU_LOGO, 100, 55)
        );

        mainCard.getChildren().addAll(
                badge,
                title,
                message,
                logos
        );

        HBox thanksCards =
                new HBox(18);

        thanksCards.setAlignment(Pos.CENTER);

        VBox instructors =
                appreciationCard(
                        "Instructors",
                        "Sachin Sir",
                        "Pramod Sir",
                        "Akshay Sir",
                        ORANGE
                );

        VBox superMentors =
                appreciationCard(
                        "Super Mentors",
                        "Shiv Sir",
                        "Subodh Sir",
                        null,
                        BLUE
                );
        VBox TeamLead =
                appreciationCard(
                        "Team Lead",
                        "Sarthak Pandhare",
                        null,
                        null,
                        BLUE
                );

        VBox mentorsTeamLeads =
                appreciationTextCard(
                        "Mentors & TeamLeads",
                        "We express our heartfelt gratitude to all "
                                + "our mentors and TeamLeads for their "
                                + "continuous guidance, technical support, "
                                + "motivation, valuable feedback, and "
                                + "encouragement throughout our learning "
                                + "and project development journey.",
                        LIME
                );

        HBox.setHgrow(instructors, Priority.ALWAYS);
        HBox.setHgrow(superMentors, Priority.ALWAYS);

        thanksCards.getChildren().addAll(
                instructors,
                TeamLead,
                superMentors
        );

        section.getChildren().addAll(
                mainCard,
                thanksCards,
                mentorsTeamLeads
        );

        return section;
    }

    // =========================================================
    // APPRECIATION CARD
    // =========================================================

    private VBox appreciationCard(
            String title,
            String firstName,
            String secondName,
            String thirdName,
            String accent
    ) {

        VBox card =
                createCard();

        card.setSpacing(15);

        Label heading =
                label(
                        title,
                        18,
                        WHITE,
                        true
                );

        HBox names =
                new HBox(10);

        names.setAlignment(Pos.CENTER_LEFT);

if (firstName != null) {
    names.getChildren().add(
            nameChip(firstName, accent)
    );
}

if (secondName != null) {
    names.getChildren().add(
            nameChip(secondName, accent)
    );
}

if (thirdName != null) {
    names.getChildren().add(
            nameChip(thirdName, accent)
    );
}

        card.getChildren().addAll(
                heading,
                names
        );

        return card;
    }

    // =========================================================
    // APPRECIATION TEXT CARD
    // =========================================================

    private VBox appreciationTextCard(
            String title,
            String description,
            String accent
    ) {

        VBox card =
                createCard();

        card.setSpacing(12);

        Label heading =
                label(
                        title,
                        18,
                        WHITE,
                        true
                );

        Label text =
                label(
                        description,
                        15,
                        TEXT,
                        false
                );

        text.setWrapText(true);
        text.setLineSpacing(4);

        card.getChildren().addAll(
                heading,
                text
        );

        card.setStyle(
                "-fx-background-color:" + SURFACE + ";"
                        + "-fx-border-color:" + accent + ";"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:12;"
                        + "-fx-background-radius:12;"
        );

        return card;
    }

    // =========================================================
    // FOOTER
    // =========================================================

    private HBox createFooter() {

        HBox footer =
                new HBox(20);

        footer.setAlignment(Pos.CENTER_LEFT);

        footer.setPadding(
                new Insets(20, 0, 0, 0)
        );

        footer.setStyle(
                "-fx-border-color:" + BORDER + ";"
                        + "-fx-border-width:1 0 0 0;"
        );

        ImageView yatraLogo =
                loadImage(
                        YATRaseTU_LOGO,
                        80,
                        35
                );

        Label copyright =
                label(
                        "© YatraSetu",
                        13,
                        MUTED,
                        false
                );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label guided =
                label(
                        "Guided by Core2web Technologies",
                        13,
                        MUTED,
                        false
                );

        footer.getChildren().addAll(
                yatraLogo,
                copyright,
                spacer,
                guided
        );

        return footer;
    }

    // =========================================================
    // COMMON CARD
    // =========================================================

    private VBox createCard() {

        VBox card =
                new VBox();

        card.setPadding(
                new Insets(28)
        );

        card.setFillWidth(true);

        card.setStyle(
                "-fx-background-color:" + SURFACE + ";"
                        + "-fx-border-color:" + BORDER + ";"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:16;"
                        + "-fx-background-radius:16;"
        );

        return card;
    }

    // =========================================================
    // LOGO CARD
    // =========================================================

    private StackPane logoCard(
            String imagePath,
            double width,
            double height
    ) {

        StackPane box =
                new StackPane();

        box.setPrefSize(width, height);
        box.setMinSize(width, height);

        box.setStyle(
                "-fx-background-color:#F4F5F4;"
                        + "-fx-background-radius:8;"
                        + "-fx-border-radius:8;"
        );

        ImageView image =
                loadImage(
                        imagePath,
                        width - 20,
                        height - 12
                );

        image.setPreserveRatio(true);

        box.getChildren().add(image);

        return box;
    }

    // =========================================================
    // IMAGE LOADER
    // =========================================================

    private ImageView loadImage(
            String path,
            double width,
            double height
    ) {

        ImageView imageView =
                new ImageView();

        try {

            Image image =
                    new Image(
                            getClass()
                                    .getResourceAsStream(path)
                    );

            imageView.setImage(image);

        } catch (Exception e) {

            System.out.println(
                    "Image not found: " + path
            );

        }

        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        return imageView;
    }

    // =========================================================
    // LABEL
    // =========================================================

    private Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {

        Label label =
                new Label(text);

        label.setWrapText(true);

        label.setStyle(
                "-fx-text-fill:" + color + ";"
                        + "-fx-font-size:" + size + "px;"
                        + "-fx-font-weight:"
                        + (bold ? "bold" : "normal")
                        + ";"
        );

        return label;
    }

    // =========================================================
    // PILL LABEL
    // =========================================================

    private Label pillLabel(
            String text,
            String accent
    ) {

        Label label =
                new Label(text);

        label.setPadding(
                new Insets(6, 12, 6, 12)
        );

        label.setStyle(
                "-fx-background-color:rgba(255,141,67,0.12);"
                        + "-fx-border-color:" + accent + ";"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:20;"
                        + "-fx-background-radius:20;"
                        + "-fx-text-fill:" + accent + ";"
                        + "-fx-font-size:11px;"
                        + "-fx-font-weight:bold;"
        );

        return label;
    }

    // =========================================================
    // HIGHLIGHT ITEM
    // =========================================================

    private VBox highlightItem(
            String value,
            String caption,
            String accent
    ) {

        VBox box = new VBox(4);

        Label valueLabel =
                label(
                        value,
                        20,
                        accent,
                        true
                );

        Label captionLabel =
                label(
                        caption,
                        10,
                        MUTED,
                        true
                );

        box.getChildren().addAll(
                valueLabel,
                captionLabel
        );

        return box;
    }

    // =========================================================
    // NAME CHIP
    // =========================================================

    private Label nameChip(
            String name,
            String accent
    ) {

        Label chip =
                new Label("•  " + name);

        chip.setPadding(
                new Insets(8, 12, 8, 12)
        );

        chip.setStyle(
                "-fx-background-color:#111B35;"
                        + "-fx-border-color:" + BORDER + ";"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:20;"
                        + "-fx-background-radius:20;"
                        + "-fx-text-fill:" + WHITE + ";"
                        + "-fx-font-size:12px;"
        );

        return chip;
    }

    // =========================================================
    // PRIMARY BUTTON
    // =========================================================

    private Button primaryButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(42);

        button.setStyle(
                "-fx-background-color:" + ORANGE + ";"
                        + "-fx-text-fill:#251208;"
                        + "-fx-font-size:13px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:10 18;"
                        + "-fx-cursor:hand;"
        );

        button.setOnMouseEntered(e ->
                button.setStyle(
                        "-fx-background-color:" + ORANGE_LIGHT + ";"
                                + "-fx-text-fill:#251208;"
                                + "-fx-font-size:13px;"
                                + "-fx-font-weight:bold;"
                                + "-fx-background-radius:10;"
                                + "-fx-padding:10 18;"
                                + "-fx-cursor:hand;"
                )
        );

        button.setOnMouseExited(e ->
                button.setStyle(
                        "-fx-background-color:" + ORANGE + ";"
                                + "-fx-text-fill:#251208;"
                                + "-fx-font-size:13px;"
                                + "-fx-font-weight:bold;"
                                + "-fx-background-radius:10;"
                                + "-fx-padding:10 18;"
                                + "-fx-cursor:hand;"
                )
        );

        return button;
    }

    // =========================================================
    // SECONDARY BUTTON
    // =========================================================

    private Button secondaryButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(42);

        button.setStyle(
                "-fx-background-color:#182333;"
                        + "-fx-text-fill:" + WHITE + ";"
                        + "-fx-font-size:13px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-border-color:#3C526C;"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:10;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:10 18;"
                        + "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // HOVER EFFECT
    // =========================================================

    private void addHoverEffect(
            VBox card,
            String accent
    ) {

        String normalStyle =
                "-fx-background-color:" + SURFACE + ";"
                        + "-fx-border-color:" + BORDER + ";"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:12;"
                        + "-fx-background-radius:12;";

        String hoverStyle =
                "-fx-background-color:" + CARD_LIGHT + ";"
                        + "-fx-border-color:" + accent + ";"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:12;"
                        + "-fx-background-radius:12;";

        card.setOnMouseEntered(e ->
                card.setStyle(hoverStyle)
        );

        card.setOnMouseExited(e ->
                card.setStyle(normalStyle)
        );
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(String key) {

        if (HomeStage.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":

                HomeStage.homeStage.setScene(
                        new AdminDashboard()
                                .getAdminDashboardScene(null)
                );

                break;

            case "About Us":
            case "AboutUs":

                HomeStage.homeStage.setScene(
                        getAboutUsViewScene(null)
                );

                break;

            case "Logout":

                // Use your existing logout method here
                // Login.logout();

                break;

            default:

                System.out.println(
                        "Navigation: " + key
                );

                break;
        }
    }

    // =========================================================
    // BACK METHOD
    // =========================================================

    public void back(Runnable callback) {

        if (callback != null) {
            callback.run();
        }
    }
}
