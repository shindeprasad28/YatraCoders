package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class BrandRequestsView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    private static VBox request(
            String brand,
            String request,
            String value
    ) {

        VBox c =
                OrganizerDashboard.card();

        // Same compact card spacing
        c.setSpacing(8);

        c.getChildren().addAll(

                OrganizerDashboard.label(
                        brand,
                        17,
                        OrganizerDashboard.TEXT,
                        true
                ),

                OrganizerDashboard.label(
                        request,
                        13,
                        OrganizerDashboard.MUTED,
                        false
                ),

                OrganizerDashboard.label(
                        value,
                        13,
                        OrganizerDashboard.GREEN,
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

        Button accept =
                OrganizerDashboard.primaryButton(
                        "Accept"
                );

        Button reject =
                OrganizerDashboard.outlineButton(
                        "Reject"
                );

        actions.getChildren().addAll(
                accept,
                reject
        );

        c.getChildren().add(
                actions
        );

        return c;
    }

    public Scene getBrandRequestsViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

viewRoot.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Brand Requests",
                        "Brands can approach your organization and request sponsorship opportunities."
                )
        );

        // =====================================================
        // REQUESTS
        // =====================================================

        viewRoot.getChildren().add(
                request(
                        "WildTrail India",
                        "Rajmachi Night Trek sponsorship",
                        "₹50,000 sponsorship"
                )
        );

        viewRoot.getChildren().add(
                request(
                        "MountainPro",
                        "Gear partnership",
                        "Equipment + promotion"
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
                "Marketing & Brands"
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