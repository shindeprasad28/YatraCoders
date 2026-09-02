package com.yatracoders.view.organizer_;

import javafx.geometry.Insets;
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

        // Same root spacing as OrganizerAnalyticsView
        setSpacing(20);

        // Same page padding as OrganizerAnalyticsView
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
                        "My Treks",
                        "Manage published adventures, drafts and availability."
                )
        );

        // =====================================================
        // FILTERS
        // =====================================================

        HBox filters =
                new HBox(
                        14
                );

        filters.setAlignment(
                Pos.CENTER_LEFT
        );

        Button all =
                OrganizerDashboard.outlineButton(
                        "All"
                );

        Button published =
                OrganizerDashboard.outlineButton(
                        "Published"
                );

        Button drafts =
                OrganizerDashboard.outlineButton(
                        "Drafts"
                );

        Button completed =
                OrganizerDashboard.outlineButton(
                        "Completed"
                );

        filters.getChildren().addAll(
                all,
                published,
                drafts,
                completed
        );

        getChildren().add(
                filters
        );

        // =====================================================
        // TREK GRID
        // =====================================================

        FlowPane grid =
                new FlowPane(
                        18,
                        18
                );

        grid.setPrefWrapLength(
                1000
        );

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

        getChildren().add(
                grid
        );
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

        card.setPrefWidth(
                310
        );

        // Same compact internal spacing style
        card.setSpacing(
                8
        );

        // =====================================================
        // IMAGE
        // =====================================================

        card.getChildren().add(
                OrganizerDashboard.tripImage(
                        image,
                        310,
                        175
                )
        );

        // =====================================================
        // TREK NAME
        // =====================================================

        card.getChildren().add(
                OrganizerDashboard.label(
                        name,
                        16,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        // =====================================================
        // META
        // =====================================================

        card.getChildren().add(
                OrganizerDashboard.label(
                        meta,
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // PRICE + STATUS
        // =====================================================

        HBox row =
                new HBox(
                        6
                );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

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

        card.getChildren().add(
                row
        );

        // =====================================================
        // ACTIONS
        // =====================================================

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

        edit.setMaxWidth(
                Double.MAX_VALUE
        );

        manage.setMaxWidth(
                Double.MAX_VALUE
        );

        HBox.setHgrow(
                edit,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                manage,
                Priority.ALWAYS
        );

        actions.getChildren().addAll(
                edit,
                manage
        );

        card.getChildren().add(
                actions
        );

        return card;
    }
}