package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;

public class MarketingBrandsView {

    private Scene scene;
    private Runnable callBack;


    private static BorderPane viewRoot =
            new BorderPane();
private static boolean built = false;

    private static Button marketingToggle =
            new Button("Marketing");

    private static Button brandsToggle =
            new Button("Brands & Partners");

    private static VBox scrollContent =
            new VBox(22);

    private static ScrollPane scrollPane =
            new ScrollPane();

    

    

    private static void styleToggle(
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

    private static void showMarketing() {

        styleToggle(
                marketingToggle,
                true
        );

        styleToggle(
                brandsToggle,
                false
        );

        Login.homeStage.setScene(
                new MarketingView().getMarketingViewScene(() -> Login.homeStage.setScene(scene))
        );
    }

    private static void showBrands() {

        styleToggle(
                marketingToggle,
                false
        );

        styleToggle(
                brandsToggle,
                true
        );

        Login.homeStage.setScene(
                new BrandsPartnersView().getBrandsPartnersViewScene(() -> Login.homeStage.setScene(scene))
        );
    }

    public static void showBrandsSection() {
        showBrands();
    }

    private static void replaceContent(
            javafx.scene.Node content
    ) {
        if (scrollContent.getChildren().size() == 1) {
            scrollContent.getChildren().add(
                    content
            );
        } else {
            scrollContent.getChildren().set(
                    1,
                    content
            );
        }
    }

    public Scene getMarketingBrandsViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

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

        viewRoot.setCenter(
                scrollPane
        );

        showMarketing();

            viewRoot.setMaxSize(
                Double.MAX_VALUE,
                Double.MAX_VALUE
        );
built = true;
        }
BorderPane root =
                new BorderPane();

        root.setLeft(
                OrganizerSidebar.createSidebar()
        );

        OrganizerSidebar.setActivePage(
                "Marketing & Brands"
        );

        root.setCenter(
                viewRoot
        );

        root.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        scene =
                new Scene(
                        root,
                        1400,
                        850
                );

        return scene;
    
    
    }


    private void back() {
        if (callBack != null) {
            callBack.run();
        }
    }

}
