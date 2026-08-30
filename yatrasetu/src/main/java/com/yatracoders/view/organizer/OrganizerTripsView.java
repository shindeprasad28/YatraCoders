package com.yatracoders.view.organizer;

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

public class OrganizerTripsView {

    private Scene scene;

    // =========================================================
    // DATA
    // =========================================================

    private final List<Trip> trips = new ArrayList<>();

    private VBox tripContainer;

    private TextField searchField;

    private ComboBox<String> statusFilter;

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
    private static final String BLUE = "#4DA3FF";

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getOrganizerTripsViewScene(
            Runnable callBackScene
    ) {

        initializeTrips();

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                this::navigate
        );

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        pageRoot.setLeft(
                new Sidebar().createSidebar(
                        sceneHolder,
                        "Organizer",
                        "Trips"
                )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        pageRoot.setTop(
                new TopBar().createTopBar(
                        sceneHolder,
                        "Trips",
                        "Create, manage and monitor all your travel experiences"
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

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        return scene;
    }

    // =========================================================
    // INITIAL DATA
    // =========================================================

    private void initializeTrips() {

        if (!trips.isEmpty()) {
            return;
        }

        Trip rajmachi =
                new Trip(
                        "Rajmachi Night Trek",
                        "Rajmachi, Maharashtra",
                        "18 Sep 2026",
                        "2 Days",
                        1499,
                        20,
                        14,
                        "Published",
                        "Pune Station",
                        "Adventure Trails Team",
                        "Moderate",
                        "Night trek to Rajmachi Fort with camping and sunrise experience."
                );

        Trip harihar =
                new Trip(
                        "Harihar Fort Trek",
                        "Nashik, Maharashtra",
                        "21 Sep 2026",
                        "1 Day",
                        1299,
                        15,
                        8,
                        "Published",
                        "Nashik Bus Stand",
                        "Mountain Explorers",
                        "Moderate",
                        "Famous vertical rock-cut steps and panoramic Sahyadri views."
                );

        Trip konkan =
                new Trip(
                        "Konkan Coastal Camp",
                        "Konkan, Maharashtra",
                        "27 Sep 2026",
                        "3 Days",
                        2199,
                        20,
                        12,
                        "Draft",
                        "Pune Station",
                        "Coastal Adventure Team",
                        "Easy",
                        "Beach camping, coastal sightseeing, local food and sunset experiences."
                );

        // Demo image placeholders are generated with colored cards
        // if actual images are not selected.
        rajmachi.imageFiles.add(null);
        rajmachi.imageFiles.add(null);
        rajmachi.imageFiles.add(null);

        harihar.imageFiles.add(null);
        harihar.imageFiles.add(null);

        konkan.imageFiles.add(null);
        konkan.imageFiles.add(null);
        konkan.imageFiles.add(null);

        trips.add(rajmachi);
        trips.add(harihar);
        trips.add(konkan);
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

        content.setFillWidth(true);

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

        Label title =
                label(
                        "My Trips",
                        27,
                        WHITE,
                        true
                );

        Label subtitle =
                label(
                        "Create, publish and manage your complete trip portfolio",
                        12,
                        MUTED,
                        false
                );

        heading.getChildren().addAll(
                title,
                subtitle
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button create =
                primaryButton(
                        "+ Create New Trip"
                );

        create.setOnAction(
                e -> showTripEditor(null)
        );

        header.getChildren().addAll(
                heading,
                spacer,
                create
        );

        // =====================================================
        // SUMMARY
        // =====================================================

        HBox stats =
                new HBox(12);

        stats.getChildren().addAll(
                summaryCard(
                        String.valueOf(trips.size()),
                        "Total Trips"
                ),
                summaryCard(
                        String.valueOf(countStatus("Published")),
                        "Published"
                ),
                summaryCard(
                        String.valueOf(countStatus("Draft")),
                        "Draft"
                ),
                summaryCard(
                        "34",
                        "Upcoming Travelers"
                )
        );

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
                "Search trips..."
        );

        searchField.setPrefWidth(
                350
        );

        styleTextField(
                searchField
        );

        searchField.textProperty()
                .addListener(
                        (obs, oldValue, newValue) ->
                                refreshTrips()
                );

        statusFilter =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "All Trips",
                                "Published",
                                "Draft",
                                "Unpublished"
                        )
                );

        statusFilter.setValue(
                "All Trips"
        );

        statusFilter.setPrefWidth(
                160
        );

        styleComboBox(
                statusFilter
        );

        statusFilter.valueProperty()
                .addListener(
                        (obs, oldValue, newValue) ->
                                refreshTrips()
                );

        Button refresh =
                outlineButton(
                        "↻ Refresh"
                );

        refresh.setOnAction(
                e -> refreshTrips()
        );

        filters.getChildren().addAll(
                searchField,
                statusFilter,
                refresh
        );

        // =====================================================
        // TRIPS
        // =====================================================

        tripContainer =
                new VBox(16);

        refreshTrips();

        content.getChildren().addAll(
                header,
                stats,
                filters,
                tripContainer
        );

        return content;
    }

