package com.yatracoders.view.traveler;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class AIAssistantView {

    private Scene scene;
    private VBox messageContainer;
    private TextField inputField;

    private static final String ORANGE = "#FF841D";
    private static final String GREEN = "#39E86A";

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getAIAssistantViewScene(Runnable callBackScene) {

        Sidebar.SceneHolder sceneHolder = new Sidebar.SceneHolder();
        sceneHolder.setNavigator(key -> navigate(key, callBackScene));

        BorderPane pageRoot = new BorderPane();
        pageRoot.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        Sidebar sidebar = new Sidebar();
        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Traveler",
                        "AI Assistant"
                )
        );

        TopBar topBar = new TopBar();
        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "AI Assistant",
                        "Your personal travel planning assistant"
                )
        );

        HBox main = new HBox(16);
        main.setPadding(new Insets(20));
        main.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        VBox chatCard = createChatCard();
        HBox.setHgrow(chatCard, Priority.ALWAYS);

        VBox suggestions = createSuggestionsPanel();
        suggestions.setPrefWidth(300);
        suggestions.setMinWidth(280);

        main.getChildren().addAll(chatCard, suggestions);
        pageRoot.setCenter(main);

        scene = new Scene(pageRoot, 1400, 850);
        return scene;
    }

    // =========================================================
    // CHAT CARD
    // =========================================================

    private VBox createChatCard() {

        VBox root = new VBox();
        root.setStyle(
                "-fx-background-color:" + Sidebar.CARD + ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:16;"
        );

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(16));

        Label icon = new Label("✦");
        icon.setPrefSize(38, 38);
        icon.setAlignment(Pos.CENTER);
        icon.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-background-radius:19;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;"
        );

        VBox titleBox = new VBox(3);

        Label title = new Label("YatraSetu AI Assistant");
        title.setStyle(
                "-fx-text-fill:" + Sidebar.WHITE + ";" +
                "-fx-font-size:17px;" +
                "-fx-font-weight:bold;"
        );

        Label status = new Label("● Ready to help with your journey");
        status.setStyle(
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-font-size:10px;"
        );

        titleBox.getChildren().addAll(title, status);
        header.getChildren().addAll(icon, titleBox);

        root.getChildren().add(header);

        messageContainer = new VBox(12);
        messageContainer.setPadding(new Insets(18));

        ScrollPane messages = new ScrollPane(messageContainer);
        messages.setFitToWidth(true);
        messages.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        messages.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        messages.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";" +
                "-fx-background:" + Sidebar.BG + ";"
        );
        VBox.setVgrow(messages, Priority.ALWAYS);

        addAssistantMessage(
                "Hello Aniket! 👋 I can help you discover trips, plan an itinerary, estimate a budget, compare travel options and prepare a custom trip request."
        );

        addAssistantMessage(
                "Try a quick option on the right, or type something like: “Plan a 2-day trek near Lonavala under ₹3,000.”"
        );

        root.getChildren().add(messages);

        HBox input = new HBox(10);
        input.setPadding(new Insets(12));

        inputField = new TextField();
        inputField.setPromptText("Ask about trips, budget, itinerary, safety...");
        inputField.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";" +
                "-fx-text-fill:" + Sidebar.WHITE + ";" +
                "-fx-prompt-text-fill:" + Sidebar.MUTED + ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-padding:10;"
        );
        HBox.setHgrow(inputField, Priority.ALWAYS);
        inputField.setOnAction(e -> sendMessage());

        Button send = new Button("Send");
        send.setStyle(
                "-fx-background-color:" + ORANGE + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-padding:10 18;" +
                "-fx-cursor:hand;"
        );
        send.setOnAction(e -> sendMessage());

        input.getChildren().addAll(inputField, send);
        root.getChildren().add(input);

        return root;
    }

    // =========================================================
    // SUGGESTIONS
    // =========================================================

    private VBox createSuggestionsPanel() {

        VBox root = new VBox(12);
        root.setPadding(new Insets(18));
        root.setStyle(
                "-fx-background-color:" + Sidebar.CARD + ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:16;"
        );

        Label title = new Label("Quick Assistance");
        title.setStyle(
                "-fx-text-fill:" + Sidebar.WHITE + ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle = new Label("Choose what you want to plan");
        subtitle.setStyle(
                "-fx-text-fill:" + Sidebar.MUTED + ";" +
                "-fx-font-size:10px;"
        );

        root.getChildren().addAll(title, subtitle);

        addQuickButton(root, "🗺 Plan a Trip", "Plan a trip for me");
        addQuickButton(root, "💰 Budget Planner", "Help me plan a trip under ₹5,000");
        addQuickButton(root, "🥾 Trek Suggestions", "Suggest beginner friendly treks");
        addQuickButton(root, "📅 Build Itinerary", "Create a 2-day itinerary for Lonavala");
        addQuickButton(root, "👥 Group Trip", "Plan a trip for 6 travelers");
        addQuickButton(root, "🛡 Safety Tips", "Give me travel safety tips");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        VBox suggestionCard = new VBox(7);
        suggestionCard.setPadding(new Insets(14));
        suggestionCard.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:12;"
        );

        Label heading = new Label("Current suggestion");
        heading.setStyle(
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );

        Label text = new Label(
                "Rajmachi Night Trek\n2 Days • Moderate\nFrom ₹1,499/person"
        );
        text.setStyle(
                "-fx-text-fill:" + Sidebar.TEXT + ";" +
                "-fx-font-size:11px;"
        );
        text.setWrapText(true);

        suggestionCard.getChildren().addAll(heading, text);
        root.getChildren().addAll(spacer, suggestionCard);

        return root;
    }

    private void addQuickButton(VBox parent, String text, String prompt) {

        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";" +
                "-fx-text-fill:" + Sidebar.WHITE + ";" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-padding:11 12;" +
                "-fx-font-size:11px;" +
                "-fx-cursor:hand;"
        );

        button.setOnAction(e -> {
            inputField.setText(prompt);
            sendMessage();
        });

        parent.getChildren().add(button);
    }

    // =========================================================
    // MESSAGES
    // =========================================================

    private void sendMessage() {

        if (inputField == null) {
            return;
        }

        String text = inputField.getText().trim();

        if (text.isEmpty()) {
            return;
        }

        addUserMessage(text);
        inputField.clear();
        addAssistantMessage(generateDemoResponse(text));
    }

    private void addUserMessage(String text) {
        messageContainer.getChildren().add(
                createMessage("You", text, true)
        );
    }

    private void addAssistantMessage(String text) {
        messageContainer.getChildren().add(
                createMessage("YatraSetu AI", text, false)
        );
    }

    private HBox createMessage(String sender, String text, boolean mine) {

        HBox row = new HBox();
        row.setAlignment(mine ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);

        VBox bubble = new VBox(5);
        bubble.setPadding(new Insets(11));
        bubble.setMaxWidth(560);
        bubble.setStyle(
                "-fx-background-color:" +
                        (mine ? ORANGE : Sidebar.BG) + ";" +
                        "-fx-background-radius:12;"
        );

        Label senderLabel = new Label(sender);
        senderLabel.setStyle(
                "-fx-text-fill:" +
                        (mine ? "white" : GREEN) + ";" +
                        "-fx-font-size:9px;" +
                        "-fx-font-weight:bold;"
        );

        Label message = new Label(text);
        message.setWrapText(true);
        message.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:12px;"
        );

        bubble.getChildren().addAll(senderLabel, message);
        row.getChildren().add(bubble);
        return row;
    }

    // =========================================================
    // DEMO RESPONSE ENGINE
    // =========================================================

    private String generateDemoResponse(String input) {

        String query = input.toLowerCase();

        if (query.contains("budget") || query.contains("₹")) {
            return "For a budget-focused trip, I can help compare transport, stay, food and activity costs. For example, a 2-day Maharashtra adventure can be planned around ₹3,000–₹5,000 per person depending on travel and accommodation. You can then open Explore to check available trips.";
        }

        if (query.contains("trek") || query.contains("hiking")) {
            return "For trekking, Rajmachi, Lohagad and nearby Sahyadri routes are good starting points. Tell me your preferred difficulty, number of travelers and budget and I can prepare a trip plan.";
        }

        if (query.contains("itinerary") || query.contains("plan")) {
            return "Here is a sample 2-day plan: Day 1 — travel to the destination, check-in, local exploration and evening activity. Day 2 — morning trek/activity, breakfast, checkout and return. Tell me the destination and I will tailor the plan.";
        }

        if (query.contains("safety")) {
            return "For a safe trip: verify the organizer, keep emergency contacts available, follow trek instructions, carry required medication/personal essentials, check weather before departure and avoid sharing sensitive payment information in public chats.";
        }

        if (query.contains("group") || query.contains("traveler")) {
            return "For a group trip, I can help with group size, transport, accommodation, activities and approximate per-person cost. Tell me the number of travelers, destination and preferred dates.";
        }

        return "I can help you with trip discovery, custom trip planning, budgets, itineraries, group travel and safety. Tell me your destination, dates, number of travelers and approximate budget for a more useful recommendation.";
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(String key, Runnable callback) {

        switch (key) {

            case "Dashboard":
                Login.homeStage.setScene(
                        new TravelerDashboard().getTravelerDashboardScene(callback)
                );
                break;

            case "Explore":
                Login.homeStage.setScene(
                        new ExploreView().getExploreViewScene(callback)
                );
                break;

            case "My Bookings":
                Login.homeStage.setScene(
                        new MyBookingsView().getMyBookingsViewScene(callback)
                );
                break;

            case "Marketplace":
                Login.homeStage.setScene(
                        new MarketplaceView().getMarketplaceViewScene(callback)
                );
                break;

            case "Chat":
                Login.homeStage.setScene(
                        new ChatView().getChatViewScene(callback)
                );
                break;

            case "Map":
                Login.homeStage.setScene(
                        new MapView().getMapViewScene(callback)
                );
                break;

            case "AI Assistant":
                Login.homeStage.setScene(
                        getAIAssistantViewScene(callback)
                );
                break;

            case "Support":
                Login.homeStage.setScene(
                        new SupportView().getSupportViewScene(callback)
                );
                break;

            case "Profile":
                Login.homeStage.setScene(
                        new TravelerProfileView().getTravelerProfileViewScene(callback)
                );
                break;

            case "Notification":
                Login.homeStage.setScene(
                        new TravelerNotificationView().getTravelerNotificationViewScene(callback)
                );
                break;

            case "Logout":
                 Login.logout();

                break;

            default:
                break;
        }
    }

    public void back(Runnable callBackScene) {
        if (callBackScene != null) {
            callBackScene.run();
        }
    }
}
