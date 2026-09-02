package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class OrganizerLogoutView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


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
        javafx.stage.Stage stage =
                Login.homeStage;

        if (stage != null) {
            stage.close();
        }
    }


    public Scene getOrganizerLogoutViewScene(Runnable callBackScene) {

        VBox root = new VBox();

        callBack = callBackScene;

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
                e -> navigation.showHome(scene)
        );

        root.getChildren().addAll(
                title,
                message,
                logoutButton,
                cancelButton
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
                        "Logout"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Logout",
                        "Sign out from the YatraSetu organizer workspace."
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
