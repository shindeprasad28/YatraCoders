package com.yatracoders.view.traveler;

import com.yatracoders.view.traveler.TravelerDashboard;
import com.yatracoders.view.traveler.TravelerSidebar;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class TravelerDashboardPreview extends Application {

    private static final int WIDTH = 1440;
    private static final int HEIGHT = 900;

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#07130F;");

        TravelerSidebar sidebar =
                new TravelerSidebar(key -> showPage(root, key));

        root.setLeft(sidebar);
        root.setCenter(new TravelerDashboard());

        Scene scene = new Scene(root, WIDTH, HEIGHT);

        stage.setTitle("YatraSetu • Traveler");
        stage.setScene(scene);
        stage.setMinWidth(1100);
        stage.setMinHeight(700);
        stage.show();
    }

    private void showPage(BorderPane root, String page) {

        switch (page) {

            case "dashboard":
                root.setCenter(new TravelerDashboard());
                break;

            case "explore":
                root.setCenter(new ExploreView());
                break;

            case "bookings":
                root.setCenter(new MyBookingsView());
                break;

            case "marketplace":
                root.setCenter(new MarketplaceView());
                break;

            case "community":
                root.setCenter(new CommunityView());
                break;

            case "ai":
                root.setCenter(new AIAssistantView());
                break;

            case "settings":
                root.setCenter(new SettingsView());
                break;

            case "support":
                root.setCenter(new SupportView());
                break;

            default:
                root.setCenter(new TravelerDashboard());
        }
    }
}