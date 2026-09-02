package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class BrandRequestsView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    private VBox request(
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

        VBox root = new VBox();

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

    

        callBack = callBackScene;


        root.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Brand Requests",
                        "Brands can approach your organization and request sponsorship opportunities."
                )
        );

        // =====================================================
        // REQUESTS
        // =====================================================

        root.getChildren().add(
                request(
                        "WildTrail India",
                        "Rajmachi Night Trek sponsorship",
                        "₹50,000 sponsorship"
                )
        );

        root.getChildren().add(
                request(
                        "MountainPro",
                        "Gear partnership",
                        "Equipment + promotion"
                )
        );
    
        OrganizerSidebar.SceneHolder sceneHolder =
                new OrganizerSidebar.SceneHolder();

        OrganizerSidebar sidebar =
                new OrganizerSidebar();

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Trip Operations"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Brand Requests",
                        "Review sponsorship and partnership requests from brands."
                )
        );

        pageRoot.setCenter(
                root
        );

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        sceneHolder.setScene(
                scene
        );

        return scene;
    }
}
