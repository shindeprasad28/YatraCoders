package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class OrganizerCommunityView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    private static VBox postCard(
            String user,
            String heading,
            String body
    ) {

        VBox c =
                OrganizerDashboard.card();

        // Same compact card spacing
        c.setSpacing(8);

        c.getChildren().addAll(

                OrganizerDashboard.label(
                        user,
                        13,
                        OrganizerDashboard.TEXT,
                        true
                ),

                OrganizerDashboard.label(
                        heading,
                        17,
                        OrganizerDashboard.TEXT,
                        true
                ),

                OrganizerDashboard.label(
                        body,
                        13,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // POST ACTIONS
        // =====================================================

        HBox actions =
                new HBox(
                        8
                );

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        actions.getChildren().addAll(

                OrganizerDashboard.outlineButton(
                        "Edit"
                ),

                OrganizerDashboard.outlineButton(
                        "Delete"
                )
        );

        c.getChildren().add(
                actions
        );

        return c;
    }

    public Scene getOrganizerCommunityViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

viewRoot.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Your Organizer Community",
                        "Create and manage the community that Travelers see from your Organizer profile."
                )
        );

        // =====================================================
        // COMMUNITY HERO
        // =====================================================

        HBox hero =
                new HBox(
                        18
                );

        hero.setAlignment(
                Pos.CENTER_LEFT
        );

        StackPane cover =
                OrganizerDashboard.tripImage(
                        "/assets/images/konkan.jpeg",
                        430,
                        210
                );

        VBox info =
                OrganizerDashboard.card();

        // Same compact card spacing
        info.setSpacing(8);

        info.getChildren().addAll(

                OrganizerDashboard.label(
                        "YATRACODERS ADVENTURE CREW",
                        11,
                        OrganizerDashboard.GREEN,
                        true
                ),

                OrganizerDashboard.label(
                        "YatraSetu Adventure Crew",
                        25,
                        OrganizerDashboard.TEXT,
                        true
                ),

                OrganizerDashboard.label(
                        "1,284 Members",
                        13,
                        OrganizerDashboard.MUTED,
                        false
                ),

                OrganizerDashboard.label(
                        "Share trekking stories, announce trips, interact with travelers and build your adventure community.",
                        13,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // HERO ACTIONS
        // =====================================================

        Button edit =
                OrganizerDashboard.outlineButton(
                        "Edit Community"
                );

        Button post =
                OrganizerDashboard.primaryButton(
                        "Create Community Post"
                );

        info.getChildren().addAll(
                edit,
                post
        );

        hero.getChildren().addAll(
                cover,
                info
        );

        HBox.setHgrow(
                info,
                Priority.ALWAYS
        );

        viewRoot.getChildren().add(
                hero
        );

        // =====================================================
        // COMMUNITY TABS
        // =====================================================

        HBox tabs =
                new HBox(
                        14
                );

        tabs.setAlignment(
                Pos.CENTER_LEFT
        );

        tabs.getChildren().addAll(

                OrganizerDashboard.primaryButton(
                        "Posts"
                ),

                OrganizerDashboard.outlineButton(
                        "Members"
                ),

                OrganizerDashboard.outlineButton(
                        "Trips"
                ),

                OrganizerDashboard.outlineButton(
                        "About"
                )
        );

        viewRoot.getChildren().add(
                tabs
        );

        // =====================================================
        // POSTS
        // =====================================================

        viewRoot.getChildren().add(
                postCard(
                        "Aniket",
                        "New monsoon adventure announced!",
                        "Rajmachi Night Trek is open for booking. Join our community and meet fellow explorers."
                )
        );

        viewRoot.getChildren().add(
                postCard(
                        "Aniket",
                        "Community update",
                        "We are preparing a special Konkan coastal escape for the next season."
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
                "Community"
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