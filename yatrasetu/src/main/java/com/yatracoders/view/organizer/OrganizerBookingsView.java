package com.yatracoders.view.organizer;

import javafx.scene.Scene;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class OrganizerBookingsView {

    private VBox root;
    private Scene scene;

    private OrganizerDashboard dashboard;

    public void setDashboard(OrganizerDashboard dashboard) {
        this.dashboard = dashboard;
    }


    

    

    public Scene getOrganizerBookingsViewScene(Runnable callBackScene) {

        root = new VBox();

        // Same page spacing
        root.setSpacing(20);

        // Same page padding
        root.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        root.setFillWidth(true);

root.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Bookings",
                        "Confirmed travelers, payments and trip status."
                )
        );

        root.getChildren().add(
                booking(
                        "Rajmachi Night Trek",
                        "Rohan • Sana • Aarav",
                        "12 Travelers",
                        "Confirmed"
                )
        );

        root.getChildren().add(
                booking(
                        "Harihar Fort Sunrise",
                        "Rahul • Neha • Om",
                        "8 Travelers",
                        "Upcoming"
                )
        );

        root.getChildren().add(
                booking(
                        "Konkan Coastal Escape",
                        "Pending traveler payments",
                        "5 Travelers",
                        "Payment Pending"
                )
        );

        BorderPane pageRoot = new BorderPane();
        pageRoot.setStyle("-fx-background-color:" + OrganizerDashboard.BG + ";");

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder(dashboard);

        pageRoot.setLeft(
                Sidebar.createSidebar(
                        sceneHolder,
                        dashboard.getCurrentPage()
                )
        );

        // pageRoot.setTop(
        //         new TopBar().createTopBar(
        //                 sceneHolder,
        //                 "Bookings",
        //                 "Manage confirmed travelers and payments."
        //         )
        // );

        pageRoot.setCenter(OrganizerDashboard.verticalScroll(root));

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        return scene;
    }


    private VBox booking(
            String trip,
            String people,
            String travelers,
            String status
    ) {

        VBox c =
                OrganizerDashboard.card();

        // Same compact card spacing
        c.setSpacing(8);

        // =====================================================
        // TOP ROW
        // =====================================================

        HBox top =
                new HBox();

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        top.getChildren().add(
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

        top.getChildren().add(
                spacer
        );

        top.getChildren().add(
                OrganizerDashboard.label(
                        status,
                        11,
                        status.equals("Confirmed")
                                ? OrganizerDashboard.GREEN
                                : OrganizerDashboard.ORANGE_LIGHT,
                        true
                )
        );

        // =====================================================
        // BOOKING DETAILS
        // =====================================================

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

        // =====================================================
        // ACTION
        // =====================================================

        Button group =
                OrganizerDashboard.primaryButton(
                        "Open Trip Group"
                );

        group.setOnAction(
                e -> dashboard.showTripGroups()
        );

        c.getChildren().add(
                group
        );

        return c;
    }
}