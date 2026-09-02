package com.yatracoders.view.organizer_;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class OrganizerLogoutView extends VBox {

    private final OrganizerDashboard dashboard;

    public OrganizerLogoutView(OrganizerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(18);
        setPadding(new Insets(30));
        setAlignment(Pos.CENTER);

        setStyle(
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

        getChildren().addAll(
                title,
                message,
                logoutButton,
                cancelButton
        );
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
                (Stage) getScene().getWindow();

        if (stage != null) {
            stage.close();
        }
    }
}