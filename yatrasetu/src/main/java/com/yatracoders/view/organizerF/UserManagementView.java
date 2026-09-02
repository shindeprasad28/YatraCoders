package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class UserManagementView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    private static VBox explorer(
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
                e -> {
            Login.homeStage.setScene(
                new OrganizerChatsView().getOrganizerChatsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        top.getChildren().add(chat);

        row.getChildren().add(top);

        return row;
    }

    public Scene getUserManagementViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

viewRoot.getChildren().add(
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
                e -> {
            Login.homeStage.setScene(
                new TripOperationsView().getTripOperationsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        toggle.getChildren().addAll(
                tripManagement,
                userManagement
        );

        viewRoot.getChildren().add(toggle);

        HBox options = new HBox(8);

        Button explorers =
                OrganizerDashboard.primaryButton("Explorers");

        Button customRequests =
                OrganizerDashboard.outlineButton("Custom Requests");

        customRequests.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new CustomTripRequestsView().getCustomTripRequestsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        options.getChildren().addAll(
                explorers,
                customRequests
        );

        viewRoot.getChildren().add(options);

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

        viewRoot.getChildren().add(explorersBox);

            viewRoot.setSpacing(20);
        viewRoot.setPadding(new Insets(24, 32, 32, 36));
        viewRoot.setFillWidth(true);
built = true;
        }
BorderPane root =
                new BorderPane();

        root.setLeft(
                OrganizerSidebar.createSidebar()
        );

        OrganizerSidebar.setActivePage(
                "Trip Operations"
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
