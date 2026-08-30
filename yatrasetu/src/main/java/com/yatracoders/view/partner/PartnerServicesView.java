package com.yatracoders.view.partner;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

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

    // =========================================================
    // DATA
    // =========================================================

    private static final List<Service> services =
            new ArrayList<>();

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

    // =========================================================
    // SCENE
    // =========================================================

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

        // =====================================================
        // SIDEBAR
        // =====================================================

        root.setLeft(
                new Sidebar()
                        .createSidebar(
                                holder,
                                "Partner",
                                "Services"
                        )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "Services",
                                "Create, manage and monitor your travel services"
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
    // INITIAL DATA
    // =========================================================

    private void initializeServices() {

        if (!services.isEmpty()) {
            return;
        }

        Service transport =
                new Service(
                        "Premium Tempo Traveller",
                        "Transport",
                        "Pune, Maharashtra",
                        "Available Daily",
                        "1 Day / Custom",
                        4500,
                        20,
                        14,
                        "Published",
                        "Pune",
                        "Partner Transport Team",
                        "AC Vehicle",
                        "Comfortable AC tempo traveller service for treks, tours, group travel and long-distance journeys."
                );

        transport.inclusions =
                "AC Vehicle\nProfessional Driver\nFuel Included\nPickup and Drop";

        transport.imageFiles.add(null);
        transport.imageFiles.add(null);
        transport.imageFiles.add(null);

        Service guide =
                new Service(
                        "Certified Trek Guide",
                        "Guide",
                        "Lonavala, Maharashtra",
                        "Weekends & Holidays",
                        "Full Day",
                        2500,
                        15,
                        8,
                        "Published",
                        "Lonavala",
                        "Adventure Guide Team",
                        "Moderate to Difficult",
                        "Experienced trek guide service with route planning, group coordination and basic safety support."
                );

        guide.inclusions =
                "Certified Guide\nRoute Planning\nSafety Briefing\nGroup Coordination";

        guide.imageFiles.add(null);
        guide.imageFiles.add(null);

        Service stay =
                new Service(
                        "Hilltop Camping Stay",
                        "Stay",
                        "Pawna Lake, Maharashtra",
                        "Advance Booking Required",
                        "1 Night",
                        1800,
                        30,
                        12,
                        "Draft",
                        "Pawna Lake",
                        "Camping Hospitality Team",
                        "Outdoor Stay",
                        "Scenic camping stay with tents, meals, bonfire area and beautiful outdoor surroundings."
                );

        stay.inclusions =
                "Tent Stay\nDinner\nBreakfast\nBonfire Area";

        stay.imageFiles.add(null);
        stay.imageFiles.add(null);
        stay.imageFiles.add(null);

        services.add(
                transport
        );

        services.add(
                guide
        );

        services.add(
                stay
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
                e ->
                        showServiceEditor(
                                null
                        )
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
                Service service :
                services
        ) {

            boolean searchMatch =
                    search.isEmpty()
                            ||
                            service.name
                                    .toLowerCase()
                                    .contains(
                                            search
                                    )
                            ||
                            service.category
                                    .toLowerCase()
                                    .contains(
                                            search
                                    )
                            ||
                            service.location
                                    .toLowerCase()
                                    .contains(
                                            search
                                    );

            boolean statusMatch =
                    "All Services".equals(
                            filter
                    )
                            ||
                            service.status.equals(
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
            Service service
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
                        service.name,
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
                        service.status
                );

        titleRow.getChildren().addAll(
                title,
                status
        );

        Label category =
                label(
                        "Category: " +
                                service.category,
                        12,
                        ORANGE,
                        true
                );

        Label location =
                label(
                        "📍 " +
                                service.location,
                        12,
                        MUTED,
                        false
                );

        HBox info =
                new HBox(18);

        info.getChildren().addAll(

                infoItem(
                        "🕒",
                        service.availability
                ),

                infoItem(
                        "⏱",
                        service.duration
                ),

                infoItem(
                        "📦",
                        service.currentBookings +
                                "/" +
                                service.capacity +
                                " bookings"
                )
        );

        Label price =
                label(
                        "₹" +
                                String.format(
                                        "%,d",
                                        service.price
                                ) +
                                " / " +
                                service.pricingUnit,
                        16,
                        ORANGE,
                        true
                );

        Label serviceArea =
                label(
                        "Service Area: " +
                                service.serviceArea,
                        11,
                        TEXT,
                        false
                );

        Label provider =
                label(
                        "Provider: " +
                                service.provider,
                        11,
                        TEXT,
                        false
                );

        Label serviceType =
                label(
                        "Type: " +
                                service.serviceType,
                        11,
                        TEXT,
                        false
                );

        Label description =
                label(
                        service.description,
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
                        service.status.equals(
                                "Published"
                        )
                                ? "Unpublish"
                                : "Publish"
                );

        publish.setOnAction(
                e -> {

                    if (
                            service.status.equals(
                                    "Published"
                            )
                    ) {

                        service.status =
                                "Unpublished";

                    } else {

                        service.status =
                                "Published";
                    }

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

        private final Service service;

        private int currentIndex =
                0;

        private final ImageView imageView =
                new ImageView();

        private final StackPane imageBox =
                new StackPane();

        private final Label countLabel =
                new Label();

        ImageCarousel(
                Service service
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
                                service.imageFiles.isEmpty()
                        ) {
                            return;
                        }

                        currentIndex--;

                        if (
                                currentIndex < 0
                        ) {

                            currentIndex =
                                    service.imageFiles.size() - 1;
                        }

                        loadImage();
                    }
            );

            next.setOnAction(
                    e -> {

                        if (
                                service.imageFiles.isEmpty()
                        ) {
                            return;
                        }

                        currentIndex++;

                        if (
                                currentIndex >=
                                        service.imageFiles.size()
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

            imageBox.getChildren()
                    .removeIf(
                            node ->
                                    node instanceof VBox
                    );

            if (
                    service.imageFiles.isEmpty()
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
                            service.imageFiles.size()
            ) {

                currentIndex =
                        0;
            }

            countLabel.setText(
                    "Image " +
                            (currentIndex + 1) +
                            " / " +
                            service.imageFiles.size()
            );

            File file =
                    service.imageFiles.get(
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

                    imageBox.setStyle(
                            "-fx-background-color:#101814;" +
                                    "-fx-background-radius:14;"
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

            imageBox.setStyle(
                    "-fx-background-color:" +
                            imageBackground(
                                    service.name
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
                                    service.category
                            ),
                            42,
                            WHITE,
                            true
                    );

            Label name =
                    label(
                            service.name,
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

    private void addImages(
            Service service
    ) {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Select Service Images"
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

        List<File> files =
                chooser.showOpenMultipleDialog(
                        Login.homeStage
                );

        if (
                files == null
                        ||
                        files.isEmpty()
        ) {
            return;
        }

        service.imageFiles.clear();

        service.imageFiles.addAll(
                files
        );

        refreshServices();
    }

    // =========================================================
    // CREATE / EDIT SERVICE
    // =========================================================

    private void showServiceEditor(
            Service existing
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
                                ? existing.name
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
                        ? existing.category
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
                                ? existing.location
                                : "",
                        "Service Location"
                );

        TextField availability =
                field(
                        editing
                                ? existing.availability
                                : "",
                        "Availability"
                );

        TextField duration =
                field(
                        editing
                                ? existing.duration
                                : "",
                        "Service Duration"
                );

        TextField price =
                field(
                        editing
                                ? String.valueOf(
                                existing.price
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
                        ? existing.pricingUnit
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
                                existing.capacity
                        )
                                : "",
                        "Service Capacity"
                );

        TextField serviceArea =
                field(
                        editing
                                ? existing.serviceArea
                                : "",
                        "Service Area"
                );

        TextField provider =
                field(
                        editing
                                ? existing.provider
                                : "",
                        "Provider / Contact Person"
                );

        TextField serviceType =
                field(
                        editing
                                ? existing.serviceType
                                : "",
                        "Service Type"
                );

        TextArea description =
                new TextArea(
                        editing
                                ? existing.description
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
                                ? existing.inclusions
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

                inclusions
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

                    if (editing) {

                        existing.name =
                                name.getText()
                                        .trim();

                        existing.category =
                                category.getValue();

                        existing.location =
                                location.getText()
                                        .trim();

                        existing.availability =
                                availability.getText()
                                        .trim();

                        existing.duration =
                                duration.getText()
                                        .trim();

                        existing.price =
                                servicePrice;

                        existing.pricingUnit =
                                pricingUnit.getValue();

                        existing.capacity =
                                serviceCapacity;

                        if (
                                existing.currentBookings >
                                        existing.capacity
                        ) {

                            existing.currentBookings =
                                    existing.capacity;
                        }

                        existing.serviceArea =
                                serviceArea.getText()
                                        .trim();

                        existing.provider =
                                provider.getText()
                                        .trim();

                        existing.serviceType =
                                serviceType.getText()
                                        .trim();

                        existing.description =
                                description.getText()
                                        .trim();

                        existing.inclusions =
                                inclusions.getText()
                                        .trim();

                    } else {

                        Service newService =
                                new Service(
                                        name.getText()
                                                .trim(),
                                        category.getValue(),
                                        location.getText()
                                                .trim(),
                                        availability.getText()
                                                .trim(),
                                        duration.getText()
                                                .trim(),
                                        servicePrice,
                                        serviceCapacity,
                                        0,
                                        "Draft",
                                        serviceArea.getText()
                                                .trim(),
                                        provider.getText()
                                                .trim(),
                                        serviceType.getText()
                                                .trim(),
                                        description.getText()
                                                .trim()
                                );

                        newService.pricingUnit =
                                pricingUnit.getValue();

                        newService.inclusions =
                                inclusions.getText()
                                        .trim();

                        services.add(
                                newService
                        );
                    }

                    refreshServices();
                    refreshSummary();
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // SERVICE DETAILS
    // =========================================================

    private void showServiceDetails(
            Service service
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Service Details"
        );

        dialog.setHeaderText(
                service.name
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
                        service.category
                ),

                detailRow(
                        "Location",
                        service.location
                ),

                detailRow(
                        "Availability",
                        service.availability
                ),

                detailRow(
                        "Duration",
                        service.duration
                ),

                detailRow(
                        "Price",
                        "₹" +
                                String.format(
                                        "%,d",
                                        service.price
                                ) +
                                " / " +
                                service.pricingUnit
                ),

                detailRow(
                        "Capacity",
                        service.capacity +
                                " total bookings"
                ),

                detailRow(
                        "Current Bookings",
                        service.currentBookings +
                                " / " +
                                service.capacity
                ),

                detailRow(
                        "Service Area",
                        service.serviceArea
                ),

                detailRow(
                        "Provider",
                        service.provider
                ),

                detailRow(
                        "Service Type",
                        service.serviceType
                ),

                detailRow(
                        "Status",
                        service.status
                ),

                detailRow(
                        "Description",
                        service.description
                ),

                detailRow(
                        "Inclusions",
                        service.inclusions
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
            Service service
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Manage Service"
        );

        dialog.setHeaderText(
                service.name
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
                                service.currentBookings +
                                " / " +
                                service.capacity,
                        15,
                        WHITE,
                        true
                );

        ProgressBar progress =
                new ProgressBar(
                        service.capacity == 0
                                ? 0
                                : (double)
                                service.currentBookings /
                                service.capacity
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
                            service.currentBookings <
                                    service.capacity
                    ) {

                        service.currentBookings++;

                        bookings.setText(
                                "Current Bookings: " +
                                        service.currentBookings +
                                        " / " +
                                        service.capacity
                        );

                        progress.setProgress(
                                (double)
                                        service.currentBookings /
                                        service.capacity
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
                            service.currentBookings > 0
                    ) {

                        service.currentBookings--;

                        bookings.setText(
                                "Current Bookings: " +
                                        service.currentBookings +
                                        " / " +
                                        service.capacity
                        );

                        progress.setProgress(
                                (double)
                                        service.currentBookings /
                                        service.capacity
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
                service.status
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

                    service.status =
                            serviceStatus.getValue();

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
            Service service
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
                        service.name +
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

            services.remove(
                    service
            );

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
                Service service :
                services
        ) {

            if (
                    status.equals(
                            service.status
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

        return services.size();
    }

    public static int getActiveServices() {

        int count =
                0;

        for (
                Service service :
                services
        ) {

            if (
                    "Published".equals(
                            service.status
                    )
            ) {

                count++;
            }
        }

        return count;
    }

    public static int getInactiveServices() {

        int count =
                0;

        for (
                Service service :
                services
        ) {

            if (
                    !"Published".equals(
                            service.status
                    )
            ) {

                count++;
            }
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
                Service service :
                services
        ) {

            total +=
                    service.currentBookings;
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
    // SERVICE MODEL
    // =========================================================

    private static class Service {

        String name;

        String category;

        String location;

        String availability;

        String duration;

        int price;

        String pricingUnit =
                "booking";

        int capacity;

        int currentBookings;

        String status;

        String serviceArea;

        String provider;

        String serviceType;

        String description;

        String inclusions =
                "Not specified";

        List<File> imageFiles =
                new ArrayList<>();

        Service(
                String name,
                String category,
                String location,
                String availability,
                String duration,
                int price,
                int capacity,
                int currentBookings,
                String status,
                String serviceArea,
                String provider,
                String serviceType,
                String description
        ) {

            this.name =
                    name;

            this.category =
                    category;

            this.location =
                    location;

            this.availability =
                    availability;

            this.duration =
                    duration;

            this.price =
                    price;

            this.capacity =
                    capacity;

            this.currentBookings =
                    currentBookings;

            this.status =
                    status;

            this.serviceArea =
                    serviceArea;

            this.provider =
                    provider;

            this.serviceType =
                    serviceType;

            this.description =
                    description;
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
                        new PartnerDashboard(
                                key
                        )
                                .getPartnerDashboardScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Services":

                break;

            case "Explore Services & Brands":

                Login.homeStage.setScene(
                        new PartnerExploreServices_Brands()
                                .getExploreViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Explore Organizer & Brand":

                Login.homeStage.setScene(
                        new PartnerExploreServices_Brands()
                                .getExploreViewScene(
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
                        new PartnerChatView()
                                .getPartnerChatViewScene(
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
                        new PartnerSubscriptionView()
                                .getPartnerSubscriptionViewScene(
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
                        new PartnerProfileView()
                                .getPartnerProfileViewScene(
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
                        new PartnerNotificationView()
                                .getPartnerNotificationViewScene(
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
                        new PartnerSupportView()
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