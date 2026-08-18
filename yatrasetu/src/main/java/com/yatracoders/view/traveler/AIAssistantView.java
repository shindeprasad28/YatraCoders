package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AIAssistantView extends ScrollPane {

    private final VBox root = new VBox(22);

    public AIAssistantView() {

        // =====================================================
        // ROOT CONTENT
        // =====================================================

        root.setSpacing(22);

        root.setPadding(
                new Insets(5, 10, 40, 10)
        );

        root.setFillWidth(true);

        root.setStyle(
                "-fx-background-color:" +
                TravelerDashboard.BG + ";"
        );

        // =====================================================
        // HERO
        // =====================================================

        VBox hero = new VBox(12);

        hero.setPadding(
                new Insets(28)
        );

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

        // =====================================================
        // OPTIONS
        // =====================================================

        FlowPane options = new FlowPane();

        options.setHgap(15);
        options.setVgap(15);

        options.getChildren().addAll(
                option(
                        "Plan Trip",
                        "Build a complete itinerary"
                ),

                option(
                        "Find Trek",
                        "Discover nearby trails"
                ),

                option(
                        "Find Tour",
                        "Explore curated tours"
                ),

                option(
                        "Packing List",
                        "Get adventure essentials"
                ),

                option(
                        "Budget Planning",
                        "Plan within your budget"
                ),

                option(
                        "Recommendations",
                        "Personalized ideas"
                )
        );

        // =====================================================
        // CHAT INPUT
        // =====================================================

        TextArea chat =
                new TextArea();

        chat.setPromptText(
                "Example: Plan a 3-day monsoon trek near Mumbai..."
        );

        chat.setPrefRowCount(4);

        chat.setWrapText(true);

        chat.setMaxWidth(
                Double.MAX_VALUE
        );

        chat.setStyle(
                "-fx-control-inner-background:#0B241B;" +
                "-fx-text-fill:#F5F4EE;" +
                "-fx-prompt-text-fill:#71847B;" +
                "-fx-border-color:#164B38;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;"
        );

        // =====================================================
        // ASK BUTTON
        // =====================================================

        Button ask =
                TravelerDashboard.primaryButton(
                        "Ask YatraSetu AI  →"
                );

        // =====================================================
        // RESPONSE
        // =====================================================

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

        // =====================================================
        // EXTRA AI RESPONSES
        // =====================================================

        VBox response2 =
                new VBox(10);

        response2.setPadding(
                new Insets(22)
        );

        response2.setStyle(
                TravelerDashboard.cardStyle()
        );

        response2.getChildren().addAll(
                TravelerDashboard.label(
                        "TRAVEL TIP",
                        11,
                        TravelerDashboard.ORANGE_LIGHT,
                        true
                ),

                TravelerDashboard.label(
                        "For monsoon treks, carry a waterproof jacket, " +
                        "extra socks, a power bank and basic first-aid supplies.",
                        14,
                        TravelerDashboard.TEXT,
                        false
                )
        );

        VBox response3 =
                new VBox(10);

        response3.setPadding(
                new Insets(22)
        );

        response3.setStyle(
                TravelerDashboard.cardStyle()
        );

        response3.getChildren().addAll(
                TravelerDashboard.label(
                        "RECOMMENDED",
                        11,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),

                TravelerDashboard.label(
                        "If you prefer a relaxed trip, consider combining " +
                        "Lonavala sightseeing with the Rajmachi adventure.",
                        14,
                        TravelerDashboard.TEXT,
                        false
                )
        );

        // =====================================================
        // ADD EVERYTHING
        // =====================================================

        root.getChildren().addAll(
                hero,
                options,
                chat,
                ask,
                response,
                response2,
                response3
        );

        // =====================================================
        // SCROLL PANE
        // =====================================================

        setContent(root);

        setFitToWidth(true);

        setFitToHeight(false);

        setHbarPolicy(
                ScrollBarPolicy.NEVER
        );

        setVbarPolicy(
                ScrollBarPolicy.AS_NEEDED
        );

        setPannable(true);

        setMaxWidth(
                Double.MAX_VALUE
        );

        setMaxHeight(
                Double.MAX_VALUE
        );

        setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );
    }

    // =========================================================
    // AI OPTION CARD
    // =========================================================

    private VBox option(
            String title,
            String description
    ) {

        VBox box =
                new VBox(8);

        box.setPrefWidth(270);

        box.setMinHeight(90);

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