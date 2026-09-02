package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;

public class FreelancerPartnersView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    private static VBox partner(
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
        callBack = callBackScene;
if (!built) {

viewRoot.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Freelancer Partners",
                        "Connect photographers, videographers, guides and other adventure freelancers."
                )
        );

        // =====================================================
        // PARTNERS
        // =====================================================

        viewRoot.getChildren().add(
                partner(
                        "Aarav Photography",
                        "Travel Photographer",
                        "24 completed projects"
                )
        );

        viewRoot.getChildren().add(
                partner(
                        "Mountain Guide Pro",
                        "Certified Trek Guide",
                        "48 completed treks"
                )
        );

        viewRoot.getChildren().add(
                partner(
                        "Nomad Films",
                        "Travel Videographer",
                        "31 adventure projects"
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