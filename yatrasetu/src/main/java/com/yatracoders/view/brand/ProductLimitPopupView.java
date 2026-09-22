package com.yatracoders.view.brand;

import com.yatracoders.view.HomeStage;

import com.yatracoders.controller.BrandProductController;
import com.yatracoders.controller.SubscriptionController;
import com.yatracoders.model.Subscription;
import com.yatracoders.view.Login;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

/** Separate popup scene for brand product-limit and login messages. */
public final class ProductLimitPopupView {
    private final BrandProductController productController = new BrandProductController();
    private final SubscriptionController subscriptionController = new SubscriptionController();

    public void show(String title, String message, boolean upgrade, Runnable afterUpgrade) {
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        if (HomeStage.homeStage != null) {
            stage.initOwner(HomeStage.homeStage);
        }
        stage.setTitle(title);
        stage.setResizable(false);

        int used = 0;
        int limit = 1;
        if (upgrade && Login.getCurrentUser() != null) {
            String uid = Login.getCurrentUser().getUid();
            Subscription subscription = subscriptionController.getOrCreate(
                    uid, "", null, "Brand");
            used = productController.getBrandProductCount(uid);
            limit = Math.max(1, subscriptionController.getBrandProductLimit(subscription));
        }

        VBox root = new VBox(12);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(24));
        root.setPrefWidth(460);
        root.setStyle("-fx-background-color:#0f1413; -fx-background-radius:16;");

        Label icon = new Label("▲");
        icon.setStyle("-fx-text-fill:#fb7185; -fx-font-size:25px; -fx-font-weight:bold;");

        Label badge = new Label("●  FREE PLAN");
        badge.setStyle("-fx-background-color:rgba(255,255,255,0.06);" +
                "-fx-text-fill:#dec1b1; -fx-font-size:10px; -fx-font-weight:bold;" +
                "-fx-padding:4 9 4 9; -fx-background-radius:12;");

        Label heading = new Label(upgrade ? "Product Limit Reached" : title);
        heading.setWrapText(true);
        heading.setAlignment(Pos.CENTER);
        heading.setStyle("-fx-text-fill:white; -fx-font-size:20px; -fx-font-weight:bold;");

        Label subtitle = new Label(upgrade
                ? "You have reached the maximum number of products\nallowed on your current plan."
                : message);
        subtitle.setWrapText(true);
        subtitle.setAlignment(Pos.CENTER);
        subtitle.setStyle("-fx-text-fill:#dec1b1; -fx-font-size:13px;");

        VBox usage = new VBox(10);
        usage.setPadding(new Insets(15));
        usage.setStyle("-fx-background-color:#141a18; -fx-border-color:#881337;" +
                "-fx-border-width:1; -fx-background-radius:12; -fx-border-radius:12;");

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        Label usedText = new Label("PRODUCTS USED");
        usedText.setStyle("-fx-text-fill:#dec1b1; -fx-font-size:11px; -fx-font-weight:bold;");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label count = new Label(used + " / " + limit + " Max");
        count.setStyle("-fx-text-fill:#fb7185; -fx-font-size:14px; -fx-font-weight:bold;");
        header.getChildren().addAll(usedText, spacer, count);

        ProgressBar progress = new ProgressBar(Math.min(1.0, (double) used / Math.max(1, limit)));
        progress.setMaxWidth(Double.MAX_VALUE);
        progress.setPrefHeight(7);
        progress.setStyle("-fx-accent:#e11d48; -fx-control-inner-background:#252c29;");
        usage.getChildren().addAll(header, progress,
                new Label("ⓘ  Your Free plan allows only " + limit + " product listing."));

        VBox actions = new VBox(10);
        actions.setMaxWidth(Double.MAX_VALUE);
        if (upgrade) {
            Button upgradeButton = new Button("⚡  Upgrade to Premium");
            upgradeButton.setMaxWidth(Double.MAX_VALUE);
            upgradeButton.setPrefHeight(42);
            upgradeButton.setStyle("-fx-background-color:#e11d48; -fx-text-fill:white;" +
                    "-fx-font-size:13px; -fx-font-weight:bold; -fx-background-radius:11;");
            upgradeButton.setOnAction(e -> {
                stage.close();
                if (afterUpgrade != null) afterUpgrade.run();
            });
            actions.getChildren().add(upgradeButton);
        }

        root.getChildren().addAll(icon, badge, heading, subtitle, usage, actions);
        Scene popupScene = new Scene(root);
        popupScene.setFill(javafx.scene.paint.Color.TRANSPARENT);
        stage.setScene(popupScene);
        stage.showAndWait();
    }
}
