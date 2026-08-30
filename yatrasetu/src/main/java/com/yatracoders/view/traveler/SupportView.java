package com.yatracoders.view.traveler;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import java.io.File;

/**
 * YatraSetu Traveler Support
 *
 * Covers traveler-facing support for:
 *
 * 1. Trip / Trek Booking
 * 2. Custom Trip
 * 3. Organizer Communication
 * 4. Payments
 * 5. Booking Cancellation / Refund
 * 6. Marketplace Orders
 * 7. Delivery / Product Issues
 * 8. Chat / Community
 * 9. Map / Navigation
 * 10. AI Assistant
 * 11. Notifications
 * 12. Account / Profile
 * 13. Safety / Emergency
 * 14. General YatraSetu Support
 *
 * UI is JavaFX + inline styling only.
 */
public class SupportView {

    private Scene scene;

    private VBox ticketContainer;

    private Label selectedCategoryLabel;

    private TextArea issueDescription;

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

    // =========================================================
    // MAIN SCENE
    // =========================================================

    public Scene getSupportViewScene(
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
                        sceneHolder,
                        "Traveler",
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
                        sceneHolder,
                        "Support",
                        "Get help with YatraSetu services"
                )
        );

        // =====================================================
        // CONTENT
        // =====================================================

        VBox content =
                new VBox(18);

        content.setPadding(
                new Insets(28)
        );

        // =====================================================
        // HERO
        // =====================================================

        VBox hero =
                createCard();

        Label heroTitle =
                label(
                        "How can we help you?",
                        24,
                        WHITE,
                        true
                );

        Label heroText =
                label(
                        "Get help with trips, bookings, custom trips, payments, marketplace orders, communication, safety and your YatraSetu account.",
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
        // SERVICES
        // =====================================================

        Label serviceTitle =
                label(
                        "Traveler Support Services",
                        18,
                        WHITE,
                        true
                );

        GridPane services =
                new GridPane();

        services.setHgap(14);
        services.setVgap(14);

        addService(
                services,
                0,
                0,
                "Trip & Trek Booking",
                "Booking confirmation, itinerary, trip details and booking issues.",
                "BOOKING"
        );

        addService(
                services,
                1,
                0,
                "Custom Trip",
                "Help with custom trip requests, organizer responses and package confirmation.",
                "CUSTOM_TRIP"
        );

        addService(
                services,
                2,
                0,
                "Payments & Refunds",
                "Payment failure, transaction issues, refund and cancellation assistance.",
                "PAYMENT"
        );

        addService(
                services,
                0,
                1,
                "Organizer Support",
                "Problems communicating with a travel organizer or receiving trip information.",
                "ORGANIZER"
        );

        addService(
                services,
                1,
                1,
                "Marketplace",
                "Product ordering, order status, delivery and product-related issues.",
                "MARKETPLACE"
        );

        addService(
                services,
                2,
                1,
                "Chat & Community",
                "Traveler-organizer chat, trip groups and community communication issues.",
                "CHAT"
        );

        addService(
                services,
                0,
                2,
                "Map & Navigation",
                "Help with maps, destinations, route information and location-related features.",
                "MAP"
        );

        addService(
                services,
                1,
                2,
                "AI Assistant",
                "Issues with YatraSetu AI Assistant or travel assistance.",
                "AI"
        );

        addService(
                services,
                2,
                2,
                "Notifications",
                "Missing, incorrect or delayed booking, payment or chat notifications.",
                "NOTIFICATION"
        );

        addService(
                services,
                0,
                3,
                "Profile & Account",
                "Profile information, profile photo and traveler account-related issues.",
                "PROFILE"
        );

        addService(
                services,
                1,
                3,
                "Safety Support",
                "Travel safety concerns and urgent assistance during a trip.",
                "SAFETY"
        );

        addService(
                services,
                2,
                3,
                "Other YatraSetu Issue",
                "Any other problem related to YatraSetu traveler services.",
                "GENERAL"
        );

        // =====================================================
        // SUPPORT REQUEST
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
                        "Select service",
                        11,
                        MUTED,
                        true
                );

        selectedCategoryLabel =
                label(
                        "General YatraSetu Support",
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
                "Describe your issue in detail..."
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
        // MY REQUESTS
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
        // ADD CONTENT
        // =====================================================

        content.getChildren().addAll(
                hero,
                serviceTitle,
                services,
                requestCard,
                requestsCard
        );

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
    }

    // =========================================================
    // CATEGORY TEMPLATE
    // =========================================================

    private String getCategoryTemplate(
            String category
    ) {

        switch (category) {

            case "BOOKING":
                return "Booking ID:\n\nDescribe your booking issue:";

            case "CUSTOM_TRIP":
                return "Custom Trip Request ID:\n\nDescribe your custom trip requirement or issue:";

            case "PAYMENT":
                return "Booking / Order ID:\nTransaction ID if available:\n\nDescribe the payment or refund issue:";

            case "ORGANIZER":
                return "Organizer / Trip Name:\n\nDescribe the issue with the organizer:";

            case "MARKETPLACE":
                return "Order ID:\nProduct Name:\n\nDescribe the marketplace issue:";

            case "CHAT":
                return "Conversation / Trip Group:\n\nDescribe the chat or communication issue:";

            case "MAP":
                return "Destination / Location:\n\nDescribe the map or navigation issue:";

            case "AI":
                return "AI Assistant conversation:\n\nDescribe the problem:";

            case "NOTIFICATION":
                return "Notification type:\n\nDescribe the missing or incorrect notification:";

            case "PROFILE":
                return "Profile section:\n\nDescribe the account/profile issue:";

            case "SAFETY":
                return "Trip / Location:\n\nDescribe the safety concern:";

            default:
                return "Describe your YatraSetu issue:";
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
            "YS-" +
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

    showAlert(
            "Support Request Submitted",
            "Your support request " +
                    ticketId +
                    " has been created.\n\n" +
                    attachmentInfo +
                    "\n\n" +
                    "YatraSetu support will review your request."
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
                                "YS-10241",
                                "Trip & Trek Booking",
                                "Resolved"
                        ),

                        createTicket(
                                "YS-10256",
                                "Payment & Refund",
                                "In Review"
                        ),

                        createTicket(
                                "YS-10271",
                                "Organizer Support",
                                "Awaiting Organizer"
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
                        getStatusColor(
                                status
                        ),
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

        if ("Awaiting Organizer".equals(status)) {
            return "#FFD166";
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
                "Support Request"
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
                        "Support team will keep this request updated."
        );

        alert.showAndWait();
    }

    // =========================================================
    // EMERGENCY
    // =========================================================

    private void showEmergencyHelp() {

        Alert alert =
                new Alert(
                        Alert.AlertType.WARNING
                );

        alert.setTitle(
                "YatraSetu Safety Support"
        );

        alert.setHeaderText(
                "Travel Safety Assistance"
        );

        alert.setContentText(
                "If you are currently in danger, contact local emergency services first.\n\n" +
                        "For YatraSetu trip-related safety assistance, provide:\n\n" +
                        "• Current trip\n" +
                        "• Current location\n" +
                        "• Organizer name\n" +
                        "• Nature of the problem\n\n" +
                        "YatraSetu support can then assist with the platform/trip side of the issue."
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
                "Contact YatraSetu Support"
        );

        alert.setHeaderText(
                "YatraSetu Traveler Support"
        );

        alert.setContentText(
                "Choose a support category and create a support request.\n\n" +
                        "Your request will receive a unique YatraSetu Support ID."
        );

        alert.showAndWait();
    }

    // =========================================================
    // ATTACHMENT INFO
    // =========================================================

    // =========================================================
// ATTACH IMAGE / FILE
// =========================================================

private File attachedFile;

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

    // Show selected attachment inside description
    String existingText =
            issueDescription
                    .getText()
                    .trim();

    String attachmentText =
            "\n\n📎 Attached File:\n" +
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
            issueDescription.getText().length()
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
    // SMALL OUTLINE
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
                        getSupportViewScene(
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
                        new TravelerNotificationView()
                                .getTravelerNotificationViewScene(
                                        callback
                                )
                );

                break;

            case "Logout":

                 Login.logout();

                break;

            /*
             * Settings intentionally removed
             * as requested.
             */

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