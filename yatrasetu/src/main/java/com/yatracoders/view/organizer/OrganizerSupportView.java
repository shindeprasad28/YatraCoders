package com.yatracoders.view.organizer;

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
 * YatraSetu Organizer Support
 *
 * Organizer-facing support for:
 *
 * 1. Trip / Trek Management
 * 2. Custom Trip Requests
 * 3. Traveler Communication
 * 4. Bookings
 * 5. Payments / Payouts
 * 6. Cancellation / Refund
 * 7. Marketplace / Partner
 * 8. Community / Groups
 * 9. Trip Map / Navigation
 * 10. Notifications
 * 11. Organizer Profile
 * 12. Verification
 * 13. Safety / Emergency
 * 14. General Organizer Support
 *
 * JavaFX + inline styling only.
 */
public class OrganizerSupportView{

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
                        "Organizer",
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
                        "Get help with your YatraSetu organizer services"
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
                        "How can we help you, Organizer?",
                        24,
                        WHITE,
                        true
                );

        Label heroText =
                label(
                        "Get help with trip management, traveler bookings, custom trip requests, payments, payouts, communication, verification, safety and your organizer account.",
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
                        "Organizer Support Services",
                        18,
                        WHITE,
                        true
                );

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
                "Trip & Trek Management",
                "Help with creating, editing, publishing, scheduling and managing your trips or treks.",
                "TRIP_MANAGEMENT"
        );

        addService(
                services,
                1,
                0,
                "Custom Trip Requests",
                "Help with traveler custom trip requests, requirements, quotations and package confirmation.",
                "CUSTOM_TRIP"
        );

        addService(
                services,
                2,
                0,
                "Traveler Bookings",
                "Booking confirmations, traveler details, seat availability and booking-related issues.",
                "BOOKINGS"
        );

        // -----------------------------------------------------
        // ROW 2
        // -----------------------------------------------------

        addService(
                services,
                0,
                1,
                "Payments & Payouts",
                "Payment failures, organizer payouts, transaction issues and payment settlement assistance.",
                "PAYMENT"
        );

        addService(
                services,
                1,
                1,
                "Cancellation & Refunds",
                "Help with traveler cancellations, refund requests, cancellation policies and refund processing.",
                "REFUND"
        );

        addService(
                services,
                2,
                1,
                "Traveler Communication",
                "Problems communicating with travelers, trip conversations and organizer-traveler chat.",
                "COMMUNICATION"
        );

        // -----------------------------------------------------
        // ROW 3
        // -----------------------------------------------------

        addService(
                services,
                0,
                2,
                "Community & Groups",
                "Help with organizer communities, trip groups, private groups and traveler interactions.",
                "COMMUNITY"
        );

        addService(
                services,
                1,
                2,
                "Map & Navigation",
                "Issues with trip routes, destinations, maps, locations and navigation information.",
                "MAP"
        );

        addService(
                services,
                2,
                2,
                "Notifications",
                "Missing or delayed booking, payment, traveler, custom trip or system notifications.",
                "NOTIFICATION"
        );

        // -----------------------------------------------------
        // ROW 4
        // -----------------------------------------------------

        addService(
                services,
                0,
                3,
                "Organizer Profile",
                "Help with organizer profile information, profile photo, contact details and account settings.",
                "PROFILE"
        );

        addService(
                services,
                1,
                3,
                "Organizer Verification",
                "Issues related to organizer verification, documents, approval and verification status.",
                "VERIFICATION"
        );

        addService(
                services,
                2,
                3,
                "Safety & Trip Assistance",
                "Support for traveler safety concerns, trip incidents and organizer-side safety issues.",
                "SAFETY"
        );

        // -----------------------------------------------------
        // ROW 5
        // -----------------------------------------------------

        addService(
                services,
                0,
                4,
                "Marketplace & Partners",
                "Issues related to marketplace products, partner services and organizer-side orders.",
                "MARKETPLACE"
        );

        addService(
                services,
                1,
                4,
                "Organizer Earnings",
                "Help with earnings, payout history, settlement information and organizer financial records.",
                "EARNINGS"
        );

        addService(
                services,
                2,
                4,
                "Other Organizer Issue",
                "Any other problem related to YatraSetu organizer services.",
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
                        "Selected service",
                        11,
                        MUTED,
                        true
                );

        selectedCategoryLabel =
                label(
                        "General Organizer Support",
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
                "Describe your organizer issue in detail..."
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

            case "TRIP_MANAGEMENT":

                return
                        "Trip / Trek Name:\n" +
                        "Trip ID:\n\n" +
                        "Describe the trip management issue:";

            case "CUSTOM_TRIP":

                return
                        "Custom Trip Request ID:\n" +
                        "Traveler Name:\n\n" +
                        "Describe the custom trip request issue:";

            case "BOOKINGS":

                return
                        "Booking ID:\n" +
                        "Trip / Trek Name:\n" +
                        "Traveler Name:\n\n" +
                        "Describe the booking issue:";

            case "PAYMENT":

                return
                        "Booking / Trip ID:\n" +
                        "Transaction ID:\n" +
                        "Expected Payout:\n\n" +
                        "Describe the payment or payout issue:";

            case "REFUND":

                return
                        "Booking ID:\n" +
                        "Traveler Name:\n" +
                        "Cancellation Date:\n\n" +
                        "Describe the cancellation or refund issue:";

            case "COMMUNICATION":

                return
                        "Traveler Name:\n" +
                        "Trip / Trek Name:\n" +
                        "Conversation ID if available:\n\n" +
                        "Describe the communication issue:";

            case "COMMUNITY":

                return
                        "Community / Group Name:\n" +
                        "Trip / Trek Name:\n\n" +
                        "Describe the community or group issue:";

            case "MAP":

                return
                        "Trip / Trek Name:\n" +
                        "Destination / Route:\n\n" +
                        "Describe the map or navigation issue:";

            case "NOTIFICATION":

                return
                        "Notification Type:\n" +
                        "Related Trip / Booking:\n\n" +
                        "Describe the missing or incorrect notification:";

            case "PROFILE":

                return
                        "Organizer Profile Section:\n\n" +
                        "Describe the profile or account issue:";

            case "VERIFICATION":

                return
                        "Organizer ID:\n" +
                        "Verification Document Type:\n\n" +
                        "Describe the verification issue:";

            case "SAFETY":

                return
                        "Trip / Trek Name:\n" +
                        "Current Location:\n" +
                        "Traveler / Group Details:\n\n" +
                        "Describe the safety concern:";

            case "MARKETPLACE":

                return
                        "Order ID:\n" +
                        "Product / Partner Name:\n\n" +
                        "Describe the marketplace or partner issue:";

            case "EARNINGS":

                return
                        "Organizer ID:\n" +
                        "Payout Period:\n" +
                        "Transaction / Payout ID:\n\n" +
                        "Describe the earnings or settlement issue:";

            default:

                return
                        "Organizer Account / Trip ID if available:\n\n" +
                        "Describe your YatraSetu organizer issue:";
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
                "YS-ORG-" +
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
                "Your organizer support request " +
                        ticketId +
                        " has been created.\n\n" +
                        attachmentInfo +
                        "\n\n" +
                        "YatraSetu organizer support will review your request."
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
                                "YS-ORG-10241",
                                "Trip & Trek Management",
                                "Resolved"
                        ),

                        createTicket(
                                "YS-ORG-10256",
                                "Payments & Payouts",
                                "In Review"
                        ),

                        createTicket(
                                "YS-ORG-10271",
                                "Custom Trip Requests",
                                "Awaiting Traveler"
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

        if ("Awaiting Traveler".equals(status)) {
            return "#FFD166";
        }

        if ("Awaiting Support".equals(status)) {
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
                "Organizer Support Request"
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
                        "YatraSetu organizer support will keep this request updated."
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
                "YatraSetu Organizer Safety Support"
        );

        alert.setHeaderText(
                "Trip Safety Assistance"
        );

        alert.setContentText(
                "If you or your travelers are currently in danger, contact local emergency services first.\n\n" +

                "For YatraSetu organizer-side safety assistance, provide:\n\n" +

                "• Current trip / trek\n" +
                "• Current location\n" +
                "• Traveler / group details\n" +
                "• Organizer details\n" +
                "• Nature of the incident\n\n" +

                "YatraSetu support can assist with the platform and trip-management side of the issue."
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
                "Contact YatraSetu Organizer Support"
        );

        alert.setHeaderText(
                "YatraSetu Organizer Support"
        );

        alert.setContentText(
                "Choose an organizer support category and create a support request.\n\n" +

                "Your request will receive a unique YatraSetu Organizer Support ID."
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
                        new OrganizerDashboard(key)
                                .getOrganizerDashboardScene(
                                        callback
                                )
                );

                break;

            case "Trips":

                /*
                 * Replace OrganizerTripsView with your
                 * actual Organizer Trip View class if
                 * the class name is different.
                 */

                Login.homeStage.setScene(
                        new OrganizerTripsView()
                                .getOrganizerTripsViewScene(
                                        callback
                                )
                );

                break;

           

           /*  case "Bookings":

                Login.homeStage.setScene(
                        new OrganizerBookingsView()
                                .getOrganizerBookingsViewScene(
                                        callback
                                )
                );

                break;*/

            case "Chat":

                Login.homeStage.setScene(
                        new OrganizerChatView()
                                .getOrganizerChatViewScene(
                                        callback
                                )
                );

                break;





             case "Explore Services & Brands":

                Login.homeStage.setScene(
                        new OrganizerExploreServices_Brands()
                                .getExploreViewScene(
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
                        new OrganizerProfileView()
                                .getOrganizerProfileViewScene(
                                        callback
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new OrganizerNotificationView()
                                .getOrganizerNotificationViewScene(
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