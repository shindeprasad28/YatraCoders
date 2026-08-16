package com.yatracoders.view.organizer;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class OrganizerBookingsView extends VBox {

    private final OrganizerDashboard dashboard;

    public OrganizerBookingsView(
            OrganizerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        setSpacing(18);

        build();
    }

    private void build() {

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Bookings",
                        "Confirmed travelers, payments and trip status."
                )
        );

        getChildren().add(
                booking(
                        "Rajmachi Night Trek",
                        "Rohan • Sana • Aarav",
                        "12 Travelers",
                        "Confirmed"
                )
        );

        getChildren().add(
                booking(
                        "Harihar Fort Sunrise",
                        "Rahul • Neha • Om",
                        "8 Travelers",
                        "Upcoming"
                )
        );

        getChildren().add(
                booking(
                        "Konkan Coastal Escape",
                        "Pending traveler payments",
                        "5 Travelers",
                        "Payment Pending"
                )
        );
    }

    private VBox booking(
            String trip,
            String people,
            String travelers,
            String status
    ) {

        VBox c =
                OrganizerDashboard.card();

        HBox top =
                new HBox(
                        OrganizerDashboard.label(
                                trip,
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

        top.getChildren().addAll(
                spacer,
                OrganizerDashboard.label(
                        status,
                        11,
                        status.equals("Confirmed")
                                ? OrganizerDashboard.GREEN
                                : OrganizerDashboard.ORANGE_LIGHT,
                        true
                )
        );

        c.getChildren().addAll(
                top,
                OrganizerDashboard.label(
                        people,
                        12,
                        OrganizerDashboard.MUTED,
                        false
                ),
                OrganizerDashboard.label(
                        travelers,
                        12,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        Button group =
                OrganizerDashboard.primaryButton(
                        "Open Trip Group"
                );

        group.setOnAction(
                e -> dashboard.showTripGroups()
        );

        c.getChildren().add(group);

        return c;
    }
}