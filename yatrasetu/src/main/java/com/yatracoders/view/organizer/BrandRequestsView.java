package com.yatracoders.view.organizer;

import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class BrandRequestsView extends VBox {

    public BrandRequestsView(
            OrganizerDashboard dashboard
    ) {

        setSpacing(18);

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Brand Requests",
                        "Brands can approach your organization and request sponsorship opportunities."
                )
        );

        getChildren().add(
                request(
                        "WildTrail India",
                        "Rajmachi Night Trek sponsorship",
                        "₹50,000 sponsorship"
                )
        );

        getChildren().add(
                request(
                        "MountainPro",
                        "Gear partnership",
                        "Equipment + promotion"
                )
        );
    }

    private VBox request(
            String brand,
            String request,
            String value
    ) {

        VBox c =
                OrganizerDashboard.card();

        c.getChildren().addAll(
                OrganizerDashboard.label(
                        brand,
                        17,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        request,
                        13,
                        OrganizerDashboard.MUTED,
                        false
                ),
                OrganizerDashboard.label(
                        value,
                        13,
                        OrganizerDashboard.GREEN,
                        true
                )
        );

        HBox actions =
                new HBox(
                        8,
                        OrganizerDashboard.primaryButton("Accept"),
                        OrganizerDashboard.outlineButton("Reject")
                );

        c.getChildren().add(actions);

        return c;
    }
}