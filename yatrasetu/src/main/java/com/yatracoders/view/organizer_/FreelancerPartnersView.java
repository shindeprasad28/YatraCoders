package com.yatracoders.view.organizer_;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;

public class FreelancerPartnersView extends VBox {

    private final OrganizerDashboard dashboard;

    public FreelancerPartnersView(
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
                        "Freelancer Partners",
                        "Connect photographers, videographers, guides and other adventure freelancers."
                )
        );

        // =====================================================
        // PARTNERS
        // =====================================================

        getChildren().add(
                partner(
                        "Aarav Photography",
                        "Travel Photographer",
                        "24 completed projects"
                )
        );

        getChildren().add(
                partner(
                        "Mountain Guide Pro",
                        "Certified Trek Guide",
                        "48 completed treks"
                )
        );

        getChildren().add(
                partner(
                        "Nomad Films",
                        "Travel Videographer",
                        "31 adventure projects"
                )
        );
    }

    private VBox partner(
            String name,
            String role,
            String projects
    ) {

        VBox c =
                OrganizerDashboard.card();

        // Same compact card spacing
        c.setSpacing(8);

        c.getChildren().addAll(

                OrganizerDashboard.label(
                        name,
                        17,
                        OrganizerDashboard.TEXT,
                        true
                ),

                OrganizerDashboard.label(
                        role,
                        12,
                        OrganizerDashboard.GREEN,
                        true
                ),

                OrganizerDashboard.label(
                        projects,
                        11,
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

        actions.getChildren().addAll(

                OrganizerDashboard.primaryButton(
                        "Connect"
                ),

                OrganizerDashboard.outlineButton(
                        "View Profile"
                )
        );

        c.getChildren().add(
                actions
        );

        return c;
    }
}