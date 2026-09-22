package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.dao.AIAssistantDao;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.service.GeminiService;
import com.yatracoders.service.TravelRecommendationService;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.application.Platform;
import javafx.concurrent.Task;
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

/**
 * Traveler-facing Gemini AI chat.
 *
 * Features:
 * - Real Gemini API responses
 * - Stateful multi-turn conversation using previous_interaction_id
 * - Firestore persistence of visible chat messages
 * - Traveler-specific chat session
 * - Quick prompts
 * - New Chat / reset session
 * - Non-blocking API calls so JavaFX UI remains responsive
 */
public class AIAssistantView {

    private Scene scene;
    private VBox messageContainer;
    private TextField inputField;
    private Label statusLabel;
    private Button sendButton;
    private Button newChatButton;

    private final GeminiService geminiService = new GeminiService();
    private final AIAssistantDao aiDao = new AIAssistantDao();
    private final TravelRecommendationService recommendationService = new TravelRecommendationService();

    private volatile String previousInteractionId = "";
    private volatile boolean requestInProgress = false;

    private static final String ORANGE = "#FF841D";
    private static final String GREEN = "#39E86A";
    private static final String RED = "#FF5C5C";

    // =========================================================
    // CURRENT USER
    // =========================================================

    private LoggedInUser getCurrentUser() {
        return Login.getCurrentUser();
    }

    private String getTravelerUid() {
        LoggedInUser user = getCurrentUser();
        return user == null || user.getUid() == null ? "" : user.getUid().trim();
    }

