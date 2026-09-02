package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CreateTrekView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;

    private final ImageView coverPreview =
            new ImageView();

    private final FlowPane gallery =
            new FlowPane(
                    12,
                    12
            );

    private final List<File> galleryFiles =
            new ArrayList<>();

    private File coverFile;


    // =========================================================
    // TEXT FIELD
    // =========================================================

    private TextField field(
            String prompt
    ) {

        TextField f =
                new TextField();

        f.setPromptText(
                prompt
        );

        f.setPrefHeight(
                44
        );

        f.setMaxWidth(
                Double.MAX_VALUE
        );

        f.setStyle(
                OrganizerDashboard.inputStyle()
        );

        return f;
    }

    // =========================================================
    // CHOOSE COVER IMAGE
    // =========================================================

    private void chooseCover() {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Select Trek Cover Image"
        );

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Images",
                        "*.png",
                        "*.jpg",
                        "*.jpeg"
                )
        );

        File selected =
                chooser.showOpenDialog(
                        Login.homeStage == null
                                ? null
                                : Login.homeStage
                );

        if (selected == null) {
            return;
        }

        coverFile =
                selected;

        Image image =
                new Image(
                        selected
                                .toURI()
                                .toString()
                );

        coverPreview.setImage(
                image
        );
    }

    // =========================================================
    // CHOOSE GALLERY IMAGES
    // =========================================================

    private void chooseGallery() {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Select Trek Gallery Images"
        );

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Images",
                        "*.png",
                        "*.jpg",
                        "*.jpeg"
                )
        );

        List<File> selected =
                chooser.showOpenMultipleDialog(
                        Login.homeStage == null
                                ? null
                                : Login.homeStage
                );

        if (selected == null) {
            return;
        }

        galleryFiles.addAll(
                selected
        );

        for (File file : selected) {

            ImageView image =
                    new ImageView(
                            new Image(
                                    file.toURI()
                                            .toString()
                            )
                    );

            image.setFitWidth(
                    180
            );

            image.setFitHeight(
                    110
            );

            image.setPreserveRatio(
                    false
            );

            StackPane box =
                    new StackPane(
                            image
                    );

            box.setPrefSize(
                    180,
                    110
            );

            box.setStyle(
                    "-fx-background-radius:12;" +
                    "-fx-border-color:" +
                    OrganizerDashboard.BORDER +
                    ";" +
                    "-fx-border-radius:12;"
            );

            gallery.getChildren().add(
                    box
            );
        }
    }

    // =========================================================
    // SAVE DRAFT
    // =========================================================

    private void saveDraft(
            TextField title
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Trek Draft"
        );

        alert.setHeaderText(
                "Draft saved"
        );

        alert.setContentText(
                title.getText().isBlank()
                        ? "Trek draft saved."
                        : title.getText() +
                          " saved as draft."
        );

        alert.showAndWait();
    }

    // =========================================================
    // PUBLISH TREK
    // =========================================================

    private void publish(
            TextField title
    ) {

        if (
                title.getText()
                        .isBlank()
        ) {

            Alert alert =
                    new Alert(
                            Alert.AlertType.WARNING
                    );

            alert.setTitle(
                    "Missing information"
            );

            alert.setHeaderText(
                    "Trek name required"
            );

            alert.setContentText(
                    "Please enter a trek name before publishing."
            );

            alert.showAndWait();

            return;
        }

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Trek Published"
        );

        alert.setHeaderText(
                "Your trek is live"
        );

        alert.setContentText(
                "The trek and selected images are ready to connect with the Traveler Explore module."
        );

        alert.showAndWait();

        navigation.showMyTreks(scene);
    }


    public Scene getCreateTrekViewScene(Runnable callBackScene) {

        VBox root = new VBox();

// =====================================================
        // PAGE LAYOUT
        // =====================================================

        // Same spacing as Organizer Analytics and other views
        root.setSpacing(20);

        // Same page padding
        root.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        root.setFillWidth(true);

    

        callBack = callBackScene;


        // =====================================================
        // PAGE TITLE
        // =====================================================

        root.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Create New Trek",
                        "Add complete trip information, cover image, gallery images and publish."
                )
        );

        // =====================================================
        // BASIC INFORMATION
        // =====================================================

        VBox details =
                OrganizerDashboard.card();

        // Same compact card spacing
        details.setSpacing(
                8
        );

        details.getChildren().add(
                OrganizerDashboard.label(
                        "Basic Information",
                        17,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        TextField title =
                field(
                        "Trek / Trip name"
                );

        TextField destination =
                field(
                        "Destination"
                );

        TextField duration =
                field(
                        "Duration e.g. 2D / 1N"
                );

        TextField price =
                field(
                        "Price per traveler"
                );

        TextField seats =
                field(
                        "Available seats"
                );

        TextArea description =
                new TextArea();

        description.setPromptText(
                "Describe the trek, experience and inclusions..."
        );

        description.setPrefRowCount(
                5
        );

        description.setWrapText(
                true
        );

        description.setStyle(
                OrganizerDashboard.inputStyle()
        );

        // =====================================================
        // BASIC INFORMATION GRID
        // =====================================================

        GridPane grid =
                new GridPane();

        // Keep form field spacing
        grid.setHgap(
                14
        );

        grid.setVgap(
                14
        );

        grid.add(
                title,
                0,
                0
        );

        grid.add(
                destination,
                1,
                0
        );

        grid.add(
                duration,
                0,
                1
        );

        grid.add(
                price,
                1,
                1
        );

        grid.add(
                seats,
                0,
                2
        );

        grid.add(
                description,
                1,
                2
        );

        ColumnConstraints c1 =
                new ColumnConstraints();

        ColumnConstraints c2 =
                new ColumnConstraints();

        c1.setPercentWidth(
                50
        );

        c2.setPercentWidth(
                50
        );

        grid.getColumnConstraints().addAll(
                c1,
                c2
        );

        details.getChildren().add(
                grid
        );

        root.getChildren().add(
                details
        );

        // =====================================================
        // TRIP IMAGES
        // =====================================================

        VBox images =
                OrganizerDashboard.card();

        // Same compact card spacing
        images.setSpacing(
                8
        );

        images.getChildren().add(
                OrganizerDashboard.label(
                        "Trip Images",
                        17,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        images.getChildren().add(
                OrganizerDashboard.label(
                        "Cover image is shown on Explore and Trip Details. Gallery images appear inside the trip.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // COVER IMAGE
        // =====================================================

        HBox cover =
                new HBox(
                        18
                );

        cover.setAlignment(
                Pos.CENTER_LEFT
        );

        StackPane preview =
                new StackPane();

        preview.setPrefSize(
                330,
                190
        );

        preview.setMinSize(
                330,
                190
        );

        preview.setStyle(
                "-fx-background-color:#172B21;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                OrganizerDashboard.BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        coverPreview.setFitWidth(
                330
        );

        coverPreview.setFitHeight(
                190
        );

        coverPreview.setPreserveRatio(
                false
        );

        preview.getChildren().add(
                coverPreview
        );

        Button uploadCover =
                OrganizerDashboard.primaryButton(
                        "Upload Cover Image"
                );

        uploadCover.setOnAction(
                e -> chooseCover()
        );

        VBox coverInfo =
                new VBox(
                        10,
                        OrganizerDashboard.label(
                                "Cover Image",
                                16,
                                OrganizerDashboard.TEXT,
                                true
                        ),
                        OrganizerDashboard.label(
                                "Recommended: landscape image.\nJPG / PNG supported.",
                                12,
                                OrganizerDashboard.MUTED,
                                false
                        ),
                        uploadCover
                );

        cover.getChildren().addAll(
                preview,
                coverInfo
        );

        images.getChildren().add(
                cover
        );

        // =====================================================
        // SEPARATOR
        // =====================================================

        Separator separator =
                new Separator();

        separator.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BORDER +
                ";"
        );

        images.getChildren().add(
                separator
        );

        // =====================================================
        // GALLERY
        // =====================================================

        Button addGallery =
                OrganizerDashboard.outlineButton(
                        "+ Add Gallery Images"
                );

        addGallery.setOnAction(
                e -> chooseGallery()
        );

        images.getChildren().add(
                addGallery
        );

        gallery.setPrefWrapLength(
                900
        );

        images.getChildren().add(
                gallery
        );

        root.getChildren().add(
                images
        );

        // =====================================================
        // ITINERARY
        // =====================================================

        VBox itinerary =
                OrganizerDashboard.card();

        // Same compact card spacing
        itinerary.setSpacing(
                8
        );

        itinerary.getChildren().addAll(
                OrganizerDashboard.label(
                        "Itinerary",
                        17,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        TextArea itineraryText =
                new TextArea();

        itineraryText.setPromptText(
                "Day 1\nDay 2\nDay 3..."
        );

        itineraryText.setPrefRowCount(
                8
        );

        itineraryText.setWrapText(
                true
        );

        itineraryText.setStyle(
                OrganizerDashboard.inputStyle()
        );

        itinerary.getChildren().add(
                itineraryText
        );

        root.getChildren().add(
                itinerary
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        HBox actions =
                new HBox(
                        12
                );

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        Button save =
                OrganizerDashboard.outlineButton(
                        "Save Draft"
                );

        Button publish =
                OrganizerDashboard.primaryButton(
                        "Publish Trek"
                );

        save.setOnAction(
                e -> saveDraft(title)
        );

        publish.setOnAction(
                e -> publish(title)
        );

        actions.getChildren().addAll(
                save,
                publish
        );

        root.getChildren().add(
                actions
        );
    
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
                        "Dashboard"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Create New Trek",
                        "Create and publish a new trek or travel experience."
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
