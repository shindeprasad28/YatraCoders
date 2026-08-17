package com.yatracoders.view.partner;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PartnerApp extends Application {

    @Override
    public void start(Stage stage) {

        PartnerDashboard dashboard =
                new PartnerDashboard();

        Scene scene = new Scene(
                dashboard,
                1400,
                850
        );

        stage.setTitle(
                "YatraSetu - Partner Dashboard"
        );

        stage.setScene(scene);
        stage.show();
    }
}