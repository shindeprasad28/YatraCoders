package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.effect.DropShadow;

/**
 * YatraSetu Organizer - Brand Profile
 *
 * Brand profile based on the supplied YatraSetu Brand Profile reference:
 * Nomad Gear Co. / Outdoor Equipment.
 *
 * Actions:
 * - Close -> returns to Brands & Partners
 * - Message -> opens Organizer private static Chats
 */
public class BrandProfileView {

    private Scene scene;
    private Runnable callBack;


    private static BorderPane viewRoot =
            new BorderPane();
private static boolean built = false;


    private static final String BG = "#050908";
    private static final String SURFACE = "#0B1A12";
    private static final String ELEVATED = "#10281A";
    private static final String TEXT = "#DFE3E1";
    private static final String MUTED = "#DEC1B1";
    private static final String GREEN = "#A7D638";
    private static final String ORANGE = "#F47A20";
    private static final String BORDER = "#26372E";
    private static String brandName = "Nomad Gear Co.";

    


    public static void setBrandName(String brandName) {
        if (brandName != null && !brandName.isBlank()) {
            brandName = brandName;
        }
    }

    public static String getBrandName() {
        return brandName;
    }

    

    private static VBox hero() {

        VBox card = glassCard();
        card.setPadding(new Insets(0));
        card.setSpacing(0);

        StackPane cover = new StackPane();
        cover.setPrefHeight(240);
        cover.setMinHeight(240);
        cover.setMaxHeight(240);

        ImageView coverImage = image(
                "/assets/images/marketing/adventuregear.png",
                900,
                240
        );
        coverImage.setPreserveRatio(false);
        coverImage.fitWidthProperty().bind(cover.widthProperty());
        coverImage.setFitHeight(240);

        Region dark = new Region();
        dark.setStyle(
                "-fx-background-color:linear-gradient(" +
                "to bottom," +
                "rgba(5,9,8,0.18) 0%," +
                "rgba(5,9,8,0.25) 40%," +
                "rgba(5,9,8,0.94) 100%);"
        );

        cover.getChildren().addAll(
                coverImage,
                dark
        );

        // Close is part of the profile itself (top-right), not an outer page action.
        Button close = iconCloseButton();
        close.setOnAction(e -> {
            Login.homeStage.setScene(
                new BrandsPartnersView().getBrandsPartnersViewScene(() -> Login.homeStage.setScene(scene))
        );
        });
        StackPane.setAlignment(close, Pos.TOP_RIGHT);
        StackPane.setMargin(close, new Insets(18));
        cover.getChildren().add(close);

        VBox info = new VBox(14);
        info.setPadding(new Insets(0, 30, 26, 30));
        info.setStyle(
                "-fx-background-color:rgba(11,26,18,0.94);"
        );

        HBox row = new HBox(20);
        row.setAlignment(Pos.BOTTOM_LEFT);

        ImageView logoImage = image(
                "/assets/images/brands/adventuregear_logo.png",
                92,
                92
        );
        logoImage.setPreserveRatio(false);

        StackPane logo = new StackPane(logoImage);
        logo.setPrefSize(92,92);
        logo.setMinSize(92,92);
        logo.setMaxSize(92,92);
        logo.setStyle(
                "-fx-background-color:#0A0F0E;" +
                "-fx-background-radius:46;" +
                "-fx-border-color:#26372E;" +
                "-fx-border-width:3px;" +
                "-fx-border-radius:46;"
        );

        VBox details = new VBox(6);
        details.setAlignment(Pos.BOTTOM_LEFT);

        HBox titleRow = new HBox(12);
        titleRow.setAlignment(Pos.CENTER_LEFT);

        Label title = label(
                brandName,
                30,
                TEXT,
                true
        );

        Label category = label(
                "Outdoor Equipment",
                12,
                GREEN,
                true
        );
        category.setStyle(
                "-fx-background-color:rgba(167,214,56,0.10);" +
                "-fx-background-radius:14;" +
                "-fx-border-color:rgba(167,214,56,0.35);" +
                "-fx-border-radius:14;" +
                "-fx-padding:7 11;"
        );

        Label verified = label(
                "✓",
                14,
                "#263500",
                true
        );
        verified.setAlignment(Pos.CENTER);
        verified.setPrefSize(24,24);
        verified.setStyle(
                "-fx-background-color:" + GREEN + ";" +
                "-fx-background-radius:12;"
        );

        titleRow.getChildren().addAll(
                title,
                category,
                verified
        );

        HBox meta = new HBox(12);
        meta.getChildren().addAll(
                metaItem("⌖", "Seattle, WA"),
                metaItem("◉", "nomadgear.example.com"),
                metaItem("▣", "Joined 2022")
        );

        details.getChildren().addAll(
                titleRow,
                meta
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button message = button(
                "▣  Message",
                false
        );
        message.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new OrganizerChatsView().getOrganizerChatsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        HBox actions = new HBox(10, message);
        actions.setAlignment(Pos.CENTER_RIGHT);

        row.getChildren().addAll(
                logo,
                details,
                spacer,
                actions
        );

        info.getChildren().add(row);
        card.getChildren().addAll(cover, info);

        return card;
    }

    private static GridPane contentGrid() {

        GridPane grid = new GridPane();
        grid.setHgap(22);
        grid.setVgap(22);
        grid.setMaxWidth(Double.MAX_VALUE);

        ColumnConstraints left = new ColumnConstraints();
        left.setPercentWidth(32);
        left.setHgrow(Priority.ALWAYS);

        ColumnConstraints right = new ColumnConstraints();
        right.setPercentWidth(68);
        right.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(left, right);

        VBox leftColumn = new VBox(
                22,
                aboutBrand(),
                verification()
        );

        VBox rightColumn = productsPanel();

        grid.add(leftColumn, 0, 0);
        grid.add(rightColumn, 1, 0);

        return grid;
    }

    private static VBox aboutBrand() {

        VBox card = glassCard();

        card.getChildren().addAll(
                sectionTitle("ⓘ", "About Brand"),
                label(
                        "Nomad Gear Co. specializes in high-durability, ultralight " +
                        "equipment for serious adventurers. We partner with YatraSetu " +
                        "guides to test and showcase our products in the most demanding environments.",
                        14,
                        MUTED,
                        false
                ),
                sectionTitle("↗", "Social Links")
        );

        HBox links = new HBox(10);
        links.getChildren().addAll(
                iconButton("↗"),
                iconButton("⤴")
        );

        card.getChildren().add(links);

        return card;
    }

    private static VBox verification() {

        VBox card = glassCard();
        card.setStyle(
                styleCard() +
                "-fx-border-width:1 1 1 4;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-left-color:" + GREEN + ";"
        );

        card.getChildren().addAll(
                sectionTitle("✓", "Verification"),
                label(
                        "Your business documents have been verified.",
                        13,
                        MUTED,
                        false
                ),
                verificationRow("▣", "Business License"),
                verificationRow("▤", "Tax ID")
        );

        // Document update controls intentionally removed from the public static profile.

        return card;
    }

    private static VBox productsPanel() {

        VBox card = glassCard();
        card.setPadding(new Insets(0));
        card.setSpacing(0);

        HBox tabs = new HBox(0);
        tabs.setPadding(new Insets(0, 8, 0, 8));
        tabs.setStyle(
                "-fx-background-color:rgba(5,9,8,0.45);" +
                "-fx-border-color:rgba(87,66,55,0.35);" +
                "-fx-border-width:0 0 1 0;"
        );

        Button active = tab("▣  Active Products", true);
        Button campaigns = tab("⚑  Campaign History", false);
        Button sponsors = tab("↺  Sponsorships", false);

        tabs.getChildren().addAll(
                active,
                campaigns,
                sponsors
        );

        VBox body = new VBox(16);
        body.setPadding(new Insets(22));

        GridPane products = new GridPane();
        products.setHgap(14);
        products.setVgap(14);

        products.add(
                product(
                        "Apex 45L Pack",
                        "Gear",
                        "Ultralight multi-day pack preferred by high-altitude guides.",
                        "3 Active Campaigns",
                        "/assets/images/marketing/adventuregear.png"
                ),
                0, 0
        );

        products.add(
                product(
                        "Summit V2 Boots",
                        "Footwear",
                        "GORE-TEX lined approach boots designed for rocky terrain.",
                        "1 Active Campaign",
                        "/assets/images/marketing/mountainbrew.png"
                ),
                1, 0
        );

        ColumnConstraints a = new ColumnConstraints();
        a.setPercentWidth(50);
        a.setHgrow(Priority.ALWAYS);

        ColumnConstraints b = new ColumnConstraints();
        b.setPercentWidth(50);
        b.setHgrow(Priority.ALWAYS);

        products.getColumnConstraints().addAll(a, b);

        // "Add New Product" is intentionally removed from the public static brand profile.

        body.getChildren().add(products);

        card.getChildren().addAll(
                tabs,
                body
        );

        return card;
    }

    private static VBox product(
            String name,
            String category,
            String description,
            String campaigns,
            String path
    ) {

        VBox card = new VBox(0);
        card.setStyle(
                "-fx-background-color:#262B2A;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#574237;" +
                "-fx-border-radius:14;"
        );

        ImageView image = image(path, 300, 120);
        image.setPreserveRatio(false);

        StackPane imageBox = new StackPane(image);
        imageBox.setPrefHeight(120);
        imageBox.setMaxWidth(Double.MAX_VALUE);

        VBox info = new VBox(8);
        info.setPadding(new Insets(14));

        HBox title = new HBox(8);
        title.setAlignment(Pos.CENTER_LEFT);

        Label nameLabel = label(name, 15, TEXT, true);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label tag = label(category, 10, MUTED, true);
        tag.setStyle(
                "-fx-background-color:#313634;" +
                "-fx-background-radius:5;" +
                "-fx-padding:4 7;"
        );

        title.getChildren().addAll(
                nameLabel,
                spacer,
                tag
        );

        info.getChildren().addAll(
                title,
                label(description, 11, MUTED, false),
                label(campaigns, 11, GREEN, true)
        );

        card.getChildren().addAll(
                imageBox,
                info
        );

        addHover(card);
        return card;
    }

    private static Button tab(String text, boolean active) {

        Button b = new Button(text);
        b.setPrefHeight(48);
        b.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + (active ? "#FFB68C" : MUTED) + ";" +
                "-fx-border-color:" + (active ? ORANGE : "transparent") + ";" +
                "-fx-border-width:0 0 2 0;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:700;"
        );
        return b;
    }

