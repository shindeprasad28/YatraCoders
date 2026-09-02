package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class QuoteManagementView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    private static VBox quote(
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
        callBack = callBackScene;
if (!built) {

viewRoot.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Quote Management",
                        "Manage quote versions and traveler changes."
                )
        );

        viewRoot.getChildren().add(
                quote(
                        "Rahul Patil",
                        "Himachal Private Trip",
                        "₹1,40,000",
                        "Version 2"
                )
        );

        viewRoot.getChildren().add(
                quote(
                        "Sana Kulkarni",
                        "Konkan Custom Escape",
                        "₹72,000",
                        "Version 1"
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
                "Chats"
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