package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class OrganizerProfileView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;

    private final TextField nameField =
            new TextField();

    private final TextField emailField =
            new TextField();

    private final TextField phoneField =
            new TextField();

    private final TextField roleField =
            new TextField();

    private final TextField organizerIdField =
            new TextField();


    private VBox field(
            String labelText,
            TextField field
    ) {

        VBox box =
                new VBox(6);

        Label label =
                OrganizerDashboard.label(
                        labelText,
                        11,
                        OrganizerDashboard.MUTED,
                        true
                );

        field.setPrefHeight(
                40
        );

        field.setMaxWidth(
                Double.MAX_VALUE
        );

        field.setStyle(
                "-fx-background-color:" +
                        OrganizerDashboard.CARD_2 +
                        ";" +
                        "-fx-text-fill:" +
                        OrganizerDashboard.WHITE +
                        ";" +
                        "-fx-prompt-text-fill:" +
                        OrganizerDashboard.MUTED +
                        ";" +
                        "-fx-border-color:" +
                        OrganizerDashboard.BORDER +
                        ";" +
                        "-fx-border-radius:9;" +
                        "-fx-background-radius:9;" +
                        "-fx-padding:10;"
        );

        box.getChildren().addAll(
                label,
                field
        );

        return box;
    }

    private void saveProfile() {

        String name =
                nameField.getText().trim();

        String email =
                emailField.getText().trim();

        if (name.isEmpty()) {

            showAlert(
                    "Profile",
                    "Name cannot be empty."
            );

            return;
        }

        if (
                email.isEmpty()
                        ||
                !email.contains("@")
        ) {

            showAlert(
                    "Profile",
                    "Please enter a valid email address."
            );

            return;
        }

        showAlert(
                "Profile Updated",
                "Your organizer profile has been updated successfully."
        );
    }

    private void closeProfile() {

        if (callBack != null) { callBack.run(); };
    }

    private void showAlert(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                title
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }


    public Scene getOrganizerProfileViewScene(Runnable callBackScene) {

        VBox root = new VBox();

root.setSpacing(18);
        root.setPadding(new Insets(24));
        root.setMaxWidth(650);


        callBack = callBackScene;


        Label title =
                OrganizerDashboard.label(
                        "Organizer Profile",
                        22,
                        OrganizerDashboard.WHITE,
                        true
                );

        Label subtitle =
                OrganizerDashboard.label(
                        "View and manage your organizer account information.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                );

        VBox header =
                new VBox(5);

        header.getChildren().addAll(
                title,
                subtitle
        );

        VBox profileCard =
                OrganizerDashboard.card();

        profileCard.getChildren().add(
                OrganizerDashboard.label(
                        "Account Information",
                        18,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        nameField.setText(
                "Aniket"
        );

        emailField.setText(
                "organizer@yatracoders.com"
        );

        phoneField.setText(
                "+91 9876543210"
        );

        roleField.setText(
                "Organizer"
        );

        organizerIdField.setText(
                "ORG-001"
        );

        profileCard.getChildren().addAll(

                field(
                        "Full Name",
                        nameField
                ),

                field(
                        "Email Address",
                        emailField
                ),

                field(
                        "Phone Number",
                        phoneField
                ),

                field(
                        "Role",
                        roleField
                ),

                field(
                        "Organizer ID",
                        organizerIdField
                )
        );

        roleField.setEditable(false);
        organizerIdField.setEditable(false);

        HBox statusRow =
                new HBox(10);

        statusRow.setAlignment(
                Pos.CENTER_LEFT
        );

        Label statusTitle =
                OrganizerDashboard.label(
                        "Account Status",
                        12,
                        OrganizerDashboard.MUTED,
                        true
                );

        Label status =
                OrganizerDashboard.label(
                        "● Active",
                        13,
                        OrganizerDashboard.GREEN,
                        true
                );

        statusRow.getChildren().addAll(
                statusTitle,
                status
        );

        profileCard.getChildren().add(
                statusRow
        );

        Button saveButton =
                OrganizerDashboard.primaryButton(
                        "Save Profile"
                );

        Button closeButton =
                OrganizerDashboard.outlineButton(
                        "Close"
                );

        saveButton.setOnAction(
                e -> saveProfile()
        );

        closeButton.setOnAction(
                e -> closeProfile()
        );

        HBox actions =
                new HBox(10);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        actions.getChildren().addAll(
                saveButton,
                closeButton
        );

        root.getChildren().addAll(
                header,
                profileCard,
                actions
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
                        "Settings"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Business Profile",
                        "Manage your organizer business profile and information."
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
