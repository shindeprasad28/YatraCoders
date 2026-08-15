package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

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

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd MMM yyyy");

    // =========================================================
    // PRODUCT
    // =========================================================

    private static class Product {

        String image;
        String name;
        String description;
        double price;
        double rating;
        String category;

        Product(
                String image,
                String name,
                String description,
                double price,
                double rating,
                String category
        ) {
            this.image = image;
            this.name = name;
            this.description = description;
            this.price = price;
            this.rating = rating;
            this.category = category;
        }
    }

    // =========================================================
    // CART ITEM
    // =========================================================

    private static class CartItem {

        Product product;
        int quantity;

        CartItem(Product product) {
            this.product = product;
            this.quantity = 1;
        }

        double total() {
            return product.price * quantity;
        }
    }

    // =========================================================
    // ORDER
    // =========================================================

    private static class Order {

        String orderId;

        List<CartItem> items =
                new ArrayList<>();

        double amount;

        LocalDate orderDate;

        LocalDate deliveryDate;

        LocalDate deliveredDate;

        LocalDate autoConfirmDate;

        String status;

        boolean deliveryConfirmed;

        boolean problemReported;

        boolean paymentHeld;

        boolean delayed;

        boolean sellerMarkedDelivered;

        String sellerName;

        String problemReason;

        String problemNotes;

        Order(
                String orderId,
                List<CartItem> cartItems,
                LocalDate orderDate,
                LocalDate deliveryDate
        ) {

            this.orderId = orderId;

            for (CartItem item : cartItems) {

                CartItem copy =
                        new CartItem(item.product);

                copy.quantity =
                        item.quantity;

                items.add(copy);
            }

            this.orderDate = orderDate;

            this.deliveryDate = deliveryDate;

            this.amount =
                    calculateAmount();

            this.status =
                    "Confirmed";

            this.deliveryConfirmed =
                    false;

            this.problemReported =
                    false;

            this.paymentHeld =
                    true;

            this.delayed =
                    false;

            this.sellerMarkedDelivered =
                    false;

            this.sellerName =
                    "Adventure Brand";

            this.autoConfirmDate =
                    deliveryDate.plusDays(2);
        }

        double calculateAmount() {

            double total = 0;

            for (CartItem item : items) {
                total += item.total();
            }

            return total;
        }

        String productsText() {

            if (items.isEmpty()) {
                return "No products";
            }

            if (items.size() == 1) {
                return items.get(0).product.name;
            }

            return items.get(0).product.name
                    + " + "
                    + (items.size() - 1)
                    + " more";
        }
    }

    // =========================================================
    // DATA
    // =========================================================

    private final List<Product> products =
            new ArrayList<>();

    private final List<CartItem> cartItems =
            new ArrayList<>();

    private final List<Order> orders =
            new ArrayList<>();

    private Label cartCountLabel;

    private Label productCountLabel;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public MarketplaceView() {

        setStyle(
                "-fx-background-color:" + BG + ";"
        );

        loadProducts();

        loadMockOrders();

        buildUI();
    }

    // =========================================================
    // LOAD PRODUCTS
    // =========================================================

    private void loadProducts() {

        products.clear();

        products.add(
                new Product(
                        "/assets/images/rajmachi.jpeg",
                        "Trekking Backpack",
                        "45L Waterproof Backpack",
                        2499,
                        4.8,
                        "Trekking"
                )
        );

        products.add(
                new Product(
                        "/assets/images/harihar.jpeg",
                        "Trekking Shoes",
                        "Mountain Grip Hiking Shoes",
                        3299,
                        4.7,
                        "Footwear"
                )
        );

        products.add(
                new Product(
                        "/assets/images/konkan.jpeg",
                        "Camping Tent",
                        "2 Person Lightweight Tent",
                        4599,
                        4.9,
                        "Camping"
                )
        );

        products.add(
                new Product(
                        "/assets/images/rajmachi.jpeg",
                        "Travel Jacket",
                        "Water Resistant Trek Jacket",
                        2799,
                        4.6,
                        "Clothing"
                )
        );

        products.add(
                new Product(
                        "/assets/images/harihar.jpeg",
                        "Adventure Headlamp",
                        "Rechargeable Adventure Headlamp",
                        799,
                        4.8,
                        "Camping"
                )
        );

        products.add(
                new Product(
                        "/assets/images/konkan.jpeg",
                        "Camping Mat",
                        "Lightweight Sleeping Mat",
                        1199,
                        4.5,
                        "Camping"
                )
        );

        products.add(
                new Product(
                        "/assets/images/rajmachi.jpeg",
                        "Steel Bottle",
                        "1L Insulated Travel Bottle",
                        699,
                        4.7,
                        "Travel Accessories"
                )
        );

        products.add(
                new Product(
                        "/assets/images/harihar.jpeg",
                        "Rain Cover",
                        "Universal Backpack Rain Cover",
                        399,
                        4.6,
                        "Travel Accessories"
                )
        );
    }

    // =========================================================
    // MOCK ORDERS
    // =========================================================

    private void loadMockOrders() {

        orders.clear();

        if (products.size() < 3) {
            return;
        }

        // -----------------------------------------------------
        // ORDER 1
        // Delivered - waiting for verification
        // -----------------------------------------------------

        List<CartItem> first =
                new ArrayList<>();

        CartItem backpack =
                new CartItem(products.get(0));

        first.add(backpack);

        Order order1 =
                new Order(
                        "YC-ORD-1001",
                        first,
                        LocalDate.now().minusDays(7),
                        LocalDate.now().minusDays(2)
                );

        order1.status =
                "Delivered";

        order1.sellerMarkedDelivered =
                true;

        order1.deliveredDate =
                LocalDate.now().minusDays(2);

        order1.autoConfirmDate =
                LocalDate.now().plusDays(1);

        order1.paymentHeld =
                true;

        orders.add(order1);

        // -----------------------------------------------------
        // ORDER 2
        // Out for Delivery
        // -----------------------------------------------------

        List<CartItem> second =
                new ArrayList<>();

        CartItem shoes =
                new CartItem(products.get(1));

        second.add(shoes);

        Order order2 =
                new Order(
                        "YC-ORD-1002",
                        second,
                        LocalDate.now().minusDays(2),
                        LocalDate.now().plusDays(2)
                );

        order2.status =
                "Out for Delivery";

        order2.paymentHeld =
                true;

        orders.add(order2);
    }

    // =========================================================
    // MAIN UI
    // =========================================================

    private void buildUI() {

        VBox root =
                new VBox(22);

        root.setPadding(
                new Insets(
                        10,
                        20,
                        35,
                        20
                )
        );

        root.setFillWidth(true);

        // =====================================================
        // HEADER
        // =====================================================

        VBox header =
                new VBox(7);

        Label eyebrow =
                TravelerDashboard.label(
                        "ADVENTURE MARKETPLACE",
                        11,
                        GREEN_BRIGHT,
                        true
                );

        Label title =
                TravelerDashboard.label(
                        "Gear up for your next adventure",
                        30,
                        WHITE,
                        true
                );

        Label subtitle =
                TravelerDashboard.label(
                        "Explore trekking gear, camping essentials and travel accessories.",
                        14,
                        MUTED,
                        false
                );

        header.getChildren().addAll(
                eyebrow,
                title,
                subtitle
        );

        // =====================================================
        // NAVIGATION
        //
        // IMPORTANT:
        // My Orders is independent from Marketplace.
        // =====================================================

        HBox navigation =
                new HBox(10);

        navigation.setAlignment(
                Pos.CENTER_LEFT
        );

        Button marketplaceButton =
                TravelerDashboard.primaryButton(
                        "🛍 Marketplace"
                );

        Button cartButton =
                TravelerDashboard.outlineButton(
                        "🛒 Cart"
                );

        Button myOrdersButton =
                TravelerDashboard.outlineButton(
                        "📦 My Orders"
                );

        cartCountLabel =
                TravelerDashboard.label(
                        "0 items",
                        11,
                        MUTED,
                        false
                );

        marketplaceButton.setOnAction(
                e -> showProducts()
        );

        cartButton.setOnAction(
                e -> showCart()
        );

        myOrdersButton.setOnAction(
                e -> showOrders()
        );

        navigation.getChildren().addAll(
                marketplaceButton,
                cartButton,
                myOrdersButton,
                cartCountLabel
        );

        // =====================================================
        // ROOT WRAPPER
        // =====================================================

        VBox wrapper =
                new VBox(18);

        wrapper.setPadding(
                new Insets(
                        10,
                        0,
                        20,
                        0
                )
        );

        wrapper.getChildren().addAll(
                header,
                navigation
        );

        setTop(wrapper);

        showProducts();
    }

    // =========================================================
    // MARKETPLACE PAGE
    // =========================================================

    private void showProducts() {

        VBox page =
                new VBox(22);

        HBox toolbar =
                new HBox(12);

        toolbar.setAlignment(
                Pos.CENTER_LEFT
        );

        TextField search =
                new TextField();

        search.setPromptText(
                "Search trekking gear..."
        );

        search.setPrefHeight(46);

        search.setPrefWidth(390);

        search.setStyle(
                inputStyle()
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

        category.setValue(
                "All Categories"
        );

        category.setPrefHeight(46);

        category.setPrefWidth(190);

        category.setStyle(
                inputStyle()
        );

        Button searchButton =
                TravelerDashboard.primaryButton(
                        "Search"
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button cart =
                TravelerDashboard.primaryButton(
                        "🛒 Open Cart"
                );

        cart.setOnAction(
                e -> showCart()
        );

        toolbar.getChildren().addAll(
                search,
                category,
                searchButton,
                spacer,
                cart
        );

        HBox banner =
                createBanner();

        HBox productsHeader =
                new HBox();

        Label productTitle =
                TravelerDashboard.label(
                        "Adventure Products",
                        21,
                        WHITE,
                        true
                );

        Region productSpacer =
                new Region();

        HBox.setHgrow(
                productSpacer,
                Priority.ALWAYS
        );

        productCountLabel =
                TravelerDashboard.label(
                        products.size()
                                + " products",
                        12,
                        MUTED,
                        false
                );

        productsHeader.getChildren().addAll(
                productTitle,
                productSpacer,
                productCountLabel
        );

        TilePane grid =
                new TilePane();

        grid.setHgap(18);

        grid.setVgap(18);

        grid.setPrefColumns(4);

        grid.setTileAlignment(
                Pos.TOP_LEFT
        );

        Runnable refresh =
                () -> {

                    grid.getChildren().clear();

                    String query =
                            search.getText()
                                    .trim()
                                    .toLowerCase();

                    String selectedCategory =
                            category.getValue();

                    int count = 0;

                    for (Product product : products) {

                        boolean searchMatch =
                                query.isEmpty()
                                ||
                                product.name
                                        .toLowerCase()
                                        .contains(query)
                                ||
                                product.description
                                        .toLowerCase()
                                        .contains(query);

                        boolean categoryMatch =
                                selectedCategory.equals(
                                        "All Categories"
                                )
                                ||
                                product.category.equals(
                                        selectedCategory
                                );

                        if (
                                searchMatch
                                &&
                                categoryMatch
                        ) {

                            grid.getChildren().add(
                                    productCard(product)
                            );

                            count++;
                        }
                    }

                    productCountLabel.setText(
                            count + " products"
                    );
                };

        searchButton.setOnAction(
                e -> refresh.run()
        );

        category.setOnAction(
                e -> refresh.run()
        );

        search.setOnAction(
                e -> refresh.run()
        );

        refresh.run();

        page.getChildren().addAll(
                toolbar,
                banner,
                productsHeader,
                grid
        );

        setScrollContent(page);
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

        text.getChildren().addAll(

                TravelerDashboard.label(
                        "TRAVEL SMART",
                        11,
                        ORANGE_LIGHT,
                        true
                ),

                TravelerDashboard.label(
                        "Everything you need\nfor the trail.",
                        25,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Reliable gear makes every journey safer and more comfortable.",
                        13,
                        MUTED,
                        false
                )
        );

        Button shop =
                TravelerDashboard.primaryButton(
                        "Shop Adventure Gear →"
                );

        shop.setOnAction(
                e -> showProducts()
        );

        text.getChildren().add(shop);

        Region spacer =
                new Region();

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
            Product product
    ) {

        VBox card =
                new VBox();

        card.setPrefWidth(230);

        card.setMaxWidth(230);

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:16;" +
                "-fx-background-radius:16;"
        );

        ImageView image =
                TravelerDashboard.loadImage(
                        product.image,
                        230,
                        145
                );

        image.setPreserveRatio(false);

        StackPane imageBox =
                new StackPane(image);

        imageBox.setPrefHeight(145);

        VBox info =
                new VBox(8);

        info.setPadding(
                new Insets(14)
        );

        Label name =
                TravelerDashboard.label(
                        product.name,
                        15,
                        WHITE,
                        true
                );

        Label description =
                TravelerDashboard.label(
                        product.description,
                        11,
                        MUTED,
                        false
                );

        description.setWrapText(true);

        Label category =
                TravelerDashboard.label(
                        product.category,
                        10,
                        GREEN_BRIGHT,
                        true
                );

        HBox rating =
                new HBox(5);

        rating.getChildren().addAll(

                TravelerDashboard.label(
                        "★",
                        12,
                        ORANGE_LIGHT,
                        true
                ),

                TravelerDashboard.label(
                        String.valueOf(
                                product.rating
                        ),
                        11,
                        TEXT,
                        true
                )
        );

        HBox priceRow =
                new HBox();

        priceRow.setAlignment(
                Pos.CENTER_LEFT
        );

        Label price =
                TravelerDashboard.label(
                        money(product.price),
                        17,
                        GREEN_BRIGHT,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button add =
                TravelerDashboard.primaryButton(
                        "+ Add"
                );

        add.setOnAction(
                e -> addToCart(product)
        );

        Button details =
                TravelerDashboard.outlineButton(
                        "Details"
                );

        details.setOnAction(
                e -> showProductDetails(product)
        );

        priceRow.getChildren().addAll(
                price,
                spacer,
                add
        );

        info.getChildren().addAll(
                name,
                description,
                category,
                rating,
                priceRow,
                details
        );

        card.getChildren().addAll(
                imageBox,
                info
        );

        return card;
    }

    // =========================================================
    // PRODUCT DETAILS
    // =========================================================

    private void showProductDetails(
            Product product
    ) {

        Dialog<Void> dialog =
                new Dialog<>();

        dialog.setTitle(product.name);

        VBox root =
                new VBox(14);

        root.setPadding(
                new Insets(20)
        );

        root.setPrefWidth(470);

        ImageView image =
                TravelerDashboard.loadImage(
                        product.image,
                        420,
                        220
                );

        image.setPreserveRatio(false);

        root.getChildren().addAll(

                image,

                TravelerDashboard.label(
                        product.name,
                        22,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        product.description,
                        13,
                        MUTED,
                        false
                ),

                TravelerDashboard.label(
                        "Category: "
                                + product.category,
                        12,
                        TEXT,
                        false
                ),

                TravelerDashboard.label(
                        "Rating: ★ "
                                + product.rating,
                        12,
                        ORANGE_LIGHT,
                        true
                ),

                TravelerDashboard.label(
                        money(product.price),
                        22,
                        GREEN_BRIGHT,
                        true
                )
        );

        Button add =
                TravelerDashboard.primaryButton(
                        "Add to Cart"
                );

        add.setOnAction(
                e -> {

                    addToCart(product);

                    dialog.close();
                }
        );

        root.getChildren().add(add);

        dialog.getDialogPane()
                .setContent(root);

        dialog.getDialogPane()
                .getButtonTypes()
                .add(ButtonType.CLOSE);

        dialog.showAndWait();
    }

    // =========================================================
    // ADD TO CART
    // =========================================================

    private void addToCart(
            Product product
    ) {

        for (CartItem item : cartItems) {

            if (
                    item.product.name.equals(
                            product.name
                    )
            ) {

                item.quantity++;

                updateCartCount();

                showInfo(
                        "Cart Updated",
                        product.name
                                + " quantity increased."
                );

                return;
            }
        }

        cartItems.add(
                new CartItem(product)
        );

        updateCartCount();

        showInfo(
                "Added to Cart",
                product.name
                        + " has been added to your cart."
        );
    }

    // =========================================================
    // CART PAGE
    // =========================================================

    private void showCart() {

        VBox page =
                new VBox(18);

        page.getChildren().addAll(

                TravelerDashboard.label(
                        "🛒 My Cart",
                        25,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Review your products before checkout.",
                        13,
                        MUTED,
                        false
                )
        );

        if (cartItems.isEmpty()) {

            VBox empty =
                    emptyBox(
                            "Your cart is empty",
                            "Add some adventure gear to continue."
                    );

            Button shop =
                    TravelerDashboard.primaryButton(
                            "Continue Shopping"
                    );

            shop.setOnAction(
                    e -> showProducts()
            );

            empty.getChildren().add(shop);

            page.getChildren().add(empty);

            setScrollContent(page);

            return;
        }

        VBox items =
                new VBox(12);

        for (CartItem item : cartItems) {

            items.getChildren().add(
                    cartItemCard(
                            item
                    )
            );
        }

        double total =
                getCartTotal();

        VBox summaryBox =
                new VBox(10);

        summaryBox.setPadding(
                new Insets(20)
        );

        summaryBox.setMaxWidth(420);

        summaryBox.setStyle(
                TravelerDashboard.cardStyle()
        );

        summaryBox.getChildren().addAll(

                TravelerDashboard.label(
                        "Order Summary",
                        18,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Subtotal: "
                                + money(total),
                        13,
                        TEXT,
                        false
                ),

                TravelerDashboard.label(
                        "Delivery: FREE",
                        13,
                        GREEN_BRIGHT,
                        false
                ),

                TravelerDashboard.label(
                        "Total: "
                                + money(total),
                        20,
                        GREEN_BRIGHT,
                        true
                )
        );

        Button checkout =
                TravelerDashboard.primaryButton(
                        "Proceed to Checkout →"
                );

        checkout.setOnAction(
                e -> showCheckout()
        );

        summaryBox.getChildren().add(
                checkout
        );

        HBox summary =
                new HBox(summaryBox);

        summary.setAlignment(
                Pos.CENTER_RIGHT
        );

        page.getChildren().addAll(
                items,
                summary
        );

        setScrollContent(page);
    }

    // =========================================================
    // CART ITEM
    // =========================================================

    private HBox cartItemCard(
            CartItem item
    ) {

        HBox card =
                new HBox(14);

        card.setAlignment(
                Pos.CENTER_LEFT
        );

        card.setPadding(
                new Insets(15)
        );

        card.setStyle(
                TravelerDashboard.cardStyle()
        );

        ImageView image =
                TravelerDashboard.loadImage(
                        item.product.image,
                        100,
                        80
                );

        image.setPreserveRatio(false);

        VBox info =
                new VBox(5);

        info.getChildren().addAll(

                TravelerDashboard.label(
                        item.product.name,
                        15,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        item.product.description,
                        11,
                        MUTED,
                        false
                ),

                TravelerDashboard.label(
                        money(item.product.price),
                        14,
                        GREEN_BRIGHT,
                        true
                )
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button minus =
                TravelerDashboard.outlineButton("−");

        Button quantity =
                TravelerDashboard.outlineButton(
                        String.valueOf(
                                item.quantity
                        )
                );

        Button plus =
                TravelerDashboard.outlineButton("+");

        minus.setOnAction(
                e -> {

                    if (item.quantity > 1) {

                        item.quantity--;

                    } else {

                        cartItems.remove(item);
                    }

                    updateCartCount();

                    showCart();
                }
        );

        plus.setOnAction(
                e -> {

                    item.quantity++;

                    updateCartCount();

                    showCart();
                }
        );

        Button remove =
                TravelerDashboard.outlineButton(
                        "Remove"
                );

        remove.setOnAction(
                e -> {

                    cartItems.remove(item);

                    updateCartCount();

                    showCart();
                }
        );

        Label total =
                TravelerDashboard.label(
                        money(item.total()),
                        15,
                        GREEN_BRIGHT,
                        true
                );

        VBox controls =
                new VBox(7);

        HBox quantityRow =
                new HBox(5);

        quantityRow.getChildren().addAll(
                minus,
                quantity,
                plus
        );

        controls.getChildren().addAll(
                quantityRow,
                remove
        );

        card.getChildren().addAll(
                image,
                info,
                spacer,
                controls,
                total
        );

        return card;
    }

    // =========================================================
    // CHECKOUT
    // =========================================================

    private void showCheckout() {

        if (cartItems.isEmpty()) {

            showInfo(
                    "Cart Empty",
                    "Please add a product first."
            );

            return;
        }

        VBox page =
                new VBox(18);

        page.getChildren().addAll(

                TravelerDashboard.label(
                        "Checkout",
                        25,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Enter delivery details and confirm your order.",
                        13,
                        MUTED,
                        false
                )
        );

        VBox form =
                new VBox(13);

        form.setPadding(
                new Insets(22)
        );

        form.setStyle(
                TravelerDashboard.cardStyle()
        );

        TextField name =
                input("Full Name");

        TextField phone =
                input("Mobile Number");

        TextField address =
                input("Delivery Address");

        TextField city =
                input("City");

        TextField pincode =
                input("PIN Code");

        ComboBox<String> payment =
                new ComboBox<>();

        payment.getItems().addAll(
                "Mock UPI Payment",
                "Mock Card Payment",
                "Mock Net Banking"
        );

        payment.setValue(
                "Mock UPI Payment"
        );

        payment.setPrefHeight(44);

        payment.setMaxWidth(
                Double.MAX_VALUE
        );

        payment.setStyle(
                inputStyle()
        );

        LocalDate sellerDeliveryDate =
                LocalDate.now().plusDays(5);

        VBox deliveryInfo =
                new VBox(7);

        deliveryInfo.setPadding(
                new Insets(14)
        );

        deliveryInfo.setStyle(
                "-fx-background-color:" + CARD_2 + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );

        deliveryInfo.getChildren().addAll(

                TravelerDashboard.label(
                        "Expected Delivery",
                        12,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        sellerDeliveryDate.format(
                                DATE_FORMAT
                        ),
                        17,
                        GREEN_BRIGHT,
                        true
                ),

                TravelerDashboard.label(
                        "Delivery date is provided by the brand/seller.",
                        11,
                        MUTED,
                        false
                ),

                TravelerDashboard.label(
                        "Payment is HELD until delivery is verified.",
                        11,
                        ORANGE_LIGHT,
                        false
                )
        );

        Label total =
                TravelerDashboard.label(
                        "Total: "
                                + money(
                                        getCartTotal()
                                ),
                        20,
                        GREEN_BRIGHT,
                        true
                );

        Button pay =
                TravelerDashboard.primaryButton(
                        "Pay & Place Order →"
                );

        pay.setOnAction(
                e -> {

                    if (
                            name.getText().isBlank()
                            ||
                            phone.getText().isBlank()
                            ||
                            address.getText().isBlank()
                            ||
                            city.getText().isBlank()
                            ||
                            pincode.getText().isBlank()
                    ) {

                        showInfo(
                                "Missing Details",
                                "Please fill all delivery details."
                        );

                        return;
                    }

                    createOrder(
                            sellerDeliveryDate
                    );
                }
        );

        form.getChildren().addAll(

                fieldLabel("Full Name"),
                name,

                fieldLabel("Mobile"),
                phone,

                fieldLabel("Address"),
                address,

                fieldLabel("City"),
                city,

                fieldLabel("PIN Code"),
                pincode,

                fieldLabel("Payment"),
                payment,

                deliveryInfo,

                total,

                pay
        );

        page.getChildren().add(form);

        setScrollContent(page);
    }

    // =========================================================
    // CREATE ORDER
    // =========================================================

    private void createOrder(
            LocalDate deliveryDate
    ) {

        String orderId =
                "YC-ORD-"
                        + (1000 + orders.size() + 1);

        Order order =
                new Order(
                        orderId,
                        cartItems,
                        LocalDate.now(),
                        deliveryDate
                );

        order.status =
                "Confirmed";

        order.paymentHeld =
                true;

        order.sellerName =
                "Adventure Brand";

        order.autoConfirmDate =
                deliveryDate.plusDays(2);

        orders.add(order);

        cartItems.clear();

        updateCartCount();

        showOrderConfirmation(order);
    }

    // =========================================================
    // ORDER CONFIRMATION
    // =========================================================

    private void showOrderConfirmation(
            Order order
    ) {

        VBox page =
                new VBox(18);

        page.setAlignment(
                Pos.TOP_CENTER
        );

        VBox card =
                new VBox(14);

        card.setAlignment(
                Pos.CENTER
        );

        card.setPadding(
                new Insets(35)
        );

        card.setMaxWidth(650);

        card.setStyle(
                TravelerDashboard.cardStyle()
        );

        card.getChildren().addAll(

                TravelerDashboard.label(
                        "✓",
                        50,
                        GREEN_BRIGHT,
                        true
                ),

                TravelerDashboard.label(
                        "Order Confirmed",
                        25,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Order ID: "
                                + order.orderId,
                        13,
                        MUTED,
                        false
                ),

                TravelerDashboard.label(
                        "Amount: "
                                + money(order.amount),
                        17,
                        GREEN_BRIGHT,
                        true
                ),

                TravelerDashboard.label(
                        "Expected Delivery: "
                                + order.deliveryDate.format(
                                        DATE_FORMAT
                                ),
                        14,
                        TEXT,
                        false
                ),

                TravelerDashboard.label(
                        "Auto Verification Date: "
                                + order.autoConfirmDate.format(
                                        DATE_FORMAT
                                ),
                        12,
                        ORANGE_LIGHT,
                        false
                ),

                TravelerDashboard.label(
                        "Payment is HELD until delivery is verified.",
                        12,
                        ORANGE_LIGHT,
                        true
                )
        );

        Button track =
                TravelerDashboard.primaryButton(
                        "Track Order →"
                );

        track.setOnAction(
                e -> showOrderDetails(order)
        );

        Button ordersButton =
                TravelerDashboard.outlineButton(
                        "My Orders"
                );

        ordersButton.setOnAction(
                e -> showOrders()
        );

        card.getChildren().addAll(
                track,
                ordersButton
        );

        page.getChildren().add(card);

        setScrollContent(page);
    }

    // =========================================================
    // MY ORDERS
    //
    // IMPORTANT:
    // येथे PRODUCT CARD नाही.
    // ADD TO CART नाही.
    // CART नाही.
    //
    // फक्त ORDER related content.
    // =========================================================

    private void showOrders() {

        VBox page =
                new VBox(18);

        Label title =
                TravelerDashboard.label(
                        "📦 My Orders",
                        25,
                        WHITE,
                        true
                );

        Label subtitle =
                TravelerDashboard.label(
                        "View your orders, track delivery, verify delivery and manage problems.",
                        13,
                        MUTED,
                        false
                );

        page.getChildren().addAll(
                title,
                subtitle
        );

        if (orders.isEmpty()) {

            page.getChildren().add(
                    emptyBox(
                            "No orders yet",
                            "Your marketplace orders will appear here."
                    )
            );

            setScrollContent(page);

            return;
        }

        for (Order order : orders) {

            updateAutomaticStatus(order);

            page.getChildren().add(
                    orderCard(order)
            );
        }

        setScrollContent(page);
    }

    // =========================================================
    // ORDER CARD
    // =========================================================

    private VBox orderCard(
            Order order
    ) {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(20)
        );

        card.setStyle(
                TravelerDashboard.cardStyle()
        );

        // -----------------------------------------------------
        // HEADER
        // -----------------------------------------------------

        HBox header =
                new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox orderInfo =
                new VBox(4);

        orderInfo.getChildren().addAll(

                TravelerDashboard.label(
                        order.orderId,
                        16,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        order.productsText(),
                        12,
                        MUTED,
                        false
                ),

                TravelerDashboard.label(
                        "Seller: "
                                + order.sellerName,
                        11,
                        MUTED,
                        false
                ),

                TravelerDashboard.label(
                        "Ordered: "
                                + order.orderDate.format(
                                        DATE_FORMAT
                                ),
                        11,
                        MUTED,
                        false
                )
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label status =
                statusLabel(
                        order.status
                );

        header.getChildren().addAll(
                orderInfo,
                spacer,
                status
        );

        // -----------------------------------------------------
        // DELIVERY BOX
        // -----------------------------------------------------

        VBox delivery =
                new VBox(12);

        delivery.setPadding(
                new Insets(14)
        );

        delivery.setStyle(
                "-fx-background-color:" + CARD_2 + ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:10;"
        );

        HBox deliveryRow =
                new HBox(30);

        deliveryRow.getChildren().addAll(

                orderInfoBlock(
                        "Amount",
                        money(order.amount)
                ),

                orderInfoBlock(
                        "Delivery Date",
                        order.deliveryDate.format(
                                DATE_FORMAT
                        )
                ),

                orderInfoBlock(
                        "Payment",
                        order.paymentHeld
                                ? "HELD"
                                : "RELEASED"
                )
        );

        delivery.getChildren().add(
                deliveryRow
        );

        // -----------------------------------------------------
        // DELIVERY MESSAGE
        // -----------------------------------------------------

        String deliveryMessage;

        String deliveryColor;

        if (order.problemReported) {

            deliveryMessage =
                    "⚠ Problem reported. Payment remains HELD.";

            deliveryColor =
                    "#FF6B6B";

        } else if (order.deliveryConfirmed) {

            deliveryMessage =
                    "✓ Delivery verified. Payment released to brand.";

            deliveryColor =
                    GREEN_BRIGHT;

        } else if (order.sellerMarkedDelivered) {

            deliveryMessage =
                    "📦 Delivered. Please confirm that you received the product.";

            deliveryColor =
                    ORANGE_LIGHT;

        } else if (order.delayed) {

            deliveryMessage =
                    "⚠ Delivery is delayed. Seller has not confirmed delivery yet.";

            deliveryColor =
                    "#FF6B6B";

        } else {

            deliveryMessage =
                    "Expected delivery: "
                            + order.deliveryDate.format(
                                    DATE_FORMAT
                            );

            deliveryColor =
                    TEXT;
        }

        delivery.getChildren().add(
                TravelerDashboard.label(
                        deliveryMessage,
                        12,
                        deliveryColor,
                        true
                )
        );

        if (order.deliveredDate != null) {

            delivery.getChildren().add(
                    TravelerDashboard.label(
                            "Delivered On: "
                                    + order.deliveredDate.format(
                                            DATE_FORMAT
                                    ),
                            11,
                            TEXT,
                            false
                    )
            );
        }

        if (
                order.sellerMarkedDelivered
                &&
                !order.deliveryConfirmed
                &&
                !order.problemReported
        ) {

            delivery.getChildren().add(
                    TravelerDashboard.label(
                            "Auto verification date: "
                                    + order.autoConfirmDate.format(
                                            DATE_FORMAT
                                    ),
                            11,
                            MUTED,
                            false
                    )
            );
        }

        // -----------------------------------------------------
        // ACTIONS
        // -----------------------------------------------------

        HBox actions =
                new HBox(10);

        Button track =
                TravelerDashboard.primaryButton(
                        "Track Order"
                );

        track.setOnAction(
                e -> showOrderDetails(order)
        );

        Button verify =
                TravelerDashboard.outlineButton(
                        order.deliveryConfirmed
                                ? "✓ Delivery Verified"
                                : "Delivery Verification"
                );

        verify.setDisable(
                !order.sellerMarkedDelivered
                ||
                order.deliveryConfirmed
                ||
                order.problemReported
        );

        verify.setOnAction(
                e -> showDeliveryVerification(order)
        );

        Button problem =
                TravelerDashboard.outlineButton(
                        "Report Problem"
                );

        problem.setDisable(
                !order.sellerMarkedDelivered
                ||
                order.deliveryConfirmed
                ||
                order.problemReported
        );

        problem.setOnAction(
                e -> reportDeliveryProblem(order)
        );

        Button history =
                TravelerDashboard.outlineButton(
                        "History"
                );

        history.setOnAction(
                e -> showOrderHistory(order)
        );

        actions.getChildren().addAll(
                track,
                verify,
                problem,
                history
        );

        if (order.delayed) {

            Button refresh =
                    TravelerDashboard.outlineButton(
                            "Refresh Status"
                    );

            refresh.setOnAction(
                    e -> {

                        updateAutomaticStatus(order);

                        showOrders();
                    }
            );

            actions.getChildren().add(refresh);
        }

        card.getChildren().addAll(
                header,
                delivery,
                actions
        );

        return card;
    }

    // =========================================================
    // ORDER DETAILS / TRACKING
    // =========================================================

    private void showOrderDetails(
            Order order
    ) {

        updateAutomaticStatus(order);

        VBox page =
                new VBox(18);

        page.getChildren().addAll(

                TravelerDashboard.label(
                        "Order Tracking",
                        25,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        order.orderId,
                        13,
                        MUTED,
                        false
                )
        );

        VBox tracking =
                new VBox(10);

        tracking.setPadding(
                new Insets(22)
        );

        tracking.setStyle(
                TravelerDashboard.cardStyle()
        );

        String[] statuses = {

                "Confirmed",

                "Processing",

                "Shipped",

                "Out for Delivery",

                "Delivered",

                "Delivery Verified"
        };

        for (String status : statuses) {

            tracking.getChildren().add(
                    trackingRow(
                            status,
                            isStatusReached(
                                    order,
                                    status
                            )
                    )
            );
        }

        if (order.delayed) {

            tracking.getChildren().add(
                    TravelerDashboard.label(
                            "⚠ Delivery date has passed, but seller has not marked the order as delivered.",
                            12,
                            "#FF6B6B",
                            true
                    )
            );
        }

        if (order.problemReported) {

            tracking.getChildren().add(
                    TravelerDashboard.label(
                            "⚠ Delivery Problem: "
                                    + order.problemReason,
                            12,
                            "#FF6B6B",
                            true
                    )
            );
        }

        VBox deliveryBox =
                new VBox(9);

        deliveryBox.setPadding(
                new Insets(20)
        );

        deliveryBox.setStyle(
                TravelerDashboard.cardStyle()
        );

        deliveryBox.getChildren().addAll(

                TravelerDashboard.label(
                        "Delivery Information",
                        18,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        "Seller: "
                                + order.sellerName,
                        13,
                        TEXT,
                        false
                ),

                TravelerDashboard.label(
                        "Expected Delivery: "
                                + order.deliveryDate.format(
                                        DATE_FORMAT
                                ),
                        13,
                        TEXT,
                        false
                ),

                TravelerDashboard.label(
                        order.deliveredDate == null
                                ? "Delivered: Not yet delivered"
                                : "Delivered: "
                                        + order.deliveredDate.format(
                                                DATE_FORMAT
                                        ),
                        13,
                        TEXT,
                        false
                ),

                TravelerDashboard.label(
                        order.deliveryConfirmed
                                ? "✓ Delivery confirmed by traveler"
                                : order.sellerMarkedDelivered
                                        ? "Waiting for traveler verification"
                                        : "Waiting for seller delivery confirmation",
                        13,
                        order.deliveryConfirmed
                                ? GREEN_BRIGHT
                                : ORANGE_LIGHT,
                        true
                ),

                TravelerDashboard.label(
                        "Payment: "
                                + (
                                order.paymentHeld
                                        ? "HELD"
                                        : "RELEASED"
                        ),
                        13,
                        order.paymentHeld
                                ? ORANGE_LIGHT
                                : GREEN_BRIGHT,
                        true
                )
        );

        if (
                order.sellerMarkedDelivered
                &&
                !order.deliveryConfirmed
                &&
                !order.problemReported
        ) {

            deliveryBox.getChildren().add(
                    TravelerDashboard.label(
                            "Auto Verification: "
                                    + order.autoConfirmDate.format(
                                            DATE_FORMAT
                                    ),
                            12,
                            MUTED,
                            false
                    )
            );
        }

        HBox actions =
                new HBox(10);

        if (
                order.sellerMarkedDelivered
                &&
                !order.deliveryConfirmed
                &&
                !order.problemReported
        ) {

            Button verify =
                    TravelerDashboard.primaryButton(
                            "Confirm Delivery"
                    );

            verify.setOnAction(
                    e -> showDeliveryVerification(order)
            );

            Button problem =
                    TravelerDashboard.outlineButton(
                            "Report Problem"
                    );

            problem.setOnAction(
                    e -> reportDeliveryProblem(order)
            );

            actions.getChildren().addAll(
                    verify,
                    problem
            );
        }

        Button back =
                TravelerDashboard.outlineButton(
                        "← My Orders"
                );

        back.setOnAction(
                e -> showOrders()
        );

        actions.getChildren().add(back);

        page.getChildren().addAll(
                tracking,
                deliveryBox,
                actions
        );

        setScrollContent(page);
    }

    // =========================================================
    // TRACKING ROW
    // =========================================================

    private HBox trackingRow(
            String status,
            boolean active
    ) {

        HBox row =
                new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        Circle dot =
                new Circle(
                        7,
                        Color.web(
                                active
                                        ? GREEN_BRIGHT
                                        : BORDER
                        )
                );

        Label text =
                TravelerDashboard.label(
                        active
                                ? "✓  " + status
                                : "○  " + status,
                        13,
                        active
                                ? GREEN_BRIGHT
                                : MUTED,
                        active
                );

        row.getChildren().addAll(
                dot,
                text
        );

        return row;
    }

    // =========================================================
    // DELIVERY VERIFICATION
    // =========================================================

    private void showDeliveryVerification(
            Order order
    ) {

        updateAutomaticStatus(order);

        if (!order.sellerMarkedDelivered) {

            showInfo(
                    "Delivery Not Completed",
                    "Seller/Brand has not marked this order as delivered yet."
            );

            return;
        }

        if (order.deliveryConfirmed) {

            showInfo(
                    "Already Verified",
                    "This delivery has already been verified."
            );

            return;
        }

        if (order.problemReported) {

            showInfo(
                    "Delivery Under Dispute",
                    "You have already reported a problem for this order."
            );

            return;
        }

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Delivery Verification"
        );

        alert.setHeaderText(
                "Did you receive your order?"
        );

        alert.setContentText(

                "Order: "
                        + order.orderId

                        + "\n\nProduct: "
                        + order.productsText()

                        + "\nAmount: "
                        + money(order.amount)

                        + "\nDelivered On: "
                        + (
                        order.deliveredDate == null
                                ? "-"
                                : order.deliveredDate.format(
                                        DATE_FORMAT
                                )
                )

                        + "\n\nConfirm only if the product was actually received."
        );

        ButtonType yes =
                new ButtonType(
                        "Yes, Received"
                );

        ButtonType no =
                new ButtonType(
                        "Report Problem"
                );

        alert.getButtonTypes().setAll(
                yes,
                no,
                ButtonType.CANCEL
        );

        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (result == yes) {

                                confirmDelivery(order);

                            } else if (result == no) {

                                reportDeliveryProblem(order);
                            }
                        }
                );
    }

    // =========================================================
    // CONFIRM DELIVERY
    // =========================================================

    private void confirmDelivery(
            Order order
    ) {

        order.deliveryConfirmed =
                true;

        order.problemReported =
                false;

        order.paymentHeld =
                false;

        order.delayed =
                false;

        order.status =
                "Delivery Verified";

        showInfo(
                "Delivery Confirmed",
                "Delivery confirmed successfully.\n\n"
                        + "Payment has been RELEASED to the brand."
        );

        showOrders();
    }

    // =========================================================
    // REPORT PROBLEM
    // =========================================================

    private void reportDeliveryProblem(
            Order order
    ) {

        if (!order.sellerMarkedDelivered) {

            showInfo(
                    "Cannot Report Delivery Problem",
                    "Seller has not marked this order as delivered yet."
            );

            return;
        }

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Report Delivery Problem"
        );

        VBox root =
                new VBox(12);

        root.setPadding(
                new Insets(20)
        );

        Label title =
                TravelerDashboard.label(
                        "What went wrong?",
                        18,
                        WHITE,
                        true
                );

        ComboBox<String> reason =
                new ComboBox<>();

        reason.getItems().addAll(
                "Product not received",
                "Wrong product",
                "Damaged product",
                "Missing item",
                "Product quality issue",
                "Other"
        );

        reason.setValue(
                "Product not received"
        );

        reason.setPrefHeight(42);

        reason.setMaxWidth(
                Double.MAX_VALUE
        );

        TextArea notes =
                new TextArea();

        notes.setPromptText(
                "Additional details..."
        );

        notes.setPrefRowCount(4);

        notes.setStyle(
                inputStyle()
        );

        root.getChildren().addAll(
                title,
                reason,
                notes
        );

        dialog.getDialogPane()
                .setContent(root);

        ButtonType submit =
                new ButtonType(
                        "Submit Problem"
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        submit,
                        ButtonType.CANCEL
                );

        dialog.showAndWait()
                .ifPresent(
                        result -> {

                            if (result == submit) {

                                order.problemReported =
                                        true;

                                order.problemReason =
                                        reason.getValue();

                                order.problemNotes =
                                        notes.getText();

                                order.paymentHeld =
                                        true;

                                order.status =
                                        "Disputed";

                                showInfo(
                                        "Problem Reported",
                                        "Your delivery problem has been reported.\n\n"
                                                + "Reason: "
                                                + order.problemReason
                                                + "\n\n"
                                                + "Payment remains HELD until the dispute is reviewed."
                                );

                                showOrders();
                            }
                        }
                );
    }

    // =========================================================
    // ORDER HISTORY
    // =========================================================

    private void showOrderHistory(
            Order order
    ) {

        VBox page =
                new VBox(18);

        page.getChildren().addAll(

                TravelerDashboard.label(
                        "Order History",
                        24,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        order.orderId,
                        12,
                        MUTED,
                        false
                )
        );

        VBox history =
                new VBox(10);

        history.setPadding(
                new Insets(20)
        );

        history.setStyle(
                TravelerDashboard.cardStyle()
        );

        addHistory(
                history,
                "Order Placed",
                order.orderDate.format(
                        DATE_FORMAT
                ),
                true
        );

        addHistory(
                history,
                "Payment",
                "Payment Held",
                true
        );

        addHistory(
                history,
                "Processing",
                "Brand processing order",
                isStatusReached(
                        order,
                        "Processing"
                )
        );

        addHistory(
                history,
                "Shipped",
                "Shipment dispatched",
                isStatusReached(
                        order,
                        "Shipped"
                )
        );

        addHistory(
                history,
                "Out for Delivery",
                "Courier is delivering",
                isStatusReached(
                        order,
                        "Out for Delivery"
                )
        );

        addHistory(
                history,
                "Expected Delivery",
                order.deliveryDate.format(
                        DATE_FORMAT
                ),
                LocalDate.now()
                        .isAfter(
                                order.deliveryDate.minusDays(1)
                        )
        );

        addHistory(
                history,
                "Delivered",
                order.deliveredDate == null
                        ? "Waiting for seller"
                        : order.deliveredDate.format(
                                DATE_FORMAT
                        ),
                order.sellerMarkedDelivered
        );

        addHistory(
                history,
                "Delivery Verification",
                order.deliveryConfirmed
                        ? "Confirmed by traveler"
                        : order.problemReported
                                ? "Problem reported"
                                : order.sellerMarkedDelivered
                                        ? "Waiting for traveler"
                                        : "Waiting for seller delivery",
                order.deliveryConfirmed
                        || order.problemReported
        );

        if (order.delayed) {

            addHistory(
                    history,
                    "Delayed",
                    "Expected delivery date passed",
                    true
            );
        }

        addHistory(
                history,
                "Payment Release",
                order.paymentHeld
                        ? "Payment Held"
                        : "Payment Released",
                !order.paymentHeld
        );

        if (order.problemReported) {

            addHistory(
                    history,
                    "Dispute",
                    order.problemReason,
                    true
            );
        }

        if (
                order.problemReported
                &&
                order.problemNotes != null
                &&
                !order.problemNotes.isBlank()
        ) {

            addHistory(
                    history,
                    "Problem Notes",
                    order.problemNotes,
                    true
            );
        }

        Button back =
                TravelerDashboard.outlineButton(
                        "← My Orders"
                );

        back.setOnAction(
                e -> showOrders()
        );

        page.getChildren().addAll(
                history,
                back
        );

        setScrollContent(page);
    }

    // =========================================================
    // HISTORY ROW
    // =========================================================

    private void addHistory(
            VBox parent,
            String title,
            String detail,
            boolean completed
    ) {

        HBox row =
                new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        Circle dot =
                new Circle(
                        6,
                        Color.web(
                                completed
                                        ? GREEN_BRIGHT
                                        : BORDER
                        )
                );

        VBox text =
                new VBox(3);

        text.getChildren().addAll(

                TravelerDashboard.label(
                        title,
                        13,
                        completed
                                ? WHITE
                                : MUTED,
                        true
                ),

                TravelerDashboard.label(
                        detail,
                        11,
                        MUTED,
                        false
                )
        );

        row.getChildren().addAll(
                dot,
                text
        );

        parent.getChildren().add(row);
    }

    // =========================================================
    // AUTOMATIC STATUS
    // =========================================================

    private void updateAutomaticStatus(
            Order order
    ) {

        // -----------------------------------------------------
        // VERIFIED
        // -----------------------------------------------------

        if (order.deliveryConfirmed) {

            order.status =
                    "Delivery Verified";

            order.paymentHeld =
                    false;

            order.delayed =
                    false;

            return;
        }

        // -----------------------------------------------------
        // DISPUTED
        // -----------------------------------------------------

        if (order.problemReported) {

            order.status =
                    "Disputed";

            order.paymentHeld =
                    true;

            return;
        }

        // -----------------------------------------------------
        // DELIVERED BY SELLER
        // -----------------------------------------------------

        if (order.sellerMarkedDelivered) {

            if (order.deliveredDate == null) {

                order.deliveredDate =
                        LocalDate.now();
            }

            order.status =
                    "Delivered";

            order.delayed =
                    false;

            if (
                    order.autoConfirmDate != null
                    &&
                    !LocalDate.now().isBefore(
                            order.autoConfirmDate
                    )
            ) {

                order.deliveryConfirmed =
                        true;

                order.paymentHeld =
                        false;

                order.status =
                        "Delivery Verified";

                return;
            }

            order.paymentHeld =
                    true;

            return;
        }

        // -----------------------------------------------------
        // DELAYED
        // -----------------------------------------------------

        if (
                LocalDate.now()
                        .isAfter(
                                order.deliveryDate
                        )
        ) {

            order.delayed =
                    true;

            order.status =
                    "Delayed";

            order.paymentHeld =
                    true;

            return;
        }

        // -----------------------------------------------------
        // NORMAL
        // -----------------------------------------------------

        order.delayed =
                false;
    }

    // =========================================================
    // SELLER STATUS UPDATE
    // =========================================================

    public void markSellerStatus(
            String orderId,
            String newStatus
    ) {

        Order order =
                findOrder(orderId);

        if (order == null) {
            return;
        }

        if (newStatus == null) {
            return;
        }

        order.status =
                newStatus;

        if (
                newStatus.equals(
                        "Delivered"
                )
        ) {

            order.sellerMarkedDelivered =
                    true;

            order.deliveredDate =
                    LocalDate.now();

            order.autoConfirmDate =
                    LocalDate.now().plusDays(2);

            order.deliveryConfirmed =
                    false;

            order.problemReported =
                    false;

            order.paymentHeld =
                    true;

            order.delayed =
                    false;

            return;
        }

        order.sellerMarkedDelivered =
                false;

        order.deliveryConfirmed =
                false;

        order.paymentHeld =
                true;

        order.delayed =
                false;
    }

    // =========================================================
    // SELLER DELIVERY DATE UPDATE
    // =========================================================

    public void updateSellerDeliveryDate(
            String orderId,
            LocalDate newDeliveryDate
    ) {

        Order order =
                findOrder(orderId);

        if (order == null) {
            return;
        }

        if (newDeliveryDate == null) {
            return;
        }

        if (order.deliveryConfirmed) {
            return;
        }

        order.deliveryDate =
                newDeliveryDate;

        if (!order.sellerMarkedDelivered) {

            order.autoConfirmDate =
                    newDeliveryDate.plusDays(2);
        }

        updateAutomaticStatus(order);
    }

    // =========================================================
    // FIND ORDER
    // =========================================================

    private Order findOrder(
            String orderId
    ) {

        if (orderId == null) {
            return null;
        }

        for (Order order : orders) {

            if (
                    order.orderId.equals(
                            orderId
                    )
            ) {

                return order;
            }
        }

        return null;
    }

    // =========================================================
    // STATUS REACHED
    // =========================================================

    private boolean isStatusReached(
            Order order,
            String status
    ) {

        if (
                order.status.equals(
                        "Disputed"
                )
        ) {

            return status.equals("Confirmed")
                    ||
                    status.equals("Processing")
                    ||
                    status.equals("Shipped")
                    ||
                    status.equals("Out for Delivery")
                    ||
                    status.equals("Delivered");
        }

        if (
                order.status.equals(
                        "Delayed"
                )
        ) {

            return status.equals("Confirmed")
                    ||
                    status.equals("Processing")
                    ||
                    status.equals("Shipped")
                    ||
                    status.equals("Out for Delivery");
        }

        String[] sequence = {

                "Confirmed",

                "Processing",

                "Shipped",

                "Out for Delivery",

                "Delivered",

                "Delivery Verified"
        };

        int currentIndex =
                indexOf(
                        sequence,
                        order.status
                );

        int statusIndex =
                indexOf(
                        sequence,
                        status
                );

        if (currentIndex < 0) {
            return false;
        }

        if (statusIndex < 0) {
            return false;
        }

        return statusIndex <= currentIndex;
    }

    // =========================================================
    // INDEX
    // =========================================================

    private int indexOf(
            String[] array,
            String value
    ) {

        for (
                int i = 0;
                i < array.length;
                i++
        ) {

            if (
                    array[i].equals(
                            value
                    )
            ) {

                return i;
            }
        }

        return -1;
    }

    // =========================================================
    // STATUS LABEL
    // =========================================================

    private Label statusLabel(
            String status
    ) {

        String color =
                GREEN_BRIGHT;

        if (
                status.equals(
                        "Out for Delivery"
                )
        ) {

            color =
                    ORANGE_LIGHT;
        }

        if (
                status.equals(
                        "Processing"
                )
        ) {

            color =
                    ORANGE_LIGHT;
        }

        if (
                status.equals(
                        "Delayed"
                )
        ) {

            color =
                    "#FF6B6B";
        }

        if (
                status.equals(
                        "Disputed"
                )
        ) {

            color =
                    "#FF6B6B";
        }

        if (
                status.equals(
                        "Delivered"
                )
        ) {

            color =
                    ORANGE_LIGHT;
        }

        if (
                status.equals(
                        "Delivery Verified"
                )
        ) {

            color =
                    GREEN_BRIGHT;
        }

        return TravelerDashboard.label(
                "● " + status,
                11,
                color,
                true
        );
    }

    // =========================================================
    // ORDER INFO BLOCK
    // =========================================================

    private VBox orderInfoBlock(
            String title,
            String value
    ) {

        VBox box =
                new VBox(3);

        box.getChildren().addAll(

                TravelerDashboard.label(
                        title,
                        10,
                        MUTED,
                        false
                ),

                TravelerDashboard.label(
                        value,
                        13,
                        WHITE,
                        true
                )
        );

        return box;
    }

    // =========================================================
    // EMPTY BOX
    // =========================================================

    private VBox emptyBox(
            String title,
            String message
    ) {

        VBox box =
                new VBox(10);

        box.setAlignment(
                Pos.CENTER
        );

        box.setPadding(
                new Insets(40)
        );

        box.setStyle(
                TravelerDashboard.cardStyle()
        );

        box.getChildren().addAll(

                TravelerDashboard.label(
                        "📦",
                        38,
                        GREEN_BRIGHT,
                        true
                ),

                TravelerDashboard.label(
                        title,
                        20,
                        WHITE,
                        true
                ),

                TravelerDashboard.label(
                        message,
                        13,
                        MUTED,
                        false
                )
        );

        return box;
    }

    // =========================================================
    // SET SCROLL CONTENT
    // =========================================================

    private void setScrollContent(
            VBox content
    ) {

        ScrollPane scroll =
                new ScrollPane(content);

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
    // CART COUNT
    // =========================================================

    private void updateCartCount() {

        int count = 0;

        for (CartItem item : cartItems) {

            count += item.quantity;
        }

        if (cartCountLabel != null) {

            cartCountLabel.setText(
                    count + " items"
            );
        }
    }

    // =========================================================
    // CART TOTAL
    // =========================================================

    private double getCartTotal() {

        double total = 0;

        for (CartItem item : cartItems) {

            total += item.total();
        }

        return total;
    }

    // =========================================================
    // MONEY
    // =========================================================

    private String money(
            double value
    ) {

        return String.format(
                "₹%,.0f",
                value
        );
    }

    // =========================================================
    // INPUT
    // =========================================================

    private TextField input(
            String prompt
    ) {

        TextField field =
                new TextField();

        field.setPromptText(
                prompt
        );

        field.setPrefHeight(44);

        field.setStyle(
                inputStyle()
        );

        return field;
    }

    // =========================================================
    // INPUT STYLE
    // =========================================================

    private String inputStyle() {

        return
                "-fx-background-color:"
                        + CARD
                        + ";" +
                "-fx-border-color:"
                        + BORDER
                        + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-text-fill:"
                        + WHITE
                        + ";" +
                "-fx-prompt-text-fill:"
                        + MUTED
                        + ";" +
                "-fx-padding:10 13;";
    }

    // =========================================================
    // FIELD LABEL
    // =========================================================

    private Label fieldLabel(
            String text
    ) {

        return TravelerDashboard.label(
                text,
                11,
                MUTED,
                true
        );
    }

    // =========================================================
    // INFO
    // =========================================================

    private void showInfo(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }
}