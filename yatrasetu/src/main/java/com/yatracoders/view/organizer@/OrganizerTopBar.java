package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Common compact top bar for Organizer pages.
 * The bar belongs to the page workspace and is intentionally
 * kept separate from OrganizerSidebar.
 */
public class OrganizerTopBar {

    public StackPane createTopBar(
            OrganizerSidebar.SceneHolder sceneHolder,
            String pageTitle,
            String pageSubtitle
    ) {

        StackPane wrapper = new StackPane();
        wrapper.setAlignment(Pos.TOP_CENTER);
        wrapper.setPadding(new Insets(10, 20, 10, 20));

        HBox content = new HBox(16);
        content.setAlignment(Pos.CENTER_LEFT);
        content.setPadding(new Insets(10, 14, 10, 14));
        content.setPrefHeight(62);
        content.setMinHeight(62);
        content.setMaxHeight(62);
        content.setMaxWidth(1180);
        content.setStyle(
                "-fx-background-color:" + OrganizerDashboard.CARD + ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" + OrganizerDashboard.BORDER + ";" +
                "-fx-border-radius:14;"
        );

        VBox heading = new VBox(2);
        heading.setAlignment(Pos.CENTER_LEFT);

        Label title = OrganizerDashboard.label(
                pageTitle,
                18,
                OrganizerDashboard.TEXT,
                true
        );

        Label subtitle = OrganizerDashboard.label(
                pageSubtitle,
                10,
                OrganizerDashboard.MUTED,
                false
        );

        heading.getChildren().addAll(title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        TextField search = new TextField();
        search.setPromptText("Search treks, travelers, brands...");
        search.setPrefWidth(260);
        search.setMinWidth(220);
        search.setMaxWidth(300);
        search.setPrefHeight(38);
        search.setStyle(OrganizerDashboard.inputStyle());

        Button notification = new Button("◉");
        notification.setPrefSize(40, 38);
        notification.setStyle(
                "-fx-background-color:" + OrganizerDashboard.CARD_2 + ";" +
                "-fx-text-fill:" + OrganizerDashboard.WHITE + ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + OrganizerDashboard.BORDER + ";" +
                "-fx-border-radius:10;"
        );
        notification.setOnAction(e -> {
            if (sceneHolder != null && sceneHolder.getScene() != null) {
                OrganizerNotificationView view =
                        new OrganizerNotificationView();
                Scene scene = view.getOrganizerNotificationViewScene(
                        () -> Login.homeStage.setScene(sceneHolder.getScene())
                );
                Login.homeStage.setScene(scene);
            }
        });

        Button profile = new Button("A");
        profile.setPrefSize(40, 38);
        profile.setStyle(
                "-fx-background-color:" + OrganizerDashboard.ORANGE + ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:20;" +
                "-fx-font-weight:bold;"
        );
        profile.setOnAction(e -> {
            if (sceneHolder != null && sceneHolder.getScene() != null) {
                OrganizerProfileView view =
                        new OrganizerProfileView();
                Scene scene = view.getOrganizerProfileViewScene(
                        () -> Login.homeStage.setScene(sceneHolder.getScene())
                );
                Login.homeStage.setScene(scene);
            }
        });

        VBox user = new VBox(1);
        user.setAlignment(Pos.CENTER_LEFT);
        user.getChildren().addAll(
                OrganizerDashboard.label(
                        "Aniket",
                        11,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        "Organizer",
                        9,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        HBox profileArea = new HBox(8, profile, user);
        profileArea.setAlignment(Pos.CENTER_LEFT);

        content.getChildren().addAll(
                heading,
                spacer,
                search,
                notification,
                profileArea
        );

        wrapper.getChildren().add(content);
        return wrapper;
    }
}
