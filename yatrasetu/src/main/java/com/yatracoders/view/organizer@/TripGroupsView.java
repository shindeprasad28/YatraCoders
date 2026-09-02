package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class TripGroupsView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    private VBox group(
            String name,
            String members,
            String type,
            String image
    ) {

        VBox c =
                OrganizerDashboard.card();

        c.setPrefWidth(
                650
        );

        // Same compact card spacing
        c.setSpacing(8);

        HBox top =
                new HBox(
                        15
                );

        top.getChildren().add(
                OrganizerDashboard.tripImage(
                        image,
                        180,
                        105
                )
        );

        VBox info =
                new VBox(
                        7,
                        OrganizerDashboard.label(
                                name,
                                17,
                                OrganizerDashboard.TEXT,
                                true
                        ),
                        OrganizerDashboard.label(
                                members,
                                12,
                                OrganizerDashboard.MUTED,
                                false
                        ),
                        OrganizerDashboard.label(
                                type,
                                11,
                                OrganizerDashboard.GREEN,
                                true
                        )
                );

        top.getChildren().add(
                info
        );

        c.getChildren().add(
                top
        );

        Button open =
                OrganizerDashboard.primaryButton(
                        "Open Private Group"
                );

        open.setOnAction(
                e -> navigation.showPrivateChats(scene)
        );

        c.getChildren().add(
                open
        );

        return c;
    }


    public Scene getTripGroupsViewScene(Runnable callBackScene) {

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
                        "Private Trip Groups",
                        "Groups are created only after booking confirmation."
                )
        );

        root.getChildren().add(
                group(
                        "Rajmachi Night Trek",
                        "12 confirmed travelers",
                        "Normal Trip",
                        "/assets/images/rajmachi.jpeg"
                )
        );

        root.getChildren().add(
                group(
                        "Himachal Custom Adventure",
                        "4 confirmed travelers",
                        "Custom Trip",
                        "/assets/images/konkan.jpeg"
                )
        );

        root.getChildren().add(
                group(
                        "Harihar Fort Sunrise",
                        "8 confirmed travelers",
                        "Normal Trip",
                        "/assets/images/harihar.jpeg"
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
                        "Trip Groups",
                        "Manage active and upcoming trip groups."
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
