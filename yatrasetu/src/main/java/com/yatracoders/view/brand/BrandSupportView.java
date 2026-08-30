package com.yatracoders.view.brand;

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
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;

/**
 * ============================================================
 * YATRASETU - BRAND SUPPORT VIEW
 * ============================================================
 *
 * Brand-facing support for:
 *
 * 1. Brand Campaigns
 * 2. Campaign Management
 * 3. Campaign Visibility / Discovery
 * 4. Organizer Connections
 * 5. Partner Connections
 * 6. Chat & Communication
 * 7. Collaboration Requests
 * 8. Campaign Orders / Activities
 * 9. Payments / Billing
 * 10. Subscription
 * 11. Notifications
 * 12. Brand Profile
 * 13. Brand Verification
 * 14. Safety / Emergency Assistance
 * 15. General Brand Support
 *
 * JavaFX + Inline Styling Only
 * ============================================================
 */
public class BrandSupportView {

    private Scene scene;

    private VBox ticketContainer;

    private Label selectedCategoryLabel;

    private TextArea issueDescription;

    private File attachedFile;

    // =========================================================
    // COLORS
    // =========================================================

    private static final String BG = Sidebar.BG;
    private static final String CARD = Sidebar.CARD;
    private static final String BORDER = Sidebar.BORDER;
    private static final String WHITE = Sidebar.WHITE;
    private static final String TEXT = Sidebar.TEXT;
    private static final String MUTED = Sidebar.MUTED;

    private static final String GREEN = "#39E86A";
    private static final String ORANGE = "#FF841D";
    private static final String RED = "#FF4D4D";
    private static final String YELLOW = "#FFD166";

    // =========================================================
    // MAIN SCENE
    // =========================================================

    public Scene getSupportViewScene(
            Runnable callback
    ) {

        Sidebar.SceneHolder holder =
                new Sidebar.SceneHolder();

        holder.setNavigator(
                key -> navigate(
                        key,
                        callback
                )
        );

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                        BG +
                        ";"
        );

        // =====================================================
        // SIDEBAR
        // =====================================================

        Sidebar sidebar =
                new Sidebar();

        root.setLeft(
                sidebar.createSidebar(
                        holder,
                        "Brand",
                        "Support"
                )
        );

        // =====================================================
        // TOP BAR
        // =====================================================

        TopBar topBar =
                new TopBar();

        root.setTop(
                topBar.createTopBar(
                        holder,
                        "Support",
                        "Get help with your YatraSetu brand campaigns and collaborations"
                )
        );

        // =====================================================
        // MAIN CONTENT
        // =====================================================

        VBox content =
                new VBox(18);

        content.setPadding(
                new Insets(28)
        );

        content.setStyle(
                "-fx-background-color:" +
                        BG +
                        ";"
        );

        // =====================================================
        // HERO
        // =====================================================

        VBox hero =
                createCard();

        Label heroTitle =
                label(
                        "How can we help you, Brand?",
                        24,
                        WHITE,
                        true
                );

        Label heroText =
                label(
                        "Get help with your campaigns, organizers, partners, collaborations, chats, campaign activities, payments, billing, subscription, verification and your brand account.",
                        13,
                        TEXT,
                        false
                );

        HBox heroActions =
                new HBox(10);

        Button urgent =
                primaryButton(
                        "Emergency / Safety Help"
                );

        urgent.setStyle(
                "-fx-background-color:" +
                        RED +
                        ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:10;" +
                        "-fx-padding:10 15;" +
                        "-fx-cursor:hand;"
        );

        urgent.setOnAction(
                e -> showEmergencyHelp()
        );

        Button contact =
                outlineButton(
                        "Contact Support"
                );

        contact.setOnAction(
                e -> showContactSupport()
        );

        heroActions.getChildren().addAll(
                urgent,
                contact
        );

        hero.getChildren().addAll(
                heroTitle,
                heroText,
                heroActions
        );

