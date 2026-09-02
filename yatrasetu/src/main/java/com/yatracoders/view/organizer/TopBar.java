package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class TopBar {

    public HBox createTopBar(
            Sidebar.SceneHolder sceneHolder,
            String title,
            String subtitle
    ) {
        HBox topBar = new HBox(12);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(10, 20, 10, 24));
        topBar.setMinHeight(62);
        topBar.setPrefHeight(62);
        topBar.setMaxHeight(62);

        topBar.setStyle(
                "-fx-background-color:" + OrganizerDashboard.BG + ";" +
                "-fx-border-color:#17241F;" +
                "-fx-border-width:0 0 1 0;"
        );

        VBox heading = new VBox(2);

        Label titleLabel = OrganizerDashboard.label(
                title,
                18,
                OrganizerDashboard.TEXT,
                true
        );

        Label subtitleLabel = OrganizerDashboard.label(
                subtitle,
                11,
                OrganizerDashboard.MUTED,
                false
        );

        heading.getChildren().addAll(titleLabel, subtitleLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        TextField search = new TextField();
        search.setPromptText("Search...");
        search.setPrefWidth(220);
        search.setPrefHeight(34);
        search.setStyle(OrganizerDashboard.inputStyle());

        Button notification = new Button("◔");
        notification.setPrefSize(36, 36);
        notification.setCursor(Cursor.HAND);
        notification.setStyle(
                "-fx-background-color:" + OrganizerDashboard.CARD_2 + ";" +
                "-fx-text-fill:" + OrganizerDashboard.TEXT + ";" +
                "-fx-background-radius:9;"
        );
        notification.setOnAction(e -> sceneHolder.getDashboard().showNotificationView());

        Label avatar = OrganizerDashboard.label(
                "A",
                12,
                OrganizerDashboard.WHITE,
                true
        );

        HBox profile = new HBox(8, avatar);
        profile.setAlignment(Pos.CENTER);
        profile.setPrefSize(36, 36);
        profile.setStyle(
                "-fx-background-color:" + OrganizerDashboard.ORANGE + ";" +
                "-fx-background-radius:18;"
        );
        profile.setCursor(Cursor.HAND);
        profile.setOnMouseClicked(e -> sceneHolder.getDashboard().showProfileView());

        topBar.getChildren().addAll(
                heading,
                spacer,
                search,
                notification,
                profile
        );

        return topBar;
    }
}
