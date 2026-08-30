package com.yatracoders.view.traveler;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class TravelerNotificationView {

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

    public Scene getTravelerNotificationViewScene(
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
                        "Traveler",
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
                        "Updates from YatraSetu"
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
                        "Stay updated with your trips, bookings and conversations.",
                        12,
                        MUTED,
                        false
                );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // BOOKING NOTIFICATION
        // =====================================================

        VBox booking =
                createCard();

        booking.getChildren().addAll(

                label(
                        "BOOKING UPDATE",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "Rajmachi Night Trek booking confirmed",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your booking has been successfully confirmed. Check My Bookings for complete trip details.",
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
        // CHAT NOTIFICATION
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
                        "Sahyadri Trails sent you a message",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your organizer has replied to your trip discussion.",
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
                        "Payment received successfully",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your payment for Rajmachi Night Trek has been recorded successfully.",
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
        // CUSTOM TRIP
        // =====================================================

        VBox custom =
                createCard();

        custom.getChildren().addAll(

                label(
                        "CUSTOM TRIP",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "Custom Trip Request update",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your organizer is reviewing the requirements submitted for your custom trip.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Yesterday • 05:15 PM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // AI WARNING
        // =====================================================

        VBox ai =
                createCard();

        ai.getChildren().addAll(

                label(
                        "AI SAFETY",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "No active AI warning",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Latest travel safety review completed successfully.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Today",
                        10,
                        MUTED,
                        false
                )
        );

        content.getChildren().addAll(
                header,
                booking,
                chat,
                payment,
                custom,
                ai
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

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        pageRoot.setCenter(
                scroll
        );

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

            case "Dashboard":

                Login.homeStage.setScene(
                        new TravelerDashboard()
                                .getTravelerDashboardScene(
                                        callback
                                )
                );

                break;

            case "Explore":

                Login.homeStage.setScene(
                        new ExploreView()
                                .getExploreViewScene(
                                        callback
                                )
                );

                break;

            case "My Bookings":

                Login.homeStage.setScene(
                        new MyBookingsView()
                                .getMyBookingsViewScene(
                                        callback
                                )
                );

                break;

            case "Marketplace":

                Login.homeStage.setScene(
                        new MarketplaceView()
                                .getMarketplaceViewScene(
                                        callback
                                )
                );

                break;

            case "Chat":

                Login.homeStage.setScene(
                        new ChatView()
                                .getChatViewScene(
                                        callback
                                )
                );

                break;

            case "Map":

                Login.homeStage.setScene(
                        new MapView()
                                .getMapViewScene(
                                        callback
                                )
                );

                break;

            case "AI Assistant":

                Login.homeStage.setScene(
                        new AIAssistantView()
                                .getAIAssistantViewScene(
                                        callback
                                )
                );

                break;

        

            case "Support":

                Login.homeStage.setScene(
                        new SupportView()
                                .getSupportViewScene(
                                        callback
                                )
                );

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new TravelerProfileView()
                                .getTravelerProfileViewScene(
                                        callback
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        getTravelerNotificationViewScene(
                                callback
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