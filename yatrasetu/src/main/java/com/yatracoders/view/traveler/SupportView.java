package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class SupportView extends VBox {

    public SupportView() {

        setSpacing(20);
        setPadding(new Insets(5, 0, 30, 0));

        VBox header = new VBox(7);

        header.getChildren().addAll(
                TravelerDashboard.label(
                        "How can we help?",
                        27,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "We're here for your journey.",
                        13,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        FlowPane options = new FlowPane();

        options.setHgap(15);
        options.setVgap(15);

        options.getChildren().addAll(
                help("Booking Support", "Problems with a trip booking"),
                help("Payment Support", "Payment or refund related issue"),
                help("Trip Support", "Need help during your adventure"),
                help("Marketplace", "Orders, delivery and products"),
                help("Community", "Report or moderation issue"),
                help("Account", "Login and profile assistance")
        );

        TextArea message =
                new TextArea();

        message.setPromptText(
                "Describe your issue..."
        );

        message.setPrefRowCount(5);

        message.setStyle(
                "-fx-control-inner-background:#0B241B;" +
                "-fx-text-fill:#F5F4EE;" +
                "-fx-prompt-text-fill:#71847B;" +
                "-fx-border-color:#164B38;"
        );

        Button submit =
                TravelerDashboard.primaryButton(
                        "Submit Support Request"
                );

        getChildren().addAll(
                header,
                options,
                message,
                submit
        );
    }

    private VBox help(
            String title,
            String description
    ) {

        VBox box = new VBox(7);

        box.setPrefWidth(300);
        box.setPadding(new Insets(20));

        box.setStyle(
                TravelerDashboard.cardStyle()
        );

        box.getChildren().addAll(
                TravelerDashboard.label(
                        title,
                        15,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        description,
                        12,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        return box;
    }
}