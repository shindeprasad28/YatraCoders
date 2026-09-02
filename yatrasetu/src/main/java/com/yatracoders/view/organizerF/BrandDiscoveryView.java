package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class BrandDiscoveryView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    private static VBox brand(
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
        callBack = callBackScene;
if (!built) {

viewRoot.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Brand Sponsors",
                        "Discover brands and approach them for trek sponsorships."
                )
        );

        viewRoot.getChildren().add(
                brand(
                        "WildTrail India",
                        "Outdoor Gear",
                        "Adventure equipment & sponsorships"
                )
        );

        viewRoot.getChildren().add(
                brand(
                        "MountainPro",
                        "Trekking Equipment",
                        "Gear partnership"
                )
        );

        viewRoot.getChildren().add(
                brand(
                        "TravelSphere",
                        "Travel Services",
                        "Event collaboration"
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