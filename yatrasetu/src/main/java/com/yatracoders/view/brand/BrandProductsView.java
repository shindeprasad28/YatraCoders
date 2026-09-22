package com.yatracoders.view.brand;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.BrandProductController;
import com.yatracoders.controller.ImageUploadController;
import com.yatracoders.controller.SubscriptionController;
import com.yatracoders.model.Subscription;
import com.yatracoders.model.BrandProduct;
import com.yatracoders.model.ProductStatus;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class BrandProductsView {


private Scene scene;

// =========================================================
// DATA
// =========================================================

private final List<BrandProduct> products = new ArrayList<>();

private final BrandProductController productController =
        new BrandProductController();

private final SubscriptionController subscriptionController =
        new SubscriptionController();

private VBox productContainer;

private TextField searchField;

private ComboBox<String> statusFilter;

private Label totalProductsValue;
private Label activeProductsValue;
private Label publishedProductsValue;
private Label unpublishedProductsValue;

// =========================================================
// COLORS
// =========================================================

private static final String BG = Sidebar.BG;
private static final String CARD = Sidebar.CARD;
private static final String BORDER = Sidebar.BORDER;
private static final String WHITE = Sidebar.WHITE;
private static final String TEXT = Sidebar.TEXT;
private static final String MUTED = Sidebar.MUTED;
private static final String ORANGE = Sidebar.ORANGE;

private static final String GREEN = "#39E86A";
private static final String RED = "#FF4D4D";

// =========================================================
// SCENE
// =========================================================

public Scene getBrandProductsViewScene(Runnable callBackScene) {

    Sidebar.SceneHolder sceneHolder = new Sidebar.SceneHolder();

    sceneHolder.setNavigator(this::navigate);

    BorderPane pageRoot = new BorderPane();

    pageRoot.setStyle(
            "-fx-background-color:" + BG + ";"
    );

    // =====================================================
    // SIDEBAR
    // =====================================================

    pageRoot.setLeft(
            new Sidebar().createSidebar(
                    sceneHolder,
                    "Brand",
                    "Products"
            )
    );

    // =====================================================
    // TOP BAR
    // =====================================================

    pageRoot.setTop(
            new TopBar().createTopBar(
                    sceneHolder,
                    "Products",
                    "Create, publish and manage your brand products"
            )
    );

    // =====================================================
    // CONTENT
    // =====================================================

    VBox content = createContent();

    ScrollPane scroll = new ScrollPane(content);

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

    pageRoot.setCenter(scroll);

    scene = new Scene(
            pageRoot,
             HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
    );

    return scene;
}

// =========================================================
// LOAD PRODUCTS
// =========================================================

private void loadProducts() {

    try {

        if (Login.getCurrentUser() == null) {
            return;
        }

        String brandUid =
                Login.getCurrentUser().getUid();

        List<BrandProduct> firestoreProducts =
                productController.getBrandProducts(brandUid);

        products.clear();

        if (firestoreProducts != null) {
            products.addAll(firestoreProducts);
        }

        updateStats();

        refreshProducts();

    } catch (Exception e) {

        e.printStackTrace();

        showAlert(
                "Unable to Load Products",
                "Could not fetch your products from Firestore.\n\n"
                        + e.getMessage()
        );
    }
}

// =========================================================
// CONTENT
// =========================================================

private VBox createContent() {

    VBox content = new VBox(18);

    content.setPadding(
            new Insets(24, 28, 40, 28)
    );

    content.setFillWidth(true);

    // =====================================================
    // HEADER
    // =====================================================

    HBox header = new HBox(15);

    header.setAlignment(Pos.CENTER_LEFT);

    VBox heading = new VBox(5);

    Label title = label(
            "My Products",
            27,
            WHITE,
            true
    );

    Label subtitle = label(
            "Create, publish and manage products visible in the Traveler Marketplace",
            12,
            MUTED,
            false
    );

    heading.getChildren().addAll(
            title,
            subtitle
    );

    Region spacer = new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );

    Button create = primaryButton(
            "+ Add New Product"
    );

    create.setOnAction(
            e -> {
                if (canAddProduct()) {
                    showProductEditor(null);
                }
            }
    );

    header.getChildren().addAll(
            heading,
            spacer,
            create
    );

    // =====================================================
    // SUMMARY
    // =====================================================

    HBox stats = new HBox(12);

    VBox totalCard =
            summaryCard("0", "Total Products");

    VBox activeCard =
            summaryCard("0", "Active Products");

    VBox publishedCard =
            summaryCard("0", "Published");

    VBox unpublishedCard =
            summaryCard("0", "Unpublished");

    totalProductsValue =
            (Label) totalCard.getChildren().get(0);

    activeProductsValue =
            (Label) activeCard.getChildren().get(0);

    publishedProductsValue =
            (Label) publishedCard.getChildren().get(0);

    unpublishedProductsValue =
            (Label) unpublishedCard.getChildren().get(0);

    stats.getChildren().addAll(
            totalCard,
            activeCard,
            publishedCard,
            unpublishedCard
    );

    // =====================================================
    // FILTER BAR
    // =====================================================

    HBox filters = new HBox(10);

    filters.setAlignment(Pos.CENTER_LEFT);

    searchField = new TextField();

    searchField.setPromptText(
            "Search products..."
    );

    searchField.setPrefWidth(350);

    styleTextField(searchField);

    searchField.textProperty()
            .addListener(
                    (obs, oldValue, newValue) ->
                            refreshProducts()
            );

    statusFilter = new ComboBox<>(
            FXCollections.observableArrayList(
                    "All Products",
                    "Published",
                    "Draft",
                    "Unpublished"
            )
    );

    statusFilter.setValue("All Products");

    statusFilter.setPrefWidth(170);

    styleComboBox(statusFilter);

    statusFilter.valueProperty()
            .addListener(
                    (obs, oldValue, newValue) ->
                            refreshProducts()
            );

    Button refresh =
            outlineButton("↻ Refresh");

    refresh.setOnAction(
            e -> loadProducts()
    );

    filters.getChildren().addAll(
            searchField,
            statusFilter,
            refresh
    );

    // =====================================================
    // PRODUCTS
    // =====================================================

    productContainer = new VBox(16);

    content.getChildren().addAll(
            header,
            stats,
            filters,
            productContainer
    );

    loadProducts();

    return content;
}

