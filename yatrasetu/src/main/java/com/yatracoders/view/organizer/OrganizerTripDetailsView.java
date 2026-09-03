package com.yatracoders.view.organizer;

import com.yatracoders.dao.BookingDao;
import com.yatracoders.dao.TravelerDao;
import com.yatracoders.model.Booking;
import com.yatracoders.model.Traveler;
import com.yatracoders.model.Trip;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Organizer-facing trip operations page.
 *
 * The reference screenshot is used only for the centered pill toggle effect.
 * The page otherwise uses YatraSetu's existing JavaFX navigation/components.
 */
public class OrganizerTripDetailsView {

    private static final String BG = Sidebar.BG;
    private static final String CARD = Sidebar.CARD;
    private static final String BORDER = Sidebar.BORDER;
    private static final String WHITE = Sidebar.WHITE;
    private static final String TEXT = Sidebar.TEXT;
    private static final String MUTED = Sidebar.MUTED;
    private static final String ORANGE = Sidebar.ORANGE;
    private static final String GREEN = "#A7D638";

    private final BookingDao bookingDao = new BookingDao();
    private final TravelerDao travelerDao = new TravelerDao();

    private Scene scene;
    private Trip trip;
    private Runnable callbackScene;
    private VBox contentHost;
    private Button tripManagementToggle;
    private Button userManagementToggle;
    private TextField travelerSearch;

    public Scene getOrganizerTripDetailsScene(Trip trip, Runnable callbackScene) {
        this.trip = trip;
        this.callbackScene = callbackScene;

        if (trip == null) {
            return buildErrorScene("Trip details are unavailable.");
        }

        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(this::navigate);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Organizer", "Trips"));
        root.setTop(new TopBar().createTopBar(
                holder,
                "Trip Operations",
                "Manage this trip and the travelers participating in it"));

        VBox page = new VBox(20);
        page.setPadding(new Insets(24, 30, 40, 30));
        page.setFillWidth(true);
        page.setStyle("-fx-background-color:" + BG + ";");

        Label title = label("Trip Operations", 30, WHITE, true);
        Label subtitle = label(
                "Review trip information and manage participating travelers.",
                14, MUTED, false);

        VBox heading = new VBox(4, title, subtitle);

        HBox toggle = createToggle();
        StackPane toggleWrap = new StackPane(toggle);
        toggleWrap.setPadding(new Insets(8, 0, 8, 0));

        contentHost = new VBox();
        VBox.setVgrow(contentHost, Priority.ALWAYS);

        page.getChildren().addAll(heading, toggleWrap, contentHost);

        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setPannable(true);
        scroll.setStyle("-fx-background-color:" + BG + ";-fx-background:" + BG + ";-fx-border-color:transparent;");

        root.setCenter(scroll);
        scene = new Scene(root, 1400, 850);

        showTripManagement();
        return scene;
    }

    private HBox createToggle() {
        HBox toggle = new HBox();
        toggle.setAlignment(Pos.CENTER);
        toggle.setPadding(new Insets(4));
        toggle.setMaxWidth(430);
        toggle.setStyle(
                "-fx-background-color:#202522;" +
                "-fx-background-radius:40;" +
                "-fx-border-color:#39403C;" +
                "-fx-border-radius:40;" +
                "-fx-border-width:1;"
        );

        tripManagementToggle = new Button("Trip Management");
        userManagementToggle = new Button("User Management");

        tripManagementToggle.setMaxWidth(Double.MAX_VALUE);
        userManagementToggle.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(tripManagementToggle, Priority.ALWAYS);
        HBox.setHgrow(userManagementToggle, Priority.ALWAYS);

        tripManagementToggle.setOnAction(e -> showTripManagement());
        userManagementToggle.setOnAction(e -> showUserManagement());

        toggle.getChildren().addAll(tripManagementToggle, userManagementToggle);
        setToggleState(true);
        return toggle;
    }

    private void setToggleState(boolean tripSelected) {
        String active =
                "-fx-background-color:" + GREEN + ";" +
                "-fx-text-fill:#1B2600;" +
                "-fx-background-radius:34;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:12 28;";

        String inactive =
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-background-radius:34;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:12 28;";

        tripManagementToggle.setStyle(tripSelected ? active : inactive);
        userManagementToggle.setStyle(tripSelected ? inactive : active);
    }

    private void showTripManagement() {
        setToggleState(true);
        contentHost.getChildren().setAll(createTripManagementContent());
    }

