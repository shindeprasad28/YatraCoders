package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

public class MarketingView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;


    private static final String BORDER = "#26372E";
    private static final String GREEN = OrganizerDashboard.GREEN;
    private static final String ORANGE = OrganizerDashboard.ORANGE;
    private static final String TEXT = OrganizerDashboard.TEXT;
    private static final String MUTED = OrganizerDashboard.MUTED;
    

    

    private static VBox cardBox() {
        VBox box = OrganizerDashboard.card();

        box.setSpacing(10);
        box.setMaxWidth(Double.MAX_VALUE);

        return box;
    }

    private static VBox metric(
            String label,
            String value,
            String delta
    ) {
        VBox box = cardBox();

        ImageView metricIcon = smallIcon("analytics.png");

        box.getChildren().addAll(
                metricIcon,
                OrganizerDashboard.label(
                        label,
                        10,
                        MUTED,
                        true
                ),
                OrganizerDashboard.label(
                        value,
                        23,
                        TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        delta,
                        10,
                        GREEN,
                        true
                )
        );

        return box;
    }
    private static VBox creative(
            String name,
            String role,
            String price,
            String initials
    ) {
        StackPane visual =
                imageCard(
                        creativeImage(name),
                        360,
                        230
                );

        visual.setPrefHeight(230);
        visual.setMinHeight(230);
        visual.setMaxHeight(230);

        visual.setMaxWidth(Double.MAX_VALUE);
        GridPane.setHgrow(visual, Priority.ALWAYS);

        VBox overlay = new VBox(6);
        overlay.setPadding(new Insets(12));

        HBox top = new HBox();

        Region topSpacer = new Region();
        HBox.setHgrow(
                topSpacer,
                Priority.ALWAYS
        );

        Label rating =
                OrganizerDashboard.label(
                        "★ 4.9",
                        10,
                        TEXT,
                        true
                );

        rating.setStyle(
                "-fx-background-color:rgba(0,0,0,.68);" +
                "-fx-background-radius:8;" +
                "-fx-padding:6 8;"
        );

        top.getChildren().addAll(
                topSpacer,
                rating
        );

        Region middle = new Region();
        VBox.setVgrow(
                middle,
                Priority.ALWAYS
        );

        HBox identity = new HBox(10);
        identity.setAlignment(Pos.CENTER_LEFT);

        Label avatar =
                OrganizerDashboard.label(
                        initials,
                        11,
                        TEXT,
                        true
                );

        avatar.setAlignment(Pos.CENTER);
        avatar.setPrefSize(42, 42);
        avatar.setMinSize(42, 42);

        avatar.setStyle(
                "-fx-background-color:#16231D;" +
                "-fx-background-radius:21;" +
                "-fx-border-color:#FF7E14;" +
                "-fx-border-radius:21;"
        );

        VBox details = new VBox(
                2,
                OrganizerDashboard.label(
                        name + " ✓",
                        16,
                        TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        role,
                        9,
                        "#D4D9D5",
                        true
                )
        );

        identity.getChildren().addAll(
                avatar,
                details
        );

        HBox bottom = new HBox(8);
        bottom.setAlignment(Pos.CENTER_LEFT);

        Region bottomSpacer = new Region();
        HBox.setHgrow(bottomSpacer, Priority.ALWAYS);

        Button viewProfile =
                OrganizerDashboard.outlineButton("View Profile");

        viewProfile.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new FreelancerProfileView().getFreelancerProfileViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        Button message =
                OrganizerDashboard.outlineButton("Message");

        message.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new OrganizerChatsView().getOrganizerChatsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        Button hire = OrganizerDashboard.primaryButton("Hire Now");

        bottom.getChildren().addAll(
                viewProfile,
                message,
                bottomSpacer,
                hire
        );

        overlay.getChildren().addAll(
                top,
                middle,
                identity,
                bottom
        );

        visual.getChildren().add(overlay);

        VBox profile = new VBox(visual);
        profile.setMaxWidth(Double.MAX_VALUE);

        addHoverEffect(profile);

        return profile;
    }

    private static VBox compactMarketplaceInfo() {
        VBox box = cardBox();

        box.setPrefHeight(230);
        box.setMinHeight(230);
        box.setMaxHeight(230);

        HBox iconRow = new HBox();

        Label icon = OrganizerDashboard.label(
                "✦",
                22,
                GREEN,
                true
        );

        iconRow.getChildren().add(icon);

        box.getChildren().addAll(
                iconRow,
                OrganizerDashboard.label(
                        "Find Your Next Creative",
                        17,
                        TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        "Connect with photographers, designers, editors and travel content professionals.",
                        11,
                        MUTED,
                        false
                ),
                OrganizerDashboard.label(
                        "Verified professionals • Flexible pricing • Direct chat",
                        10,
                        GREEN,
                        true
                )
        );

        addHoverEffect(box);

        return box;
    }

    private static VBox browseCreatives() {
        VBox box = cardBox();

        box.setAlignment(Pos.CENTER);
        box.setPrefHeight(230);
        box.setMinHeight(230);
        box.setMaxHeight(230);
        box.setMaxWidth(Double.MAX_VALUE);

        box.getChildren().addAll(
                OrganizerDashboard.label(
                        "＋",
                        30,
                        GREEN,
                        true
                ),
                OrganizerDashboard.label(
                        "Browse 240+ More",
                        16,
                        TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        "Filter by destination expertise, equipment or price range.",
                        10,
                        MUTED,
                        false
                )
        );

        return box;
    }

    private static Button smallPill(
            String text,
            boolean active
    ) {
        Button button = new Button(text);

        button.setStyle(
                "-fx-background-color:" +
                (active ? GREEN : "transparent") +
                ";" +
                "-fx-text-fill:" +
                (active ? "#263500" : MUTED) +
                ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" +
                (active ? GREEN : BORDER) +
                ";" +
                "-fx-border-radius:18;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:700;"
        );

        return button;
    }
    private static void addHoverEffect(Region node) {
        javafx.scene.effect.DropShadow glow =
                new javafx.scene.effect.DropShadow();

        glow.setRadius(26);
        glow.setSpread(0.20);
        glow.setColor(Color.rgb(141, 186, 24, 0.72));

        node.setOnMouseEntered(e -> {
            node.setScaleX(1.035);
            node.setScaleY(1.035);
            node.setEffect(glow);
            node.setStyle(
                    "-fx-border-color:#8DBA18;" +
                    "-fx-border-width:1px;" +
                    "-fx-border-radius:12px;" +
                    "-fx-background-radius:12px;"
            );
        });

        node.setOnMouseExited(e -> {
            node.setScaleX(1.0);
            node.setScaleY(1.0);
            node.setEffect(null);
            node.setStyle("");
        });
    }


    private static ImageView smallIcon(String file) {
        ImageView icon = new ImageView();
        java.io.InputStream stream =
                getClass().getResourceAsStream(
                        "/assets/images/ui-icons/" + file
                );

        if (stream != null) {
            icon.setImage(new Image(stream));
        }

        icon.setFitWidth(18);
        icon.setFitHeight(18);
        icon.setPreserveRatio(true);
        icon.setSmooth(true);
        icon.setPickOnBounds(true);

        return icon;
    }

    private static StackPane imageCard(
            String path,
            double width,
            double height
    ) {
        StackPane box = new StackPane();

        box.setPrefSize(width, height);
        box.setMinSize(width, height);
        box.setMaxSize(width, height);

        ImageView image = loadImage(
                path,
                width,
                height
        );

        Region shadow = new Region();

        shadow.setPrefSize(width, height);
        shadow.setMinSize(width, height);
        shadow.setMaxSize(width, height);

        shadow.setBackground(
                new Background(
                        new BackgroundFill(
                                new LinearGradient(
                                        0,
                                        0,
                                        0,
                                        1,
                                        true,
                                        CycleMethod.NO_CYCLE,
                                        new Stop(
                                                0.18,
                                                Color.TRANSPARENT
                                        ),
                                        new Stop(
                                                0.42,
                                                Color.rgb(0,0,0,0.08)
                                        ),
                                        new Stop(
                                                0.60,
                                                Color.rgb(0,0,0,0.38)
                                        ),
                                        new Stop(
                                                0.76,
                                                Color.rgb(0,0,0,0.78)
                                        ),
                                        new Stop(
                                                1.0,
                                                Color.rgb(0,0,0,0.96)
                                        )
                                ),
                                new CornerRadii(12),
                                Insets.EMPTY
                        )
                )
        );

        box.getChildren().addAll(
                image,
                shadow
        );

        box.setStyle(
                "-fx-background-radius:12;" +
                "-fx-border-radius:12;"
        );

        return box;
    }

    private static ImageView loadImage(
            String path,
            double width,
            double height
    ) {
        ImageView image = new ImageView();

        java.io.InputStream stream =
                getClass().getResourceAsStream(path);

        if (stream != null) {
            image.setImage(
                    new Image(stream)
            );
        }

        image.setFitWidth(width);
        image.setFitHeight(height);
        image.setPreserveRatio(false);
        image.setSmooth(true);

        return image;
    }

    private static String creativeImage(
            String name
    ) {
        if (name.contains("Sarah")) {
            return "/assets/images/marketing/sarah_himalayan.png";
        }

        if (name.contains("Marco")) {
            return "/assets/images/marketing/marco_action.png";
        }

        return "/assets/images/marketing/kenji_social.png";
    }

    public Scene getMarketingViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

