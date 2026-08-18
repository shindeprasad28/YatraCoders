package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PartnerServicesView extends VBox {

    private final PartnerDashboard dashboard;

    public PartnerServicesView(PartnerDashboard dashboard) {

        this.dashboard = dashboard;

        setSpacing(20);
        setPadding(new Insets(24, 32, 80, 36));

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = PartnerDashboard.label(
                "My Services",
                25,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Create and manage the services you offer to organizers and brands.",
                13,
                PartnerDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // TOP ACTIONS
        // =====================================================

        HBox topActions = new HBox();

        topActions.setAlignment(
                Pos.CENTER_RIGHT
        );

        Button addService =
                PartnerDashboard.primaryButton(
                        "+ Add New Service"
                );

        addService.setOnAction(
                e -> showAddServiceDialog()
        );

        topActions.getChildren().add(
                addService
        );

        // =====================================================
        // SERVICE CARDS
        // =====================================================

        VBox services = new VBox(14);

        services.getChildren().addAll(

                serviceCard(
                        "Travel Photography",
                        "Professional photography for treks, trips and travel campaigns.",
                        "₹8,000 / trip",
                        "Organizers",
                        "Active"
                ),

                serviceCard(
                        "Trek Guide",
                        "Experienced local guide for trekking and adventure trips.",
                        "₹2,500 / day",
                        "Organizers",
                        "Active"
                ),

                serviceCard(
                        "Drone Videography",
                        "Aerial drone photography and cinematic travel footage.",
                        "₹12,000 / project",
                        "Organizers • Brands",
                        "Active"
                ),

                serviceCard(
                        "Travel Reels",
                        "Short-form reels and social media content for travel brands.",
                        "₹5,000 / reel",
                        "Brands • Organizers",
                        "Draft"
                )
        );

        // =====================================================
        // INFORMATION
        // =====================================================

        VBox infoCard = PartnerDashboard.card();

        infoCard.getChildren().addAll(

                PartnerDashboard.label(
                        "Service Visibility",
                        17,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        "Your active services can be discovered by organizers and brands.",
                        12,
                        PartnerDashboard.MUTED,
                        false
                ),

                PartnerDashboard.label(
                        "Organizers can approach you directly for their trips, " +
                        "and brands can request your services for campaigns and projects.",
                        12,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                topActions,
                services,
                infoCard
        );
    }

    // =========================================================
    // SERVICE CARD
    // =========================================================

    private VBox serviceCard(
            String serviceName,
            String description,
            String price,
            String clients,
            String status
    ) {

        VBox card = PartnerDashboard.card();

        HBox top = new HBox();

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox info = new VBox(5);

        info.getChildren().addAll(

                PartnerDashboard.label(
                        serviceName,
                        17,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        description,
                        11,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                PartnerDashboard.label(
                        "● " + status,
                        11,
                        status.equals("Active")
                                ? PartnerDashboard.GREEN
                                : PartnerDashboard.ORANGE,
                        true
                );

        top.getChildren().addAll(
                info,
                spacer,
                statusLabel
        );

        // =====================================================
        // DETAILS
        // =====================================================

        HBox details = new HBox(35);

        details.getChildren().addAll(

                detail(
                        "PRICE",
                        price
                ),

                detail(
                        "AVAILABLE FOR",
                        clients
                )
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        HBox actions = new HBox(10);

        Button edit =
                PartnerDashboard.outlineButton(
                        "Edit"
                );

        Button toggle =
                PartnerDashboard.outlineButton(
                        status.equals("Active")
                                ? "Deactivate"
                                : "Activate"
                );

        Button delete =
                PartnerDashboard.outlineButton(
                        "Delete"
                );

        edit.setOnAction(
                e -> showEditServiceDialog(serviceName)
        );

        toggle.setOnAction(
                e -> toggleService(serviceName, status)
        );

        delete.setOnAction(
                e -> deleteService(serviceName)
        );

        actions.getChildren().addAll(
                edit,
                toggle,
                delete
        );

        card.getChildren().addAll(
                top,
                details,
                actions
        );

        return card;
    }

    // =========================================================
    // DETAIL
    // =========================================================

    private VBox detail(
            String title,
            String value
    ) {

        VBox box = new VBox(4);

        box.getChildren().addAll(

                PartnerDashboard.label(
                        title,
                        9,
                        PartnerDashboard.MUTED,
                        true
                ),

                PartnerDashboard.label(
                        value,
                        12,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        return box;
    }

    // =========================================================
    // ADD SERVICE
    // =========================================================

    private void showAddServiceDialog() {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Add New Service"
        );

        dialog.setHeaderText(
                "Create a new partner service"
        );

        VBox form = new VBox(12);

        form.setPadding(
                new Insets(10)
        );

        TextField name =
                new TextField();

        name.setPromptText(
                "Service name"
        );

        TextField price =
                new TextField();

        price.setPromptText(
                "Price e.g. ₹5000 / project"
        );

        TextArea description =
                new TextArea();

        description.setPromptText(
                "Describe your service..."
        );

        description.setPrefRowCount(
                4
        );

        ComboBox<String> audience =
                new ComboBox<>();

        audience.getItems().addAll(
                "Organizers",
                "Brands",
                "Organizers • Brands"
        );

        audience.setValue(
                "Organizers"
        );

        form.getChildren().addAll(

                PartnerDashboard.label(
                        "Service Name",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),

                name,

                PartnerDashboard.label(
                        "Price",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),

                price,

                PartnerDashboard.label(
                        "Description",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),

                description,

                PartnerDashboard.label(
                        "Available For",
                        11,
                        PartnerDashboard.MUTED,
                        true
                ),

                audience
        );

        dialog.getDialogPane().setContent(
                form
        );

        dialog.getDialogPane().getButtonTypes().addAll(
                ButtonType.CANCEL,
                ButtonType.OK
        );

        dialog.setResultConverter(
                button -> {

                    if (button == ButtonType.OK) {

                        if (name.getText().trim().isEmpty()) {

                            showAlert(
                                    "Service",
                                    "Service name cannot be empty."
                            );

                            return null;
                        }

                        if (price.getText().trim().isEmpty()) {

                            showAlert(
                                    "Service",
                                    "Please enter a price."
                            );

                            return null;
                        }

                        showAlert(
                                "Service Added",
                                "Your new service has been created successfully."
                        );
                    }

                    return button;
                }
        );

        dialog.showAndWait();
    }

    // =========================================================
    // EDIT
    // =========================================================

    private void showEditServiceDialog(
            String serviceName
    ) {

        TextInputDialog dialog =
                new TextInputDialog(
                        serviceName
                );

        dialog.setTitle(
                "Edit Service"
        );

        dialog.setHeaderText(
                "Edit your service"
        );

        dialog.setContentText(
                "Service name:"
        );

        dialog.showAndWait()
                .ifPresent(
                        value -> {

                            if (!value.trim().isEmpty()) {

                                showAlert(
                                        "Service Updated",
                                        "Service \"" +
                                        value.trim() +
                                        "\" has been updated."
                                );
                            }
                        }
                );
    }

    // =========================================================
    // TOGGLE
    // =========================================================

    private void toggleService(
            String serviceName,
            String currentStatus
    ) {

        String newStatus =
                currentStatus.equals("Active")
                        ? "deactivated"
                        : "activated";

        showAlert(
                "Service Status",
                serviceName +
                " has been " +
                newStatus +
                "."
        );
    }

    // =========================================================
    // DELETE
    // =========================================================

    private void deleteService(
            String serviceName
    ) {

        Alert confirm =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        confirm.setTitle(
                "Delete Service"
        );

        confirm.setHeaderText(
                "Delete " + serviceName + "?"
        );

        confirm.setContentText(
                "This service will be removed from your service list."
        );

        confirm.showAndWait()
                .ifPresent(
                        result -> {

                            if (result ==
                                    ButtonType.OK) {

                                showAlert(
                                        "Service Deleted",
                                        serviceName +
                                        " has been deleted."
                                );
                            }
                        }
                );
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

        alert.setTitle(
                title
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }
}