package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class QuoteManagementView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    private VBox quote(
            String traveler,
            String trip,
            String amount,
            String version
    ) {

        VBox c =
                OrganizerDashboard.card();

        // Same compact card spacing
        c.setSpacing(8);

        c.getChildren().addAll(

                OrganizerDashboard.label(
                        traveler,
                        16,
                        OrganizerDashboard.TEXT,
                        true
                ),

                OrganizerDashboard.label(
                        trip,
                        13,
                        OrganizerDashboard.MUTED,
                        false
                ),

                OrganizerDashboard.label(
                        amount,
                        22,
                        OrganizerDashboard.GREEN,
                        true
                ),

                OrganizerDashboard.label(
                        version,
                        11,
                        OrganizerDashboard.ORANGE_LIGHT,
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

        Button edit =
                OrganizerDashboard.outlineButton(
                        "Edit"
                );

        Button send =
                OrganizerDashboard.primaryButton(
                        "Send Quote"
                );

        actions.getChildren().addAll(
                edit,
                send
        );

        c.getChildren().add(
                actions
        );

        return c;
    }


    public Scene getQuoteManagementViewScene(Runnable callBackScene) {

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
                        "Quote Management",
                        "Manage quote versions and traveler changes."
                )
        );

        root.getChildren().add(
                quote(
                        "Rahul Patil",
                        "Himachal Private Trip",
                        "₹1,40,000",
                        "Version 2"
                )
        );

        root.getChildren().add(
                quote(
                        "Sana Kulkarni",
                        "Konkan Custom Escape",
                        "₹72,000",
                        "Version 1"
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
                        "Negotiations",
                        "Manage custom trip quotes and negotiation requests."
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
