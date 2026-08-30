package com.yatracoders.view.brand;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class BrandDashboard {

    private Scene scene;

    // =========================================================
    // MAIN SCENE
    // =========================================================

    public Scene getBrandDashboardScene(
            Runnable callBackScene
    ) {

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder();

        sceneHolder.setNavigator(
                this::navigate
        );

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
                        "Brand",
                        "Dashboard"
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
                        "Brand Dashboard",
                        "Manage products, campaigns and travel partnerships"
                )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        ScrollPane scroll =
                new ScrollPane(
                        createDashboardContent()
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

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        return scene;
    }

    // =========================================================
    // DASHBOARD CONTENT
    // =========================================================

    private VBox createDashboardContent() {

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(
                        24,
                        28,
                        40,
                        28
                )
        );

        content.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";"
        );

        // =====================================================
        // TITLE
        // =====================================================

        Label title =
                label(
                        "Welcome back, Brand 👋",
                        25,
                        Sidebar.WHITE,
                        true
                );

        Label subtitle =
                label(
                        "Manage your marketplace products, travel campaigns and partnerships.",
                        12,
                        Sidebar.MUTED,
                        false
                );

        // =====================================================
        // STATS
        // =====================================================

        GridPane stats =
                new GridPane();

        stats.setHgap(
                14
        );

        stats.setVgap(
                14
        );

        stats.add(
                stat(
                        "Active Products",
                        "18",
                        "Visible in Marketplace"
                ),
                0,
                0
        );

        stats.add(
                stat(
                        "Active Campaigns",
                        "06",
                        "Running collaborations"
                ),
                1,
                0
        );

        stats.add(
                stat(
                        "New Orders",
                        "24",
                        "Requires attention"
                ),
                2,
                0
        );

        stats.add(
                stat(
                        "Campaign Reach",
                        "42.8K",
                        "Across YatraSetu"
                ),
                3,
                0
        );

        // =====================================================
        // PRODUCTS SUMMARY
        // =====================================================

        VBox products =
                card();

        products.getChildren().addAll(

                label(
                        "PRODUCT PERFORMANCE",
                        11,
                        Sidebar.MUTED,
                        true
                ),

                row(
                        "Trekking Backpack",
                        "₹2,499",
                        "32 orders"
                ),

                row(
                        "Rain Jacket",
                        "₹1,899",
                        "18 orders"
                ),

                row(
                        "Camping Essentials Kit",
                        "₹3,299",
                        "14 orders"
                ),

                row(
                        "Travel Bottle",
                        "₹599",
                        "27 orders"
                )
        );

        // =====================================================
        // CAMPAIGN SUMMARY
        // =====================================================

        VBox campaigns =
                card();

        campaigns.getChildren().addAll(

                label(
                        "ACTIVE CAMPAIGNS",
                        11,
                        Sidebar.MUTED,
                        true
                ),

                row(
                        "Monsoon Trek Essentials",
                        "Active",
                        "Organizer + Partner"
                ),

                row(
                        "Weekend Adventure Gear",
                        "Active",
                        "Explore promotion"
                ),

                row(
                        "Konkan Travel Collection",
                        "Review",
                        "Awaiting response"
                ),

                row(
                        "Winter Trek Campaign",
                        "Draft",
                        "Not published"
                )
        );

        // =====================================================
        // RECENT ACTIVITY
        // =====================================================

        VBox activity =
                card();

        activity.getChildren().addAll(

                label(
                        "RECENT ACTIVITY",
                        11,
                        Sidebar.MUTED,
                        true
                ),

                activity(
                        "New marketplace order received",
                        "Trekking Backpack",
                        "8 min ago"
                ),

                activity(
                        "Organizer replied to campaign discussion",
                        "Sahyadri Trails",
                        "24 min ago"
                ),

                activity(
                        "Campaign viewed by a partner",
                        "Monsoon Trek Essentials",
                        "1 hr ago"
                ),

                activity(
                        "Product listing updated",
                        "Rain Jacket",
                        "2 hr ago"
                )
        );

        // =====================================================
        // QUICK ACTIONS
        // =====================================================

        HBox actions =
                new HBox(10);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button productsButton =
                action(
                        "Products / Campaigns"
                );

        productsButton.setOnAction(
                e -> navigate(
                        "Products / Campaigns"
                )
        );

        Button exploreButton =
                action(
                        "Explore Orgnizer & Brand"
                );

        exploreButton.setOnAction(
                e -> navigate(
                        "Explore Orgnizer & Brand"
                )
        );

        Button chatButton =
                action(
                        "Chat"
                );

        chatButton.setOnAction(
                e -> navigate(
                        "Chat"
                )
        );

        Button subscriptionButton =
                action(
                        "Subscription"
                );

        subscriptionButton.setOnAction(
                e -> navigate(
                        "Subscription"
                )
        );

        actions.getChildren().addAll(
                productsButton,
                exploreButton,
                chatButton,
                subscriptionButton
        );

        // =====================================================
        // ADD CONTENT
        // =====================================================

        content.getChildren().addAll(
                title,
                subtitle,
                stats,
                products,
                campaigns,
                activity,
                actions
        );

        return content;
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    private VBox stat(
            String title,
            String value,
            String note
    ) {

        VBox box =
                card();

        box.setPrefWidth(
                250
        );

        box.setMinHeight(
                110
        );

        box.getChildren().addAll(

                label(
                        title,
                        11,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        value,
                        24,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        note,
                        11,
                        Sidebar.TEXT,
                        false
                )
        );

        return box;
    }

    // =========================================================
    // INFO ROW
    // =========================================================

    private HBox row(
            String title,
            String value,
            String note
    ) {

        HBox row =
                new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(11)
        );

        row.setStyle(
                "-fx-background-color:" +
                Sidebar.BG +
                ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" +
                Sidebar.BORDER +
                ";" +
                "-fx-border-radius:10;"
        );

        Label titleLabel =
                label(
                        title,
                        13,
                        Sidebar.WHITE,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label valueLabel =
                label(
                        value,
                        12,
                        Sidebar.ORANGE_LIGHT,
                        true
                );

        Label noteLabel =
                label(
                        note,
                        10,
                        Sidebar.MUTED,
                        false
                );

        row.getChildren().addAll(
                titleLabel,
                spacer,
                valueLabel,
                noteLabel
        );

        return row;
    }

    // =========================================================
    // ACTIVITY ROW
    // =========================================================

    private HBox activity(
            String title,
            String detail,
            String time
    ) {

        HBox row =
                new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox text =
                new VBox(3);

        text.getChildren().addAll(

                label(
                        title,
                        13,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        detail,
                        11,
                        Sidebar.MUTED,
                        false
                )
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        row.getChildren().addAll(
                text,
                spacer,
                label(
                        time,
                        10,
                        Sidebar.MUTED,
                        false
                )
        );

        return row;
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
    // ACTION BUTTON
    // =========================================================

    private Button action(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(
                42
        );

        button.setStyle(
                "-fx-background-color:" +
                Sidebar.ORANGE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-padding:8 16;" +
                "-fx-cursor:hand;"
        );

        return button;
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
                new Label(text);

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

                // Already on dashboard
            }

            case "Products / Campaigns" -> {

                Login.homeStage.setScene(
                        new BrandProductsCampaignsView()
                                .getBrandProductsCampaignsViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );
            }

           case "Explore Orgnizer & Brand" -> {

                Login.homeStage.setScene(
                        new BrandExploreOrganizersPartners()
                                .getBrandExploreScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );
            }

            case "Chat" -> {

                Login.homeStage.setScene(
                        new BrandChatView()
                                .getBrandChatViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );
            }

            case "Subscription" -> {

                Login.homeStage.setScene(
                        new BrandSubscriptionView()
                                .getBrandSubscriptionViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );
            }

            case "Support" -> {

                Login.homeStage.setScene(
                        new BrandSupportView()
                                .getSupportViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );
            }

            case "Profile" -> {

                Login.homeStage.setScene(
                        new BrandProfileView()
                                .getBrandProfileViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );
            }

            case "Notification" -> {

                Login.homeStage.setScene(
                        new BrandNotificationView()
                                .getBrandNotificationViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );
            }

            case "Logout" -> {

                  Login.logout();

            }

            default -> System.out.println(
                    "Unknown Brand navigation key: " +
                    key
            );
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