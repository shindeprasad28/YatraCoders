package com.yatracoders.view.organizerF;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Login extends Application {

    public static Stage homeStage;
    private Scene homePageScene;

    @Override
    public void start(Stage stage) {

        homeStage = stage;

        homePageScene =
                new OrganizerHomeView().getHomePageScene(null);

        homeStage.setScene(
                homePageScene
        );

        homeStage.setTitle(
                "YatraSetu - Organizer"
        );

        homeStage.setMinWidth(1100);
        homeStage.setMinHeight(700);

        homeStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
