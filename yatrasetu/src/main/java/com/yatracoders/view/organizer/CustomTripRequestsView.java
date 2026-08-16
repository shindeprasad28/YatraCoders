package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CustomTripRequestsView extends VBox {

    private final OrganizerDashboard dashboard;

    public CustomTripRequestsView(
            OrganizerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        // Same page spacing as other Organizer views
        setSpacing(20);

        // Same page padding
        setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        setFillWidth(true);

        build();
    }

    private void build() {

        // =====================================================
        // PAGE HEADER
        // =====================================================

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Custom Trip Requests",
                        "Accept requests first. Negotiation and quoting happen privately."
                )
        );

        // =====================================================
        // REQUESTS
        // =====================================================

        getChildren().add(
                request(
                        "Rahul Patil",
                        "Himachal • 5 Days",
                        "4 travelers",
                        "Budget ₹35,000/person",
                        "New Request"
                )
        );

        getChildren().add(
                request(
                        "Sana Kulkarni",
                        "Konkan • 3 Days",
                        "6 travelers",
                        "Budget ₹12,000/person",
                        "Negotiating"
                )
        );

        getChildren().add(
                request(
                        "Aarav Mehta",
                        "Ladakh • 7 Days",
                        "2 travelers",
                        "Budget ₹70,000/person",
                        "Quote Sent"
                )
        );
    }

    private VBox request(
            String traveler,
            String destination,
            String group,
            String budget,
            String status
    ) {

        VBox card =
                OrganizerDashboard.card();

        // Same compact card spacing
        card.setSpacing(8);

        // =====================================================
        // HEADER
        // =====================================================

        HBox header =
                new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        header.getChildren().add(
                OrganizerDashboard.label(
                        traveler,
                        17,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        header.getChildren().add(
                spacer
        );

        header.getChildren().add(
                OrganizerDashboard.label(
                        status,
                        11,
                        OrganizerDashboard.ORANGE_LIGHT,
                        true
                )
        );

        // =====================================================
        // REQUEST DETAILS
        // =====================================================

        card.getChildren().addAll(

                header,

                OrganizerDashboard.label(
                        destination,
                        13,
                        OrganizerDashboard.TEXT,
                        false
                ),

                OrganizerDashboard.label(
                        group,
                        12,
                        OrganizerDashboard.MUTED,
                        false
                ),

                OrganizerDashboard.label(
                        budget,
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        HBox actions =
                new HBox(
                        8
                );

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button accept =
                OrganizerDashboard.primaryButton(
                        "Accept & Chat"
                );

        accept.setOnAction(
                e -> dashboard.showPrivateChats()
        );

        Button reject =
                OrganizerDashboard.outlineButton(
                        "Reject"
                );

        actions.getChildren().addAll(
                accept,
                reject
        );

        card.getChildren().add(
                actions
        );

        return card;
    }
}