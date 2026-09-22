package com.yatracoders.view.traveler;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.NotificationController;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.Notification;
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

public class TravelerNotificationView {
    private Scene scene;
    private VBox listBox;
    private final NotificationController controller = new NotificationController();
    public Scene getTravelerNotificationViewScene(Runnable callback) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(key -> navigate(key, callback));
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Traveler", "Notification"));
        root.setTop(new TopBar().createTopBar(holder, "Notifications", "Your latest YatraSetu notifications."));
        VBox content = new VBox(14); content.setPadding(new Insets(24));
        content.getChildren().add(new Label("Notifications"));
        Label title = (Label) content.getChildren().get(0);
        title.setStyle("-fx-text-fill:" + Sidebar.WHITE + ";-fx-font-size:24px;-fx-font-weight:bold;");
        listBox = new VBox(10);
        ScrollPane scroll = new ScrollPane(listBox); scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color:transparent;-fx-background:transparent;");
        content.getChildren().add(scroll);
        root.setCenter(content);
        scene = new Scene(root, HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());
        loadNotifications();
        return scene;
    }
    private void loadNotifications() {
        listBox.getChildren().clear();
        LoggedInUser user = Login.getCurrentUser();
        if (user == null) { listBox.getChildren().add(label("Please login.", 13, Sidebar.MUTED)); return; }
        List<Notification> list = controller.getForUser(user.getUid());
        if (list.isEmpty()) { listBox.getChildren().add(label("No notifications yet.", 13, Sidebar.MUTED)); return; }
        for (Notification n : list) {
            VBox card = card();
            Label t = label(n.getTitle(), 15, Sidebar.WHITE);
            Label m = label(n.getMessage(), 12, Sidebar.TEXT);
            Label d = label(n.getCreatedAt() <= 0 ? "" : new SimpleDateFormat("dd MMM yyyy, hh:mm a").format(new Date(n.getCreatedAt())), 11, Sidebar.MUTED);
            card.getChildren().addAll(t,m,d);
            if ("SUPPORT_TICKET".equals(n.getType()) || "SUPPORT_TICKET_UPDATE".equals(n.getType()) || "SUPPORT_TICKET_STATUS".equals(n.getType())) {
                Button open = new Button("Open Support");
                open.setOnAction(e -> { controller.markRead(n.getNotificationId());
                    HomeStage.homeStage.setScene(new SupportView().getSupportViewScene(null)); });
                card.getChildren().add(open);
            }
            listBox.getChildren().add(card);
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
            case "Support" -> HomeStage.homeStage.setScene(new SupportView().getSupportViewScene(callback));
            case "Profile" -> HomeStage.homeStage.setScene(new TravelerProfileView().getTravelerProfileViewScene(callback));
            case "Notification" -> loadNotifications();
            case "Logout" -> Login.logout();
            default -> { }
        }
    }
    public void back(Runnable callback) { if (callback != null) callback.run(); }
    private VBox card() { VBox b=new VBox(8); b.setPadding(new Insets(16)); b.setStyle("-fx-background-color:"+Sidebar.CARD+";-fx-background-radius:12;-fx-border-color:"+Sidebar.BORDER+";-fx-border-radius:12;"); return b; }
    private Label label(String s,double size,String color){ Label l=new Label(s==null?"":s); l.setWrapText(true); l.setStyle("-fx-text-fill:"+color+";-fx-font-size:"+size+"px;"); return l; }
}
