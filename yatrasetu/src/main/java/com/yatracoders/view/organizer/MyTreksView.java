package com.yatracoders.view.organizer;

import javafx.scene.Scene;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class MyTreksView {

    private VBox root;
    private Scene scene;

    private OrganizerDashboard dashboard;

    public void setDashboard(OrganizerDashboard dashboard) {
        this.dashboard = dashboard;
    }


    

    

    public Scene getMyTreksViewScene(Runnable callBackScene) {

        root = new VBox();

        // Same root spacing as OrganizerAnalyticsView
        root.setSpacing(20);

        // Same page padding as OrganizerAnalyticsView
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
                        "My Treks",
                        "Manage published adventures, drafts and availability."
                )
        );

        // =====================================================
        // FILTERS
        // =====================================================

        HBox filters =
                new HBox(
                        14
                );

        filters.setAlignment(
                Pos.CENTER_LEFT
        );

        Button all =
                OrganizerDashboard.outlineButton(
                        "All"
                );

        Button published =
                OrganizerDashboard.outlineButton(
                        "Published"
                );

        Button drafts =
                OrganizerDashboard.outlineButton(
                        "Drafts"
                );

        Button completed =
                OrganizerDashboard.outlineButton(
                        "Completed"
                );

        filters.getChildren().addAll(
                all,
                published,
                drafts,
                completed
        );

        root.getChildren().add(
                filters
        );

        // =====================================================
        // TREK GRID
        // =====================================================

        FlowPane grid =
                new FlowPane(
                        18,
                        18
                );

        grid.setPrefWrapLength(
                1000
        );

        grid.getChildren().addAll(

                trek(
                        "Rajmachi Night Trek",
                        "Lonavala • 1N/2D",
                        "₹1,499",
                        "/assets/images/rajmachi.jpeg",
                        "Published"
                ),

                trek(
                        "Harihar Fort Sunrise",
                        "Nashik • 1 Day",
                        "₹1,899",
                        "/assets/images/harihar.jpeg",
                        "Published"
                ),

                trek(
                        "Konkan Coastal Escape",
                        "Konkan • 3D/2N",
                        "₹4,999",
                        "/assets/images/konkan.jpeg",
                        "Draft"
                )
        );

        root.getChildren().add(
                grid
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
        //                 "My Treks",
        //                 "Manage published and upcoming adventures."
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


    private VBox trek(
            String name,
            String meta,
            String price,
            String image,
            String status
    ) {

        VBox card =
                OrganizerDashboard.card();

        card.setPrefWidth(
                310
        );

        // Same compact internal spacing style
        card.setSpacing(
                8
        );

        // =====================================================
        // IMAGE
        // =====================================================

        card.getChildren().add(
                OrganizerDashboard.tripImage(
                        image,
                        310,
                        175
                )
        );

        // =====================================================
        // TREK NAME
        // =====================================================

        card.getChildren().add(
                OrganizerDashboard.label(
                        name,
                        16,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        // =====================================================
        // META
        // =====================================================

        card.getChildren().add(
                OrganizerDashboard.label(
                        meta,
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // PRICE + STATUS
        // =====================================================

        HBox row =
                new HBox(
                        6
                );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        Label p =
                OrganizerDashboard.label(
                        price,
                        17,
                        OrganizerDashboard.GREEN,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label s =
                OrganizerDashboard.label(
                        status,
                        10,
                        status.equals("Published")
                                ? OrganizerDashboard.GREEN
                                : OrganizerDashboard.ORANGE_LIGHT,
                        true
                );

        row.getChildren().addAll(
                p,
                spacer,
                s
        );

        card.getChildren().add(
                row
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        HBox actions =
                new HBox(
                        8
                );

        Button edit =
                OrganizerDashboard.outlineButton(
                        "Edit"
                );

        Button manage =
                OrganizerDashboard.primaryButton(
                        "Manage"
                );

        edit.setMaxWidth(
                Double.MAX_VALUE
        );

        manage.setMaxWidth(
                Double.MAX_VALUE
        );

        HBox.setHgrow(
                edit,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                manage,
                Priority.ALWAYS
        );

        actions.getChildren().addAll(
                edit,
                manage
        );

        card.getChildren().add(
                actions
        );

        return card;
    }
}