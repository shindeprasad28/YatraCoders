package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.SupportTicketController;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.SupportTicket;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.List;
public class SupportView {
    private Scene scene;
    private VBox ticketsBox;
    private TextField subjectField;
    private ComboBox<String> categoryBox;
    private ComboBox<String> priorityBox;
    private TextArea descriptionArea;
    private final SupportTicketController ticketController = new SupportTicketController();

    public Scene getSupportViewScene(Runnable callback) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(key -> navigate(key, callback));

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Traveler", "Support"));
        root.setTop(new TopBar().createTopBar(holder, "Support", "Create and track your YatraSetu support requests."));

        VBox content = new VBox(16);
        content.setPadding(new Insets(24));

        VBox form = card();
        subjectField = field("Subject");
        categoryBox = new ComboBox<>();
        categoryBox.getItems().addAll("General", "Account", "Payment", "Booking", "Technical", "Safety", "Other");
        categoryBox.setValue("General");
        priorityBox = new ComboBox<>();
        priorityBox.getItems().addAll("LOW", "NORMAL", "HIGH", "URGENT");
        priorityBox.setValue("NORMAL");
        descriptionArea = new TextArea();
        descriptionArea.setPromptText("Describe your issue in detail...");
        descriptionArea.setPrefRowCount(5);
        descriptionArea.setWrapText(true);

        Button submit = primaryButton("Submit Support Ticket");
        submit.setOnAction(e -> submitTicket());

        form.getChildren().addAll(
            label("Raise a Support Ticket", 22, Sidebar.WHITE, true),
            label("Your ticket will be visible to the YatraSetu Admin Support team.", 12, Sidebar.MUTED, false),
            label("Subject", 11, Sidebar.MUTED, true), subjectField,
            label("Category", 11, Sidebar.MUTED, true), categoryBox,
            label("Priority", 11, Sidebar.MUTED, true), priorityBox,
            label("Description", 11, Sidebar.MUTED, true), descriptionArea,
            submit
        );

        VBox requests = card();
        requests.getChildren().addAll(
            label("My Support Requests", 20, Sidebar.WHITE, true),
            label("Your submitted tickets are loaded from Firestore.", 12, Sidebar.MUTED, false)
        );
        ticketsBox = new VBox(10);
        requests.getChildren().add(ticketsBox);

        content.getChildren().addAll(form, requests);
        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background-color:transparent;-fx-background:transparent;");
        root.setCenter(scroll);

