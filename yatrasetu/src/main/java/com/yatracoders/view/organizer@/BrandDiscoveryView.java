package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class BrandDiscoveryView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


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


    public Scene getBrandDiscoveryViewScene(Runnable callBackScene) {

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
                        "Marketing & Brands"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Brand Sponsors",
                        "Discover brands and approach them for trek sponsorships."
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
