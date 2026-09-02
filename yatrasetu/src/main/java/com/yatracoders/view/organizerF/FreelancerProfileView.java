package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * YatraSetu Organizer - Freelancer Profile
 *
 * Designed from the supplied Cinematic Explorer Freelancer Profile reference.
 *
 * Important:
 * - Message opens the existing Organizer private static Chats section.
 * - Back returns to Marketing & Brands.
 * - Images are loaded from /assets/images/freelancer/.
 */
public class FreelancerProfileView {

    private Scene scene;
    private Runnable callBack;


    private static BorderPane viewRoot =
            new BorderPane();
private static boolean built = false;

    private static final String BG = "#050908";
    private static final String SURFACE = "#0A1A12";
    private static final String SURFACE_2 = "#0F1915";
    private static final String TEXT = "#DFE3E1";
    private static final String MUTED = "#DEC1B1";
    private static final String GREEN = "#8DBA18";
    private static final String GREEN_SOFT = "#A7D638";
    private static final String ORANGE = "#F47A20";
    private static final String BORDER = "rgba(141,186,24,0.20)";

    

    

    private static VBox profileHero() {
        VBox card = glassCard();
        card.setPadding(new Insets(0));
        card.setSpacing(0);

        StackPane cover = new StackPane();
        cover.setPrefHeight(240);
        cover.setMinHeight(240);
        cover.setMaxHeight(240);

        ImageView coverImage = image(
                "/assets/images/freelancer/marco-cover.jpg",
                900,
                240
        );
        coverImage.setPreserveRatio(false);
        coverImage.fitWidthProperty().bind(cover.widthProperty());
        coverImage.setFitHeight(240);
        cover.getChildren().add(coverImage);

        Region gradient = new Region();
        gradient.setStyle(
                "-fx-background-color: linear-gradient(to bottom, " +
                "transparent 35%, rgba(5,9,8,0.20) 55%, rgba(5,9,8,0.96) 100%);"
        );
        StackPane.setAlignment(gradient, Pos.CENTER);
        cover.getChildren().add(gradient);

        // Close is inside the profile hero, fixed to its top-right corner.
        Button close = iconCloseButton();
        close.setOnAction(e -> {
            Login.homeStage.setScene(
                new MarketingBrandsView().getMarketingBrandsViewScene(() -> Login.homeStage.setScene(scene))
        );
        });
        StackPane.setAlignment(close, Pos.TOP_RIGHT);
        StackPane.setMargin(close, new Insets(18));
        cover.getChildren().add(close);

        VBox.setVgrow(cover, Priority.NEVER);

        VBox info = new VBox(10);
        info.setPadding(new Insets(0, 20, 20, 20));
        info.setStyle("-fx-background-color:rgba(10,26,18,0.92);");

        HBox main = new HBox(14);
        main.setAlignment(Pos.BOTTOM_LEFT);

        ImageView avatar = image(
                "/assets/images/freelancer/marco-profile.jpg",
                92,
                92
        );
        avatar.setFitWidth(92);
        avatar.setFitHeight(92);
        avatar.setPreserveRatio(false);
        avatar.setStyle(
                "-fx-background-radius:14;" +
                "-fx-border-color:#353A39;" +
                "-fx-border-width:2px;" +
                "-fx-border-radius:14px;"
        );

        StackPane avatarBox = new StackPane(avatar);
        avatarBox.setPrefSize(92, 92);
        avatarBox.setMinSize(92, 92);
        avatarBox.setMaxSize(92, 92);
        avatarBox.setStyle(
                "-fx-background-radius:14;" +
                "-fx-border-color:#353A39;" +
                "-fx-border-width:2px;" +
                "-fx-border-radius:14px;"
        );

        Label verified = new Label("✓");
        verified.setAlignment(Pos.CENTER);
        verified.setStyle(
                "-fx-background-color:" + GREEN_SOFT + ";" +
                "-fx-text-fill:#111900;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:50%;"
        );
        verified.setPrefSize(24, 24);
        StackPane.setAlignment(verified, Pos.TOP_RIGHT);
        StackPane.setMargin(verified, new Insets(6));

        avatarBox.getChildren().add(verified);

        VBox identity = new VBox(3);
        identity.setAlignment(Pos.BOTTOM_LEFT);

        Label name = label("Marco V. Rossi", 27, TEXT, true);
        Label role = label("Action Cinematographer", 16, GREEN_SOFT, true);

        HBox meta = new HBox(18);
        meta.setAlignment(Pos.CENTER_LEFT);
        meta.getChildren().addAll(
                metaItem("★", "5.0 (84 Reviews)"),
                metaItem("▣", "120+ Projects"),
                metaItem("⌖", "Milan, Italy (Available Global)")
        );

        identity.getChildren().addAll(name, role, meta);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox actions = new HBox(12);
        actions.setAlignment(Pos.CENTER_RIGHT);

        Button message = secondaryButton("▣  Message");
        message.setOnAction(e -> {
            Login.homeStage.setScene(
                new OrganizerChatsView().getOrganizerChatsViewScene(() -> Login.homeStage.setScene(scene))
        );
        });

        // Messaging remains available inside the profile. Hire Now is intentionally removed.
        actions.getChildren().add(message);

        main.getChildren().addAll(
                avatarBox,
                identity,
                spacer,
                actions
        );

        info.getChildren().add(main);

        card.getChildren().addAll(cover, info);

        return card;
    }

