package com.yatracoders.view.organizer_;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class TripGroupsView extends VBox {

    private final OrganizerDashboard dashboard;

    public TripGroupsView(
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
                        "Private Trip Groups",
                        "Groups are created only after booking confirmation."
                )
        );

        getChildren().add(
                group(
                        "Rajmachi Night Trek",
                        "12 confirmed travelers",
                        "Normal Trip",
                        "/assets/images/rajmachi.jpeg"
                )
        );

        getChildren().add(
                group(
                        "Himachal Custom Adventure",
                        "4 confirmed travelers",
                        "Custom Trip",
                        "/assets/images/konkan.jpeg"
                )
        );

        getChildren().add(
                group(
                        "Harihar Fort Sunrise",
                        "8 confirmed travelers",
                        "Normal Trip",
                        "/assets/images/harihar.jpeg"
                )
        );
    }

    private VBox group(
            String name,
            String members,
            String type,
            String image
    ) {

        VBox c =
                OrganizerDashboard.card();

        c.setPrefWidth(
                650
        );

        // Same compact card spacing
        c.setSpacing(8);

        HBox top =
                new HBox(
                        15
                );

        top.getChildren().add(
                OrganizerDashboard.tripImage(
                        image,
                        180,
                        105
                )
        );

        VBox info =
                new VBox(
                        7,
                        OrganizerDashboard.label(
                                name,
                                17,
                                OrganizerDashboard.TEXT,
                                true
                        ),
                        OrganizerDashboard.label(
                                members,
                                12,
                                OrganizerDashboard.MUTED,
                                false
                        ),
                        OrganizerDashboard.label(
                                type,
                                11,
                                OrganizerDashboard.GREEN,
                                true
                        )
                );

        top.getChildren().add(
                info
        );

        c.getChildren().add(
                top
        );

        Button open =
                OrganizerDashboard.primaryButton(
                        "Open Private Group"
                );

        open.setOnAction(
                e -> dashboard.showPrivateChats()
        );

        c.getChildren().add(
                open
        );

        return c;
    }
}