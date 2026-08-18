package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;

import java.io.File;

public class BrandProfileView extends VBox {

    private final BrandDashboard dashboard;

    private final ImageView brandImage =
            new ImageView();

    private final Label imageStatus =
            new Label("No brand image selected");

    public BrandProfileView(
            BrandDashboard dashboard
    ) {

        this.dashboard = dashboard;

        buildUI();
    }

    private void buildUI() {

        setSpacing(18);

        setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        header.getChildren().addAll(

                BrandDashboard.label(
                        "Brand Profile",
                        24,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        "Manage your brand information, image and business details.",
                        12,
                        BrandDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // PROFILE IMAGE CARD
        // =====================================================

        VBox imageCard =
                BrandDashboard.card();

        Label imageTitle =
                BrandDashboard.label(
                        "Brand Image",
                        18,
                        BrandDashboard.WHITE,
                        true
                );

        Label imageSubtitle =
                BrandDashboard.label(
                        "Add your brand logo or business image.",
                        11,
                        BrandDashboard.MUTED,
                        false
                );

        // =====================================================
        // IMAGE PREVIEW
        // =====================================================

        StackPane imageBox =
                new StackPane();

        imageBox.setPrefSize(
                170,
                170
        );

        imageBox.setMaxSize(
                170,
                170
        );

        imageBox.setStyle(
                "-fx-background-color:" +
                BrandDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:20;" +
                "-fx-border-color:" +
                BrandDashboard.BORDER +
                ";" +
                "-fx-border-radius:20;"
        );

        brandImage.setFitWidth(150);
        brandImage.setFitHeight(150);

        brandImage.setPreserveRatio(true);
        brandImage.setSmooth(true);

        Label placeholder =
                BrandDashboard.label(
                        "BRAND",
                        20,
                        BrandDashboard.MUTED,
                        true
                );

        imageBox.getChildren().add(
                placeholder
        );

        // =====================================================
        // IMAGE BUTTON
        // =====================================================

        Button chooseImage =
                BrandDashboard.primaryButton(
                        "Choose Brand Image"
                );

        chooseImage.setOnAction(
                e -> chooseBrandImage(
                        imageBox,
                        placeholder
                )
        );

        imageStatus.setStyle(
                "-fx-text-fill:" +
                BrandDashboard.MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        VBox imageInfo =
                new VBox(
                        8,
                        imageTitle,
                        imageSubtitle,
                        chooseImage,
                        imageStatus
                );

        HBox imageSection =
                new HBox(
                        22,
                        imageBox,
                        imageInfo
                );

        imageSection.setAlignment(
                Pos.CENTER_LEFT
        );

        imageCard.getChildren().addAll(
                imageSection
        );

        // =====================================================
        // BRAND INFORMATION
        // =====================================================

        VBox informationCard =
                BrandDashboard.card();

        informationCard.getChildren().add(
                BrandDashboard.label(
                        "Business Information",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        TextField brandName =
                field(
                        "Brand Name",
                        "Enter brand name"
                );

        TextField ownerName =
                field(
                        "Owner / Contact Person",
                        "Enter owner name"
                );

        TextField email =
                field(
                        "Business Email",
                        "Enter business email"
                );

        TextField phone =
                field(
                        "Phone Number",
                        "Enter phone number"
                );

        TextField location =
                field(
                        "Business Location",
                        "Enter city / state"
                );

        TextField website =
                field(
                        "Website",
                        "https://example.com"
                );

        informationCard.getChildren().addAll(

                fieldLabel(
                        "Brand Name"
                ),
                brandName,

                fieldLabel(
                        "Owner / Contact Person"
                ),
                ownerName,

                fieldLabel(
                        "Business Email"
                ),
                email,

                fieldLabel(
                        "Phone Number"
                ),
                phone,

                fieldLabel(
                        "Business Location"
                ),
                location,

                fieldLabel(
                        "Website"
                ),
                website
        );

        // =====================================================
        // ABOUT BRAND
        // =====================================================

        VBox aboutCard =
                BrandDashboard.card();

        aboutCard.getChildren().add(
                BrandDashboard.label(
                        "About Brand",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        TextArea about =
                new TextArea();

        about.setPromptText(
                "Tell organizers and travelers about your brand..."
        );

        about.setPrefRowCount(6);

        about.setWrapText(true);

        about.setStyle(
                BrandDashboard.inputStyle()
        );

        aboutCard.getChildren().add(
                about
        );

        // =====================================================
        // SERVICES
        // =====================================================

        VBox servicesCard =
                BrandDashboard.card();

        servicesCard.getChildren().add(

                BrandDashboard.label(
                        "Brand Services",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        CheckBox photography =
                serviceCheckBox(
                        "Photography"
                );

        CheckBox videography =
                serviceCheckBox(
                        "Videography"
                );

        CheckBox socialMedia =
                serviceCheckBox(
                        "Social Media Promotion"
                );

        CheckBox travelContent =
                serviceCheckBox(
                        "Travel Content"
                );

        CheckBox guiding =
                serviceCheckBox(
                        "Travel / Tour Guiding"
                );

        servicesCard.getChildren().addAll(
                photography,
                videography,
                socialMedia,
                travelContent,
                guiding
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        HBox actions =
                new HBox(12);

        Button save =
                BrandDashboard.primaryButton(
                        "Save Brand Profile"
                );

        Button cancel =
                BrandDashboard.outlineButton(
                        "Back"
                );

        save.setOnAction(
                e -> {

                    showAlert(
                            "Profile Saved",
                            "Your brand profile has been updated successfully."
                    );
                }
        );

        cancel.setOnAction(
                e -> dashboard.showHome()
        );

        actions.getChildren().addAll(
                save,
                cancel
        );

        // =====================================================
        // MAIN
        // =====================================================

        getChildren().addAll(
                header,
                imageCard,
                informationCard,
                aboutCard,
                servicesCard,
                actions
        );
    }

    // =========================================================
    // CHOOSE IMAGE
    // =========================================================

    private void chooseBrandImage(
            StackPane imageBox,
            Label placeholder
    ) {

        FileChooser chooser =
                new FileChooser();

        chooser.setTitle(
                "Choose Brand Image"
        );

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Image Files",
                        "*.png",
                        "*.jpg",
                        "*.jpeg",
                        "*.webp"
                )
        );

        File file =
                chooser.showOpenDialog(
                        getScene() == null
                                ? null
                                : getScene().getWindow()
                );

        if (file == null) {
            return;
        }

        Image image =
                new Image(
                        file.toURI().toString()
                );

        brandImage.setImage(
                image
        );

        imageBox.getChildren().clear();

        imageBox.getChildren().add(
                brandImage
        );

        imageStatus.setText(
                file.getName()
        );

        imageStatus.setStyle(
                "-fx-text-fill:" +
                BrandDashboard.GREEN +
                ";" +
                "-fx-font-size:11px;"
        );
    }

    // =========================================================
    // FIELD
    // =========================================================

    private TextField field(
            String title,
            String prompt
    ) {

        TextField field =
                new TextField();

        field.setPromptText(
                prompt
        );

        field.setPrefHeight(42);

        field.setStyle(
                BrandDashboard.inputStyle()
        );

        return field;
    }

    // =========================================================
    // FIELD LABEL
    // =========================================================

    private Label fieldLabel(
            String text
    ) {

        return BrandDashboard.label(
                text,
                11,
                BrandDashboard.MUTED,
                true
        );
    }

    // =========================================================
    // SERVICE CHECKBOX
    // =========================================================

    private CheckBox serviceCheckBox(
            String text
    ) {

        CheckBox box =
                new CheckBox(text);

        box.setStyle(
                "-fx-text-fill:" +
                BrandDashboard.TEXT +
                ";" +
                "-fx-font-size:12px;"
        );

        return box;
    }

    // =========================================================
    // ALERT
    // =========================================================

    private void showAlert(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }
}