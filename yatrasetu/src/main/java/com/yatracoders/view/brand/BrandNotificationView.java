package com.yatracoders.view.brand;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class BrandNotificationView {

    private Scene scene;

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

    private static final String GREEN =
            "#39E86A";

    private static final String ORANGE =
            "#FF841D";

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getBrandNotificationViewScene(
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
                        "Brand",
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
                        "Updates about campaigns, organizers, partnerships and your brand"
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
                        "Stay updated with your brand campaigns, organizer collaborations, sponsorship opportunities, payments and account activities.",
                        12,
                        MUTED,
                        false
                );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // NEW ORGANIZER REQUEST
        // =====================================================

        VBox organizerRequest =
                createCard();

        organizerRequest.getChildren().addAll(

                label(
                        "ORGANIZER REQUEST",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "New collaboration request received",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "An organizer has sent a collaboration request for an upcoming trip or event. Review the opportunity and connect through Chat.",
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
        // CAMPAIGN UPDATE
        // =====================================================

        VBox campaignUpdate =
                createCard();

        campaignUpdate.getChildren().addAll(

                label(
                        "CAMPAIGN UPDATE",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "Campaign performance has been updated",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "New engagement and campaign activity data is available. Review your active brand campaign to track its current performance.",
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
        // SPONSORSHIP OPPORTUNITY
        // =====================================================

        VBox sponsorship =
                createCard();

        sponsorship.getChildren().addAll(

                label(
                        "SPONSORSHIP OPPORTUNITY",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "New sponsorship opportunity available",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "A relevant organizer trip or travel activity is looking for brand sponsorship or collaboration. Explore the opportunity for more details.",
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
                        "An organizer has sent you a message regarding a possible campaign, collaboration or sponsorship requirement.",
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
        // COLLABORATION CONFIRMED
        // =====================================================

        VBox collaboration =
                createCard();

        collaboration.getChildren().addAll(

                label(
                        "COLLABORATION CONFIRMED",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "Organizer collaboration confirmed",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your brand collaboration with an organizer has been confirmed. You can coordinate campaign requirements and deliverables through Chat.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Yesterday • 05:40 PM",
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
                        "Brand payment has been successfully processed",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "A payment related to your brand campaign, sponsorship or collaboration has been successfully processed and recorded.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Yesterday • 03:15 PM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // CAMPAIGN REMINDER
        // =====================================================

        VBox campaignReminder =
                createCard();

        campaignReminder.getChildren().addAll(

                label(
                        "CAMPAIGN REMINDER",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "Upcoming campaign activity starts soon",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "You have an upcoming campaign or collaboration activity. Review campaign requirements, dates and planned deliverables.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "Tomorrow • 10:00 AM",
                        10,
                        MUTED,
                        false
                )
        );

        // =====================================================
        // PARTNER CONNECTION
        // =====================================================

        VBox partnerConnection =
                createCard();

        partnerConnection.getChildren().addAll(

                label(
                        "PARTNER CONNECTION",
                        10,
                        ORANGE,
                        true
                ),

                label(
                        "New service partner connection available",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "A relevant YatraSetu service partner is available for a potential brand campaign or collaboration opportunity.",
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
        // BRAND PROFILE UPDATE
        // =====================================================

        VBox profile =
                createCard();

        profile.getChildren().addAll(

                label(
                        "BRAND PROFILE UPDATE",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "Brand profile information updated",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your brand profile changes have been saved successfully and the updated information is now available on your YatraSetu brand account.",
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
        // VERIFICATION UPDATE
        // =====================================================

        VBox verification =
                createCard();

        verification.getChildren().addAll(

                label(
                        "VERIFICATION",
                        10,
                        GREEN,
                        true
                ),

                label(
                        "Brand verification status updated",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your submitted brand or business verification information has received an update. Open your Profile to review the latest status.",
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
                        "Brand subscription is active",
                        15,
                        WHITE,
                        true
                ),

                label(
                        "Your current brand subscription is active. You can manage your plan, billing and available brand benefits from the Subscription section.",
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
                        "Your brand support request has been received. The YatraSetu support team will review your issue and provide an update.",
                        12,
                        TEXT,
                        false
                ),

                label(
                        "4 days ago",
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
                organizerRequest,
                campaignUpdate,
                sponsorship,
                chat,
                collaboration,
                payment,
                campaignReminder,
                partnerConnection,
                profile,
                verification,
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
                        new BrandDashboard()
                                .getBrandDashboardScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // CAMPAIGNS
            // =================================================

            case "Products / Campaigns":

                Login.homeStage.setScene(
                        new BrandProductsCampaignsView()
                                .getBrandProductsCampaignsViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // EXPLORE SERVICES & BRANDS
            // =================================================

            case "Explore Organizer & Brands":

                Login.homeStage.setScene(
                        new BrandExploreOrganizersPartners()
                                .getBrandExploreScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // CHAT
            // =================================================

            case "Chat":

                Login.homeStage.setScene(
                        new BrandChatView()
                                .getBrandChatViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // SUBSCRIPTION
            // =================================================

            case "Subscription":

                Login.homeStage.setScene(
                        new BrandSubscriptionView()
                                .getBrandSubscriptionViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // PROFILE
            // =================================================

            case "Profile":

                Login.homeStage.setScene(
                        new BrandProfileView()
                                .getBrandProfileViewScene(
                                        callback
                                )
                );

                break;

            // =================================================
            // NOTIFICATION
            // =================================================

            case "Notification":

                Login.homeStage.setScene(
                        getBrandNotificationViewScene(
                                callback
                        )
                );

                break;

            // =================================================
            // SUPPORT
            // =================================================

            case "Support":

                Login.homeStage.setScene(
                        new BrandSupportView()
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