package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class MarketplaceView extends BorderPane {

    private static final String BG = TravelerDashboard.BG;
    private static final String CARD = TravelerDashboard.CARD;
    private static final String CARD_2 = TravelerDashboard.CARD_2;
    private static final String BORDER = TravelerDashboard.BORDER;

    private static final String GREEN = TravelerDashboard.GREEN;
    private static final String GREEN_BRIGHT = TravelerDashboard.GREEN_BRIGHT;

    private static final String ORANGE = TravelerDashboard.ORANGE;
    private static final String ORANGE_LIGHT = TravelerDashboard.ORANGE_LIGHT;

    private static final String WHITE = TravelerDashboard.WHITE;
    private static final String TEXT = TravelerDashboard.TEXT;
    private static final String MUTED = TravelerDashboard.MUTED;

    public MarketplaceView() {

        setStyle(
                "-fx-background-color:" + BG + ";"
        );

        buildUI();
    }

    // =========================================================
    // MAIN UI
    // =========================================================

    private void buildUI() {

        VBox root = new VBox(24);

        root.setPadding(
                new Insets(10, 0, 40, 0)
        );

        root.setFillWidth(true);

        // -----------------------------------------------------
        // HEADER
        // -----------------------------------------------------

        VBox header = new VBox(7);

        Label eyebrow = TravelerDashboard.label(
                "ADVENTURE MARKETPLACE",
                11,
                GREEN_BRIGHT,
                true
        );

        Label title = TravelerDashboard.label(
                "Gear up for your next adventure",
                30,
                WHITE,
                true
        );

        Label subtitle = TravelerDashboard.label(
                "Explore trekking gear, camping essentials and travel accessories selected for explorers.",
                14,
                MUTED,
                false
        );

        header.getChildren().addAll(
                eyebrow,
                title,
                subtitle
        );

        // -----------------------------------------------------
        // SEARCH + FILTER
        // -----------------------------------------------------

        HBox toolbar = new HBox(12);

        toolbar.setAlignment(Pos.CENTER_LEFT);

        TextField search = new TextField();

        search.setPromptText(
                "Search trekking gear..."
        );

        search.setPrefHeight(46);
        search.setPrefWidth(380);

        search.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:" + MUTED + ";" +
                "-fx-padding:0 16;"
        );

        ComboBox<String> category =
                new ComboBox<>();

        category.getItems().addAll(
                "All Categories",
                "Trekking",
                "Camping",
                "Clothing",
                "Footwear",
                "Travel Accessories"
        );

        category.setValue("All Categories");

        category.setPrefHeight(46);
        category.setPrefWidth(190);

        category.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-text-fill:" + WHITE + ";"
        );

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label cartCount = TravelerDashboard.label(
                "🛒  Cart  0",
                13,
                WHITE,
                true
        );

        Button cart = new Button(
                "🛒  Cart"
        );

        cart.setPrefHeight(46);

        cart.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        toolbar.getChildren().addAll(
                search,
                category,
                spacer,
                cart
        );

        // -----------------------------------------------------
        // FEATURED BANNER
        // -----------------------------------------------------

        HBox banner = createBanner();

        // -----------------------------------------------------
        // SECTION TITLE
        // -----------------------------------------------------

        HBox productsHeader =
                new HBox();

        Label productsTitle =
                TravelerDashboard.label(
                        "Popular gear",
                        21,
                        WHITE,
                        true
                );

        Region productsSpacer = new Region();

        HBox.setHgrow(
                productsSpacer,
                Priority.ALWAYS
        );

        Label count =
                TravelerDashboard.label(
                        "8 products",
                        12,
                        MUTED,
                        false
                );

        productsHeader.getChildren().addAll(
                productsTitle,
                productsSpacer,
                count
        );

        // -----------------------------------------------------
        // PRODUCTS GRID
        // -----------------------------------------------------

        TilePane products =
                new TilePane();

        products.setHgap(18);
        products.setVgap(18);

        products.setPrefColumns(5);

        products.setTileAlignment(
                Pos.TOP_LEFT
        );

        products.getChildren().addAll(

                productCard(
                        "/assets/images/rajmachi.jpeg",
                        "Trekking Backpack",
                        "45L Waterproof Backpack",
                        "₹2,499",
                        "4.8"
                ),

                productCard(
                        "/assets/images/harihar.jpeg",
                        "Trekking Shoes",
                        "Mountain Grip Hiking Shoes",
                        "₹3,299",
                        "4.7"
                ),

                productCard(
                        "/assets/images/konkan.jpeg",
                        "Camping Tent",
                        "2 Person Lightweight Tent",
                        "₹4,599",
                        "4.9"
                ),

                productCard(
                        "/assets/images/rajmachi.jpeg",
                        "Travel Jacket",
                        "Water Resistant Trek Jacket",
                        "₹2,799",
                        "4.6"
                ),

                productCard(
                        "/assets/images/harihar.jpeg",
                        "Headlamp",
                        "Rechargeable Adventure Headlamp",
                        "₹799",
                        "4.8"
                ),

                productCard(
                        "/assets/images/konkan.jpeg",
                        "Camping Mat",
                        "Lightweight Sleeping Mat",
                        "₹1,199",
                        "4.5"
                ),

                productCard(
                        "/assets/images/rajmachi.jpeg",
                        "Steel Bottle",
                        "1L Insulated Travel Bottle",
                        "₹699",
                        "4.7"
                ),

                productCard(
                        "/assets/images/harihar.jpeg",
                        "Rain Cover",
                        "Universal Backpack Rain Cover",
                        "₹399",
                        "4.6"
                )
        );

        // -----------------------------------------------------
        // ROOT
        // -----------------------------------------------------

        root.getChildren().addAll(
                header,
                toolbar,
                banner,
                productsHeader,
                products
        );

        // -----------------------------------------------------
        // SCROLL
        // -----------------------------------------------------

        ScrollPane scroll =
                new ScrollPane(root);

        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setPannable(true);

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        setCenter(scroll);
    }

    // =========================================================
    // BANNER
    // =========================================================

    private HBox createBanner() {

        HBox banner =
                new HBox(25);

        banner.setAlignment(
                Pos.CENTER_LEFT
        );

        banner.setPadding(
                new Insets(24)
        );

        banner.setMinHeight(170);

        banner.setStyle(
                "-fx-background-color:" + CARD_2 + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:18;" +
                "-fx-background-radius:18;"
        );

        VBox text =
                new VBox(9);

        Label eyebrow =
                TravelerDashboard.label(
                        "TRAVEL SMART",
                        11,
                        ORANGE_LIGHT,
                        true
                );

        Label title =
                TravelerDashboard.label(
                        "Everything you need\nfor the trail.",
                        25,
                        WHITE,
                        true
                );

        Label description =
                TravelerDashboard.label(
                        "Reliable gear makes every journey safer and more comfortable.",
                        13,
                        MUTED,
                        false
                );

        Button shop =
                TravelerDashboard.primaryButton(
                        "Shop Adventure Gear  →"
                );

        text.getChildren().addAll(
                eyebrow,
                title,
                description,
                shop
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        ImageView image =
                TravelerDashboard.loadImage(
                        "/assets/images/konkan.jpeg",
                        300,
                        145
                );

        image.setPreserveRatio(false);

        StackPane imageBox =
                new StackPane(image);

        imageBox.setPrefSize(
                300,
                145
        );

        banner.getChildren().addAll(
                text,
                spacer,
                imageBox
        );

        return banner;
    }

    // =========================================================
    // PRODUCT CARD
    // =========================================================

    private VBox productCard(
            String imagePath,
            String name,
            String description,
            String price,
            String rating
    ) {

        VBox card =
                new VBox();

        card.setPrefWidth(220);
        card.setMaxWidth(220);

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:16;" +
                "-fx-background-radius:16;"
        );

        // -----------------------------------------------------
        // IMAGE
        // -----------------------------------------------------

        StackPane imageBox =
                new StackPane();

        imageBox.setPrefHeight(145);

        ImageView image =
                TravelerDashboard.loadImage(
                        imagePath,
                        220,
                        145
                );

        image.setPreserveRatio(false);

        imageBox.getChildren().add(
                image
        );

        // -----------------------------------------------------
        // INFO
        // -----------------------------------------------------

        VBox info =
                new VBox(7);

        info.setPadding(
                new Insets(14)
        );

        Label productName =
                TravelerDashboard.label(
                        name,
                        15,
                        WHITE,
                        true
                );

        Label productDescription =
                TravelerDashboard.label(
                        description,
                        11,
                        MUTED,
                        false
                );

        productDescription.setMaxHeight(34);

        HBox ratingBox =
                new HBox(5);

        Label star =
                TravelerDashboard.label(
                        "★",
                        12,
                        ORANGE_LIGHT,
                        true
                );

        Label ratingLabel =
                TravelerDashboard.label(
                        rating,
                        11,
                        TEXT,
                        true
                );

        ratingBox.getChildren().addAll(
                star,
                ratingLabel
        );

        HBox priceRow =
                new HBox();

        priceRow.setAlignment(
                Pos.CENTER_LEFT
        );

        Label priceLabel =
                TravelerDashboard.label(
                        price,
                        17,
                        GREEN_BRIGHT,
                        true
                );

        Region priceSpacer =
                new Region();

        HBox.setHgrow(
                priceSpacer,
                Priority.ALWAYS
        );

        Button add =
                new Button("+");

        add.setPrefSize(
                34,
                34
        );

        add.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-background-radius:9;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:18;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        add.setOnMouseEntered(
                e -> add.setStyle(
                        "-fx-background-color:" +
                        ORANGE_LIGHT + ";" +
                        "-fx-background-radius:9;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:18;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        add.setOnMouseExited(
                e -> add.setStyle(
                        "-fx-background-color:" +
                        ORANGE + ";" +
                        "-fx-background-radius:9;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:18;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        add.setOnAction(
                e -> showAddedMessage(
                        productName.getText()
                )
        );

        priceRow.getChildren().addAll(
                priceLabel,
                priceSpacer,
                add
        );

        info.getChildren().addAll(
                productName,
                productDescription,
                ratingBox,
                priceRow
        );

        card.getChildren().addAll(
                imageBox,
                info
        );

        return card;
    }

    // =========================================================
    // CART MESSAGE
    // =========================================================

    private void showAddedMessage(
            String product
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Marketplace"
        );

        alert.setHeaderText(
                "Added to cart"
        );

        alert.setContentText(
                product +
                " has been added to your cart."
        );

        alert.show();
    }
}