// =========================================================
// LIVE SUMMARY COUNTS
// =========================================================

private void updateStats() {

    if (totalProductsValue != null) {

        totalProductsValue.setText(
                String.valueOf(products.size())
        );
    }

    if (activeProductsValue != null) {

        activeProductsValue.setText(
                String.valueOf(
                        countStatus("PUBLISHED")
                )
        );
    }

    if (publishedProductsValue != null) {

        publishedProductsValue.setText(
                String.valueOf(
                        countStatus("PUBLISHED")
                )
        );
    }

    if (unpublishedProductsValue != null) {

        unpublishedProductsValue.setText(
                String.valueOf(
                        countStatus("UNPUBLISHED")
                )
        );
    }
}

// =========================================================
// REFRESH PRODUCTS
// =========================================================

private void refreshProducts() {

    if (productContainer == null) {
        return;
    }

    productContainer.getChildren().clear();

    String search =
            searchField == null
                    ? ""
                    : safe(searchField.getText())
                    .trim()
                    .toLowerCase();

    String filter =
            statusFilter == null
                    ? "All Products"
                    : statusFilter.getValue();

    boolean found = false;

    for (BrandProduct product : products) {

        boolean searchMatch =
                search.isEmpty()
                        || safe(product.getProductName())
                        .toLowerCase()
                        .contains(search)
                        || safe(product.getCategory())
                        .toLowerCase()
                        .contains(search)
                        || safe(product.getDescription())
                        .toLowerCase()
                        .contains(search);

        boolean statusMatch =
                "All Products".equals(filter)
                        || (product.getStatus() != null
                        && product.getStatus().name()
                        .equalsIgnoreCase(filter));

        if (searchMatch && statusMatch) {

            productContainer.getChildren().add(
                    createProductCard(product)
            );

            found = true;
        }
    }

    if (!found) {

        VBox empty = card();

        empty.setAlignment(Pos.CENTER);

        empty.setPadding(new Insets(45));

        empty.getChildren().addAll(

                label(
                        "No products found",
                        18,
                        WHITE,
                        true
                ),

                label(
                        "Try another search or add a new product.",
                        12,
                        MUTED,
                        false
                )
        );

        productContainer.getChildren().add(empty);
    }
}

// =========================================================
// CARD
// =========================================================

private VBox card() {

    VBox box = new VBox(10);

    box.setPadding(new Insets(18));

    box.setMaxWidth(Double.MAX_VALUE);

    box.setStyle(
            "-fx-background-color:" + CARD + ";" +
                    "-fx-background-radius:16;" +
                    "-fx-border-color:" + BORDER + ";" +
                    "-fx-border-radius:16;"
    );

    return box;
}

// =========================================================
// PRODUCT CARD
// =========================================================