HBox metrics = new HBox(14);
        metrics.setFillHeight(true);

        metrics.getChildren().addAll(
                metric("ACTIVE REACH", "124.8K", "+12%"),
                metric("CAMPAIGN ROI", "4.2x", "+0.5x"),
                metric("ACTIVE CAMPAIGNS", "8", "Running"),
                metric("ENGAGEMENT RATE", "18.6%", "Healthy")
        );

        for (javafx.scene.Node node : metrics.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }
        HBox workspace = new HBox(22);
        workspace.setFillHeight(true);
        workspace.setMaxWidth(Double.MAX_VALUE);
VBox marketplace = cardBox();

        HBox marketHeader = new HBox();
        marketHeader.setAlignment(Pos.CENTER_LEFT);

        Label title =
                OrganizerDashboard.label(
                        "◉  Creative Marketplace",
                        21,
                        TEXT,
                        true
                );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button freelancers = smallPill("Freelancers", true);
        Button agencies = smallPill("Agencies", false);

        HBox tabs = new HBox(3, freelancers, agencies);
        tabs.setPadding(new Insets(3));
        tabs.setStyle(
                "-fx-background-color:#242B28;" +
                "-fx-background-radius:18;"
        );

        marketHeader.getChildren().addAll(
                title,
                spacer,
                tabs
        );

        marketplace.getChildren().add(marketHeader);

        GridPane grid = new GridPane();

        grid.setHgap(16);
        grid.setVgap(16);
        grid.setMaxWidth(Double.MAX_VALUE);

        grid.add(
                creative(
                        "Sarah Jenkins",
                        "HIMALAYAN SPECIALIST",
                        "₹450 / project",
                        "SJ"
                ),
                0, 0
        );

        grid.add(
                creative(
                        "Marco V. Rossi",
                        "ACTION CINEMATOGRAPHY",
                        "₹800 / day",
                        "MR"
                ),
                1, 0
        );

        grid.add(
                browseCreatives(),
                0,
                1
        );

        grid.add(
                compactMarketplaceInfo(),
                1,
                1
        );ColumnConstraints c1 =
                new ColumnConstraints();

        c1.setPercentWidth(50);
        c1.setHgrow(Priority.ALWAYS);

        ColumnConstraints c2 =
                new ColumnConstraints();

        c2.setPercentWidth(50);
        c2.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(
                c1,
                c2
        );

        marketplace.getChildren().add(grid);
        workspace.getChildren().add(marketplace);
        viewRoot.getChildren().addAll(
                metrics,
                workspace
        );

            viewRoot.setSpacing(20);
        viewRoot.setFillWidth(true);
        viewRoot.setMaxWidth(Double.MAX_VALUE);

        viewRoot.setPadding(
                new Insets(
                        0,
                        0,
                        0,
                        0
                )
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
