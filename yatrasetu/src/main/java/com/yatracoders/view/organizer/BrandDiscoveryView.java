package com.yatracoders.view.organizer;

import javafx.scene.Scene;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class BrandDiscoveryView {

    private VBox root;
    private Scene scene;

    private OrganizerDashboard dashboard;

    public void setDashboard(OrganizerDashboard dashboard) {
        this.dashboard = dashboard;
    }


    

    

    public Scene getBrandDiscoveryViewScene(Runnable callBackScene) {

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
                        "Brand Sponsors",
                        "Discover brands and approach them for trek sponsorships."
                )
        );

        root.getChildren().add(
                brand(
                        "WildTrail India",
                        "Outdoor Gear",
                        "Adventure equipment & sponsorships"
                )
        );

        root.getChildren().add(
                brand(
                        "MountainPro",
                        "Trekking Equipment",
                        "Gear partnership"
                )
        );

        root.getChildren().add(
                brand(
                        "TravelSphere",
                        "Travel Services",
                        "Event collaboration"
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
        //                 "Brand Sponsors",
        //                 "Discover brands and approach them for trek sponsorships."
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


    private VBox brand(
            String name,
            String category,
            String description
    ) {

        VBox c =
                OrganizerDashboard.card();

        // Same compact card spacing
        c.setSpacing(8);

        c.getChildren().addAll(

                OrganizerDashboard.label(
                        name,
                        17,
                        OrganizerDashboard.TEXT,
                        true
                ),

                OrganizerDashboard.label(
                        category,
                        11,
                        OrganizerDashboard.GREEN,
                        true
                ),

                OrganizerDashboard.label(
                        description,
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // ACTION
        // =====================================================

        Button approach =
                OrganizerDashboard.primaryButton(
                        "Approach Brand"
                );

        c.getChildren().add(
                approach
        );

        return c;
    }
}