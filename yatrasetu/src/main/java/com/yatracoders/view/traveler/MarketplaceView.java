package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.BrandProductController;
import com.yatracoders.controller.MarketplaceOrderController;
import com.yatracoders.controller.PaymentQRController;
import com.yatracoders.model.BrandProduct;
import com.yatracoders.model.MarketplaceOrder;
import com.yatracoders.model.PaymentType;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.animation.ScaleTransition;
import javafx.util.Duration;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class MarketplaceView {
        //     public static final String BG = "#050B09";

        private static final String BG = "#071B14";
        private static final String CARD = TravelerDashboard.CARD;
        private static final String CARD_2 = TravelerDashboard.CARD_2;
        private static final String BORDER = TravelerDashboard.BORDER;
        private static final String GREEN = TravelerDashboard.GREEN;
        private static final String GREEN_BRIGHT = TravelerDashboard.GREEN_BRIGHT;
        private static final String ORANGE = TravelerDashboard.ORANGE;
        private static final String WHITE = TravelerDashboard.WHITE;
        private static final String TEXT = TravelerDashboard.TEXT;
        private static final String MUTED = TravelerDashboard.MUTED;

        private final BrandProductController productController = new BrandProductController();
        private final MarketplaceOrderController orderController = new MarketplaceOrderController();

        private final List<BrandProduct> products = new ArrayList<>();
        private final List<CartItem> cart = new ArrayList<>();

        private Scene scene;
        private BorderPane root;
        private Label cartCount;
        private TextField searchField;
        private ComboBox<String> categoryFilter;
        private FlowPane productGrid;

        private static class CartItem {
                private BrandProduct product;
                private int quantity;

                private CartItem(BrandProduct product, int quantity) {
                        this.product = product;
                        this.quantity = quantity;
                }

                private double total() {
                        return product == null ? 0 : product.getFinalPrice() * quantity;
                }
        }

        public Scene getMarketplaceViewScene(Runnable callback) {
                Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
                holder.setNavigator(this::navigate);

                loadProducts();

                root = new BorderPane();
                root.setStyle("-fx-background-color:#071B14;");
                root.setLeft(new Sidebar().createSidebar(holder, "Traveler", "Marketplace"));
                root.setTop(new TopBar().createTopBar(holder, "Marketplace",
                                "Discover products from YatraSetu brands"));

                scene = new Scene(root, HomeStage.homeStage.getWidth(),
                                HomeStage.homeStage.getHeight());
                // loadProducts();
                showMarketplace();
                return scene;
        }

        private void loadProducts() {
                products.clear();
                try {
                        List<BrandProduct> list = productController.getPublishedProducts();
                        if (list != null) {
                                for (BrandProduct p : list) {
                                        if (p != null && p.getStock() > 0)
                                                products.add(p);
                                }
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        private void showMarketplace() {
                BorderPane shell = new BorderPane();
                shell.setStyle("-fx-background-color:" + BG + ";");

                VBox page = new VBox(28);
                page.setPadding(new Insets(34, 54, 70, 54));
                page.setStyle("-fx-background-color:" + BG + ";");

                HBox heading = new HBox(16);
                heading.setAlignment(Pos.CENTER_LEFT);
                VBox title = new VBox(5,
                                TravelerDashboard.label("Adventure Gear Marketplace", 30, WHITE, true),
                                TravelerDashboard.label("Equipping your Sahyadri expeditions with precision.", 14,
                                                MUTED, false));
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);
                cartCount = TravelerDashboard.label("0 items", 13, GREEN_BRIGHT, true);
                Button orders = glassButton("▣  My Orders");
                orders.setOnAction(e -> showOrders());
                Button cartButton = orangeButton("🛒  Cart");
                cartButton.setOnAction(e -> showCart());
                heading.getChildren().addAll(title, spacer, cartCount, orders, cartButton);

                VBox content = new VBox(30);
                content.getChildren().addAll(heroBanner(),
                                sectionHeading("Essential Gear", "Top-rated equipment for your next ascent."));
                HBox filters = new HBox(12);
                filters.setAlignment(Pos.CENTER_LEFT);
                searchField = new TextField();
                searchField.setPromptText("Search products, categories or brands...");
                searchField.setPrefWidth(420);
                searchField.setPrefHeight(42);
                searchField.setStyle(inputStyle());
                categoryFilter = new ComboBox<>();
                categoryFilter.setPrefWidth(220);
                categoryFilter.setPrefHeight(42);
                categoryFilter.setPromptText("All categories");
                categoryFilter.getItems().add("All categories");
                for (BrandProduct p : products) {
                        if (p != null && p.getCategory() != null && !p.getCategory().isBlank()
                                        && !categoryFilter.getItems().contains(p.getCategory()))
                                categoryFilter.getItems().add(p.getCategory());
                }
                categoryFilter.setValue("All categories");
                searchField.textProperty().addListener((obs, oldValue, newValue) -> refreshProductGrid());
                categoryFilter.valueProperty().addListener((obs, oldValue, newValue) -> refreshProductGrid());
                filters.getChildren().addAll(searchField, categoryFilter);
                content.getChildren().add(filters);
                productGrid = new FlowPane(18, 18);
                productGrid.setPrefWrapLength(1120);
                productGrid.setId("productGrid");
                content.getChildren().add(productGrid);
                // content.getChildren().addAll(sectionHeading("Expert Curated Bundles",
                // "Complete kits optimized for specific Sahyadri terrains."), bundleRow());

                page.getChildren().addAll(heading, content);
                setContent(page);
                refreshProductGrid();
        }

        private VBox heroBanner() {
                VBox hero = new VBox();
                hero.setPrefHeight(300);
                hero.setMaxWidth(Double.MAX_VALUE);
                StackPane banner = new StackPane();
                banner.setPrefHeight(300);
                banner.setStyle("-fx-background-color:" + CARD + ";-fx-background-radius:28;-fx-border-color:" + BORDER
                                + ";-fx-border-radius:28;");

                ImageView background = imageView("assets\\images\\winter.png", 1200, 300);
                background.setPreserveRatio(false);
                background.setOpacity(.55);
                // StackPane.setAlignment(background, Pos.CENTER);

                // // Match image corner radius with banner corner radius
                Rectangle imageClip = new Rectangle(1200, 300);
                imageClip.setArcWidth(56);
                imageClip.setArcHeight(56);

                background.setClip(imageClip);

                StackPane.setAlignment(background, Pos.CENTER);
                banner.getChildren().add(background);

                VBox copy = new VBox(12);
                copy.setPadding(new Insets(34, 42, 34, 42));
                copy.setMaxWidth(700);
                copy.setAlignment(Pos.CENTER_LEFT);
                Label badge = TravelerDashboard.label("FEATURED COLLECTION", 11, ORANGE, true);
                badge.setStyle("-fx-background-color:rgba(244,122,32,.18);-fx-border-color:rgba(244,122,32,.55);-fx-border-radius:6;-fx-background-radius:6;-fx-padding:7 12;");
                copy.getChildren().addAll(badge,
                                TravelerDashboard.label("Sahyadri Winter Collection", 38, WHITE, true),
                                TravelerDashboard.label(
                                                "Equip yourself for mist-covered peaks. Thermal layers, high-traction boots, and weather-resistant gear curated for the Western Ghats.",
                                                15, TEXT, false));
                Button explore = orangeButton("Explore Collection");
                copy.getChildren().add(explore);
                StackPane.setAlignment(copy, Pos.CENTER_LEFT);
                banner.getChildren().add(copy);
                addHoverEffect(banner);
                hero.getChildren().add(banner);
                return hero;
        }

        private VBox sectionHeading(String heading, String subtitle) {
                VBox box = new VBox(4);
                HBox row = new HBox();
                row.setAlignment(Pos.CENTER_LEFT);
                row.getChildren().add(TravelerDashboard.label(heading, 25, WHITE, true));
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);
                row.getChildren().add(spacer);
                row.getChildren().add(TravelerDashboard.label("View All  →", 13, GREEN_BRIGHT, true));
                box.getChildren().addAll(row, TravelerDashboard.label(subtitle, 13, MUTED, false));
                return box;
        }

        // private HBox bundleRow() {
        // HBox row = new HBox(18);
        // row.setFillHeight(true);
        // row.getChildren().add(bundleCard("Rajmachi Night Trek Kit", "Includes
        // headlamp, reflective windcheater and 2L hydration bladder.", "₹3,570", "Save
        // 15%", ORANGE));
        // row.getChildren().add(bundleCard("Harishchandragad Camp Kit", "2-person tent,
        // -5°C sleeping bag and portable stove.", "₹1,499", "Rent & Save",
        // GREEN_BRIGHT));
        // return row;
        // }

        // private VBox bundleCard(String title, String description, String price,
        // String badgeText, String accent) {
        // VBox card = new VBox(14);
        // card.setPadding(new Insets(18));
        // card.setPrefWidth(500);
        // HBox.setHgrow(card, Priority.ALWAYS);
        // card.setStyle(glassStyle(18));

        // HBox content = new HBox(16);
        // content.setAlignment(Pos.CENTER_LEFT);

        // StackPane imageBox = new StackPane();
        // imageBox.setPrefSize(170, 150);
        // imageBox.setMinSize(170, 150);
        // imageBox.setStyle("-fx-background-color:" + CARD_2 +
        // ";-fx-background-radius:14;-fx-border-color:" + BORDER +
        // ";-fx-border-radius:14;");
        // String imageUrl = title.toLowerCase().contains("rajmachi")
        // ?
        // "https://lh3.googleusercontent.com/aida-public/AB6AXuBQz-5YMnDnUn8Fq1TOUxf6n9zLpmgel88ZniV_sGrUFMxOjULy05-MOJ9_nl7HsSuaonY-QMqZ_gG0whQ3E2ccGIs1qb65DO-0sf4V6-mOVrFge3z7OQNXJCNcv3hNBsp2hZox9QJcXdQkL83i3nV9MfJnQUMU12KUmUTmVfjk0Qng4EVJTp83fHE2fV_XW-EeZ3a3m7szD8liehPikJcwR7rIECGYcAdWIXdki_Z7u-L6ovbrdnq4"
        // :
        // "https://lh3.googleusercontent.com/aida-public/AB6AXuCAXTO2ZMUMmjNFtewD8OGnaEt4faTFYz63YF8bE4NoIoLe7ktpVlYxRL7r5vEkJom5zUrtopmtJEzt7vTvU25IeVM9AF3dMV3gMB5jibNo4Nl2CPSPvmSIyfW9kYsboGLqfjoxDj-Zq-w8zNCCEOXByA6yLPh491evwELdElRM31HuPMAJkeNZZQnqJPCcpijeg4Aou-6z5lfmHegMa4os-KDGR-E1rD4Ag1hovGCoZgCY-VtbnOIa";
        // ImageView bundleImage = imageView(imageUrl, 155, 135);
        // bundleImage.setOpacity(.86);
        // imageBox.getChildren().add(bundleImage);

        // VBox details = new VBox(10);
        // HBox.setHgrow(details, Priority.ALWAYS);
        // Label badge = TravelerDashboard.label(badgeText, 10, accent, true);
        // badge.setStyle("-fx-background-color:" + CARD_2 +
        // ";-fx-background-radius:6;-fx-padding:6 9;");
        // details.getChildren().addAll(badge,
        // TravelerDashboard.label(title, 20, WHITE, true),
        // TravelerDashboard.label(description, 13, MUTED, false));

        // HBox bottom = new HBox();
        // bottom.setAlignment(Pos.CENTER_LEFT);
        // bottom.getChildren().add(TravelerDashboard.label(price, 20, ORANGE, true));
        // Region spacer = new Region();
        // HBox.setHgrow(spacer, Priority.ALWAYS);
        // Button view = glassButton(title.toLowerCase().contains("camp") ? "Rent
        // Bundle" : "View Bundle");
        // bottom.getChildren().addAll(spacer, view);
        // details.getChildren().add(bottom);
        // content.getChildren().addAll(imageBox, details);
        // card.getChildren().add(content);
        // addHoverEffect(card);
        // return card;
        // }

        private void refreshProductGrid() {

                if (productGrid == null)
                        return;
                FlowPane grid = productGrid;
                grid.getChildren().clear();

                // Show every published product in the original controller order.
                String query = searchField == null ? "" : searchField.getText().trim().toLowerCase();
                String selectedCategory = categoryFilter == null ? "All categories" : categoryFilter.getValue();
                int visibleCount = 0;
                for (BrandProduct product : products) {
                        boolean matchesSearch = query.isEmpty()
                                        || safe(product.getProductName()).toLowerCase().contains(query)
                                        || safe(product.getCategory()).toLowerCase().contains(query)
                                        || safe(product.getBrandName()).toLowerCase().contains(query);
                        boolean matchesCategory = selectedCategory == null
                                        || selectedCategory.equals("All categories")
                                        || selectedCategory.equals(product.getCategory());
                        if (matchesSearch && matchesCategory) {
                                grid.getChildren().add(productCard(product));
                                visibleCount++;
                        }
                }

                if (visibleCount == 0) {
                        grid.getChildren()
                                        .add(emptyBox("No products available", "Published products will appear here."));
                }
        }

        private VBox productCard(BrandProduct product) {
                VBox card = new VBox(12);
                card.setPrefWidth(270);
                card.setMinHeight(365);
                card.setPadding(new Insets(12));
                card.setStyle(glassStyle(18) + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,.28), 18, .15, 0, 8);");
ImageView productImage = new ImageView(
        new Image(resolveImageUrl(product), true)
);

productImage.setFitWidth(220);
productImage.setFitHeight(200);
productImage.setPreserveRatio(true);
productImage.setSmooth(true);

StackPane imageBox = new StackPane();
imageBox.setPrefSize(220, 200);
imageBox.setMaxSize(220, 200);

imageBox.getChildren().add(productImage);

// Black shadow
DropShadow imageShadow = new DropShadow();
imageShadow.setRadius(12);
imageShadow.setSpread(0.08);
imageShadow.setOffsetX(0);
imageShadow.setOffsetY(4);

imageBox.setEffect(imageShadow);
                // Button favorite = new Button("♡");
                // favorite.setStyle("-fx-background-color:" + CARD + ";-fx-text-fill:" + WHITE
                //                 + ";-fx-font-size:20px;-fx-background-radius:30;");
                // StackPane.setAlignment(favorite, Pos.TOP_RIGHT);
                // imageBox.getChildren().add(favorite);

                Label brand = TravelerDashboard.label(safe(product.getBrandName(), "Brand").toUpperCase(), 10,
                                GREEN_BRIGHT, true);
                Label name = TravelerDashboard.label(safe(product.getProductName(), "Product"), 16, WHITE, true);
                Label category = TravelerDashboard.label(safe(product.getCategory(), "General"), 11, MUTED, false);
                Label price = TravelerDashboard.label(money(product.getFinalPrice()), 19, ORANGE, true);
                Label stock = TravelerDashboard.label(product.getStock() + " available", 11, TEXT, false);

                HBox actions = new HBox(8);
                Button add = orangeButton("Add to Cart");
                add.setOnAction(e -> addToCart(product, 1));
                Button details = glassButton("Details");
                details.setOnAction(e -> openProductDetails(product));
                HBox.setHgrow(add, Priority.ALWAYS);
                HBox.setHgrow(details, Priority.ALWAYS);
                actions.getChildren().addAll(add, details);
                card.getChildren().addAll(imageBox, brand, name, category, price, stock, actions);
                addProductCardHoverEffect(card);
                addHoverEffect(add);
                addHoverEffect(details);
                // addHoverEffect(favorite);
                return card;
        }

        private void openProductDetails(BrandProduct product) {
                TravelerProductDetailsView details = new TravelerProductDetailsView();
                HomeStage.homeStage.setScene(details.getTravelerProductDetailsScene(
                                product,
                                () -> HomeStage.homeStage.setScene(scene),
                                this::addToCart));
        }

        private void addToCart(BrandProduct product, int quantity) {
                if (product == null || quantity <= 0) {
                        return;
                }
                for (CartItem item : cart) {
                        if (item.product == null) {
                                continue;
                        }
                        if (safe(item.product.getProductId()).equals(safe(product.getProductId()))) {
                                int newQuantity = item.quantity + quantity;
                                BrandProduct latest = productController.getProductById(product.getProductId());
                                if (latest == null) {
                                        showInfo("Product Unavailable", "This product is no longer available.");
                                        return;
                                }
                                if (!latest.isPublished()) {
                                        showInfo("Product Unavailable", "This product is no longer published.");
                                        return;
                                }
                                if (newQuantity > latest.getStock()) {
                                        showInfo("Stock Limit",
                                                        "Only " + latest.getStock() + " item(s) are available.");
                                        return;
                                }
                                item.product = latest;
                                item.quantity = newQuantity;
                                updateCartCount();
                                showCart();
                                return;
                        }
                }
                BrandProduct latest = productController.getProductById(product.getProductId());
                if (latest == null) {
                        showInfo("Product Unavailable", "This product is no longer available.");
                        return;
                }
                if (!latest.isPublished() || latest.getStock() <= 0) {
                        showInfo("Product Unavailable", "This product is currently unavailable.");
                        return;
                }
                if (quantity > latest.getStock()) {
                        showInfo("Stock Limit", "Only " + latest.getStock() + " item(s) are available.");
                        return;
                }
                cart.add(new CartItem(latest, quantity));
                updateCartCount();
                showCart();
        }

        private void showCart() {
                VBox page = new VBox(16);
                page.setPadding(new Insets(24, 30, 40, 30));
                page.getChildren().addAll(TravelerDashboard.label("🛒 Your Cart", 25, WHITE, true), TravelerDashboard
                                .label("Review your selected products before checkout.", 13, MUTED, false));
                if (cart.isEmpty()) {
                        page.getChildren().add(emptyBox("Cart is empty", "Add products from Marketplace to continue."));
                        Button continueShopping = TravelerDashboard.primaryButton("← Continue Shopping");
                        continueShopping.setOnAction(e -> showMarketplace());
                        page.getChildren().add(continueShopping);
                        setContent(page);
                        updateCartCount();
                        return;
                }
                /* * Each cart item gets its own * quantity controls and Remove button. */ for (CartItem item : new ArrayList<>(
                                cart)) {
                        page.getChildren().add(cartCard(item));
                }
                VBox totalCard = new VBox(10);
                totalCard.setPadding(new Insets(18));
                totalCard.setStyle(TravelerDashboard.cardStyle());
                totalCard.getChildren().addAll(TravelerDashboard.label("TOTAL", 11, MUTED, true),
                                TravelerDashboard.label(money(getCartTotal()), 24, ORANGE, true));
                HBox actions = new HBox(10);
                actions.setAlignment(Pos.CENTER_RIGHT);
                Button continueShopping = TravelerDashboard.outlineButton("← Continue Shopping");
                continueShopping.setOnAction(e -> showMarketplace());
                Button checkout = TravelerDashboard.primaryButton("Proceed to Order →");
                checkout.setOnAction(e -> showCheckout());
                actions.getChildren().addAll(continueShopping, checkout);
                totalCard.getChildren().add(actions);
                page.getChildren().add(totalCard);
                setContent(page);
                updateCartCount();
        }

        private VBox cartCard(CartItem item) {
                VBox card = new VBox(10);
                card.setPadding(new Insets(15));
                card.setStyle(TravelerDashboard.cardStyle());
                HBox mainRow = new HBox(14);
                mainRow.setAlignment(Pos.CENTER_LEFT);
                /* * PRODUCT IMAGE */ ImageView image = imageView(resolveImageUrl(item.product), 90, 70);
                /* * PRODUCT DETAILS */ VBox info = new VBox(5);
                info.getChildren().addAll(
                                TravelerDashboard.label(safe(item.product.getProductName(), "Product"), 16, WHITE,
                                                true),
                                TravelerDashboard.label(safe(item.product.getBrandName(), "Brand"), 11, GREEN_BRIGHT,
                                                true),
                                TravelerDashboard.label("Unit Price: " + money(item.product.getFinalPrice()), 11, MUTED,
                                                false),
                                TravelerDashboard.label("Total: " + money(item.total()), 14, ORANGE, true));
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);
                /* * QUANTITY CONTROL */ HBox quantityBox = new HBox(6);
                quantityBox.setAlignment(Pos.CENTER);
                Button minus = TravelerDashboard.outlineButton("−");
                minus.setPrefWidth(36);
                minus.setOnAction(e -> {
                        if (item.quantity > 1) {
                                item.quantity--;
                                updateCartCount();
                                showCart();
                        } else {
                                removeFromCart(item.product);
                        }
                });
                Label quantity = TravelerDashboard.label(String.valueOf(item.quantity), 14, WHITE, true);
                quantity.setMinWidth(28);
                quantity.setAlignment(Pos.CENTER);
                Button plus = TravelerDashboard.outlineButton("+");
                plus.setPrefWidth(36);
                plus.setOnAction(e -> {
                        BrandProduct latest = productController.getProductById(item.product.getProductId());
                        if (latest == null) {
                                showInfo("Product Unavailable", "This product is no longer available.");
                                removeFromCart(item.product);
                                return;
                        }
                        if (!latest.isPublished()) {
                                showInfo("Product Unavailable", "This product is no longer published.");
                                removeFromCart(item.product);
                                return;
                        }
                        if (item.quantity >= latest.getStock()) {
                                showInfo("Stock Limit", "Only " + latest.getStock() + " item(s) are available.");
                                return;
                        }
                        item.product = latest;
                        item.quantity++;
                        updateCartCount();
                        showCart();
                });
                quantityBox.getChildren().addAll(minus, quantity, plus);
                /* * REMOVE BUTTON */ Button remove = TravelerDashboard.outlineButton("Remove");
                remove.setOnAction(e -> removeFromCart(item.product));
                VBox right = new VBox(8);
                right.setAlignment(Pos.CENTER);
                right.getChildren().addAll(quantityBox, remove);
                mainRow.getChildren().addAll(image, info, spacer, right);
                card.getChildren().add(mainRow);
                return card;
        }

        private void removeFromCart(BrandProduct product) {
                if (product == null) {
                        return;
                }
                cart.removeIf(item -> item != null && item.product != null
                                && safe(item.product.getProductId()).equals(safe(product.getProductId())));
                updateCartCount();
                showCart();
        }

        private void showCheckout() {
                if (cart.isEmpty()) {
                        showInfo("Cart Empty", "Please add a product first.");
                        return;
                }
                if (!validateCart())
                        return;

                BrandProduct first = cart.get(0).product;
                String brandUid = safe(first.getBrandUid());
                if (brandUid.isBlank()) {
                        showInfo("Invalid Product", "The selected product has no brand owner.");
                        return;
                }

                VBox page = new VBox(16);
                page.setPadding(new Insets(24, 30, 40, 30));
                page.getChildren().addAll(
                                TravelerDashboard.label("Checkout", 25, WHITE, true),
                                TravelerDashboard.label("Enter delivery details and continue to payment.", 13, MUTED,
                                                false));

                VBox form = new VBox(10);
                form.setPadding(new Insets(18));
                form.setStyle(TravelerDashboard.cardStyle());
                TextField name = input("Full Name");
                TextField email = input("Email");
                TextField phone = input("Mobile Number");
                TextField address = input("Delivery Address");
                TextField city = input("City");
                TextField pincode = input("PIN Code");

                form.getChildren().addAll(
                                field("Full Name", name), name,
                                field("Email", email), email,
                                field("Mobile", phone), phone,
                                field("Address", address), address,
                                field("City", city), city,
                                field("PIN Code", pincode), pincode,
                                TravelerDashboard.label("Amount Payable: " + money(getCartTotal()), 19, ORANGE, true));

                Button pay = TravelerDashboard.primaryButton("Continue to Secure Payment →");
                pay.setOnAction(e -> {
                        if (Login.getCurrentUser() == null) {
                                showInfo("Login Required", "Please login as a traveler.");
                                return;
                        }
                        if (name.getText().isBlank() || email.getText().isBlank() || phone.getText().isBlank()
                                        || address.getText().isBlank() || city.getText().isBlank()
                                        || pincode.getText().isBlank()) {
                                showInfo("Missing Details", "Please fill all delivery details.");
                                return;
                        }

                        String orderId = "YC-ORD-" + System.currentTimeMillis();
                        final PaymentQRController[] paymentHolder = new PaymentQRController[1];
                        paymentHolder[0] = new PaymentQRController();
                        paymentHolder[0].setOnPaymentSuccess(() -> finalizeOrder(
                                        orderId, paymentHolder[0], name.getText(), email.getText(),
                                        phone.getText(), address.getText(), city.getText(), pincode.getText()));
                        try {
                                paymentHolder[0].show(HomeStage.homeStage, getCartTotal(), orderId,
                                                "Marketplace order " + orderId);
                        } catch (IllegalArgumentException ex) {
                                showInfo("Payment Error", ex.getMessage());
                        }
                });

                Button back = TravelerDashboard.outlineButton("← Back to Cart");
                back.setOnAction(e -> showCart());
                form.getChildren().addAll(pay, back);
                page.getChildren().add(form);
                setContent(page);
        }

        private void finalizeOrder(String orderId, PaymentQRController payment, String name, String email, String phone,
                        String address, String city, String pincode) {
                if (!validateCart())
                        return;

                List<CartItem> snapshot = new ArrayList<>();
                for (CartItem item : cart)
                        snapshot.add(new CartItem(item.product, item.quantity));

                for (CartItem item : snapshot) {
                        if (!productController.reduceStock(item.product.getProductId(), item.quantity)) {
                                showInfo("Order Failed", "Stock could not be updated for "
                                                + safe(item.product.getProductName(), "product") + ".");
                                loadProducts();
                                return;
                        }
                }

                MarketplaceOrder order = new MarketplaceOrder();
                order.setOrderId(orderId);
                order.setTravelerUid(Login.getCurrentUser().getUid());
                order.setTravelerName(name.trim());
                order.setTravelerEmail(email.trim());
                order.setTravelerPhone(phone.trim());
                order.setBrandUid(safe(snapshot.get(0).product.getBrandUid()));
                order.setBrandName(safe(snapshot.get(0).product.getBrandName(), "Brand"));
                order.setTotalAmount(getSnapshotTotal(snapshot));
                order.setPaymentType(String.valueOf(PaymentType.PRODUCT_PURCHASE));
                order.setPaymentStatus("PAID");
                order.setPaymentMethod("RAZORPAY_TEST_PAYMENT_LINK");
                order.setTransactionId(payment.getPaymentLinkId());
                order.setPaymentId(payment.getPaymentLinkId());
                order.setOrderDate(System.currentTimeMillis());
                order.setExpectedDeliveryDate(System.currentTimeMillis() + 5L * 24L * 60L * 60L * 1000L);
                order.setAutoConfirmDate(System.currentTimeMillis() + 7L * 24L * 60L * 60L * 1000L);
                order.setStatus("CONFIRMED");
                order.setPaymentHeld(true);
                order.setDeliveryConfirmed(false);
                order.setProblemReported(false);
                order.setDeliveryAddress(address.trim());
                order.setDeliveryCity(city.trim());
                order.setDeliveryPincode(pincode.trim());
                order.setProblemReason("");
                order.setProblemNotes("");
                order.setReview("");
                order.setReviewRating(0);

                for (CartItem item : snapshot) {
                        BrandProduct p = item.product;
                        MarketplaceOrder.Item oi = new MarketplaceOrder.Item();
                        oi.setProductId(safe(p.getProductId()));
                        oi.setProductName(safe(p.getProductName(), "Product"));
                        oi.setBrandUid(safe(p.getBrandUid()));
                        oi.setBrandName(safe(p.getBrandName(), "Brand"));
                        oi.setCategory(safe(p.getCategory(), "General"));
                        oi.setDescription(safe(p.getDescription()));
                        oi.setImageUrl(resolveImageUrl(p));
                        oi.setUnitPrice(p.getFinalPrice());
                        oi.setOriginalPrice(p.getPrice());
                        oi.setQuantity(item.quantity);
                        order.getItems().add(oi);
                }

                if (!orderController.createOrder(order)) {
                        showInfo("Order Save Failed",
                                        "Payment was successful, but the order could not be saved to Firestore. Your cart was kept.");
                        loadProducts();
                        return;
                }

                MarketplaceOrder saved = orderController.getOrderById(orderId);
                if (saved == null) {
                        showInfo("Order Verification Failed",
                                        "The order could not be verified in Firestore. Please check the order ID: "
                                                        + orderId);
                        loadProducts();
                        return;
                }

                cart.clear();
                updateCartCount();
                loadProducts();
                showConfirmation(saved);
        }

        private void showConfirmation(MarketplaceOrder order) {
                VBox page = new VBox(16);
                page.setAlignment(Pos.CENTER);
                page.setPadding(new Insets(40));
                VBox card = new VBox(12);
                card.setAlignment(Pos.CENTER);
                card.setPadding(new Insets(28));
                card.setMaxWidth(650);
                card.setStyle(TravelerDashboard.cardStyle());
                card.getChildren().addAll(
                                TravelerDashboard.label("✓ Order Confirmed", 28, GREEN_BRIGHT, true),
                                TravelerDashboard.label("Order ID: " + safe(order.getOrderId()), 14, WHITE, true),
                                TravelerDashboard.label("Amount Paid: " + money(order.getTotalAmount()), 15, ORANGE,
                                                true),
                                TravelerDashboard.label("Your order has been saved permanently.", 13, TEXT, false));
                Button orders = TravelerDashboard.primaryButton("View My Orders");
                orders.setOnAction(e -> showOrders());
                Button marketplace = TravelerDashboard.outlineButton("Back to Marketplace");
                marketplace.setOnAction(e -> showMarketplace());
                card.getChildren().addAll(orders, marketplace);
                page.getChildren().add(card);
                setContent(page);
        }

        private void showOrders() {
                VBox page = new VBox(16);
                page.setPadding(new Insets(24, 30, 40, 30));
                page.getChildren().addAll(
                                TravelerDashboard.label("📦 My Orders", 25, WHITE, true),
                                TravelerDashboard.label("Orders are loaded directly from Firestore.", 13, MUTED,
                                                false));

                if (Login.getCurrentUser() == null) {
                        page.getChildren().add(emptyBox("Login Required", "Please log in to view your orders."));
                        setContent(page);
                        return;
                }

                List<MarketplaceOrder> orders = orderController.getOrdersByTravelerUid(Login.getCurrentUser().getUid());
                if (orders.isEmpty()) {
                        page.getChildren().add(emptyBox("No orders yet",
                                        "Your confirmed marketplace orders will appear here."));
                } else {
                        for (MarketplaceOrder order : orders) {
                                page.getChildren().add(orderCard(order));
                                orderController.updateAutomaticStatus(order);
                        }
                }
                setContent(page);
        }

        private VBox orderCard(MarketplaceOrder order) {
                VBox card = new VBox(12);
                card.setPadding(new Insets(18));
                card.setStyle(TravelerDashboard.cardStyle());

                String productName = "Product";
                String imageUrl = "";
                if (!order.getItems().isEmpty()) {
                        MarketplaceOrder.Item item = order.getItems().get(0);
                        productName = safe(item.getProductName(), "Product");
                        imageUrl = safe(item.getImageUrl());
                }

                HBox top = new HBox(14);
                top.setAlignment(Pos.CENTER_LEFT);
                ImageView image = imageView(imageUrl, 90, 70);
                VBox info = new VBox(4,
                                TravelerDashboard.label(productName, 16, WHITE, true),
                                TravelerDashboard.label("Brand: " + safe(order.getBrandName(), "Brand"), 11,
                                                GREEN_BRIGHT, true),
                                TravelerDashboard.label("Order ID: " + safe(order.getOrderId()), 11, MUTED, false),
                                TravelerDashboard.label("Status: " + safe(order.getStatus(), "CONFIRMED"), 11, TEXT,
                                                false));
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);
                top.getChildren().addAll(image, info, spacer,
                                TravelerDashboard.label(money(order.getTotalAmount()), 18, ORANGE, true));

                VBox delivery = new VBox(5,
                                TravelerDashboard.label("Ordered: " + date(order.getOrderDate()), 11, MUTED, false),
                                TravelerDashboard.label("Expected delivery: " + date(order.getExpectedDeliveryDate()),
                                                11, TEXT, false),
                                TravelerDashboard.label("Payment: " + safe(order.getPaymentStatus(), "PAID"), 11,
                                                GREEN_BRIGHT, true));

                Button details = TravelerDashboard.outlineButton("View Details");
                details.setOnAction(e -> HomeStage.homeStage.setScene(
                                new MarketplaceOrderDetailsView(order, () -> HomeStage.homeStage.setScene(scene))
                                                .getScene()));

                card.getChildren().addAll(top, delivery, details);
                return card;
        }

        private boolean validateCart() {
                for (CartItem item : cart) {
                        if (item == null || item.product == null || item.quantity <= 0)
                                return false;
                        BrandProduct latest = productController.getProductById(item.product.getProductId());
                        if (latest == null || latest.getStock() < item.quantity || !latest.isPublished()) {
                                showInfo("Product Unavailable", safe(item.product.getProductName(), "Product")
                                                + " is no longer available in the selected quantity.");
                                loadProducts();
                                return false;
                        }
                        item.product = latest;
                }
                return !cart.isEmpty();
        }

        private double getCartTotal() {
                double total = 0;
                for (CartItem item : cart)
                        total += item.total();
                return total;
        }

        private double getSnapshotTotal(List<CartItem> items) {
                double total = 0;
                for (CartItem item : items)
                        total += item.total();
                return total;
        }

        private void updateCartCount() {
                int count = 0;
                for (CartItem item : cart)
                        count += item.quantity;
                if (cartCount != null)
                        cartCount.setText(count + " items");
        }

        private ImageView imageView(String url, double width, double height) {
                ImageView iv = new ImageView();
                iv.setFitWidth(width);
                iv.setFitHeight(height);
                iv.setPreserveRatio(true);
                iv.setSmooth(true);
                try {
                        String resolved = resolvePath(url);
                        if (!resolved.isBlank())
                                iv.setImage(new Image(resolved, width, height, true, true, true));
                } catch (Exception ignored) {
                }
                return iv;
        }

        private String resolveImageUrl(BrandProduct p) {
                if (p == null)
                        return "";
                String value = p.getPrimaryImageUrl();
                if (!safe(value).isBlank())
                        return value;
                return p.getImageUrl();
        }

        private String resolvePath(String path) {
                String value = safe(path);
                if (value.isBlank())
                        return "";
                if (value.startsWith("http://") || value.startsWith("https://") || value.startsWith("file:"))
                        return value;
                if (!value.startsWith("/"))
                        return value;
                java.net.URL resource = getClass().getResource(value);
                return resource == null ? value : resource.toExternalForm();
        }

        private VBox emptyBox(String title, String message) {
                VBox box = new VBox(7);
                box.setAlignment(Pos.CENTER);
                box.setPadding(new Insets(35));
                box.setStyle(TravelerDashboard.cardStyle());
                box.getChildren().addAll(
                                TravelerDashboard.label("📦", 34, GREEN_BRIGHT, true),
                                TravelerDashboard.label(title, 18, WHITE, true),
                                TravelerDashboard.label(message, 12, MUTED, false));
                return box;
        }

        private TextField input(String prompt) {
                TextField field = new TextField();
                field.setPromptText(prompt);
                field.setPrefHeight(40);
                field.setStyle(inputStyle());
                return field;
        }

        private Label field(String title, TextField field) {
                return TravelerDashboard.label(title, 10, MUTED, true);
        }

        private void setContent(Node node) {
                ScrollPane scroll = new ScrollPane(node);
                scroll.setFitToWidth(true);
                scroll.setPannable(true);
                scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
                scroll.setStyle("-fx-background:#071B14;-fx-background-color:#071B14;"
                                + "-fx-border-color:transparent;");
                root.setCenter(scroll);
        }

        private void addProductCardHoverEffect(Node node) {
                if (node == null)
                        return;
                node.setOnMouseEntered(e -> {
                        node.setCursor(javafx.scene.Cursor.HAND);
                        node.setStyle(glassStyle(18) + "-fx-border-color:" + ORANGE
                                        + ";-fx-border-width:2;-fx-effect: dropshadow(gaussian, rgba(0,0,0,.28), 18, .15, 0, 8);");
                        ScaleTransition st = new ScaleTransition(Duration.millis(160), node);
                        st.setToX(1.025);
                        st.setToY(1.025);
                        st.play();
                });
                node.setOnMouseExited(e -> {
                        node.setStyle(glassStyle(18)
                                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,.28), 18, .15, 0, 8);");
                        ScaleTransition st = new ScaleTransition(Duration.millis(160), node);
                        st.setToX(1.0);
                        st.setToY(1.0);
                        st.play();
                });
        }

        private void addHoverEffect(Node node) {
                if (node == null)
                        return;
                node.setOnMouseEntered(e -> {
                        node.setCursor(javafx.scene.Cursor.HAND);
                        ScaleTransition st = new ScaleTransition(Duration.millis(160), node);
                        st.setToX(1.025);
                        st.setToY(1.025);
                        st.play();
                });
                node.setOnMouseExited(e -> {
                        ScaleTransition st = new ScaleTransition(Duration.millis(160), node);
                        st.setToX(1.0);
                        st.setToY(1.0);
                        st.play();
                });
        }

        private String glassStyle(double radius) {
                return "-fx-background-color:rgba(10,26,18,0.88);-fx-background-radius:" + radius
                                + ";-fx-border-color:rgba(141,186,24,0.22);-fx-border-radius:" + radius
                                + ";-fx-border-width:1;";
        }

        private Button glassButton(String text) {
                Button b = new Button(text);
                b.setPrefHeight(42);
                b.setStyle("-fx-background-color:" + CARD + ";-fx-text-fill:" + WHITE
                                + ";-fx-border-color:" + GREEN
                                + ";-fx-border-radius:10;-fx-background-radius:10;-fx-padding:0 16;");
                addHoverEffect(b);
                return b;
        }

        private Button orangeButton(String text) {
                Button b = new Button(text);
                b.setPrefHeight(42);
                b.setStyle("-fx-background-color:" + ORANGE
                                + ";-fx-text-fill:white;-fx-font-weight:bold;-fx-background-radius:10;-fx-padding:0 18;");
                addHoverEffect(b);
                return b;
        }

        private Button categoryButton(String text, boolean active) {
                Button b = new Button(text);
                b.setPrefHeight(42);
                b.setStyle(active
                                ? "-fx-background-color:" + GREEN_BRIGHT + ";-fx-text-fill:" + BG
                                                + ";-fx-font-weight:bold;-fx-background-radius:24;-fx-padding:0 18;"
                                : "-fx-background-color:" + CARD + ";-fx-text-fill:" + TEXT + ";-fx-border-color:"
                                                + BORDER
                                                + ";-fx-border-radius:24;-fx-background-radius:24;-fx-padding:0 18;");
                addHoverEffect(b);
                return b;
        }

        private String inputStyle() {
                return "-fx-background-color:" + CARD_2 + ";-fx-background-radius:10;-fx-border-color:" + BORDER
                                + ";-fx-border-radius:10;-fx-text-fill:" + WHITE + ";-fx-prompt-text-fill:" + MUTED
                                + ";-fx-padding:0 12;";
        }

        private String money(double value) {
                return String.format(java.util.Locale.ENGLISH, "₹%,.2f", value);
        }

        private String date(long value) {
                if (value <= 0)
                        return "-";
                return new java.text.SimpleDateFormat("dd MMM yyyy").format(new java.util.Date(value));
        }

        private String safe(String value) {
                return value == null ? "" : value.trim();
        }

        private String safe(String value, String fallback) {
                return safe(value).isBlank() ? fallback : safe(value);
        }

        private void showInfo(String title, String message) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle(title);
                alert.setHeaderText(null);
                alert.setContentText(message);
                alert.showAndWait();
        }

        private void navigate(String key) {
                if (HomeStage.homeStage == null)
                        return;
                switch (key) {
                        case "Dashboard" -> HomeStage.homeStage.setScene(new TravelerDashboard()
                                        .getTravelerDashboardScene(() -> HomeStage.homeStage.setScene(scene)));
                        case "Explore" -> HomeStage.homeStage.setScene(
                                        new ExploreView().getExploreViewScene(() -> HomeStage.homeStage.setScene(scene)));
                        case "My Bookings" -> HomeStage.homeStage.setScene(new MyBookingsView()
                                        .getMyBookingsViewScene(() -> HomeStage.homeStage.setScene(scene)));
                        case "Marketplace" -> showMarketplace();
                        case "Chat" -> HomeStage.homeStage.setScene(
                                        new ChatView().getChatViewScene(() -> HomeStage.homeStage.setScene(scene)));
                        case "Map" -> HomeStage.homeStage
                                        .setScene(new MapView().getMapViewScene(() -> HomeStage.homeStage.setScene(scene)));
                        case "AI Assistant" -> HomeStage.homeStage.setScene(new AIAssistantView()
                                        .getAIAssistantViewScene(() -> HomeStage.homeStage.setScene(scene)));
                        case "Support" -> HomeStage.homeStage.setScene(
                                        new SupportView().getSupportViewScene(() -> HomeStage.homeStage.setScene(scene)));
                        case "Profile" -> HomeStage.homeStage.setScene(new TravelerProfileView()
                                        .getTravelerProfileViewScene(() -> HomeStage.homeStage.setScene(scene)));
                        case "Notification" -> HomeStage.homeStage.setScene(new TravelerNotificationView()
                                        .getTravelerNotificationViewScene(() -> HomeStage.homeStage.setScene(scene)));
                        case "Logout" -> Login.logout();
                        default -> {
                        }
                }
        }
}