private VBox createProductCard(
        BrandProduct product
) {

    VBox productCard = new VBox(0);

    productCard.setStyle(
            "-fx-background-color:" + CARD + ";" +
                    "-fx-background-radius:18;" +
                    "-fx-border-color:" + BORDER + ";" +
                    "-fx-border-radius:18;"
    );

    // =====================================================
    // TOP SECTION
    // =====================================================

    HBox top = new HBox(18);

    top.setPadding(new Insets(16));

    // IMAGE

    top.getChildren().add(
            createImageSection(product)
    );

    // DETAILS

    VBox details = new VBox(8);

    HBox.setHgrow(
            details,
            Priority.ALWAYS
    );

    HBox titleRow = new HBox(10);

    titleRow.setAlignment(
            Pos.CENTER_LEFT
    );

    Label title = label(
            safe(product.getProductName()),
            20,
            WHITE,
            true
    );

    Region titleSpacer = new Region();

    HBox.setHgrow(
            titleSpacer,
            Priority.ALWAYS
    );

    Label status =
            statusLabel(product.getStatus());

    titleRow.getChildren().addAll(
            title,
            titleSpacer,
            status
    );

    Label category = label(
            "Category: " + safe(product.getCategory()),
            12,
            MUTED,
            false
    );

    Label price = label(
            "₹" + String.format(
                    "%,.2f",
                    product.getPrice()
            ),
            17,
            ORANGE,
            true
    );

    HBox info = new HBox(18);

    info.getChildren().addAll(

            infoItem(
                    "📦",
                    "Stock: " + product.getStock()
            ),

            infoItem(
                    "🏷",
                    safe(product.getCategory())
            ),

            infoItem(
                    "🛍",
                    "Marketplace"
            )
    );

    Label description = label(
            safe(product.getDescription()),
            11,
            TEXT,
            false
    );

    description.setMaxWidth(650);

    details.getChildren().addAll(
            titleRow,
            category,
            info,
            price,
            description
    );

    top.getChildren().add(details);

    productCard.getChildren().add(top);

    // =====================================================
    // ACTION BAR
    // =====================================================

    HBox actions = new HBox(8);

    actions.setPadding(
            new Insets(12, 16, 14, 16)
    );

    actions.setAlignment(
            Pos.CENTER_RIGHT
    );

    actions.setStyle(
            "-fx-border-color:" +
                    BORDER +
                    " transparent transparent transparent;"
    );

Button detailsButton =
        outlineButton("View Details");

detailsButton.setOnAction(
        e -> {

            if (HomeStage.homeStage == null) {
                return;
            }

            HomeStage.homeStage.setScene(
                    new BrandProductDetailsView()
                            .getBrandProductDetailsScene(
                                    product,
                                    () -> HomeStage.homeStage.setScene(
                                            scene
                                    )
                            )
            );
        }
);

    Button edit =
            outlineButton("Edit");

    edit.setOnAction(
            e -> showProductEditor(product)
    );

    Button publish =
            primaryButton(
                    product.getStatus() == ProductStatus.PUBLISHED
                            ? "Unpublish"
                            : "Publish"
            );

    publish.setOnAction(
            e -> {

                boolean success;

                if (product.getStatus() == ProductStatus.PUBLISHED) {

                    success =
                            productController.unpublishProduct(
                                    product.getProductId()
                            );

                } else {

                    success =
                            productController.publishProduct(
                                    product.getProductId()
                            );
                }

                if (success) {

                    loadProducts();

                } else {

                    showAlert(
                            "Status Update Failed",
                            "Could not update the product status in Firestore."
                    );
                }
            }
    );

    Button delete =
            dangerButton("Delete");

    delete.setOnAction(
            e -> deleteProduct(product)
    );

    actions.getChildren().addAll(
            detailsButton,
            edit,
            publish,
            delete
    );

    productCard.getChildren().add(actions);

    return productCard;
}

// =========================================================
// IMAGE SECTION
// =========================================================

private VBox createImageSection(
        BrandProduct product
) {

    VBox box = new VBox(8);

    box.setPrefWidth(280);

    StackPane imageBox =
            new StackPane();

    imageBox.setPrefSize(280, 190);
    imageBox.setMinSize(280, 190);
    imageBox.setMaxSize(280, 190);

    imageBox.setStyle(
            "-fx-background-color:#101814;" +
                    "-fx-background-radius:14;"
    );

    ImageView imageView =
            new ImageView();

    imageView.setFitWidth(280);
    imageView.setFitHeight(190);
    imageBox.setStyle(
                    "-fx-background-radius:14;"
    );
    imageView.setPreserveRatio(false);

    String imageUrl =
            safe(product.getImageUrl());

    if (!imageUrl.trim().isEmpty()) {

        loadImageUrl(
                imageView,
                imageBox,
                imageUrl,
                product.getProductName()
        );

    } else {

        showImagePlaceholder(
                imageView,
                imageBox,
                product.getProductName()
        );
    }
    

    imageBox.getChildren().add(imageView);

    Button changeImage =
            outlineButton("Change Image");

    changeImage.setOnAction(
            e -> changeProductImage(product)
    );

    box.getChildren().addAll(
            imageBox,
            changeImage
    );

    return box;
}

private void loadImageUrl(
        ImageView imageView,
        StackPane imageBox,
        String url,
        String productName
) {

    try {

        if (url != null && !url.trim().isEmpty()) {

            Image image =
                    new Image(url, true);

            imageView.setImage(image);

            return;
        }

    } catch (Exception ignored) {
    }

    showImagePlaceholder(
            imageView,
            imageBox,
            productName
    );
}

private void showImagePlaceholder(
        ImageView imageView,
        StackPane imageBox,
        String productName
) {

    imageView.setImage(null);

    imageBox.setStyle(
            "-fx-background-color:" +
                    imageBackground(productName) +
                    ";" +
                    "-fx-background-radius:14;"
    );

    VBox placeholder = new VBox(5);

    placeholder.setAlignment(Pos.CENTER);

    placeholder.getChildren().addAll(

            label(
                    "🛍",
                    42,
                    WHITE,
                    true
            ),

            label(
                    productName == null
                            ? "Product"
                            : productName,
                    13,
                    WHITE,
                    true
            )
    );

    imageBox.getChildren().add(placeholder);
}

