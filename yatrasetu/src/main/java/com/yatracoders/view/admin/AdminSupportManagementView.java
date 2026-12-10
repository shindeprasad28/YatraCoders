package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.SupportTicketController;
import com.yatracoders.model.SupportTicket;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class AdminSupportManagementView {
    private final String ticketIdToOpen;
    private Scene scene;
    private ListView<String> listView;
    private VBox detailBox;
    private List<SupportTicket> tickets;
    private final SupportTicketController controller = new SupportTicketController();
    private SupportTicket selected;

    public AdminSupportManagementView() {
        this(null);
    }

    public AdminSupportManagementView(String ticketIdToOpen) {
        this.ticketIdToOpen = ticketIdToOpen;
    }

    public Scene getAdminSupportManagementViewScene(Runnable callback) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(key -> navigate(key, callback));

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Admin", "Support/Tickets"));
        root.setTop(new TopBar().createTopBar(holder, "Support Management", "Manage user support tickets."));

        HBox content = new HBox(14);
        content.setPadding(new Insets(20));

        VBox left = new VBox(10);
        left.setPrefWidth(420);
        listView = new ListView<>();
        listView.setPrefHeight(700);
        listView.getSelectionModel().selectedIndexProperty().addListener((obs, o, n) -> {
            int i = n == null ? -1 : n.intValue();
            if (i >= 0 && tickets != null && i < tickets.size()) {
                selected = tickets.get(i);
                renderDetail();
            }
        });
        left.getChildren().addAll(label("Support Tickets", 20, Sidebar.WHITE, true), listView);

        detailBox = new VBox(12);
        detailBox.setPadding(new Insets(18));
        detailBox.setStyle(cardStyle());
        ScrollPane right = new ScrollPane(detailBox);
        right.setFitToWidth(true);

        content.getChildren().addAll(left, right);
        HBox.setHgrow(right, Priority.ALWAYS);
        root.setCenter(content);

        scene = new Scene(root, HomeStage.homeStage.getWidth(), HomeStage.homeStage.getHeight());
        loadTickets();

        return scene;
    }

    private void loadTickets() {
        tickets = controller.getAllTickets();
        listView.getItems().clear();
        for (SupportTicket t : tickets) {
            listView.getItems().add(
                    safe(t.getTicketId()) + " | " +
                            safe(t.getStatus(), "OPEN") + " | " +
                            safe(t.getRequesterName(), "User"));
        }
        if (ticketIdToOpen != null && !ticketIdToOpen.trim().isEmpty()) {
            for (int i = 0; i < tickets.size(); i++) {
                if (ticketIdToOpen.equals(tickets.get(i).getTicketId())) {
                    listView.getSelectionModel().select(i);
                    break;
                }
            }
        } else if (!tickets.isEmpty()) {
            listView.getSelectionModel().select(0);
        } else {
            renderEmpty();
        }
    }

    private void renderDetail() {
        detailBox.getChildren().clear();
        if (selected == null) {
            renderEmpty();
            return;
        }

        detailBox.getChildren().addAll(
                label("Support Ticket", 22, Sidebar.WHITE, true),
                row("Ticket ID", selected.getTicketId()),
                row("Requester", selected.getRequesterName()),
                row("Email", selected.getRequesterEmail()),
                row("Role", selected.getRequesterRole()),
                row("Category", selected.getCategory()),
                row("Priority", selected.getPriority()),
                row("Status", selected.getStatus()),
                row("Created", date(selected.getCreatedAt())),
                new Separator(),
                label("Subject", 14, Sidebar.MUTED, true),
                label(selected.getSubject(), 15, Sidebar.WHITE, true),
                label("Description", 14, Sidebar.MUTED, true),
                label(selected.getDescription(), 13, Sidebar.TEXT, false));

        if (!safe(selected.getAdminReply()).isBlank()) {
            detailBox.getChildren().addAll(
                    new Separator(),
                    label("Latest Admin Reply", 14, Sidebar.MUTED, true),
                    label(selected.getAdminReply(), 13, Sidebar.TEXT, false));
        }

        detailBox.getChildren().add(new Separator());
        ComboBox<String> status = new ComboBox<>();
        status.getItems().addAll("OPEN", "IN_PROGRESS", "WAITING_FOR_USER", "RESOLVED", "CLOSED");
        status.setValue(safe(selected.getStatus(), "OPEN"));

        Button update = button("Update Status");
        update.setOnAction(e -> {
            String adminUid = Login.getCurrentUser() == null ? "" : Login.getCurrentUser().getUid();
            if (controller.updateStatus(selected, adminUid, status.getValue())) {
                info("Updated", "Ticket status updated.");
                loadTickets();
            } else
                info("Error", "Could not update ticket.");
        });

        TextArea reply = new TextArea();
        reply.setPromptText("Write your reply to the requester...");
        reply.setPrefRowCount(5);
        reply.setWrapText(true);

        Button send = button("Send Reply");
        send.setOnAction(e -> {
            String text = reply.getText() == null ? "" : reply.getText().trim();
            if (text.isEmpty()) {
                info("Reply", "Please enter a reply.");
                return;
            }
            String adminUid = Login.getCurrentUser() == null ? "" : Login.getCurrentUser().getUid();
            String adminName = Login.getCurrentUser() == null ? "Admin"
                    : safe(Login.getCurrentUser().getDisplayName(), "Admin");
            if (controller.replyToTicket(selected, adminUid, adminName, text, status.getValue())) {
                info("Reply Sent", "Requester has been notified.");
                reply.clear();
                loadTickets();
            } else
                info("Error", "Reply could not be saved.");
        });

        detailBox.getChildren().addAll(
                label("Status", 13, Sidebar.MUTED, true),
                status,
                update,
                label("Reply", 13, Sidebar.MUTED, true),
                reply,
                send);
    }

    private void renderEmpty() {
        detailBox.getChildren().clear();
        detailBox.getChildren().add(label("No support ticket selected.", 15, Sidebar.MUTED, false));
    }

    private void navigate(String key, Runnable callback) {
        if (HomeStage.homeStage == null)
            return;
        switch (key) {
            case "Dashboard" -> HomeStage.homeStage.setScene(new AdminDashboard().getAdminDashboardScene(callback));
            case "Support/Tickets", "Support/Ticekts" -> {
            }
            case "Travel Chat Controlls" -> HomeStage.homeStage
                    .setScene(new AdminTravelerChatManagementView().getAdminTravelerChatControlScene(callback));
            case "Analytics" ->
                HomeStage.homeStage.setScene(new AdminAnalyticsView().getAdminAnalyticsViewScene(callback));
            case "About Us" ->
                HomeStage.homeStage.setScene(new AboutUsView().getAboutUsViewScene(callback));
            case "Notification" ->
                HomeStage.homeStage.setScene(new AdminNotificationView().getAdminNotificationViewScene(callback));
            case "Profile" -> HomeStage.homeStage.setScene(new AdminProfileView().getAdminProfileViewScene(callback));
            case "Logout" -> Login.logout();
            default -> {
            }
        }
    }

    public void back(Runnable callback) {
        if (callback != null)
            callback.run();
    }

    private VBox card() {
        VBox v = new VBox();
        v.setPadding(new Insets(16));
        v.setStyle(cardStyle());
        return v;
    }

    private String cardStyle() {
        return "-fx-background-color:" + Sidebar.CARD + ";-fx-border-color:" + Sidebar.BORDER
                + ";-fx-border-radius:12;-fx-background-radius:12;";
    }

    private Label label(String t, double s, String c, boolean b) {
        Label l = new Label(t == null ? "" : t);
        l.setWrapText(true);
        l.setStyle("-fx-text-fill:" + c + ";-fx-font-size:" + s + "px;" + (b ? "-fx-font-weight:bold;" : ""));
        return l;
    }

    private HBox row(String a, String b) {
        return new HBox(12, label(a + ":", 12, Sidebar.MUTED, true), label(safe(b), 12, Sidebar.WHITE, false));
    }

    private Button button(String t) {
        Button b = new Button(t);
        b.setStyle("-fx-background-color:" + Sidebar.ORANGE
                + ";-fx-text-fill:white;-fx-background-radius:8;-fx-padding:9 14;-fx-font-weight:bold;");
        return b;
    }

    private void info(String t, String m) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(t);
        a.setHeaderText(null);
        a.setContentText(m);
        a.showAndWait();
    }

    private String safe(String s) {
        return s == null ? "" : s.trim();
    }

    private String safe(String s, String f) {
        return safe(s).isEmpty() ? f : safe(s);
    }

    private String date(long x) {
        return x <= 0 ? "-" : new SimpleDateFormat("dd MMM yyyy, hh:mm a").format(new Date(x));
    }
}
