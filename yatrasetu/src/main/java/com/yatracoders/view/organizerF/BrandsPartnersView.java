package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

public class BrandsPartnersView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;


    private static final String SURFACE = "#0F1513";
    private static final String BORDER = "#26372E";
    private static final String GREEN = OrganizerDashboard.GREEN;
    private static final String ORANGE = OrganizerDashboard.ORANGE;
    private static final String TEXT = OrganizerDashboard.TEXT;
    private static final String MUTED = OrganizerDashboard.MUTED;
    

    

    private static VBox cardBox() {
        VBox box =
                OrganizerDashboard.card();

        box.setSpacing(10);
        box.setMaxWidth(
                Double.MAX_VALUE
        );

        return box;
    }

    private static VBox snapshotItem(
            String iconText,
            String label,
            String value
    ) {
        VBox box = new VBox(3);

        box.setPrefHeight(78);
        box.setMinHeight(78);
        box.setMaxHeight(78);
        box.setAlignment(Pos.CENTER_LEFT);

        box.setPadding(
                new Insets(9, 12, 9, 12)
        );

        Label icon = OrganizerDashboard.label(
                iconText,
                12,
                GREEN,
                true
        );

        icon.setMinWidth(20);
        icon.setPrefWidth(20);
        icon.setAlignment(Pos.CENTER_LEFT);

        box.getChildren().addAll(
                icon,
                OrganizerDashboard.label(
                        label,
                        8,
                        MUTED,
                        true
                ),
                OrganizerDashboard.label(
                        value,
                        20,
                        TEXT,
                        true
                )
        );

        addHoverEffect(box);

        return box;
    }

    private static VBox brandCard(
            String name,
            String category,
            String stats,
            String status,
            String initials
    ) {
        StackPane visual =
                imageCard(
                        brandImage(name),
                        360,
                        230
                );

        visual.setPrefHeight(230);
        visual.setMinHeight(230);
        visual.setMaxHeight(230);

        VBox overlay = new VBox(6);

        overlay.setPadding(
                new Insets(12)
        );

        VBox.setVgrow(
                overlay,
                Priority.ALWAYS
        );

        HBox top = new HBox();

        Region topSpacer = new Region();

        HBox.setHgrow(
                topSpacer,
                Priority.ALWAYS
        );

        Label rating =
                OrganizerDashboard.label(
                        stats,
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

        identity.setAlignment(
                Pos.CENTER_LEFT
        );

        StackPane logo = new StackPane();

        logo.setPrefSize(
                44,
                44
        );

        logo.setMinSize(
                44,
                44
        );

        logo.setMaxSize(
                44,
                44
        );

        ImageView logoImage =
                loadImage(
                        brandLogo(name),
                        44,
                        44
                );

        logo.getChildren().add(
                logoImage
        );

        logo.setStyle(
                "-fx-background-color:#16231D;" +
                "-fx-background-radius:22;" +
                "-fx-border-color:#FF7E14;" +
                "-fx-border-radius:22;"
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
                        category,
                        9,
                        "#D4D9D5",
                        true
                )
        );

        identity.getChildren().addAll(
                logo,
                details
        );

        Label statusLabel =
                OrganizerDashboard.label(
                        status,
                        9,
                        "#B7E35B",
                        true
                );

        statusLabel.setStyle(
                "-fx-background-color:rgba(50,80,20,.78);" +
                "-fx-background-radius:7;" +
                "-fx-padding:5 7;"
        );

        HBox actions = new HBox(8);

        Button viewProfile =
                OrganizerDashboard.outlineButton("View Profile");

        viewProfile.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new BrandProfileView().getBrandProfileViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        Button message =
                OrganizerDashboard.primaryButton("Message");

        message.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new OrganizerChatsView().getOrganizerChatsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        actions.getChildren().addAll(
                viewProfile,
                message
        );

        overlay.getChildren().addAll(
                top,
                middle,
                identity,
                statusLabel,
                actions
        );

        visual.getChildren().add(
                overlay
        );

        VBox profile = new VBox(visual);
        profile.setMaxWidth(Double.MAX_VALUE);

        addHoverEffect(profile);

        return profile;
    }

    private static VBox partnershipsTable() {
        VBox box = cardBox();

        box.getChildren().addAll(
                partnerLine(
                        "AdventureGear",
                        "Monsoon Trek Sponsor",
                        "● Active",
                        GREEN
                ),
                partnerLine(
                        "Mountain Brew",
                        "Travel Nutrition",
                        "● Negotiation",
                        ORANGE
                ),
                partnerLine(
                        "TravelNest",
                        "Weekend Campaign",
                        "● Pending",
                        MUTED
                )
        );

        return box;
    }

    private static HBox partnerLine(
            String brand,
            String campaign,
            String status,
            String color
    ) {
        HBox row = new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.getChildren().add(
                OrganizerDashboard.label(
                        "◆  " + brand,
                        12,
                        TEXT,
                        true
                )
        );

        row.getChildren().add(
                OrganizerDashboard.label(
                        campaign,
                        11,
                        MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        row.getChildren().addAll(
                spacer,
                OrganizerDashboard.label(
                        status,
                        10,
                        color,
                        true
                )
        );

        return row;
    }

    private static VBox opportunity(
            String brand,
            String title,
            String color
    ) {
        VBox box = cardBox();

        box.setAlignment(Pos.CENTER_LEFT);
        box.setPrefHeight(82);
        box.setMinHeight(82);
        box.setMaxHeight(82);

        box.setPadding(
                new Insets(9, 12, 9, 12)
        );

        box.getChildren().addAll(
                smallIcon("opportunity.png"),
                OrganizerDashboard.label(
                        brand,
                        10,
                        color,
                        true
                ),
                OrganizerDashboard.label(
                        title,
                        12,
                        TEXT,
                        true
                )
        );

        return box;
    }

    private static VBox requestBox() {
        VBox box = cardBox();

        box.getChildren().addAll(
                smallIcon("message.png"),
                request(
                        "AdventureGear India",
                        "Wants to connect regarding Monsoon Trek."
                ),
                request(
                        "Mountain Brew",
                        "Sent a partnership proposal."
                )
        );

        return box;
    }

    private static VBox request(
            String brand,
            String message
    ) {
        VBox box = new VBox(6);

        box.getChildren().addAll(
                OrganizerDashboard.label(
                        brand,
                        12,
                        TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        message,
                        10,
                        MUTED,
                        false
                ),
                new HBox(
                        7,
                        OrganizerDashboard.primaryButton(
                                "Accept"
                        ),
                        OrganizerDashboard.outlineButton(
                                "Decline"
                        )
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

        ImageView image =
                loadImage(
                        path,
                        width,
                        height
                );

        Region shadow = new Region();

        shadow.setPrefSize(
                width,
                height
        );

        shadow.setMinSize(
                width,
                height
        );

        shadow.setMaxSize(
                width,
                height
        );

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
                                                Color.rgb(
                                                        0,0,0,0.08
                                                )
                                        ),
                                        new Stop(
                                                0.60,
                                                Color.rgb(
                                                        0,0,0,0.38
                                                )
                                        ),
                                        new Stop(
                                                0.76,
                                                Color.rgb(
                                                        0,0,0,0.78
                                                )
                                        ),
                                        new Stop(
                                                1.0,
                                                Color.rgb(
                                                        0,0,0,0.96
                                                )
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

    private static String brandImage(
            String name
    ) {
        if (name.contains("AdventureGear")) {
            return "/assets/images/marketing/adventuregear.png";
        }

        if (name.contains("TravelNest")) {
            return "/assets/images/marketing/travelnest.png";
        }

        if (name.contains("Mountain Brew")) {
            return "/assets/images/marketing/mountainbrew.png";
        }

        return "/assets/images/marketing/kenji_social.png";
    }

    private static String brandLogo(
            String name
    ) {
        if (name.contains("AdventureGear")) {
            return "/assets/images/brands/adventuregear_logo.png";
        }

        if (name.contains("TravelNest")) {
            return "/assets/images/brands/travelnest_logo.png";
        }

        if (name.contains("Mountain Brew")) {
            return "/assets/images/brands/mountainbrew_logo.png";
        }

        return "/assets/images/brands/trailvision_logo.png";
    }

    private static String styleCard() {
        return
                "-fx-background-color:" +
                SURFACE +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;";
    }

    public Scene getBrandsPartnersViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

HBox snapshot = new HBox(12);

        snapshot.getChildren().addAll(
                snapshotItem("active.png", "ACTIVE", "12"),
                snapshotItem("negotiation.png", "NEGOTIATION", "5"),
                snapshotItem("pending.png", "PENDING", "7"),
                snapshotItem("completed.png", "COMPLETED", "18")
        );

        for (javafx.scene.Node node :
                snapshot.getChildren()) {
            HBox.setHgrow(
                    node,
                    Priority.ALWAYS
            );
        }

        snapshot.setPadding(
                new Insets(20)
        );

        snapshot.setStyle(
                styleCard()
        );

        HBox layout = new HBox(24);

        VBox left = new VBox(18);
        VBox right = new VBox(18);

        HBox.setHgrow(
                left,
                Priority.ALWAYS
        );

        left.setPrefWidth(720);
        right.setPrefWidth(330);

        HBox discoverHead = new HBox();

        discoverHead.setAlignment(
                Pos.BOTTOM_LEFT
        );

        VBox heading = new VBox(
                4,
                OrganizerDashboard.label(
                        "Discover Partners",
                        20,
                        TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        "Explore brands that match your trips and audience.",
                        12,
                        MUTED,
                        false
                )
        );

        Region searchSpacer = new Region();

        HBox.setHgrow(
                searchSpacer,
                Priority.ALWAYS
        );

        TextField search = new TextField();

        search.setPromptText(
                "Search brands..."
        );

        search.setPrefWidth(220);

        search.setStyle(
                OrganizerDashboard.inputStyle()
        );

        discoverHead.getChildren().addAll(
                heading,
                searchSpacer,
                search
        );

        HBox filters = new HBox(8);

        for (String filter :
                new String[]{
                        "All Brands",
                        "Outdoor",
                        "Travel Gear",
                        "Hospitality",
                        "Food & Beverage"
                }) {

            filters.getChildren().add(
                    smallPill(
                            filter,
                            filter.equals("All Brands")
                    )
            );
        }

        GridPane brandGrid = new GridPane();

        brandGrid.setHgap(14);
        brandGrid.setVgap(14);
        brandGrid.setMaxWidth(
                Double.MAX_VALUE
        );

        brandGrid.add(
                brandCard(
                        "AdventureGear India",
                        "OUTDOOR EQUIPMENT",
                        "★ 4.8 • 24K Followers",
                        "OPEN FOR PARTNERSHIP",
                        "AG"
                ),
                0,
                0
        );

        brandGrid.add(
                brandCard(
                        "TravelNest",
                        "HOSPITALITY",
                        "★ 4.9 • 31K Followers",
                        "OPEN FOR PARTNERSHIP",
                        "TN"
                ),
                1,
                0
        );

        brandGrid.add(
                brandCard(
                        "Mountain Brew",
                        "TRAVEL NUTRITION",
                        "★ 4.7 • 18K Followers",
                        "NEGOTIATION",
                        "MB"
                ),
                0,
                1
        );

        brandGrid.add(
                brandCard(
                        "TrailVision",
                        "TRAVEL SERVICES",
                        "★ 4.6 • 12K Followers",
                        "OPEN FOR PARTNERSHIP",
                        "TV"
                ),
                1,
                1
        );

        ColumnConstraints first =
                new ColumnConstraints();

        first.setPercentWidth(50);
        first.setHgrow(
                Priority.ALWAYS
        );

        ColumnConstraints second =
                new ColumnConstraints();

        second.setPercentWidth(50);
        second.setHgrow(
                Priority.ALWAYS
        );

        brandGrid.getColumnConstraints().addAll(
                first,
                second
        );

        left.getChildren().addAll(
                discoverHead,
                filters,
                brandGrid,
                new HBox(
                        8,
                        smallIcon("partnership.png"),
                        OrganizerDashboard.label(
                                "My Partnerships",
                                20,
                                TEXT,
                                true
                        )
                ),
                partnershipsTable()
        );

        right.getChildren().addAll(
                OrganizerDashboard.label(
                        "Opportunities",
                        20,
                        TEXT,
                        true
                ),
                opportunity(
                        "AdventureGear India",
                        "MONSOON TREK SPONSORSHIP",
                        GREEN
                ),
                opportunity(
                        "TravelNest",
                        "WEEKEND TRAVEL CAMPAIGN",
                        ORANGE
                ),
                opportunity(
                        "Mountain Brew",
                        "TRAVEL NUTRITION",
                        "#B4CBBE"
                ),
                OrganizerDashboard.label(
                        "Incoming Requests",
                        20,
                        TEXT,
                        true
                ),
                requestBox()
        );

        layout.getChildren().addAll(
                left,
                right
        );

        viewRoot.getChildren().addAll(
                snapshot,
                layout
        );

            viewRoot.setSpacing(20);
        viewRoot.setFillWidth(true);
        viewRoot.setMaxWidth(Double.MAX_VALUE);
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
