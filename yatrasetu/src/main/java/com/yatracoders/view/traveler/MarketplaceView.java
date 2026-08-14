package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MarketplaceView extends BorderPane {

    public MarketplaceView() {

        setStyle("-fx-background-color:#07130F;");

        VBox content = new VBox(20);
        content.setPadding(new Insets(30));

        Label title = new Label("Adventure Marketplace");

        title.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Label sub = new Label(
                "Authentic gear from verified adventure brands."
        );

        sub.setStyle(
                "-fx-text-fill:#8EA49A;"
        );

        FlowPane products = new FlowPane(18, 18);

        products.getChildren().addAll(
                product("Trekking Backpack", "₹2,499"),
                product("Waterproof Jacket", "₹1,999"),
                product("Trail Shoes", "₹3,499"),
                product("Adventure Headlamp", "₹899")
        );

        content.getChildren().addAll(
                title,
                sub,
                products
        );

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle(
                "-fx-background:#07130F;" +
                "-fx-background-color:#07130F;"
        );

        setCenter(scroll);
    }

    private VBox product(
            String name,
            String price
    ) {

        VBox card = new VBox(10);

        card.setPrefWidth(240);
        card.setPadding(new Insets(18));

        card.setStyle(
                "-fx-background-color:#0D2119;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#193B2C;" +
                "-fx-border-radius:14;"
        );

        Label icon = new Label("🎒");
        icon.setStyle("-fx-font-size:40px;");

        Label productName = new Label(name);

        productName.setStyle(
                "-fx-text-fill:#F4F7F3;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );

        Label cost = new Label(price);

        cost.setStyle(
                "-fx-text-fill:#30E36B;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        Button cart = new Button(
                "Add to Cart"
        );

        cart.setMaxWidth(
                Double.MAX_VALUE
        );

        cart.setStyle(
                "-fx-background-color:#F28B35;" +
                "-fx-text-fill:#1A1008;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;"
        );

        card.getChildren().addAll(
                icon,
                productName,
                cost,
                cart
        );

        return card;
    }
}