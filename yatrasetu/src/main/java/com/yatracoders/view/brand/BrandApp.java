package com.yatracoders.view.brand;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BrandApp extends Application {

    @Override
    public void start(Stage stage) {

        BrandDashboard dashboard =
                new BrandDashboard();

        Scene scene = new Scene(
                dashboard,
                1400,
                850
        );

        stage.setTitle(
                "YatraSetu - Brand Dashboard"
        );

        stage.setScene(scene);
        stage.show();
    }
}