package com.yatracoders.view.organizer;

import javafx.scene.control.*;
import javafx.scene.layout.*;

public class QuoteManagementView extends VBox {

    public QuoteManagementView(
            OrganizerDashboard dashboard
    ) {

        setSpacing(18);

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Quote Management",
                        "Manage quote versions and traveler changes."
                )
        );

        getChildren().add(
                quote(
                        "Rahul Patil",
                        "Himachal Private Trip",
                        "₹1,40,000",
                        "Version 2"
                )
        );

        getChildren().add(
                quote(
                        "Sana Kulkarni",
                        "Konkan Custom Escape",
                        "₹72,000",
                        "Version 1"
                )
        );
    }

    private VBox quote(
            String traveler,
            String trip,
            String amount,
            String version
    ) {

        VBox c =
                OrganizerDashboard.card();

        c.getChildren().addAll(
                OrganizerDashboard.label(
                        traveler,
                        16,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        trip,
                        13,
                        OrganizerDashboard.MUTED,
                        false
                ),
                OrganizerDashboard.label(
                        amount,
                        22,
                        OrganizerDashboard.GREEN,
                        true
                ),
                OrganizerDashboard.label(
                        version,
                        11,
                        OrganizerDashboard.ORANGE_LIGHT,
                        true
                )
        );

        c.getChildren().add(
                new HBox(
                        8,
                        OrganizerDashboard.outlineButton("Edit"),
                        OrganizerDashboard.primaryButton("Send Quote")
                )
        );

        return c;
    }
}