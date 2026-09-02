package com.yatracoders.view.organizer_;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class BrandRequestsView extends VBox {

    private final OrganizerDashboard dashboard;

    public BrandRequestsView(
            OrganizerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        // Same page spacing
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

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Brand Requests",
                        "Brands can approach your organization and request sponsorship opportunities."
                )
        );

        // =====================================================
        // REQUESTS
        // =====================================================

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

        // Same compact card spacing
        c.setSpacing(8);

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
                        "Accept"
                );

        Button reject =
                OrganizerDashboard.outlineButton(
                        "Reject"
                );

        actions.getChildren().addAll(
                accept,
                reject
        );

        c.getChildren().add(
                actions
        );

        return c;
    }
}