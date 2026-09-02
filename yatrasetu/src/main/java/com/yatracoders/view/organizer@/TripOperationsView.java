package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class TripOperationsView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;
    private Button tripManagementButton;
    private Button userManagementButton;
    private VBox contentBox;


    private void showTripManagement() {

        tripManagementButton.setStyle(
                "-fx-background-color:" + OrganizerDashboard.ORANGE + ";" +
                "-fx-text-fill:#FFFFFF;" +
                "-fx-border-color:" + OrganizerDashboard.ORANGE_LIGHT + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        userManagementButton.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + OrganizerDashboard.ORANGE + ";" +
                "-fx-border-color:" + OrganizerDashboard.ORANGE + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        contentBox.getChildren().clear();

        HBox filters = new HBox(8);

        Button all = OrganizerDashboard.primaryButton("All Trips");
        Button upcoming = OrganizerDashboard.outlineButton("Upcoming");
        Button ongoing = OrganizerDashboard.outlineButton("Ongoing");
        Button completed = OrganizerDashboard.outlineButton("Completed");

        filters.getChildren().addAll(
                all, upcoming, ongoing, completed
        );

        contentBox.getChildren().add(filters);

        HBox searchRow = new HBox(12);

        TextField search = new TextField();
        search.setPromptText("Search trips...");
        search.setPrefHeight(42);
        search.setStyle(OrganizerDashboard.inputStyle());
        HBox.setHgrow(search, Priority.ALWAYS);

        ComboBox<String> type = new ComboBox<>();
        type.getItems().addAll(
                "All Types",
                "Trek",
                "Tour",
                "Custom Trip"
        );
        type.setValue("All Types");
        type.setPrefHeight(42);
        type.setStyle(OrganizerDashboard.inputStyle());

        searchRow.getChildren().addAll(search, type);
        contentBox.getChildren().add(searchRow);

        FlowPane grid = new FlowPane(18, 18);

        grid.getChildren().addAll(
                trip(
                        "Rajmachi Night Trek",
                        "Lonavala • 1 Day",
                        "24 Aug 2026",
                        "18 / 25 Seats",
                        "₹1,499",
                        "Upcoming",
                        "/assets/images/rajmachi.jpeg"
                ),
                trip(
                        "Harihar Fort Sunrise",
                        "Nashik • 1 Day",
                        "28 Aug 2026",
                        "12 / 20 Seats",
                        "₹1,899",
                        "Ongoing",
                        "/assets/images/harihar.jpeg"
                ),
                trip(
                        "Konkan Coastal Escape",
                        "Konkan • 3D/2N",
                        "02 Sep 2026",
                        "16 / 20 Seats",
                        "₹4,999",
                        "Upcoming",
                        "/assets/images/konkan.jpeg"
                ),
                trip(
                        "Himachal Custom Adventure",
                        "Himachal • 5 Days",
                        "Completed",
                        "4 / 4 Travelers",
                        "₹35,000",
                        "Completed",
                        "/assets/images/konkan.jpeg"
                )
        );

        contentBox.getChildren().add(grid);
    }

    private VBox trip(
            String name,
            String location,
            String date,
            String seats,
            String price,
            String status,
            String image
    ) {

        VBox card = OrganizerDashboard.card();

        card.setPrefWidth(330);
        card.setMaxWidth(360);

        card.getChildren().add(
                OrganizerDashboard.tripImage(image, 330, 165)
        );

        HBox statusRow = new HBox();
        statusRow.setAlignment(Pos.CENTER_LEFT);

        statusRow.getChildren().add(
                OrganizerDashboard.label(
                        status.toUpperCase(),
                        10,
                        status.equals("Ongoing")
                                ? OrganizerDashboard.GREEN
                                : OrganizerDashboard.ORANGE_LIGHT,
                        true
                )
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        statusRow.getChildren().add(spacer);

        statusRow.getChildren().add(
                OrganizerDashboard.label(
                        price,
                        17,
                        OrganizerDashboard.GREEN,
                        true
                )
        );

        card.getChildren().add(statusRow);

        card.getChildren().addAll(
                OrganizerDashboard.label(
                        name, 18, OrganizerDashboard.TEXT, true
                ),
                OrganizerDashboard.label(
                        location, 12, OrganizerDashboard.MUTED, false
                ),
                OrganizerDashboard.label(
                        date, 12, OrganizerDashboard.TEXT, true
                ),
                OrganizerDashboard.label(
                        seats, 12, OrganizerDashboard.MUTED, false
                )
        );

        HBox actions = new HBox(8);

        Button view = OrganizerDashboard.outlineButton("View");
        Button edit = OrganizerDashboard.outlineButton("Edit");
        Button group = OrganizerDashboard.primaryButton("Trip Group");

        group.setOnAction(e -> navigation.showTripGroups(scene));

        actions.getChildren().addAll(view, edit, group);
        card.getChildren().add(actions);

        return card;
    }


    public Scene getTripOperationsViewScene(Runnable callBackScene) {

        VBox root = new VBox();

root.setSpacing(20);
        root.setPadding(new Insets(24, 32, 32, 36));
        root.setFillWidth(true);
    

        callBack = callBackScene;

        root.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Trip Operations",
                        "Manage active trips, explorers and custom trip requests."
                )
        );

        HBox toggle = new HBox(8);

        tripManagementButton =
                OrganizerDashboard.primaryButton("Trip Management");

        userManagementButton =
                OrganizerDashboard.outlineButton("User Management");

        tripManagementButton.setOnAction(e -> showTripManagement());
        userManagementButton.setOnAction(e -> navigation.showUserManagement(scene));

        toggle.getChildren().addAll(
                tripManagementButton,
                userManagementButton
        );

        root.getChildren().add(toggle);

        contentBox = new VBox(18);
        root.getChildren().add(contentBox);

        showTripManagement();
    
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
                        "Trip Operations"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Trip Operations",
                        "Manage trip operations, leaders, schedules and logistics."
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
