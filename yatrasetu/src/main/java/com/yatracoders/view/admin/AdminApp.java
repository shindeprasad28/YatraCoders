package com.yatracoders.view.admin;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AdminApp extends Application {

    @Override
    public void start(Stage stage) {
        AdminDashboard dashboard = new AdminDashboard();

        Scene scene = new Scene(dashboard, 1500, 900);

        stage.setTitle("YatraSetu • Admin Workspace");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
