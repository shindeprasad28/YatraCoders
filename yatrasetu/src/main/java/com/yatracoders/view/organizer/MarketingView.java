package com.yatracoders.view.organizer;

import javafx.scene.Scene;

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
import javafx.scene.shape.Rectangle;

public class MarketingView {

        private VBox root;
        private Scene scene;

        private static final String BORDER = "#26372E";
        private static final String GREEN = OrganizerDashboard.GREEN;
        private static final String ORANGE = OrganizerDashboard.ORANGE;
        private static final String TEXT = OrganizerDashboard.TEXT;
        private static final String MUTED = OrganizerDashboard.MUTED;

        private OrganizerDashboard dashboard;

        public void setDashboard(OrganizerDashboard dashboard) {
                this.dashboard = dashboard;
        }

        public VBox getMarketingViewContentRoot() {
                if (root == null) {
                        getMarketingViewScene(null);
                }
                return root;
        }

        public Scene getMarketingViewScene(Runnable callBackScene) {

                root = new VBox();

                root.setSpacing(20);
                root.setFillWidth(true);
                root.setMaxWidth(Double.MAX_VALUE);

                root.setPadding(
                                new Insets(
                                                0,
                                                0,
                                                0,
                                                0));

                HBox metrics = new HBox(14);
                metrics.setFillHeight(true);

                metrics.getChildren().addAll(
                                metric("ACTIVE REACH", "124.8K", "+12%"),
                                metric("CAMPAIGN ROI", "4.2x", "+0.5x"),
                                metric("ACTIVE CAMPAIGNS", "8", "Running"),
                                metric("ENGAGEMENT RATE", "18.6%", "Healthy"));

                for (javafx.scene.Node node : metrics.getChildren()) {
                        HBox.setHgrow(node, Priority.ALWAYS);
                }
                HBox workspace = new HBox(22);
                workspace.setFillHeight(true);

                workspace.setMaxWidth(Double.MAX_VALUE);
                workspace.setPrefWidth(Double.MAX_VALUE);

                HBox.setHgrow(workspace, Priority.ALWAYS);

                VBox marketplace = cardBox();

                marketplace.setMaxWidth(Double.MAX_VALUE);

                HBox marketHeader = new HBox();
                marketHeader.setAlignment(Pos.CENTER_LEFT);

                marketHeader.setHgrow(
                                marketplace,
                                Priority.ALWAYS);

                Label title = OrganizerDashboard.label(
                                "◉  Creative Marketplace",
                                21,
                                TEXT,
                                true);

                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

                Button freelancers = smallPill("Freelancers", true);
                Button agencies = smallPill("Agencies", false);

                HBox tabs = new HBox(3, freelancers, agencies);
                tabs.setPadding(new Insets(3));
                tabs.setStyle(
                                "-fx-background-color: #242B28;" +
                                                "-fx-background-radius:18;");

                marketHeader.getChildren().addAll(
                                title,
                                spacer,
                                tabs);

                marketplace.getChildren().add(marketHeader);

                GridPane grid = new GridPane();

                grid.setHgap(20);
                grid.setVgap(20);

                grid.setMaxWidth(Double.MAX_VALUE);
                grid.setPrefWidth(Double.MAX_VALUE);

                ColumnConstraints c1 = new ColumnConstraints();
                c1.setPercentWidth(50);
                c1.setHgrow(Priority.ALWAYS);

                ColumnConstraints c2 = new ColumnConstraints();
                c2.setPercentWidth(50);
                c2.setHgrow(Priority.ALWAYS);

                grid.getColumnConstraints().addAll(
                                c1,
                                c2);

                VBox creative1 = creative(
                                "Sarah Jenkins",
                                "HIMALAYAN SPECIALIST",
                                "₹450 / project",
                                "SJ");

                VBox creative2 = creative(
                                "Marco V. Rossi",
                                "ACTION CINEMATOGRAPHY",
                                "₹800 / day",
                                "MR");

                GridPane.setHgrow(
                                creative1,
                                Priority.ALWAYS);

                GridPane.setHgrow(
                                creative2,
                                Priority.ALWAYS);

                grid.add(creative1, 0, 0);
                grid.add(creative2, 1, 0);

                marketplace.getChildren().add(grid);

                VBox.setVgrow(grid, Priority.ALWAYS);
                HBox.setHgrow(grid, Priority.ALWAYS);

                workspace.getChildren().add(marketplace);

                VBox.setVgrow(workspace, Priority.ALWAYS);
                HBox.setHgrow(workspace, Priority.ALWAYS);

                root.getChildren().addAll(
                                metrics,
                                workspace);

                BorderPane pageRoot = new BorderPane();
                pageRoot.setStyle("-fx-background-color:" + OrganizerDashboard.BG + ";");

                Sidebar.SceneHolder sceneHolder = new Sidebar.SceneHolder(dashboard);

                pageRoot.setLeft(
                                Sidebar.createSidebar(
                                                sceneHolder,
                                                dashboard.getCurrentPage()));

                // pageRoot.setTop(
                //                 new TopBar().createTopBar(
                //                                 sceneHolder,
                //                                 "Marketing",
                //                                 "Create campaigns and manage marketing tools."));

                pageRoot.setCenter(OrganizerDashboard.verticalScroll(root));

                scene = new Scene(
                                pageRoot,
                                1400,
                                850);

                return scene;
        }