    private VBox createTripManagementContent() {
        VBox root = new VBox(18);
        root.setFillWidth(true);

        HBox top = new HBox(18);
        top.setAlignment(Pos.TOP_LEFT);

        VBox gallery = createGallery();
        VBox overview = createOverview();
        HBox.setHgrow(overview, Priority.ALWAYS);
        top.getChildren().addAll(gallery, overview);

        HBox stats = new HBox(12,
                statCard("BOOKED", String.valueOf(trip.getBookedSeats()), "participants"),
                statCard("AVAILABLE", String.valueOf(Math.max(0, trip.getTotalSeats() - trip.getBookedSeats())), "seats left"),
                statCard("TOTAL CAPACITY", String.valueOf(trip.getTotalSeats()), "seats"),
                statCard("PRICE", formatCurrency(trip.getPrice()), "per traveler")
        );

        VBox itinerary = card();
        itinerary.getChildren().add(label("ITINERARY", 11, MUTED, true));
        Label itineraryText = label(safe(trip.getItinerary(), "No itinerary has been added yet."), 14, TEXT, false);
        itineraryText.setWrapText(true);
        itinerary.getChildren().add(itineraryText);

        VBox description = card();
        description.getChildren().add(label("DESCRIPTION", 11, MUTED, true));
        Label descText = label(safe(trip.getDescription(), "No description has been added yet."), 14, TEXT, false);
        descText.setWrapText(true);
        description.getChildren().add(descText);

        root.getChildren().addAll(top, stats, itinerary, description);
        return root;
    }

    private VBox createGallery() {
        VBox box = card();
        box.setPrefWidth(430);
        box.setMinWidth(430);
        box.getChildren().add(label("TRIP IMAGES", 11, MUTED, true));

        List<String> urls = trip.getImageUrls() == null
                ? new ArrayList<>()
                : trip.getImageUrls();

        List<String> validUrls = new ArrayList<>();
        for (String url : urls) {
            if (url != null && !url.isBlank()) validUrls.add(url.trim());
        }

        if (validUrls.isEmpty()) {
            box.getChildren().add(imagePlaceholder("No images uploaded"));
        } else {
            box.getChildren().add(createTripImageSlideshow(validUrls, 390, 230));
        }

        return box;
    }

