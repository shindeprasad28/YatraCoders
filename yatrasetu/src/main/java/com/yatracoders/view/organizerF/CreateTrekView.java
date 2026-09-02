package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    private static ImageView coverPreview =
            new ImageView();

    private static FlowPane gallery =
            new FlowPane(
                    12,
                    12
            );

    private static List<File> galleryFiles =
            new ArrayList<>();

    private static File coverFile;

    

    

    // =========================================================
    // TEXT FIELD
    // =========================================================

    private static TextField field(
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

    private static void chooseCover() {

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
                        getScene() == null
                                ? null
                                : getScene().getWindow()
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

    private static void chooseGallery() {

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
                        getScene() == null
                                ? null
                                : getScene().getWindow()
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

    private static void saveDraft(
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

    private static void publish(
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

        {
            Login.homeStage.setScene(
                new MyTreksView().getMyTreksViewScene(() -> Login.homeStage.setScene(scene))
        );
        };
    }

    public Scene getCreateTrekViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

// =====================================================
        // PAGE TITLE
        // =====================================================

        viewRoot.getChildren().add(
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

        viewRoot.getChildren().add(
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

        viewRoot.getChildren().add(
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

        viewRoot.getChildren().add(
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

        viewRoot.getChildren().add(
                actions
        );

            // =====================================================
        // PAGE LAYOUT
        // =====================================================

        // Same spacing as Organizer Analytics and other views
        viewRoot.setSpacing(20);

        // Same page padding
        viewRoot.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        viewRoot.setFillWidth(true);
built = true;
        }
BorderPane root =
                new BorderPane();

        root.setLeft(
                OrganizerSidebar.createSidebar()
        );

        OrganizerSidebar.setActivePage(
                "Dashboard"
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