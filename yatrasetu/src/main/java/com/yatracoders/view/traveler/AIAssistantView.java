package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AIAssistantView extends BorderPane {

    public AIAssistantView() {

        setStyle("-fx-background-color:#07130F;");

        VBox content = new VBox(20);

        content.setPadding(
                new Insets(30)
        );

        Label title =
                new Label("YatraSetu AI Assistant");

        title.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Your intelligent travel planning companion."
                );

        subtitle.setStyle(
                "-fx-text-fill:#8EA49A;"
        );

        FlowPane actions =
                new FlowPane(12, 12);

        actions.getChildren().addAll(
                action("✦ Plan a Trip"),
                action("🥾 Find a Trek"),
                action("🗺 Create Itinerary"),
                action("🎒 Packing List"),
                action("₹ Budget Planning")
        );

        TextArea chat =
                new TextArea();

        chat.setEditable(false);
        chat.setWrapText(true);
        chat.setPrefHeight(350);

        chat.setText(
                "YatraSetu AI\n\n" +
                "Hello! I'm your travel assistant.\n\n" +
                "Try asking:\n" +
                "• Plan a weekend trek near Pune\n" +
                "• Suggest a monsoon adventure\n" +
                "• Create a 3-day itinerary\n"
        );

        chat.setStyle(
                "-fx-control-inner-background:#0D2119;" +
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:14px;"
        );

        HBox input = new HBox(10);

        TextField question =
                new TextField();

        question.setPromptText(
                "Ask YatraSetu AI anything..."
        );

        HBox.setHgrow(
                question,
                Priority.ALWAYS
        );

        Button send =
                new Button("Send");

        send.setStyle(
                "-fx-background-color:#30E36B;" +
                "-fx-text-fill:#06120D;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;"
        );

        input.getChildren().addAll(
                question,
                send
        );

        content.getChildren().addAll(
                title,
                subtitle,
                actions,
                chat,
                input
        );

        setCenter(content);
    }

    private Button action(String text) {

        Button button =
                new Button(text);

        button.setPrefHeight(42);

        button.setStyle(
                "-fx-background-color:#102A20;" +
                "-fx-text-fill:#F4F7F3;" +
                "-fx-border-color:#1C4935;" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;"
        );

        return button;
    }
}