    private static VBox metrics() {
        VBox section = new VBox(10);

        HBox row = new HBox(16);
        row.setFillHeight(true);

        row.getChildren().addAll(
                metric("♧", "CLIENT SATISFACTION", "99", "%"),
                metric("◷", "TURNAROUND", "48", "h"),
                metric("♟", "EXPEDITIONS", "24", "+"),
                metric("▣", "EQUIPMENT GRADE", "PRO", "")
        );

        for (Node node : row.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }

        section.getChildren().add(row);
        return section;
    }

    private static VBox metric(
            String icon,
            String title,
            String value,
            String suffix
    ) {
        VBox box = glassCard();
        box.setPrefHeight(105);
        box.setMinHeight(105);
        box.setAlignment(Pos.TOP_LEFT);
        box.setPadding(new Insets(18));

        HBox heading = new HBox(8);
        heading.setAlignment(Pos.CENTER_LEFT);
        heading.getChildren().addAll(
                label(icon, 13, MUTED, true),
                label(title, 11, MUTED, true)
        );

        Label valueLabel = label(value, 38, TEXT, true);

        if (!suffix.isEmpty() && !value.equals("PRO")) {
            Label suffixLabel = label(suffix, 22, GREEN_SOFT, true);
            HBox valueRow = new HBox(2);
            valueRow.setAlignment(Pos.BASELINE_LEFT);
            valueRow.getChildren().addAll(valueLabel, suffixLabel);
            box.getChildren().addAll(heading, valueRow);
        } else {
            valueLabel.setTextFill(Color.web(GREEN_SOFT));
            box.getChildren().addAll(heading, valueLabel);
        }

        addHover(box);
        return box;
    }

    private static HBox aboutSection() {
        HBox row = new HBox(16);
        row.setFillHeight(true);

        VBox bio = glassCard();
        VBox gear = glassCard();

        HBox.setHgrow(bio, Priority.ALWAYS);
        HBox.setHgrow(gear, Priority.ALWAYS);

        bio.setMaxWidth(Double.MAX_VALUE);
        gear.setMaxWidth(Double.MAX_VALUE);
        bio.getChildren().addAll(
                sectionTitle("♙", "Professional Bio"),
                label(
                        "Specializing in high-altitude and extreme environment cinematography, " +
                        "I bring over a decade of experience capturing raw, adrenaline-fueled " +
                        "narratives for premium travel and outdoor brands. My focus is on blending " +
                        "technical precision with cinematic storytelling, ensuring every frame " +
                        "communicates the immense scale and emotional intensity of the expedition. " +
                        "Fully certified for alpine rigging and aerial drone operations in harsh conditions.",
                        15,
                        MUTED,
                        false
                )
        );

        FlowPane tags = new FlowPane();
        tags.setHgap(8);
        tags.setVgap(8);

        String[] equipment = {
                "8K RED V-Raptor",
                "Custom FPV Drones",
                "Avalanche Safety Cert",
                "Gimbal Systems",
                "GPS Tracking"
        };

        for (String item : equipment) {
            Label tag = new Label(item);
            tag.setStyle(
                    "-fx-background-color:rgba(141,186,24,0.08);" +
                    "-fx-border-color:rgba(141,186,24,0.35);" +
                    "-fx-border-width:1px;" +
                    "-fx-border-radius:999px;" +
                    "-fx-background-radius:999px;" +
                    "-fx-text-fill:" + GREEN_SOFT + ";" +
                    "-fx-padding:8 12 8 12;" +
                    "-fx-font-size:11px;" +
                    "-fx-font-weight:bold;"
            );
            tags.getChildren().add(tag);
        }

        gear.getChildren().addAll(
                sectionTitle("⚒", "Technical Arsenal"),
                tags
        );

        HBox.setHgrow(bio, Priority.ALWAYS);
        HBox.setHgrow(gear, Priority.ALWAYS);

        row.getChildren().addAll(bio, gear);
        return row;
    }