        // =====================================================
        // SUPPORT SERVICES TITLE
        // =====================================================

        Label serviceTitle =
                label(
                        "Brand Support Services",
                        18,
                        WHITE,
                        true
                );

        // =====================================================
        // SUPPORT SERVICES GRID
        // =====================================================

        GridPane services =
                new GridPane();

        services.setHgap(14);
        services.setVgap(14);

        // -----------------------------------------------------
        // ROW 1
        // -----------------------------------------------------

        addService(
                services,
                0,
                0,
                "Campaign Management",
                "Help with creating, editing, updating, activating, pausing or managing your brand campaigns.",
                "CAMPAIGN_MANAGEMENT"
        );

        addService(
                services,
                1,
                0,
                "Campaign Visibility",
                "Issues with your campaigns appearing in Explore or reaching organizers, travelers and partners.",
                "CAMPAIGN_VISIBILITY"
        );

        addService(
                services,
                2,
                0,
                "Organizer Connections",
                "Help with connecting, communicating or collaborating with travel organizers.",
                "ORGANIZER_CONNECTION"
        );

        // -----------------------------------------------------
        // ROW 2
        // -----------------------------------------------------

        addService(
                services,
                0,
                1,
                "Partner Connections",
                "Help with connecting and communicating with travel partners and service providers.",
                "PARTNER_CONNECTION"
        );

        addService(
                services,
                1,
                1,
                "Chat & Communication",
                "Problems with conversations, messages, organizer chats, partner chats or collaboration communication.",
                "COMMUNICATION"
        );

        addService(
                services,
                2,
                1,
                "Collaboration Requests",
                "Help with incoming collaboration requests, sponsorship opportunities, approvals and request status.",
                "COLLABORATION_REQUEST"
        );

        // -----------------------------------------------------
        // ROW 3
        // -----------------------------------------------------

        addService(
                services,
                0,
                2,
                "Campaign Activities",
                "Issues related to campaign participation, campaign activities, confirmations, reports or activity status.",
                "CAMPAIGN_ACTIVITY"
        );

        addService(
                services,
                1,
                2,
                "Payments & Billing",
                "Payment failures, campaign billing, transactions, invoices, settlements and payment-related issues.",
                "PAYMENT"
        );

        addService(
                services,
                2,
                2,
                "Subscription",
                "Help with your brand subscription plan, billing, renewal, upgrade or subscription status.",
                "SUBSCRIPTION"
        );

        // -----------------------------------------------------
        // ROW 4
        // -----------------------------------------------------

        addService(
                services,
                0,
                3,
                "Notifications",
                "Missing or delayed notifications related to campaigns, collaborations, chats, payments or subscriptions.",
                "NOTIFICATION"
        );

        addService(
                services,
                1,
                3,
                "Brand Profile",
                "Help with brand profile details, company information, contact information and account settings.",
                "PROFILE"
        );

        addService(
                services,
                2,
                3,
                "Brand Verification",
                "Issues related to verification documents, approval status, company verification or brand verification.",
                "VERIFICATION"
        );

        // -----------------------------------------------------
        // ROW 5
        // -----------------------------------------------------

        addService(
                services,
                0,
                4,
                "Safety & Emergency",
                "Support for urgent safety concerns connected to your campaign, event, collaboration or business activity.",
                "SAFETY"
        );

        addService(
                services,
                1,
                4,
                "Explore & Discovery",
                "Problems browsing organizers and partners, discovering opportunities or accessing collaboration profiles.",
                "EXPLORE"
        );

        addService(
                services,
                2,
                4,
                "Other Brand Issue",
                "Any other problem related to your YatraSetu brand account, campaigns or collaborations.",
                "GENERAL"
        );

        // =====================================================
        // CREATE SUPPORT REQUEST
        // =====================================================

        VBox requestCard =
                createCard();

        Label requestTitle =
                label(
                        "Create Support Request",
                        18,
                        WHITE,
                        true
                );