    private String getTravelerName() {
        LoggedInUser user = getCurrentUser();
        if (user == null || user.getDisplayName() == null || user.getDisplayName().trim().isEmpty()) {
            return "Traveler";
        }
        return user.getDisplayName().trim();
    }

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getAIAssistantViewScene(Runnable callBackScene) {

        Sidebar.SceneHolder sceneHolder = new Sidebar.SceneHolder();
        sceneHolder.setNavigator(key -> navigate(key, callBackScene));

        BorderPane pageRoot = new BorderPane();
        pageRoot.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        pageRoot.setLeft(
                new Sidebar().createSidebar(
                        sceneHolder,
                        "Traveler",
                        "AI Assistant"
                )
        );

        pageRoot.setTop(
                new TopBar().createTopBar(
                        sceneHolder,
                        "AI Assistant",
                        "Your personal Gemini travel planning assistant"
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

        scene = new Scene(
                pageRoot,
                HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
        );

        loadSavedConversation();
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

        statusLabel = new Label("● Connecting to Gemini...");
        statusLabel.setStyle(
                "-fx-text-fill:" + Sidebar.MUTED + ";" +
                "-fx-font-size:10px;"
        );

        titleBox.getChildren().addAll(title, statusLabel);

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        newChatButton = new Button("＋ New Chat");
        newChatButton.setStyle(secondaryButtonStyle());
        newChatButton.setOnAction(e -> startNewChat());

        header.getChildren().addAll(icon, titleBox, headerSpacer, newChatButton);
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

        root.getChildren().add(messages);

        HBox input = new HBox(10);
        input.setPadding(new Insets(12));

        inputField = new TextField();
        inputField.setPromptText("Ask Gemini about trips, budget, itinerary, safety...");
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

        sendButton = new Button("Send");
        sendButton.setStyle(primaryButtonStyle());
        sendButton.setOnAction(e -> sendMessage());

        input.getChildren().addAll(inputField, sendButton);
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

        Label subtitle = new Label("Ask Gemini to help you plan");
        subtitle.setStyle(
                "-fx-text-fill:" + Sidebar.MUTED + ";" +
                "-fx-font-size:10px;"
        );

        root.getChildren().addAll(title, subtitle);

        addQuickButton(root, "🗺 Plan a Trip", "Plan a trip for me");
        addQuickButton(root, "💰 Budget Planner", "Help me plan a trip under ₹5,000");
        addQuickButton(root, "🥾 Trek Suggestions", "Suggest beginner friendly treks in Maharashtra");
        addQuickButton(root, "📅 Build Itinerary", "Create a 2-day itinerary for Lonavala");
        addQuickButton(root, "👥 Group Trip", "Plan a trip for 6 travelers");
        addQuickButton(root, "🛡 Safety Tips", "Give me travel safety tips for a trek");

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

        Label heading = new Label("Tip");
        heading.setStyle(
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );

        Label text = new Label(
                "For better recommendations, include your destination, travel dates, group size, interests and budget."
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

        button.setOnMouseEntered(e -> button.setStyle(
                "-fx-background-color:" + Sidebar.CARD_2 + ";" +
                "-fx-text-fill:" + Sidebar.WHITE + ";" +
                "-fx-border-color:" + ORANGE + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-padding:11 12;" +
                "-fx-font-size:11px;" +
                "-fx-cursor:hand;"
        ));
        button.setOnMouseExited(e -> button.setStyle(
                "-fx-background-color:" + Sidebar.BG + ";" +
                "-fx-text-fill:" + Sidebar.WHITE + ";" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-padding:11 12;" +
                "-fx-font-size:11px;" +
                "-fx-cursor:hand;"
        ));

        button.setOnAction(e -> {
            if (!requestInProgress) {
                inputField.setText(prompt);
                sendMessage();
            }
        });

        parent.getChildren().add(button);
    }

    // =========================================================
    // LOAD / RESET
    // =========================================================

    private void loadSavedConversation() {
        String uid = getTravelerUid();
        if (uid.isBlank()) {
            setStatus("● Traveler session not available", RED);
            addAssistantMessage("Please log in again to use the YatraSetu AI Assistant.");
            return;
        }

        if (!geminiService.isConfigured()) {
            setStatus("● Gemini API key not configured", RED);
            addAssistantMessage(
                    "Gemini is not configured yet. Set GOOGLE_API_KEY or GEMINI_API_KEY and restart YatraSetu."
            );
            return;
        }

        Task<ConversationData> task = new Task<>() {
            @Override
            protected ConversationData call() {
                String interactionId = aiDao.getInteractionId(uid);
                java.util.List<AIAssistantDao.ChatEntry> history = aiDao.loadMessages(uid, 60);
                return new ConversationData(interactionId, history);
            }
        };

        task.setOnSucceeded(e -> {
            ConversationData data = task.getValue();
            previousInteractionId = data.interactionId == null ? "" : data.interactionId;
            messageContainer.getChildren().clear();

            if (data.history.isEmpty()) {
                addAssistantMessage(
                        "Hello " + getTravelerName() + "! 👋 I’m YatraSetu AI. I can help you discover trips, plan itineraries, estimate budgets, compare options and prepare a custom travel plan."
                );
                addAssistantMessage(
                        "Tell me your destination, dates, number of travelers and budget — or choose a quick action on the right."
                );
            } else {
                data.history.forEach(entry -> {
                    if ("user".equalsIgnoreCase(entry.getSender())) {
                        addUserMessage(entry.getText());
                    } else {
                        addAssistantMessage(entry.getText());
                    }
                });
            }

            setStatus("● Gemini ready", GREEN);
        });

        task.setOnFailed(e -> {
            setStatus("● Could not load chat", RED);
            if (messageContainer.getChildren().isEmpty()) {
                addAssistantMessage("Your AI chat is ready. Ask me anything about your next trip.");
            }
        });

        Thread thread = new Thread(task, "ai-history-loader");
        thread.setDaemon(true);
        thread.start();
    }

    private static class ConversationData {
        final String interactionId;
        final java.util.List<AIAssistantDao.ChatEntry> history;

        ConversationData(String interactionId, java.util.List<AIAssistantDao.ChatEntry> history) {
            this.interactionId = interactionId;
            this.history = history == null ? java.util.List.of() : history;
        }
    }

    private void startNewChat() {
        if (requestInProgress) return;

        String uid = getTravelerUid();
        if (uid.isBlank()) return;

        newChatButton.setDisable(true);
        setStatus("● Clearing chat...", Sidebar.MUTED);

        Task<Void> task = new Task<>() {
            @Override
            protected Void call() {
                aiDao.clearSession(uid);
                return null;
            }
        };

        task.setOnSucceeded(e -> {
            previousInteractionId = "";
            messageContainer.getChildren().clear();
            addAssistantMessage(
                    "New chat started. 👋 What would you like to plan today?"
            );
            setStatus("● Gemini ready", GREEN);
            newChatButton.setDisable(false);
        });

        task.setOnFailed(e -> {
            setStatus("● Could not reset chat", RED);
            newChatButton.setDisable(false);
        });

        Thread thread = new Thread(task, "ai-chat-reset");
        thread.setDaemon(true);
        thread.start();
    }

    // =========================================================
    // GEMINI MESSAGE FLOW
    // =========================================================

    private void sendMessage() {
        if (inputField == null || requestInProgress) return;

        String text = inputField.getText().trim();
        if (text.isEmpty()) return;

        if (!geminiService.isConfigured()) {
            addAssistantMessage("Gemini API is not configured. Set GOOGLE_API_KEY or GEMINI_API_KEY and restart the application.");
            return;
        }

        String uid = getTravelerUid();
        if (uid.isBlank()) {
            addAssistantMessage("Your traveler session has expired. Please log in again.");
            return;
        }

        addUserMessage(text);
        inputField.clear();
        setRequestState(true);
        setStatus("● Gemini is thinking...", ORANGE);

        // Save the traveler message exactly once, independently of Gemini response.
        Task<Void> saveUserTask = new Task<>() {
            @Override
            protected Void call() {
                aiDao.saveMessage(uid, "user", text);
                return null;
            }
        };
        Thread saveThread = new Thread(saveUserTask, "ai-user-message-save");
        saveThread.setDaemon(true);
        saveThread.start();

        final String interactionAtRequest = previousInteractionId;

        Task<GeminiService.GeminiResponse> task = new Task<>() {
            @Override
            protected GeminiService.GeminiResponse call() throws Exception {
                // Trip recommendation requests are grounded in the latest 10 published trips.
                if (isTripRecommendationRequest(text)) {
                    return recommendationService.getRecommendation(text, interactionAtRequest);
                }
                return geminiService.sendMessage(text, interactionAtRequest);
            }
        };

        task.setOnSucceeded(e -> {
            GeminiService.GeminiResponse response = task.getValue();
            if (response != null) {
                previousInteractionId = response.getInteractionId();
                aiDao.saveInteractionId(uid, previousInteractionId);
                aiDao.saveMessage(uid, "assistant", response.getText());
                addAssistantMessage(response.getText());
            }

            setRequestState(false);
            setStatus("● Gemini ready", GREEN);
        });

        task.setOnFailed(e -> {
            Throwable error = task.getException();
            addAssistantMessage(friendlyError(error));
            setRequestState(false);
            setStatus("● Gemini unavailable", RED);
        });

        Thread thread = new Thread(task, "gemini-chat-request");
        thread.setDaemon(true);
        thread.start();
    }

    private boolean isTripRecommendationRequest(String message) {
        if (message == null) return false;
        String text = message.toLowerCase().trim();
        return text.contains("suggest trip")
                || text.contains("suggest a trip")
                || text.contains("suggest me a trip")
                || text.contains("recommend trip")
                || text.contains("recommend a trip")
                || text.contains("recommend me a trip")
                || text.contains("find me a trip")
                || text.contains("find a trip")
                || text.contains("find trips")
                || text.contains("trip for me")
                || text.contains("best trip")
                || text.contains("which trip")
                || text.contains("what trip")
                || text.contains("available trip")
                || text.contains("available trips")
                || text.contains("trip recommendation")
                || text.contains("trip recommendations");
    }

    private String friendlyError(Throwable error) {
        if (error == null) {
            return "Gemini could not answer right now. Please try again.";
        }

        String message = error.getMessage();
        if (message == null || message.isBlank()) {
            return "Gemini could not answer right now. Please try again.";
        }

        String lower = message.toLowerCase();
        if (lower.contains("401") || lower.contains("403") || lower.contains("api key") || lower.contains("unauthorized")) {
            return "Gemini authentication failed. Please check your GOOGLE_API_KEY and its Gemini API restrictions.";
        }
        if (lower.contains("429") || lower.contains("quota") || lower.contains("rate")) {
            return "Gemini is temporarily rate-limited. Please wait a moment and try again.";
        }
        if (lower.contains("timed out") || lower.contains("timeout")) {
            return "Gemini took too long to respond. Please check your internet connection and try again.";
        }

        return "Gemini could not answer right now. " + message;
    }

    private void setRequestState(boolean busy) {
        requestInProgress = busy;
        if (sendButton != null) sendButton.setDisable(busy);
        if (inputField != null) inputField.setDisable(busy);
        if (newChatButton != null) newChatButton.setDisable(busy);
    }

    private void setStatus(String text, String color) {
        Platform.runLater(() -> {
            if (statusLabel != null) {
                statusLabel.setText(text);
                statusLabel.setStyle(
                        "-fx-text-fill:" + color + ";" +
                        "-fx-font-size:10px;"
                );
            }
        });
    }

    // =========================================================
    // MESSAGES
    // =========================================================

    private void addUserMessage(String text) {
        if (messageContainer == null) return;
        messageContainer.getChildren().add(createMessage("You", text, true));
    }

    private void addAssistantMessage(String text) {
        if (messageContainer == null) return;
        messageContainer.getChildren().add(createMessage("YatraSetu AI", text, false));
    }

    private HBox createMessage(String sender, String text, boolean mine) {

        HBox row = new HBox();
        row.setAlignment(mine ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);

        VBox bubble = new VBox(5);
        bubble.setPadding(new Insets(11));
        bubble.setMaxWidth(560);
        bubble.setStyle(
                "-fx-background-color:" + (mine ? ORANGE : Sidebar.BG) + ";" +
                "-fx-background-radius:12;"
        );

        Label senderLabel = new Label(sender);
        senderLabel.setStyle(
                "-fx-text-fill:" + (mine ? "white" : GREEN) + ";" +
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
    // STYLES
    // =========================================================

    private String primaryButtonStyle() {
        return "-fx-background-color:" + ORANGE + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-padding:10 18;" +
                "-fx-cursor:hand;";
    }

    private String secondaryButtonStyle() {
        return "-fx-background-color:" + Sidebar.BG + ";" +
                "-fx-text-fill:" + Sidebar.TEXT + ";" +
                "-fx-border-color:" + Sidebar.BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-padding:8 11;" +
                "-fx-font-size:10px;" +
                "-fx-cursor:hand;";
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(String key, Runnable callback) {
        switch (key) {
            case "Dashboard" -> HomeStage.homeStage.setScene(
                    new TravelerDashboard().getTravelerDashboardScene(callback)
            );
            case "Explore" -> HomeStage.homeStage.setScene(
                    new ExploreView().getExploreViewScene(callback)
            );
            case "My Bookings" -> HomeStage.homeStage.setScene(
                    new MyBookingsView().getMyBookingsViewScene(callback)
            );
            case "Marketplace" -> HomeStage.homeStage.setScene(
                    new MarketplaceView().getMarketplaceViewScene(callback)
            );
            case "Chat" -> HomeStage.homeStage.setScene(
                    new ChatView().getChatViewScene(callback)
            );
            case "Map" -> HomeStage.homeStage.setScene(
                    new MapView().getMapViewScene(callback)
            );
            case "AI Assistant" -> HomeStage.homeStage.setScene(
                    getAIAssistantViewScene(callback)
            );
            case "Support" -> HomeStage.homeStage.setScene(
                    new SupportView().getSupportViewScene(callback)
            );
            case "Profile" -> HomeStage.homeStage.setScene(
                    new TravelerProfileView().getTravelerProfileViewScene(callback)
            );
            case "Notification" -> HomeStage.homeStage.setScene(
                    new TravelerNotificationView().getTravelerNotificationViewScene(callback)
            );
            case "Logout" -> Login.logout();
            default -> System.out.println("Unknown Traveler navigation key: " + key);
        }
    }

    public void back(Runnable callBackScene) {
        if (callBackScene != null) callBackScene.run();
    }
}
