package com.yatracoders.view.organizer;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class OrganizerNotificationView {

    private Scene scene;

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

    private static final String GREEN =
            "#39E86A";

    private static final String ORANGE =
            "#FF841D";

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getOrganizerNotificationViewScene(
            Runnable callBackScene
    ) {

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                key -> navigate(
                        key,
                        callBackScene
                )
        );

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                BG +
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
                        "Organizer",
                        "Notification"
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
                        "Notification",
                        "Updates about your trips, travelers and business"
                )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        VBox content =
                new VBox(16);

        content.setPadding(
                new Insets(28)
        );

        content.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );

        // =====================================================
        // HEADER
        // =====================================================

        VBox header =
                createCard();

        Label title =
                label(
                        "Notifications",
                        22,
                        WHITE,
                        true
                );

        Label subtitle =
                label(
                        "Stay updated with your trips, travelers, bookings and business activities.",
                        12,
                        MUTED,
                        false
                );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // NEW BOOKING
        // =====================================================

        VBox booking =
                createCard();

        booking.getChildren().addAll(

                label(
                        "NEW BOOKING",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "New traveler booking received",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "A traveler has successfully booked your Rajmachi Night Trek. Check your Trips section for booking details.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Today • 10:30 AM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // TRAVELER MESSAGE
        // =====================================================

        VBox chat =
                createCard();

        chat.getChildren().addAll(

                label(
                        "CHAT UPDATE",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "New message from a traveler",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "A traveler has sent you a message regarding their upcoming trip.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Today • 09:45 AM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // CUSTOM TRIP REQUEST
        // =====================================================

        VBox customTrip =
                createCard();

        customTrip.getChildren().addAll(

                label(
                        "CUSTOM TRIP",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "New custom trip request received",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "A traveler has submitted requirements for a custom trip. Review the request and respond through Chat.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Today • 08:20 AM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // PAYMENT
        // =====================================================

        VBox payment =
                createCard();

        payment.getChildren().addAll(

                label(
                        "PAYMENT UPDATE",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "Payment received for your trip",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Payment for the Rajmachi Night Trek booking has been successfully received.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Yesterday • 07:20 PM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // TRIP REMINDER
        // =====================================================

        VBox tripReminder =
                createCard();

        tripReminder.getChildren().addAll(

                label(
                        "TRIP REMINDER",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "Upcoming trip starts soon",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your Rajmachi Night Trek is scheduled soon. Review traveler confirmations and trip requirements before departure.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Tomorrow • 06:00 PM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // TRAVELER CANCELLATION
        // =====================================================

        VBox cancellation =
                createCard();

        cancellation.getChildren().addAll(

                label(
                        "BOOKING CANCELLATION",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "Traveler cancelled a booking",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "A traveler has cancelled their booking for your upcoming trip. Your confirmed traveler count has been updated.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Yesterday • 04:35 PM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // PROFILE / BUSINESS UPDATE
        // =====================================================

        VBox profile =
                createCard();

        profile.getChildren().addAll(

                label(
                        "PROFILE UPDATE",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "Organizer profile information updated",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your organizer profile changes have been saved successfully and are now visible to travelers.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Yesterday • 02:10 PM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // SUBSCRIPTION
        // =====================================================

        VBox subscription =
                createCard();

        subscription.getChildren().addAll(

                label(
                        "SUBSCRIPTION",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "Organizer subscription is active",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your current organizer subscription is active. You can manage your plan from the Subscription section.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "2 days ago",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // SUPPORT
        // =====================================================

        VBox support =
                createCard();

        support.getChildren().addAll(

                label(
                        "SUPPORT",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "Support ticket update",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your support request has been received. The YatraSetu support team will respond shortly.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "3 days ago",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // ADD ALL NOTIFICATIONS
        // =====================================================

        content.getChildren().addAll(
                header,
                booking,
                chat,
                customTrip,
                payment,
                tripReminder,
                cancellation,
                profile,
                subscription,
                support
        );

        // =====================================================
        // SCROLL
        // =====================================================

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(
                true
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
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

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
    // CARD
    // =========================================================

    private VBox createCard() {

        VBox box =
                new VBox(7);

        box.setPadding(
                new Insets(18)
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
            String key,
            Runnable callback
    ) {

        switch (key) {

            // =================================================
            // DASHBOARD
            // =================================================

            case "Dashboard":

                Login.homeStage.setScene(
                        new OrganizerDashboard(key)
                                .getOrganizerDashboardScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // TRIPS
            // =================================================

            case "Trips":

                Login.homeStage.setScene(
                        new OrganizerTripsView()
                                .getOrganizerTripsViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // EXPLORE SERVICES & BRANDS
            // =================================================

            case "Explore Services & Brands":

                Login.homeStage.setScene(
                        new OrganizerExploreServices_Brands()
                                .getExploreViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // CHAT
            // =================================================

            case "Chat":

                Login.homeStage.setScene(
                        new OrganizerChatView()
                                .getOrganizerChatViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // SUBSCRIPTION
            // =================================================

            case "Subscription":

                Login.homeStage.setScene(
                        new OrganizerSubscriptionView()
                                .getOrganizerSubscriptionViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // PROFILE
            // =================================================

            case "Profile":

                Login.homeStage.setScene(
                        new OrganizerProfileView()
                                .getOrganizerProfileViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // NOTIFICATION
            // =================================================

            case "Notification":

                Login.homeStage.setScene(
                        getOrganizerNotificationViewScene(
                                callback
                        )
                );

                break;

            // =================================================
            // SUPPORT
            // =================================================

            case "Support":

                Login.homeStage.setScene(
                        new OrganizerSupportView()
                                .getSupportViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // LOGOUT
            // =================================================

            case "Logout":

                  Login.logout();


                break;

            // =================================================
            // DEFAULT
            // =================================================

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