        Label categoryText =
                label(
                        "Selected service",
                        11,
                        MUTED,
                        true
                );

        selectedCategoryLabel =
                label(
                        "General Brand Support",
                        13,
                        GREEN,
                        true
                );

        HBox selectedBox =
                new HBox(
                        10,
                        categoryText,
                        selectedCategoryLabel
                );

        selectedBox.setAlignment(
                Pos.CENTER_LEFT
        );

        issueDescription =
                new TextArea();

        issueDescription.setPromptText(
                "Describe your brand issue in detail..."
        );

        issueDescription.setPrefRowCount(
                4
        );

        issueDescription.setWrapText(
                true
        );

        styleTextArea(
                issueDescription
        );

        HBox requestActions =
                new HBox(10);

        Button attach =
                outlineButton(
                        "Attach Details"
                );

        attach.setOnAction(
                e -> showAttachmentInfo()
        );

        Button submit =
                primaryButton(
                        "Submit Support Request"
                );

        submit.setOnAction(
                e -> submitSupportRequest()
        );

        requestActions.getChildren().addAll(
                attach,
                submit
        );

        requestCard.getChildren().addAll(
                requestTitle,
                selectedBox,
                issueDescription,
                requestActions
        );

        // =====================================================
        // MY SUPPORT REQUESTS
        // =====================================================

        VBox requestsCard =
                createCard();

        Label requestsTitle =
                label(
                        "My Support Requests",
                        18,
                        WHITE,
                        true
                );

        ticketContainer =
                new VBox(8);

        createSampleRequests();

        requestsCard.getChildren().addAll(
                requestsTitle,
                ticketContainer
        );

        // =====================================================
        // ADD ALL CONTENT
        // =====================================================

        content.getChildren().addAll(
                hero,
                serviceTitle,
                services,
                requestCard,
                requestsCard
        );

        // =====================================================
        // SCROLL PANE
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

        root.setCenter(
                scroll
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
    // SERVICE CARD
    // =========================================================

    private void addService(
            GridPane grid,
            int column,
            int row,
            String title,
            String description,
            String category
    ) {

        VBox card =
                new VBox(8);

        card.setPrefWidth(
                350
        );

        card.setPadding(
                new Insets(18)
        );

        card.setStyle(
                "-fx-background-color:" +
                        CARD +
                        ";" +
                        "-fx-background-radius:14;" +
                        "-fx-border-color:" +
                        BORDER +
                        ";" +
                        "-fx-border-radius:14;" +
                        "-fx-cursor:hand;"
        );

        Label titleLabel =
                label(
                        title,
                        14,
                        WHITE,
                        true
                );

        Label descriptionLabel =
                label(
                        description,
                        11,
                        MUTED,
                        false
                );

        descriptionLabel.setWrapText(
                true
        );

        Button help =
                new Button(
                        "Get Help →"
                );

        help.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-text-fill:" +
                        ORANGE +
                        ";" +
                        "-fx-font-size:11px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-padding:5 0;" +
                        "-fx-cursor:hand;"
        );

        help.setOnAction(
                e -> selectService(
                        title,
                        category
                )
        );

        card.getChildren().addAll(
                titleLabel,
                descriptionLabel,
                help
        );

        grid.add(
                card,
                column,
                row
        );
    }

    // =========================================================
    // SELECT SERVICE
    // =========================================================

    private void selectService(
            String title,
            String category
    ) {

        selectedCategoryLabel.setText(
                title
        );

        issueDescription.setText(
                getCategoryTemplate(
                        category
                )
        );

        issueDescription.requestFocus();

        issueDescription.positionCaret(
                issueDescription
                        .getText()
                        .length()
        );
    }

    // =========================================================
    // CATEGORY TEMPLATE
    // =========================================================

