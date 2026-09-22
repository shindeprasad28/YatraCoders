package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;

import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AdminOthersManagementView {
    public Scene getAdminOthersManagementViewScene(Runnable back) {
        Sidebar.SceneHolder h = new Sidebar.SceneHolder();
        h.setNavigator(k -> {
            if ("Dashboard".equals(k))
                back.run();
        });
        BorderPane r = new BorderPane();
        r.setStyle("-fx-background-color:" + Sidebar.BG + ";");
        r.setLeft(new Sidebar().createSidebar(h, "Admin", "Others"));
        r.setTop(new TopBar().createTopBar(h, "Others", "Manage platform content"));
        VBox b = new VBox(18);
        b.setPadding(new Insets(28));
        Label t = new Label("Others Management");
        t.setStyle("-fx-text-fill:" + Sidebar.WHITE + ";-fx-font-size:24px;-fx-font-weight:bold;");
        b.getChildren().addAll(t, card("Trips", "Review and manage organizer trips."),
                card("Partner Services", "Review partner services."),
                card("Brand Products", "Review marketplace products."));
        r.setCenter(b);
        return new Scene(r, HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());
    }

    private VBox card(String a, String d) {
        VBox v = new VBox(6);
        v.setPadding(new Insets(18));
        v.setStyle("-fx-background-color:" + Sidebar.CARD + ";-fx-border-color:" + Sidebar.BORDER
                + ";-fx-border-radius:10;-fx-background-radius:10;");
        Label x = new Label(a), y = new Label(d);
        x.setStyle("-fx-text-fill:" + Sidebar.WHITE + ";-fx-font-size:18px;-fx-font-weight:bold;");
        y.setStyle("-fx-text-fill:" + Sidebar.TEXT + ";");
        v.getChildren().addAll(x, y);
        return v;
    }
}
