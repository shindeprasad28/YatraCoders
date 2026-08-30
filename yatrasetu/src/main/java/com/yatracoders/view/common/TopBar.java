package com.yatracoders.view.common;

import com.yatracoders.view.Login;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.shape.Circle;

/** Compact shared top bar. */
public class TopBar {

    // Shared traveler profile image used by the top-right profile button.
    // It is intentionally kept here so TopBar does not depend on traveler views.
    private static Image profileImage;

    public static void setProfileImage(Image image) {
        profileImage = image;
    }

    public static Image getProfileImage() {
        return profileImage;
    }

    public HBox createTopBar(
            Sidebar.SceneHolder sceneHolder,
            String title,
            String subtitle
    ) {

        HBox top = new HBox(12);
        top.setAlignment(Pos.CENTER_LEFT);
        top.setPadding(new Insets(18, 28, 14, 28));
        top.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        Label heading = new Label(title);
        heading.setStyle(
                "-fx-text-fill:" + Sidebar.WHITE + ";" +
                "-fx-font-size:23px;" +
                "-fx-font-weight:bold;"
        );

        Label sub = new Label(subtitle);
        sub.setStyle(
                "-fx-text-fill:" + Sidebar.MUTED + ";" +
                "-fx-font-size:12px;"
        );

        HBox left = new HBox(12, heading, sub);
        left.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Notification button: bell only.
        Button notification = new Button("🔔");
        notification.setTooltip(new Tooltip("Notification"));
        notification.setStyle(buttonStyle());
        notification.setOnAction(e -> sceneHolder.navigate("Notification"));

        // Profile button: selected profile photo only.
        Button profile = createProfileButton();
        profile.setTooltip(new Tooltip("Profile"));
       profile.setOnAction(e -> Login.openCurrentUserProfile());

        top.getChildren().addAll(left, spacer, notification, profile);
        return top;
    }

    private Button createProfileButton() {
        Button button = new Button();

        if (profileImage != null) {
            ImageView imageView = new ImageView(profileImage);
            imageView.setFitWidth(34);
            imageView.setFitHeight(34);
            imageView.setPreserveRatio(false);

            Circle clip = new Circle(17, 17, 17);
            imageView.setClip(clip);

            button.setGraphic(imageView);
        } else {
            // No default/random image. The button stays as a clean profile circle.
            Label emptyProfile = new Label("○");
            emptyProfile.setStyle(
                    "-fx-text-fill:" + Sidebar.WHITE + ";" +
                    "-fx-font-size:22px;"
            );
            button.setGraphic(emptyProfile);
        }

        button.setStyle(buttonStyle() + "-fx-padding:2;");
        button.setMinWidth(38);
        button.setMinHeight(38);
        button.setPrefWidth(38);
        button.setPrefHeight(38);
        return button;
    }

    private String buttonStyle() {
        return "-fx-background-color:" + Sidebar.CARD +
                ";-fx-text-fill:" + Sidebar.WHITE +
                ";-fx-background-radius:10;" +
                "-fx-border-color:" + Sidebar.BORDER +
                ";-fx-border-radius:10;" +
                "-fx-min-width:38;-fx-min-height:34;";
    }
}
