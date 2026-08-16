package com.yatracoders.view.organizer;

import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CustomTripRequestsView extends VBox {

    private final OrganizerDashboard dashboard;

    public CustomTripRequestsView(
            OrganizerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        setSpacing(18);

        build();
    }

    private void build() {

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Custom Trip Requests",
                        "Accept requests first. Negotiation and quoting happen privately."
                )
        );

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

        HBox header =
                new HBox();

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

        header.getChildren().addAll(
                spacer,
                OrganizerDashboard.label(
                        status,
                        11,
                        OrganizerDashboard.ORANGE_LIGHT,
                        true
                )
        );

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

        HBox actions =
                new HBox(8);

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

        card.getChildren().add(actions);

        return card;
    }
}