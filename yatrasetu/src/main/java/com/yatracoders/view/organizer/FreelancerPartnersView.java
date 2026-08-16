package com.yatracoders.view.organizer;

import javafx.scene.layout.*;

public class FreelancerPartnersView extends VBox {

    public FreelancerPartnersView(
            OrganizerDashboard dashboard
    ) {

        setSpacing(18);

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Freelancer Partners",
                        "Connect photographers, videographers, guides and other adventure freelancers."
                )
        );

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

        c.getChildren().add(
                new HBox(
                        8,
                        OrganizerDashboard.primaryButton("Connect"),
                        OrganizerDashboard.outlineButton("View Profile")
                )
        );

        return c;
    }
}