// =========================================================
// CHANGE PRODUCT IMAGE
// =========================================================

private void changeProductImage(
        BrandProduct product
) {

    FileChooser chooser =
            new FileChooser();

    chooser.setTitle(
            "Select Product Image"
    );

    chooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter(
                    "Image Files",
                    "*.png",
                    "*.jpg",
                    "*.jpeg",
                    "*.webp"
            )
    );

    File file =
            chooser.showOpenDialog(HomeStage.homeStage);

    if (file == null) {
        return;
    }

    ImageUploadController uploader =
            new ImageUploadController();

    String imageUrl =
            uploader.imageUpload(file);

    if (imageUrl == null
            || imageUrl.trim().isEmpty()) {

        showAlert(
                "Image Upload",
                "Selected image could not be uploaded."
        );

        return;
    }

    product.setImageUrl(imageUrl);

    if (productController.updateProduct(product)) {

        loadProducts();

        showAlert(
                "Image Updated",
                "Product image uploaded successfully."
        );

    } else {

        showAlert(
                "Image Update Failed",
                "Image was uploaded, but the product could not be updated in Firestore."
        );
    }
}

// =========================================================
// CREATE / EDIT PRODUCT
// =========================================================

private boolean canAddProduct() {

    if (Login.getCurrentUser() == null) {
        showLimitPopup("Login Required", "Please login again before adding a product.", false);
        return false;
    }

    String uid = Login.getCurrentUser().getUid();
    String brandName = currentBrandName();
    Subscription subscription = subscriptionController.getOrCreate(
            uid, brandName, null, "Brand");
    int currentCount = productController.getBrandProductCount(uid);
    int limit = subscriptionController.getBrandProductLimit(subscription);

    if (!subscriptionController.canCreateBrandProduct(subscription, currentCount)) {
        String message = currentCount >= limit
                ? "Your product limit is ended. You have used " + currentCount
                        + " of " + limit + " product slots."
                : "Your current subscription does not allow adding another product.";
        showLimitPopup("Product Limit Reached", message, true);
        return false;
    }
    return true;
}

