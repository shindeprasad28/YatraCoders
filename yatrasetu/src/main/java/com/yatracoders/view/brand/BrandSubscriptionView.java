package com.yatracoders.view.brand;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class BrandSubscriptionView {

    private Scene scene;

    // =========================================================
    // DEMO SUBSCRIPTION STATE
    // =========================================================

    private String currentPlanName = "Starter";
    private String currentPlanPrice = "₹0";
    private String currentPlanStatus = "Active";

    private VBox currentPlanContainer;
    private VBox billingContainer;
    private VBox plansContainer;

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getBrandSubscriptionViewScene(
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
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";"
        );

        root.setLeft(
                new Sidebar()
                        .createSidebar(
                                holder,
                                "Brand",
                                "Subscription"
                        )
        );

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "Subscription",
                                "Manage your brand subscription and campaign benefits"
                        )
        );

        VBox content =
                new VBox(18);

        content.setPadding(
                new Insets(20)
        );

        content.setFillWidth(
                true
        );

        content.setStyle(
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";"
        );

        // =====================================================
        // PAGE HEADER
        // =====================================================

        VBox header =
                new VBox(5);

        header.getChildren().addAll(

                label(
                        "Subscription",
                        24,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "Choose the plan that fits your brand and campaign goals.",
                        12,
                        Sidebar.MUTED,
                        false
                )
        );

        content.getChildren().add(
                header
        );

        // =====================================================
        // CURRENT PLAN
        // =====================================================

        currentPlanContainer =
                new VBox();

        refreshCurrentPlan();

        content.getChildren().add(
                currentPlanContainer
        );

        // =====================================================
        // AVAILABLE PLANS TITLE
        // =====================================================

        Label plansTitle =
                label(
                        "Available Plans",
                        18,
                        Sidebar.WHITE,
                        true
                );

        content.getChildren().add(
                plansTitle
        );

        // =====================================================
        // PLANS CONTAINER
        // =====================================================

        plansContainer =
                new VBox();

        refreshPlans();

        content.getChildren().add(
                plansContainer
        );

        // =====================================================
        // BILLING INFORMATION
        // =====================================================

        billingContainer =
                new VBox();

        refreshBillingSection();

        content.getChildren().add(
                billingContainer
        );

        // =====================================================
        // BOTTOM SPACE
        // =====================================================

        Region bottomSpace =
                new Region();

        bottomSpace.setMinHeight(
                30
        );

        content.getChildren().add(
                bottomSpace
        );

        // =====================================================
        // SCROLL PANE
        // =====================================================

        ScrollPane scrollPane =
                new ScrollPane(
                        content
                );

        scrollPane.setFitToWidth(
                true
        );

        scrollPane.setFitToHeight(
                false
        );

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setPannable(
                true
        );

        scrollPane.setStyle(
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-border-color:transparent;" +
                        "-fx-padding:0;" +
                        "-fx-background-insets:0;" +
                        "-fx-control-inner-background:" +
                        Sidebar.BG +
                        ";"
        );

        root.setCenter(
                scrollPane
        );

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    }

    // =========================================================
    // REFRESH CURRENT PLAN
    // =========================================================

    private void refreshCurrentPlan() {

        if (currentPlanContainer == null) {
            return;
        }

        currentPlanContainer
                .getChildren()
                .clear();

        currentPlanContainer
                .getChildren()
                .add(
                        createCurrentPlan()
                );
    }

    // =========================================================
    // REFRESH PLANS
    // =========================================================

    private void refreshPlans() {

        if (plansContainer == null) {
            return;
        }

        plansContainer
                .getChildren()
                .clear();

        HBox plans =
                new HBox(16);

        plans.setAlignment(
                Pos.TOP_LEFT
        );

        plans.setFillHeight(
                true
        );

        VBox starterPlan =
                createPlanCard(
                        "Starter",
                        "₹0",
                        "Perfect for getting your brand started",
                        new String[]{
                                "Basic brand profile",
                                "Explore travel communities",
                                "Basic collaboration access",
                                "Limited campaign visibility"
                        },
                        false,
                        "Free Plan"
                );

        VBox professionalPlan =
                createPlanCard(
                        "Professional",
                        "₹1,499 / month",
                        "For brands growing their travel presence",
                        new String[]{
                                "Everything in Starter",
                                "Create more campaigns",
                                "Higher campaign visibility",
                                "Priority collaboration access",
                                "Advanced chat access"
                        },
                        true,
                        "Upgrade"
                );

        VBox premiumPlan =
                createPlanCard(
                        "Premium",
                        "₹2,999 / month",
                        "For brands seeking maximum reach",
                        new String[]{
                                "Everything in Professional",
                                "Maximum campaign visibility",
                                "Featured campaign placement",
                                "Priority support",
                                "Advanced brand insights"
                        },
                        false,
                        "Choose Premium"
                );

        HBox.setHgrow(
                starterPlan,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                professionalPlan,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                premiumPlan,
                Priority.ALWAYS
        );

        starterPlan.setMaxWidth(
                Double.MAX_VALUE
        );

        professionalPlan.setMaxWidth(
                Double.MAX_VALUE
        );

        premiumPlan.setMaxWidth(
                Double.MAX_VALUE
        );

        plans.getChildren().addAll(
                starterPlan,
                professionalPlan,
                premiumPlan
        );

        plansContainer
                .getChildren()
                .add(
                        plans
                );
    }

    // =========================================================
    // CURRENT PLAN
    // =========================================================

    private VBox createCurrentPlan() {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(18)
        );

        card.setStyle(
                "-fx-background-color:" +
                        Sidebar.CARD +
                        ";" +
                        "-fx-background-radius:16;" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:16;"
        );

        HBox top =
                new HBox();

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox details =
                new VBox(5);

        String planDescription;

        if (currentPlanName.equals("Starter")) {

            planDescription =
                    "You are currently using the free brand plan.";

        } else {

            planDescription =
                    "Your paid brand subscription is currently active.";
        }

        details.getChildren().addAll(

                label(
                        "Current Plan",
                        12,
                        Sidebar.MUTED,
                        false
                ),

                label(
                        currentPlanName +
                                " Plan",
                        20,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "Plan Price: " +
                                currentPlanPrice,
                        11,
                        Sidebar.ORANGE,
                        true
                ),

                label(
                        planDescription,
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

        Label status =
                new Label(
                        currentPlanStatus.toUpperCase()
                );

        status.setStyle(
                "-fx-background-color:" +
                        Sidebar.ORANGE +
                        ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:10px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:20;" +
                        "-fx-padding:7 12;"
        );

        top.getChildren().addAll(
                details,
                spacer,
                status
        );

        card.getChildren().add(
                top
        );

        return card;
    }

    // =========================================================
    // PLAN CARD
    // =========================================================

    private VBox createPlanCard(
            String name,
            String price,
            String description,
            String[] features,
            boolean popular,
            String buttonText
    ) {

        VBox card =
                new VBox(14);

        card.setPadding(
                new Insets(18)
        );

        card.setPrefWidth(
                330
        );

        card.setMinWidth(
                250
        );

        card.setMinHeight(
                390
        );

        card.setStyle(
                "-fx-background-color:" +
                        Sidebar.CARD +
                        ";" +
                        "-fx-background-radius:16;" +
                        "-fx-border-color:" +
                        (
                                popular
                                        ? Sidebar.ORANGE
                                        : Sidebar.BORDER
                        ) +
                        ";" +
                        "-fx-border-radius:16;"
        );

        if (popular) {

            Label popularLabel =
                    new Label(
                            "MOST POPULAR"
                    );

            popularLabel.setStyle(
                    "-fx-background-color:" +
                            Sidebar.ORANGE +
                            ";" +
                            "-fx-text-fill:white;" +
                            "-fx-font-size:9px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-background-radius:20;" +
                            "-fx-padding:6 10;"
            );

            card.getChildren().add(
                    popularLabel
            );
        }

        card.getChildren().addAll(

                label(
                        name,
                        20,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        price,
                        22,
                        Sidebar.ORANGE,
                        true
                ),

                label(
                        description,
                        11,
                        Sidebar.MUTED,
                        false
                )
        );

        VBox featureBox =
                new VBox(9);

        for (String feature : features) {

            HBox row =
                    new HBox(8);

            row.setAlignment(
                    Pos.CENTER_LEFT
            );

            Label check =
                    new Label(
                            "✓"
                    );

            check.setStyle(
                    "-fx-text-fill:" +
                            Sidebar.ORANGE +
                            ";" +
                            "-fx-font-weight:bold;" +
                            "-fx-font-size:13px;"
            );

            Label text =
                    label(
                            feature,
                            11,
                            Sidebar.WHITE,
                            false
                    );

            row.getChildren().addAll(
                    check,
                    text
            );

            featureBox.getChildren().add(
                    row
            );
        }

        VBox.setVgrow(
                featureBox,
                Priority.ALWAYS
        );

        Button action =
                new Button();

        action.setMaxWidth(
                Double.MAX_VALUE
        );

        // =====================================================
        // CURRENT PLAN BUTTON
        // =====================================================

        if (name.equals(currentPlanName)) {

            action.setText(
                    "Current Plan"
            );

            action.setDisable(
                    true
            );

            action.setStyle(
                    "-fx-background-color:" +
                            Sidebar.BG +
                            ";" +
                            "-fx-text-fill:" +
                            Sidebar.MUTED +
                            ";" +
                            "-fx-background-radius:10;" +
                            "-fx-padding:11 16;"
            );
        }

        // =====================================================
        // STARTER PLAN BUTTON
        // =====================================================

        else if (name.equals("Starter")) {

            action.setText(
                    "Free Plan"
            );

            action.setDisable(
                    true
            );

            action.setStyle(
                    "-fx-background-color:" +
                            Sidebar.BG +
                            ";" +
                            "-fx-text-fill:" +
                            Sidebar.MUTED +
                            ";" +
                            "-fx-background-radius:10;" +
                            "-fx-padding:11 16;"
            );
        }

        // =====================================================
        // PAID PLAN BUTTON
        // =====================================================

        else {

            action.setText(
                    buttonText
            );

            action.setStyle(
                    "-fx-background-color:" +
                            Sidebar.ORANGE +
                            ";" +
                            "-fx-text-fill:white;" +
                            "-fx-font-weight:bold;" +
                            "-fx-background-radius:10;" +
                            "-fx-padding:11 16;" +
                            "-fx-cursor:hand;"
            );

            action.setOnAction(
                    e ->
                            openPaymentDialog(
                                    name,
                                    price
                            )
            );
        }

        card.getChildren().addAll(
                featureBox,
                action
        );

        return card;
    }

    // =========================================================
    // DEMO PAYMENT DIALOG
    // =========================================================

    private void openPaymentDialog(
            String plan,
            String price
    ) {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Complete Subscription"
        );

        dialog.setHeaderText(
                "Purchase " +
                        plan +
                        " Plan"
        );

        ButtonType payButton =
                new ButtonType(
                        "Pay Now",
                        ButtonType.OK.getButtonData()
                );

        ButtonType cancelButton =
                ButtonType.CANCEL;

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        payButton,
                        cancelButton
                );

        VBox box =
                new VBox(12);

        box.setPadding(
                new Insets(15)
        );

        Label amountLabel =
                label(
                        "Amount: " +
                                price,
                        20,
                        Sidebar.ORANGE,
                        true
                );

        Label demoLabel =
                label(
                        "Demo payment only. Enter any valid-looking payment details and click Pay Now.",
                        11,
                        Sidebar.MUTED,
                        false
                );

        TextField cardHolder =
                new TextField();

        cardHolder.setPromptText(
                "Card Holder Name"
        );

        TextField cardNumber =
                new TextField();

        cardNumber.setPromptText(
                "Card Number"
        );

        TextField upiId =
                new TextField();

        upiId.setPromptText(
                "UPI ID (Optional)"
        );

        String inputStyle =
                "-fx-background-color:" +
                        Sidebar.BG +
                        ";" +
                        "-fx-text-fill:" +
                        Sidebar.WHITE +
                        ";" +
                        "-fx-prompt-text-fill:" +
                        Sidebar.MUTED +
                        ";" +
                        "-fx-background-radius:8;" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:8;" +
                        "-fx-padding:10;";

        cardHolder.setStyle(
                inputStyle
        );

        cardNumber.setStyle(
                inputStyle
        );

        upiId.setStyle(
                inputStyle
        );

        box.getChildren().addAll(

                amountLabel,

                demoLabel,

                label(
                        "Payment Details",
                        12,
                        Sidebar.WHITE,
                        true
                ),

                cardHolder,

                cardNumber,

                upiId
        );

        dialog.getDialogPane()
                .setContent(
                        box
                );

        dialog.setResultConverter(
                button -> {

                    if (button == payButton) {

                        String holder =
                                cardHolder.getText()
                                        .trim();

                        String card =
                                cardNumber.getText()
                                        .trim();

                        String upi =
                                upiId.getText()
                                        .trim();

                        if (holder.isEmpty()) {

                            showError(
                                    "Please enter the card holder name."
                            );

                            return null;
                        }

                        if (card.isEmpty()
                                && upi.isEmpty()) {

                            showError(
                                    "Please enter a card number or UPI ID."
                            );

                            return null;
                        }

                        completeSubscription(
                                plan,
                                price
                        );
                    }

                    return button;
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // COMPLETE SUBSCRIPTION
    // =========================================================

    private void completeSubscription(
            String plan,
            String price
    ) {

        currentPlanName =
                plan;

        currentPlanPrice =
                price;

        currentPlanStatus =
                "Active";

        refreshCurrentPlan();

        refreshPlans();

        refreshBillingSection();

        // =====================================================
        // ADMIN NOTIFICATION
        // =====================================================

        sendAdminNotification(
                plan,
                price
        );

        showInfo(
                "Payment Successful",
                "Your " +
                        plan +
                        " subscription has been activated successfully.\n\n" +
                        "A notification has also been sent to the Admin."
        );
    }

    // =========================================================
    // ADMIN NOTIFICATION
    // =========================================================

    private void sendAdminNotification(
            String plan,
            String price
    ) {

        System.out.println(
                "=========================================="
        );

        System.out.println(
                "NEW ADMIN NOTIFICATION"
        );

        System.out.println(
                "Type: BRAND_SUBSCRIPTION_PURCHASE"
        );

        System.out.println(
                "Brand purchased " +
                        plan +
                        " Plan"
        );

        System.out.println(
                "Amount: " +
                        price
        );

        System.out.println(
                "Status: PAYMENT_SUCCESSFUL"
        );

        System.out.println(
                "=========================================="
        );

        /*
         * =====================================================
         * FUTURE FIREBASE / DAO IMPLEMENTATION
         * =====================================================
         *
         * AdminNotificationDAO.save(
         *         "Brand Subscription Purchased",
         *         "A Brand purchased the " +
         *         plan +
         *         " plan for " +
         *         price,
         *         "BRAND_SUBSCRIPTION_PURCHASE"
         * );
         *
         * Firebase Collection:
         *
         * admin_notifications
         *
         * fields:
         * title
         * message
         * type
         * plan
         * price
         * status
         * createdAt
         */
    }

    // =========================================================
    // REFRESH BILLING SECTION
    // =========================================================

    private void refreshBillingSection() {

        if (billingContainer == null) {
            return;
        }

        billingContainer
                .getChildren()
                .clear();

        billingContainer
                .getChildren()
                .add(
                        createBillingSection()
                );
    }

    // =========================================================
    // BILLING SECTION
    // =========================================================

    private VBox createBillingSection() {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(18)
        );

        card.setStyle(
                "-fx-background-color:" +
                        Sidebar.CARD +
                        ";" +
                        "-fx-background-radius:16;" +
                        "-fx-border-color:" +
                        Sidebar.BORDER +
                        ";" +
                        "-fx-border-radius:16;"
        );

        String billingDescription;

        if (currentPlanName.equals("Starter")) {

            billingDescription =
                    "Your billing history and payment details will appear here after you upgrade to a paid plan.";

        } else {

            billingDescription =
                    "Your current subscription and demo payment information.";
        }

        card.getChildren().addAll(

                label(
                        "Billing Information",
                        17,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        billingDescription,
                        11,
                        Sidebar.MUTED,
                        false
                )
        );

        HBox infoRow =
                new HBox(40);

        infoRow.setPadding(
                new Insets(
                        8,
                        0,
                        0,
                        0
                )
        );

        VBox payment =
                infoItem(
                        "Payment Method",
                        currentPlanName.equals("Starter")
                                ? "No payment method added"
                                : "Demo Payment"
                );

        VBox nextBilling =
                infoItem(
                        "Next Billing",
                        currentPlanName.equals("Starter")
                                ? "Not applicable"
                                : "Next month"
                );

        VBox status =
                infoItem(
                        "Subscription Status",
                        currentPlanName +
                                " Plan • " +
                                currentPlanStatus
                );

        HBox.setHgrow(
                payment,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                nextBilling,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                status,
                Priority.ALWAYS
        );

        infoRow.getChildren().addAll(
                payment,
                nextBilling,
                status
        );

        card.getChildren().add(
                infoRow
        );

        return card;
    }

    // =========================================================
    // INFO ITEM
    // =========================================================

    private VBox infoItem(
            String title,
            String value
    ) {

        VBox box =
                new VBox(4);

        box.getChildren().addAll(

                label(
                        title,
                        10,
                        Sidebar.MUTED,
                        false
                ),

                label(
                        value,
                        12,
                        Sidebar.WHITE,
                        true
                )
        );

        return box;
    }

    // =========================================================
    // INFO ALERT
    // =========================================================

    private void showInfo(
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

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    // =========================================================
    // ERROR ALERT
    // =========================================================

    private void showError(
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(
                "Error"
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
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
                        new BrandDashboard()
                                .getBrandDashboardScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Campaigns":

                Login.homeStage.setScene(
                        new BrandProductsCampaignsView()
                                .getBrandProductsCampaignsViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Explore Organizer & Partne":

                Login.homeStage.setScene(
                        new BrandExploreOrganizersPartners()
                                .getBrandExploreScene(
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
                        new BrandChatView()
                                .getBrandChatViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Subscription":

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new BrandProfileView()
                                .getBrandProfileViewScene(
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
                        new BrandNotificationView()
                                .getBrandNotificationViewScene(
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
                        new BrandSupportView()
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
    // LABEL HELPER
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
}