    private String getCategoryTemplate(
            String category
    ) {

        switch (category) {

            case "CAMPAIGN_MANAGEMENT":

                return
                        "Campaign Name:\n" +
                                "Campaign ID if available:\n" +
                                "Campaign Type:\n\n" +
                                "Describe the campaign management issue:";

            case "CAMPAIGN_VISIBILITY":

                return
                        "Campaign Name:\n" +
                                "Campaign ID if available:\n" +
                                "Where should the campaign appear?\n\n" +
                                "Describe the campaign visibility or discovery issue:";

            case "ORGANIZER_CONNECTION":

                return
                        "Organizer Name:\n" +
                                "Related Campaign:\n" +
                                "Connection / Collaboration ID if available:\n\n" +
                                "Describe the organizer connection issue:";

            case "PARTNER_CONNECTION":

                return
                        "Partner Name:\n" +
                                "Related Campaign / Requirement:\n" +
                                "Connection ID if available:\n\n" +
                                "Describe the partner connection issue:";

            case "COMMUNICATION":

                return
                        "Organizer / Partner Name:\n" +
                                "Related Campaign:\n" +
                                "Conversation ID if available:\n\n" +
                                "Describe the chat or communication issue:";

            case "COLLABORATION_REQUEST":

                return
                        "Collaboration Request ID:\n" +
                                "Campaign Name:\n" +
                                "Organizer / Partner Name:\n\n" +
                                "Describe the collaboration request issue:";

            case "CAMPAIGN_ACTIVITY":

                return
                        "Campaign / Activity ID:\n" +
                                "Campaign Name:\n" +
                                "Related Organizer / Partner:\n\n" +
                                "Describe the campaign activity issue:";

            case "PAYMENT":

                return
                        "Campaign / Billing ID:\n" +
                                "Transaction ID:\n" +
                                "Expected Amount:\n" +
                                "Invoice / Settlement Details:\n\n" +
                                "Describe the payment or billing issue:";

            case "SUBSCRIPTION":

                return
                        "Current Brand Plan:\n" +
                                "Billing / Transaction ID if available:\n\n" +
                                "Describe the subscription or billing issue:";

            case "NOTIFICATION":

                return
                        "Notification Type:\n" +
                                "Related Campaign / Collaboration / Payment:\n\n" +
                                "Describe the missing or incorrect notification:";

            case "PROFILE":

                return
                        "Brand Profile Section:\n" +
                                "Brand / Company Name:\n\n" +
                                "Describe the profile or account issue:";

            case "VERIFICATION":

                return
                        "Brand / Company ID if available:\n" +
                                "Verification Document Type:\n\n" +
                                "Describe the verification issue:";

            case "SAFETY":

                return
                        "Related Campaign / Activity:\n" +
                                "Current Location:\n" +
                                "Organizer / Partner Details:\n\n" +
                                "Describe the safety concern:";

            case "EXPLORE":

                return
                        "Search / Organizer / Partner Name:\n" +
                                "Problem Area:\n\n" +
                                "Describe the Explore or Discovery issue:";

            default:

                return
                        "Brand Account / Campaign ID if available:\n\n" +
                                "Describe your YatraSetu brand issue:";
        }
    }

    // =========================================================
    // SUBMIT SUPPORT REQUEST
    // =========================================================

    private void submitSupportRequest() {

        String description =
                issueDescription
                        .getText()
                        .trim();

        if (description.isEmpty()) {

            showAlert(
                    "Support Request",
                    "Please describe your issue before submitting."
            );

            return;
        }

        String ticketId =
                "YS-BRAND-" +
                        System.currentTimeMillis();

        String attachmentInfo =
                attachedFile == null
                        ? "No attachment"
                        : "Attachment: " +
                        attachedFile.getName();

        HBox ticket =
                createTicket(
                        ticketId,
                        selectedCategoryLabel.getText(),
                        "Submitted • Awaiting Support"
                );

        ticketContainer
                .getChildren()
                .add(
                        0,
                        ticket
                );

        issueDescription.clear();

        attachedFile = null;

        selectedCategoryLabel.setText(
                "General Brand Support"
        );

        showAlert(
                "Support Request Submitted",
                "Your brand support request " +
                        ticketId +
                        " has been created.\n\n" +
                        attachmentInfo +
                        "\n\n" +
                        "YatraSetu brand support will review your request."
        );
    }

