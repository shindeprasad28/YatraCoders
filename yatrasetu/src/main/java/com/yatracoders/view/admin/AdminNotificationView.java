package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.NotificationController;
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

public class AdminNotificationView {
    private Scene scene;
    private VBox listBox;
    private final NotificationController controller = new NotificationController();

    public Scene getAdminNotificationViewScene(Runnable callback) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(key -> navigate(key, callback));

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        root.setLeft(new Sidebar().createSidebar(holder, "Admin", "Notification"));
        root.setTop(new TopBar().createTopBar(holder, "Notifications", "Support and platform notifications."));

        VBox content = new VBox(14);
        content.setPadding(new Insets(22));
        content.getChildren().addAll(
            label("Admin Notifications", 24, Sidebar.WHITE, true),
            label("New support tickets are shown here automatically.", 12, Sidebar.MUTED, false)
        );
        listBox = new VBox(10);
        content.getChildren().add(listBox);
        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color:transparent;-fx-background:transparent;");
        root.setCenter(scroll);

        scene = new Scene(root, HomeStage.homeStage.getWidth(), HomeStage.homeStage.getHeight());
        load();
        return scene;
    }

    private void load() {
        listBox.getChildren().clear();
        List<Notification> list = controller.getForRole("ADMIN");
        if (list.isEmpty()) {
            listBox.getChildren().add(label("No notifications yet.", 13, Sidebar.MUTED, false));
            return;
        }

        for (Notification n : list) {
            VBox card = card();
            card.getChildren().addAll(
                label(n.getTitle(), 15, Sidebar.WHITE, true),
                label(n.getMessage(), 12, Sidebar.TEXT, false),
                label(n.getCreatedAt() <= 0 ? "" : new SimpleDateFormat("dd MMM yyyy, hh:mm a").format(new Date(n.getCreatedAt())), 11, Sidebar.MUTED, false)
            );

            if ("SUPPORT_TICKET".equals(n.getType()) && n.getReferenceId() != null && !n.getReferenceId().trim().isEmpty()) {
                Button open = button("Open Ticket");
                open.setOnAction(e -> {
                    controller.markRead(n.getNotificationId());
                    HomeStage.homeStage.setScene(
                        new AdminSupportManagementView(n.getReferenceId())
                            .getAdminSupportManagementViewScene(() -> HomeStage.homeStage.setScene(scene))
                    );
                });
                card.getChildren().add(open);
            }

            listBox.getChildren().add(card);
        }
    }

    private void navigate(String key,Runnable callback) {
        if(HomeStage.homeStage==null) return;
        switch(key) {
            case "Dashboard" -> HomeStage.homeStage.setScene(new AdminDashboard().getAdminDashboardScene(callback));
            case "Travel Chat Controlls" -> HomeStage.homeStage.setScene(new AdminTravelerChatManagementView().getAdminTravelerChatControlScene(callback));
            case "Support/Tickets", "Support/Ticekts" -> HomeStage.homeStage.setScene(new AdminSupportManagementView().getAdminSupportManagementViewScene(callback));
            case "Analytics" -> HomeStage.homeStage.setScene(new AdminAnalyticsView().getAdminAnalyticsViewScene(callback));
            case "About Us" -> HomeStage.homeStage.setScene(new AboutUsView().getAboutUsViewScene(callback));
            case "Notification" -> load();
            case "Profile" -> HomeStage.homeStage.setScene(new AdminProfileView().getAdminProfileViewScene(callback));
            case "Logout" -> Login.logout();
            default -> { }
        }
    }

    public void back(Runnable callback){if(callback!=null)callback.run();}
    private VBox card(){VBox b=new VBox(8);b.setPadding(new Insets(16));b.setStyle("-fx-background-color:"+Sidebar.CARD+";-fx-border-color:"+Sidebar.BORDER+";-fx-border-radius:12;-fx-background-radius:12;");return b;}
    private Label label(String s,double z,String c,boolean b){Label l=new Label(s==null?"":s);l.setWrapText(true);l.setStyle("-fx-text-fill:"+c+";-fx-font-size:"+z+"px;"+(b?"-fx-font-weight:bold;":""));return l;}
    private Button button(String s){Button b=new Button(s);b.setStyle("-fx-background-color:"+Sidebar.ORANGE+";-fx-text-fill:white;-fx-background-radius:8;-fx-padding:9 14;-fx-font-weight:bold;");return b;}
}
