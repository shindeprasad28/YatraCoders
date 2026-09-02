package com.yatracoders.view.organizer_;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class BrandDiscoveryView extends VBox {

    private final OrganizerDashboard dashboard;

    public BrandDiscoveryView(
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
                        "Brand Sponsors",
                        "Discover brands and approach them for trek sponsorships."
                )
        );

        getChildren().add(
                brand(
                        "WildTrail India",
                        "Outdoor Gear",
                        "Adventure equipment & sponsorships"
                )
        );

        getChildren().add(
                brand(
                        "MountainPro",
                        "Trekking Equipment",
                        "Gear partnership"
                )
        );

        getChildren().add(
                brand(
                        "TravelSphere",
                        "Travel Services",
                        "Event collaboration"
                )
        );
    }

    private VBox brand(
            String name,
            String category,
            String description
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
                        category,
                        11,
                        OrganizerDashboard.GREEN,
                        true
                ),

                OrganizerDashboard.label(
                        description,
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // ACTION
        // =====================================================

        Button approach =
                OrganizerDashboard.primaryButton(
                        "Approach Brand"
                );

        c.getChildren().add(
                approach
        );

        return c;
    }
}