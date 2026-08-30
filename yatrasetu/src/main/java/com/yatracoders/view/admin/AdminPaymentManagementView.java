package com.yatracoders.view.admin;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class AdminPaymentManagementView {

    private Scene scene;

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getAdminPaymentManagementViewScene(
            Runnable callback
    ) {

        Sidebar.SceneHolder holder =
                new Sidebar.SceneHolder();

        holder.setNavigator(
                this::navigate
        );

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        root.setLeft(
                new Sidebar()
                        .createSidebar(
                                holder,
                                "Admin",
                                "Payments"
                        )
        );

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "Payments",
                                "Manage platform payments and transactions"
                        )
        );

        ScrollPane scroll =
                new ScrollPane(
                        createContent()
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
                "-fx-background-color:transparent;"
                        + "-fx-background:transparent;"
                        + "-fx-border-color:transparent;"
        );

        root.setCenter(scroll);

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    }

    // =========================================================
    // CONTENT
    // =========================================================

    private VBox createContent() {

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

        content.setFillWidth(true);

        content.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        // =====================================================
        // HEADER
        // =====================================================

        VBox header =
                new VBox(5);

        header.getChildren().addAll(

                label(
                        "Payment Management",
                        26,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "Monitor trip bookings, marketplace orders, campaigns and other platform transactions.",
                        12,
                        Sidebar.MUTED,
                        false
                )
        );

        // =====================================================
        // PAYMENT OVERVIEW
        // =====================================================

        Label overviewTitle =
                label(
                        "PAYMENT OVERVIEW",
                        12,
                        Sidebar.MUTED,
                        true
                );

        GridPane stats =
                new GridPane();

        stats.setHgap(14);
        stats.setVgap(14);

        VBox totalTransactions =
                statCard(
                        "Total Transactions",
                        "0",
                        "Connected payment data will appear here"
                );

        VBox completedPayments =
                statCard(
                        "Completed",
                        "0",
                        "Successfully completed payments"
                );

        VBox pendingPayments =
                statCard(
                        "Pending",
                        "0",
                        "Payments awaiting completion"
                );

        VBox failedPayments =
                statCard(
                        "Failed / Refunded",
                        "0",
                        "Failed or refunded transactions"
                );

        stats.add(
                totalTransactions,
                0,
                0
        );

        stats.add(
                completedPayments,
                1,
                0
        );

        stats.add(
                pendingPayments,
                2,
                0
        );

        stats.add(
                failedPayments,
                3,
                0
        );

        for (
                int i = 0;
                i < 4;
                i++
        ) {

            GridPane.setHgrow(
                    stats.getChildren().get(i),
                    Priority.ALWAYS
            );
        }

        // =====================================================
        // PAYMENT INFORMATION
        // =====================================================

        VBox infoCard =
                card();

        infoCard.getChildren().addAll(

                label(
                        "PAYMENT ACTIVITY",
                        12,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        "All payments across YatraSetu will be managed from one place.",
                        16,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "When payment services are connected, this section can show transactions from trip bookings, product orders, campaigns and other platform activities.",
                        12,
                        Sidebar.TEXT,
                        false
                )
        );

        // =====================================================
        // SEARCH
        // =====================================================

        VBox searchCard =
                card();

        HBox searchHeader =
                new HBox();

        searchHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox searchText =
                new VBox(4);

        searchText.getChildren().addAll(

                label(
                        "SEARCH TRANSACTIONS",
                        12,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        "Search by transaction ID, user email or payment reference.",
                        12,
                        Sidebar.TEXT,
                        false
                )
        );

        Region searchSpacer =
                new Region();

        HBox.setHgrow(
                searchSpacer,
                Priority.ALWAYS
        );

        Button refreshButton =
                actionButton(
                        "Refresh"
                );

        refreshButton.setOnAction(
                e -> refreshPayments()
        );

        searchHeader.getChildren().addAll(
                searchText,
                searchSpacer,
                refreshButton
        );

        TextField searchField =
                new TextField();

        searchField.setPromptText(
                "Search transactions..."
        );

        searchField.setPrefHeight(44);

        searchField.setStyle(
                inputStyle()
        );

        searchField.textProperty().addListener(
                (
                        observable,
                        oldValue,
                        newValue
                ) -> {
                    // Future:
                    // Filter payment data from Firebase / database.
                }
        );

        searchCard.getChildren().addAll(
                searchHeader,
                searchField
        );

        // =====================================================
        // TRANSACTION LIST
        // =====================================================

        VBox transactionsCard =
                card();

        HBox transactionHeader =
                new HBox();

        transactionHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox transactionText =
                new VBox(4);

        transactionText.getChildren().addAll(

                label(
                        "ALL TRANSACTIONS",
                        12,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        "Payment records will appear here after the payment data layer is connected.",
                        12,
                        Sidebar.TEXT,
                        false
                )
        );

        Region transactionSpacer =
                new Region();

        HBox.setHgrow(
                transactionSpacer,
                Priority.ALWAYS
        );

        Label countLabel =
                new Label(
                        "0 Records"
                );

        countLabel.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-text-fill:"
                        + Sidebar.MUTED
                        + ";"
                        + "-fx-font-size:10px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-padding:7 11;"
                        + "-fx-background-radius:8;"
        );

        transactionHeader.getChildren().addAll(
                transactionText,
                transactionSpacer,
                countLabel
        );

        Region divider =
                new Region();

        divider.setPrefHeight(1);

        divider.setStyle(
                "-fx-background-color:"
                        + Sidebar.BORDER
                        + ";"
        );

        VBox emptyBox =
                new VBox(10);

        emptyBox.setAlignment(
                Pos.CENTER
        );

        emptyBox.setPadding(
                new Insets(
                        45,
                        20,
                        45,
                        20
                )
        );

        Label emptyTitle =
                label(
                        "No Payment Records Yet",
                        17,
                        Sidebar.WHITE,
                        true
                );

        Label emptyDescription =
                label(
                        "Transaction records will automatically appear here when users make payments through the connected payment system.",
                        12,
                        Sidebar.MUTED,
                        false
                );

        emptyDescription.setMaxWidth(
                560
        );

        emptyDescription.setAlignment(
                Pos.CENTER
        );

        Button supportButton =
                actionButton(
                        "View Support Requests"
                );

        supportButton.setOnAction(
                e -> navigate(
                        "Disputes & Support"
                )
        );

        emptyBox.getChildren().addAll(
                emptyTitle,
                emptyDescription,
                supportButton
        );

        transactionsCard.getChildren().addAll(
                transactionHeader,
                divider,
                emptyBox
        );

        // =====================================================
        // FUTURE PAYMENT FLOW
        // =====================================================

        VBox futureCard =
                card();

        futureCard.getChildren().addAll(

                label(
                        "PAYMENT FLOW",
                        12,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        "Future data integration",
                        16,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "Trip Booking → Payment → Transaction Record → Admin Monitoring",
                        12,
                        Sidebar.TEXT,
                        false
                ),

                label(
                        "Product Order → Payment → Transaction Record → Admin Monitoring",
                        12,
                        Sidebar.TEXT,
                        false
                ),

                label(
                        "Brand Campaign / Other Services → Payment → Transaction Record",
                        12,
                        Sidebar.TEXT,
                        false
                )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        content.getChildren().addAll(
                header,
                overviewTitle,
                stats,
                infoCard,
                searchCard,
                transactionsCard,
                futureCard
        );

        return content;
    }

    // =========================================================
    // REFRESH
    // =========================================================

    private void refreshPayments() {

        /*
         * Future implementation:
         *
         * List<Payment> payments =
         *      PaymentDAO.getAllPayments();
         *
         * Update:
         * - Total Transactions
         * - Completed
         * - Pending
         * - Failed / Refunded
         * - Transaction List
         *
         * UI structure does not need to change.
         */
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    private VBox statCard(
            String title,
            String value,
            String note
    ) {

        VBox box =
                card();

        box.setMinHeight(115);

        box.getChildren().addAll(

                label(
                        title,
                        11,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        value,
                        25,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        note,
                        10,
                        Sidebar.TEXT,
                        false
                )
        );

        return box;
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
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-background-radius:16;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:16;"
        );

        return box;
    }

    // =========================================================
    // BUTTON
    // =========================================================

    private Button actionButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(42);

        button.setStyle(
                "-fx-background-color:"
                        + Sidebar.ORANGE
                        + ";"
                        + "-fx-text-fill:white;"
                        + "-fx-font-size:12px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:8 16;"
                        + "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // INPUT STYLE
    // =========================================================

    private String inputStyle() {

        return
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
                        + "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-prompt-text-fill:"
                        + Sidebar.MUTED
                        + ";"
                        + "-fx-font-size:12px;"
                        + "-fx-background-radius:10;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:10;"
                        + "-fx-padding:0 14;";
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

        label.setWrapText(true);

        label.setStyle(
                "-fx-text-fill:"
                        + color
                        + ";"
                        + "-fx-font-size:"
                        + size
                        + "px;"
                        + "-fx-font-weight:"
                        + (
                        bold
                                ? "bold"
                                : "normal"
                )
                        + ";"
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

            case "Dashboard":

                Login.homeStage.setScene(
                        new AdminDashboard()
                                .getAdminDashboardScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Users":

                Login.homeStage.setScene(
                        new AdminUserManagementView()
                                .getAdminUserManagementViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Payments":

                Login.homeStage.setScene(
                        getAdminPaymentManagementViewScene(
                                () -> Login.homeStage.setScene(
                                        scene
                                )
                        )
                );

                break;

        case "Travel Chat Controlls" :
                Login.homeStage.setScene(
                        new AdminTravelerChatManagementView()
                                .getAdminTravelerChatControlScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Support/Ticekts":

                Login.homeStage.setScene(
                        new AdminSupportManagementView()
                                .getAdminSupportManagementViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;
            case "Analytics":

                Login.homeStage.setScene(
                        new AdminAnalyticsView()
                                .getAdminAnalyticsViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new AdminNotificationView()
                                .getAdminNotificationViewScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new AdminProfileView()
                                .getAdminProfileViewScene(
                                        () -> Login.homeStage.setScene(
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

        if (callback != null) {
            callback.run();
        }
    }
}