    /**
     * Displays every organizer-uploaded trip image in the same fixed image
     * area and automatically advances to the next image every 2 seconds.
     */
    private StackPane createTripImageSlideshow(List<String> urls, double width, double height) {
        StackPane pane = new StackPane();
        pane.setPrefSize(width, height);
        pane.setMinSize(width, height);
        pane.setMaxSize(width, height);
        pane.setStyle("-fx-background-color:#101814;-fx-background-radius:12;");

        ImageView image = new ImageView();
        image.setFitWidth(width);
        image.setFitHeight(height);
        image.setPreserveRatio(true);
        image.setSmooth(true);
        image.setCache(true);
        pane.getChildren().add(image);

        final int[] index = {0};
        Runnable show = () -> {
            try {
                Image fxImage = new Image(urls.get(index[0]), width, height, true, true, true);
                image.setImage(fxImage);
            } catch (Exception ignored) {
                image.setImage(null);
            }
        };
        show.run();

        if (urls.size() > 1) {
            Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
                index[0] = (index[0] + 1) % urls.size();
                show.run();
            }));
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();

            pane.sceneProperty().addListener((obs, oldScene, newScene) -> {
                if (newScene == null) {
                    timeline.stop();
                } else if (timeline.getStatus() != Timeline.Status.RUNNING) {
                    timeline.play();
                }
            });
        }

        return pane;
    }

    private VBox imagePlaceholder(String text) {
        VBox placeholder = new VBox(5);
        placeholder.setAlignment(Pos.CENTER);
        placeholder.setPrefSize(390, 160);
        placeholder.setStyle("-fx-background-color:#101814;-fx-background-radius:12;");
        placeholder.getChildren().addAll(label("⛰", 32, GREEN, true), label(text, 12, MUTED, false));
        return placeholder;
    }

    private VBox createOverview() {
        VBox box = card();

        HBox titleRow = new HBox(10);
        titleRow.setAlignment(Pos.CENTER_LEFT);
        VBox titleText = new VBox(4);
        titleText.getChildren().addAll(
                label(safe(trip.getTripName(), "Untitled Trip"), 25, WHITE, true),
                label(safe(trip.getTripType(), "Adventure").toUpperCase(Locale.ROOT), 11, GREEN, true)
        );
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        titleRow.getChildren().addAll(titleText, spacer, statusBadge());

        box.getChildren().add(titleRow);
        box.getChildren().add(new Separator());

        javafx.scene.layout.GridPane grid = new javafx.scene.layout.GridPane();
        grid.setHgap(35);
        grid.setVgap(14);
        addGridDetail(grid, 0, "LOCATION", safe(trip.getLocation(), "Not specified"));
        addGridDetail(grid, 1, "TRIP DATE", safe(trip.getTripDate(), "Not specified"));
        addGridDetail(grid, 2, "DURATION", safe(trip.getDuration(), "Not specified"));
        addGridDetail(grid, 3, "PICKUP POINT", safe(trip.getPickupPoint(), "Not specified"));
        addGridDetail(grid, 4, "GUIDE", safe(trip.getGuide(), "Not specified"));
        addGridDetail(grid, 5, "DIFFICULTY", safe(trip.getDifficulty(), "Not specified"));
        box.getChildren().add(grid);

        return box;
    }

    private Label statusBadge() {
        String status = trip.getStatus() == null ? "DRAFT" : trip.getStatus().name();
        Label badge = new Label(status);
        badge.setStyle(
                "-fx-background-color:#163B27;" +
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-background-radius:20;" +
                "-fx-padding:6 11;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );
        return badge;
    }

    private VBox statCard(String title, String value, String caption) {
        VBox box = card();
        box.setPrefWidth(180);
        box.getChildren().addAll(
                label(title, 10, MUTED, true),
                label(value, 22, WHITE, true),
                label(caption, 11, TEXT, false)
        );
        return box;
    }

    private void showUserManagement() {
        setToggleState(false);
        contentHost.getChildren().setAll(createUserManagementContent());
    }

    private VBox createUserManagementContent() {
        VBox root = new VBox(16);
        root.setFillWidth(true);

        HBox summary = new HBox(12,
                statCard("PARTICIPANTS", String.valueOf(trip.getBookedSeats()), "confirmed seats"),
                statCard("CAPACITY", String.valueOf(trip.getTotalSeats()), "total seats"),
                statCard("AVAILABLE", String.valueOf(Math.max(0, trip.getTotalSeats() - trip.getBookedSeats())), "remaining")
        );

        HBox toolbar = new HBox(10);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        travelerSearch = new TextField();
        travelerSearch.setPromptText("Search travelers by name, email or phone...");
        travelerSearch.setPrefHeight(42);
        travelerSearch.setStyle(
                "-fx-background-color:#0A0F0E;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#1B3B2D;" +
                "-fx-border-radius:10;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:" + MUTED + ";" +
                "-fx-padding:0 14;"
        );
        HBox.setHgrow(travelerSearch, Priority.ALWAYS);
        Button refresh = outlineButton("Refresh");
        refresh.setOnAction(e -> reloadUsers());
        toolbar.getChildren().addAll(travelerSearch, refresh);

        VBox list = new VBox(8);
        list.setFillWidth(true);
        populateTravelers(list, "");

        travelerSearch.textProperty().addListener((obs, oldValue, newValue) -> populateTravelers(list, newValue));

        root.getChildren().addAll(summary, toolbar, list);
        return root;
    }

    private void reloadUsers() {
        if (contentHost != null) showUserManagement();
    }

    private void populateTravelers(VBox list, String query) {
        list.getChildren().clear();
        List<Booking> bookings = bookingDao.getByTripId(trip.getTripId());
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);

        int visible = 0;
        for (Booking booking : bookings) {
            Traveler traveler = booking.getTravelerUid() == null ? null : travelerDao.findByUid(booking.getTravelerUid());
            String name = firstNonBlank(
                    traveler == null ? null : traveler.getFullName(),
                    booking.getTravelerName(),
                    "Traveler"
            );
            String email = firstNonBlank(
                    traveler == null ? null : traveler.getEmail(),
                    booking.getTravelerEmail(),
                    "Email not available"
            );
            String phone = firstNonBlank(
                    traveler == null ? null : traveler.getPhone(),
                    booking.getTravelerPhone(),
                    "Phone not available"
            );
            String location = traveler == null ? "Location not available" : safe(traveler.getLocation(), "Location not available");

            String searchable = (name + " " + email + " " + phone).toLowerCase(Locale.ROOT);
            if (!q.isEmpty() && !searchable.contains(q)) continue;

            list.getChildren().add(participantCard(booking, traveler, name, email, phone, location));
            visible++;
        }

        if (visible == 0) {
            VBox empty = card();
            empty.setAlignment(Pos.CENTER);
            empty.setPadding(new Insets(30));
            String message = bookings.isEmpty()
                    ? "No travelers are participating in this trip yet."
                    : "No travelers match your search.";
            empty.getChildren().add(label(message, 13, MUTED, false));
            list.getChildren().add(empty);
        }
    }

    private VBox participantCard(Booking booking, Traveler traveler, String name, String email, String phone, String location) {
        VBox card = card();
        card.setPadding(new Insets(14, 16, 14, 16));

        HBox row = new HBox(14);
        row.setAlignment(Pos.CENTER_LEFT);

        StackPane avatar = createAvatar(traveler, name);
        VBox identity = new VBox(3);
        identity.getChildren().addAll(
                label(name, 15, WHITE, true),
                label(email, 11, MUTED, false),
                label(location, 11, TEXT, false)
        );
        HBox.setHgrow(identity, Priority.ALWAYS);

        VBox contact = new VBox(3);
        contact.getChildren().addAll(
                label("PHONE", 9, MUTED, true),
                label(phone, 12, TEXT, false)
        );

        VBox travelers = new VBox(3);
        travelers.getChildren().addAll(
                label("TRAVELERS", 9, MUTED, true),
                label(String.valueOf(booking.getTravelerCount()), 12, WHITE, true)
        );

        VBox amount = new VBox(3);
        amount.getChildren().addAll(
                label("AMOUNT", 9, MUTED, true),
                label(formatCurrency(booking.getTotalAmount()), 12, WHITE, true)
        );

        VBox status = new VBox(3);
        status.getChildren().addAll(
                label("STATUS", 9, MUTED, true),
                bookingStatus(booking.getStatus())
        );

        row.getChildren().addAll(avatar, identity, contact, travelers, amount, status);
        card.getChildren().add(row);
        return card;
    }

    private StackPane createAvatar(Traveler traveler, String name) {
        StackPane pane = new StackPane();
        pane.setPrefSize(46, 46);
        pane.setMinSize(46, 46);
        pane.setStyle("-fx-background-color:#1B3328;-fx-background-radius:50;");

        String url = traveler == null ? null : traveler.getProfileImageUrl();
        if (url != null && !url.isBlank()) {
            try {
                ImageView image = new ImageView(new Image(url, 46, 46, true, true, true));
                image.setFitWidth(46);
                image.setFitHeight(46);
                image.setPreserveRatio(false);
                pane.getChildren().add(image);
                return pane;
            } catch (Exception ignored) {
            }
        }

        String initials = initials(name);
        pane.getChildren().add(label(initials, 13, GREEN, true));
        return pane;
    }

    private Label bookingStatus(String value) {
        String status = safe(value, "CONFIRMED").toUpperCase(Locale.ROOT);
        Label label = new Label(status);
        label.setStyle(
                "-fx-background-color:#163B27;" +
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-background-radius:20;" +
                "-fx-padding:5 9;" +
                "-fx-font-size:9px;" +
                "-fx-font-weight:bold;"
        );
        return label;
    }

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

    private Button outlineButton(String text) {
        Button button = new Button(text);
        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-border-color:" + GREEN + ";" +
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-padding:9 14;" +
                "-fx-font-weight:bold;"
        );
        return button;
    }

    private Label label(String text, double size, String color, boolean bold) {
        Label label = new Label(text == null ? "" : text);
        label.setStyle(
                "-fx-text-fill:" + color + ";" +
                "-fx-font-size:" + size + "px;" +
                (bold ? "-fx-font-weight:bold;" : "")
        );
        return label;
    }

    private String formatCurrency(double amount) {
        return String.format(Locale.US, "₹%,.2f", amount);
    }

    private String safe(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value.trim();
    }

    private String firstNonBlank(String... values) {
        for (String value : values) {
            if (value != null && !value.trim().isEmpty()) return value.trim();
        }
        return "";
    }

    private String initials(String name) {
        String value = safe(name, "Traveler");
        String[] parts = value.split("\\s+");
        if (parts.length == 1) return parts[0].substring(0, 1).toUpperCase(Locale.ROOT);
        return (parts[0].substring(0, 1) + parts[parts.length - 1].substring(0, 1)).toUpperCase(Locale.ROOT);
    }

    private String formatDate(long millis) {
        if (millis <= 0) return "";
        return DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a")
                .withZone(ZoneId.systemDefault())
                .format(Instant.ofEpochMilli(millis));
    }

    private Scene buildErrorScene(String message) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + BG + ";");
        VBox content = new VBox(12);
        content.setAlignment(Pos.CENTER);
        content.getChildren().add(label(message, 16, MUTED, false));
        Button back = outlineButton("Back");
        back.setOnAction(e -> {
            if (callbackScene != null) callbackScene.run();
        });
        content.getChildren().add(back);
        root.setCenter(content);
        return new Scene(root, 1400, 850);
    }

    private void navigate(String key) {
        if (Login.homeStage == null) return;

        switch (key) {
            case "Trips" -> {
                if (callbackScene != null) callbackScene.run();
            }
            case "Dashboard" -> Login.homeStage.setScene(new OrganizerDashboard(key).getOrganizerDashboardScene(() -> Login.homeStage.setScene(scene)));
            case "Logout" -> Login.logout();
            default -> {
                // Keep the detail page focused on the selected trip.
            }
        }
    }

    private void addGridDetail(javafx.scene.layout.GridPane grid, int index, String title, String value) {
        VBox item = new VBox(3);
        Label titleLabel = label(title, 9, MUTED, true);
        Label valueLabel = label(value, 12, WHITE, false);
        valueLabel.setWrapText(true);
        item.getChildren().addAll(titleLabel, valueLabel);
        grid.add(item, index % 2, index / 2);
    }

}
