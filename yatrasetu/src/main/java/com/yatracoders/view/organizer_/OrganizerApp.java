package com.yatracoders.view.organizer_;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class OrganizerApp extends Application {

    @Override
    public void start(Stage stage) {

        OrganizerDashboard dashboard =
                new OrganizerDashboard();

        Scene scene =
                new Scene(
                        dashboard,
                        1400,
                        850
                );

        stage.setTitle("YatraCoders - Organizer Dashboard");
        stage.setScene(scene);
        stage.setMinWidth(1100);
        stage.setMinHeight(700);
        stage.show();
    }

}