        private VBox cardBox() {
                VBox box = OrganizerDashboard.card();

                box.setSpacing(10);
                box.setMaxWidth(Double.MAX_VALUE);

                return box;
        }

        private VBox metric(
                        String label,
                        String value,
                        String delta) {
                VBox box = cardBox();

                ImageView metricIcon = smallIcon("analytics.png");

                box.getChildren().addAll(
                                metricIcon,
                                OrganizerDashboard.label(
                                                label,
                                                10,
                                                MUTED,
                                                true),
                                OrganizerDashboard.label(
                                                value,
                                                23,
                                                TEXT,
                                                true),
                                OrganizerDashboard.label(
                                                delta,
                                                10,
                                                GREEN,
                                                true));

                return box;
        }

        private VBox creative(
                        String name,
                        String role,
                        String price,
                        String initials) {

                // =========================================================
                // CREATIVE CARD
                // =========================================================

                StackPane visual = imageCard(
                                creativeImage(name),
                                520,
                                310);

                // Allow the card to stretch horizontally
                visual.setMaxWidth(Double.MAX_VALUE);
                visual.setPrefWidth(Double.MAX_VALUE);

                visual.setMinHeight(310);
                visual.setPrefHeight(310);
                visual.setMaxHeight(310);

                GridPane.setHgrow(
                                visual,
                                Priority.ALWAYS);

                // =========================================================
                // DARK OVERLAY
                // =========================================================

                Region darkOverlay = new Region();

                darkOverlay.setMaxSize(
                                Double.MAX_VALUE,
                                Double.MAX_VALUE);

                darkOverlay.setStyle(
                                "-fx-background-color:rgba(0,0,0,0.42);" +
                                                "-fx-background-radius:16;");

                // =========================================================
                // CONTENT OVER IMAGE
                // =========================================================

                VBox overlay = new VBox(6);

                overlay.setMaxSize(
                                Double.MAX_VALUE,
                                Double.MAX_VALUE);

                overlay.setFillWidth(true);

                overlay.setPadding(
                                new Insets(12));

                // =========================================================
                // TOP - RATING
                // =========================================================

                HBox top = new HBox();

                top.setMaxWidth(
                                Double.MAX_VALUE);

                top.setAlignment(
                                Pos.TOP_RIGHT);

                Region topSpacer = new Region();

                HBox.setHgrow(
                                topSpacer,
                                Priority.ALWAYS);

                Label rating = OrganizerDashboard.label(
                                "★ 4.9",
                                10,
                                TEXT,
                                true);

                rating.setStyle(
                                "-fx-background-color:rgba(0,0,0,0.68);" +
                                                "-fx-background-radius:8;" +
                                                "-fx-padding:6 8;");

                top.getChildren().addAll(
                                topSpacer,
                                rating);

                // =========================================================
                // MIDDLE SPACER
                // =========================================================

                Region middle = new Region();

                VBox.setVgrow(
                                middle,
                                Priority.ALWAYS);

                // =========================================================
                // IDENTITY
                // =========================================================

                HBox identity = new HBox(10);

                identity.setAlignment(
                                Pos.CENTER_LEFT);

                identity.setMaxWidth(
                                Double.MAX_VALUE);

                // Avatar

                Label avatar = OrganizerDashboard.label(
                                initials,
                                11,
                                TEXT,
                                true);

                avatar.setAlignment(
                                Pos.CENTER);

                avatar.setPrefSize(
                                42,
                                42);

                avatar.setMinSize(
                                42,
                                42);

                avatar.setMaxSize(
                                42,
                                42);

                avatar.setStyle(
                                "-fx-background-color:#16231D;" +
                                                "-fx-background-radius:21;" +
                                                "-fx-border-color:#FF7E14;" +
                                                "-fx-border-width:2;" +
                                                "-fx-border-radius:21;");

                // Name + Role

                VBox details = new VBox(
                                2);

                details.setMaxWidth(
                                Double.MAX_VALUE);

                Label nameLabel = OrganizerDashboard.label(
                                name + " ✓",
                                16,
                                TEXT,
                                true);

                Label roleLabel = OrganizerDashboard.label(
                                role,
                                9,
                                "#D4D9D5",
                                true);

                details.getChildren().addAll(
                                nameLabel,
                                roleLabel);

                identity.getChildren().addAll(
                                avatar,
                                details);

                // =========================================================
                // BOTTOM ACTIONS
                // =========================================================

                HBox bottom = new HBox(8);

                bottom.setAlignment(
                                Pos.CENTER_LEFT);

                bottom.setMaxWidth(
                                Double.MAX_VALUE);

                Button viewProfile = OrganizerDashboard.outlineButton(
                                "View Profile");

                viewProfile.setOnAction(
                                e -> dashboard.showFreelancerProfile());

                Button message = OrganizerDashboard.outlineButton(
                                "Message");

                message.setOnAction(
                                e -> dashboard.showPrivateChats());

                Region bottomSpacer = new Region();

                HBox.setHgrow(
                                bottomSpacer,
                                Priority.ALWAYS);

                Button hire = OrganizerDashboard.primaryButton(
                                "Hire Now");

                hire.setOnAction(
                                e -> {
                                        // Add hire action here
                                });

                bottom.getChildren().addAll(
                                viewProfile,
                                message,
                                bottomSpacer,
                                hire);

                // =========================================================
                // ADD CONTENT
                // =========================================================

                overlay.getChildren().addAll(
                                top,
                                middle,
                                identity,
                                bottom);

                // =========================================================
                // STACK ORDER
                // =========================================================
                //
                // 1. Image
                // 2. Dark overlay
                // 3. Text / buttons
                //

                visual.getChildren().addAll(
                                darkOverlay,
                                overlay);

                // =========================================================
                // VIBRANT BORDER
                // =========================================================

                // visual.setStyle(
                // "-fx-background-radius:16;" +
                // "-fx-border-radius:16;" +
                // "-fx-border-color:" +
                // OrganizerDashboard.ORANGE +
                // ";" +
                // "-fx-border-width:2;");

                // =========================================================
                // PROFILE CONTAINER
                // =========================================================

                VBox profile = new VBox(
                                visual);

                profile.setMaxWidth(
                                Double.MAX_VALUE);

                profile.setPrefWidth(
                                Double.MAX_VALUE);

                VBox.setVgrow(
                                visual,
                                Priority.ALWAYS);

                GridPane.setHgrow(
                                profile,
                                Priority.ALWAYS);

                // Hover effect

                addHoverEffect(
                                profile);

                return profile;
        }

