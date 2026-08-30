package com.yatracoders.view.brand;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class BrandProductsCampaignsView {

    private Scene scene;

    // =========================================================
    // DATA
    // =========================================================

    private static final List<Product> products =
            new ArrayList<>();

    private static final List<Campaign> campaigns =
            new ArrayList<>();

    private VBox itemContainer;

    private HBox summaryContainer;

    private TextField searchField;

    private ComboBox<String> statusFilter;

    private String activeSection =
            "Products";

    private Button productsTab;

    private Button campaignsTab;

    // =========================================================
    // COLORS
    // =========================================================

    private static final String BG =
            Sidebar.BG;

    private static final String CARD =
            Sidebar.CARD;

    private static final String BORDER =
            Sidebar.BORDER;

    private static final String WHITE =
            Sidebar.WHITE;

    private static final String TEXT =
            Sidebar.TEXT;

    private static final String MUTED =
            Sidebar.MUTED;

    private static final String ORANGE =
            Sidebar.ORANGE;

    private static final String GREEN =
            "#39E86A";

    private static final String RED =
            "#FF4D4D";

    private static final String BLUE =
            "#4D9DFF";

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getBrandProductsCampaignsViewScene(
            Runnable callback
    ) {

        initializeProducts();
        initializeCampaigns();

        Sidebar.SceneHolder holder =
                new Sidebar.SceneHolder();

        holder.setNavigator(
                this::navigate
        );

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                        BG +
                        ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        root.setLeft(
                new Sidebar()
                        .createSidebar(
                                holder,
                                "Brand",
                                "Products & Campaigns"
                        )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "Products & Campaigns",
                                "Manage marketplace products and collaboration campaigns"
                        )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        VBox content =
                createContent();

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setFitToHeight(
                false
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setPannable(
                true
        );

        scroll.setStyle(
                "-fx-background-color:" +
                        BG +
                        ";" +
                        "-fx-background:" +
                        BG +
                        ";" +
                        "-fx-border-color:transparent;"
        );

        root.setCenter(
                scroll
        );

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    }

    // =========================================================
    // INITIAL PRODUCTS
    // =========================================================

    private void initializeProducts() {

        if (!products.isEmpty()) {
            return;
        }

        Product backpack =
                new Product(
                        "YatraSetu Adventure Backpack",
                        "Travel Gear",
                        2499,
                        50,
                        18,
                        "Published",
                        "Premium 45L waterproof adventure backpack designed for treks, tours and outdoor travel.",
                        "Waterproof\n45L Capacity\nLaptop Compartment\nRain Cover",
                        "All India",
                        "Adventure Equipment"
                );

        backpack.imageFiles.add(null);
        backpack.imageFiles.add(null);
        backpack.imageFiles.add(null);

        Product bottle =
                new Product(
                        "Insulated Trekking Bottle",
                        "Outdoor Essentials",
                        899,
                        100,
                        42,
                        "Published",
                        "Durable insulated bottle suitable for trekking, camping and long outdoor journeys.",
                        "Hot & Cold Insulation\nLeak Proof\nSteel Body",
                        "All India",
                        "Travel Accessories"
                );

        bottle.imageFiles.add(null);
        bottle.imageFiles.add(null);

        Product jacket =
                new Product(
                        "Explorer Windproof Jacket",
                        "Apparel",
                        3499,
                        40,
                        0,
                        "Draft",
                        "Premium outdoor jacket for travelers and adventure enthusiasts.",
                        "Windproof\nLightweight\nMultiple Pockets",
                        "India",
                        "Adventure Apparel"
                );

        jacket.imageFiles.add(null);
        jacket.imageFiles.add(null);

        products.add(
                backpack
        );

        products.add(
                bottle
        );

        products.add(
                jacket
        );
    }

    // =========================================================
    // INITIAL CAMPAIGNS
    // =========================================================

    private void initializeCampaigns() {

        if (!campaigns.isEmpty()) {
            return;
        }

        Campaign mountainCampaign =
                new Campaign(
                        "Monsoon Adventure Campaign",
                        "Brand Collaboration",
                        "Pune, Maharashtra",
                        "01 Jun 2026 - 31 Aug 2026",
                        75000,
                        12,
                        4,
                        "Published",
                        "Organizer",
                        "Promote our adventure collection through monsoon treks and curated outdoor experiences.",
                        "Content Collaboration\nBrand Promotion\nSocial Media Coverage\nProduct Visibility",
                        "Maharashtra",
                        "Outdoor Adventure"
                );

        mountainCampaign.imageFiles.add(null);
        mountainCampaign.imageFiles.add(null);

        Campaign travelCampaign =
                new Campaign(
                        "Travel Partner Product Promotion",
                        "Product Promotion",
                        "Mumbai, Maharashtra",
                        "01 Sep 2026 - 30 Sep 2026",
                        50000,
                        8,
                        2,
                        "Published",
                        "Partner",
                        "Collaborate with travel service partners to promote premium outdoor products.",
                        "Product Placement\nDigital Promotion\nCampaign Report",
                        "India",
                        "Travel Services"
                );

        travelCampaign.imageFiles.add(null);
        travelCampaign.imageFiles.add(null);
        travelCampaign.imageFiles.add(null);

        Campaign winterCampaign =
                new Campaign(
                        "Winter Explorer Campaign",
                        "Seasonal Campaign",
                        "Pan India",
                        "15 Oct 2026 - 15 Dec 2026",
                        100000,
                        20,
                        0,
                        "Draft",
                        "Organizer & Partner",
                        "Looking for organizers and travel partners for a winter adventure brand campaign.",
                        "Campaign Collaboration\nBrand Assets\nMarketing Support",
                        "India",
                        "Winter Adventure"
                );

        winterCampaign.imageFiles.add(null);

        campaigns.add(
                mountainCampaign
        );

        campaigns.add(
                travelCampaign
        );

        campaigns.add(
                winterCampaign
        );
    }

    // =========================================================
    // CONTENT
    // =========================================================

    private VBox createContent() {

        VBox content =
                new VBox(18);

        content.setPadding(
                new Insets(
                        24,
                        28,
                        40,
                        28
                )
        );

        content.setFillWidth(
                true
        );

        content.setStyle(
                "-fx-background-color:" +
                        BG +
                        ";"
        );

        HBox header =
                new HBox(15);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox heading =
                new VBox(5);

        heading.getChildren().addAll(

                label(
                        "Products & Campaigns",
                        27,
                        WHITE,
                        true
                ),

                label(
                        "Keep your marketplace products and collaboration campaigns separately managed",
                        12,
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

        Button addButton =
                primaryButton(
                        "+ Add Product"
                );

        addButton.setOnAction(
                e -> {

                    if (
                            "Products".equals(
                                    activeSection
                            )
                    ) {

                        showProductEditor(
                                null
                        );

                    } else {

                        showCampaignEditor(
                                null
                        );
                    }
                }
        );

        // =====================================================
        // TABS
        // =====================================================

        productsTab =
                tabButton(
                        "Products"
                );

        campaignsTab =
                tabButton(
                        "Campaigns"
                );

        productsTab.setOnAction(
                e -> {

                    activeSection =
                            "Products";

                    addButton.setText(
                            "+ Add Product"
                    );

                    updateTabs();
                    refreshAll();
                }
        );

        campaignsTab.setOnAction(
                e -> {

                    activeSection =
                            "Campaigns";

                    addButton.setText(
                            "+ Add Campaign"
                    );

                    updateTabs();
                    refreshAll();
                }
        );

        HBox tabs =
                new HBox(8);

        tabs.setAlignment(
                Pos.CENTER_LEFT
        );

        tabs.getChildren().addAll(
                productsTab,
                campaignsTab
        );

        header.getChildren().addAll(
                heading,
                spacer,
                tabs,
                addButton
        );

        // =====================================================
        // SUMMARY
        // =====================================================

        summaryContainer =
                new HBox(12);

        // =====================================================
        // FILTERS
        // =====================================================

        HBox filters =
                new HBox(10);

        filters.setAlignment(
                Pos.CENTER_LEFT
        );

        searchField =
                new TextField();

        searchField.setPromptText(
                "Search products..."
        );

        searchField.setPrefWidth(
                350
        );

        styleTextField(
                searchField
        );

        searchField.textProperty()
                .addListener(
                        (
                                obs,
                                oldValue,
                                newValue
                        ) ->
                                refreshItems()
                );

        statusFilter =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "All",
                                "Published",
                                "Draft",
                                "Unpublished"
                        )
                );

        statusFilter.setValue(
                "All"
        );

        statusFilter.setPrefWidth(
                170
        );

        styleComboBox(
                statusFilter
        );

        statusFilter.valueProperty()
                .addListener(
                        (
                                obs,
                                oldValue,
                                newValue
                        ) ->
                                refreshItems()
                );

        Button refresh =
                outlineButton(
                        "↻ Refresh"
                );

        refresh.setOnAction(
                e -> refreshAll()
        );

        filters.getChildren().addAll(
                searchField,
                statusFilter,
                refresh
        );

        // =====================================================
        // ITEMS
        // =====================================================

        itemContainer =
                new VBox(16);

        content.getChildren().addAll(
                header,
                summaryContainer,
                filters,
                itemContainer
        );

        updateTabs();
        refreshAll();

        return content;
    }

    // =========================================================
    // UPDATE TABS
    // =========================================================

    private void updateTabs() {

        if (productsTab == null
                || campaignsTab == null) {

            return;
        }

        boolean productActive =
                "Products".equals(
                        activeSection
                );

        productsTab.setStyle(
                productActive
                        ? activeTabStyle()
                        : inactiveTabStyle()
        );

        campaignsTab.setStyle(
                !productActive
                        ? activeTabStyle()
                        : inactiveTabStyle()
        );

        if (searchField != null) {

            searchField.setPromptText(
                    productActive
                            ? "Search products..."
                            : "Search campaigns..."
            );
        }
    }

    // =========================================================
    // REFRESH ALL
    // =========================================================

    private void refreshAll() {

        refreshSummary();
        refreshItems();
    }

    // =========================================================
    // REFRESH SUMMARY
    // =========================================================

    private void refreshSummary() {

        if (summaryContainer == null) {
            return;
        }

        summaryContainer.getChildren().clear();

        if (
                "Products".equals(
                        activeSection
                )
        ) {

            summaryContainer.getChildren().addAll(

                    summaryCard(
                            String.valueOf(
                                    products.size()
                            ),
                            "Total Products"
                    ),

                    summaryCard(
                            String.valueOf(
                                    countProductStatus(
                                            "Published"
                                    )
                            ),
                            "Published"
                    ),

                    summaryCard(
                            String.valueOf(
                                    countProductStatus(
                                            "Draft"
                                    )
                            ),
                            "Draft"
                    ),

                    summaryCard(
                            String.valueOf(
                                    getTotalProductOrders()
                            ),
                            "Current Orders"
                    )
            );

        } else {

            summaryContainer.getChildren().addAll(

                    summaryCard(
                            String.valueOf(
                                    campaigns.size()
                            ),
                            "Total Campaigns"
                    ),

                    summaryCard(
                            String.valueOf(
                                    countCampaignStatus(
                                            "Published"
                                    )
                            ),
                            "Published"
                    ),

                    summaryCard(
                            String.valueOf(
                                    countCampaignStatus(
                                            "Draft"
                                    )
                            ),
                            "Draft"
                    ),

                    summaryCard(
                            String.valueOf(
                                    getTotalCampaignResponses()
                            ),
                            "Active Responses"
                    )
            );
        }

        for (
                Node node :
                summaryContainer.getChildren()
        ) {

            HBox.setHgrow(
                    node,
                    Priority.ALWAYS
            );

            if (
                    node instanceof Region
            ) {

                ((Region) node)
                        .setMaxWidth(
                                Double.MAX_VALUE
                        );
            }
        }
    }

    // =========================================================
    // REFRESH ITEMS
    // =========================================================

    private void refreshItems() {

        if (itemContainer == null) {
            return;
        }

        itemContainer.getChildren().clear();

        String search =
                searchField == null
                        ? ""
                        : searchField
                        .getText()
                        .trim()
                        .toLowerCase();

        String filter =
                statusFilter == null
                        ? "All"
                        : statusFilter.getValue();

        boolean found =
                false;

        if (
                "Products".equals(
                        activeSection
                )
        ) {

            for (
                    Product product :
                    products
            ) {

                boolean searchMatch =
                        search.isEmpty()
                                ||
                                product.name
                                        .toLowerCase()
                                        .contains(
                                                search
                                        )
                                ||
                                product.category
                                        .toLowerCase()
                                        .contains(
                                                search
                                        )
                                ||
                                product.productType
                                        .toLowerCase()
                                        .contains(
                                                search
                                        );

                boolean statusMatch =
                        "All".equals(
                                filter
                        )
                                ||
                                product.status.equals(
                                        filter
                                );

                if (
                        searchMatch
                                &&
                                statusMatch
                ) {

                    itemContainer
                            .getChildren()
                            .add(
                                    createProductCard(
                                            product
                                    )
                            );

                    found =
                            true;
                }
            }

        } else {

            for (
                    Campaign campaign :
                    campaigns
            ) {

                boolean searchMatch =
                        search.isEmpty()
                                ||
                                campaign.name
                                        .toLowerCase()
                                        .contains(
                                                search
                                        )
                                ||
                                campaign.category
                                        .toLowerCase()
                                        .contains(
                                                search
                                        )
                                ||
                                campaign.targetAudience
                                        .toLowerCase()
                                        .contains(
                                                search
                                        )
                                ||
                                campaign.location
                                        .toLowerCase()
                                        .contains(
                                                search
                                        );

                boolean statusMatch =
                        "All".equals(
                                filter
                        )
                                ||
                                campaign.status.equals(
                                        filter
                                );

                if (
                        searchMatch
                                &&
                                statusMatch
                ) {

                    itemContainer
                            .getChildren()
                            .add(
                                    createCampaignCard(
                                            campaign
                                    )
                            );

                    found =
                            true;
                }
            }
        }

        if (!found) {

            VBox empty =
                    card();

            empty.setAlignment(
                    Pos.CENTER
            );

            empty.setPadding(
                    new Insets(45)
            );

            empty.getChildren().addAll(

                    label(
                            "No " +
                                    activeSection.toLowerCase() +
                                    " found",
                            18,
                            WHITE,
                            true
                    ),

                    label(
                            "Try another search, change the filter or create a new item.",
                            12,
                            MUTED,
                            false
                    )
            );

            itemContainer.getChildren().add(
                    empty
            );
        }
    }

    // =========================================================
    // PRODUCT CARD
    // =========================================================

    private VBox createProductCard(
            Product product
    ) {

        VBox card =
                createMainCard();

        HBox top =
                new HBox(18);

        top.setPadding(
                new Insets(16)
        );

        ImageCarousel carousel =
                new ImageCarousel(
                        product.name,
                        product.category,
                        product.imageFiles
                );

        VBox details =
                new VBox(8);

        HBox.setHgrow(
                details,
                Priority.ALWAYS
        );

        HBox titleRow =
                new HBox(10);

        titleRow.setAlignment(
                Pos.CENTER_LEFT
        );

        Label title =
                label(
                        product.name,
                        20,
                        WHITE,
                        true
                );

        HBox.setHgrow(
                title,
                Priority.ALWAYS
        );

        titleRow.getChildren().addAll(
                title,
                statusLabel(
                        product.status
                )
        );

        Label category =
                label(
                        "Category: " +
                                product.category,
                        12,
                        ORANGE,
                        true
                );

        HBox info =
                new HBox(20);

        info.getChildren().addAll(

                infoItem(
                        "📦",
                        product.currentOrders +
                                "/" +
                                product.stock +
                                " orders"
                ),

                infoItem(
                        "🛒",
                        product.stock +
                                " stock"
                ),

                infoItem(
                        "🌍",
                        product.availabilityArea
                )
        );

        Label price =
                label(
                        "₹" +
                                String.format(
                                        "%,d",
                                        product.price
                                ),
                        17,
                        ORANGE,
                        true
                );

        Label type =
                label(
                        "Product Type: " +
                                product.productType,
                        11,
                        TEXT,
                        false
                );

        Label description =
                label(
                        product.description,
                        11,
                        MUTED,
                        false
                );

        details.getChildren().addAll(
                titleRow,
                category,
                info,
                price,
                type,
                description
        );

        top.getChildren().addAll(
                carousel,
                details
        );

        card.getChildren().add(
                top
        );

        HBox actions =
                createActionBar();

        Button view =
                outlineButton(
                        "View Details"
                );

        view.setOnAction(
                e ->
                        showProductDetails(
                                product
                        )
        );

        Button edit =
                outlineButton(
                        "Edit"
                );

        edit.setOnAction(
                e ->
                        showProductEditor(
                                product
                        )
        );

        Button manage =
                outlineButton(
                        "Manage"
                );

        manage.setOnAction(
                e ->
                        showManageProduct(
                                product
                        )
        );

        Button publish =
                primaryButton(
                        "Published".equals(
                                product.status
                        )
                                ? "Unpublish"
                                : "Publish"
                );

        publish.setOnAction(
                e -> {

                    product.status =
                            "Published".equals(
                                    product.status
                            )
                                    ? "Unpublished"
                                    : "Published";

                    refreshAll();
                }
        );

        Button delete =
                dangerButton(
                        "Delete"
                );

        delete.setOnAction(
                e ->
                        deleteProduct(
                                product
                        )
        );

        actions.getChildren().addAll(
                view,
                edit,
                manage,
                publish,
                delete
        );

        card.getChildren().add(
                actions
        );

        return card;
    }

    // =========================================================
    // CAMPAIGN CARD
    // =========================================================

    private VBox createCampaignCard(
            Campaign campaign
    ) {

        VBox card =
                createMainCard();

        HBox top =
                new HBox(18);

        top.setPadding(
                new Insets(16)
        );

        ImageCarousel carousel =
                new ImageCarousel(
                        campaign.name,
                        campaign.category,
                        campaign.imageFiles
                );

        VBox details =
                new VBox(8);

        HBox.setHgrow(
                details,
                Priority.ALWAYS
        );

        HBox titleRow =
                new HBox(10);

        titleRow.setAlignment(
                Pos.CENTER_LEFT
        );

        Label title =
                label(
                        campaign.name,
                        20,
                        WHITE,
                        true
                );

        HBox.setHgrow(
                title,
                Priority.ALWAYS
        );

        titleRow.getChildren().addAll(
                title,
                statusLabel(
                        campaign.status
                )
        );

        Label category =
                label(
                        "Campaign Type: " +
                                campaign.category,
                        12,
                        ORANGE,
                        true
                );

        Label target =
                label(
                        "Visible to: " +
                                campaign.targetAudience,
                        12,
                        BLUE,
                        true
                );

        HBox info =
                new HBox(20);

        info.getChildren().addAll(

                infoItem(
                        "📍",
                        campaign.location
                ),

                infoItem(
                        "🗓",
                        campaign.duration
                ),

                infoItem(
                        "👥",
                        campaign.currentResponses +
                                "/" +
                                campaign.maxResponses +
                                " responses"
                )
        );

        Label budget =
                label(
                        "Campaign Budget: ₹" +
                                String.format(
                                        "%,d",
                                        campaign.budget
                                ),
                        16,
                        ORANGE,
                        true
                );

        Label campaignArea =
                label(
                        "Campaign Area: " +
                                campaign.campaignArea,
                        11,
                        TEXT,
                        false
                );

        Label campaignType =
                label(
                        "Focus: " +
                                campaign.campaignType,
                        11,
                        TEXT,
                        false
                );

        Label description =
                label(
                        campaign.description,
                        11,
                        MUTED,
                        false
                );

        details.getChildren().addAll(
                titleRow,
                category,
                target,
                info,
                budget,
                campaignArea,
                campaignType,
                description
        );

        top.getChildren().addAll(
                carousel,
                details
        );

        card.getChildren().add(
                top
        );

        HBox actions =
                createActionBar();

        Button view =
                outlineButton(
                        "View Details"
                );

        view.setOnAction(
                e ->
                        showCampaignDetails(
                                campaign
                        )
        );

        Button edit =
                outlineButton(
                        "Edit"
                );

        edit.setOnAction(
                e ->
                        showCampaignEditor(
                                campaign
                        )
        );

        Button manage =
                outlineButton(
                        "Manage"
                );

        manage.setOnAction(
                e ->
                        showManageCampaign(
                                campaign
                        )
        );

        Button publish =
                primaryButton(
                        "Published".equals(
                                campaign.status
                        )
                                ? "Unpublish"
                                : "Publish"
                );

        publish.setOnAction(
                e -> {

                    campaign.status =
                            "Published".equals(
                                    campaign.status
                            )
                                    ? "Unpublished"
                                    : "Published";

                    refreshAll();
                }
        );

        Button delete =
                dangerButton(
                        "Delete"
                );

        delete.setOnAction(
                e ->
                        deleteCampaign(
                                campaign
                        )
        );

        actions.getChildren().addAll(
                view,
                edit,
                manage,
                publish,
                delete
        );

        card.getChildren().add(
                actions
        );

        return card;
    }

    // =========================================================
    // PRODUCT EDITOR
    // =========================================================

    private void showProductEditor(
            Product existing
    ) {

        boolean editing =
                existing != null;

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                editing
                        ? "Edit Product"
                        : "Create Product"
        );

        ButtonType saveType =
                new ButtonType(
                        editing
                                ? "Save Changes"
                                : "Create Product",
                        ButtonBar.ButtonData.OK_DONE
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        saveType,
                        ButtonType.CANCEL
                );

        VBox form =
                new VBox(10);

        form.setPadding(
                new Insets(18)
        );

        TextField name =
                field(
                        editing
                                ? existing.name
                                : "",
                        "Product Name"
                );

        ComboBox<String> category =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "Travel Gear",
                                "Outdoor Essentials",
                                "Apparel",
                                "Accessories",
                                "Safety Equipment",
                                "Camping Gear",
                                "Other"
                        )
                );

        category.setValue(
                editing
                        ? existing.category
                        : "Travel Gear"
        );

        styleComboBox(
                category
        );

        category.setMaxWidth(
                Double.MAX_VALUE
        );

        TextField price =
                field(
                        editing
                                ? String.valueOf(
                                existing.price
                        )
                                : "",
                        "Product Price"
                );

        TextField stock =
                field(
                        editing
                                ? String.valueOf(
                                existing.stock
                        )
                                : "",
                        "Available Stock"
                );

        TextField availability =
                field(
                        editing
                                ? existing.availabilityArea
                                : "",
                        "Availability Area"
                );

        TextField productType =
                field(
                        editing
                                ? existing.productType
                                : "",
                        "Product Type"
                );

        TextArea description =
                textArea(
                        editing
                                ? existing.description
                                : "",
                        "Describe your product...",
                        4
                );

        TextArea features =
                textArea(
                        editing
                                ? existing.features
                                : "",
                        "Add each product feature on a new line",
                        5
                );

        form.getChildren().addAll(

                sectionLabel(
                        "PRODUCT INFORMATION"
                ),

                formLabel(
                        "Product Name"
                ),

                name,

                formLabel(
                        "Product Category"
                ),

                category,

                sectionLabel(
                        "PRICING & INVENTORY"
                ),

                formLabel(
                        "Product Price"
                ),

                price,

                formLabel(
                        "Available Stock"
                ),

                stock,

                sectionLabel(
                        "PRODUCT AVAILABILITY"
                ),

                formLabel(
                        "Availability Area"
                ),

                availability,

                formLabel(
                        "Product Type"
                ),

                productType,

                sectionLabel(
                        "PRODUCT DETAILS"
                ),

                formLabel(
                        "Description"
                ),

                description,

                formLabel(
                        "Features"
                ),

                features
        );

        showEditorDialog(
                dialog,
                form,
                saveType,
                () -> {

                    if (
                            name.getText()
                                    .trim()
                                    .isEmpty()
                            ||
                            price.getText()
                                    .trim()
                                    .isEmpty()
                            ||
                            stock.getText()
                                    .trim()
                                    .isEmpty()
                    ) {

                        showError(
                                "Product name, price and stock are required."
                        );

                        return false;
                    }

                    int productPrice =
                            parseInt(
                                    price.getText(),
                                    -1
                            );

                    int productStock =
                            parseInt(
                                    stock.getText(),
                                    -1
                            );

                    if (
                            productPrice < 0
                            ||
                            productStock < 0
                    ) {

                        showError(
                                "Please enter valid numeric values."
                        );

                        return false;
                    }

                    if (editing) {

                        existing.name =
                                name.getText()
                                        .trim();

                        existing.category =
                                category.getValue();

                        existing.price =
                                productPrice;

                        existing.stock =
                                productStock;

                        existing.availabilityArea =
                                availability.getText()
                                        .trim();

                        existing.productType =
                                productType.getText()
                                        .trim();

                        existing.description =
                                description.getText()
                                        .trim();

                        existing.features =
                                features.getText()
                                        .trim();

                        if (
                                existing.currentOrders >
                                        existing.stock
                        ) {

                            existing.currentOrders =
                                    existing.stock;
                        }

                    } else {

                        Product product =
                                new Product(
                                        name.getText()
                                                .trim(),
                                        category.getValue(),
                                        productPrice,
                                        productStock,
                                        0,
                                        "Draft",
                                        description.getText()
                                                .trim(),
                                        features.getText()
                                                .trim(),
                                        availability.getText()
                                                .trim(),
                                        productType.getText()
                                                .trim()
                                );

                        products.add(
                                product
                        );
                    }

                    refreshAll();

                    return true;
                }
        );
    }

    // =========================================================
    // CAMPAIGN EDITOR
    // =========================================================

    private void showCampaignEditor(
            Campaign existing
    ) {

        boolean editing =
                existing != null;

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                editing
                        ? "Edit Campaign"
                        : "Create Campaign"
        );

        ButtonType saveType =
                new ButtonType(
                        editing
                                ? "Save Changes"
                                : "Create Campaign",
                        ButtonBar.ButtonData.OK_DONE
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        saveType,
                        ButtonType.CANCEL
                );

        VBox form =
                new VBox(10);

        form.setPadding(
                new Insets(18)
        );

        TextField name =
                field(
                        editing
                                ? existing.name
                                : "",
                        "Campaign Name"
                );

        ComboBox<String> category =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "Brand Collaboration",
                                "Product Promotion",
                                "Seasonal Campaign",
                                "Event Sponsorship",
                                "Influencer Campaign",
                                "Adventure Campaign",
                                "Other"
                        )
                );

        category.setValue(
                editing
                        ? existing.category
                        : "Brand Collaboration"
        );

        styleComboBox(
                category
        );

        category.setMaxWidth(
                Double.MAX_VALUE
        );

        ComboBox<String> targetAudience =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "Organizer",
                                "Partner",
                                "Organizer & Partner"
                        )
                );

        targetAudience.setValue(
                editing
                        ? existing.targetAudience
                        : "Organizer"
        );

        styleComboBox(
                targetAudience
        );

        targetAudience.setMaxWidth(
                Double.MAX_VALUE
        );

        TextField location =
                field(
                        editing
                                ? existing.location
                                : "",
                        "Campaign Location"
                );

        TextField duration =
                field(
                        editing
                                ? existing.duration
                                : "",
                        "Campaign Duration"
                );

        TextField budget =
                field(
                        editing
                                ? String.valueOf(
                                existing.budget
                        )
                                : "",
                        "Campaign Budget"
                );

        TextField maxResponses =
                field(
                        editing
                                ? String.valueOf(
                                existing.maxResponses
                        )
                                : "",
                        "Maximum Responses"
                );

        TextField campaignArea =
                field(
                        editing
                                ? existing.campaignArea
                                : "",
                        "Campaign Area"
                );

        TextField campaignType =
                field(
                        editing
                                ? existing.campaignType
                                : "",
                        "Campaign Focus"
                );

        TextArea description =
                textArea(
                        editing
                                ? existing.description
                                : "",
                        "Describe your campaign...",
                        4
                );

        TextArea benefits =
                textArea(
                        editing
                                ? existing.benefits
                                : "",
                        "Add each benefit on a new line",
                        5
                );

        form.getChildren().addAll(

                sectionLabel(
                        "CAMPAIGN INFORMATION"
                ),

                formLabel(
                        "Campaign Name"
                ),

                name,

                formLabel(
                        "Campaign Category"
                ),

                category,

                formLabel(
                        "Visible To"
                ),

                targetAudience,

                formLabel(
                        "Location"
                ),

                location,

                formLabel(
                        "Duration"
                ),

                duration,

                sectionLabel(
                        "CAMPAIGN CAPACITY & BUDGET"
                ),

                formLabel(
                        "Campaign Budget"
                ),

                budget,

                formLabel(
                        "Maximum Responses"
                ),

                maxResponses,

                sectionLabel(
                        "CAMPAIGN DETAILS"
                ),

                formLabel(
                        "Campaign Area"
                ),

                campaignArea,

                formLabel(
                        "Campaign Focus"
                ),

                campaignType,

                formLabel(
                        "Description"
                ),

                description,

                formLabel(
                        "Benefits / Deliverables"
                ),

                benefits
        );

        showEditorDialog(
                dialog,
                form,
                saveType,
                () -> {

                    if (
                            name.getText()
                                    .trim()
                                    .isEmpty()
                            ||
                            budget.getText()
                                    .trim()
                                    .isEmpty()
                    ) {

                        showError(
                                "Campaign name and budget are required."
                        );

                        return false;
                    }

                    int campaignBudget =
                            parseInt(
                                    budget.getText(),
                                    -1
                            );

                    int responses =
                            parseInt(
                                    maxResponses.getText(),
                                    10
                            );

                    if (
                            campaignBudget < 0
                            ||
                            responses <= 0
                    ) {

                        showError(
                                "Please enter valid budget and response values."
                        );

                        return false;
                    }

                    if (editing) {

                        existing.name =
                                name.getText()
                                        .trim();

                        existing.category =
                                category.getValue();

                        existing.targetAudience =
                                targetAudience.getValue();

                        existing.location =
                                location.getText()
                                        .trim();

                        existing.duration =
                                duration.getText()
                                        .trim();

                        existing.budget =
                                campaignBudget;

                        existing.maxResponses =
                                responses;

                        existing.campaignArea =
                                campaignArea.getText()
                                        .trim();

                        existing.campaignType =
                                campaignType.getText()
                                        .trim();

                        existing.description =
                                description.getText()
                                        .trim();

                        existing.benefits =
                                benefits.getText()
                                        .trim();

                    } else {

                        Campaign campaign =
                                new Campaign(
                                        name.getText()
                                                .trim(),
                                        category.getValue(),
                                        location.getText()
                                                .trim(),
                                        duration.getText()
                                                .trim(),
                                        campaignBudget,
                                        responses,
                                        0,
                                        "Draft",
                                        targetAudience.getValue(),
                                        description.getText()
                                                .trim(),
                                        benefits.getText()
                                                .trim(),
                                        campaignArea.getText()
                                                .trim(),
                                        campaignType.getText()
                                                .trim()
                                );

                        campaigns.add(
                                campaign
                        );
                    }

                    refreshAll();

                    return true;
                }
        );
    }

    // =========================================================
    // PRODUCT DETAILS
    // =========================================================

    private void showProductDetails(
            Product product
    ) {

        VBox content =
                new VBox(10);

        content.setPadding(
                new Insets(18)
        );

        content.getChildren().addAll(

                detailRow(
                        "Category",
                        product.category
                ),

                detailRow(
                        "Price",
                        "₹" +
                                String.format(
                                        "%,d",
                                        product.price
                                )
                ),

                detailRow(
                        "Stock",
                        String.valueOf(
                                product.stock
                        )
                ),

                detailRow(
                        "Current Orders",
                        product.currentOrders +
                                " / " +
                                product.stock
                ),

                detailRow(
                        "Availability",
                        product.availabilityArea
                ),

                detailRow(
                        "Product Type",
                        product.productType
                ),

                detailRow(
                        "Status",
                        product.status
                ),

                detailRow(
                        "Description",
                        product.description
                ),

                detailRow(
                        "Features",
                        product.features
                )
        );

        showDetailsDialog(
                "Product Details",
                product.name,
                content
        );
    }

    // =========================================================
    // CAMPAIGN DETAILS
    // =========================================================

    private void showCampaignDetails(
            Campaign campaign
    ) {

        VBox content =
                new VBox(10);

        content.setPadding(
                new Insets(18)
        );

        content.getChildren().addAll(

                detailRow(
                        "Campaign Type",
                        campaign.category
                ),

                detailRow(
                        "Visible To",
                        campaign.targetAudience
                ),

                detailRow(
                        "Location",
                        campaign.location
                ),

                detailRow(
                        "Duration",
                        campaign.duration
                ),

                detailRow(
                        "Budget",
                        "₹" +
                                String.format(
                                        "%,d",
                                        campaign.budget
                                )
                ),

                detailRow(
                        "Responses",
                        campaign.currentResponses +
                                " / " +
                                campaign.maxResponses
                ),

                detailRow(
                        "Campaign Area",
                        campaign.campaignArea
                ),

                detailRow(
                        "Campaign Focus",
                        campaign.campaignType
                ),

                detailRow(
                        "Status",
                        campaign.status
                ),

                detailRow(
                        "Description",
                        campaign.description
                ),

                detailRow(
                        "Benefits / Deliverables",
                        campaign.benefits
                )
        );

        showDetailsDialog(
                "Campaign Details",
                campaign.name,
                content
        );
    }

    // =========================================================
    // MANAGE PRODUCT
    // =========================================================

    private void showManageProduct(
            Product product
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Manage Product"
        );

        dialog.setHeaderText(
                product.name
        );

        dialog.getDialogPane()
                .getButtonTypes()
                .add(
                        ButtonType.CLOSE
                );

        VBox content =
                new VBox(12);

        content.setPadding(
                new Insets(20)
        );

        Label orders =
                label(
                        "Current Orders: " +
                                product.currentOrders +
                                " / " +
                                product.stock,
                        15,
                        WHITE,
                        true
                );

        ProgressBar progress =
                new ProgressBar(
                        product.stock == 0
                                ? 0
                                : (double)
                                product.currentOrders /
                                product.stock
                );

        progress.setMaxWidth(
                Double.MAX_VALUE
        );

        Button addOrder =
                primaryButton(
                        "+ Add Order"
                );

        addOrder.setOnAction(
                e -> {

                    if (
                            product.currentOrders <
                                    product.stock
                    ) {

                        product.currentOrders++;

                        orders.setText(
                                "Current Orders: " +
                                        product.currentOrders +
                                        " / " +
                                        product.stock
                        );

                        progress.setProgress(
                                (double)
                                        product.currentOrders /
                                        product.stock
                        );

                        refreshAll();

                    } else {

                        showError(
                                "No stock available."
                        );
                    }
                }
        );

        Button removeOrder =
                outlineButton(
                        "Remove Order"
                );

        removeOrder.setOnAction(
                e -> {

                    if (
                            product.currentOrders > 0
                    ) {

                        product.currentOrders--;

                        orders.setText(
                                "Current Orders: " +
                                        product.currentOrders +
                                        " / " +
                                        product.stock
                        );

                        progress.setProgress(
                                (double)
                                        product.currentOrders /
                                        product.stock
                        );

                        refreshAll();
                    }
                }
        );

        HBox orderActions =
                new HBox(
                        8,
                        addOrder,
                        removeOrder
                );

        ComboBox<String> status =
                createStatusCombo(
                        product.status
                );

        Button updateStatus =
                primaryButton(
                        "Update Status"
                );

        updateStatus.setOnAction(
                e -> {

                    product.status =
                            status.getValue();

                    refreshAll();

                    showAlert(
                            "Product Updated",
                            "Product status updated successfully."
                    );
                }
        );

        content.getChildren().addAll(

                sectionLabel(
                        "ORDER MANAGEMENT"
                ),

                orders,

                progress,

                orderActions,

                sectionLabel(
                        "PRODUCT STATUS"
                ),

                formLabel(
                        "Status"
                ),

                status,

                updateStatus
        );

        dialog.getDialogPane()
                .setContent(
                        content
                );

        dialog.getDialogPane()
                .setStyle(
                        "-fx-background-color:" +
                                CARD +
                                ";"
                );

        dialog.showAndWait();
    }

    // =========================================================
    // MANAGE CAMPAIGN
    // =========================================================

    private void showManageCampaign(
            Campaign campaign
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Manage Campaign"
        );

        dialog.setHeaderText(
                campaign.name
        );

        dialog.getDialogPane()
                .getButtonTypes()
                .add(
                        ButtonType.CLOSE
                );

        VBox content =
                new VBox(12);

        content.setPadding(
                new Insets(20)
        );

        Label responses =
                label(
                        "Current Responses: " +
                                campaign.currentResponses +
                                " / " +
                                campaign.maxResponses,
                        15,
                        WHITE,
                        true
                );

        ProgressBar progress =
                new ProgressBar(
                        campaign.maxResponses == 0
                                ? 0
                                : (double)
                                campaign.currentResponses /
                                campaign.maxResponses
                );

        progress.setMaxWidth(
                Double.MAX_VALUE
        );

        Button addResponse =
                primaryButton(
                        "+ Add Response"
                );

        addResponse.setOnAction(
                e -> {

                    if (
                            campaign.currentResponses <
                                    campaign.maxResponses
                    ) {

                        campaign.currentResponses++;

                        responses.setText(
                                "Current Responses: " +
                                        campaign.currentResponses +
                                        " / " +
                                        campaign.maxResponses
                        );

                        progress.setProgress(
                                (double)
                                        campaign.currentResponses /
                                        campaign.maxResponses
                        );

                        refreshAll();

                    } else {

                        showError(
                                "Maximum campaign responses reached."
                        );
                    }
                }
        );

        Button removeResponse =
                outlineButton(
                        "Remove Response"
                );

        removeResponse.setOnAction(
                e -> {

                    if (
                            campaign.currentResponses > 0
                    ) {

                        campaign.currentResponses--;

                        responses.setText(
                                "Current Responses: " +
                                        campaign.currentResponses +
                                        " / " +
                                        campaign.maxResponses
                        );

                        progress.setProgress(
                                (double)
                                        campaign.currentResponses /
                                        campaign.maxResponses
                        );

                        refreshAll();
                    }
                }
        );

        HBox responseActions =
                new HBox(
                        8,
                        addResponse,
                        removeResponse
                );

        ComboBox<String> status =
                createStatusCombo(
                        campaign.status
                );

        Button updateStatus =
                primaryButton(
                        "Update Status"
                );

        updateStatus.setOnAction(
                e -> {

                    campaign.status =
                            status.getValue();

                    refreshAll();

                    showAlert(
                            "Campaign Updated",
                            "Campaign status updated successfully."
                    );
                }
        );

        content.getChildren().addAll(

                sectionLabel(
                        "RESPONSE MANAGEMENT"
                ),

                responses,

                progress,

                responseActions,

                sectionLabel(
                        "CAMPAIGN STATUS"
                ),

                formLabel(
                        "Status"
                ),

                status,

                updateStatus
        );

        dialog.getDialogPane()
                .setContent(
                        content
                );

        dialog.getDialogPane()
                .setStyle(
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
            Product product
    ) {

        if (
                confirmDelete(
                        "Delete Product",
                        "Delete " +
                                product.name +
                                "?"
                )
        ) {

            products.remove(
                    product
            );

            refreshAll();
        }
    }

    // =========================================================
    // DELETE CAMPAIGN
    // =========================================================

    private void deleteCampaign(
            Campaign campaign
    ) {

        if (
                confirmDelete(
                        "Delete Campaign",
                        "Delete " +
                                campaign.name +
                                "?"
                )
        ) {

            campaigns.remove(
                    campaign
            );

            refreshAll();
        }
    }

    // =========================================================
    // IMAGE CAROUSEL
    // =========================================================

    private class ImageCarousel
            extends VBox {

        private final String name;

        private final String category;

        private final List<File> imageFiles;

        private int currentIndex =
                0;

        private final ImageView imageView =
                new ImageView();

        private final StackPane imageBox =
                new StackPane();

        private final Label countLabel =
                new Label();

        ImageCarousel(
                String name,
                String category,
                List<File> imageFiles
        ) {

            this.name =
                    name;

            this.category =
                    category;

            this.imageFiles =
                    imageFiles;

            setSpacing(
                    8
            );

            setPrefWidth(
                    330
            );

            setMinWidth(
                    330
            );

            imageBox.setPrefSize(
                    330,
                    205
            );

            imageBox.setStyle(
                    "-fx-background-color:#101814;" +
                            "-fx-background-radius:14;"
            );

            imageView.setFitWidth(
                    330
            );

            imageView.setFitHeight(
                    205
            );

            imageView.setPreserveRatio(
                    false
            );

            imageBox.getChildren().add(
                    imageView
            );

            Button previous =
                    smallButton(
                            "‹"
                    );

            Button next =
                    smallButton(
                            "›"
                    );

            StackPane.setAlignment(
                    previous,
                    Pos.CENTER_LEFT
            );

            StackPane.setAlignment(
                    next,
                    Pos.CENTER_RIGHT
            );

            StackPane.setMargin(
                    previous,
                    new Insets(10)
            );

            StackPane.setMargin(
                    next,
                    new Insets(10)
            );

            previous.setOnAction(
                    e -> {

                        if (
                                imageFiles.isEmpty()
                        ) {
                            return;
                        }

                        currentIndex--;

                        if (
                                currentIndex < 0
                        ) {

                            currentIndex =
                                    imageFiles.size() - 1;
                        }

                        loadImage();
                    }
            );

            next.setOnAction(
                    e -> {

                        if (
                                imageFiles.isEmpty()
                        ) {
                            return;
                        }

                        currentIndex++;

                        if (
                                currentIndex >=
                                        imageFiles.size()
                        ) {

                            currentIndex =
                                    0;
                        }

                        loadImage();
                    }
            );

            imageBox.getChildren().addAll(
                    previous,
                    next
            );

            HBox imageInfo =
                    new HBox(8);

            imageInfo.setAlignment(
                    Pos.CENTER
            );

            countLabel.setStyle(
                    "-fx-text-fill:" +
                            MUTED +
                            ";" +
                            "-fx-font-size:10px;"
            );

            Button addImages =
                    outlineButton(
                            "+ Images"
                    );

            addImages.setPrefHeight(
                    32
            );

            addImages.setOnAction(
                    e -> addImages(
                            imageFiles
                    )
            );

            imageInfo.getChildren().addAll(
                    countLabel,
                    addImages
            );

            getChildren().addAll(
                    imageBox,
                    imageInfo
            );

            loadImage();
        }

        private void loadImage() {

            imageBox.getChildren()
                    .removeIf(
                            node ->
                                    node instanceof VBox
                    );

            if (
                    imageFiles.isEmpty()
            ) {

                imageView.setImage(
                        null
                );

                countLabel.setText(
                        "No images"
                );

                showPlaceholder();

                return;
            }

            if (
                    currentIndex >=
                            imageFiles.size()
            ) {

                currentIndex =
                        0;
            }

            countLabel.setText(
                    "Image " +
                            (currentIndex + 1) +
                            " / " +
                            imageFiles.size()
            );

            File file =
                    imageFiles.get(
                            currentIndex
                    );

            if (
                    file != null
                            &&
                            file.exists()
            ) {

                try {

                    imageView.setImage(
                            new Image(
                                    file.toURI()
                                            .toString()
                            )
                    );

                    return;

                } catch (
                        Exception e
                ) {

                    imageView.setImage(
                            null
                    );
                }
            }

            imageView.setImage(
                    null
            );

            showPlaceholder();
        }

        private void showPlaceholder() {

            VBox placeholder =
                    new VBox(5);

            placeholder.setAlignment(
                    Pos.CENTER
            );

            Label icon =
                    label(
                            getItemIcon(
                                    category
                            ),
                            42,
                            WHITE,
                            true
                    );

            Label itemName =
                    label(
                            name,
                            13,
                            WHITE,
                            true
                    );

            itemName.setMaxWidth(
                    280
            );

            itemName.setAlignment(
                    Pos.CENTER
            );

            placeholder.getChildren().addAll(
                    icon,
                    itemName
            );

            imageBox.getChildren().add(
                    0,
                    placeholder
            );
        }
    }

    // =========================================================
    // ADD IMAGES
    // =========================================================

    private void addImages(
            List<File> imageFiles
    ) {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Select Images"
        );

        chooser.getExtensionFilters()
                .add(
                        new FileChooser.ExtensionFilter(
                                "Image Files",
                                "*.png",
                                "*.jpg",
                                "*.jpeg",
                                "*.webp"
                        )
                );

        List<File> selected =
                chooser.showOpenMultipleDialog(
                        Login.homeStage
                );

        if (
                selected == null
                        ||
                        selected.isEmpty()
        ) {
            return;
        }

        imageFiles.clear();

        imageFiles.addAll(
                selected
        );

        refreshAll();
    }

    // =========================================================
    // HELPERS
    // =========================================================

    private VBox card() {

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(18)
        );

        box.setMaxWidth(
                Double.MAX_VALUE
        );

        box.setStyle(
                "-fx-background-color:" +
                        CARD +
                        ";" +
                        "-fx-background-radius:16;" +
                        "-fx-border-color:" +
                        BORDER +
                        ";" +
                        "-fx-border-radius:16;"
        );

        return box;
    }

    private VBox createMainCard() {

        VBox card =
                new VBox(0);

        card.setMaxWidth(
                Double.MAX_VALUE
        );

        card.setStyle(
                "-fx-background-color:" +
                        CARD +
                        ";" +
                        "-fx-background-radius:18;" +
                        "-fx-border-color:" +
                        BORDER +
                        ";" +
                        "-fx-border-radius:18;"
        );

        return card;
    }

    private HBox createActionBar() {

        HBox actions =
                new HBox(8);

        actions.setPadding(
                new Insets(
                        12,
                        16,
                        14,
                        16
                )
        );

        actions.setAlignment(
                Pos.CENTER_RIGHT
        );

        actions.setStyle(
                "-fx-border-color:" +
                        BORDER +
                        " transparent transparent transparent;"
        );

        return actions;
    }

    private VBox summaryCard(
            String value,
            String title
    ) {

        VBox box =
                new VBox(5);

        box.setPadding(
                new Insets(16)
        );

        box.setPrefWidth(
                190
        );

        box.setMinHeight(
                95
        );

        box.setMaxWidth(
                Double.MAX_VALUE
        );

        box.setStyle(
                "-fx-background-color:" +
                        CARD +
                        ";" +
                        "-fx-background-radius:14;" +
                        "-fx-border-color:" +
                        BORDER +
                        ";" +
                        "-fx-border-radius:14;"
        );

        box.getChildren().addAll(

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

        return box;
    }

    private VBox infoItem(
            String icon,
            String value
    ) {

        VBox box =
                new VBox(3);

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

    private VBox detailRow(
            String title,
            String value
    ) {

        VBox box =
                new VBox(3);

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
                        value == null
                                ? "-"
                                : value,
                        12,
                        WHITE,
                        false
                )
        );

        return box;
    }

    private Label statusLabel(
            String status
    ) {

        String color;

        if (
                "Published".equals(
                        status
                )
        ) {

            color =
                    GREEN;

        } else if (
                "Draft".equals(
                        status
                )
        ) {

            color =
                    ORANGE;

        } else {

            color =
                    RED;
        }

        Label label =
                new Label(
                        "● " +
                                status
                );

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

    private TextField field(
            String value,
            String prompt
    ) {

        TextField field =
                new TextField(
                        value == null
                                ? ""
                                : value
                );

        field.setPromptText(
                prompt
        );

        styleTextField(
                field
        );

        return field;
    }

    private TextArea textArea(
            String value,
            String prompt,
            int rows
    ) {

        TextArea area =
                new TextArea(
                        value == null
                                ? ""
                                : value
                );

        area.setPromptText(
                prompt
        );

        area.setPrefRowCount(
                rows
        );

        area.setWrapText(
                true
        );

        area.setStyle(
                inputStyle()
        );

        return area;
    }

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

    private Label sectionLabel(
            String text
    ) {

        Label label =
                label(
                        text,
                        11,
                        ORANGE,
                        true
                );

        label.setPadding(
                new Insets(
                        8,
                        0,
                        2,
                        0
                )
        );

        return label;
    }

    private ComboBox<String> createStatusCombo(
            String value
    ) {

        ComboBox<String> combo =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "Published",
                                "Draft",
                                "Unpublished"
                        )
                );

        combo.setValue(
                value
        );

        combo.setMaxWidth(
                Double.MAX_VALUE
        );

        styleComboBox(
                combo
        );

        return combo;
    }

    private void showDetailsDialog(
            String title,
            String header,
            VBox content
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                title
        );

        dialog.setHeaderText(
                header
        );

        dialog.getDialogPane()
                .getButtonTypes()
                .add(
                        ButtonType.CLOSE
                );

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setPrefViewportHeight(
                550
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        dialog.getDialogPane()
                .setContent(
                        scroll
                );

        dialog.getDialogPane()
                .setStyle(
                        "-fx-background-color:" +
                                CARD +
                                ";"
                );

        dialog.showAndWait();
    }

    private interface SaveHandler {

        boolean save();
    }

    private void showEditorDialog(
            Dialog<ButtonType> dialog,
            VBox form,
            ButtonType saveType,
            SaveHandler handler
    ) {

        ScrollPane scroll =
                new ScrollPane(
                        form
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setPrefViewportHeight(
                600
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:" +
                        CARD +
                        ";" +
                        "-fx-background:" +
                        CARD +
                        ";"
        );

        dialog.getDialogPane()
                .setContent(
                        scroll
                );

        dialog.getDialogPane()
                .setStyle(
                        "-fx-background-color:" +
                                CARD +
                                ";"
                );

        Button save =
                (Button)
                        dialog.getDialogPane()
                                .lookupButton(
                                        saveType
                                );

        save.setStyle(
                "-fx-background-color:" +
                        ORANGE +
                        ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:8;"
        );

        save.addEventFilter(
                javafx.event.ActionEvent.ACTION,
                event -> {

                    if (
                            !handler.save()
                    ) {

                        event.consume();
                    }
                }
        );

        dialog.showAndWait();
    }

    private boolean confirmDelete(
            String title,
            String header
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                title
        );

        alert.setHeaderText(
                header
        );

        alert.setContentText(
                "This action cannot be undone."
        );

        return alert.showAndWait()
                .orElse(
                        ButtonType.CANCEL
                )
                ==
                ButtonType.OK;
    }

    // =========================================================
    // BUTTONS
    // =========================================================

    private Button primaryButton(
            String text
    ) {

        Button button =
                new Button(
                        text
                );

        button.setPrefHeight(
                40
        );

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
                new Button(
                        text
                );

        button.setPrefHeight(
                40
        );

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
                new Button(
                        text
                );

        button.setPrefHeight(
                40
        );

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

    private Button smallButton(
            String text
    ) {

        Button button =
                new Button(
                        text
                );

        button.setPrefSize(
                34,
                34
        );

        button.setStyle(
                "-fx-background-color:rgba(0,0,0,0.65);" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:22px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:20;" +
                        "-fx-cursor:hand;"
        );

        return button;
    }

    private Button tabButton(
            String text
    ) {

        Button button =
                new Button(
                        text
                );

        button.setPrefHeight(
                40
        );

        button.setPadding(
                new Insets(
                        8,
                        18,
                        8,
                        18
                )
        );

        return button;
    }

    private String activeTabStyle() {

        return
                "-fx-background-color:" +
                        ORANGE +
                        ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:10;" +
                        "-fx-cursor:hand;";
    }

    private String inactiveTabStyle() {

        return
                "-fx-background-color:transparent;" +
                        "-fx-text-fill:" +
                        MUTED +
                        ";" +
                        "-fx-border-color:" +
                        BORDER +
                        ";" +
                        "-fx-border-radius:10;" +
                        "-fx-background-radius:10;" +
                        "-fx-cursor:hand;";
    }

    // =========================================================
    // STYLES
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
                        "-fx-background-radius:9;" +
                        "-fx-padding:2;"
        );
    }

    private String inputStyle() {

        return
                "-fx-background-color:" +
                        BG +
                        ";" +
                        "-fx-control-inner-background:" +
                        BG +
                        ";" +
                        "-fx-text-fill:" +
                        WHITE +
                        ";" +
                        "-fx-prompt-text-fill:" +
                        MUTED +
                        ";" +
                        "-fx-highlight-fill:" +
                        ORANGE +
                        ";" +
                        "-fx-background-radius:10;" +
                        "-fx-border-color:" +
                        BORDER +
                        ";" +
                        "-fx-border-radius:10;" +
                        "-fx-padding:10;";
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

        label.setWrapText(
                true
        );

        label.setStyle(
                "-fx-text-fill:" +
                        color +
                        ";" +
                        "-fx-font-size:" +
                        size +
                        "px;" +
                        "-fx-font-weight:" +
                        (
                                bold
                                        ? "bold"
                                        : "normal"
                        ) +
                        ";"
        );

        return label;
    }

    // =========================================================
    // ICON
    // =========================================================

    private String getItemIcon(
            String category
    ) {

        if (
                category == null
        ) {

            return "✦";
        }

        String value =
                category.toLowerCase();

        if (
                value.contains(
                        "product"
                )
                ||
                value.contains(
                        "promotion"
                )
        ) {

            return "📦";
        }

        if (
                value.contains(
                        "campaign"
                )
                ||
                value.contains(
                        "collaboration"
                )
                ||
                value.contains(
                        "sponsorship"
                )
        ) {

            return "🚀";
        }

        if (
                value.contains(
                        "apparel"
                )
        ) {

            return "🧥";
        }

        if (
                value.contains(
                        "travel"
                )
                ||
                value.contains(
                        "gear"
                )
        ) {

            return "🎒";
        }

        if (
                value.contains(
                        "outdoor"
                )
        ) {

            return "⛰";
        }

        return "✦";
    }

    // =========================================================
    // PARSE INT
    // =========================================================

    private int parseInt(
            String value,
            int defaultValue
    ) {

        try {

            String cleaned =
                    value == null
                            ? ""
                            : value.replaceAll(
                            "[^0-9]",
                            ""
                    );

            if (
                    cleaned.isEmpty()
            ) {

                return defaultValue;
            }

            return Integer.parseInt(
                    cleaned
            );

        } catch (
                Exception e
        ) {

            return defaultValue;
        }
    }

    // =========================================================
    // PRODUCT STATISTICS
    // =========================================================

    private int countProductStatus(
            String status
    ) {

        int count =
                0;

        for (
                Product product :
                products
        ) {

            if (
                    status.equals(
                            product.status
                    )
            ) {

                count++;
            }
        }

        return count;
    }

    private int getTotalProductOrders() {

        int total =
                0;

        for (
                Product product :
                products
        ) {

            total +=
                    product.currentOrders;
        }

        return total;
    }

    // =========================================================
    // CAMPAIGN STATISTICS
    // =========================================================

    private int countCampaignStatus(
            String status
    ) {

        int count =
                0;

        for (
                Campaign campaign :
                campaigns
        ) {

            if (
                    status.equals(
                            campaign.status
                    )
            ) {

                count++;
            }
        }

        return count;
    }

    private int getTotalCampaignResponses() {

        int total =
                0;

        for (
                Campaign campaign :
                campaigns
        ) {

            total +=
                    campaign.currentResponses;
        }

        return total;
    }

    // =========================================================
    // ALERTS
    // =========================================================

    private void showAlert(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                title
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    private void showError(
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(
                "Error"
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    // =========================================================
    // PRODUCT MODEL
    // =========================================================

    private static class Product {

        String name;

        String category;

        int price;

        int stock;

        int currentOrders;

        String status;

        String description;

        String features;

        String availabilityArea;

        String productType;

        List<File> imageFiles =
                new ArrayList<>();

        Product(
                String name,
                String category,
                int price,
                int stock,
                int currentOrders,
                String status,
                String description,
                String features,
                String availabilityArea,
                String productType
        ) {

            this.name =
                    name;

            this.category =
                    category;

            this.price =
                    price;

            this.stock =
                    stock;

            this.currentOrders =
                    currentOrders;

            this.status =
                    status;

            this.description =
                    description;

            this.features =
                    features;

            this.availabilityArea =
                    availabilityArea;

            this.productType =
                    productType;
        }
    }

    // =========================================================
    // CAMPAIGN MODEL
    // =========================================================

    private static class Campaign {

        String name;

        String category;

        String location;

        String duration;

        int budget;

        int maxResponses;

        int currentResponses;

        String status;

        String targetAudience;

        String description;

        String benefits;

        String campaignArea;

        String campaignType;

        List<File> imageFiles =
                new ArrayList<>();

        Campaign(
                String name,
                String category,
                String location,
                String duration,
                int budget,
                int maxResponses,
                int currentResponses,
                String status,
                String targetAudience,
                String description,
                String benefits,
                String campaignArea,
                String campaignType
        ) {

            this.name =
                    name;

            this.category =
                    category;

            this.location =
                    location;

            this.duration =
                    duration;

            this.budget =
                    budget;

            this.maxResponses =
                    maxResponses;

            this.currentResponses =
                    currentResponses;

            this.status =
                    status;

            this.targetAudience =
                    targetAudience;

            this.description =
                    description;

            this.benefits =
                    benefits;

            this.campaignArea =
                    campaignArea;

            this.campaignType =
                    campaignType;
        }
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(
            String key
    ) {

        if (
                Login.homeStage == null
        ) {

            return;
        }

        switch (
                key
        ) {

            case "Dashboard":

                Login.homeStage.setScene(
                        new BrandDashboard(
                        )
                                .getBrandDashboardScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Products & Campaigns":

                break;

            case "Explore Organizer & Partne":

                Login.homeStage.setScene(
                        new BrandExploreOrganizersPartners()
                                .getBrandExploreScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;
                
            case "Chat":

                Login.homeStage.setScene(
                        new BrandChatView()
                                .getBrandChatViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Subscription":

                Login.homeStage.setScene(
                        new BrandSubscriptionView()
                                .getBrandSubscriptionViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new BrandProfileView()
                                .getBrandProfileViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new BrandNotificationView()
                                .getBrandNotificationViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Support":

                Login.homeStage.setScene(
                        new BrandSupportView()
                                .getSupportViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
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
            Runnable callback
    ) {

        if (
                callback != null
        ) {

            callback.run();
        }
    }
}