package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class OrganizerBookingsView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    private static VBox booking(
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
                e -> {
            Login.homeStage.setScene(
                new TripGroupsView().getTripGroupsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        c.getChildren().add(
                group
        );

        return c;
    }

    public Scene getOrganizerBookingsViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

viewRoot.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Bookings",
                        "Confirmed travelers, payments and trip status."
                )
        );

        viewRoot.getChildren().add(
                booking(
                        "Rajmachi Night Trek",
                        "Rohan • Sana • Aarav",
                        "12 Travelers",
                        "Confirmed"
                )
        );

        viewRoot.getChildren().add(
                booking(
                        "Harihar Fort Sunrise",
                        "Rahul • Neha • Om",
                        "8 Travelers",
                        "Upcoming"
                )
        );

        viewRoot.getChildren().add(
                booking(
                        "Konkan Coastal Escape",
                        "Pending traveler payments",
                        "5 Travelers",
                        "Payment Pending"
                )
        );

            // Same page spacing
        viewRoot.setSpacing(20);

        // Same page padding
        viewRoot.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        viewRoot.setFillWidth(true);
built = true;
        }
BorderPane root =
                new BorderPane();

        root.setLeft(
                OrganizerSidebar.createSidebar()
        );

        OrganizerSidebar.setActivePage(
                "Bookings"
        );

        root.setCenter(
                viewRoot
        );

        root.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    
    
    }


    private void back() {
        if (callBack != null) {
            callBack.run();
        }
    }

}