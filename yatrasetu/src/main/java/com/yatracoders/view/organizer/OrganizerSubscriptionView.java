package com.yatracoders.view.organizer;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class OrganizerSubscriptionView {

    private Scene scene;

    public Scene getOrganizerSubscriptionViewScene(Runnable callBackScene) {

        Sidebar.SceneHolder sceneHolder = new Sidebar.SceneHolder();
        sceneHolder.setNavigator(this::navigate);

        BorderPane pageRoot = new BorderPane();
        pageRoot.setStyle("-fx-background-color:" + Sidebar.BG + ";");

        pageRoot.setLeft(new Sidebar().createSidebar(sceneHolder, "Organizer", "Subscription"));
        pageRoot.setTop(new TopBar().createTopBar(sceneHolder, "Subscription",
                "Organizer plan, usage and billing information"));

        ScrollPane scroll = new ScrollPane(createContent());
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(false);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setPannable(true);
        scroll.setStyle("-fx-background-color:transparent;-fx-background:transparent;-fx-border-color:transparent;");
        pageRoot.setCenter(scroll);

        scene = new Scene(pageRoot, 1400, 850);
        return scene;
    }

    private VBox createContent() {
        VBox content = new VBox(18);
        content.setPadding(new Insets(24, 28, 40, 28));
        content.setFillWidth(true);
        content.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        content.getChildren().addAll(
                label("Subscription", 25, Sidebar.WHITE, true),
                label("Organizer plan, usage and billing information", 12, Sidebar.MUTED, false),
                section("CURRENT PLAN",
                        new String[] { "Plan: Professional Organizer", "Status: Active", "Renewal: 30 Sep 2026",
                                "Monthly fee: ₹999" }),
                section("PLAN BENEFITS", new String[] { "Unlimited active trips", "Priority support",
                        "Advanced trip analytics", "Custom-trip management tools" }));
        HBox actions = new HBox(10);
        Button refresh = actionButton("Refresh Data");
        refresh.setOnAction(e -> System.out.println("Refreshing Subscription data..."));
        Button back = actionButton("Back to Dashboard");
        back.setOnAction(e -> navigate("Dashboard"));
        actions.getChildren().addAll(refresh, back);
        content.getChildren().add(actions);
        return content;
    }

    private VBox section(String heading, String[] items) {
        VBox box = card();
        box.getChildren().add(label(heading, 11, Sidebar.MUTED, true));
        for (String item : items) {
            HBox row = new HBox(12);
            row.setAlignment(Pos.CENTER_LEFT);
            row.setPadding(new Insets(11));
            row.setStyle("-fx-background-color:" + Sidebar.BG + ";-fx-background-radius:10;-fx-border-color:"
                    + Sidebar.BORDER + ";-fx-border-radius:10;");
            Label value = label(item, 13, Sidebar.WHITE, false);
            value.setWrapText(true);
            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);
            Label status = label("●", 11, "#39E86A", true);
            row.getChildren().addAll(value, spacer, status);
            box.getChildren().add(row);
        }
        return box;
    }

    private VBox card() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(18));
        box.setMaxWidth(Double.MAX_VALUE);
        box.setStyle("-fx-background-color:" + Sidebar.CARD + ";-fx-background-radius:16;-fx-border-color:"
                + Sidebar.BORDER + ";-fx-border-radius:16;");
        return box;
    }

    private Button actionButton(String text) {
        Button button = new Button(text);
        button.setPrefHeight(42);
        button.setStyle("-fx-background-color:" + Sidebar.ORANGE
                + ";-fx-text-fill:white;-fx-font-weight:bold;-fx-background-radius:10;-fx-padding:8 16;-fx-cursor:hand;");
        return button;
    }

    private Label label(String text, double size, String color, boolean bold) {
        Label label = new Label(text);
        label.setWrapText(true);
        label.setStyle("-fx-text-fill:" + color + ";-fx-font-size:" + size + "px;-fx-font-weight:"
                + (bold ? "bold" : "normal") + ";");
        return label;
    }

    private void navigate(String key) {
        switch (key) {
            case "Dashboard":
                Login.homeStage.setScene(
                        new OrganizerDashboard(key).getOrganizerDashboardScene(() -> Login.homeStage.setScene(scene)));
                break;
            case "Trips":
                Login.homeStage.setScene(
                        new OrganizerTripsView().getOrganizerTripsViewScene(() -> Login.homeStage.setScene(scene)));
                break;
            case "Chat":
                Login.homeStage.setScene(
                        new OrganizerChatView().getOrganizerChatViewScene(() -> Login.homeStage.setScene(scene)));
                break;
            case "Subscription":
                Login.homeStage.setScene(new OrganizerSubscriptionView()
                        .getOrganizerSubscriptionViewScene(() -> Login.homeStage.setScene(scene)));
                break;

            
            case "Explore Services & Brands":
                Login.homeStage.setScene(new OrganizerExploreServices_Brands()
                        .getExploreViewScene(()-> Login.homeStage.setScene(scene)));
                break;            
            case "Profile":
                Login.homeStage.setScene(
                        new OrganizerProfileView().getOrganizerProfileViewScene(() -> Login.homeStage.setScene(scene)));
                break;
            case "Notification":
                Login.homeStage.setScene(new OrganizerNotificationView()
                        .getOrganizerNotificationViewScene(() -> Login.homeStage.setScene(scene)));
                break;
           
            case "Support":
                Login.homeStage.setScene(
                        new OrganizerSupportView().getSupportViewScene(() -> Login.homeStage.setScene(scene)));
                break;
            case "Logout":
                 Login.logout();

                break;
            default:
                break;
        }
    }

    public void back(Runnable callBackScene) {
        if (callBackScene != null)
            callBackScene.run();
    }
}
