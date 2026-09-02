package com.yatracoders.view.organizer;

import javafx.scene.Scene;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;

public class MarketingBrandsView {

    private BorderPane root;
    private Scene scene;

    private OrganizerDashboard dashboard;

    public void setDashboard(OrganizerDashboard dashboard) {
        this.dashboard = dashboard;
    }


    private final Button marketingToggle =
            new Button("Marketing");

    private final Button brandsToggle =
            new Button("Brands & Partners");

    private final VBox scrollContent =
            new VBox(22);

    private final ScrollPane scrollPane =
            new ScrollPane();

    private String initialSection = "marketing";

    public void setInitialSection(String section) {
        initialSection = section;
    }


    

    

    public Scene getMarketingBrandsViewScene(Runnable callBackScene) {

        root = new BorderPane();

        root.setMaxSize(
                Double.MAX_VALUE,
                Double.MAX_VALUE
        );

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

        if ("brands".equalsIgnoreCase(initialSection)) {
            showBrands();
        } else {
            showMarketing();
        }

        BorderPane pageRoot = new BorderPane();
        pageRoot.setStyle("-fx-background-color:" + OrganizerDashboard.BG + ";");

        Sidebar.SceneHolder sceneHolder =
                new Sidebar.SceneHolder(dashboard);

        pageRoot.setLeft(
                new Sidebar().createSidebar(
                        sceneHolder,
                        dashboard.getCurrentPage()
                )
        );

        // pageRoot.setTop(
        //         new TopBar().createTopBar(
        //                 sceneHolder,
        //                 "Marketing & Brands",
        //                 "Create campaigns, discover brands and manage marketing partnerships."
        //         )
        // );

        pageRoot.setCenter(OrganizerDashboard.verticalScroll(root));

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        return scene;
    }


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

        styleToggle(
                marketingToggle,
                true
        );

        styleToggle(
                brandsToggle,
                false
        );

        MarketingView view = new MarketingView();
        view.setDashboard(dashboard);
        replaceContent(view.getMarketingViewContentRoot());
    }

    private void showBrands() {

        styleToggle(
                marketingToggle,
                false
        );

        styleToggle(
                brandsToggle,
                true
        );

        BrandsPartnersView view = new BrandsPartnersView();
        view.setDashboard(dashboard);
        replaceContent(view.getBrandsPartnersViewContentRoot());
    }

    public void showBrandsSection() {
        showBrands();
    }

    private void replaceContent(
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
}
