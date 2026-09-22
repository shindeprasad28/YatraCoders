package com.yatracoders.view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HomeStage extends Application {

    public static Stage homeStage;

    @Override
    public void start(Stage stage) {
        homeStage = stage;

        // Use the same Stage for Login and all other screens.
        Login.homeStage = stage;

        stage.setTitle("YatraSetu — Let's Explore Together");
        stage.setMaximized(true);
        stage.setResizable(true);

        stage.setScene(createHomeScene());
        stage.show();
    }

    private Scene createHomeScene() {
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color:#04140F;");

        Image backgroundImage = new Image(
                HomeStage.class.getResourceAsStream(
                        "/assets/images/yatrasetu-home-screen.png"
                )
        );

        ImageView background = new ImageView(backgroundImage);
        background.setPreserveRatio(false);
        background.setSmooth(true);
        background.fitWidthProperty().bind(root.widthProperty());
        background.fitHeightProperty().bind(root.heightProperty());

        // Transparent clickable button placed over the Get Started area
        // already present in the background design.
        Button startButton = new Button();
        startButton.setText("");
        startButton.setFocusTraversable(false);
        startButton.setCursor(javafx.scene.Cursor.HAND);
        startButton.setPrefSize(300, 70);
        startButton.setMinSize(300, 70);
        startButton.setMaxSize(300, 70);
        startButton.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-border-color:transparent;" +
                "-fx-background-radius:40;" +
                "-fx-border-radius:40;" +
                "-fx-cursor:hand;"
        );

        // The CTA is positioned responsively below the middle of the screen.
        startButton.translateYProperty().bind(
                root.heightProperty().multiply(0.285)
        );

        // Optional keyboard support.
        root.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case ENTER:
                case SPACE:
                    Login.showLoginScene();
                    break;
                default:
                    break;
            }
        });

        startButton.setOnAction(event -> Login.showLoginScene());

        root.getChildren().addAll(background, startButton);

        StackPane.setAlignment(startButton, Pos.CENTER);

        Scene scene = new Scene(root);
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case ENTER:
                case SPACE:
                    Login.showLoginScene();
                    break;
                default:
                    break;
            }
        });

        return scene;
    }
}