private void showLimitPopup(String title, String message, boolean upgrade) {

    Dialog<ButtonType> dialog = new Dialog<>();
    dialog.setTitle(title);
    dialog.setHeaderText(null);

    ButtonType laterType = new ButtonType(
            upgrade ? "Maybe Later" : "Close",
            ButtonBar.ButtonData.CANCEL_CLOSE
    );

    ButtonType upgradeType = new ButtonType(
            "Upgrade to Premium",
            ButtonBar.ButtonData.OK_DONE
    );

    if (upgrade) {
        dialog.getDialogPane().getButtonTypes().addAll(laterType, upgradeType);
    } else {
        dialog.getDialogPane().getButtonTypes().add(laterType);
    }

    Label close = new Label("×");
    close.setStyle(
            "-fx-text-fill:#D8D8D8;" +
            "-fx-font-size:28px;" +
            "-fx-font-weight:bold;" +
            "-fx-cursor:hand;"
    );
    close.setOnMouseClicked(e -> dialog.close());

    StackPane iconBox = new StackPane();
    iconBox.setPrefSize(74, 74);
    iconBox.setMaxSize(74, 74);
    iconBox.setStyle(
            "-fx-background-color:#35131D;" +
            "-fx-border-color:#FF2452;" +
            "-fx-border-width:1px;" +
            "-fx-background-radius:16px;" +
            "-fx-border-radius:16px;"
    );

    Label icon = new Label("⚠");
    icon.setStyle(
            "-fx-text-fill:#FF3B62;" +
            "-fx-font-size:36px;" +
            "-fx-font-weight:bold;"
    );
    iconBox.getChildren().add(icon);

    Label planBadge = new Label("●  FREE PLAN");
    planBadge.setStyle(
            "-fx-text-fill:#E7E7E7;" +
            "-fx-font-size:12px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-color:#242B29;" +
            "-fx-border-color:#3C4541;" +
            "-fx-border-radius:14px;" +
            "-fx-background-radius:14px;" +
            "-fx-padding:6px 12px;"
    );

    Label heading = new Label(title);
    heading.setStyle(
            "-fx-text-fill:#FFFFFF;" +
            "-fx-font-size:23px;" +
            "-fx-font-weight:bold;"
    );

    Label body = new Label(
            upgrade
                    ? "You have reached the maximum number of products\nallowed on your current plan."
                    : message
    );
    body.setWrapText(true);
    body.setAlignment(Pos.CENTER);
    body.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
    body.setStyle(
            "-fx-text-fill:#D5D5D5;" +
            "-fx-font-size:15px;" +
            "-fx-line-spacing:3px;"
    );

    VBox usageCard = new VBox(12);
    usageCard.setPadding(new Insets(18, 16, 16, 16));
    usageCard.setStyle(
            "-fx-background-color:#171D1B;" +
            "-fx-border-color:#5A202D;" +
            "-fx-border-width:1px;" +
            "-fx-background-radius:14px;" +
            "-fx-border-radius:14px;"
    );

    HBox usageHeader = new HBox();
    usageHeader.setAlignment(Pos.CENTER_LEFT);
    Label usedLabel = new Label("PRODUCTS USED");
    usedLabel.setStyle(
            "-fx-text-fill:#C9C9C9;" +
            "-fx-font-size:13px;" +
            "-fx-font-weight:bold;"
    );
    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);
    Label countLabel = new Label("1 / 1 Max");
    countLabel.setStyle(
            "-fx-text-fill:#FF4D70;" +
            "-fx-font-size:16px;" +
            "-fx-font-weight:bold;"
    );
    usageHeader.getChildren().addAll(usedLabel, spacer, countLabel);

    ProgressBar progress = new ProgressBar(1.0);
    progress.setMaxWidth(Double.MAX_VALUE);
    progress.setPrefHeight(8);
    progress.setStyle(
            "-fx-accent:#FF2452;" +
            "-fx-control-inner-background:#343A38;"
    );

    Label info = new Label("ⓘ  Your Free plan allows only 1 product listing.");
    info.setWrapText(true);
    info.setStyle(
            "-fx-text-fill:#FF7892;" +
            "-fx-font-size:13px;" +
            "-fx-font-weight:bold;"
    );
    usageCard.getChildren().addAll(usageHeader, progress, info);

    Label upgradeInfo = new Label(
            "Upgrade your plan to add more products and unlock additional\n" +
            "business features including multi-region expeditions and verified\n" +
            "sponsor badges."
    );
    upgradeInfo.setWrapText(true);
    upgradeInfo.setAlignment(Pos.CENTER);
    upgradeInfo.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
    upgradeInfo.setStyle(
            "-fx-text-fill:#B7BDBA;" +
            "-fx-font-size:13px;" +
            "-fx-line-spacing:3px;"
    );

    VBox main = new VBox(16, iconBox, planBadge, heading, body, usageCard, upgradeInfo);
    main.setAlignment(Pos.CENTER);
    main.setPadding(new Insets(24, 28, 22, 28));
    main.setPrefWidth(520);
    main.setStyle("-fx-background-color:#101614;");

    BorderPane wrapper = new BorderPane(main);
    wrapper.setTop(close);
    BorderPane.setAlignment(close, Pos.TOP_RIGHT);
    BorderPane.setMargin(close, new Insets(8, 10, 0, 0));
    wrapper.setStyle(
            "-fx-background-color:#101614;" +
            "-fx-border-color:#29312E;" +
            "-fx-border-width:1px;" +
            "-fx-background-radius:16px;" +
            "-fx-border-radius:16px;"
    );

    dialog.getDialogPane().setContent(wrapper);
    dialog.getDialogPane().setStyle(
            "-fx-background-color:#101614;" +
            "-fx-padding:0;"
    );

    Button upgradeButton = null;
    if (upgrade) {
        upgradeButton = (Button) dialog.getDialogPane().lookupButton(upgradeType);
        upgradeButton.setStyle(
                "-fx-background-color:#FF2452;" +
                "-fx-text-fill:#FFFFFF;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10px;" +
                "-fx-padding:11px 22px;"
        );
    }

    Button laterButton = (Button) dialog.getDialogPane().lookupButton(laterType);
    laterButton.setStyle(
            "-fx-background-color:transparent;" +
            "-fx-text-fill:#D7DAD9;" +
            "-fx-font-size:14px;" +
            "-fx-border-color:#46504C;" +
            "-fx-border-radius:10px;" +
            "-fx-background-radius:10px;" +
            "-fx-padding:11px 22px;"
    );

    dialog.showAndWait();

    if (upgrade && dialog.getResult() == upgradeType) {
        HomeStage.homeStage.setScene(
                new BrandSubscriptionView().getBrandSubscriptionViewScene(
                        () -> HomeStage.homeStage.setScene(scene)
                )
        );
    }
}

