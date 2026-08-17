package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class PartnerRequestView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerRequestView(PartnerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        header.getChildren().addAll(

                PartnerDashboard.label(
                        "Requests",
                        24,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        "Manage organizer requests and your service approaches.",
                        12,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // FILTER BUTTONS
        // =====================================================

        HBox filters = new HBox(10);

        Button all =
                PartnerDashboard.primaryButton("All");

        Button incoming =
                PartnerDashboard.outlineButton("Incoming");

        Button sent =
                PartnerDashboard.outlineButton("Sent");

        Button accepted =
                PartnerDashboard.outlineButton("Accepted");

        Button completed =
                PartnerDashboard.outlineButton("Completed");

        filters.getChildren().addAll(
                all,
                incoming,
                sent,
                accepted,
                completed
        );

        // =====================================================
        // INCOMING REQUESTS
        // =====================================================

        VBox incomingCard =
                PartnerDashboard.card();

        incomingCard.getChildren().add(

                PartnerDashboard.label(
                        "Incoming Requests",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        incomingCard.getChildren().addAll(

                requestCard(
                        "Himalayan Adventure",
                        "Organizer",
                        "Professional Trek Guide",
                        "₹2,500 / day",
                        "2 hours ago",
                        "Pending",
                        true
                ),

                requestCard(
                        "YatraSetu Travel",
                        "Organizer",
                        "Travel Photography",
                        "₹8,000 / trip",
                        "Yesterday",
                        "Pending",
                        true
                ),

                requestCard(
                        "Mountain Trails",
                        "Organizer",
                        "Drone Videography",
                        "₹12,000 / project",
                        "2 days ago",
                        "Accepted",
                        true
                )
        );

        // =====================================================
        // SENT REQUESTS
        // =====================================================

        VBox sentCard =
                PartnerDashboard.card();

        sentCard.getChildren().add(

                PartnerDashboard.label(
                        "My Approaches",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        sentCard.getChildren().addAll(

                requestCard(
                        "Manali Adventure Group",
                        "Organizer",
                        "Travel Reels",
                        "₹5,000 / reel",
                        "Today",
                        "Pending",
                        false
                ),

                requestCard(
                        "Explore Himalayas",
                        "Organizer",
                        "Photography Service",
                        "₹10,000 / trip",
                        "Yesterday",
                        "Accepted",
                        false
                ),

                requestCard(
                        "MountainPro",
                        "Brand",
                        "Campaign Photography",
                        "₹15,000 / campaign",
                        "3 days ago",
                        "Completed",
                        false
                )
        );

        // =====================================================
        // INFO
        // =====================================================

        VBox infoCard =
                PartnerDashboard.card();

        infoCard.getChildren().addAll(

                PartnerDashboard.label(
                        "How Requests Work",
                        17,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        "Organizers can approach you for your listed services. " +
                        "You can also discover organizers and send your own approach.",
                        11,
                        PartnerDashboard.MUTED,
                        false
                ),

                PartnerDashboard.label(
                        "You can also offer your services directly to brands for " +
                        "photography, videography, creative work and other projects.",
                        11,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                filters,
                incomingCard,
                sentCard,
                infoCard
        );
    }

    // =========================================================
    // REQUEST CARD
    // =========================================================

    private VBox requestCard(
            String name,
            String type,
            String service,
            String price,
            String time,
            String status,
            boolean incoming
    ) {

        VBox card =
                new VBox(10);

        card.setPadding(
                new Insets(14)
        );

        card.setStyle(
                "-fx-background-color:" +
                PartnerDashboard.CARD_2 +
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

        HBox top =
                new HBox(10);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox person =
                new VBox(3);

        person.getChildren().addAll(

                PartnerDashboard.label(
                        name,
                        14,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        type,
                        10,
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

        Label statusLabel =
                PartnerDashboard.label(
                        status,
                        10,
                        getStatusColor(status),
                        true
                );

        top.getChildren().addAll(
                person,
                spacer,
                statusLabel
        );

        // =====================================================
        // SERVICE
        // =====================================================

        VBox serviceBox =
                new VBox(4);

        serviceBox.getChildren().addAll(

                PartnerDashboard.label(
                        "Requested Service",
                        10,
                        PartnerDashboard.MUTED,
                        true
                ),

                PartnerDashboard.label(
                        service,
                        13,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        price,
                        11,
                        PartnerDashboard.ORANGE,
                        true
                )
        );

        // =====================================================
        // BOTTOM
        // =====================================================

        HBox bottom =
                new HBox(10);

        bottom.setAlignment(
                Pos.CENTER_LEFT
        );

        Label timeLabel =
                PartnerDashboard.label(
                        time,
                        10,
                        PartnerDashboard.MUTED,
                        false
                );

        javafx.scene.layout.Region bottomSpacer =
                new javafx.scene.layout.Region();

        HBox.setHgrow(
                bottomSpacer,
                Priority.ALWAYS
        );

        if (status.equals("Pending")) {

            if (incoming) {

                Button accept =
                        PartnerDashboard.primaryButton(
                                "Accept"
                        );

                Button reject =
                        PartnerDashboard.outlineButton(
                                "Reject"
                        );

                accept.setOnAction(
                        e -> showMessage(
                                "Request Accepted",
                                "You accepted the request from " + name + "."
                        )
                );

                reject.setOnAction(
                        e -> showMessage(
                                "Request Rejected",
                                "You rejected the request from " + name + "."
                        )
                );

                bottom.getChildren().addAll(
                        timeLabel,
                        bottomSpacer,
                        accept,
                        reject
                );

            } else {

                Button cancel =
                        PartnerDashboard.outlineButton(
                                "Cancel Approach"
                        );

                cancel.setOnAction(
                        e -> showMessage(
                                "Approach Cancelled",
                                "Your approach to " + name + " has been cancelled."
                        )
                );

                bottom.getChildren().addAll(
                        timeLabel,
                        bottomSpacer,
                        cancel
                );
            }

        } else if (status.equals("Accepted")) {

            Button chat =
                    PartnerDashboard.primaryButton(
                            "Open Chat"
                    );

            chat.setOnAction(
                    e -> dashboard.showProjects()
            );

            bottom.getChildren().addAll(
                    timeLabel,
                    bottomSpacer,
                    chat
            );

        } else {

            Button view =
                    PartnerDashboard.outlineButton(
                            "View"
                    );

            view.setOnAction(
                    e -> showMessage(
                            "Request",
                            "This request is marked as " + status + "."
                    )
            );

            bottom.getChildren().addAll(
                    timeLabel,
                    bottomSpacer,
                    view
            );
        }

        card.getChildren().addAll(
                top,
                serviceBox,
                bottom
        );

        return card;
    }

    // =========================================================
    // STATUS COLOR
    // =========================================================

    private String getStatusColor(
            String status
    ) {

        switch (status) {

            case "Accepted":
                return PartnerDashboard.GREEN;

            case "Pending":
                return PartnerDashboard.ORANGE;

            case "Completed":
                return PartnerDashboard.GREEN;

            case "Rejected":
                return "#E05252";

            default:
                return PartnerDashboard.MUTED;
        }
    }

    // =========================================================
    // ALERT
    // =========================================================

    private void showMessage(
            String title,
            String message
    ) {

        javafx.scene.control.Alert alert =
                new javafx.scene.control.Alert(
                        javafx.scene.control.Alert.AlertType.INFORMATION
                );

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}