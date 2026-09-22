package com.yatracoders.view.organizer;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.OrganizerTripController;
import com.yatracoders.controller.SubscriptionController;
import com.yatracoders.controller.ImageUploadController;
import com.yatracoders.model.TripStatus;
import com.yatracoders.model.Trip;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import com.yatracoders.model.Subscription;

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

        private final OrganizerTripController tripController = new OrganizerTripController();
        private final SubscriptionController subscriptionController = new SubscriptionController();

        private VBox tripContainer;

        private TextField searchField;

        private ComboBox<String> statusFilter;

        private Label totalTripsValue;
        private Label activeTripsValue;
        private Label publishedTripsValue;
        private Label unpublishedTripsValue;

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
        //private static final String BLUE = "#4DA3FF";

        // =========================================================
        // SCENE
        // =========================================================

        public Scene getOrganizerTripsViewScene(
                        Runnable callBackScene) {

                refreshTrips();

                Sidebar.SceneHolder sceneHolder = new Sidebar.SceneHolder();

                sceneHolder.setNavigator(
                                this::navigate);

                BorderPane pageRoot = new BorderPane();

                pageRoot.setStyle(
                                "-fx-background-color:" + BG + ";");

                // =====================================================
                // SIDEBAR
                // =====================================================

                pageRoot.setLeft(
                                new Sidebar().createSidebar(
                                                sceneHolder,
                                                "Organizer",
                                                "Trips"));

                // =====================================================
                // TOP BAR
                // =====================================================

                pageRoot.setTop(
                                new TopBar().createTopBar(
                                                sceneHolder,
                                                "Trips",
                                                "Create, manage and monitor all your travel experiences"));

                // =====================================================
                // CONTENT
                // =====================================================

                VBox content = createContent();

                ScrollPane scroll = new ScrollPane(
                                content);

                scroll.setFitToWidth(true);

                scroll.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scroll.setVbarPolicy(
                                ScrollPane.ScrollBarPolicy.AS_NEEDED);

                scroll.setPannable(true);

                scroll.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-background:transparent;" +
                                                "-fx-border-color:transparent;");

                pageRoot.setCenter(scroll);

                scene = new Scene(
                                pageRoot,
                                HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());

                return scene;
        }

        private void loadTrips() {

                try {

                        String organizerUid = Login.getCurrentUser().getUid();

                        List<Trip> firestoreTrips = tripController.getOrganizerTrips(
                                        organizerUid);

                        trips.clear();

                        trips.addAll(
                                        firestoreTrips);

                        updateStats();
                        refreshTrips();

                } catch (Exception e) {

                        e.printStackTrace();

                        showAlert(
                                        "Unable to Load Trips",
                                        "Could not fetch your trips from Firestore.\n\n"
                                                        + e.getMessage());
                }
        }

        // =========================================================
        // CONTENT
        // =========================================================

        private VBox createContent() {

                VBox content = new VBox(18);

                content.setPadding(
                                new Insets(
                                                24,
                                                28,
                                                40,
                                                28));

                content.setFillWidth(true);

                // =====================================================
                // HEADER
                // =====================================================

                HBox header = new HBox(15);

                header.setAlignment(
                                Pos.CENTER_LEFT);

                VBox heading = new VBox(5);

                Label title = label(
                                "My Trips",
                                27,
                                WHITE,
                                true);

                Label subtitle = label(
                                "Create, publish and manage your complete trip portfolio",
                                12,
                                MUTED,
                                false);

                heading.getChildren().addAll(
                                title,
                                subtitle);

                Region spacer = new Region();

                HBox.setHgrow(
                                spacer,
                                Priority.ALWAYS);

                Button create = primaryButton(
                                "+ Create New Trip");

                create.setOnAction(
                                e -> openTripEditorWithSubscriptionCheck());

                header.getChildren().addAll(
                                heading,
                                spacer,
                                create);

                // =====================================================
                // SUMMARY
                // =====================================================

                HBox stats = new HBox(12);

                VBox totalCard = summaryCard("0", "Total Trips");
                VBox activeCard = summaryCard("0", "Active Trips");
                VBox publishedCard = summaryCard("0", "Published Trips");
                VBox unpublishedCard = summaryCard("0", "Unpublished Trips");

                totalTripsValue = (Label) totalCard.getChildren().get(0);
                activeTripsValue = (Label) activeCard.getChildren().get(0);
                publishedTripsValue = (Label) publishedCard.getChildren().get(0);
                unpublishedTripsValue = (Label) unpublishedCard.getChildren().get(0);

                stats.getChildren().addAll(
                                totalCard,
                                activeCard,
                                publishedCard,
                                unpublishedCard);

                // =====================================================
                // FILTER BAR
                // =====================================================

                HBox filters = new HBox(10);

                filters.setAlignment(
                                Pos.CENTER_LEFT);

                searchField = new TextField();

                searchField.setPromptText(
                                "Search trips...");

                searchField.setPrefWidth(
                                350);

                styleTextField(
                                searchField);

                searchField.textProperty()
                                .addListener(
                                                (obs, oldValue, newValue) -> refreshTrips());

                statusFilter = new ComboBox<>(
                                FXCollections.observableArrayList(
                                                "All Trips",
                                                "Published",
                                                "Draft",
                                                "Unpublished"));

                statusFilter.setValue(
                                "All Trips");

                statusFilter.setPrefWidth(
                                160);

                styleComboBox(
                                statusFilter);

                statusFilter.valueProperty()
                                .addListener(
                                                (obs, oldValue, newValue) -> refreshTrips());

                Button refresh = outlineButton(
                                "↻ Refresh");

                refresh.setOnAction(
                                e -> refreshTrips());

                filters.getChildren().addAll(
                                searchField,
                                statusFilter,
                                refresh);

                // =====================================================
                // TRIPS
                // =====================================================

                tripContainer = new VBox(16);

                loadTrips();

                content.getChildren().addAll(
                                header,
                                stats,
                                filters,
                                tripContainer);

                return content;
        }

        // =========================================================
        // LIVE SUMMARY COUNTS
        // =========================================================

        private void updateStats() {
                if (totalTripsValue != null) {
                        totalTripsValue.setText(String.valueOf(trips.size()));
                }
                if (activeTripsValue != null) {
                        activeTripsValue.setText(String.valueOf(countStatus("PUBLISHED")));
                }
                if (publishedTripsValue != null) {
                        publishedTripsValue.setText(String.valueOf(countStatus("PUBLISHED")));
                }
                if (unpublishedTripsValue != null) {
                        unpublishedTripsValue.setText(String.valueOf(countStatus("UNPUBLISHED")));
                }
        }

        // =========================================================
        // REFRESH TRIPS
        // =========================================================

        private void refreshTrips() {

                if (tripContainer == null) {
                        return;
                }

                tripContainer.getChildren().clear();

                String search = searchField == null
                                ? ""
                                : searchField
                                                .getText()
                                                .trim()
                                                .toLowerCase();

                String filter = statusFilter == null
                                ? "All Trips"
                                : statusFilter.getValue();

                boolean found = false;

                for (Trip trip : trips) {

                        boolean searchMatch = search.isEmpty()
                                        ||
                                        trip.getTripName()
                                                        .toLowerCase()
                                                        .contains(search)
                                        ||
                                        trip.getLocation()
                                                        .toLowerCase()
                                                        .contains(search);

                        boolean statusMatch = "All Trips".equals(filter)
                                        || (trip.getStatus() != null
                                        && trip.getStatus().name().equalsIgnoreCase(filter));

                        if (searchMatch && statusMatch) {

                                tripContainer
                                                .getChildren()
                                                .add(
                                                                createTripCard(
                                                                                trip));

                                found = true;
                        }
                }

                if (!found) {

                        VBox empty = card();

                        empty.setAlignment(
                                        Pos.CENTER);

                        empty.setPadding(
                                        new Insets(45));

                        empty.getChildren().addAll(
                                        label(
                                                        "No trips found",
                                                        18,
                                                        WHITE,
                                                        true),
                                        label(
                                                        "Try another search or create a new trip.",
                                                        12,
                                                        MUTED,
                                                        false));

                        tripContainer
                                        .getChildren()
                                        .add(empty);
                }
        }

        private VBox card() {

                VBox box = new VBox(10);

                box.setPadding(
                                new Insets(18));

                box.setMaxWidth(
                                Double.MAX_VALUE);

                box.setStyle(
                                "-fx-background-color:" +
                                                Sidebar.CARD +
                                                ";" +
                                                "-fx-background-radius:16;" +
                                                "-fx-border-color:" +
                                                Sidebar.BORDER +
                                                ";" +
                                                "-fx-border-radius:16;");

                return box;
        }

        // =========================================================
        // TRIP CARD
        // =========================================================

        private VBox createTripCard(
                        Trip trip) {

                VBox card = new VBox(0);

                card.setStyle(
                                "-fx-background-color:" +
                                                CARD +
                                                ";" +
                                                "-fx-background-radius:18;" +
                                                "-fx-border-color:" +
                                                BORDER +
                                                ";" +
                                                "-fx-border-radius:18;");

                // =====================================================
                // TOP SECTION
                // =====================================================

                HBox top = new HBox(18);

                top.setPadding(
                                new Insets(16));

                // =====================================================
                // IMAGE
                // =====================================================

                top.getChildren().add(
                                createImageSection(trip));

                // =====================================================
                // DETAILS
                // =====================================================

                VBox details = new VBox(8);

                HBox.setHgrow(
                                details,
                                Priority.ALWAYS);

                HBox titleRow = new HBox(10);

                titleRow.setAlignment(
                                Pos.CENTER_LEFT);

                Label title = label(
                                trip.getTripName(),
                                20,
                                WHITE,
                                true);

                Region titleSpacer = new Region();

                HBox.setHgrow(
                                titleSpacer,
                                Priority.ALWAYS);

                Label status = statusLabel(
                                trip.getStatus());

                titleRow.getChildren().addAll(
                                title,
                                titleSpacer,
                                status);

                Label location = label(
                                "📍 " + trip.getLocation(),
                                12,
                                MUTED,
                                false);

                HBox info = new HBox(18);

                info.getChildren().addAll(
                                infoItem(
                                                "📅",
                                                trip.getTripDate()),
                                infoItem(
                                                "⏱",
                                                trip.getDuration()),
                                infoItem(
                                                "👥",
                                                trip.getBookedSeats() +
                                                                "/" +
                                                                trip.getTotalSeats() +
                                                                " seats"));

                Label price = label(
                                "₹" +
                                                String.format(
                                                                "%,.2f",
                                                                trip.getPrice())
                                                +
                                                " / person",
                                16,
                                ORANGE,
                                true);

                Label pickup = label(
                                "Pickup: " +
                                                trip.getPickupPoint(),
                                11,
                                TEXT,
                                false);

                Label guide = label(
                                "Guide: " +
                                                trip.getGuide(),
                                11,
                                TEXT,
                                false);

                Label difficulty = label(
                                "Difficulty: " +
                                                trip.getDifficulty(),
                                11,
                                TEXT,
                                false);

                details.getChildren().addAll(
                                titleRow,
                                location,
                                info,
                                price,
                                pickup,
                                guide,
                                difficulty);

                top.getChildren().add(
                                details);

                card.getChildren().add(
                                top);

                // =====================================================
                // ACTION BAR
                // =====================================================

                HBox actions = new HBox(8);

                actions.setPadding(
                                new Insets(
                                                12,
                                                16,
                                                14,
                                                16));

                actions.setAlignment(
                                Pos.CENTER_RIGHT);

                actions.setStyle(
                                "-fx-border-color:" +
                                                BORDER +
                                                " transparent transparent transparent;");

                Button detailsButton = outlineButton(
                                "View Details");

                detailsButton.setOnAction(
                                e -> showTripDetails(trip));

                Button edit = outlineButton(
                                "Edit");

                edit.setOnAction(
                                e -> showTripEditor(trip));

                Button manage = outlineButton(
                                "Manage");

                manage.setOnAction(
                                e -> showManageTrip(trip));

                Button publish = primaryButton(
                                trip.getStatus() == TripStatus.PUBLISHED
                                                ? "Unpublish"
                                                : "Publish");

                publish.setOnAction(
                                e -> {
                                        boolean success = trip.getStatus() == TripStatus.PUBLISHED
                                                        ? tripController.unpublishTrip(trip.getTripId())
                                                        : tripController.publishTrip(trip.getTripId());

                                        if (success) {
                                                loadTrips();
                                        } else {
                                                showAlert("Status Update Failed",
                                                                "Could not update the trip status in Firestore.");
                                        }
                                });

                Button delete = dangerButton(
                                "Delete");

                delete.setOnAction(
                                e -> deleteTrip(trip));

                actions.getChildren().addAll(
                                detailsButton,
                                edit,
                                manage,
                                publish,
                                delete);

                card.getChildren().add(
                                actions);

                return card;
        }

        // =========================================================
        // IMAGE SECTION (NO INNER CLASS)
        // =========================================================

        private VBox createImageSection(Trip trip) {
                VBox box = new VBox(8);
                box.setPrefWidth(330);

                StackPane imageBox = new StackPane();
                imageBox.setPrefSize(330, 205);
                imageBox.setMinSize(330, 205);
                imageBox.setMaxSize(330, 205);
                imageBox.setStyle("-fx-background-color:#101814;-fx-background-radius:14;");

                ImageView imageView = new ImageView();
                imageView.setFitWidth(330);
                imageView.setFitHeight(205);
                imageView.setPreserveRatio(false);

                List<String> urls = trip.getImageUrls();
                if (urls != null && !urls.isEmpty()) {
                        loadImageUrl(imageView, imageBox, urls.get(0), trip.getTripName());
                } else {
                        showImagePlaceholder(imageView, imageBox, trip.getTripName());
                }

                imageBox.getChildren().add(imageView);

                Button addImages = outlineButton("+ Images");
                addImages.setOnAction(e -> addImages(trip));

                Label count = label(
                                "Images: " + (urls == null ? 0 : urls.size()),
                                10, MUTED, false);

                HBox imageInfo = new HBox(8, count, addImages);
                imageInfo.setAlignment(Pos.CENTER);

                box.getChildren().addAll(imageBox, imageInfo);
                return box;
        }

        private void loadImageUrl(ImageView imageView, StackPane imageBox, String url, String tripName) {
                try {
                        if (url != null && !url.trim().isEmpty()) {
                                imageView.setImage(new Image(url, true));
                                return;
                        }
                } catch (Exception ignored) {
                }
                showImagePlaceholder(imageView, imageBox, tripName);
        }

        private void showImagePlaceholder(ImageView imageView, StackPane imageBox, String tripName) {
                imageView.setImage(null);
                imageBox.setStyle("-fx-background-color:" + imageBackground(tripName) + ";-fx-background-radius:14;");
                VBox placeholder = new VBox(5);
                placeholder.setAlignment(Pos.CENTER);
                placeholder.getChildren().addAll(
                                label("⛰", 42, WHITE, true),
                                label(tripName == null ? "Trip" : tripName, 13, WHITE, true));
                imageBox.getChildren().add(placeholder);
        }

        // =========================================================
        // ADD MULTIPLE IMAGES
        // =========================================================

        private void addImages(Trip trip) {
                FileChooser chooser = new FileChooser();
                chooser.setTitle("Select Trip Images");
                chooser.getExtensionFilters().add(
                                new FileChooser.ExtensionFilter(
                                                "Image Files", "*.png", "*.jpg", "*.jpeg", "*.webp"));

                List<File> files = chooser.showOpenMultipleDialog(HomeStage.homeStage);
                if (files == null || files.isEmpty()) {
                        return;
                }

                ImageUploadController uploader = new ImageUploadController();
                List<String> urls = trip.getImageUrls() == null
                                ? new ArrayList<>()
                                : new ArrayList<>(trip.getImageUrls());

                int uploaded = 0;
                for (File file : files) {
                        String url = uploader.imageUpload(file);
                        if (url != null && !url.trim().isEmpty()) {
                                urls.add(url);
                                uploaded++;
                        }
                }

                if (uploaded == 0) {
                        showAlert("Image Upload", "No selected image could be uploaded to Cloudinary.");
                        return;
                }

                trip.setImageUrls(urls);
                if (tripController.updateTrip(trip)) {
                        loadTrips();
                        showAlert("Images Added", uploaded + " image(s) uploaded successfully.");
                } else {
                        showAlert("Image Upload", "Images were uploaded, but the trip could not be updated in Firestore.");
                }
        }

        // =========================================================
        // CREATE / EDIT TRIP
        // =========================================================

        private void openTripEditorWithSubscriptionCheck() {
                if (Login.getCurrentUser() == null) return;
                String uid = Login.getCurrentUser().getUid();
               String name = Login.getCurrentUser().getDisplayName() == null ? "Organizer" : Login.getCurrentUser().getDisplayName();

                Subscription s = subscriptionController.getOrCreate(uid, name,
                                Login.getCurrentUser().getEmail(), "Organizer");
                if (!subscriptionController.canCreateTrip(s)) {
                        showTripUpgradeAlert();
                        return;
                }
                showTripEditor(null);
        }

        private void showTripUpgradeAlert() {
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
    Label heading = new Label("Trip Limit Reached"); heading.setStyle("-fx-text-fill:#FFFFFF;-fx-font-size:23px;-fx-font-weight:bold;");
    Label body = new Label("You have reached the maximum number of trips\nallowed on your current plan."); body.setWrapText(true); body.setAlignment(Pos.CENTER); body.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); body.setStyle("-fx-text-fill:#D5D5D5;-fx-font-size:15px;-fx-line-spacing:3px;");
    VBox usage = new VBox(12); usage.setPadding(new Insets(18,16,16,16)); usage.setStyle("-fx-background-color:#171D1B;-fx-border-color:#5A202D;-fx-border-width:1px;-fx-background-radius:14px;-fx-border-radius:14px;");
    HBox header = new HBox(); header.setAlignment(Pos.CENTER_LEFT); Label used = new Label("TRIPS USED"); used.setStyle("-fx-text-fill:#C9C9C9;-fx-font-size:13px;-fx-font-weight:bold;"); Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS); Label count = new Label("1 / 1 Max"); count.setStyle("-fx-text-fill:#FF4D70;-fx-font-size:16px;-fx-font-weight:bold;"); header.getChildren().addAll(used,sp,count);
    ProgressBar progress = new ProgressBar(1.0); progress.setMaxWidth(Double.MAX_VALUE); progress.setPrefHeight(8); progress.setStyle("-fx-accent:#FF2452;-fx-control-inner-background:#343A38;");
    Label info = new Label("ⓘ  Your Free plan allows only 1 trip listing."); info.setWrapText(true); info.setStyle("-fx-text-fill:#FF7892;-fx-font-size:13px;-fx-font-weight:bold;"); usage.getChildren().addAll(header,progress,info);
    Label upgradeInfo = new Label("Upgrade your plan to add more trips and unlock additional\nbusiness features."); upgradeInfo.setWrapText(true); upgradeInfo.setAlignment(Pos.CENTER); upgradeInfo.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); upgradeInfo.setStyle("-fx-text-fill:#B7BDBA;-fx-font-size:13px;-fx-line-spacing:3px;");
    VBox main = new VBox(16,iconBox,badge,heading,body,usage,upgradeInfo); main.setAlignment(Pos.CENTER); main.setPadding(new Insets(24,28,22,28)); main.setPrefWidth(520); main.setStyle("-fx-background-color:#101614;");
    BorderPane wrapper = new BorderPane(main); wrapper.setTop(close); BorderPane.setAlignment(close,Pos.TOP_RIGHT); BorderPane.setMargin(close,new Insets(8,10,0,0)); wrapper.setStyle("-fx-background-color:#101614;-fx-border-color:#29312E;-fx-border-width:1px;-fx-background-radius:16px;-fx-border-radius:16px;");
    dialog.getDialogPane().setContent(wrapper); dialog.getDialogPane().setStyle("-fx-background-color:#101614;-fx-padding:0;");
    Button up=(Button)dialog.getDialogPane().lookupButton(upgradeType); up.setStyle("-fx-background-color:#FF2452;-fx-text-fill:#FFFFFF;-fx-font-size:14px;-fx-font-weight:bold;-fx-background-radius:10px;-fx-padding:11px 22px;"); Button later=(Button)dialog.getDialogPane().lookupButton(laterType); later.setStyle("-fx-background-color:transparent;-fx-text-fill:#D7DAD9;-fx-font-size:14px;-fx-border-color:#46504C;-fx-border-radius:10px;-fx-background-radius:10px;-fx-padding:11px 22px;");
    dialog.showAndWait(); if(dialog.getResult()==upgradeType) HomeStage.homeStage.setScene(new OrganizerSubscriptionView().getOrganizerSubscriptionViewScene(() -> HomeStage.homeStage.setScene(scene)));
}

        private void showTripEditor(Trip existing) {
                boolean editing = existing != null;

                Dialog<ButtonType> dialog = new Dialog<>();
                dialog.setTitle(editing ? "Edit Trip" : "Create New Trip");
                dialog.setHeaderText(editing ? "Update trip information" : "Create a new travel experience");

                ButtonType saveType = new ButtonType(
                                editing ? "Save Changes" : "Create Trip",
                                ButtonBar.ButtonData.OK_DONE);
                dialog.getDialogPane().getButtonTypes().addAll(saveType, ButtonType.CANCEL);

                VBox form = new VBox(10);
                form.setPadding(new Insets(18));

                TextField name = field(editing ? safe(existing.getTripName()) : "", "Trip Name");
                TextField tripType = field(editing ? safe(existing.getTripType()) : "", "Trip Type");
                TextField location = field(editing ? safe(existing.getLocation()) : "", "Location");
                TextField date = field(editing ? safe(existing.getTripDate()) : "", "Trip Date");
                TextField duration = field(editing ? safe(existing.getDuration()) : "", "Duration");
                TextField price = field(editing ? String.valueOf(existing.getPrice()) : "", "Price per person");
                TextField totalSeats = field(editing ? String.valueOf(existing.getTotalSeats()) : "", "Total seats");
                TextField pickup = field(editing ? safe(existing.getPickupPoint()) : "", "Pickup Point");
                TextField guide = field(editing ? safe(existing.getGuide()) : "", "Guide / Team");

                ComboBox<String> difficulty = new ComboBox<>(
                                FXCollections.observableArrayList("Easy", "Moderate", "Difficult", "Expert"));
                difficulty.setValue(editing && existing.getDifficulty() != null
                                && !existing.getDifficulty().trim().isEmpty()
                                                ? existing.getDifficulty()
                                                : "Moderate");
                difficulty.setMaxWidth(Double.MAX_VALUE);

                TextArea description = new TextArea(editing ? safe(existing.getDescription()) : "");
                description.setPromptText("Describe your trip...");
                description.setPrefRowCount(4);

                TextArea itinerary = new TextArea(editing ? safe(existing.getItinerary()) : "Day 1:\nDay 2:");
                itinerary.setPromptText("Trip itinerary");
                itinerary.setPrefRowCount(5);

                List<File> selectedImages = new ArrayList<>();
                Label imageSelection = label(
                                editing ? "Existing images: " + imageCount(existing) : "No images selected",
                                11, MUTED, false);
                Button chooseImages = outlineButton("+ Select Images");
                chooseImages.setOnAction(e -> {
                        FileChooser chooser = new FileChooser();
                        chooser.setTitle("Select Trip Images");
                        chooser.getExtensionFilters().add(
                                        new FileChooser.ExtensionFilter(
                                                        "Image Files", "*.png", "*.jpg", "*.jpeg", "*.webp"));
                        List<File> files = chooser.showOpenMultipleDialog(HomeStage.homeStage);
                        if (files != null && !files.isEmpty()) {
                                selectedImages.clear();
                                selectedImages.addAll(files);
                                imageSelection.setText(files.size() + " image(s) selected");
                        }
                });

                form.getChildren().addAll(
                                formLabel("Trip Name"), name,
                                formLabel("Trip Type"), tripType,
                                formLabel("Location"), location,
                                formLabel("Date"), date,
                                formLabel("Duration"), duration,
                                formLabel("Price"), price,
                                formLabel("Total Seats"), totalSeats,
                                formLabel("Pickup Point"), pickup,
                                formLabel("Guide / Team"), guide,
                                formLabel("Difficulty"), difficulty,
                                formLabel("Description"), description,
                                formLabel("Itinerary"), itinerary,
                                formLabel("Trip Images"), chooseImages, imageSelection);

                ScrollPane scroll = new ScrollPane(form);
                scroll.setFitToWidth(true);
                scroll.setPrefViewportHeight(600);
                dialog.getDialogPane().setContent(scroll);
                dialog.getDialogPane().setStyle("-fx-background-color:" + CARD + ";");

                Button save = (Button) dialog.getDialogPane().lookupButton(saveType);
                save.setStyle("-fx-background-color:" + ORANGE + ";-fx-text-fill:white;-fx-font-weight:bold;");

                dialog.setResultConverter(button -> {
                        if (button != saveType) {
                                return button;
                        }

                        if (name.getText().trim().isEmpty() || location.getText().trim().isEmpty()) {
                                showAlert("Validation", "Trip name and location are required.");
                                return null;
                        }

                        double tripPrice;
                        int seats;
                        try {
                                tripPrice = Double.parseDouble(price.getText().trim());
                                seats = Integer.parseInt(totalSeats.getText().trim());
                        } catch (NumberFormatException ex) {
                                showAlert("Validation", "Price must be a valid number and total seats must be a valid integer.");
                                return null;
                        }

                        if (tripPrice < 0 || seats <= 0) {
                                showAlert("Validation", "Price cannot be negative and total seats must be greater than zero.");
                                return null;
                        }

                        boolean success;
                        if (editing) {
                                existing.setTripName(name.getText().trim());
                                existing.setTripType(tripType.getText().trim());
                                existing.setLocation(location.getText().trim());
                                existing.setTripDate(date.getText().trim());
                                existing.setDuration(duration.getText().trim());
                                existing.setPrice(tripPrice);
                                existing.setTotalSeats(seats);
                                if (existing.getBookedSeats() > seats) {
                                        existing.setBookedSeats(seats);
                                }
                                existing.setPickupPoint(pickup.getText().trim());
                                existing.setGuide(guide.getText().trim());
                                existing.setDifficulty(difficulty.getValue());
                                existing.setDescription(description.getText().trim());
                                existing.setItinerary(itinerary.getText().trim());
                                uploadSelectedImages(existing, selectedImages, false);
                                success = tripController.updateTrip(existing);
                        } else {
                                String organizerUid = Login.getCurrentUser().getUid();
                                String organizerName = currentOrganizerName();
                                success = tripController.createTrip(
                                                organizerUid, organizerName,
                                                name.getText().trim(), tripType.getText().trim(), location.getText().trim(),
                                                date.getText().trim(), duration.getText().trim(), tripPrice, seats,
                                                pickup.getText().trim(), guide.getText().trim(), difficulty.getValue(),
                                                description.getText().trim(), itinerary.getText().trim(), selectedImages);
                                if (success) {
                                        subscriptionController.incrementTripsUsed(organizerUid);
                                }
                        }

                        if (!success) {
                                showAlert("Save Failed", "The trip could not be saved to Firestore.");
                                return null;
                        }

                        loadTrips();
                        showAlert(editing ? "Trip Updated" : "Trip Created",
                                        editing ? "Trip changes were saved successfully." : "Trip was created as a draft in Firestore.");
                        return button;
                });

                dialog.showAndWait();
        }

        private void uploadSelectedImages(Trip trip, List<File> files, boolean replaceExisting) {
                if (files == null || files.isEmpty()) {
                        return;
                }

                ImageUploadController uploader = new ImageUploadController();
                List<String> urls = replaceExisting || trip.getImageUrls() == null
                                ? new ArrayList<>()
                                : new ArrayList<>(trip.getImageUrls());

                for (File file : files) {
                        String url = uploader.imageUpload(file);
                        if (url != null && !url.trim().isEmpty()) {
                                urls.add(url);
                        }
                }
                trip.setImageUrls(urls);
        }

        private int imageCount(Trip trip) {
                return trip.getImageUrls() == null ? 0 : trip.getImageUrls().size();
        }

        private String currentOrganizerName() {
                if (Login.getCurrentUser() == null) {
                        return "";
                }
                return safe(Login.getCurrentUser().getDisplayName());
        }

        private String safe(String value) {
                return value == null ? "" : value;
        }

        // =========================================================
        // TRIP DETAILS
        // =========================================================

        private void showTripDetails(
                        Trip trip) {

                if (trip == null || HomeStage.homeStage == null) {
                        return;
                }

                HomeStage.homeStage.setScene(
                                new OrganizerTripDetailsView()
                                                .getOrganizerTripDetailsScene(
                                                                trip,
                                                                () -> {
                                                                        if (HomeStage.homeStage != null) {
                                                                                HomeStage.homeStage.setScene(scene);
                                                                        }
                                                                }
                                                )
                );
        }

        // =========================================================
        // MANAGE TRIP
        // =========================================================

        private void showManageTrip(
                        Trip trip) {

                Dialog<ButtonType> dialog = new Dialog<>();

                dialog.setTitle(
                                "Manage Trip");

                dialog.setHeaderText(
                                trip.getTripName());

                dialog.getDialogPane()
                                .getButtonTypes()
                                .add(
                                                ButtonType.CLOSE);

                VBox content = new VBox(12);

                content.setPadding(
                                new Insets(20));

                Label booking = label(
                                "BOOKING MANAGEMENT",
                                11,
                                MUTED,
                                true);

                Label seats = label(
                                "Confirmed: " +
                                                trip.getBookedSeats() +
                                                " / " +
                                                trip.getTotalSeats(),
                                15,
                                WHITE,
                                true);

                ProgressBar progress = new ProgressBar(
                                trip.getTotalSeats() == 0
                                                ? 0
                                                : (double) trip.getBookedSeats() /
                                                                trip.getTotalSeats());

                progress.setMaxWidth(
                                Double.MAX_VALUE);

                Button addTraveler = primaryButton(
                                "+ Add Traveler");

                addTraveler.setOnAction(
                                e -> {

                                        if (trip.getBookedSeats() < trip.getTotalSeats()) {

                                                trip.setBookedSeats(trip.getBookedSeats() + 1);
                                                tripController.updateTrip(trip);

                                                seats.setText(
                                                                "Confirmed: " +
                                                                                trip.getBookedSeats() +
                                                                                " / " +
                                                                                trip.getTotalSeats());

                                                progress.setProgress(
                                                                (double) trip.getBookedSeats() /
                                                                                trip.getTotalSeats());

                                                refreshTrips();
                                        }
                                });

                Button removeTraveler = outlineButton(
                                "Remove Traveler");

                removeTraveler.setOnAction(
                                e -> {

                                        if (trip.getBookedSeats() > 0) {

                                                trip.setBookedSeats(trip.getBookedSeats() - 1);
                                                tripController.updateTrip(trip);

                                                seats.setText(
                                                                "Confirmed: " +
                                                                                trip.getBookedSeats() +
                                                                                " / " +
                                                                                trip.getTotalSeats());

                                                progress.setProgress(
                                                                (double) trip.getBookedSeats() /
                                                                                trip.getTotalSeats());

                                                refreshTrips();
                                        }
                                });

                HBox travelerActions = new HBox(8);

                travelerActions.getChildren()
                                .addAll(
                                                addTraveler,
                                                removeTraveler);

                Label operations = label(
                                "TRIP OPERATIONS",
                                11,
                                MUTED,
                                true);

                CheckBox pickupConfirmed = new CheckBox(
                                "Pickup arrangement confirmed");

                CheckBox guideConfirmed = new CheckBox(
                                "Guide confirmed");

                CheckBox emergencyReady = new CheckBox(
                                "Emergency contacts ready");

                pickupConfirmed.setStyle(
                                checkboxStyle());

                guideConfirmed.setStyle(
                                checkboxStyle());

                emergencyReady.setStyle(
                                checkboxStyle());

                content.getChildren().addAll(
                                booking,
                                seats,
                                progress,
                                travelerActions,
                                operations,
                                pickupConfirmed,
                                guideConfirmed,
                                emergencyReady);

                dialog.getDialogPane()
                                .setContent(
                                                content);

                dialog.getDialogPane()
                                .setStyle(
                                                "-fx-background-color:" +
                                                                CARD +
                                                                ";");

                dialog.showAndWait();
        }

        // =========================================================
        // DELETE
        // =========================================================

        private void deleteTrip(
                        Trip trip) {

                Alert alert = new Alert(
                                Alert.AlertType.CONFIRMATION);

                alert.setTitle(
                                "Delete Trip");

                alert.setHeaderText(
                                "Delete " + trip.getTripName() + "?");

                alert.setContentText(
                                "This will remove the trip from the organizer trip list.");

                if (alert.showAndWait()
                                .orElse(ButtonType.CANCEL) == ButtonType.OK) {

                        if (tripController.deleteTrip(trip.getTripId())) {
                                trips.remove(trip);
                                refreshTrips();
                        } else {
                                showAlert("Delete Failed", "Could not delete the trip from Firestore.");
                        }
                }
        }

        // =========================================================
        // SUMMARY CARD
        // =========================================================

        private VBox summaryCard(
                        String value,
                        String title) {

                VBox card = new VBox(5);

                card.setPadding(
                                new Insets(16));

                card.setPrefWidth(
                                190);

                card.setStyle(
                                "-fx-background-color:" +
                                                CARD +
                                                ";" +
                                                "-fx-background-radius:14;" +
                                                "-fx-border-color:" +
                                                BORDER +
                                                ";" +
                                                "-fx-border-radius:14;");

                card.getChildren().addAll(
                                label(
                                                value,
                                                22,
                                                ORANGE,
                                                true),
                                label(
                                                title,
                                                11,
                                                MUTED,
                                                false));

                return card;
        }

        // =========================================================
        // INFO ITEM
        // =========================================================

        private VBox infoItem(
                        String icon,
                        String value) {

                VBox box = new VBox(3);

                box.getChildren().addAll(
                                label(
                                                icon,
                                                13,
                                                ORANGE,
                                                false),
                                label(
                                                value,
                                                11,
                                                TEXT,
                                                false));

                return box;
        }


        // =========================================================
        // STATUS
        // =========================================================

        private Label statusLabel(TripStatus status) {
                String color;
                String text;
                if (status == TripStatus.PUBLISHED) {
                        color = GREEN;
                        text = "Published";
                } else if (status == TripStatus.DRAFT) {
                        color = ORANGE;
                        text = "Draft";
                } else {
                        color = RED;
                        text = "Unpublished";
                }

                Label label = new Label("● " + text);
                label.setStyle(
                                "-fx-text-fill:" + color + ";" +
                                "-fx-font-size:10px;" +
                                "-fx-font-weight:bold;" +
                                "-fx-padding:5 9;" +
                                "-fx-background-color:" + BG + ";" +
                                "-fx-background-radius:20;");
                return label;
        }

        // =========================================================
        // FORM FIELD
        // =========================================================

        private TextField field(
                        String value,
                        String prompt) {

                TextField field = new TextField(
                                value);

                field.setPromptText(
                                prompt);

                styleTextField(
                                field);

                return field;
        }

        // =========================================================
        // FORM LABEL
        // =========================================================

        private Label formLabel(
                        String text) {

                return label(
                                text,
                                10,
                                MUTED,
                                true);
        }

        // =========================================================
        // BUTTONS
        // =========================================================

        private Button primaryButton(
                        String text) {

                Button button = new Button(
                                text);

                button.setPrefHeight(
                                40);

                button.setStyle(
                                "-fx-background-color:" +
                                                ORANGE +
                                                ";" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:10;" +
                                                "-fx-padding:8 15;" +
                                                "-fx-cursor:hand;");

                return button;
        }

        private Button outlineButton(
                        String text) {

                Button button = new Button(
                                text);

                button.setPrefHeight(
                                40);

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
                                                "-fx-cursor:hand;");

                return button;
        }

        private Button dangerButton(
                        String text) {

                Button button = new Button(
                                text);

                button.setPrefHeight(
                                40);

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
                                                "-fx-cursor:hand;");

                return button;
        }

        // =========================================================
        // TEXT FIELD STYLE
        // =========================================================

        private void styleTextField(
                        TextField field) {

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
                                                "-fx-padding:9;");
        }

        // =========================================================
        // COMBO STYLE
        // =========================================================

        private void styleComboBox(
                        ComboBox<String> combo) {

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
                                                "-fx-background-radius:9;");
        }

        // =========================================================
        // CHECKBOX
        // =========================================================

        private String checkboxStyle() {

                return "-fx-text-fill:" +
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
                        boolean bold) {

                Label label = new Label(
                                text);

                label.setWrapText(
                                true);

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
                                                                : "normal")
                                                +
                                                ";");

                return label;
        }

        // =========================================================
        // IMAGE BACKGROUND
        // =========================================================

        private String imageBackground(
                        String name) {

                int hash = Math.abs(
                                name.hashCode());

                String[] backgrounds = {
                                "#173B35",
                                "#263C52",
                                "#3A2E21",
                                "#243B2A",
                                "#302746"
                };

                return backgrounds[hash %
                                backgrounds.length];
        }


        // =========================================================
        // COUNT STATUS
        // =========================================================

        private int countStatus(String status) {
                TripStatus target;
                try {
                        target = TripStatus.valueOf(status.toUpperCase());
                } catch (Exception e) {
                        return 0;
                }
                int count = 0;
                for (Trip trip : trips) {
                        if (trip.getStatus() == target) {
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
                        String message) {

                Alert alert = new Alert(
                                Alert.AlertType.INFORMATION);

                alert.setTitle(
                                title);

                alert.setHeaderText(null);

                alert.setContentText(
                                message);

                alert.showAndWait();
        }

        // =========================================================
        // NAVIGATION
        // =========================================================

        private void navigate(
                        String key) {

                switch (key) {

                        case "Dashboard":

                                HomeStage.homeStage.setScene(
                                                new OrganizerDashboard(key)
                                                                .getOrganizerDashboardScene(
                                                                                () -> HomeStage.homeStage
                                                                                                .setScene(
                                                                                                                scene)));

                                break;

                        case "Trips":

                                HomeStage.homeStage.setScene(
                                                getOrganizerTripsViewScene(
                                                                () -> HomeStage.homeStage
                                                                                .setScene(
                                                                                                scene)));

                                break;

                        case "Chat":

                                HomeStage.homeStage.setScene(
                                                new OrganizerChatView()
                                                                .getOrganizerChatViewScene(
                                                                                () -> HomeStage.homeStage
                                                                                                .setScene(
                                                                                                                scene)));

                                break;

                        case "Explore Services & Brands":
                                HomeStage.homeStage.setScene(new OrganizerExploreServices_Brands()
                                                .getExploreViewScene(() -> HomeStage.homeStage.setScene(scene)));
                                break;

                        case "Subscription":

                                HomeStage.homeStage.setScene(
                                                new OrganizerSubscriptionView()
                                                                .getOrganizerSubscriptionViewScene(
                                                                                () -> HomeStage.homeStage
                                                                                                .setScene(
                                                                                                                scene)));

                                break;

                        case "Profile":

                                HomeStage.homeStage.setScene(
                                                new OrganizerProfileView()
                                                                .getOrganizerProfileViewScene(
                                                                                () -> HomeStage.homeStage
                                                                                                .setScene(
                                                                                                                scene)));

                                break;

                        case "Notification":

                                HomeStage.homeStage.setScene(
                                                new OrganizerNotificationView()
                                                                .getOrganizerNotificationViewScene(
                                                                                () -> HomeStage.homeStage
                                                                                                .setScene(
                                                                                                                scene)));

                                break;

                        case "Support":

                                HomeStage.homeStage.setScene(
                                                new OrganizerSupportView()
                                                                .getSupportViewScene(
                                                                                () -> HomeStage.homeStage
                                                                                                .setScene(
                                                                                                                scene)));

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
                        Runnable callBackScene) {

                if (callBackScene != null) {

                        callBackScene.run();
                }
        }
}