    // =========================================================
    // SAMPLE REQUESTS
    // =========================================================

    private void createSampleRequests() {

        ticketContainer
                .getChildren()
                .addAll(

                        createTicket(
                                "YS-BRAND-10241",
                                "Campaign Management",
                                "Resolved"
                        ),

                        createTicket(
                                "YS-BRAND-10256",
                                "Payments & Billing",
                                "In Review"
                        ),

                        createTicket(
                                "YS-BRAND-10271",
                                "Organizer Connections",
                                "Awaiting Brand"
                        )
                );
    }

    // =========================================================
    // TICKET
    // =========================================================

    private HBox createTicket(
            String id,
            String category,
            String status
    ) {

        HBox row =
                new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(12)
        );

        row.setStyle(
                "-fx-background-color:" +
                        BG +
                        ";" +
                        "-fx-background-radius:10;" +
                        "-fx-border-color:" +
                        BORDER +
                        ";" +
                        "-fx-border-radius:10;"
        );

        VBox details =
                new VBox(3);

        Label idLabel =
                label(
                        id,
                        12,
                        WHITE,
                        true
                );

        Label categoryLabel =
                label(
                        category,
                        11,
                        MUTED,
                        false
                );

        details.getChildren().addAll(
                idLabel,
                categoryLabel
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                label(
                        status,
                        10,
                        getStatusColor(status),
                        true
                );

        Button view =
                new Button(
                        "View"
                );

        styleSmallOutline(
                view
        );

        view.setOnAction(
                e -> showTicket(
                        id,
                        category,
                        status
                )
        );

        row.getChildren().addAll(
                details,
                spacer,
                statusLabel,
                view
        );

        return row;
    }

    // =========================================================
    // STATUS COLOR
    // =========================================================

    private String getStatusColor(
            String status
    ) {

        if ("Resolved".equals(status)) {
            return GREEN;
        }

        if ("In Review".equals(status)) {
            return ORANGE;
        }

        if ("Awaiting Brand".equals(status)) {
            return YELLOW;
        }

        if ("Submitted • Awaiting Support".equals(status)) {
            return ORANGE;
        }

        return MUTED;
    }

    // =========================================================
    // VIEW TICKET
    // =========================================================

    private void showTicket(
            String id,
            String category,
            String status
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Brand Support Request"
        );

        alert.setHeaderText(
                id
        );

        alert.setContentText(
                "Service: " +
                        category +
                        "\n\n" +
                        "Status: " +
                        status +
                        "\n\n" +
                        "YatraSetu brand support will keep this request updated."
        );

