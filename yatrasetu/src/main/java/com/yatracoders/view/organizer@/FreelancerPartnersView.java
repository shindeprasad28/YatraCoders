package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.*;

public class FreelancerPartnersView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    private VBox partner(
            String name,
            String role,
            String projects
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
                        role,
                        12,
                        OrganizerDashboard.GREEN,
                        true
                ),

                OrganizerDashboard.label(
                        projects,
                        11,
                        OrganizerDashboard.MUTED,
                        false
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

        actions.getChildren().addAll(

                OrganizerDashboard.primaryButton(
                        "Connect"
                ),

                OrganizerDashboard.outlineButton(
                        "View Profile"
                )
        );

        c.getChildren().add(
                actions
        );

        return c;
    }


    public Scene getFreelancerPartnersViewScene(Runnable callBackScene) {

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
                        "Freelancer Partners",
                        "Connect photographers, videographers, guides and other adventure freelancers."
                )
        );

        // =====================================================
        // PARTNERS
        // =====================================================

        root.getChildren().add(
                partner(
                        "Aarav Photography",
                        "Travel Photographer",
                        "24 completed projects"
                )
        );

        root.getChildren().add(
                partner(
                        "Mountain Guide Pro",
                        "Certified Trek Guide",
                        "48 completed treks"
                )
        );

        root.getChildren().add(
                partner(
                        "Nomad Films",
                        "Travel Videographer",
                        "31 adventure projects"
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
                        "Freelancer Partners",
                        "Connect with photographers, videographers and travel professionals."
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
