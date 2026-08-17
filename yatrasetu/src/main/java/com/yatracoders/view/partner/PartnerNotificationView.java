
package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class PartnerNotificationView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerNotificationView(
            PartnerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        setSpacing(12);
        setPadding(new Insets(20));
        setPrefWidth(430);

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        HBox header = new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox heading = new VBox(3);

        heading.getChildren().addAll(

                PartnerDashboard.label(
                        "Notifications",
                        21,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        "Recent partner updates",
                        12,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        javafx.scene.layout.Region spacer =
                new javafx.scene.layout.Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button markAll =
                PartnerDashboard.outlineButton(
                        "Mark all read"
                );

        markAll.setOnAction(
                e -> markAllRead()
        );

        header.getChildren().addAll(
                heading,
                spacer,
                markAll
        );

        // =====================================================
        // NOTIFICATION LIST
        // =====================================================

        VBox notificationList =
                new VBox(10);

        notificationList.getChildren().addAll(

                notification(
                        "New Organizer Request",
                        "An organizer wants to hire you for a Manali trek.",
                        "2 min ago",
                        true
                ),

                notification(
                        "Brand Service Request",
                        "MountainPro sent you a photography project request.",
                        "18 min ago",
                        true
                ),

                notification(
                        "Service Accepted",
                        "Your Travel Photography service was accepted.",
                        "1 hour ago",
                        true
                ),

                notification(
                        "New Message",
                        "You received a message from an organizer.",
                        "3 hours ago",
                        false
                ),

                notification(
                        "Payment Received",
                        "₹8,000 payment was received for your completed project.",
                        "Yesterday",
                        false
                ),

                notification(
                        "Profile Update",
                        "Your partner profile is active and visible to organizers.",
                        "2 days ago",
                        false
                )
        );

        // =====================================================
        // CLOSE BUTTON
        // =====================================================

        Button close =
                PartnerDashboard.outlineButton(
                        "Close"
                );

        close.setOnAction(
                e -> dashboard.closeTopOverlay()
        );

        HBox bottom = new HBox(close);

        bottom.setAlignment(
                Pos.CENTER_RIGHT
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                notificationList,
                bottom
        );
    }

    // =========================================================
    // NOTIFICATION CARD
    // =========================================================

    private VBox notification(
            String title,
            String message,
            String time,
            boolean unread
    ) {

        VBox card = new VBox(5);

        card.setPadding(
                new Insets(13)
        );

        String background =
                unread
                        ? "#15251C"
                        : PartnerDashboard.CARD;

        card.setStyle(
                "-fx-background-color:" +
                background +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                PartnerDashboard.BORDER +
                ";" +
                "-fx-border-radius:12;"
        );

        // =====================================================
        // TOP ROW
        // =====================================================

        HBox top = new HBox(8);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label dot =
                PartnerDashboard.label(
                        unread ? "●" : "○",
                        10,
                        unread
                                ? PartnerDashboard.ORANGE
                                : PartnerDashboard.MUTED,
                        true
                );

        Label titleLabel =
                PartnerDashboard.label(
                        title,
                        13,
                        PartnerDashboard.WHITE,
                        true
                );

        javafx.scene.layout.Region spacer =
                new javafx.scene.layout.Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label timeLabel =
                PartnerDashboard.label(
                        time,
                        10,
                        PartnerDashboard.MUTED,
                        false
                );

        top.getChildren().addAll(
                dot,
                titleLabel,
                spacer,
                timeLabel
        );

        // =====================================================
        // MESSAGE
        // =====================================================

        Label messageLabel =
                PartnerDashboard.label(
                        message,
                        11,
                        PartnerDashboard.MUTED,
                        false
                );

        card.getChildren().addAll(
                top,
                messageLabel
        );

        return card;
    }

    // =========================================================
    // MARK ALL READ
    // =========================================================

    private void markAllRead() {

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(
                "Notifications"
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                "All notifications marked as read."
        );

        alert.showAndWait();
    }
}