private void showProductEditor(
        BrandProduct existing
) {

    boolean editing =
            existing != null;

    Dialog<ButtonType> dialog =
            new Dialog<>();

    dialog.setTitle(
            editing
                    ? "Edit Product"
                    : "Add New Product"
    );

    dialog.setHeaderText(
            editing
                    ? "Update product information"
                    : "Create a new product for the Traveler Marketplace"
    );

    ButtonType saveType =
            new ButtonType(
                    editing
                            ? "Save Changes"
                            : "Add Product",
                    ButtonBar.ButtonData.OK_DONE
            );

    dialog.getDialogPane()
            .getButtonTypes()
            .addAll(
                    saveType,
                    ButtonType.CANCEL
            );

    VBox form = new VBox(10);

    form.setPadding(
            new Insets(18)
    );

    TextField name = field(
            editing
                    ? safe(existing.getProductName())
                    : "",
            "Product Name"
    );

    TextField category = field(
            editing
                    ? safe(existing.getCategory())
                    : "",
            "Category"
    );

    TextField price = field(
            editing
                    ? String.valueOf(existing.getPrice())
                    : "",
            "Product Price"
    );

    TextField stock = field(
            editing
                    ? String.valueOf(existing.getStock())
                    : "",
            "Available Stock"
    );

    TextArea description =
            new TextArea(
                    editing
                            ? safe(existing.getDescription())
                            : ""
            );

    description.setPromptText(
            "Describe your product..."
    );

    description.setPrefRowCount(5);

    styleTextArea(description);

    Label imageSelection = label(
            editing && !safe(existing.getImageUrl()).isEmpty()
                    ? "Existing product image available"
                    : "No image selected",
            11,
            MUTED,
            false
    );

    final File[] selectedImage =
            new File[1];

    Button chooseImage =
            outlineButton("+ Select Product Image");

    chooseImage.setOnAction(
            e -> {

                FileChooser chooser =
                        new FileChooser();

                chooser.setTitle(
                        "Select Product Image"
                );

                chooser.getExtensionFilters().add(
                        new FileChooser.ExtensionFilter(
                                "Image Files",
                                "*.png",
                                "*.jpg",
                                "*.jpeg",
                                "*.webp"
                        )
                );

                File file =
                        chooser.showOpenDialog(
                                HomeStage.homeStage
                        );

                if (file != null) {

                    selectedImage[0] = file;

                    imageSelection.setText(
                            "Selected: " + file.getName()
                    );
                }
            }
    );

    form.getChildren().addAll(

            formLabel("Product Name"),
            name,

            formLabel("Category"),
            category,

            formLabel("Price"),
            price,

            formLabel("Available Stock"),
            stock,

            formLabel("Description"),
            description,

            formLabel("Product Image"),
            chooseImage,
            imageSelection
    );

    ScrollPane scroll =
            new ScrollPane(form);

    scroll.setFitToWidth(true);

    scroll.setPrefViewportHeight(560);

    dialog.getDialogPane()
            .setContent(scroll);

    dialog.getDialogPane().setStyle(
            "-fx-background-color:" +
                    CARD +
                    ";"
    );

    Button save =
            (Button) dialog.getDialogPane()
                    .lookupButton(saveType);

    save.setStyle(
            "-fx-background-color:" +
                    ORANGE +
                    ";" +
                    "-fx-text-fill:white;" +
                    "-fx-font-weight:bold;"
    );

    dialog.setResultConverter(
            button -> {

                if (button != saveType) {
                    return button;
                }

                if (name.getText().trim().isEmpty()) {

                    showAlert(
                            "Validation",
                            "Product name is required."
                    );

                    return null;
                }

                double productPrice;
                int productStock;

                try {

                    productPrice =
                            Double.parseDouble(
                                    price.getText().trim()
                            );

                    productStock =
                            Integer.parseInt(
                                    stock.getText().trim()
                            );

                } catch (NumberFormatException ex) {

                    showAlert(
                            "Validation",
                            "Price must be a valid number and stock must be a valid integer."
                    );

                    return null;
                }

                if (productPrice < 0
                        || productStock < 0) {

                    showAlert(
                            "Validation",
                            "Price and stock cannot be negative."
                    );

                    return null;
                }

                String imageUrl =
                        editing
                                ? safe(existing.getImageUrl())
                                : "";

                if (selectedImage[0] != null) {

                    ImageUploadController uploader =
                            new ImageUploadController();

                    String uploadedUrl =
                            uploader.imageUpload(
                                    selectedImage[0]
                            );

                    if (uploadedUrl == null
                            || uploadedUrl.trim().isEmpty()) {

                        showAlert(
                                "Image Upload Failed",
                                "Product image could not be uploaded."
                        );

                        return null;
                    }

                    imageUrl = uploadedUrl;
                }

                boolean success;

                if (editing) {

                    existing.setProductName(
                            name.getText().trim()
                    );

                    existing.setCategory(
                            category.getText().trim()
                    );

                    existing.setPrice(
                            productPrice
                    );

                    existing.setStock(
                            productStock
                    );

                    existing.setDescription(
                            description.getText().trim()
                    );

                    existing.setImageUrl(
                            imageUrl
                    );

                    success =
                            productController.updateProduct(
                                    existing
                            );

                } else {

                    if (Login.getCurrentUser() == null) {

                        showAlert(
                                "Login Required",
                                "Please login again before adding a product."
                        );

                        return null;
                    }

                    String brandUid =
                            Login.getCurrentUser().getUid();

                    String brandName =
                            currentBrandName();

                    success =
                            productController.createProduct(
                                    brandUid,
                                    brandName,
                                    name.getText().trim(),
                                    category.getText().trim(),
                                    productPrice,
                                    productStock,
                                    description.getText().trim(),
                                    imageUrl
                            );
                }

                if (!success) {

                    showAlert(
                            "Save Failed",
                            "The product could not be saved to Firestore."
                    );

                    return null;
                }

                loadProducts();

                showAlert(
                        editing
                                ? "Product Updated"
                                : "Product Added",
                        editing
                                ? "Product changes were saved successfully."
                                : "Product was added as a draft. Publish it to make it visible in the Traveler Marketplace."
                );

                return button;
            }
    );

    dialog.showAndWait();
}

// =========================================================
// PRODUCT DETAILS
// =========================================================