        scene = new Scene(root, HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());
        loadTickets();
        return scene;
    }

    private void submitTicket() {
        LoggedInUser user = Login.getCurrentUser();
        if (user == null) {
            info("Login Required", "Please login before raising a support ticket.");
            return;
        }
        String subject = subjectField.getText() == null ? "" : subjectField.getText().trim();
        String description = descriptionArea.getText() == null ? "" : descriptionArea.getText().trim();
        if (subject.isEmpty() || description.isEmpty()) {
            info("Missing Details", "Please enter subject and description.");
            return;
        }

        SupportTicket ticket = new SupportTicket();
        ticket.setTicketId("YS-SUP-" + System.currentTimeMillis());
        ticket.setRequesterUid(user.getUid());
        ticket.setRequesterName(safe(user.getDisplayName(), "User"));
        ticket.setRequesterEmail(safe(user.getEmail(), ""));
        ticket.setRequesterRole(user.getRole() == null ? "TRAVELER" : user.getRole().name());
        ticket.setSubject(subject);
        ticket.setCategory(categoryBox.getValue());
        ticket.setPriority(priorityBox.getValue());
        ticket.setDescription(description);
        ticket.setStatus("OPEN");
        ticket.setAdminReply("");
        ticket.setAssignedAdminUid("");

        if (!ticketController.createTicket(ticket)) {
            info("Ticket Failed", "Support ticket could not be saved to Firestore.");
            return;
        }

        subjectField.clear();
        descriptionArea.clear();
        categoryBox.setValue("General");
        priorityBox.setValue("NORMAL");
        loadTickets();
        info("Ticket Created", "Your support ticket " + ticket.getTicketId() + " has been created.");
    }

    private void loadTickets() {
        ticketsBox.getChildren().clear();
        LoggedInUser user = Login.getCurrentUser();
        if (user == null) return;
        List<SupportTicket> list = ticketController.getTicketsByUser(user.getUid());
        if (list.isEmpty()) {
            ticketsBox.getChildren().add(label("No support tickets yet.", 13, Sidebar.MUTED, false));
            return;
        }
        for (SupportTicket t : list) {
            VBox box = card();
            box.getChildren().addAll(
                label(safe(t.getSubject(), "Support Ticket"), 15, Sidebar.WHITE, true),
                label(t.getTicketId() + "  •  " + safe(t.getStatus(), "OPEN"), 11, Sidebar.GREEN_BRIGHT, true),
                label("Category: " + safe(t.getCategory(), "General") + "   Priority: " + safe(t.getPriority(), "NORMAL"), 11, Sidebar.MUTED, false),
                label(safe(t.getDescription(), ""), 12, Sidebar.TEXT, false),
                label(t.getAdminReply() == null || t.getAdminReply().isBlank() ? "Awaiting admin response." : "Admin: " + t.getAdminReply(), 12, Sidebar.WHITE, false)
            );
            ticketsBox.getChildren().add(box);
        }
    }

    private void navigate(String key, Runnable callback) {
        if (HomeStage.homeStage == null) return;
        switch (key) {
            case "Dashboard" -> HomeStage.homeStage.setScene(new TravelerDashboard().getTravelerDashboardScene(callback));
            case "Explore" -> HomeStage.homeStage.setScene(new ExploreView().getExploreViewScene(callback));
            case "My Bookings" -> HomeStage.homeStage.setScene(new MyBookingsView().getMyBookingsViewScene(callback));
            case "Marketplace" -> HomeStage.homeStage.setScene(new MarketplaceView().getMarketplaceViewScene(callback));
            case "Chat" -> HomeStage.homeStage.setScene(new ChatView().getChatViewScene(callback));
            case "Map" -> HomeStage.homeStage.setScene(new MapView().getMapViewScene(callback));
            case "AI Assistant" -> HomeStage.homeStage.setScene(new AIAssistantView().getAIAssistantViewScene(callback));
            case "Profile" -> HomeStage.homeStage.setScene(new TravelerProfileView().getTravelerProfileViewScene(callback));
            case "Notification" -> HomeStage.homeStage.setScene(new TravelerNotificationView().getTravelerNotificationViewScene(callback));
            case "Support" -> { }
            case "Logout" -> Login.logout();
            default -> { }
        }
    }

    public void back(Runnable callback) { if (callback != null) callback.run(); }

    private VBox card() {
        VBox b = new VBox(10);
        b.setPadding(new Insets(18));
        b.setStyle("-fx-background-color:" + Sidebar.CARD + ";-fx-background-radius:14;-fx-border-color:" + Sidebar.BORDER + ";-fx-border-radius:14;");
        return b;
    }
    private Label label(String text, double size, String color, boolean bold) {
        Label l = new Label(text == null ? "" : text);
        l.setWrapText(true);
        l.setStyle("-fx-text-fill:" + color + ";-fx-font-size:" + size + "px;" + (bold ? "-fx-font-weight:bold;" : ""));
        return l;
    }
    private TextField field(String prompt) {
        TextField f = new TextField();
        f.setPromptText(prompt);
        f.setPrefHeight(40);
        f.setStyle("-fx-background-color:" + Sidebar.CARD_2 + ";-fx-text-fill:" + Sidebar.WHITE + ";-fx-prompt-text-fill:" + Sidebar.MUTED + ";-fx-border-color:" + Sidebar.BORDER + ";-fx-border-radius:8;-fx-background-radius:8;");
        return f;
    }
    private Button primaryButton(String text) {
        Button b = new Button(text);
        b.setStyle("-fx-background-color:" + Sidebar.ORANGE + ";-fx-text-fill:white;-fx-background-radius:9;-fx-padding:10 16;-fx-font-weight:bold;");
        return b;
    }
    private void info(String title, String message) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title); a.setHeaderText(null); a.setContentText(message); a.showAndWait();
    }
    private String safe(String s, String fallback) { return s == null || s.trim().isEmpty() ? fallback : s.trim(); }
}
