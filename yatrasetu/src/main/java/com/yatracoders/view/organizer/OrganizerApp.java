package com.yatracoders.view.organizer;

import javafx.application.Application;
import javafx.stage.Stage;

public class OrganizerApp extends Application {

    public static Stage homeStage;

    @Override
    public void start(Stage stage) {

        homeStage = stage;

        OrganizerDashboard dashboard =
                new OrganizerDashboard();

        dashboard.showHome();

        homeStage.setTitle(
                "YatraCoders - Organizer Dashboard"
        );

        homeStage.setMinWidth(1100);
        homeStage.setMinHeight(700);
        homeStage.show();
    }
}
