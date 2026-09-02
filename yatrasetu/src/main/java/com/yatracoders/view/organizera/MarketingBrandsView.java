package com.yatracoders.view.organizera;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;

public class MarketingBrandsView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;

    private final Button marketingToggle =
            new Button("Marketing");

    private final Button brandsToggle =
            new Button("Brands & Partners");

    private final VBox scrollContent =
            new VBox(22);

    private final ScrollPane scrollPane =
            new ScrollPane();


    private void styleToggle(
            Button button,
            boolean active
    ) {
        button.setPrefSize(
                225,
                46
        );

        button.setMinSize(
                225,
                46
        );

        button.setMaxSize(
                225,
                46
        );

        button.setStyle(
                "-fx-background-color:" +
                (active
                        ? OrganizerDashboard.GREEN
                        : "transparent") +
                ";" +
                "-fx-text-fill:" +
                (active
                        ? "#243400"
                        : OrganizerDashboard.MUTED) +
                ";" +
                "-fx-background-radius:23;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:700;"
        );
    }

    private void showMarketing() {
        navigation.showMarketingView(scene);
    }

    private void showBrands() {
        navigation.showBrandsPartners(scene);
    }

    public void showBrandsSection() {
        showBrands();
    }

    public Scene getMarketingBrandsViewScene(Runnable callBackScene) {

        BorderPane root = new BorderPane();

        /*
        setMaxSize(
                Double.MAX_VALUE,
                Double.MAX_VALUE
        );
        */
    

        callBack = callBackScene;

        scrollContent.setFillWidth(true);

        

        scrollContent.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        HBox toggle =
                new HBox(
                        4,
                        marketingToggle,
                        brandsToggle
                );

        toggle.setAlignment(
                Pos.CENTER
        );

        toggle.setPadding(
                new Insets(5)
        );

        toggle.setPrefSize(
                480,
                58
        );

        toggle.setMinSize(
                480,
                58
        );

        toggle.setMaxSize(
                480,
                58
        );

        toggle.setStyle(
                "-fx-background-color:#252D2A;" +
                "-fx-background-radius:30;" +
                "-fx-border-color:#34403B;" +
                "-fx-border-radius:30;"
        );

        styleToggle(
                marketingToggle,
                true
        );

        styleToggle(
                brandsToggle,
                false
        );

        marketingToggle.setOnAction(
                e -> showMarketing()
        );

        brandsToggle.setOnAction(
                e -> showBrands()
        );

        HBox toggleWrapper =
                new HBox(toggle);

        toggleWrapper.setAlignment(
                Pos.CENTER
        );

        scrollContent.getChildren().add(
                toggleWrapper
        );

        scrollPane.setContent(
                scrollContent
        );

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setPannable(true);

        scrollPane.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-border-color:transparent;"
        );

        root.setCenter(
                scrollPane
        );

        showMarketing();
    
        OrganizerSidebar.SceneHolder sceneHolder =
                new OrganizerSidebar.SceneHolder();

        OrganizerSidebar sidebar =
                new OrganizerSidebar();

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Marketing & Brands"
                )
        );

        pageRoot.setCenter(
                root
        );

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        sceneHolder.setScene(
                scene
        );

        return scene;
    }
}
