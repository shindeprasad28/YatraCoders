package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AIAssistantView extends VBox {

    public AIAssistantView() {

        setSpacing(22);
        setPadding(new Insets(5, 0, 30, 0));

        VBox hero = new VBox(12);

        hero.setPadding(new Insets(28));

        hero.setStyle(
                TravelerDashboard.cardStyle()
        );

        hero.getChildren().addAll(
                TravelerDashboard.label(
                        "✦ AI TRAVEL ASSISTANT",
                        12,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),
                TravelerDashboard.label(
                        "Plan your next adventure.",
                        29,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Tell us what kind of journey you want and we'll help you build it.",
                        14,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        FlowPane options = new FlowPane();

        options.setHgap(15);
        options.setVgap(15);

        options.getChildren().addAll(
                option("Plan Trip", "Build a complete itinerary"),
                option("Find Trek", "Discover nearby trails"),
                option("Find Tour", "Explore curated tours"),
                option("Packing List", "Get adventure essentials"),
                option("Budget Planning", "Plan within your budget"),
                option("Recommendations", "Personalized ideas")
        );

        TextArea chat =
                new TextArea();

        chat.setPromptText(
                "Example: Plan a 3-day monsoon trek near Mumbai..."
        );

        chat.setPrefRowCount(4);

        chat.setStyle(
                "-fx-control-inner-background:#0B241B;" +
                "-fx-text-fill:#F5F4EE;" +
                "-fx-prompt-text-fill:#71847B;" +
                "-fx-border-color:#164B38;"
        );

        Button ask =
                TravelerDashboard.primaryButton(
                        "Ask YatraSetu AI  →"
                );

        VBox response =
                new VBox(10);

        response.setPadding(
                new Insets(22)
        );

        response.setStyle(
                TravelerDashboard.cardStyle()
        );

        response.getChildren().addAll(
                TravelerDashboard.label(
                        "MOCK AI RESPONSE",
                        11,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),
                TravelerDashboard.label(
                        "Try the Rajmachi + Lonavala trail. " +
                        "A 3-day plan would include the night trek, " +
                        "local food experiences and a relaxed return day.",
                        14,
                        TravelerDashboard.TEXT,
                        false
                )
        );

        getChildren().addAll(
                hero,
                options,
                chat,
                ask,
                response
        );
    }

    private VBox option(
            String title,
            String description
    ) {

        VBox box = new VBox(8);

        box.setPrefWidth(270);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                TravelerDashboard.cardStyle()
        );

        box.getChildren().addAll(
                TravelerDashboard.label(
                        title,
                        16,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        description,
                        12,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        return box;
    }
}