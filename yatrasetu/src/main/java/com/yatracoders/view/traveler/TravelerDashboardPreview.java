package com.yatracoders.view.traveler;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TravelerDashboardPreview extends Application {

    @Override
    public void start(Stage stage) {

        TravelerDashboard dashboard =
                new TravelerDashboard();

        Scene scene =
                new Scene(
                        dashboard,
                        stage.getWidth(),
                        stage.getHeight()
                );

        stage.setTitle(
                "YatraSetu - Traveler"
        );

        stage.setScene(scene);
        stage.setMaximized(true);

        stage.show();
    }

}