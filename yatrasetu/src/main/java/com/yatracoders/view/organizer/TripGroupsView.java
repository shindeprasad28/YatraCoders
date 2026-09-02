package com.yatracoders.view.organizer;

import javafx.scene.Scene;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class TripGroupsView {

    private VBox root;
    private Scene scene;

    private OrganizerDashboard dashboard;

    public void setDashboard(OrganizerDashboard dashboard) {
        this.dashboard = dashboard;
    }


    

    

    public Scene getTripGroupsViewScene(Runnable callBackScene) {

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

        BorderPane pageRoot = new BorderPane();
        pageRoot.setStyle("-fx-background-color:" + OrganizerDashboard.BG + ";");

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder(dashboard);

        pageRoot.setLeft(
                Sidebar.createSidebar(
                        sceneHolder,
                        dashboard.getCurrentPage()
                )
        );

        // pageRoot.setTop(
        //         new TopBar().createTopBar(
        //                 sceneHolder,
        //                 "Trip Groups",
        //                 "Manage groups created after confirmed bookings."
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
                e -> dashboard.showPrivateChats()
        );

        c.getChildren().add(
                open
        );

        return c;
    }
}