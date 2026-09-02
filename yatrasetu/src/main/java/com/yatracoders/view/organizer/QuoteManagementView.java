package com.yatracoders.view.organizer;

import javafx.scene.Scene;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class QuoteManagementView {

    private VBox root;
    private Scene scene;

    private OrganizerDashboard dashboard;

    public void setDashboard(OrganizerDashboard dashboard) {
        this.dashboard = dashboard;
    }


    

    

    public Scene getQuoteManagementViewScene(Runnable callBackScene) {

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

        BorderPane pageRoot = new BorderPane();
        pageRoot.setStyle("-fx-background-color:" + OrganizerDashboard.BG + ";");

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder(dashboard);

        pageRoot.setLeft(
                new Sidebar().createSidebar(
                        sceneHolder,
                        dashboard.getCurrentPage()
                )
        );

        // pageRoot.setTop(
        //         new TopBar().createTopBar(
        //                 sceneHolder,
        //                 "Quote Management",
        //                 "Manage traveler quotes and trip pricing."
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
}