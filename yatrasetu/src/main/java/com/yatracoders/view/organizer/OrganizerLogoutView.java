package com.yatracoders.view.organizer;

import javafx.scene.Scene;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class OrganizerLogoutView {

    private VBox root;
    private Scene scene;

    private OrganizerDashboard dashboard;

    public void setDashboard(OrganizerDashboard dashboard) {
        this.dashboard = dashboard;
    }


    

    public Scene getOrganizerLogoutViewScene(Runnable callBackScene) {

        root = new VBox();

        root.setSpacing(18);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);

        root.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        Label title = OrganizerDashboard.label(
                "Logout",
                28,
                OrganizerDashboard.WHITE,
                true
        );

        Label message = OrganizerDashboard.label(
                "Are you sure you want to logout from your organizer account?",
                14,
                OrganizerDashboard.MUTED,
                false
        );

        message.setMaxWidth(500);
        message.setAlignment(Pos.CENTER);

        Button logoutButton =
                OrganizerDashboard.primaryButton(
                        "Logout"
                );

        Button cancelButton =
                OrganizerDashboard.outlineButton(
                        "Cancel"
                );

        logoutButton.setPrefWidth(150);
        cancelButton.setPrefWidth(150);

        logoutButton.setOnAction(
                e -> performLogout()
        );

        cancelButton.setOnAction(
                e -> dashboard.showHome()
        );

        root.getChildren().addAll(
                title,
                message,
                logoutButton,
                cancelButton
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
        //                 "Logout",
        //                 "Sign out from your organizer account."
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


    private void performLogout() {

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle("YatraSetu");
        alert.setHeaderText("Logout Successful");
        alert.setContentText(
                "You have been logged out from the Organizer account."
        );

        alert.showAndWait();

        /*
         * Current Organizer window close.
         *
         * Login screen cha exact class/project
         * navigation code available naslyamule,
         * wrong Login class invent kelela nahi.
         */
        Stage stage =
                (Stage) (scene == null ? null : scene.getWindow());

        if (stage != null) {
            stage.close();
        }
    }
}