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
                        1440,
                        900
                );

        stage.setTitle(
                "YatraSetu - Traveler"
        );

        stage.setScene(scene);

        stage.setMinWidth(1100);
        stage.setMinHeight(700);

        stage.show();
    }

}