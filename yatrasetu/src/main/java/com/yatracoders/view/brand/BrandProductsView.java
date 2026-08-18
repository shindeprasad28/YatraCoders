package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class BrandProductsView extends VBox {

    private final BrandDashboard dashboard;

    public BrandProductsView(BrandDashboard dashboard) {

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

        Label title = BrandDashboard.label(
                "Products",
                25,
                BrandDashboard.WHITE,
                true
        );

        Label subtitle = BrandDashboard.label(
                "Create and manage products and brand offerings shown to travelers.",
                13,
                BrandDashboard.MUTED,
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

        Button addProduct =
                BrandDashboard.primaryButton(
                        "+ Add New Product"
                );

        addProduct.setOnAction(
                e -> showAddProductDialog()
        );

        topActions.getChildren().add(
                addProduct
        );

        // =====================================================
        // SERVICE CARDS
        // =====================================================

        VBox products = new VBox(14);

        products.getChildren().addAll(

                productCard(
                        "Travel Photography",
                        "Professional photography for treks, trips and travel campaigns.",
                        "₹8,000 / trip",
                        "Travelers",
                        "Active"
                ),

                productCard(
                        "Trek Guide",
                        "Experienced local guide for trekking and adventure trips.",
                        "₹2,500 / day",
                        "Travelers",
                        "Active"
                ),

                productCard(
                        "Drone Videography",
                        "Aerial drone photography and cinematic travel footage.",
                        "₹12,000 / project",
                        "Travelers • Brands",
                        "Active"
                ),

                productCard(
                        "Travel Reels",
                        "Short-form reels and social media content for travel brands.",
                        "₹5,000 / reel",
                        "Brands • Travelers",
                        "Draft"
                )
        );

        // =====================================================
        // INFORMATION
        // =====================================================

        VBox infoCard = BrandDashboard.card();

        infoCard.getChildren().addAll(

                BrandDashboard.label(
                        "Product Visibility",
                        17,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        "Your active products can be discovered by travelers and brands.",
                        12,
                        BrandDashboard.MUTED,
                        false
                ),

                BrandDashboard.label(
                        "Travelers can approach you directly for their trips, " +
                        "and brands can request your products for campaigns and projects.",
                        12,
                        BrandDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                topActions,
                products,
                infoCard
        );
    }

    // =========================================================
    // SERVICE CARD
    // =========================================================

    private VBox productCard(
            String productName,
            String description,
            String price,
            String clients,
            String status
    ) {

        VBox card = BrandDashboard.card();

        HBox top = new HBox();

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox info = new VBox(5);

        info.getChildren().addAll(

                BrandDashboard.label(
                        productName,
                        17,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        description,
                        11,
                        BrandDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                BrandDashboard.label(
                        "● " + status,
                        11,
                        status.equals("Active")
                                ? BrandDashboard.GREEN
                                : BrandDashboard.ORANGE,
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
                BrandDashboard.outlineButton(
                        "Edit"
                );

        Button toggle =
                BrandDashboard.outlineButton(
                        status.equals("Active")
                                ? "Deactivate"
                                : "Activate"
                );

        Button delete =
                BrandDashboard.outlineButton(
                        "Delete"
                );

        edit.setOnAction(
                e -> showEditProductDialog(productName)
        );

        toggle.setOnAction(
                e -> toggleProduct(productName, status)
        );

        delete.setOnAction(
                e -> deleteProduct(productName)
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

                BrandDashboard.label(
                        title,
                        9,
                        BrandDashboard.MUTED,
                        true
                ),

                BrandDashboard.label(
                        value,
                        12,
                        BrandDashboard.WHITE,
                        true
                )
        );

        return box;
    }

    // =========================================================
    // ADD SERVICE
    // =========================================================

    private void showAddProductDialog() {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Add New Product"
        );

        dialog.setHeaderText(
                "Create a new brand product"
        );

        VBox form = new VBox(12);

        form.setPadding(
                new Insets(10)
        );

        TextField name =
                new TextField();

        name.setPromptText(
                "Product name"
        );

        TextField price =
                new TextField();

        price.setPromptText(
                "Price e.g. ₹5000 / project"
        );

        TextArea description =
                new TextArea();

        description.setPromptText(
                "Describe your product..."
        );

        description.setPrefRowCount(
                4
        );

        ComboBox<String> audience =
                new ComboBox<>();

        audience.getItems().addAll(
                "Travelers",
                "Brands",
                "Travelers • Brands"
        );

        audience.setValue(
                "Travelers"
        );

        form.getChildren().addAll(

                BrandDashboard.label(
                        "Product Name",
                        11,
                        BrandDashboard.MUTED,
                        true
                ),

                name,

                BrandDashboard.label(
                        "Price",
                        11,
                        BrandDashboard.MUTED,
                        true
                ),

                price,

                BrandDashboard.label(
                        "Description",
                        11,
                        BrandDashboard.MUTED,
                        true
                ),

                description,

                BrandDashboard.label(
                        "Available For",
                        11,
                        BrandDashboard.MUTED,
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
                                    "Product",
                                    "Product name cannot be empty."
                            );

                            return null;
                        }

                        if (price.getText().trim().isEmpty()) {

                            showAlert(
                                    "Product",
                                    "Please enter a price."
                            );

                            return null;
                        }

                        showAlert(
                                "Product Added",
                                "Your new product has been created successfully."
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

    private void showEditProductDialog(
            String productName
    ) {

        TextInputDialog dialog =
                new TextInputDialog(
                        productName
                );

        dialog.setTitle(
                "Edit Product"
        );

        dialog.setHeaderText(
                "Edit your product"
        );

        dialog.setContentText(
                "Product name:"
        );

        dialog.showAndWait()
                .ifPresent(
                        value -> {

                            if (!value.trim().isEmpty()) {

                                showAlert(
                                        "Product Updated",
                                        "Product \"" +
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

    private void toggleProduct(
            String productName,
            String currentStatus
    ) {

        String newStatus =
                currentStatus.equals("Active")
                        ? "deactivated"
                        : "activated";

        showAlert(
                "Product Status",
                productName +
                " has been " +
                newStatus +
                "."
        );
    }

    // =========================================================
    // DELETE
    // =========================================================

    private void deleteProduct(
            String productName
    ) {

        Alert confirm =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        confirm.setTitle(
                "Delete Product"
        );

        confirm.setHeaderText(
                "Delete " + productName + "?"
        );

        confirm.setContentText(
                "This product will be removed from your product list."
        );

        confirm.showAndWait()
                .ifPresent(
                        result -> {

                            if (result ==
                                    ButtonType.OK) {

                                showAlert(
                                        "Product Deleted",
                                        productName +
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