private void showProductDetails(
        BrandProduct product
) {

    Dialog<ButtonType> dialog =
            new Dialog<>();

    dialog.setTitle("Product Details");

    dialog.setHeaderText(
            safe(product.getProductName())
    );

    dialog.getDialogPane()
            .getButtonTypes()
            .add(ButtonType.CLOSE);

    VBox content = new VBox(12);

    content.setPadding(
            new Insets(20)
    );

    content.getChildren().addAll(

            detailRow(
                    "PRODUCT NAME",
                    safe(product.getProductName())
            ),

            detailRow(
                    "CATEGORY",
                    safe(product.getCategory())
            ),

            detailRow(
                    "PRICE",
                    "₹" + String.format(
                            "%,.2f",
                            product.getPrice()
                    )
            ),

            detailRow(
                    "AVAILABLE STOCK",
                    String.valueOf(product.getStock())
            ),

            detailRow(
                    "STATUS",
                    product.getStatus() == null
                            ? "Draft"
                            : product.getStatus().name()
            ),

            detailRow(
                    "DESCRIPTION",
                    safe(product.getDescription())
            )
    );

    dialog.getDialogPane()
            .setContent(content);

    dialog.getDialogPane().setStyle(
            "-fx-background-color:" +
                    CARD +
                    ";"
    );

    dialog.showAndWait();
}

// =========================================================
// DELETE PRODUCT
// =========================================================

private void deleteProduct(
        BrandProduct product
) {

    Alert alert =
            new Alert(
                    Alert.AlertType.CONFIRMATION
            );

    alert.setTitle(
            "Delete Product"
    );

    alert.setHeaderText(
            "Delete " +
                    safe(product.getProductName()) +
                    "?"
    );

    alert.setContentText(
            "This product will be removed from the brand product list and Traveler Marketplace."
    );

    if (alert.showAndWait()
            .orElse(ButtonType.CANCEL)
            == ButtonType.OK) {

        if (productController.deleteProduct(
                product.getProductId()
        )) {

            products.remove(product);

            updateStats();

            refreshProducts();

            showAlert(
                    "Product Deleted",
                    "Product was deleted successfully."
            );

        } else {

            showAlert(
                    "Delete Failed",
                    "Could not delete the product from Firestore."
            );
        }
    }
}

// =========================================================
// SUMMARY CARD
// =========================================================

private VBox summaryCard(
        String value,
        String title
) {

    VBox card = new VBox(5);

    card.setPadding(
            new Insets(16)
    );

    card.setPrefWidth(190);

    card.setStyle(
            "-fx-background-color:" +
                    CARD +
                    ";" +
                    "-fx-background-radius:14;" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:14;"
    );

    card.getChildren().addAll(

            label(
                    value,
                    22,
                    ORANGE,
                    true
            ),

            label(
                    title,
                    11,
                    MUTED,
                    false
            )
    );

    return card;
}

// =========================================================
// INFO ITEM
// =========================================================

private VBox infoItem(
        String icon,
        String value
) {

    VBox box = new VBox(3);

    box.getChildren().addAll(

            label(
                    icon,
                    13,
                    ORANGE,
                    false
            ),

            label(
                    value,
                    11,
                    TEXT,
                    false
            )
    );

    return box;
}

// =========================================================
// DETAIL ROW
// =========================================================

private VBox detailRow(
        String title,
        String value
) {

    VBox box = new VBox(3);

    box.setPadding(
            new Insets(8)
    );

    box.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-background-radius:9;"
    );

    box.getChildren().addAll(

            label(
                    title,
                    10,
                    MUTED,
                    true
            ),

            label(
                    value,
                    12,
                    WHITE,
                    false
            )
    );

    return box;
}

// =========================================================
// STATUS
// =========================================================

private Label statusLabel(
        ProductStatus status
) {

    String color;
    String text;

    if (status == ProductStatus.PUBLISHED) {

        color = GREEN;
        text = "Published";

    } else if (status == ProductStatus.UNPUBLISHED) {

        color = RED;
        text = "Unpublished";

    } else {

        color = ORANGE;
        text = "Draft";
    }

    Label label =
            new Label("● " + text);

    label.setStyle(
            "-fx-text-fill:" +
                    color +
                    ";" +
                    "-fx-font-size:10px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-padding:5 9;" +
                    "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-background-radius:20;"
    );

    return label;
}

// =========================================================
// FORM FIELD
// =========================================================

private TextField field(
        String value,
        String prompt
) {

    TextField field =
            new TextField(value);

    field.setPromptText(prompt);

    styleTextField(field);

    return field;
}

// =========================================================
// FORM LABEL
// =========================================================

private Label formLabel(
        String text
) {

    return label(
            text,
            10,
            MUTED,
            true
    );
}

// =========================================================
// BUTTONS
// =========================================================

private Button primaryButton(
        String text
) {

    Button button =
            new Button(text);

    button.setPrefHeight(40);

    button.setStyle(
            "-fx-background-color:" +
                    ORANGE +
                    ";" +
                    "-fx-text-fill:white;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:10;" +
                    "-fx-padding:8 15;" +
                    "-fx-cursor:hand;"
    );

    return button;
}

private Button outlineButton(
        String text
) {

    Button button =
            new Button(text);

    button.setPrefHeight(40);

    button.setStyle(
            "-fx-background-color:transparent;" +
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:10;" +
                    "-fx-background-radius:10;" +
                    "-fx-padding:8 13;" +
                    "-fx-cursor:hand;"
    );

    return button;
}