    // =========================================================
    // REFRESH TRIPS
    // =========================================================

    private void refreshTrips() {

        if (tripContainer == null) {
            return;
        }

        tripContainer.getChildren().clear();

        String search =
                searchField == null
                        ? ""
                        : searchField
                                .getText()
                                .trim()
                                .toLowerCase();

        String filter =
                statusFilter == null
                        ? "All Trips"
                        : statusFilter.getValue();

        boolean found = false;

        for (Trip trip : trips) {

            boolean searchMatch =
                    search.isEmpty()
                            ||
                    trip.name
                            .toLowerCase()
                            .contains(search)
                            ||
                    trip.location
                            .toLowerCase()
                            .contains(search);

            boolean statusMatch =
                    "All Trips".equals(filter)
                            ||
                    trip.status
                            .equals(filter);

            if (searchMatch && statusMatch) {

                tripContainer
                        .getChildren()
                        .add(
                                createTripCard(
                                        trip
                                )
                        );

                found = true;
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
                            "No trips found",
                            18,
                            WHITE,
                            true
                    ),
                    label(
                            "Try another search or create a new trip.",
                            12,
                            MUTED,
                            false
                    )
            );

            tripContainer
                    .getChildren()
                    .add(empty);
        }
    }
    private VBox card() {

    VBox box = new VBox(10);

    box.setPadding(
            new Insets(18)
    );

    box.setMaxWidth(
            Double.MAX_VALUE
    );

    box.setStyle(
            "-fx-background-color:" +
            Sidebar.CARD +
            ";" +
            "-fx-background-radius:16;" +
            "-fx-border-color:" +
            Sidebar.BORDER +
            ";" +
            "-fx-border-radius:16;"
    );

    return box;
}


    // =========================================================
    // TRIP CARD
    // =========================================================

    private VBox createTripCard(
            Trip trip
    ) {

        VBox card =
                new VBox(0);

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

        // =====================================================
        // TOP SECTION
        // =====================================================

        HBox top =
                new HBox(18);

        top.setPadding(
                new Insets(16)
        );

        // =====================================================
        // IMAGE
        // =====================================================

        ImageCarousel carousel =
                new ImageCarousel(
                        trip
                );

        top.getChildren().add(
                carousel
        );

        // =====================================================
        // DETAILS
        // =====================================================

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
                        trip.name,
                        20,
                        WHITE,
                        true
                );

        Region titleSpacer =
                new Region();

        HBox.setHgrow(
                titleSpacer,
                Priority.ALWAYS
        );

        Label status =
                statusLabel(
                        trip.status
                );

        titleRow.getChildren().addAll(
                title,
                titleSpacer,
                status
        );

        Label location =
                label(
                        "📍 " + trip.location,
                        12,
                        MUTED,
                        false
                );

        HBox info =
                new HBox(18);

        info.getChildren().addAll(
                infoItem(
                        "📅",
                        trip.date
                ),
                infoItem(
                        "⏱",
                        trip.duration
                ),
                infoItem(
                        "👥",
                        trip.bookedSeats +
                                "/" +
                                trip.totalSeats +
                                " seats"
                )
        );

        Label price =
                label(
                        "₹" +
                                String.format(
                                        "%,d",
                                        trip.price
                                ) +
                                " / person",
                        16,
                        ORANGE,
                        true
                );

        Label pickup =
                label(
                        "Pickup: " +
                                trip.pickupPoint,
                        11,
                        TEXT,
                        false
                );

        Label guide =
                label(
                        "Guide: " +
                                trip.guide,
                        11,
                        TEXT,
                        false
                );

        Label difficulty =
                label(
                        "Difficulty: " +
                                trip.difficulty,
                        11,
                        TEXT,
                        false
                );

        details.getChildren().addAll(
                titleRow,
                location,
                info,
                price,
                pickup,
                guide,
                difficulty
        );

        top.getChildren().add(
                details
        );

        card.getChildren().add(
                top
        );

        // =====================================================
        // ACTION BAR
        // =====================================================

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

        Button detailsButton =
                outlineButton(
                        "View Details"
                );

        detailsButton.setOnAction(
                e -> showTripDetails(trip)
        );

        Button edit =
                outlineButton(
                        "Edit"
                );

        edit.setOnAction(
                e -> showTripEditor(trip)
        );

        Button manage =
                outlineButton(
                        "Manage"
                );

        manage.setOnAction(
                e -> showManageTrip(trip)
        );

        Button publish =
                primaryButton(
                        trip.status.equals("Published")
                                ? "Unpublish"
                                : "Publish"
                );

        publish.setOnAction(
                e -> {

                    if (trip.status.equals("Published")) {

                        trip.status =
                                "Unpublished";

                    } else {

                        trip.status =
                                "Published";
                    }

                    refreshTrips();
                });

        Button delete =
                dangerButton(
                        "Delete"
                );

        delete.setOnAction(
                e -> deleteTrip(trip)
        );

        actions.getChildren().addAll(
                detailsButton,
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

    private class ImageCarousel extends VBox {

        private final Trip trip;

        private int currentIndex = 0;

        private final ImageView imageView =
                new ImageView();

        private final StackPane imageBox =
                new StackPane();

        ImageCarousel(
                Trip trip
        ) {

            this.trip = trip;

            setSpacing(8);

            setPrefWidth(330);

            // -------------------------------------------------
            // IMAGE BOX
            // -------------------------------------------------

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

            imageBox.getChildren()
                    .add(imageView);

            loadImage();

            // -------------------------------------------------
            // IMAGE CONTROLS
            // -------------------------------------------------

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

                        if (trip.imageFiles.isEmpty()) {
                            return;
                        }

                        currentIndex--;

                        if (currentIndex < 0) {

                            currentIndex =
                                    trip.imageFiles.size() - 1;
                        }

                        loadImage();
                    }
            );

            next.setOnAction(
                    e -> {

                        if (trip.imageFiles.isEmpty()) {
                            return;
                        }

                        currentIndex++;

                        if (currentIndex >=
                                trip.imageFiles.size()) {

                            currentIndex = 0;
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

            // -------------------------------------------------
            // IMAGE COUNT
            // -------------------------------------------------

            HBox imageInfo =
                    new HBox(8);

            imageInfo.setAlignment(
                    Pos.CENTER
            );

            Label count =
                    label(
                            "Image " +
                                    (currentIndex + 1) +
                                    " / " +
                                    trip.imageFiles.size(),
                            10,
                            MUTED,
                            false
                    );

            Button addImages =
                    outlineButton(
                            "+ Images"
                    );

            addImages.setOnAction(
                    e -> addImages(trip)
            );

            imageInfo.getChildren().addAll(
                    count,
                    addImages
            );

            getChildren().add(
                    imageInfo
            );
        }

        private void loadImage() {

            if (trip.imageFiles.isEmpty()) {

                imageView.setImage(null);

                return;
            }

            File file =
                    trip.imageFiles.get(
                            currentIndex
                    );

            if (file != null &&
                    file.exists()) {

                imageView.setImage(
                        new Image(
                                file.toURI().toString()
                        )
                );

                return;
            }

            imageView.setImage(null);

            imageBox.setStyle(
                    "-fx-background-color:" +
                    imageBackground(
                            trip.name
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
                            "⛰",
                            42,
                            WHITE,
                            true
                    );

            Label name =
                    label(
                            trip.name,
                            13,
                            WHITE,
                            true
                    );

            placeholder.getChildren()
                    .addAll(
                            icon,
                            name
                    );

            imageBox.getChildren()
                    .removeIf(
                            node ->
                                    node instanceof VBox
                    );

            imageBox.getChildren()
                    .add(
                            0,
                            placeholder
                    );
        }
    }

    // =========================================================
    // ADD MULTIPLE IMAGES
    // =========================================================

    private void addImages(
            Trip trip
    ) {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Select Trip Images"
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

        if (files == null ||
                files.isEmpty()) {

            return;
        }

        trip.imageFiles.clear();

        trip.imageFiles.addAll(
                files
        );

        refreshTrips();
    }

    // =========================================================
    // CREATE / EDIT TRIP
    // =========================================================

    private void showTripEditor(
            Trip existing
    ) {

        boolean editing =
                existing != null;

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                editing
                        ? "Edit Trip"
                        : "Create New Trip"
        );

        dialog.setHeaderText(
                editing
                        ? "Update trip information"
                        : "Create a new travel experience"
        );

        ButtonType saveType =
                new ButtonType(
                        editing
                                ? "Save Changes"
                                : "Create Trip",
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
                        "Trip Name"
                );

        TextField location =
                field(
                        editing
                                ? existing.location
                                : "",
                        "Location"
                );

        TextField date =
                field(
                        editing
                                ? existing.date
                                : "",
                        "Trip Date"
                );

        TextField duration =
                field(
                        editing
                                ? existing.duration
                                : "",
                        "Duration"
                );

        TextField price =
                field(
                        editing
                                ? String.valueOf(
                                        existing.price
                                )
                                : "",
                        "Price per person"
                );

        TextField totalSeats =
                field(
                        editing
                                ? String.valueOf(
                                        existing.totalSeats
                                )
                                : "",
                        "Total seats"
                );

        TextField pickup =
                field(
                        editing
                                ? existing.pickupPoint
                                : "",
                        "Pickup Point"
                );

        TextField guide =
                field(
                        editing
                                ? existing.guide
                                : "",
                        "Guide / Team"
                );

        ComboBox<String> difficulty =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "Easy",
                                "Moderate",
                                "Difficult",
                                "Expert"
                        )
                );

        difficulty.setValue(
                editing
                        ? existing.difficulty
                        : "Moderate"
        );

        difficulty.setMaxWidth(
                Double.MAX_VALUE
        );

        TextArea description =
                new TextArea(
                        editing
                                ? existing.description
                                : ""
                );

        description.setPromptText(
                "Describe your trip..."
        );

        description.setPrefRowCount(
                4
        );

        TextArea itinerary =
                new TextArea(
                        editing
                                ? existing.itinerary
                                : "Day 1:\nDay 2:"
                );

        itinerary.setPromptText(
                "Trip itinerary"
        );

        itinerary.setPrefRowCount(
                5
        );

        form.getChildren().addAll(
                formLabel("Trip Name"),
                name,

                formLabel("Location"),
                location,

                formLabel("Date"),
                date,

                formLabel("Duration"),
                duration,

                formLabel("Price"),
                price,

                formLabel("Total Seats"),
                totalSeats,

                formLabel("Pickup Point"),
                pickup,

                formLabel("Guide / Team"),
                guide,

                formLabel("Difficulty"),
                difficulty,

                formLabel("Description"),
                description,

                formLabel("Itinerary"),
                itinerary
        );

        ScrollPane scroll =
                new ScrollPane(
                        form
                );

        scroll.setFitToWidth(true);

        scroll.setPrefViewportHeight(
                600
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
                        dialog
                                .getDialogPane()
                                .lookupButton(
                                        saveType
                                );

        save.setStyle(
                "-fx-background-color:" +
                ORANGE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;"
        );

        dialog.setResultConverter(
                button -> {

                    if (button == saveType) {

                        if (name.getText()
                                .trim()
                                .isEmpty()
                                ||
                                location.getText()
                                        .trim()
                                        .isEmpty()) {

                            showAlert(
                                    "Validation",
                                    "Trip name and location are required."
                            );

                            return null;
                        }

                        int tripPrice =
                                parseInt(
                                        price.getText(),
                                        0
                                );

                        int seats =
                                parseInt(
                                        totalSeats.getText(),
                                        10
                                );

                        if (editing) {

                            existing.name =
                                    name.getText()
                                            .trim();

                            existing.location =
                                    location.getText()
                                            .trim();

                            existing.date =
                                    date.getText()
                                            .trim();

                            existing.duration =
                                    duration.getText()
                                            .trim();

                            existing.price =
                                    tripPrice;

                            existing.totalSeats =
                                    seats;

                            existing.pickupPoint =
                                    pickup.getText()
                                            .trim();

                            existing.guide =
                                    guide.getText()
                                            .trim();

                            existing.difficulty =
                                    difficulty.getValue();

                            existing.description =
                                    description.getText()
                                            .trim();

                            existing.itinerary =
                                    itinerary.getText()
                                            .trim();

                        } else {

                            Trip newTrip =
                                    new Trip(
                                            name.getText()
                                                    .trim(),
                                            location.getText()
                                                    .trim(),
                                            date.getText()
                                                    .trim(),
                                            duration.getText()
                                                    .trim(),
                                            tripPrice,
                                            seats,
                                            0,
                                            "Draft",
                                            pickup.getText()
                                                    .trim(),
                                            guide.getText()
                                                    .trim(),
                                            difficulty.getValue(),
                                            description.getText()
                                                    .trim()
                                    );

                            newTrip.itinerary =
                                    itinerary.getText()
                                            .trim();

                            trips.add(
                                    newTrip
                            );
                        }

                        refreshTrips();
                    }

                    return button;
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // TRIP DETAILS
    // =========================================================

    private void showTripDetails(
            Trip trip
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Trip Details"
        );

        dialog.setHeaderText(
                trip.name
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
                        "Location",
                        trip.location
                ),
                detailRow(
                        "Date",
                        trip.date
                ),
                detailRow(
                        "Duration",
                        trip.duration
                ),
                detailRow(
                        "Price",
                        "₹" + trip.price +
                                " / person"
                ),
                detailRow(
                        "Seats",
                        trip.bookedSeats +
                                " / " +
                                trip.totalSeats
                ),
                detailRow(
                        "Pickup",
                        trip.pickupPoint
                ),
                detailRow(
                        "Guide",
                        trip.guide
                ),
                detailRow(
                        "Difficulty",
                        trip.difficulty
                ),
                detailRow(
                        "Description",
                        trip.description
                ),
                detailRow(
                        "Itinerary",
                        trip.itinerary
                ),
                detailRow(
                        "Cancellation",
                        "Free cancellation up to 48 hours before departure."
                )
        );

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(true);

        scroll.setPrefViewportHeight(
                550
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
    // MANAGE TRIP
    // =========================================================

    private void showManageTrip(
            Trip trip
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Manage Trip"
        );

        dialog.setHeaderText(
                trip.name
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

        Label booking =
                label(
                        "BOOKING MANAGEMENT",
                        11,
                        MUTED,
                        true
                );

        Label seats =
                label(
                        "Confirmed: " +
                                trip.bookedSeats +
                                " / " +
                                trip.totalSeats,
                        15,
                        WHITE,
                        true
                );

        ProgressBar progress =
                new ProgressBar(
                        trip.totalSeats == 0
                                ? 0
                                : (double)
                                        trip.bookedSeats /
                                        trip.totalSeats
                );

        progress.setMaxWidth(
                Double.MAX_VALUE
        );

        Button addTraveler =
                primaryButton(
                        "+ Add Traveler"
                );

        addTraveler.setOnAction(
                e -> {

                    if (trip.bookedSeats <
                            trip.totalSeats) {

                        trip.bookedSeats++;

                        seats.setText(
                                "Confirmed: " +
                                        trip.bookedSeats +
                                        " / " +
                                        trip.totalSeats
                        );

                        progress.setProgress(
                                (double)
                                        trip.bookedSeats /
                                        trip.totalSeats
                        );

                        refreshTrips();
                    }
                }
        );

        Button removeTraveler =
                outlineButton(
                        "Remove Traveler"
                );

        removeTraveler.setOnAction(
                e -> {

                    if (trip.bookedSeats > 0) {

                        trip.bookedSeats--;

                        seats.setText(
                                "Confirmed: " +
                                        trip.bookedSeats +
                                        " / " +
                                        trip.totalSeats
                        );

                        progress.setProgress(
                                (double)
                                        trip.bookedSeats /
                                        trip.totalSeats
                        );

                        refreshTrips();
                    }
                }
        );

        HBox travelerActions =
                new HBox(8);

        travelerActions.getChildren()
                .addAll(
                        addTraveler,
                        removeTraveler
                );

        Label operations =
                label(
                        "TRIP OPERATIONS",
                        11,
                        MUTED,
                        true
                );

        CheckBox pickupConfirmed =
                new CheckBox(
                        "Pickup arrangement confirmed"
                );

        CheckBox guideConfirmed =
                new CheckBox(
                        "Guide confirmed"
                );

        CheckBox emergencyReady =
                new CheckBox(
                        "Emergency contacts ready"
                );

        pickupConfirmed.setStyle(
                checkboxStyle()
        );

        guideConfirmed.setStyle(
                checkboxStyle()
        );

        emergencyReady.setStyle(
                checkboxStyle()
        );

        content.getChildren().addAll(
                booking,
                seats,
                progress,
                travelerActions,
                operations,
                pickupConfirmed,
                guideConfirmed,
                emergencyReady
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
    // DELETE
    // =========================================================

    private void deleteTrip(
            Trip trip
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Delete Trip"
        );

        alert.setHeaderText(
                "Delete " + trip.name + "?"
        );

        alert.setContentText(
                "This will remove the trip from the organizer trip list."
        );

        if (alert.showAndWait()
                .orElse(ButtonType.CANCEL)
                ==
                ButtonType.OK) {

            trips.remove(
                    trip
            );

            refreshTrips();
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
            String status
    ) {

        String color;

        if ("Published".equals(status)) {

            color = GREEN;

        } else if ("Draft".equals(status)) {

            color = ORANGE;

        } else {

            color = RED;
        }

        Label label =
                new Label(
                        "● " + status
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
                        value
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
    // CHECKBOX
    // =========================================================

    private String checkboxStyle() {

        return
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:12px;";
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
                        text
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
    // IMAGE BACKGROUND
    // =========================================================

    private String imageBackground(
            String name
    ) {

        int hash =
                Math.abs(
                        name.hashCode()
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

            return Integer.parseInt(
                    value.trim()
            );

        } catch (Exception e) {

            return defaultValue;
        }
    }

    // =========================================================
    // COUNT STATUS
    // =========================================================

    private int countStatus(
            String status
    ) {

        int count = 0;

        for (Trip trip : trips) {

            if (status.equals(
                    trip.status
            )) {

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

        alert.setTitle(
                title
        );

        alert.setHeaderText(null);

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    // =========================================================
    // TRIP MODEL
    // =========================================================

    private static class Trip {

        String name;

        String location;

        String date;

        String duration;

        int price;

        int totalSeats;

        int bookedSeats;

        String status;

        String pickupPoint;

        String guide;

        String difficulty;

        String description;

        String itinerary =
                "Day 1:\nDay 2:";

        List<File> imageFiles =
                new ArrayList<>();

        Trip(
                String name,
                String location,
                String date,
                String duration,
                int price,
                int totalSeats,
                int bookedSeats,
                String status,
                String pickupPoint,
                String guide,
                String difficulty,
                String description
        ) {

            this.name =
                    name;

            this.location =
                    location;

            this.date =
                    date;

            this.duration =
                    duration;

            this.price =
                    price;

            this.totalSeats =
                    totalSeats;

            this.bookedSeats =
                    bookedSeats;

            this.status =
                    status;

            this.pickupPoint =
                    pickupPoint;

            this.guide =
                    guide;

            this.difficulty =
                    difficulty;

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

        switch (key) {

            case "Dashboard":

                Login.homeStage.setScene(
                        new OrganizerDashboard(key)
                                .getOrganizerDashboardScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Trips":

                Login.homeStage.setScene(
                        getOrganizerTripsViewScene(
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
                        new OrganizerChatView()
                                .getOrganizerChatViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

             case "Explore Services & Brands":
                Login.homeStage.setScene(new OrganizerExploreServices_Brands()
                        .getExploreViewScene(()-> Login.homeStage.setScene(scene)));
                break;                

            case "Subscription":

                Login.homeStage.setScene(
                        new OrganizerSubscriptionView()
                                .getOrganizerSubscriptionViewScene(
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
                        new OrganizerProfileView()
                                .getOrganizerProfileViewScene(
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
                        new OrganizerNotificationView()
                                .getOrganizerNotificationViewScene(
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
                        new OrganizerSupportView()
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
            Runnable callBackScene
    ) {

        if (callBackScene != null) {

            callBackScene.run();
        }
    }
}