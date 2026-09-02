package com.yatracoders.view.organizer_;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class QuoteManagementView extends VBox {

    private final OrganizerDashboard dashboard;

    public QuoteManagementView(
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

        // Same compact card spacing
        c.setSpacing(8);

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

        Button edit =
                OrganizerDashboard.outlineButton(
                        "Edit"
                );

        Button send =
                OrganizerDashboard.primaryButton(
                        "Send Quote"
                );

        actions.getChildren().addAll(
                edit,
                send
        );

        c.getChildren().add(
                actions
        );

        return c;
    }
}