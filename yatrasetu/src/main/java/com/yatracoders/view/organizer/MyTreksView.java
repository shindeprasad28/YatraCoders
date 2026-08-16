package com.yatracoders.view.organizer;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class MyTreksView extends VBox {

    private final OrganizerDashboard dashboard;

    public MyTreksView(
            OrganizerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        setSpacing(18);

        build();
    }

    private void build() {

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "My Treks",
                        "Manage published adventures, drafts and availability."
                )
        );

        HBox filters =
                new HBox(
                        8,
                        OrganizerDashboard.outlineButton("All"),
                        OrganizerDashboard.outlineButton("Published"),
                        OrganizerDashboard.outlineButton("Drafts"),
                        OrganizerDashboard.outlineButton("Completed")
                );

        getChildren().add(filters);

        FlowPane grid =
                new FlowPane(18, 18);

        grid.getChildren().addAll(
                trek(
                        "Rajmachi Night Trek",
                        "Lonavala • 1N/2D",
                        "₹1,499",
                        "/assets/images/rajmachi.jpeg",
                        "Published"
                ),
                trek(
                        "Harihar Fort Sunrise",
                        "Nashik • 1 Day",
                        "₹1,899",
                        "/assets/images/harihar.jpeg",
                        "Published"
                ),
                trek(
                        "Konkan Coastal Escape",
                        "Konkan • 3D/2N",
                        "₹4,999",
                        "/assets/images/konkan.jpeg",
                        "Draft"
                )
        );

        getChildren().add(grid);
    }

    private VBox trek(
            String name,
            String meta,
            String price,
            String image,
            String status
    ) {

        VBox card =
                OrganizerDashboard.card();

        card.setPrefWidth(310);

        card.getChildren().add(
                OrganizerDashboard.tripImage(
                        image,
                        310,
                        175
                )
        );

        card.getChildren().add(
                OrganizerDashboard.label(
                        name,
                        16,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        card.getChildren().add(
                OrganizerDashboard.label(
                        meta,
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        HBox row =
                new HBox();

        Label p =
                OrganizerDashboard.label(
                        price,
                        17,
                        OrganizerDashboard.GREEN,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label s =
                OrganizerDashboard.label(
                        status,
                        10,
                        status.equals("Published")
                                ? OrganizerDashboard.GREEN
                                : OrganizerDashboard.ORANGE_LIGHT,
                        true
                );

        row.getChildren().addAll(
                p,
                spacer,
                s
        );

        card.getChildren().add(row);

        HBox actions =
                new HBox(
                        8
                );

        Button edit =
                OrganizerDashboard.outlineButton(
                        "Edit"
                );

        Button manage =
                OrganizerDashboard.primaryButton(
                        "Manage"
                );

        actions.getChildren().addAll(
                edit,
                manage
        );

        card.getChildren().add(actions);

        return card;
    }
}