package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class UserManagementView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    private VBox explorer(
            String name,
            String trip,
            String spent,
            String status
    ) {

        VBox row = new VBox(6);

        row.setPadding(new Insets(14));

        row.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                OrganizerDashboard.BORDER +
                ";" +
                "-fx-border-radius:12;"
        );

        HBox top = new HBox(12);
        top.setAlignment(Pos.CENTER_LEFT);

        VBox info = new VBox(4);

        info.getChildren().addAll(
                OrganizerDashboard.label(
                        name,
                        16,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        trip,
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        HBox.setHgrow(info, Priority.ALWAYS);

        top.getChildren().add(info);

        top.getChildren().add(
                OrganizerDashboard.label(
                        spent,
                        15,
                        OrganizerDashboard.GREEN,
                        true
                )
        );

        top.getChildren().add(
                OrganizerDashboard.label(
                        status,
                        11,
                        status.equals("Active")
                                ? OrganizerDashboard.GREEN
                                : OrganizerDashboard.MUTED,
                        true
                )
        );

        Button chat =
                OrganizerDashboard.primaryButton("View Chat");

        chat.setOnAction(
                e -> navigation.showPrivateChats(scene)
        );

        top.getChildren().add(chat);

        row.getChildren().add(top);

        return row;
    }


    public Scene getUserManagementViewScene(Runnable callBackScene) {

        VBox root = new VBox();

root.setSpacing(20);
        root.setPadding(new Insets(24, 32, 32, 36));
        root.setFillWidth(true);

    

        callBack = callBackScene;


        root.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Trip Operations",
                        "Manage explorers and custom trip requests."
                )
        );

        HBox toggle = new HBox(8);

        Button tripManagement =
                OrganizerDashboard.outlineButton("Trip Management");

        Button userManagement =
                OrganizerDashboard.primaryButton("User Management");

        tripManagement.setOnAction(
                e -> navigation.showTripOperations(scene)
        );

        toggle.getChildren().addAll(
                tripManagement,
                userManagement
        );

        root.getChildren().add(toggle);

        HBox options = new HBox(8);

        Button explorers =
                OrganizerDashboard.primaryButton("Explorers");

        Button customRequests =
                OrganizerDashboard.outlineButton("Custom Requests");

        customRequests.setOnAction(
                e -> navigation.showCustomRequests(scene)
        );

        options.getChildren().addAll(
                explorers,
                customRequests
        );

        root.getChildren().add(options);

        VBox explorersBox = OrganizerDashboard.card();

        explorersBox.setSpacing(14);

        explorersBox.getChildren().add(
                OrganizerDashboard.label(
                        "Explorers",
                        20,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        HBox searchRow = new HBox(12);

        TextField search = new TextField();
        search.setPromptText("Search explorers...");
        search.setPrefHeight(42);
        search.setStyle(OrganizerDashboard.inputStyle());

        HBox.setHgrow(search, Priority.ALWAYS);

        Button filter =
                OrganizerDashboard.outlineButton("All Explorers");

        searchRow.getChildren().addAll(search, filter);

        explorersBox.getChildren().add(searchRow);

        explorersBox.getChildren().addAll(
                explorer(
                        "Rohan Mehta",
                        "Rajmachi Night Trek",
                        "₹18,500",
                        "Active"
                ),
                explorer(
                        "Sana Kulkarni",
                        "Konkan Coastal Escape",
                        "₹42,000",
                        "Active"
                ),
                explorer(
                        "Rahul Patil",
                        "Himachal Custom Adventure",
                        "₹1,40,000",
                        "Active"
                ),
                explorer(
                        "Aarav Mehta",
                        "Ladakh Adventure",
                        "₹70,000",
                        "Inactive"
                )
        );

        root.getChildren().add(explorersBox);
    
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
                        "User Management",
                        "Manage travelers, organizers and account activity."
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
