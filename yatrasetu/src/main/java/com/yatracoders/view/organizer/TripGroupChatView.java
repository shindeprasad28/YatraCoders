package com.yatracoders.view.organizer;

import javafx.scene.Scene;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class TripGroupChatView {

    private VBox root;
    private Scene scene;

    private OrganizerDashboard dashboard;

    public void setDashboard(OrganizerDashboard dashboard) {
        this.dashboard = dashboard;
    }


    

    

    public Scene getTripGroupChatViewScene(Runnable callBackScene) {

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
                        "Trip Group Chat",
                        "Organizer + confirmed travelers only."
                )
        );

        // =====================================================
        // CHAT CARD
        // =====================================================

        VBox chat =
                OrganizerDashboard.card();

        // Same compact card spacing
        chat.setSpacing(8);

        chat.getChildren().addAll(

                OrganizerDashboard.label(
                        "Rajmachi Night Trek",
                        19,
                        OrganizerDashboard.TEXT,
                        true
                ),

                OrganizerDashboard.label(
                        "12 confirmed travelers",
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // MESSAGES
        // =====================================================

        chat.getChildren().add(
                message(
                        "Organizer",
                        "Meeting point is Lonavala station at 6:30 PM."
                )
        );

        chat.getChildren().add(
                message(
                        "Rohan",
                        "Should we carry rain jackets?"
                )
        );

        // =====================================================
        // MESSAGE INPUT
        // =====================================================

        TextArea input =
                new TextArea();

        input.setPromptText(
                "Message the trip group..."
        );

        input.setStyle(
                OrganizerDashboard.inputStyle()
        );

        Button send =
                OrganizerDashboard.primaryButton(
                        "Send"
                );

        chat.getChildren().addAll(
                input,
                send
        );

        root.getChildren().add(
                chat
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
        //                 "Trip Group Chat",
        //                 "Manage active trip group conversations."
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


    private VBox message(
            String sender,
            String text
    ) {

        VBox b =
                new VBox(
                        3,
                        OrganizerDashboard.label(
                                sender,
                                11,
                                OrganizerDashboard.GREEN,
                                true
                        ),
                        OrganizerDashboard.label(
                                text,
                                13,
                                OrganizerDashboard.TEXT,
                                false
                        )
                );

        b.setPadding(
                new Insets(10)
        );

        b.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;"
        );

        return b;
    }
}