private Button dangerButton(
        String text
) {

    Button button =
            new Button(text);

    button.setPrefHeight(40);

    button.setStyle(
            "-fx-background-color:transparent;" +
                    "-fx-text-fill:" +
                    RED +
                    ";" +
                    "-fx-border-color:" +
                    RED +
                    ";" +
                    "-fx-border-radius:10;" +
                    "-fx-background-radius:10;" +
                    "-fx-padding:8 13;" +
                    "-fx-cursor:hand;"
    );

    return button;
}

// =========================================================
// TEXT FIELD STYLE
// =========================================================

private void styleTextField(
        TextField field
) {

    field.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-prompt-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:9;" +
                    "-fx-background-radius:9;" +
                    "-fx-padding:9;"
    );
}

private void styleTextArea(
        TextArea area
) {

    area.setStyle(
            "-fx-control-inner-background:" +
                    BG +
                    ";" +
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-prompt-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:9;" +
                    "-fx-background-radius:9;"
    );
}

// =========================================================
// COMBO STYLE
// =========================================================

private void styleComboBox(
        ComboBox<String> combo
) {

    combo.setStyle(
            "-fx-background-color:" +
                    BG +
                    ";" +
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:9;" +
                    "-fx-background-radius:9;"
    );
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
            new Label(
                    text == null
                            ? ""
                            : text
            );

    label.setWrapText(true);

    label.setStyle(
            "-fx-text-fill:" +
                    color +
                    ";" +
                    "-fx-font-size:" +
                    size +
                    "px;" +
                    "-fx-font-weight:" +
                    (bold
                            ? "bold"
                            : "normal") +
                    ";"
    );

    return label;
}

// =========================================================
// IMAGE BACKGROUND
// =========================================================

private String imageBackground(
        String name
) {

    int hash =
            Math.abs(
                    (name == null
                            ? "Product"
                            : name)
                            .hashCode()
            );

    String[] backgrounds = {
            "#173B35",
            "#263C52",
            "#3A2E21",
            "#243B2A",
            "#302746"
    };

    return backgrounds[
            hash % backgrounds.length
    ];
}

// =========================================================
// SAFE STRING
// =========================================================

private String safe(
        String value
) {

    return value == null
            ? ""
            : value;
}

// =========================================================
// CURRENT BRAND NAME
// =========================================================

private String currentBrandName() {

    if (Login.getCurrentUser() == null) {
        return "";
    }

    return safe(
            Login.getCurrentUser()
                    .getDisplayName()
    );
}

// =========================================================
// COUNT STATUS
// =========================================================

private int countStatus(
        String status
) {

    ProductStatus target;

    try {

        target =
                ProductStatus.valueOf(
                        status.toUpperCase()
                );

    } catch (Exception e) {

        return 0;
    }

    int count = 0;

    for (BrandProduct product : products) {

        if (product.getStatus() == target) {
            count++;
        }
    }

    return count;
}

// =========================================================
// ALERT
// =========================================================

private void showAlert(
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

// =========================================================
// NAVIGATION
// =========================================================

private void navigate(
        String key
) {

    switch (key) {

        case "Dashboard":

            HomeStage.homeStage.setScene(
                    new BrandDashboard()
                            .getBrandDashboardScene(
                                    () -> HomeStage.homeStage.setScene(scene)
                            )
            );

            break;

        case "Products":

            HomeStage.homeStage.setScene(
                    getBrandProductsViewScene(
                            () -> HomeStage.homeStage.setScene(scene)
                    )
            );

            break;


        
            case "Explore Organizer & Partner":

                HomeStage.homeStage.setScene(
                        new BrandExploreOrganizersPartners()
                                .getBrandExploreScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;
                 



        case "Chat":

            HomeStage.homeStage.setScene(
                    new BrandChatView()
                            .getBrandChatViewScene(
                                    () -> HomeStage.homeStage.setScene(scene)
                            )
            );

            break;

        case "Profile":

            HomeStage.homeStage.setScene(
                    new BrandProfileView()
                            .getBrandProfileViewScene(
                                    () -> HomeStage.homeStage.setScene(scene)
                            )
            );

            break;

    case "Notification":

                HomeStage.homeStage.setScene(
                        new BrandNotificationView()
                                .getBrandNotificationViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;
                    case "Subscription":

                HomeStage.homeStage.setScene(
                        new BrandSubscriptionView()
                                .getBrandSubscriptionViewScene(
                                        () -> HomeStage.homeStage.setScene(scene)
                                )
                );

                break;    

        case "Support":

            HomeStage.homeStage.setScene(
                    new BrandSupportView()
                            .getSupportViewScene(
                                    () -> HomeStage.homeStage.setScene(scene)
                            )
            );

            break;

        case "Logout":

            Login.logout();

            break;

        default:
            break;
    }
}

// =========================================================
// BACK
// =========================================================

public void back(
        Runnable callBackScene
) {

    if (callBackScene != null) {
        callBackScene.run();
    }
}

}