        alert.showAndWait();
    }

    // =========================================================
    // EMERGENCY HELP
    // =========================================================

    private void showEmergencyHelp() {

        Alert alert =
                new Alert(
                        Alert.AlertType.WARNING
                );

        alert.setTitle(
                "YatraSetu Brand Safety Support"
        );

        alert.setHeaderText(
                "Brand Safety Assistance"
        );

        alert.setContentText(
                "If you or someone involved with your campaign is currently in immediate danger, contact local emergency services first.\n\n" +

                        "For YatraSetu brand-side safety assistance, provide:\n\n" +

                        "• Related campaign or activity\n" +
                        "• Current location\n" +
                        "• Organizer / partner details\n" +
                        "• Brand details\n" +
                        "• Nature of the incident\n\n" +

                        "YatraSetu support can assist with the platform and brand-campaign side of the issue."
        );

        alert.showAndWait();
    }

    // =========================================================
    // CONTACT SUPPORT
    // =========================================================

    private void showContactSupport() {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Contact YatraSetu Brand Support"
        );

        alert.setHeaderText(
                "YatraSetu Brand Support"
        );

        alert.setContentText(
                "Choose a brand support category and create a support request.\n\n" +

                        "Your request will receive a unique YatraSetu Brand Support ID."
        );

        alert.showAndWait();
    }

    // =========================================================
    // ATTACHMENT
    // =========================================================

    private void showAttachmentInfo() {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Attach Supporting Image / File"
        );

        chooser.getExtensionFilters().addAll(

                new FileChooser.ExtensionFilter(
                        "Images",
                        "*.png",
                        "*.jpg",
                        "*.jpeg",
                        "*.webp"
                ),

                new FileChooser.ExtensionFilter(
                        "PDF Documents",
                        "*.pdf"
                ),

                new FileChooser.ExtensionFilter(
                        "All Supported Files",
                        "*.png",
                        "*.jpg",
                        "*.jpeg",
                        "*.webp",
                        "*.pdf"
                )
        );

        File file =
                chooser.showOpenDialog(
                        Login.homeStage
                );

        if (file == null) {
            return;
        }

        attachedFile = file;

        String existingText =
                issueDescription
                        .getText()
                        .trim();

        String attachmentText =
                "\n\nAttached File:\n" +
                        file.getName();

        if (!existingText.isEmpty()) {

            issueDescription.setText(
                    existingText +
                            attachmentText
            );

        } else {

            issueDescription.setText(
                    attachmentText
            );
        }

        issueDescription.positionCaret(
                issueDescription
                        .getText()
                        .length()
        );
    }

    // =========================================================
    // ALERT
    // =========================================================

    private void showAlert(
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
    // CARD
    // =========================================================

    private VBox createCard() {

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(20)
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
                42
        );

        button.setStyle(
                "-fx-background-color:" +
                        ORANGE +
                        ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:10;" +
                        "-fx-padding:9 15;" +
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
                42
        );

        button.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-text-fill:" +
                        GREEN +
                        ";" +
                        "-fx-border-color:" +
                        GREEN +
                        ";" +
                        "-fx-border-radius:10;" +
                        "-fx-background-radius:10;" +
                        "-fx-padding:9 15;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // SMALL OUTLINE BUTTON
    // =========================================================

    private void styleSmallOutline(
            Button button
    ) {

        button.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-text-fill:" +
                        GREEN +
                        ";" +
                        "-fx-border-color:" +
                        BORDER +
                        ";" +
                        "-fx-border-radius:8;" +
                        "-fx-background-radius:8;" +
                        "-fx-padding:5 10;" +
                        "-fx-font-size:10px;" +
                        "-fx-cursor:hand;"
        );
    }

    // =========================================================
    // TEXT AREA STYLE
    // =========================================================

    private void styleTextArea(
            TextArea area
    ) {

        area.setStyle(
                "-fx-control-inner-background:" +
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
                        "-fx-border-radius:10;" +
                        "-fx-background-radius:10;" +
                        "-fx-padding:10;"
        );
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(
            String key,
            Runnable callback
    ) {

        if (Login.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard":

                Login.homeStage.setScene(
                        new BrandDashboard()
                                .getBrandDashboardScene(
                                        callback
                                )
                );

                break;

            case "Campaigns":

                Login.homeStage.setScene(
                        new BrandProductsCampaignsView()
                                .getBrandProductsCampaignsViewScene(
                                        callback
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
                                        callback
                                )
                );

                break;

            case "Subscription":

                Login.homeStage.setScene(
                        new BrandSubscriptionView()
                                .getBrandSubscriptionViewScene(
                                        callback
                                )
                );

                break;

            case "Profile":

                Login.homeStage.setScene(
                        new BrandProfileView()
                                .getBrandProfileViewScene(
                                        callback
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new BrandNotificationView()
                                .getBrandNotificationViewScene(
                                        callback
                                )
                );

                break;

            case "Support":

                Login.homeStage.setScene(
                        getSupportViewScene(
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
            Runnable callback
    ) {

        if (callback != null) {
            callback.run();
        }
    }
}