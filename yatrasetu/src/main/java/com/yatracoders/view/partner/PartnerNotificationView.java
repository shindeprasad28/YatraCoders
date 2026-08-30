package com.yatracoders.view.partner;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class PartnerNotificationView {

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

    public Scene getPartnerNotificationViewScene(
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
                        "Partner",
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
                        "Updates about your services, organizers, brands and business"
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
                        "Stay updated with your services, organizer requests, brand opportunities and business activities.",
                        12,
                        MUTED,
                        false
                );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // NEW SERVICE INQUIRY
        // =====================================================

        VBox serviceInquiry =
                createCard();

        serviceInquiry.getChildren().addAll(

                label(
                        "NEW SERVICE INQUIRY",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "New organizer inquiry received",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "An organizer has shown interest in your service and sent you an inquiry. Open Chat to discuss the service requirements.",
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
        // CHAT UPDATE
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
                        "New message from an organizer",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "An organizer has sent you a message regarding a service requirement for an upcoming trip.",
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
        // SERVICE REQUEST
        // =====================================================

        VBox serviceRequest =
                createCard();

        serviceRequest.getChildren().addAll(

                label(
                        "SERVICE REQUEST",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "New service request received",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "An organizer has requested your service for an upcoming trip. Review the requirements and respond through Chat.",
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
        // PAYMENT UPDATE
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
                        "Payment received for your service",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Payment for a confirmed service booking has been successfully received and recorded in your partner account.",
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
        // UPCOMING SERVICE REMINDER
        // =====================================================

        VBox serviceReminder =
                createCard();

        serviceReminder.getChildren().addAll(

                label(
                        "SERVICE REMINDER",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "Upcoming service booking starts soon",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "You have a confirmed service requirement for an upcoming trip. Review the booking details and prepare before the scheduled date.",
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
        // BOOKING CANCELLATION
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
                        "A service booking was cancelled",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "An organizer has cancelled a previously requested service booking. Your service schedule has been updated.",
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
        // PROFILE UPDATE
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
                        "Partner profile information updated",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your partner profile changes have been saved successfully and are now visible to organizers and relevant brands.",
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
        // BRAND OPPORTUNITY
        // =====================================================

        VBox brandOpportunity =
                createCard();

        brandOpportunity.getChildren().addAll(

                label(
                        "BRAND OPPORTUNITY",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "New brand collaboration opportunity",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "A new business or collaboration opportunity is available for your partner category. Explore Services & Brands to view relevant connections.",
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
                        "Partner subscription is active",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your current partner subscription is active. You can manage your plan and partner benefits from the Subscription section.",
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
                        "Your support request has been received. The YatraSetu support team will respond shortly with an update.",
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
                serviceInquiry,
                chat,
                serviceRequest,
                payment,
                serviceReminder,
                cancellation,
                profile,
                brandOpportunity,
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
                        new PartnerDashboard(key)
                                .getPartnerDashboardScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // SERVICES
            // =================================================

            case "Services":

                Login.homeStage.setScene(
                        new PartnerServicesView()
                                .getPartnerServicesViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // EXPLORE SERVICES & BRANDS
            // =================================================

            case "Explore Services & Brands":

                Login.homeStage.setScene(
                        new PartnerExploreServices_Brands()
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
                        new PartnerChatView()
                                .getPartnerChatViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // SUBSCRIPTION
            // =================================================

            case "Subscription":

                Login.homeStage.setScene(
                        new PartnerSubscriptionView()
                                .getPartnerSubscriptionViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // PROFILE
            // =================================================

            case "Profile":

                Login.homeStage.setScene(
                        new PartnerProfileView()
                                .getPartnerProfileViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // NOTIFICATION
            // =================================================

            case "Notification":

                Login.homeStage.setScene(
                        getPartnerNotificationViewScene(
                                callback
                        )
                );

                break;

            // =================================================
            // SUPPORT
            // =================================================

            case "Support":

                Login.homeStage.setScene(
                        new PartnerSupportView()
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