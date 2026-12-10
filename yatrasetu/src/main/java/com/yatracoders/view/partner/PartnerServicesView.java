package com.yatracoders.view.partner;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import com.yatracoders.dao.PartnerServiceDao;
import com.yatracoders.controller.ImageUploadController;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.PartnerService;
import com.yatracoders.model.Subscription;
import com.yatracoders.controller.SubscriptionController;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

public class PartnerServicesView {

    private Scene scene;

    

    private final PartnerServiceDao serviceDao = new PartnerServiceDao();
    private final SubscriptionController subscriptionController = new SubscriptionController();
    private final ImageUploadController imageUploadController = new ImageUploadController();
    private final List<PartnerService> services = new ArrayList<>();

    private VBox serviceContainer;

    private HBox summaryContainer;

    private TextField searchField;

    private ComboBox<String> statusFilter;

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

    
    // SCENE

    public Scene getPartnerServicesViewScene(
            Runnable callback
    ) {

        initializeServices();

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

        // SIDEBAR

        root.setLeft(
                new Sidebar()
                        .createSidebar(
                                holder,
                                "Partner",
                                "Services"
                        )
        );

        // TOP BAR

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "Services",
                                "Create, manage and monitor your travel services"
                        )
        );

  // CONTENT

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
                        HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
                );

        return scene;
    }

    // =========================================================
    // INITIAL DATA
    // =========================================================

    private void initializeServices() {
        LoggedInUser user = Login.getCurrentUser();
        services.clear();
        if (user == null || user.getUid() == null || user.getUid().trim().isEmpty()) return;
        List<PartnerService> loaded = serviceDao.getByPartnerUid(user.getUid().trim());
        if (loaded != null) services.addAll(loaded);
        subscriptionController.syncPartnerServiceUsage(user.getUid().trim());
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

        // =====================================================
        // HEADER
        // =====================================================

        HBox header =
                new HBox(15);

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox heading =
                new VBox(5);

        heading.getChildren().addAll(

                label(
                        "My Services",
                        27,
                        WHITE,
                        true
                ),

                label(
                        "Create, publish and manage your complete travel service portfolio",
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

        Button addService =
                primaryButton(
                        "+ Add New Service"
                );

        addService.setOnAction(
                e -> {
                            if (Login.getCurrentUser() == null) {
                                showAlert("Partner Login Required", "Please log in as a Partner to add a service.");
                                return;
                            }

                            Subscription sub = subscriptionController.getOrCreate(
                                    Login.getCurrentUser().getUid(),
                                    Login.getCurrentUser().getUid(),
                                    Login.getCurrentUser().getEmail(),
                                    "Partner");

                            long currentCount = subscriptionController.countPartnerServices(Login.getCurrentUser().getUid());
                            if (!subscriptionController.canCreateService(sub, currentCount)) {
                                long limit = subscriptionController.getServiceLimit(sub);
                                if ("PREMIUM".equalsIgnoreCase(sub.getPlanName())) {
                                    showAlert("Premium Service Limit Reached",
                                            "Your Premium plan allows up to 3 services. You have already reached the 3-service limit.");
                                } else {
                                    showUpgradeAlert();
                                }
                                return;
                            }
                            showServiceEditor(null);
                        }
        );

        header.getChildren().addAll(
                heading,
                spacer,
                addService
        );

        // =====================================================
        // SUMMARY
        // =====================================================

        summaryContainer =
                new HBox(12);

        refreshSummary();

        // =====================================================
        // FILTER BAR
        // =====================================================

        HBox filters =
                new HBox(10);

        filters.setAlignment(
                Pos.CENTER_LEFT
        );

        searchField =
                new TextField();

        searchField.setPromptText(
                "Search services..."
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
                                refreshServices()
                );

        statusFilter =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "All Services",
                                "Published",
                                "Draft",
                                "Unpublished"
                        )
                );

        statusFilter.setValue(
                "All Services"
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
                                refreshServices()
                );

        Button refresh =
                outlineButton(
                        "↻ Refresh"
                );

        refresh.setOnAction(
                e -> {
                    refreshSummary();
                    refreshServices();
                }
        );

        filters.getChildren().addAll(
                searchField,
                statusFilter,
                refresh
        );

        // =====================================================
        // SERVICES
        // =====================================================

        serviceContainer =
                new VBox(16);

        refreshServices();

        content.getChildren().addAll(
                header,
                summaryContainer,
                filters,
                serviceContainer
        );

        return content;
    }

    // =========================================================
    // REFRESH SUMMARY
    // =========================================================

    private void refreshSummary() {

        if (summaryContainer == null) {
            return;
        }

        summaryContainer.getChildren().clear();

        summaryContainer.getChildren().addAll(

                summaryCard(
                        String.valueOf(
                                getTotalServices()
                        ),
                        "Total Services"
                ),

                summaryCard(
                        String.valueOf(
                                getActiveServices()
                        ),
                        "Published"
                ),

                summaryCard(
                        String.valueOf(
                                countStatus(
                                        "Draft"
                                )
                        ),
                        "Draft"
                ),

                summaryCard(
                        String.valueOf(
                                getTotalBookings()
                        ),
                        "Current Bookings"
                )
        );

        for (
                javafx.scene.Node node :
                summaryContainer.getChildren()
        ) {

            HBox.setHgrow(
                    node,
                    Priority.ALWAYS
            );

            if (node instanceof Region) {

                ((Region) node).setMaxWidth(
                        Double.MAX_VALUE
                );
            }
        }
    }

    // =========================================================
    // REFRESH SERVICES
    // =========================================================

    private void refreshServices() {

        if (serviceContainer == null) {
            return;
        }

        serviceContainer.getChildren().clear();

        String search =
                searchField == null
                        ? ""
                        : searchField
                        .getText()
                        .trim()
                        .toLowerCase();

        String filter =
                statusFilter == null
                        ? "All Services"
                        : statusFilter.getValue();

        boolean found =
                false;

        for (
                PartnerService service :
                services
        ) {

            boolean searchMatch =
                    search.isEmpty()
                            ||
                            service.getName()
                                    .toLowerCase()
                                    .contains(
                                            search
                                    )
                            ||
                            service.getCategory()
                                    .toLowerCase()
                                    .contains(
                                            search
                                    )
                            ||
                            service.getLocation()
                                    .toLowerCase()
                                    .contains(
                                            search
                                    );

            boolean statusMatch =
                    "All Services".equals(
                            filter
                    )
                            ||
                            service.getStatus().equals(
                                    filter
                            );

            if (
                    searchMatch
                            &&
                            statusMatch
            ) {

                serviceContainer
                        .getChildren()
                        .add(
                                createServiceCard(
                                        service
                                )
                        );

                found =
                        true;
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
                            "No services found",
                            18,
                            WHITE,
                            true
                    ),

                    label(
                            "Try another search, change the filter or create a new service.",
                            12,
                            MUTED,
                            false
                    )
            );

            serviceContainer
                    .getChildren()
                    .add(
                            empty
                    );
        }

        refreshSummary();
    }

    // =========================================================
    // CARD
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

    // =========================================================
    // SERVICE CARD
    // =========================================================

    private VBox createServiceCard(
            PartnerService service
    ) {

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

        HBox top =
                new HBox(18);

        top.setPadding(
                new Insets(16)
        );

        ImageCarousel carousel =
                new ImageCarousel(
                        service
                );

        top.getChildren().add(
                carousel
        );

        VBox details =
                new VBox(8);

        HBox.setHgrow(
                details,
                Priority.ALWAYS
        );

        details.setMaxWidth(
                Double.MAX_VALUE
        );

        HBox titleRow =
                new HBox(10);

        titleRow.setAlignment(
                Pos.CENTER_LEFT
        );

        Label title =
                label(
                        service.getName(),
                        20,
                        WHITE,
                        true
                );

        title.setMaxWidth(
                Double.MAX_VALUE
        );

        HBox.setHgrow(
                title,
                Priority.ALWAYS
        );

        Label status =
                statusLabel(
                        service.getStatus()
                );

        titleRow.getChildren().addAll(
                title,
                status
        );

        Label category =
                label(
                        "Category: " +
                                service.getCategory(),
                        12,
                        ORANGE,
                        true
                );

        Label location =
                label(
                        "📍 " +
                                service.getLocation(),
                        12,
                        MUTED,
                        false
                );

        HBox info =
                new HBox(18);

        info.getChildren().addAll(

                infoItem(
                        "🕒",
                        service.getAvailability()
                ),

                infoItem(
                        "⏱",
                        service.getDuration()
                ),

                infoItem(
                        "📦",
                        service.getCurrentBookings() +
                                "/" +
                                service.getCapacity() +
                                " bookings"
                )
        );

        Label price =
                label(
                        "₹" +
                                String.format(
                                        "%,d",
                                        service.getPrice()
                                ) +
                                " / " +
                                service.getPricingUnit(),
                        16,
                        ORANGE,
                        true
                );

        Label serviceArea =
                label(
                        "Service Area: " +
                                service.getServiceArea(),
                        11,
                        TEXT,
                        false
                );

        Label provider =
                label(
                        "Provider: " +
                                service.getProvider(),
                        11,
                        TEXT,
                        false
                );

        Label serviceType =
                label(
                        "Type: " +
                                service.getServiceType(),
                        11,
                        TEXT,
                        false
                );

        Label description =
                label(
                        service.getDescription(),
                        11,
                        MUTED,
                        false
                );

        details.getChildren().addAll(
                titleRow,
                category,
                location,
                info,
                price,
                serviceArea,
                provider,
                serviceType,
                description
        );

        top.getChildren().add(
                details
        );

        card.getChildren().add(
                top
        );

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

        Button viewDetails =
                outlineButton(
                        "View Details"
                );

        viewDetails.setOnAction(
                e ->
                        showServiceDetails(
                                service
                        )
        );

        Button edit =
                outlineButton(
                        "Edit"
                );

        edit.setOnAction(
                e ->
                        showServiceEditor(
                                service
                        )
        );

        Button manage =
                outlineButton(
                        "Manage"
                );

        manage.setOnAction(
                e ->
                        showManageService(
                                service
                        )
        );

        Button publish =
                primaryButton(
                        service.getStatus().equals(
                                "Published"
                        )
                                ? "Unpublish"
                                : "Publish"
                );

        publish.setOnAction(
                e -> {
                    if ("Published".equals(service.getStatus())) {
                        service.setStatus("Unpublished");
                    } else {
                        service.setStatus("Published");
                    }
                    serviceDao.update(service);
                    initializeServices();
                    refreshServices();
                }
        );

        Button delete =
                dangerButton(
                        "Delete"
                );

        delete.setOnAction(
                e ->
                        deleteService(
                                service
                        )
        );

        actions.getChildren().addAll(
                viewDetails,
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
    // IMAGE CAROUSEL
    // =========================================================

    private class ImageCarousel
            extends VBox {

        private final PartnerService service;

        private int currentIndex =
                0;

        private final ImageView imageView =
                new ImageView();

        private final StackPane imageBox =
                new StackPane();

        private final Label countLabel =
                new Label();

        ImageCarousel(
                PartnerService service
        ) {

            this.service =
                    service;

            setSpacing(8);

            setPrefWidth(330);

            setMinWidth(330);

            imageBox.setPrefSize(
                    330,
                    205
            );

            imageBox.setMinSize(
                    330,
                    205
            );

            imageBox.setMaxSize(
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

            StackPane.setMargin(
                    previous,
                    new Insets(10)
            );

            StackPane.setAlignment(
                    next,
                    Pos.CENTER_RIGHT
            );

            StackPane.setMargin(
                    next,
                    new Insets(10)
            );

            previous.setOnAction(
                    e -> {

                        if (
                                service.getImageUrls().isEmpty()
                        ) {
                            return;
                        }

                        currentIndex--;

                        if (
                                currentIndex < 0
                        ) {

                            currentIndex =
                                    service.getImageUrls().size() - 1;
                        }

                        loadImage();
                    }
            );

            next.setOnAction(
                    e -> {

                        if (
                                service.getImageUrls().isEmpty()
                        ) {
                            return;
                        }

                        currentIndex++;

                        if (
                                currentIndex >=
                                        service.getImageUrls().size()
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

            getChildren().add(
                    imageBox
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
                    e ->
                            addImages(
                                    service
                            )
            );

            imageInfo.getChildren().addAll(
                    countLabel,
                    addImages
            );

            getChildren().add(
                    imageInfo
            );

            loadImage();
        }

        private void loadImage() {
            imageBox.getChildren().removeIf(node -> node instanceof VBox);
            List<String> urls = service.getImageUrls() == null ? new ArrayList<>() : service.getImageUrls();
            if (urls.isEmpty()) {
                imageView.setImage(null);
                countLabel.setText("No images");
                showPlaceholder();
                return;
            }
            if (currentIndex >= urls.size()) currentIndex = 0;
            countLabel.setText("Image " + (currentIndex + 1) + " / " + urls.size());
            try {
                imageView.setImage(new Image(urls.get(currentIndex), 330, 205, false, true, true));
                imageBox.setStyle("-fx-background-color:#101814;-fx-background-radius:14;");
            } catch (Exception e) {
                imageView.setImage(null);
                showPlaceholder();
            }
        }

        private void showPlaceholder() {

            imageBox.setStyle(
                    "-fx-background-color:" +
                            imageBackground(
                                    service.getName()
                            ) +
                            ";" +
                            "-fx-background-radius:14;"
            );

            VBox placeholder =
                    new VBox(5);

            placeholder.setAlignment(
                    Pos.CENTER
            );

            Label icon =
                    label(
                            getServiceIcon(
                                    service.getCategory()
                            ),
                            42,
                            WHITE,
                            true
                    );

            Label name =
                    label(
                            service.getName(),
                            13,
                            WHITE,
                            true
                    );

            name.setMaxWidth(
                    280
            );

            name.setAlignment(
                    Pos.CENTER
            );

            placeholder.getChildren().addAll(
                    icon,
                    name
            );

            imageBox.getChildren().add(
                    0,
                    placeholder
            );
        }
    }

    // =========================================================
    // ADD MULTIPLE IMAGES
    // =========================================================

    private void addImages(PartnerService service) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select Service Images");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.webp"));
        List<File> files = chooser.showOpenMultipleDialog(HomeStage.homeStage);
        if (files == null || files.isEmpty()) return;

        boolean uploadedAny = false;
        for (File file : files) {
            String url = imageUploadController.imageUpload(file);
            if (url != null && !url.trim().isEmpty()) {
                service.getImageUrls().add(url.trim());
                uploadedAny = true;
            }
        }
        if (uploadedAny && serviceDao.update(service)) {
            initializeServices();
            refreshServices();
            refreshSummary();
            showAlert("Images Uploaded", "Service images were uploaded to Cloudinary and saved in Firebase.");
        } else if (!uploadedAny) {
            showError("No selected image could be uploaded.");
        }
    }

    // =========================================================
    // CREATE / EDIT SERVICE
    // =========================================================

    private void showServiceEditor(
            PartnerService existing
    ) {

        boolean editing =
                existing != null;

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                editing
                        ? "Edit Service"
                        : "Create New Service"
        );

        dialog.setHeaderText(
                editing
                        ? "Update your service information"
                        : "Create a new travel service"
        );

        ButtonType saveType =
                new ButtonType(
                        editing
                                ? "Save Changes"
                                : "Create Service",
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
                                ? existing.getName()
                                : "",
                        "Service Name"
                );

        ComboBox<String> category =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "Transport",
                                "Guide",
                                "Stay",
                                "Camping",
                                "Equipment Rental",
                                "Food & Catering",
                                "Photography",
                                "Adventure Activity",
                                "Travel Assistance",
                                "Other"
                        )
                );

        category.setValue(
                editing
                        ? existing.getCategory()
                        : "Transport"
        );

        styleComboBox(
                category
        );

        category.setMaxWidth(
                Double.MAX_VALUE
        );

        TextField location =
                field(
                        editing
                                ? existing.getLocation()
                                : "",
                        "Service Location"
                );

        TextField availability =
                field(
                        editing
                                ? existing.getAvailability()
                                : "",
                        "Availability"
                );

        TextField duration =
                field(
                        editing
                                ? existing.getDuration()
                                : "",
                        "Service Duration"
                );

        TextField price =
                field(
                        editing
                                ? String.valueOf(
                                existing.getPrice()
                        )
                                : "",
                        "Price"
                );

        ComboBox<String> pricingUnit =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "person",
                                "day",
                                "hour",
                                "booking",
                                "vehicle",
                                "room",
                                "trip"
                        )
                );

        pricingUnit.setValue(
                editing
                        ? existing.getPricingUnit()
                        : "booking"
        );

        styleComboBox(
                pricingUnit
        );

        pricingUnit.setMaxWidth(
                Double.MAX_VALUE
        );

        TextField capacity =
                field(
                        editing
                                ? String.valueOf(
                                existing.getCapacity()
                        )
                                : "",
                        "Service Capacity"
                );

        TextField serviceArea =
                field(
                        editing
                                ? existing.getServiceArea()
                                : "",
                        "Service Area"
                );

        TextField provider =
                field(
                        editing
                                ? existing.getProvider()
                                : "",
                        "Provider / Contact Person"
                );

        TextField serviceType =
                field(
                        editing
                                ? existing.getServiceType()
                                : "",
                        "Service Type"
                );

        TextArea description =
                new TextArea(
                        editing
                                ? existing.getDescription()
                                : ""
                );

        description.setPromptText(
                "Describe your service..."
        );

        description.setPrefRowCount(
                4
        );

        description.setWrapText(
                true
        );

        description.setStyle(
                inputStyle()
        );

        TextArea inclusions =
                new TextArea(
                        editing
                                ? existing.getInclusions()
                                : ""
                );

        inclusions.setPromptText(
                "Add each inclusion on a new line"
        );

        inclusions.setPrefRowCount(
                5
        );

        inclusions.setWrapText(
                true
        );

        inclusions.setStyle(
                inputStyle()
        );

        Button selectImages = outlineButton("+ Select Service Images");
        Label selectedImagesLabel = label("No images selected", 10, MUTED, false);
        List<File> selectedImageFiles = new ArrayList<>();
        if (editing && existing.getImageUrls() != null && !existing.getImageUrls().isEmpty()) {
            selectedImagesLabel.setText(existing.getImageUrls().size() + " image(s) already stored in Cloudinary");
        }
        selectImages.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Select Service Images");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.webp"));
            List<File> picked = chooser.showOpenMultipleDialog(HomeStage.homeStage);
            if (picked != null && !picked.isEmpty()) {
                selectedImageFiles.clear();
                selectedImageFiles.addAll(picked);
                selectedImagesLabel.setText(selectedImageFiles.size() + " image(s) selected for Cloudinary upload");
            }
        });

        form.getChildren().addAll(

                sectionLabel(
                        "BASIC SERVICE INFORMATION"
                ),

                formLabel(
                        "Service Name"
                ),

                name,

                formLabel(
                        "Service Category"
                ),

                category,

                formLabel(
                        "Location"
                ),

                location,

                formLabel(
                        "Availability"
                ),

                availability,

                formLabel(
                        "Service Duration"
                ),

                duration,

                sectionLabel(
                        "PRICING & CAPACITY"
                ),

                formLabel(
                        "Price"
                ),

                price,

                formLabel(
                        "Pricing Unit"
                ),

                pricingUnit,

                formLabel(
                        "Service Capacity"
                ),

                capacity,

                sectionLabel(
                        "PARTNER INFORMATION"
                ),

                formLabel(
                        "Service Area"
                ),

                serviceArea,

                formLabel(
                        "Provider / Contact Person"
                ),

                provider,

                formLabel(
                        "Service Type"
                ),

                serviceType,

                sectionLabel(
                        "SERVICE DETAILS"
                ),

                formLabel(
                        "Description"
                ),

                description,

                formLabel(
                        "Inclusions"
                ),

                inclusions,

                sectionLabel("SERVICE IMAGES"),
                selectImages,
                selectedImagesLabel
        );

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
                            name.getText()
                                    .trim()
                                    .isEmpty()
                            ||
                            category.getValue() == null
                            ||
                            location.getText()
                                    .trim()
                                    .isEmpty()
                            ||
                            price.getText()
                                    .trim()
                                    .isEmpty()
                    ) {

                        showError(
                                "Service name, category, location and price are required."
                        );

                        event.consume();

                        return;
                    }

                    int servicePrice =
                            parseInt(
                                    price.getText(),
                                    -1
                            );

                    int serviceCapacity =
                            parseInt(
                                    capacity.getText(),
                                    10
                            );

                    if (
                            servicePrice < 0
                    ) {

                        showError(
                                "Please enter a valid numeric price."
                        );

                        event.consume();

                        return;
                    }

                    if (
                            serviceCapacity <= 0
                    ) {

                        showError(
                                "Service capacity must be greater than zero."
                        );

                        event.consume();

                        return;
                    }

                    LoggedInUser currentUser = Login.getCurrentUser();
                    if (currentUser == null || currentUser.getUid() == null || currentUser.getUid().trim().isEmpty()) {
                        showError("Partner session not found. Please log in again.");
                        event.consume();
                        return;
                    }

                    PartnerService target;
                    if (editing) {
                        target = existing;
                        target.setName(name.getText().trim());
                        target.setCategory(category.getValue());
                        target.setLocation(location.getText().trim());
                        target.setAvailability(availability.getText().trim());
                        target.setDuration(duration.getText().trim());
                        target.setPrice(servicePrice);
                        target.setPricingUnit(pricingUnit.getValue());
                        target.setCapacity(serviceCapacity);
                        if (target.getCurrentBookings() > target.getCapacity()) target.setCurrentBookings(target.getCapacity());
                        target.setServiceArea(serviceArea.getText().trim());
                        target.setProvider(provider.getText().trim());
                        target.setServiceType(serviceType.getText().trim());
                        target.setDescription(description.getText().trim());
                        target.setInclusions(inclusions.getText().trim());
                    } else {
                        target = new PartnerService();
                        target.setPartnerUid(currentUser.getUid().trim());
                        target.setPartnerName(currentUser.getDisplayName());
                        target.setName(name.getText().trim());
                        target.setCategory(category.getValue());
                        target.setLocation(location.getText().trim());
                        target.setAvailability(availability.getText().trim());
                        target.setDuration(duration.getText().trim());
                        target.setPrice(servicePrice);
                        target.setPricingUnit(pricingUnit.getValue());
                        target.setCapacity(serviceCapacity);
                        target.setCurrentBookings(0);
                        target.setStatus("Draft");
                        target.setServiceArea(serviceArea.getText().trim());
                        target.setProvider(provider.getText().trim());
                        target.setServiceType(serviceType.getText().trim());
                        target.setDescription(description.getText().trim());
                        target.setInclusions(inclusions.getText().trim());
                    }

                    if (!selectedImageFiles.isEmpty()) {
                        for (File imageFile : selectedImageFiles) {
                            String url = imageUploadController.imageUpload(imageFile);
                            if (url != null && !url.trim().isEmpty()) target.getImageUrls().add(url.trim());
                        }
                    }

                    boolean saved = editing ? serviceDao.update(target) : serviceDao.create(target) != null;
                    if (!saved) {
                        showError("Unable to save service in Firebase. Please try again.");
                        event.consume();
                        return;
                    }

                    if (!editing && currentUser != null) {
                        subscriptionController.syncPartnerServiceUsage(currentUser.getUid());
                    }
                    initializeServices();
                    refreshServices();
                    refreshSummary();
                }
        );

        dialog.showAndWait();
    }

    private void showUpgradeAlert() {
    Dialog<ButtonType> dialog = new Dialog<>();
    dialog.setTitle("Upgrade to Premium");
    dialog.setHeaderText(null);
    ButtonType laterType = new ButtonType("Maybe Later", ButtonBar.ButtonData.CANCEL_CLOSE);
    ButtonType upgradeType = new ButtonType("Upgrade to Premium", ButtonBar.ButtonData.OK_DONE);
    dialog.getDialogPane().getButtonTypes().addAll(laterType, upgradeType);
    Label close = new Label("×"); close.setStyle("-fx-text-fill:#D8D8D8;-fx-font-size:28px;-fx-font-weight:bold;-fx-cursor:hand;"); close.setOnMouseClicked(e -> dialog.close());
    StackPane iconBox = new StackPane(); iconBox.setPrefSize(74,74); iconBox.setMaxSize(74,74); iconBox.setStyle("-fx-background-color:#35131D;-fx-border-color:#FF2452;-fx-border-width:1px;-fx-background-radius:16px;-fx-border-radius:16px;");
    Label icon = new Label("⚠"); icon.setStyle("-fx-text-fill:#FF3B62;-fx-font-size:36px;-fx-font-weight:bold;"); iconBox.getChildren().add(icon);
    Label badge = new Label("●  FREE PLAN"); badge.setStyle("-fx-text-fill:#E7E7E7;-fx-font-size:12px;-fx-font-weight:bold;-fx-background-color:#242B29;-fx-border-color:#3C4541;-fx-border-radius:14px;-fx-background-radius:14px;-fx-padding:6px 12px;");
    Label heading = new Label("Service Limit Reached"); heading.setStyle("-fx-text-fill:#FFFFFF;-fx-font-size:23px;-fx-font-weight:bold;");
    Label body = new Label("You have reached the maximum number of services\nallowed on your current plan."); body.setWrapText(true); body.setAlignment(Pos.CENTER); body.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); body.setStyle("-fx-text-fill:#D5D5D5;-fx-font-size:15px;-fx-line-spacing:3px;");
    VBox usage = new VBox(12); usage.setPadding(new Insets(18,16,16,16)); usage.setStyle("-fx-background-color:#171D1B;-fx-border-color:#5A202D;-fx-border-width:1px;-fx-background-radius:14px;-fx-border-radius:14px;");
    HBox header = new HBox(); header.setAlignment(Pos.CENTER_LEFT); Label used = new Label("SERVICES USED"); used.setStyle("-fx-text-fill:#C9C9C9;-fx-font-size:13px;-fx-font-weight:bold;"); Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS); Label count = new Label("1 / 1 Max"); count.setStyle("-fx-text-fill:#FF4D70;-fx-font-size:16px;-fx-font-weight:bold;"); header.getChildren().addAll(used,sp,count);
    ProgressBar progress = new ProgressBar(1.0); progress.setMaxWidth(Double.MAX_VALUE); progress.setPrefHeight(8); progress.setStyle("-fx-accent:#FF2452;-fx-control-inner-background:#343A38;");
    Label info = new Label("ⓘ  Your Free plan allows only 1 service listing."); info.setWrapText(true); info.setStyle("-fx-text-fill:#FF7892;-fx-font-size:13px;-fx-font-weight:bold;"); usage.getChildren().addAll(header,progress,info);
    Label upgradeInfo = new Label("Upgrade your plan to add more services and unlock additional\nbusiness features."); upgradeInfo.setWrapText(true); upgradeInfo.setAlignment(Pos.CENTER); upgradeInfo.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); upgradeInfo.setStyle("-fx-text-fill:#B7BDBA;-fx-font-size:13px;-fx-line-spacing:3px;");
    VBox main = new VBox(16,iconBox,badge,heading,body,usage,upgradeInfo); main.setAlignment(Pos.CENTER); main.setPadding(new Insets(24,28,22,28)); main.setPrefWidth(520); main.setStyle("-fx-background-color:#101614;");
    BorderPane wrapper = new BorderPane(main); wrapper.setTop(close); BorderPane.setAlignment(close,Pos.TOP_RIGHT); BorderPane.setMargin(close,new Insets(8,10,0,0)); wrapper.setStyle("-fx-background-color:#101614;-fx-border-color:#29312E;-fx-border-width:1px;-fx-background-radius:16px;-fx-border-radius:16px;");
    dialog.getDialogPane().setContent(wrapper); dialog.getDialogPane().setStyle("-fx-background-color:#101614;-fx-padding:0;");
    Button up=(Button)dialog.getDialogPane().lookupButton(upgradeType); up.setStyle("-fx-background-color:#FF2452;-fx-text-fill:#FFFFFF;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:10px;-fx-padding:11px 22px;"); Button later=(Button)dialog.getDialogPane().lookupButton(laterType); later.setStyle("-fx-background-color:transparent;-fx-text-fill:#D7DAD9;-fx-font-size:14px;-fx-border-color:#46504C;-fx-border-radius:10px;-fx-background-radius:10px;-fx-padding:11px 22px;");
    dialog.showAndWait(); if(dialog.getResult()==upgradeType) HomeStage.homeStage.setScene(new PartnerSubscriptionView().getPartnerSubscriptionViewScene(() -> HomeStage.homeStage.setScene(scene)));
}

    // =========================================================
    // SERVICE DETAILS
    // =========================================================

    private void showServiceDetails(
            PartnerService service
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Service Details"
        );

        dialog.setHeaderText(
                service.getName()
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

        content.getChildren().addAll(

                detailRow(
                        "Category",
                        service.getCategory()
                ),

                detailRow(
                        "Location",
                        service.getLocation()
                ),

                detailRow(
                        "Availability",
                        service.getAvailability()
                ),

                detailRow(
                        "Duration",
                        service.getDuration()
                ),

                detailRow(
                        "Price",
                        "₹" +
                                String.format(
                                        "%,d",
                                        service.getPrice()
                                ) +
                                " / " +
                                service.getPricingUnit()
                ),

                detailRow(
                        "Capacity",
                        service.getCapacity() +
                                " total bookings"
                ),

                detailRow(
                        "Current Bookings",
                        service.getCurrentBookings() +
                                " / " +
                                service.getCapacity()
                ),

                detailRow(
                        "Service Area",
                        service.getServiceArea()
                ),

                detailRow(
                        "Provider",
                        service.getProvider()
                ),

                detailRow(
                        "Service Type",
                        service.getServiceType()
                ),

                detailRow(
                        "Status",
                        service.getStatus()
                ),

                detailRow(
                        "Description",
                        service.getDescription()
                ),

                detailRow(
                        "Inclusions",
                        service.getInclusions()
                )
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

    // =========================================================
    // MANAGE SERVICE
    // =========================================================

    private void showManageService(
            PartnerService service
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Manage Service"
        );

        dialog.setHeaderText(
                service.getName()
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

        Label bookingTitle =
                label(
                        "BOOKING MANAGEMENT",
                        11,
                        MUTED,
                        true
                );

        Label bookings =
                label(
                        "Current Bookings: " +
                                service.getCurrentBookings() +
                                " / " +
                                service.getCapacity(),
                        15,
                        WHITE,
                        true
                );

        ProgressBar progress =
                new ProgressBar(
                        service.getCapacity() == 0
                                ? 0
                                : (double)
                                service.getCurrentBookings() /
                                service.getCapacity()
                );

        progress.setMaxWidth(
                Double.MAX_VALUE
        );

        Button addBooking =
                primaryButton(
                        "+ Add Booking"
                );

        addBooking.setOnAction(
                e -> {

                    if (
                            service.getCurrentBookings() <
                                    service.getCapacity()
                    ) {

                        service.setCurrentBookings(service.getCurrentBookings() + 1);
                        serviceDao.update(service);

                        bookings.setText(
                                "Current Bookings: " +
                                        service.getCurrentBookings() +
                                        " / " +
                                        service.getCapacity()
                        );

                        progress.setProgress(
                                (double)
                                        service.getCurrentBookings() /
                                        service.getCapacity()
                        );

                        refreshServices();
                        refreshSummary();

                    } else {

                        showError(
                                "Service capacity has been reached."
                        );
                    }
                }
        );

        Button removeBooking =
                outlineButton(
                        "Remove Booking"
                );

        removeBooking.setOnAction(
                e -> {

                    if (
                            service.getCurrentBookings() > 0
                    ) {

                        service.setCurrentBookings(service.getCurrentBookings() - 1);
                        serviceDao.update(service);

                        bookings.setText(
                                "Current Bookings: " +
                                        service.getCurrentBookings() +
                                        " / " +
                                        service.getCapacity()
                        );

                        progress.setProgress(
                                (double)
                                        service.getCurrentBookings() /
                                        service.getCapacity()
                        );

                        refreshServices();
                        refreshSummary();
                    }
                }
        );

        HBox bookingActions =
                new HBox(8);

        bookingActions.getChildren()
                .addAll(
                        addBooking,
                        removeBooking
                );

        Label operations =
                label(
                        "SERVICE OPERATIONS",
                        11,
                        MUTED,
                        true
                );

        ComboBox<String> serviceStatus =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "Published",
                                "Draft",
                                "Unpublished"
                        )
                );

        serviceStatus.setValue(
                service.getStatus()
        );

        serviceStatus.setMaxWidth(
                Double.MAX_VALUE
        );

        styleComboBox(
                serviceStatus
        );

        Button updateStatus =
                primaryButton(
                        "Update Status"
                );

        updateStatus.setOnAction(
                e -> {

                    service.setStatus(serviceStatus.getValue());
                    if (!serviceDao.update(service)) {
                        showError("Unable to update service status in Firebase.");
                        return;
                    }
                    initializeServices();
                    refreshServices();
                    refreshSummary();

                    showAlert(
                            "Service Updated",
                            "Service status has been updated successfully."
                    );
                }
        );

        TextArea notes =
                new TextArea();

        notes.setPromptText(
                "Add internal service management notes..."
        );

        notes.setPrefRowCount(
                4
        );

        notes.setWrapText(
                true
        );

        notes.setStyle(
                inputStyle()
        );

        content.getChildren().addAll(

                bookingTitle,

                bookings,

                progress,

                bookingActions,

                operations,

                formLabel(
                        "Service Status"
                ),

                serviceStatus,

                updateStatus,

                formLabel(
                        "Internal Notes"
                ),

                notes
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
    // DELETE SERVICE
    // =========================================================

    private void deleteService(
            PartnerService service
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Delete Service"
        );

        alert.setHeaderText(
                "Delete " +
                        service.getName() +
                        "?"
        );

        alert.setContentText(
                "This will permanently remove the service from your partner service list."
        );

        if (
                alert.showAndWait()
                        .orElse(
                                ButtonType.CANCEL
                        )
                        ==
                        ButtonType.OK
        ) {

            if (!serviceDao.delete(service.getServiceId())) {
                showError("Unable to delete service from Firebase.");
                return;
            }
            services.remove(service);
            if (Login.getCurrentUser() != null) {
                subscriptionController.syncPartnerServiceUsage(Login.getCurrentUser().getUid());
            }
            refreshServices();
            refreshSummary();
        }
    }

    // =========================================================
    // SUMMARY CARD
    // =========================================================

    private VBox summaryCard(
            String value,
            String title
    ) {

        VBox card =
                new VBox(5);

        card.setPadding(
                new Insets(16)
        );

        card.setPrefWidth(
                190
        );

        card.setMinHeight(
                95
        );

        card.setMaxWidth(
                Double.MAX_VALUE
        );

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

    // =========================================================
    // DETAIL ROW
    // =========================================================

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

    // =========================================================
    // STATUS LABEL
    // =========================================================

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

    // =========================================================
    // FORM FIELD
    // =========================================================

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
    // SECTION LABEL
    // =========================================================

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

    // =========================================================
    // COMBO BOX STYLE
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
                        "-fx-background-radius:9;" +
                        "-fx-padding:2;"
        );
    }

    // =========================================================
    // TEXT AREA / INPUT STYLE
    // =========================================================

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
    // SERVICE ICON
    // =========================================================

    private String getServiceIcon(
            String category
    ) {

        if (
                category == null
        ) {
            return "✦";
        }

        switch (
                category
        ) {

            case "Transport":
                return "🚐";

            case "Guide":
                return "🧭";

            case "Stay":
                return "🏨";

            case "Camping":
                return "⛺";

            case "Equipment Rental":
                return "🎒";

            case "Food & Catering":
                return "🍽";

            case "Photography":
                return "📷";

            case "Adventure Activity":
                return "⛰";

            case "Travel Assistance":
                return "🛟";

            default:
                return "✦";
        }
    }

    // =========================================================
    // IMAGE BACKGROUND
    // =========================================================

    private String imageBackground(
            String name
    ) {

        int hash =
                Math.abs(
                        name == null
                                ? 0
                                : name.hashCode()
                );

        String[] backgrounds = {

                "#173B35",
                "#263C52",
                "#3A2E21",
                "#243B2A",
                "#302746"
        };

        return backgrounds[
                hash %
                        backgrounds.length
                ];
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
    // COUNT STATUS
    // =========================================================

    private int countStatus(
            String status
    ) {

        int count =
                0;

        for (
                PartnerService service :
                services
        ) {

            if (
                    status.equals(
                            service.getStatus()
                    )
            ) {

                count++;
            }
        }

        return count;
    }

    // =========================================================
    // DASHBOARD SERVICE STATISTICS
    // =========================================================

    public static int getTotalServices() {
        LoggedInUser user = Login.getCurrentUser();
        if (user == null || user.getUid() == null || user.getUid().trim().isEmpty()) return 0;
        return new PartnerServiceDao().getByPartnerUid(user.getUid().trim()).size();
    }

    public static int getActiveServices() {
        LoggedInUser user = Login.getCurrentUser();
        if (user == null || user.getUid() == null || user.getUid().trim().isEmpty()) return 0;
        int count = 0;
        for (PartnerService service : new PartnerServiceDao().getByPartnerUid(user.getUid().trim())) {
            if ("Published".equals(service.getStatus())) count++;
        }
        return count;
    }

    public static int getInactiveServices() {
        LoggedInUser user = Login.getCurrentUser();
        if (user == null || user.getUid() == null || user.getUid().trim().isEmpty()) return 0;
        int count = 0;
        for (PartnerService service : new PartnerServiceDao().getByPartnerUid(user.getUid().trim())) {
            if (!"Published".equals(service.getStatus())) count++;
        }
        return count;
    }

    // =========================================================
    // TOTAL BOOKINGS
    // =========================================================

    private int getTotalBookings() {

        int total =
                0;

        for (
                PartnerService service :
                services
        ) {

            total +=
                    service.getCurrentBookings();
        }

        return total;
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

    // =========================================================
    // ERROR ALERT
    // =========================================================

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
    // NAVIGATION
    // =========================================================

    private void navigate(
            String key
    ) {

        if (
                HomeStage.homeStage == null
        ) {
            return;
        }

        switch (
                key
        ) {

            case "Dashboard":

                HomeStage.homeStage.setScene(
                        new PartnerDashboard(
                                key
                        )
                                .getPartnerDashboardScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Services":

                break;

            case "Explore Services & Brands":

                HomeStage.homeStage.setScene(
                        new PartnerExploreServices_Brands()
                                .getExploreViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Explore Organizer & Brand":

                HomeStage.homeStage.setScene(
                        new PartnerExploreServices_Brands()
                                .getExploreViewScene(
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
                        new PartnerChatView()
                                .getPartnerChatViewScene(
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
                        new PartnerSubscriptionView()
                                .getPartnerSubscriptionViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        new PartnerProfileView()
                                .getPartnerProfileViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new PartnerNotificationView()
                                .getPartnerNotificationViewScene(
                                        () ->
                                                HomeStage.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Support":

                HomeStage.homeStage.setScene(
                        new PartnerSupportView()
                                .getSupportViewScene(
                                        () ->
                                                HomeStage.homeStage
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
