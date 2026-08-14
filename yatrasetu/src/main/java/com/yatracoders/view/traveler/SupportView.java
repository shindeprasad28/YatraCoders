package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class SupportView extends BorderPane {

    public SupportView() {

        setStyle("-fx-background-color:#07130F;");

        VBox content = new VBox(20);

        content.setPadding(
                new Insets(30)
        );

        Label title =
                new Label("Help & Support");

        title.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "We're here to help with your YatraSetu journey."
                );

        subtitle.setStyle(
                "-fx-text-fill:#8EA49A;"
        );

        VBox ticket = new VBox(12);

        ticket.setPadding(
                new Insets(20)
        );

        ticket.setStyle(
                "-fx-background-color:#0D2119;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#193B2C;" +
                "-fx-border-radius:14;"
        );

        Label heading =
                new Label("Create Support Request");

        heading.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        ComboBox<String> category =
                new ComboBox<>();

        category.getItems().addAll(
                "Booking",
                "Payment",
                "Custom Trip",
                "Marketplace",
                "Community",
                "Other"
        );

        category.setPromptText("Select category");

        TextArea issue =
                new TextArea();

        issue.setPromptText(
                "Describe your issue..."
        );

        issue.setPrefRowCount(6);

        Button submit =
                new Button("Submit Request");

        submit.setStyle(
                "-fx-background-color:#F28B35;" +
                "-fx-text-fill:#1A1008;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;"
        );

        ticket.getChildren().addAll(
                heading,
                category,
                issue,
                submit
        );

        content.getChildren().addAll(
                title,
                subtitle,
                ticket
        );

        setCenter(content);
    }
}