        private Button smallPill(
                        String text,
                        boolean active) {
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
                                                "-fx-font-weight:700;");

                return button;
        }

        private void addHoverEffect(Region node) {
                javafx.scene.effect.DropShadow glow = new javafx.scene.effect.DropShadow();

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
                                                        "-fx-background-radius:12px;");
                });

                node.setOnMouseExited(e -> {
                        node.setScaleX(1.0);
                        node.setScaleY(1.0);
                        node.setEffect(null);
                        node.setStyle("");
                });
        }

        private ImageView smallIcon(String file) {
                ImageView icon = new ImageView();
                java.io.InputStream stream = getClass().getResourceAsStream(
                                "/assets/images/ui-icons/" + file);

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

        private StackPane imageCard(
                        String path,
                        double width,
                        double height) {
                StackPane box = new StackPane();

                box.setMaxSize(width, height);
                box.setStyle(
                                "-fx-background-radius:16;" +
                                                "-fx-border-radius:16;" +
                                                "-fx-border-width:2;");

                ImageView image = loadImage(
                                path,
                                width,
                                height);
                Rectangle imageClip = new Rectangle();
                imageClip.setWidth(width);
                imageClip.setHeight(height);
                imageClip.setArcWidth(32);
                imageClip.setArcHeight(32);

                image.setClip(imageClip);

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
                                                                                                Color.TRANSPARENT),
                                                                                new Stop(
                                                                                                0.42,
                                                                                                Color.rgb(0, 0, 0,
                                                                                                                0.08)),
                                                                                new Stop(
                                                                                                0.60,
                                                                                                Color.rgb(0, 0, 0,
                                                                                                                0.38)),
                                                                                new Stop(
                                                                                                0.76,
                                                                                                Color.rgb(0, 0, 0,
                                                                                                                0.78)),
                                                                                new Stop(
                                                                                                1.0,
                                                                                                Color.rgb(0, 0, 0,
                                                                                                                0.96))),
                                                                new CornerRadii(12),
                                                                Insets.EMPTY)));

                box.getChildren().addAll(
                                image,
                                shadow);

                box.setStyle(
                                "-fx-background-radius:12;" +
                                                "-fx-border-radius:12;");

                return box;
        }

        private ImageView loadImage(
                        String path,
                        double width,
                        double height) {
                ImageView image = new ImageView();

                java.io.InputStream stream = getClass().getResourceAsStream(path);

                if (stream != null) {
                        image.setImage(
                                        new Image(stream));
                }

                image.setFitWidth(width);
                image.setFitHeight(height);
                image.setPreserveRatio(false);
                image.setSmooth(true);

                return image;
        }

        private String creativeImage(
                        String name) {
                if (name.contains("Sarah")) {
                        return "/assets/images/marketing/sarah_himalayan.png";
                }

                if (name.contains("Marco")) {
                        return "/assets/images/marketing/marco_action.png";
                }

                return "/assets/images/marketing/kenji_social.png";
        }
}