    private static HBox verificationRow(
            String icon,
            String name
    ) {

        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(10));
        row.setStyle(
                "-fx-background-color:#262B2A;" +
                "-fx-background-radius:9;" +
                "-fx-border-color:rgba(87,66,55,0.35);" +
                "-fx-border-radius:9;"
        );

        row.getChildren().addAll(
                label(icon, 16, GREEN, true),
                label(name, 12, TEXT, true)
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        row.getChildren().add(
                label("Verified", 10, GREEN, true)
        );

        return row;
    }

    private static Label sectionTitle(
            String icon,
            String text
    ) {

        Label l = label(
                icon + "  " + text,
                21,
                TEXT,
                true
        );
        return l;
    }

    private static HBox metaItem(
            String icon,
            String text
    ) {

        HBox row = new HBox(5);
        row.setAlignment(Pos.CENTER_LEFT);
        row.getChildren().addAll(
                label(icon, 14, MUTED, true),
                label(text, 12, MUTED, false)
        );
        return row;
    }

    private static Button iconButton(String text) {
        Button b = new Button(text);
        b.setPrefSize(42, 38);
        b.setStyle(
                "-fx-background-color:#313634;" +
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-background-radius:8;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:8;"
        );
        return b;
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

    private static Button button(
            String text,
            boolean primary
    ) {

        Button b = new Button(text);
        b.setStyle(
                "-fx-background-color:" +
                (primary ? ORANGE : "transparent") + ";" +
                "-fx-text-fill:" +
                (primary ? "#2C160A" : GREEN) + ";" +
                "-fx-border-color:" +
                (primary ? ORANGE : GREEN) + ";" +
                "-fx-border-width:1;" +
                "-fx-background-radius:12;" +
                "-fx-border-radius:12;" +
                "-fx-padding:11 18;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:700;"
        );
        return b;
    }

    private static VBox glassCard() {
        VBox box = new VBox(14);
        box.setPadding(new Insets(22));
        box.setMaxWidth(Double.MAX_VALUE);
        box.setStyle(styleCard());
        return box;
    }

    private static String styleCard() {
        return
                "-fx-background-color:rgba(11,26,18,0.88);" +
                "-fx-background-radius:24;" +
                "-fx-border-color:rgba(16,40,26,0.72);" +
                "-fx-border-radius:24;";
    }

    private static void addHover(Region node) {
        DropShadow glow = new DropShadow();
        glow.setRadius(24);
        glow.setSpread(0.15);
        glow.setColor(Color.rgb(167,214,56,0.20));

        node.setOnMouseEntered(
                e -> node.setEffect(glow)
        );
        node.setOnMouseExited(
                e -> node.setEffect(null)
        );
    }

    private static Label label(
            String text,
            double size,
            String color,
            boolean bold
    ) {
        Label l = new Label(text);
        l.setWrapText(true);
        l.setTextFill(Color.web(color));
        l.setFont(
                javafx.scene.text.Font.font(
                        bold
                                ? "System Bold"
                                : "System",
                        size
                )
        );
        return l;
    }

    private static ImageView image(
            String path,
            double width,
            double height
    ) {

        ImageView view = new ImageView();

        java.io.InputStream stream =
                getClass().getResourceAsStream(path);

        if (stream != null) {
            view.setImage(new Image(stream));
        }

        view.setFitWidth(width);
        view.setFitHeight(height);
        view.setPreserveRatio(true);
        view.setSmooth(true);
        view.setPickOnBounds(true);

        return view;
    }

    public Scene getBrandProfileViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

ScrollPane scroll = new ScrollPane();
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-background:" + BG + ";" +
                "-fx-border-color:transparent;"
        );

        VBox page = new VBox(24);
        // Match the global YatraSetu system container padding (32px).
        page.setFillWidth(true);
        page.setMaxWidth(Double.MAX_VALUE);
        page.setPadding(new Insets(32));
        page.setStyle("-fx-background-color:" + BG + ";");

        page.getChildren().addAll(
                hero(),
                contentGrid()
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
