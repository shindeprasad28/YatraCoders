package com.yatracoders.view.brand;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.BrandProductController;
import com.yatracoders.controller.MarketplaceOrderController;
import com.yatracoders.dao.TravelerDao;
import com.yatracoders.model.BrandProduct;
import com.yatracoders.model.MarketplaceOrder;
import com.yatracoders.model.ProductStatus;
import com.yatracoders.model.Traveler;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Brand-side product details with Product Management and buyer User Management.
 */
public class BrandProductDetailsView {
        private static final String BG = Sidebar.BG;
        private static final String CARD = Sidebar.CARD;
        private static final String BORDER = Sidebar.BORDER;
        private static final String WHITE = Sidebar.WHITE;
        private static final String TEXT = Sidebar.TEXT;
        private static final String MUTED = Sidebar.MUTED;
        private static final String ORANGE = Sidebar.ORANGE;
        private static final String GREEN = "#A7D638";
        private static final String RED = "#FF4D4D";
        private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a",
                        Locale.ENGLISH);

        private final BrandProductController productController = new BrandProductController();
        private final MarketplaceOrderController orderController = new MarketplaceOrderController();
        private final TravelerDao travelerDao = new TravelerDao();

        private Scene scene;
        private BrandProduct product;
        private Runnable callbackScene;
        private VBox contentHost;
        private Button productManagementToggle;
        private Button userManagementToggle;
        private TextField travelerSearch;

        public Scene getBrandProductDetailsScene(BrandProduct product, Runnable callbackScene) {
                this.product = product;
                this.callbackScene = callbackScene;
                if (product == null)
                        return errorScene("Product details are unavailable.");

                Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
                holder.setNavigator(this::navigate);
                BorderPane root = new BorderPane();
                root.setStyle("-fx-background-color:" + BG + ";");
                root.setLeft(new Sidebar().createSidebar(holder, "Brand", "Products"));
                root.setTop(new TopBar().createTopBar(holder, "Product Details",
                                "Manage product operations and product buyers"));

                VBox page = new VBox(20);
                page.setPadding(new Insets(24, 30, 40, 30));
                page.getChildren().addAll(
                                new VBox(4,
                                                label("Product Operations", 30, WHITE, true),
                                                label("Product Management and User Management for this marketplace product.",
                                                                14, MUTED, false)),
                                createToggle(),
                                contentHost = new VBox());
                VBox.setVgrow(contentHost, Priority.ALWAYS);

                ScrollPane scroll = new ScrollPane(page);
                scroll.setFitToWidth(true);
                scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
                scroll.setPannable(true);
                scroll.setStyle("-fx-background-color:" + BG + ";-fx-background:" + BG
                                + ";-fx-border-color:transparent;");
                root.setCenter(scroll);
                scene = new Scene(root,  HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());
                showProductManagement();
                return scene;
        }

        private HBox createToggle() {
                HBox toggle = new HBox();
                toggle.setAlignment(Pos.CENTER);
                toggle.setPadding(new Insets(4));
                toggle.setMaxWidth(500);
                toggle.setStyle("-fx-background-color:#202522;-fx-background-radius:40;-fx-border-color:#39403C;-fx-border-radius:40;");
                productManagementToggle = new Button("Product Management");
                userManagementToggle = new Button("User Management");
                HBox.setHgrow(productManagementToggle, Priority.ALWAYS);
                HBox.setHgrow(userManagementToggle, Priority.ALWAYS);
                productManagementToggle.setMaxWidth(Double.MAX_VALUE);
                userManagementToggle.setMaxWidth(Double.MAX_VALUE);
                productManagementToggle.setOnAction(e -> showProductManagement());
                userManagementToggle.setOnAction(e -> showUserManagement());
                toggle.getChildren().addAll(productManagementToggle, userManagementToggle);
                setToggleState(true);
                return toggle;
        }

        private void setToggleState(boolean productSelected) {
                String active = "-fx-background-color:" + GREEN
                                + ";-fx-text-fill:#1B2600;-fx-background-radius:34;-fx-font-size:14px;-fx-font-weight:bold;-fx-padding:12 28;";
                String inactive = "-fx-background-color:transparent;-fx-text-fill:" + TEXT
                                + ";-fx-background-radius:34;-fx-font-size:14px;-fx-font-weight:bold;-fx-padding:12 28;";
                productManagementToggle.setStyle(productSelected ? active : inactive);
                userManagementToggle.setStyle(productSelected ? inactive : active);
        }

        private void showProductManagement() {
                setToggleState(true);
                contentHost.getChildren().setAll(createProductManagementContent());
        }

        private VBox createProductManagementContent() {
                VBox root = new VBox(18);
                HBox top = new HBox(18);
                VBox gallery = createGallery();
                VBox overview = createOverview();
                HBox.setHgrow(overview, Priority.ALWAYS);
                top.getChildren().addAll(gallery, overview);
                HBox stats = new HBox(12,
                                statCard("PRICE", formatCurrency(product.getPrice()), "product price"),
                                statCard("AVAILABLE", String.valueOf(product.getStock()), "units available"),
                                statCard("STATUS", getStatusText(), "current status"),
                                statCard("MARKETPLACE", isPublished() ? "LIVE" : "OFFLINE", "traveler visibility"));
                VBox description = card();
                description.getChildren().addAll(label("DESCRIPTION", 11, MUTED, true),
                                label(safe(product.getDescription(), "No description available."), 14, TEXT, false));
                VBox actions = card();
                HBox row = new HBox(10);
                Button publish = primaryButton(isPublished() ? "Unpublish Product" : "Publish Product");
                publish.setOnAction(e -> togglePublishStatus());
                Button refresh = outlineButton("Refresh Details");
                refresh.setOnAction(e -> refreshProduct());
                row.getChildren().addAll(publish, refresh);
                actions.getChildren().addAll(label("PRODUCT MANAGEMENT", 11, MUTED, true), row);
                root.getChildren().addAll(top, stats, description, actions);
                return root;
        }

        private VBox createGallery() {
                VBox box = card();
                box.setPrefWidth(430);
                box.setMinWidth(430);
                box.getChildren().add(label("PRODUCT IMAGE", 11, MUTED, true));
                StackPane imagePane = new StackPane();
                imagePane.setPrefSize(390, 260);
                imagePane.setStyle("-fx-background-color:#101814;-fx-background-radius:12;");
                List<String> urls = new ArrayList<>();
                if (product.getImageUrls() != null)
                        for (String u : product.getImageUrls())
                                if (u != null && !u.isBlank())
                                        urls.add(u);
                if (urls.isEmpty())
                        imagePane.getChildren().add(label("No product image uploaded", 13, MUTED, false));
                else {
                        ImageView image = new ImageView();
                        image.setFitWidth(390);
                        image.setFitHeight(230);
                        image.setPreserveRatio(false);
                        imagePane.getChildren().add(image);
                        int[] idx = { 0 };
                        Runnable show = () -> {
                                try {
                                        image.setImage(new Image(urls.get(idx[0]), 390, 230, true, true, true));
                                } catch (Exception ignored) {
                                }
                        };
                        show.run();
                        if (urls.size() > 1) {
                                Timeline t = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
                                        idx[0] = (idx[0] + 1) % urls.size();
                                        show.run();
                                }));
                                t.setCycleCount(Timeline.INDEFINITE);
                                t.play();
                        }
                }
                box.getChildren().add(imagePane);
                return box;
        }

        private VBox createOverview() {
                VBox box = card();
                HBox row = new HBox(10);
                row.setAlignment(Pos.CENTER_LEFT);
                VBox title = new VBox(4, label(safe(product.getProductName(), "Untitled Product"), 25, WHITE, true),
                                label(safe(product.getCategory(), "General").toUpperCase(Locale.ROOT), 11, GREEN,
                                                true));
                Region sp = new Region();
                HBox.setHgrow(sp, Priority.ALWAYS);
                row.getChildren().addAll(title, sp, statusBadge(getStatusText()));
                GridPane grid = new GridPane();
                grid.setHgap(35);
                grid.setVgap(14);
                addGrid(grid, 0, "PRODUCT ID", safe(product.getProductId(), "-"));
                addGrid(grid, 1, "CATEGORY", safe(product.getCategory(), "-"));
                addGrid(grid, 2, "PRICE", formatCurrency(product.getPrice()));
                addGrid(grid, 3, "DISCOUNT PRICE",
                                product.getDiscountPrice() > 0 ? formatCurrency(product.getDiscountPrice()) : "-");
                addGrid(grid, 4, "STOCK", String.valueOf(product.getStock()));
                addGrid(grid, 5, "STATUS", getStatusText());
                box.getChildren().addAll(row, new Separator(), grid);
                return box;
        }

        private void showUserManagement() {
                setToggleState(false);
                contentHost.getChildren().setAll(createUserManagementContent());
        }

        private VBox createUserManagementContent() {
                VBox root = new VBox(16);
                String brandUid = Login.getCurrentUser() == null ? "" : Login.getCurrentUser().getUid();
                List<MarketplaceOrder> orders = brandUid.isBlank() ? new ArrayList<>()
                                : orderController.getOrdersByBrandUid(brandUid);
                List<Buyer> buyers = new ArrayList<>();
                Set<String> unique = new HashSet<>();
                int units = 0;
                double revenue = 0;
                int orderCount = 0;
                String productId = safe(product.getProductId(), "");
                for (MarketplaceOrder order : orders) {
                        if (order == null)
                                continue;
                        int qty = 0;
                        double amount = 0;
                        for (MarketplaceOrder.Item item : order.getItems())
                                if (item != null && productId.equals(safe(item.getProductId(), ""))) {
                                        qty += Math.max(0, item.getQuantity());
                                        amount += item.getUnitPrice() * item.getQuantity();
                                }
                        if (qty <= 0)
                                continue;
                        orderCount++;
                        units += qty;
                        revenue += amount;
                        String uid = safe(order.getTravelerUid(), "");
                        if (!uid.isBlank())
                                unique.add(uid);
                        Traveler t = uid.isBlank() ? null : travelerDao.findByUid(uid);
                        Buyer b = new Buyer();
                        b.name = firstNonBlank(t == null ? null : t.getFullName(), order.getTravelerName(), "Traveler");
                        b.email = firstNonBlank(t == null ? null : t.getEmail(), "Email not available");
                        b.phone = firstNonBlank(t == null ? null : t.getPhone(), order.getTravelerPhone(),
                                        "Phone not available");
                        b.location = t == null ? "Location not available"
                                        : safe(t.getLocation(), "Location not available");
                        b.uid = uid;
                        b.orderId = safe(order.getOrderId(), "Order");
                        b.quantity = qty;
                        b.amount = amount;
                        b.orderDate = order.getOrderDate();
                        b.status = safe(order.getStatus(), "CONFIRMED");
                        buyers.add(b);
                }
                HBox summary = new HBox(12,
                                statCard("BUYERS", String.valueOf(unique.size()), "unique travelers"),
                                statCard("ORDERS", String.valueOf(orderCount), "orders containing product"),
                                statCard("UNITS SOLD", String.valueOf(units), "units purchased"),
                                statCard("REVENUE", formatCurrency(revenue), "product gross value"));
                HBox toolbar = new HBox(10);
                toolbar.setAlignment(Pos.CENTER_LEFT);
                travelerSearch = new TextField();
                travelerSearch.setPromptText("Search travelers by name, email or phone...");
                travelerSearch.setPrefHeight(42);
                travelerSearch.setStyle(inputStyle());
                HBox.setHgrow(travelerSearch, Priority.ALWAYS);
                Button refresh = outlineButton("Refresh");
                refresh.setOnAction(e -> showUserManagement());
                toolbar.getChildren().addAll(travelerSearch, refresh);
                VBox list = new VBox(8);
                populateBuyers(list, buyers, "");
                travelerSearch.textProperty().addListener((obs, oldV, newV) -> populateBuyers(list, buyers, newV));
                root.getChildren().addAll(summary, toolbar, list);
                return root;
        }

        private void populateBuyers(VBox list, List<Buyer> buyers, String query) {
                list.getChildren().clear();
                String q = safe(query, "").toLowerCase(Locale.ROOT);
                int visible = 0;
                for (Buyer b : buyers) {
                        String searchable = (b.name + " " + b.email + " " + b.phone + " " + b.orderId)
                                        .toLowerCase(Locale.ROOT);
                        if (!q.isBlank() && !searchable.contains(q))
                                continue;
                        list.getChildren().add(buyerCard(b));
                        visible++;
                }
                if (visible == 0) {
                        VBox e = card();
                        e.setAlignment(Pos.CENTER);
                        e.setPadding(new Insets(30));
                        e.getChildren().add(label(buyers.isEmpty() ? "No travelers have purchased this product yet."
                                        : "No travelers match your search.", 13, MUTED, false));
                        list.getChildren().add(e);
                }
        }

        private VBox buyerCard(Buyer b) {
                VBox card = card();
                HBox row = new HBox(14);
                row.setAlignment(Pos.CENTER_LEFT);
                StackPane avatar = new StackPane();
                avatar.setPrefSize(46, 46);
                avatar.setMinSize(46, 46);
                avatar.setStyle("-fx-background-color:#1B3328;-fx-background-radius:50;");
                avatar.getChildren().add(label(initials(b.name), 13, GREEN, true));
                VBox identity = new VBox(3, label(b.name, 15, WHITE, true), label(b.email, 11, MUTED, false),
                                label(b.location, 11, TEXT, false));
                HBox.setHgrow(identity, Priority.ALWAYS);
                VBox contact = new VBox(3, label("PHONE", 9, MUTED, true), label(b.phone, 12, TEXT, false));
                VBox purchase = new VBox(3, label("PURCHASE", 9, MUTED, true),
                                label("Qty " + b.quantity, 12, WHITE, true),
                                label(formatCurrency(b.amount), 12, WHITE, true));
                VBox order = new VBox(3, label("ORDER", 9, MUTED, true), label(b.orderId, 11, TEXT, false),
                                label(formatDate(b.orderDate), 10, MUTED, false));
                VBox status = new VBox(3, label("STATUS", 9, MUTED, true), statusBadge(b.status));
                row.getChildren().addAll(avatar, identity, contact, purchase, order, status);
                card.getChildren().add(row);
                return card;
        }

        private void togglePublishStatus() {
                if (product == null || safe(product.getProductId(), "").isBlank())
                        return;
                boolean ok = isPublished() ? productController.unpublishProduct(product.getProductId())
                                : productController.publishProduct(product.getProductId());
                if (ok)
                        refreshProduct();
        }

        private void refreshProduct() {
                if (Login.getCurrentUser() == null || product == null)
                        return;
                List<BrandProduct> list = productController.getBrandProducts(Login.getCurrentUser().getUid());
                if (list != null)
                        for (BrandProduct p : list)
                                if (p != null && safe(p.getProductId(), "").equals(safe(product.getProductId(), ""))) {
                                        product = p;
                                        break;
                                }
                showProductManagement();
        }

        private boolean isPublished() {
                return product != null && product.getStatus() == ProductStatus.PUBLISHED;
        }

        private String getStatusText() {
                if (product == null || product.getStatus() == null)
                        return "Draft";
                return switch (product.getStatus()) {
                        case PUBLISHED -> "Published";
                        case UNPUBLISHED -> "Unpublished";
                        default -> "Draft";
                };
        }

        private Label statusBadge(String value) {
                String v = safe(value, "CONFIRMED").toUpperCase(Locale.ROOT);
                String c = v.contains("CONFIRM") || v.contains("COMPLETE") || v.contains("DELIVER") ? GREEN
                                : v.contains("PROCESS") || v.contains("SHIP") ? ORANGE : RED;
                Label b = new Label(v);
                b.setStyle("-fx-background-color:#163B27;-fx-text-fill:" + c
                                + ";-fx-background-radius:20;-fx-padding:5 9;-fx-font-size:9px;-fx-font-weight:bold;");
                return b;
        }

        private VBox statCard(String t, String v, String c) {
                VBox b = card();
                b.setPrefWidth(180);
                b.getChildren().addAll(label(t, 10, MUTED, true), label(v, 22, WHITE, true), label(c, 11, TEXT, false));
                return b;
        }

        private VBox card() {
                VBox b = new VBox(10);
                b.setPadding(new Insets(18));
                b.setStyle("-fx-background-color:" + CARD + ";-fx-background-radius:16;-fx-border-color:" + BORDER
                                + ";-fx-border-radius:16;");
                return b;
        }

        private Button primaryButton(String t) {
                Button b = new Button(t);
                b.setStyle("-fx-background-color:" + ORANGE
                                + ";-fx-text-fill:white;-fx-background-radius:8;-fx-padding:10 16;-fx-font-weight:bold;");
                return b;
        }

        private Button outlineButton(String t) {
                Button b = new Button(t);
                b.setStyle("-fx-background-color:transparent;-fx-border-color:" + GREEN + ";-fx-text-fill:" + GREEN
                                + ";-fx-border-radius:8;-fx-background-radius:8;-fx-padding:9 14;-fx-font-weight:bold;");
                return b;
        }

        private Label label(String t, double s, String c, boolean bold) {
                Label l = new Label(t == null ? "" : t);
                l.setWrapText(true);
                l.setStyle("-fx-text-fill:" + c + ";-fx-font-size:" + s + "px;"
                                + (bold ? "-fx-font-weight:bold;" : ""));
                return l;
        }

        private void addGrid(GridPane g, int i, String t, String v) {
                g.add(new VBox(3, label(t, 9, MUTED, true), label(v, 12, WHITE, false)), i % 2, i / 2);
        }

        private String formatCurrency(double a) {
                return String.format(Locale.ENGLISH, "₹%,.2f", a);
        }

        private String formatDate(long m) {
                if (m <= 0)
                        return "";
                return DATE_FORMAT.withZone(ZoneId.systemDefault()).format(Instant.ofEpochMilli(m));
        }

        private String inputStyle() {
                return "-fx-background-color:#0A0F0E;-fx-background-radius:10;-fx-border-color:#1B3B2D;-fx-border-radius:10;-fx-text-fill:"
                                + WHITE + ";-fx-prompt-text-fill:" + MUTED + ";-fx-padding:0 14;";
        }

        private String safe(String v, String f) {
                return v == null || v.trim().isEmpty() ? f : v.trim();
        }

        private String firstNonBlank(String... v) {
                for (String s : v)
                        if (s != null && !s.trim().isEmpty())
                                return s.trim();
                return "";
        }

        private String initials(String n) {
                String[] p = safe(n, "Traveler").split("\\s+");
                return p.length == 1 ? p[0].substring(0, 1).toUpperCase(Locale.ROOT)
                                : (p[0].substring(0, 1) + p[p.length - 1].substring(0, 1)).toUpperCase(Locale.ROOT);
        }

        private Scene errorScene(String m) {
                BorderPane r = new BorderPane();
                r.setStyle("-fx-background-color:" + BG + ";");
                VBox b = new VBox(12);
                b.setAlignment(Pos.CENTER);
                b.getChildren().add(label(m, 16, MUTED, false));
                r.setCenter(b);
                return new Scene(r,  HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());
        }

        private void navigate(String key) {
                if (HomeStage.homeStage == null)
                        return;
                switch (key) {
                        case "Products" -> {
                                if (callbackScene != null)
                                        callbackScene.run();
                        }
                        case "Logout" -> Login.logout();
                        default -> {
                        }
                }
        }

        private static class Buyer {
                String uid, name, email, phone, location, orderId, status;
                int quantity;
                double amount;
                long orderDate;
        }
}
