package com.yatracoders.view.admin;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class AdminNotificationView {


private Scene scene;

private static final String BG = Sidebar.BG;
private static final String CARD = Sidebar.CARD;
private static final String BORDER = Sidebar.BORDER;
private static final String WHITE = Sidebar.WHITE;
private static final String TEXT = Sidebar.TEXT;
private static final String MUTED = Sidebar.MUTED;

private static final String GREEN = "#39E86A";
private static final String ORANGE = "#FF841D";
private static final String RED = "#FF5C5C";

// =========================================================
// MAIN SCENE
// =========================================================

public Scene getAdminNotificationViewScene(
        Runnable callback
) {

    Sidebar.SceneHolder sceneHolder =
            new Sidebar.SceneHolder();

    sceneHolder.setNavigator(
            key -> navigate(
                    key,
                    callback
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
                    "Admin",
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
                    "Notifications",
                    "Stay updated with support, payments, verifications and platform activities"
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
                    "Stay updated with support tickets, payment releases, verifications, users and important platform activities.",
                    12,
                    MUTED,
                    false
            );

    header.getChildren().addAll(
            title,
            subtitle
    );

    // =====================================================
    // URGENT SUPPORT TICKET
    // =====================================================

    VBox urgentSupport =
            createClickableCard(
                    () -> openSupportTicket(
                            "SUP-1001",
                            callback
                    )
            );

    urgentSupport.getChildren().addAll(

            label(
                    "URGENT SUPPORT",
                    10,
                    RED,
                    true
            ),

            label(
                    "New high priority support ticket",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "Rahul Patil has raised ticket #SUP-1001 regarding a booking payment issue. Priority: High. Click to open the ticket directly.",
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
    // NORMAL SUPPORT TICKET
    // =====================================================

    VBox supportTicket =
            createClickableCard(
                    () -> openSupportTicket(
                            "SUP-1002",
                            callback
                    )
            );

    supportTicket.getChildren().addAll(

            label(
                    "SUPPORT",
                    10,
                    ORANGE,
                    true
            ),

            label(
                    "New support ticket received",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "Priya Sharma has raised ticket #SUP-1002 regarding trip management. Click to open this exact support ticket.",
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
    // PAYMENT RELEASE
    // =====================================================

    VBox paymentRelease =
            createClickableCard(
                    () -> showInfo(
                            "Payment Release",
                            "Trip completion and required verification are complete. Payment release is ready for admin review."
                    )
            );

    paymentRelease.getChildren().addAll(

            label(
                    "PAYMENT RELEASE",
                    10,
                    GREEN,
                    true
            ),

            label(
                    "Organizer payment is ready for release",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "Trip #TRP-1024 has been completed and required traveler verification has been received. Review the payment before releasing the organizer payout.",
                    12,
                    TEXT,
                    false
            ),

            label(
                    "Today • 09:10 AM",
                    10,
                    MUTED,
                    false
            )
    );

    // =====================================================
    // TRIP COMPLETION VERIFICATION
    // =====================================================

    VBox tripVerification =
            createClickableCard(
                    () -> showInfo(
                            "Trip Verification",
                            "Trip completion verification is available for admin review."
                    )
            );

    tripVerification.getChildren().addAll(

            label(
                    "TRIP VERIFICATION",
                    10,
                    ORANGE,
                    true
            ),

            label(
                    "Trip completion verification received",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "Required traveler verification has been received for trip #TRP-1024. Review the completion status before approving payment release.",
                    12,
                    TEXT,
                    false
            ),

            label(
                    "Today • 08:50 AM",
                    10,
                    MUTED,
                    false
            )
    );

    // =====================================================
    // PRODUCT DELIVERY
    // =====================================================

    VBox productDelivery =
            createClickableCard(
                    () -> showInfo(
                            "Product Delivery",
                            "Product delivery verification is ready for review."
                    )
            );

    productDelivery.getChildren().addAll(

            label(
                    "PRODUCT DELIVERY",
                    10,
                    GREEN,
                    true
            ),

            label(
                    "Product delivery has been verified",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "Order #ORD-2045 delivery has been verified by the customer. The related payment is ready for admin review.",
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
    // PAYMENT VERIFICATION
    // =====================================================

    VBox paymentVerification =
            createClickableCard(
                    () -> showInfo(
                            "Payment Verification",
                            "A payment requires verification before further processing."
                    )
            );

    paymentVerification.getChildren().addAll(

            label(
                    "PAYMENT VERIFICATION",
                    10,
                    ORANGE,
                    true
            ),

            label(
                    "Payment requires verification",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "A payment transaction has entered verification review. Check the transaction and required proof before approving or rejecting it.",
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
    // NEW USER
    // =====================================================

    VBox newUser =
            createClickableCard(
                    () -> showInfo(
                            "New User",
                            "A new user account has been created."
                    )
            );

    newUser.getChildren().addAll(

            label(
                    "NEW USER",
                    10,
                    GREEN,
                    true
            ),

            label(
                    "New Traveler account created",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "A new Traveler account has been registered on YatraSetu. Review the account if manual verification is required.",
                    12,
                    TEXT,
                    false
            ),

            label(
                    "Yesterday • 05:45 PM",
                    10,
                    MUTED,
                    false
            )
    );

    // =====================================================
    // ORGANIZER VERIFICATION
    // =====================================================

    VBox organizerVerification =
            createClickableCard(
                    () -> showInfo(
                            "Organizer Verification",
                            "A new organizer verification request requires review."
                    )
            );

    organizerVerification.getChildren().addAll(

            label(
                    "ORGANIZER VERIFICATION",
                    10,
                    ORANGE,
                    true
            ),

            label(
                    "New organizer verification request",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "A new Organizer has submitted account and business information for verification and approval.",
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
    // PARTNER VERIFICATION
    // =====================================================

    VBox partnerVerification =
            createClickableCard(
                    () -> showInfo(
                            "Partner Verification",
                            "A partner verification request requires review."
                    )
            );

    partnerVerification.getChildren().addAll(

            label(
                    "PARTNER VERIFICATION",
                    10,
                    ORANGE,
                    true
            ),

            label(
                    "Partner profile requires verification",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "A Partner has submitted service and profile information. Review the details before making the profile available to organizers.",
                    12,
                    TEXT,
                    false
            ),

            label(
                    "Yesterday • 03:10 PM",
                    10,
                    MUTED,
                    false
            )
    );

    // =====================================================
    // BRAND VERIFICATION
    // =====================================================

    VBox brandVerification =
            createClickableCard(
                    () -> showInfo(
                            "Brand Verification",
                            "A brand verification request requires review."
                    )
            );

    brandVerification.getChildren().addAll(

            label(
                    "BRAND VERIFICATION",
                    10,
                    ORANGE,
                    true
            ),

            label(
                    "New Brand account requires approval",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "A new Brand has submitted its profile and collaboration information for verification.",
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
    // REFUND REQUEST
    // =====================================================

    VBox refund =
            createClickableCard(
                    () -> showInfo(
                            "Refund Request",
                            "A refund request is waiting for admin review."
                    )
            );

    refund.getChildren().addAll(

            label(
                    "REFUND REQUEST",
                    10,
                    RED,
                    true
            ),

            label(
                    "New refund request received",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "A user has submitted a refund request for a completed payment. Review the booking or order details before processing the refund.",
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
    // SUPPORT TICKET UPDATE
    // =====================================================

    VBox supportUpdate =
            createClickableCard(
                    () -> openSupportTicket(
                            "SUP-1003",
                            callback
                    )
            );

    supportUpdate.getChildren().addAll(

            label(
                    "SUPPORT UPDATE",
                    10,
                    GREEN,
                    true
            ),

            label(
                    "Support ticket requires final review",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "Ticket #SUP-1003 has received activity and requires a final admin review. Click to open the exact ticket.",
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
    // SYSTEM ALERT
    // =====================================================

    VBox systemAlert =
            createClickableCard(
                    () -> showInfo(
                            "System Alert",
                            "Please review the platform activity."
                    )
            );

    systemAlert.getChildren().addAll(

            label(
                    "SYSTEM ALERT",
                    10,
                    RED,
                    true
            ),

            label(
                    "Important platform activity detected",
                    15,
                    WHITE,
                    true
            ),

            label(
                    "An important system activity requires administrator attention. Review the platform activity and take action if required.",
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
    // ADD ALL
    // =====================================================

    content.getChildren().addAll(
            header,
            urgentSupport,
            supportTicket,
            paymentRelease,
            tripVerification,
            productDelivery,
            paymentVerification,
            newUser,
            organizerVerification,
            partnerVerification,
            brandVerification,
            refund,
            supportUpdate,
            systemAlert
    );

    // =====================================================
    // SCROLL
    // =====================================================

    ScrollPane scroll =
            new ScrollPane(content);

    scroll.setFitToWidth(true);

    scroll.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
    );

    scroll.setVbarPolicy(
            ScrollPane.ScrollBarPolicy.AS_NEEDED
    );

    scroll.setPannable(true);

    scroll.setStyle(
            "-fx-background-color:transparent;" +
                    "-fx-background:transparent;" +
                    "-fx-border-color:transparent;"
    );

    pageRoot.setCenter(scroll);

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
// OPEN SUPPORT TICKET
// =========================================================

private void openSupportTicket(
        String ticketId,
        Runnable callback
) {

    if (Login.homeStage == null) {
        return;
    }

    Login.homeStage.setScene(
            new AdminSupportManagementView(ticketId)
                    .getAdminSupportManagementViewScene(
                            callback
                    )
    );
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

private VBox createClickableCard(
        Runnable action
) {

    VBox box =
            createCard();

    box.setStyle(
            "-fx-background-color:" +
                    CARD +
                    ";" +
                    "-fx-background-radius:16;" +
                    "-fx-border-color:" +
                    BORDER +
                    ";" +
                    "-fx-border-radius:16;" +
                    "-fx-cursor:hand;"
    );

    box.setOnMouseClicked(
            event -> {
                if (action != null) {
                    action.run();
                }
            }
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
            new Label(text);

    label.setWrapText(true);

    label.setStyle(
            "-fx-text-fill:" +
                    color +
                    ";" +
                    "-fx-font-size:" +
                    size +
                    "px;" +
                    "-fx-font-weight:" +
                    (bold ? "bold" : "normal") +
                    ";"
    );

    return label;
}

// =========================================================
// INFO
// =========================================================

private void showInfo(
        String title,
        String message
) {

    Alert alert =
            new Alert(
                    Alert.AlertType.INFORMATION
            );

    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);

    alert.showAndWait();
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
                    new AdminDashboard()
                            .getAdminDashboardScene(
                                    callback
                            )
            );

            break;

        /*    case "Users" ->
                    Login.homeStage.setScene(
                            new AdminUserManagementView()
                                    .getAdminUserManagementViewScene(
                                            () -> Login.homeStage.setScene(scene)
                                    )
                    );
                    */


        case "Travel Chat Controlls":

            Login.homeStage.setScene(
                    new AdminTravelerChatManagementView()
                            .getAdminTravelerChatControlScene(
                                    callback
                            )
            );

            break;

        case "Support/Ticekts":

            Login.homeStage.setScene(
                    new AdminSupportManagementView()
                            .getAdminSupportManagementViewScene(
                                    callback
                            )
            );

            break;


        case "Analytics":
                
            Login.homeStage.setScene(
                new AdminAnalyticsView().getAdminAnalyticsViewScene(
                        callback
                )
        );
        break;

        case "Notification":

            Login.homeStage.setScene(
                    getAdminNotificationViewScene(
                            callback
                    )
            );

            break;

        case "Profile":

            Login.homeStage.setScene(
                    new AdminProfileView()
                            .getAdminProfileViewScene(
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
