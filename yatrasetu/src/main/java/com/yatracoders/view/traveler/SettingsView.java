package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class SettingsView extends BorderPane {

    public SettingsView() {

        setStyle("-fx-background-color:#07130F;");

        VBox content = new VBox(18);

        content.setPadding(
                new Insets(30)
        );

        Label title =
                new Label("Settings");

        title.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        content.getChildren().addAll(
                title,
                setting(
                        "Account",
                        "Manage your personal information"
                ),
                setting(
                        "Privacy",
                        "Control profile and community visibility"
                ),
                setting(
                        "Notifications",
                        "Manage booking and travel notifications"
                ),
                setting(
                        "Security",
                        "Password and account security"
                ),
                setting(
                        "Payment Methods",
                        "Manage saved payment methods"
                ),
                setting(
                        "Theme",
                        "YatraSetu dark adventure theme"
                )
        );

        setCenter(content);
    }

    private HBox setting(
            String title,
            String description
    ) {

        HBox row = new HBox(20);

        row.setPadding(
                new Insets(18)
        );

        row.setStyle(
                "-fx-background-color:#0D2119;" +
                "-fx-background-radius:12;" +
                "-fx-border-color:#193B2C;" +
                "-fx-border-radius:12;"
        );

        VBox text = new VBox(5);

        Label name = new Label(title);

        name.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );

        Label desc = new Label(description);

        desc.setStyle(
                "-fx-text-fill:#8EA49A;" +
                "-fx-font-size:11px;"
        );

        text.getChildren().addAll(
                name,
                desc
        );

        Region spacer = new Region();
        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button edit =
                new Button("Manage");

        edit.setStyle(
                "-fx-background-color:#173A2A;" +
                "-fx-text-fill:#F4F7F3;" +
                "-fx-background-radius:8;"
        );

        row.getChildren().addAll(
                text,
                spacer,
                edit
        );

        return row;
    }
}