    private static VBox portfolioSection() {
        VBox section = new VBox(14);

        HBox heading = new HBox();
        heading.setAlignment(Pos.CENTER_LEFT);

        HBox title = new HBox(8);
        title.setAlignment(Pos.CENTER_LEFT);
        title.getChildren().add(
                sectionTitleLabel("▧", "Featured Expeditions")
        );

        heading.getChildren().add(title);

        HBox cards = new HBox(18);

        cards.getChildren().addAll(
                portfolio(
                        "/assets/images/freelancer/portfolio-1.jpg",
                        "Chamonix Descent",
                        "Action Documentary • 2023"
                ),
                portfolio(
                        "/assets/images/freelancer/portfolio-2.jpg",
                        "Zambezi Run",
                        "Brand Campaign • 2024"
                ),
                portfolio(
                        "/assets/images/freelancer/portfolio-3.jpg",
                        "El Capitan Free",
                        "Short Film • 2022"
                )
        );

        for (Node node : cards.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }

        section.getChildren().addAll(heading, cards);
        return section;
    }

    private static VBox portfolio(
            String path,
            String title,
            String subtitle
    ) {
        VBox box = new VBox();
        box.setPrefHeight(240);
        box.setMinHeight(240);
        box.setMaxHeight(240);
        box.setStyle(
                "-fx-background-color:" + SURFACE + ";" +
                "-fx-background-radius:16px;" +
                "-fx-border-radius:16px;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:1px;" +
                "-fx-overflow:hidden;"
        );

        StackPane imageBox = new StackPane();
        imageBox.setPrefHeight(240);
        imageBox.setMaxHeight(240);

        ImageView iv = image(path, 350, 240);
        iv.setPreserveRatio(false);

        Rectangle clip = new Rectangle();
        clip.setArcWidth(32);
        clip.setArcHeight(32);
        clip.widthProperty().bind(imageBox.widthProperty());
        clip.heightProperty().bind(imageBox.heightProperty());
        imageBox.setClip(clip);

        Region shade = new Region();
        shade.setStyle(
                "-fx-background-color:linear-gradient(to bottom, transparent 42%, rgba(5,9,8,0.96) 100%);"
        );

        VBox caption = new VBox(2);
        caption.setPadding(new Insets(0, 16, 16, 16));
        caption.setAlignment(Pos.BOTTOM_LEFT);
        StackPane.setAlignment(caption, Pos.BOTTOM_LEFT);

        caption.getChildren().addAll(
                label(title, 17, TEXT, true),
                label(subtitle, 10, GREEN_SOFT, true)
        );

        imageBox.getChildren().addAll(iv, shade, caption);
        box.getChildren().add(imageBox);

        addHover(box);
        return box;
    }

    private static HBox sectionTitle(
            String icon,
            String title
    ) {
        HBox row = new HBox(8);
        row.setAlignment(Pos.CENTER_LEFT);
        row.getChildren().add(
                sectionTitleLabel(icon, title)
        );
        return row;
    }

    private static Label sectionTitleLabel(
            String icon,
            String title
    ) {
        Label l = label(
                icon + "  " + title,
                20,
                TEXT,
                true
        );
        l.setStyle(
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );
        return l;
    }

    private static HBox metaItem(
            String icon,
            String value
    ) {
        HBox box = new HBox(5);
        box.setAlignment(Pos.CENTER_LEFT);
        box.getChildren().addAll(
                label(icon, 13, GREEN_SOFT, true),
                label(value, 11, MUTED, false)
        );
        return box;
    }

    private static VBox glassCard() {
        VBox box = new VBox(12);
        box.setFillWidth(true);
        box.setStyle(
                "-fx-background-color:rgba(10,26,18,0.88);" +
                "-fx-border-color:rgba(255,255,255,0.12);" +
                "-fx-border-width:1px;" +
                "-fx-border-radius:16px;" +
                "-fx-background-radius:16px;"
        );
        return box;
    }

