package com.yatracoders.view.traveler;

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
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.TextArea;
import javafx.scene.control.ComboBox;

public class MyBookingsView {

    private Scene scene;

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getMyBookingsViewScene(
            Runnable callBackScene
    ) {

        // =====================================================
        // SIDEBAR SCENE HOLDER
        // =====================================================

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                this::navigate
        );

        
        // =====================================================
        // ROOT
        // =====================================================

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        Sidebar sidebar =
                new Sidebar();

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Traveler",
                        "My Bookings"
                )
        );

        // =====================================================
        // TOP BAR
        // =====================================================
         TopBar topBar =
                new TopBar();


        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Explore",
                        "Trips, tours, treks and adventure experiences"
                )
        );

  

        // =====================================================
        // CONTENT
        // =====================================================

        VBox content =
                createContent();

        // IMPORTANT:
        // Content width should follow ScrollPane viewport.
        // Do NOT use viewportBoundsProperty().map().
        content.setMaxWidth(
                Double.MAX_VALUE
        );

        content.setFillWidth(
                true
        );

        // =====================================================
        // SCROLL PANE
        // =====================================================

        ScrollPane scroll =
                new ScrollPane();

        scroll.setContent(
                content
        );

        // -----------------------------------------------------
        // IMPORTANT SCROLL SETTINGS
        // -----------------------------------------------------

        // Content width follows viewport width
        scroll.setFitToWidth(
                true
        );

        // Do NOT force content height
        // Otherwise vertical scrolling can stop behaving correctly.
        scroll.setFitToHeight(
                false
        );

        // Horizontal scrolling disabled
        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        // Vertical scrolling enabled when content is larger
        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        // Mouse / touch scrolling
        scroll.setPannable(
                true
        );

        // Allow ScrollPane to occupy complete center area
        scroll.setMaxWidth(
                Double.MAX_VALUE
        );

        scroll.setMaxHeight(
                Double.MAX_VALUE
        );

        // -----------------------------------------------------
        // SCROLL STYLE
        // -----------------------------------------------------

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        // -----------------------------------------------------
        // VIEWPORT
        // -----------------------------------------------------

        scroll.setPrefViewportWidth(
                1000
        );

        scroll.setPrefViewportHeight(
                700
        );

        // =====================================================
        // CENTER GROW
        // =====================================================

        BorderPane.setMargin(
                scroll,
                new Insets(0)
        );

        // =====================================================
        // ROOT CENTER
        // =====================================================

        pageRoot.setCenter(
                scroll
        );

        // =====================================================
        // SCENE
        // =====================================================

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        return scene;
    }

    // =========================================================
    // CONTENT
    // =========================================================

    private VBox createContent() {

        VBox root =
                new VBox(22);

        root.setPadding(
                new Insets(
                        25,
                        30,
                        50,
                        30
                )
        );

        root.setFillWidth(
                true
        );

        root.setMaxWidth(
                Double.MAX_VALUE
        );

        root.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";"
        );

        // =====================================================
        // HEADER
        // =====================================================

        Label heading =
                label(
                        "Your Bookings",
                        24,
                        Sidebar.WHITE,
                        true
                );

        Label subtitle =
                label(
                        "Track your trips, booking status and travel details.",
                        12,
                        Sidebar.MUTED,
                        false
                );

        VBox header =
                new VBox(
                        5,
                        heading,
                        subtitle
                );

        // =====================================================
        // FILTERS
        // =====================================================

        HBox filters =
                new HBox(10);

        filters.setAlignment(
                Pos.CENTER_LEFT
        );

        Button all =
                filterButton(
                        "All"
                );

        Button upcoming =
                filterButton(
                        "Upcoming"
                );

        Button completed =
                filterButton(
                        "Completed"
                );

        Button cancelled =
                filterButton(
                        "Cancelled"
                );

        filters.getChildren().addAll(
                all,
                upcoming,
                completed,
                cancelled
        );

        // =====================================================
        // UPCOMING
        // =====================================================

        Label upcomingTitle =
                label(
                        "Upcoming Trips",
                        18,
                        Sidebar.WHITE,
                        true
                );

        VBox upcomingBooking =
                bookingCard(
                        "Rajmachi Night Trek",
                        "Rajmachi, Lonavala",
                        "18 Sep 2026",
                        "2 Days",
                        "₹1,499",
                        "CONFIRMED"
                );

        VBox secondBooking =
                bookingCard(
                        "Harihar Fort Trek",
                        "Nashik",
                        "26 Sep 2026",
                        "1 Day",
                        "₹1,299",
                        "CONFIRMED"
                );

        VBox thirdBooking=bookingCard("Goa Tour", "Goa","10 June 2027","10 Day","₹10,000","CONFIRMED");    

        // =====================================================
        // COMPLETED
        // =====================================================

        Label completedTitle =
                label(
                        "Completed Trips",
                        18,
                        Sidebar.WHITE,
                        true
                );

        VBox completedBooking =
                bookingCard(
                        "Kalsubai Sunrise Trek",
                        "Igatpuri",
                        "10 Aug 2026",
                        "1 Day",
                        "₹999",
                        "COMPLETED"
                );

        // =====================================================
        // ADD CONTENT
        // =====================================================

        root.getChildren().addAll(

                header,

                filters,

                upcomingTitle,

                upcomingBooking,

                secondBooking,

                thirdBooking,

                completedTitle,

                completedBooking
        );

        return root;
    }

    // =========================================================
    // BOOKING CARD
    // =========================================================

    private VBox bookingCard(
            String tripName,
            String location,
            String date,
            String duration,
            String price,
            String status
    ) {

        VBox card =
                new VBox(14);

        card.setPadding(
                new Insets(18)
        );

        card.setMaxWidth(
                Double.MAX_VALUE
        );

        card.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:16;" +
                "-fx-background-radius:16;"
        );

        // =====================================================
        // TOP
        // =====================================================

        HBox top =
                new HBox(12);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox tripInfo =
                new VBox(5);

        Label name =
                label(
                        tripName,
                        17,
                        Sidebar.WHITE,
                        true
                );

        Label place =
                label(
                        "⌖ " + location,
                        12,
                        Sidebar.MUTED,
                        false
                );

        tripInfo.getChildren().addAll(
                name,
                place
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                new Label(
                        status
                );

        statusLabel.setStyle(
                status.equals("CONFIRMED")
                        ?
                        "-fx-background-color:#163B27;" +
                        "-fx-text-fill:#39E86A;" +
                        "-fx-padding:6 10;" +
                        "-fx-background-radius:20;" +
                        "-fx-font-size:10px;" +
                        "-fx-font-weight:bold;"
                        :
                        "-fx-background-color:#24342C;" +
                        "-fx-text-fill:#A9B7B0;" +
                        "-fx-padding:6 10;" +
                        "-fx-background-radius:20;" +
                        "-fx-font-size:10px;" +
                        "-fx-font-weight:bold;"
        );

        top.getChildren().addAll(
                tripInfo,
                spacer,
                statusLabel
        );

        // =====================================================
        // DETAILS
        // =====================================================

        HBox details =
                new HBox(35);

        details.setAlignment(
                Pos.CENTER_LEFT
        );

        details.getChildren().addAll(

                detail(
                        "DATE",
                        date
                ),

                detail(
                        "DURATION",
                        duration
                ),

                detail(
                        "AMOUNT",
                        price
                )
        );

        // =====================================================
        // ACTIONS
        // =====================================================
         
        // =========================================================
// ACTIONS
// =========================================================

HBox actions =
        new HBox(10);

Button detailsButton =
        outlineButton(
                "View Details"
        );

detailsButton.setOnAction(
        e -> showBookingDetails(
                tripName
        )
);

Button ticketButton =
        primaryButton(
                "View Ticket"
        );

ticketButton.setOnAction(
        e -> showTicket(
                tripName
        )
);

actions.getChildren().addAll(
        detailsButton,
        ticketButton
);

// =========================================================
// COMPLETED TRIP REVIEW
// =========================================================

if ("COMPLETED".equals(status)) {

    Button reviewButton =
            primaryButton(
                    "★ Review Trip"
            );

    reviewButton.setOnAction(
            e -> showTripReviewDialog(
                    tripName
            )
    );

    actions.getChildren().add(
            reviewButton
    );
}

        // =========================================================
        // CANCEL
        // =========================================================

        if ("CONFIRMED".equals(status)) {

        Button cancel =
                outlineButton(
                        "Cancel Booking"
                );

        cancel.setOnAction(
                e -> cancelBooking(
                        tripName
                )
        );

        actions.getChildren().add(
                cancel
        );
        }


                // =====================================================
                // CARD CONTENT
                // =====================================================

        card.getChildren().addAll(
                top,
                details,
                actions
        );

        return card;
    }

    // =========================================================
    // DETAIL ITEM
    // =========================================================

    private VBox detail(
            String title,
            String value
    ) {

        VBox box =
                new VBox(4);

        Label titleLabel =
                label(
                        title,
                        9,
                        Sidebar.MUTED,
                        true
                );

        Label valueLabel =
                label(
                        value,
                        12,
                        Sidebar.TEXT,
                        true
                );

        box.getChildren().addAll(
                titleLabel,
                valueLabel
        );

        return box;
    }

    // =========================================================
    // FILTER BUTTON
    // =========================================================

    private Button filterButton(
            String text
    ) {

        Button button =
                new Button(
                        text
                );

        button.setPrefHeight(
                38
        );

        button.setStyle(
                "-fx-background-color:" +
                Sidebar.CARD +
                ";" +
                "-fx-text-fill:" +
                Sidebar.TEXT +
                ";" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:20;" +
                "-fx-background-radius:20;" +
                "-fx-padding:7 16;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // PRIMARY BUTTON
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
                "-fx-background-color:#FF841D;" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-padding:8 15;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // OUTLINE BUTTON
    // =========================================================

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
                "-fx-text-fill:#39E86A;" +
                "-fx-border-color:#39E86A;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-padding:8 15;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // BOOKING DETAILS
    // =========================================================

    private void showBookingDetails(
            String tripName
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Booking Details"
        );

        alert.setHeaderText(
                tripName
        );

        alert.setContentText(
                "Booking Status: Confirmed\n" +
                "Traveler: You\n" +
                "Trip: " + tripName + "\n\n" +
                "Complete itinerary and organizer details " +
                "will be available here."
        );

        alert.showAndWait();
    }


    // =========================================================
// TRIP REVIEW
// =========================================================

private void showTripReviewDialog(
        String tripName
) {

    Dialog<ButtonType> dialog =
            new Dialog<>();

    dialog.setTitle(
            "Review Trip"
    );

    dialog.setHeaderText(
            "Share your experience"
    );

    VBox root =
            new VBox(14);

    root.setPadding(
            new Insets(20)
    );

    root.setPrefWidth(
            500
    );

    Label tripLabel =
            label(
                    tripName,
                    19,
                    Sidebar.WHITE,
                    true
            );

    Label info =
            label(
                    "Your review will help other travelers choose a trusted organizer.",
                    12,
                    Sidebar.MUTED,
                    false
            );

    Label ratingLabel =
            label(
                    "Your Rating",
                    12,
                    Sidebar.TEXT,
                    true
            );

    ComboBox<Integer> rating =
            new ComboBox<>();

    rating.getItems().addAll(
            1,
            2,
            3,
            4,
            5
    );

    rating.setValue(
            5
    );

    rating.setPrefHeight(
            40
    );

    Label reviewLabel =
            label(
                    "Your Review",
                    12,
                    Sidebar.TEXT,
                    true
            );

    TextArea review =
            new TextArea();

    review.setPromptText(
            "Tell us about the organizer, trip experience, safety, itinerary..."
    );

    review.setPrefRowCount(
            6
    );

    review.setWrapText(
            true
    );

    review.setStyle(
            "-fx-background-color:" +
            Sidebar.BG +
            ";" +
            "-fx-text-fill:" +
            Sidebar.WHITE +
            ";" +
            "-fx-prompt-text-fill:" +
            Sidebar.MUTED +
            ";" +
            "-fx-border-color:" +
            Sidebar.BORDER +
            ";" +
            "-fx-border-radius:10;" +
            "-fx-background-radius:10;"
    );

    root.getChildren().addAll(
            tripLabel,
            info,
            ratingLabel,
            rating,
            reviewLabel,
            review
    );

    dialog.getDialogPane().setContent(
            root
    );

    ButtonType submit =
            new ButtonType(
                    "Submit Review",
                    ButtonBar.ButtonData.OK_DONE
            );

    dialog.getDialogPane()
            .getButtonTypes()
            .addAll(
                    submit,
                    ButtonType.CANCEL
            );

    dialog.getDialogPane().setStyle(
            "-fx-background-color:" +
            Sidebar.CARD +
            ";"
    );

    Button submitButton =
            (Button) dialog
                    .getDialogPane()
                    .lookupButton(
                            submit
                    );

    submitButton.setStyle(
            "-fx-background-color:#FF841D;" +
            "-fx-text-fill:white;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:10;" +
            "-fx-padding:9 15;"
    );

    dialog.setResultConverter(
            button -> {

                if (button == submit) {

                    String reviewText =
                            review.getText()
                                    .trim();

                    if (reviewText.isEmpty()) {

                        Alert alert =
                                new Alert(
                                        Alert.AlertType.WARNING
                                );

                        alert.setTitle(
                                "Review Required"
                        );

                        alert.setHeaderText(
                                "Please write your review"
                        );

                        alert.setContentText(
                                "Tell us about your trip experience."
                        );

                        alert.showAndWait();

                        return null;
                    }

                    saveTripReview(
                            tripName,
                            rating.getValue(),
                            reviewText
                    );
                }

                return button;
            }
    );

    dialog.showAndWait();
}

// =========================================================
// SAVE TRIP REVIEW
// =========================================================

private void saveTripReview(
        String tripName,
        int rating,
        String review
) {

    System.out.println(
            "================================================"
    );

    System.out.println(
            "TRIP REVIEW SUBMITTED"
    );

    System.out.println(
            "Trip: " + tripName
    );

    System.out.println(
            "Rating: " + rating + "/5"
    );

    System.out.println(
            "Review: " + review
    );

    System.out.println(
            "================================================"
    );

    Alert alert =
            new Alert(
                    Alert.AlertType.INFORMATION
            );

    alert.setTitle(
            "Review Submitted"
    );

    alert.setHeaderText(
            "Thank you for your feedback!"
    );

    alert.setContentText(
            "Your review for \"" +
            tripName +
            "\" has been submitted."
    );

    alert.showAndWait();
}
    // =========================================================
    // TICKET
    // =========================================================

    private void showTicket(
            String tripName
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Digital Ticket"
        );

        alert.setHeaderText(
                tripName
        );

        alert.setContentText(
                "Booking ID: YS-2026-001\n\n" +
                "Status: CONFIRMED\n" +
                "Your digital QR ticket will appear here."
        );

        alert.showAndWait();
    }

    // =========================================================
    // CANCEL
    // =========================================================

    private void cancelBooking(
            String tripName
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Cancel Booking"
        );

        alert.setHeaderText(
                "Cancel " + tripName + "?"
        );

        alert.setContentText(
                "Are you sure you want to cancel this booking?"
        );

        alert.showAndWait();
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
    // NAVIGATION
    // =========================================================

    private void navigate(
            String key
    ) {

        if (Login.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard" -> {

                Login.homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                );
            }

            case "Explore" -> {

                Login.homeStage.setScene(
                        new ExploreView()
                                .getExploreViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                );
            }

            case "My Bookings" -> {

                // Already on My Bookings.
            }

            case "Marketplace" -> {

                Login.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                );
            }

            case "Chat" -> {

                Login.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                );
            }

            case "Map" -> {

                Login.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                );
            }

            case "AI Assistant" -> {

                Login.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                );
            }

           

            case "Support" -> {

                Login.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                );
            }

            case "Profile" -> {

                Login.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                );
            }

            case "Notification" -> {

                Login.homeStage.setScene(
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                );
            }

            case "Logout" -> {

                 Login.logout();

            }

            default -> {

                System.out.println(
                        "Unknown navigation key: "
                                + key
                );
            }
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