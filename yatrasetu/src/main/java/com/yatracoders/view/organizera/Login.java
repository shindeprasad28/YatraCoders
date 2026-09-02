package com.yatracoders.view.organizera;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Login extends Application {

    public static Stage homeStage;

    private Scene loginScene;

    @Override
    public void start(Stage stage) {

        homeStage = stage;

        OrganizerHomeView homeView =
                new OrganizerHomeView();

        loginScene =
                homeView.getHomePageScene(
                        null
                );

        homeStage.setScene(
                loginScene
        );

        homeStage.setTitle(
                "YatraSetu - Organizer"
        );

        homeStage.setMinWidth(1100);
        homeStage.setMinHeight(700);

        homeStage.show();
    }

    public static void main(String[] args) {

        Application.launch(
                Login.class,
                args
        );
    }
}
