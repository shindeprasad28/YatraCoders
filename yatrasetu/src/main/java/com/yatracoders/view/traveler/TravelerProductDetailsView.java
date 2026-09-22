package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.model.BrandProduct;
import com.yatracoders.model.ProductStatus;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.function.BiConsumer;

public class TravelerProductDetailsView {
    private static final String BG = TravelerDashboard.BG;
    private static final String CARD = TravelerDashboard.CARD;
    private static final String BORDER = TravelerDashboard.BORDER;
    private static final String WHITE = TravelerDashboard.WHITE;
    private static final String TEXT = TravelerDashboard.TEXT;
    private static final String MUTED = TravelerDashboard.MUTED;
    private static final String GREEN = TravelerDashboard.GREEN_BRIGHT;
    private static final String ORANGE = TravelerDashboard.ORANGE;

    private BrandProduct product;
    private Runnable callback;
    private BiConsumer<BrandProduct, Integer> addToCart;

    public Scene getTravelerProductDetailsScene(BrandProduct product, Runnable callback) {
        return getTravelerProductDetailsScene(product, callback, null);
    }

    public Scene getTravelerProductDetailsScene(BrandProduct product, Runnable callback,
                                                BiConsumer<BrandProduct, Integer> addToCart) {
        this.product = product;
        this.callback = callback;
        this.addToCart = addToCart;

        if (product == null) return errorScene();

        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(this::navigate);
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Traveler", "Marketplace"));
        root.setTop(new TopBar().createTopBar(holder, "Product Details", "Review product information before adding it to your cart"));

        VBox content = new VBox(18);
        content.setPadding(new Insets(24, 30, 40, 30));
        Button back = outline("← Back to Marketplace");
        back.setOnAction(e -> goBack());

        HBox main = new HBox(18);
        VBox imageCard = card();
        ImageView image = loadImage(product);
        imageCard.getChildren().addAll(label("PRODUCT IMAGE", 10, MUTED, true), image);
        imageCard.setPrefWidth(460);

        VBox info = card();
        HBox.setHgrow(info, Priority.ALWAYS);
        info.getChildren().addAll(
                label(safe(product.getProductName(), "Product"), 27, WHITE, true),
                label(safe(product.getBrandName(), "Brand"), 13, GREEN, true),
                new Separator(),
                detail("CATEGORY", safe(product.getCategory(), "General")),
                detail("PRICE", money(product.getFinalPrice())),
                detail("STOCK", String.valueOf(product.getStock())),
                detail("STATUS", product.getStatus() == null ? "UNKNOWN" : product.getStatus().name())
        );
        main.getChildren().addAll(imageCard, info);

        VBox description = card();
        Label d = label(safe(product.getDescription(), "No description available."), 13, TEXT, false);
        d.setWrapText(true);
        description.getChildren().addAll(label("DESCRIPTION", 10, MUTED, true), d);

        VBox purchase = card();
        Spinner<Integer> qty = new Spinner<>();
        int max = Math.max(1, product.getStock());
        qty.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, max, 1));
        qty.setPrefWidth(100);
        Button add = primary("🛒 Add to Cart");
        boolean available = product.getStock() > 0 && product.getStatus() == ProductStatus.PUBLISHED;
        add.setDisable(!available);
        add.setOnAction(e -> {
            if (addToCart != null) addToCart.accept(product, qty.getValue());
            goBack();
        });
        HBox action = new HBox(10, label("QUANTITY", 10, MUTED, true), qty, add);
        action.setAlignment(Pos.CENTER_LEFT);
        purchase.getChildren().addAll(label("CART ACTION", 17, WHITE, true), action);

        content.getChildren().addAll(back, main, description, purchase);
        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle("-fx-background-color:transparent;-fx-background:transparent;-fx-border-color:transparent;");
        root.setCenter(scroll);
        return new Scene(root, HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());
    }

    private ImageView loadImage(BrandProduct p) {
        ImageView view = new ImageView();
        view.setFitWidth(410);
        view.setFitHeight(300);
        view.setPreserveRatio(true);
        String url = p.getPrimaryImageUrl();
        if (url == null || url.isBlank()) url = p.getImageUrl();
        if (url != null && !url.isBlank()) {
            try {
                String resolved = url;
                if (url.startsWith("/")) {
                    java.net.URL resource = getClass().getResource(url);
                    if (resource != null) resolved = resource.toExternalForm();
                }
                view.setImage(new Image(resolved, 410, 300, true, true, true));
            } catch (Exception ignored) { }
        }
        return view;
    }

    private VBox card() {
        VBox v = new VBox(10);
        v.setPadding(new Insets(18));
        v.setStyle("-fx-background-color:" + CARD + ";-fx-background-radius:16;-fx-border-color:" + BORDER + ";-fx-border-radius:16;");
        return v;
    }
    private VBox detail(String title, String value) { return new VBox(3, label(title, 9, MUTED, true), label(value, 13, WHITE, true)); }
    private Label label(String text, double size, String color, boolean bold) {
        Label l = new Label(text == null ? "" : text);
        l.setWrapText(true);
        l.setStyle("-fx-text-fill:" + color + ";-fx-font-size:" + size + "px;" + (bold ? "-fx-font-weight:bold;" : ""));
        return l;
    }
    private Button primary(String text) { Button b = new Button(text); b.setStyle("-fx-background-color:" + ORANGE + ";-fx-text-fill:white;-fx-background-radius:9;-fx-padding:10 16;-fx-font-weight:bold;"); return b; }
    private Button outline(String text) { Button b = new Button(text); b.setStyle("-fx-background-color:transparent;-fx-text-fill:" + GREEN + ";-fx-border-color:" + GREEN + ";-fx-border-radius:9;-fx-background-radius:9;-fx-padding:9 14;-fx-font-weight:bold;"); return b; }
    private String money(double v) { return String.format(java.util.Locale.ENGLISH, "₹%,.2f", v); }
    private String safe(String v) { return v == null ? "" : v.trim(); }
    private String safe(String v, String f) { return safe(v).isBlank() ? f : safe(v); }
    private void goBack() { if (callback != null) callback.run(); }
    private Scene errorScene() { BorderPane r = new BorderPane(); r.setStyle("-fx-background-color:" + BG + ";"); r.setCenter(label("Product details are unavailable.", 16, MUTED, false)); return new Scene(r, 1400, 850); }
    private void navigate(String key) {
        if (HomeStage.homeStage == null) return;
        switch (key) {
            case "Marketplace" -> goBack();
            case "Dashboard" -> HomeStage.homeStage.setScene(new TravelerDashboard().getTravelerDashboardScene(() -> HomeStage.homeStage.setScene(getTravelerProductDetailsScene(product, callback, addToCart))));
            case "Explore" -> HomeStage.homeStage.setScene(new ExploreView().getExploreViewScene(() -> HomeStage.homeStage.setScene(getTravelerProductDetailsScene(product, callback, addToCart))));
            case "My Bookings" -> HomeStage.homeStage.setScene(new MyBookingsView().getMyBookingsViewScene(() -> HomeStage.homeStage.setScene(getTravelerProductDetailsScene(product, callback, addToCart))));
            case "Chat" -> HomeStage.homeStage.setScene(new ChatView().getChatViewScene(() -> HomeStage.homeStage.setScene(getTravelerProductDetailsScene(product, callback, addToCart))));
            case "Map" -> HomeStage.homeStage.setScene(new MapView().getMapViewScene(() -> HomeStage.homeStage.setScene(getTravelerProductDetailsScene(product, callback, addToCart))));
            case "AI Assistant" -> HomeStage.homeStage.setScene(new AIAssistantView().getAIAssistantViewScene(() -> HomeStage.homeStage.setScene(getTravelerProductDetailsScene(product, callback, addToCart))));
            case "Support" -> HomeStage.homeStage.setScene(new SupportView().getSupportViewScene(() -> HomeStage.homeStage.setScene(getTravelerProductDetailsScene(product, callback, addToCart))));
            case "Profile" -> HomeStage.homeStage.setScene(new TravelerProfileView().getTravelerProfileViewScene(() -> HomeStage.homeStage.setScene(getTravelerProductDetailsScene(product, callback, addToCart))));
            case "Notification" -> HomeStage.homeStage.setScene(new TravelerNotificationView().getTravelerNotificationViewScene(() -> HomeStage.homeStage.setScene(getTravelerProductDetailsScene(product, callback, addToCart))));
            case "Logout" -> Login.logout();
            default -> { }
        }
    }
}