    private static Button iconCloseButton() {
        Button b = new Button("×");
        b.setPrefSize(42, 42);
        b.setMinSize(42, 42);
        b.setMaxSize(42, 42);
        b.setStyle(
                "-fx-background-color:rgba(5,9,8,0.72);" +
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:21px;" +
                "-fx-border-color:rgba(223,227,225,0.35);" +
                "-fx-border-radius:21px;" +
                "-fx-cursor:hand;"
        );
        b.setOnMouseEntered(e -> b.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:21px;" +
                "-fx-border-color:" + ORANGE + ";" +
                "-fx-border-radius:21px;" +
                "-fx-cursor:hand;"
        ));
        b.setOnMouseExited(e -> b.setStyle(
                "-fx-background-color:rgba(5,9,8,0.72);" +
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:21px;" +
                "-fx-border-color:rgba(223,227,225,0.35);" +
                "-fx-border-radius:21px;" +
                "-fx-cursor:hand;"
        ));
        return b;
    }

    private static Button primaryButton(String text) {
        Button b = new Button(text);
        b.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-text-fill:#000000;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10px;" +
                "-fx-padding:12 22 12 22;"
        );
        b.setCursor(javafx.scene.Cursor.HAND);

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(244,122,32,0.30));
        shadow.setRadius(14);
        b.setEffect(shadow);

        return b;
    }

    private static Button secondaryButton(String text) {
        Button b = new Button(text);
        b.setStyle(
                "-fx-background-color:rgba(141,186,24,0.08);" +
                "-fx-border-color:" + GREEN + ";" +
                "-fx-border-width:1px;" +
                "-fx-text-fill:" + GREEN_SOFT + ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10px;" +
                "-fx-border-radius:10px;" +
                "-fx-padding:12 24 12 24;"
        );
        b.setCursor(javafx.scene.Cursor.HAND);
        return b;
    }

    private static Button ghostButton(String text) {
        Button b = new Button(text);
        b.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:7 4 7 4;"
        );
        b.setCursor(javafx.scene.Cursor.HAND);
        return b;
    }

    private static Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {
        Label l = new Label(text);
        l.setWrapText(true);
        l.setStyle(
                "-fx-text-fill:" + color + ";" +
                "-fx-font-size:" + size + "px;" +
                "-fx-font-family:'Hanken Grotesk';" +
                "-fx-font-weight:" + (bold ? "700" : "400") + ";"
        );
        return l;
    }

    private static ImageView image(
            String path,
            double width,
            double height
    ) {
        ImageView iv = new ImageView();

        var stream = getClass().getResourceAsStream(path);
        if (stream != null) {
            iv.setImage(new Image(stream));
        }

        iv.setFitWidth(width);
        iv.setFitHeight(height);
        iv.setPreserveRatio(false);
        iv.setSmooth(true);

        return iv;
    }

    private static void addHover(Region node) {
        DropShadow glow = new DropShadow();
        glow.setRadius(20);
        glow.setSpread(0.10);
        glow.setColor(Color.rgb(141,186,24,0.28));

        node.setOnMouseEntered(e -> {
            node.setScaleX(1.012);
            node.setScaleY(1.012);
            node.setEffect(glow);
        });

        node.setOnMouseExited(e -> {
            node.setScaleX(1);
            node.setScaleY(1);
            node.setEffect(null);
        });
    }

    public Scene getFreelancerProfileViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

ScrollPane scroll = new ScrollPane();
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle(
                "-fx-background:" + BG + ";" +
                "-fx-background-color:" + BG + ";" +
                "-fx-border-color:transparent;"
        );

        VBox page = new VBox(24);
        // Match the global YatraSetu system container padding (32px).
        page.setPadding(new Insets(32));
        page.setMaxWidth(Double.MAX_VALUE);
        page.setFillWidth(true);
        page.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-background-image: linear-gradient(to bottom, rgba(15,38,25,0.18), transparent 35%);"
        );

        page.getChildren().addAll(
                profileHero(),
                metrics(),
                aboutSection(),
                portfolioSection()
        );

        scroll.setContent(page);
        viewRoot.setCenter(scroll);

            viewRoot.setStyle("-fx-background-color:" + BG + ";");
built = true;
        }
BorderPane root =
                new BorderPane();

        root.setLeft(
                OrganizerSidebar.createSidebar()
        );

        OrganizerSidebar.setActivePage(
                "Marketing & Brands"
        );

        root.setCenter(
                viewRoot
        );

        root.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    
    
    }


    private void back() {
        if (callBack != null) {
            callBack.run();
        }
    }

}
