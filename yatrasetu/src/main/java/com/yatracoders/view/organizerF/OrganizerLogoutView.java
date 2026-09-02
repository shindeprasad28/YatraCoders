package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class OrganizerLogoutView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    private static void performLogout() {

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
                (Stage) getScene().getWindow();

        if (stage != null) {
            stage.close();
        }
    }

    public Scene getOrganizerLogoutViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

            viewRoot.setSpacing(18);
        viewRoot.setPadding(new Insets(30));
        viewRoot.setAlignment(Pos.CENTER);

        viewRoot.setStyle(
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
                e -> {
                Scene homeScene =
                    new OrganizerHomeView().getHomePageScene(() -> Login.homeStage.setScene(scene));
            Login.homeStage.setScene(homeScene);
            }
        );

        viewRoot.getChildren().addAll(
                title,
                message,
                logoutButton,
                cancelButton
        );

            built = true;
        }
BorderPane root =
                new BorderPane();

        root.setLeft(
                OrganizerSidebar.createSidebar()
        );

        OrganizerSidebar.setActivePage(
                "Logout"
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