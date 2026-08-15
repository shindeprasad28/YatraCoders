package com.yatracoders.view.traveler;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class SettingsView extends VBox {

    public SettingsView() {

        setSpacing(18);
        setPadding(new Insets(5, 0, 30, 0));

        getChildren().addAll(
                section(
                        "Account",
                        "Manage your name, email and profile information."
                ),
                section(
                        "Privacy",
                        "Control who can see your profile, posts and activity."
                ),
                section(
                        "Notifications",
                        "Booking, payment, community and trip alerts."
                ),
                section(
                        "Security",
                        "Password, login sessions and account protection."
                ),
                section(
                        "Payment Methods",
                        "Manage saved payment methods."
                ),
                section(
                        "Theme",
                        "YatraSetu currently uses the premium dark adventure theme."
                )
        );
    }

    private HBox section(
            String title,
            String description
    ) {

        HBox row = new HBox(20);

        VBox text = new VBox(6);

        text.getChildren().addAll(
                TravelerDashboard.label(
                        title,
                        16,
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

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button edit =
                TravelerDashboard.outlineButton(
                        "Manage"
                );

        row.getChildren().addAll(
                text,
                spacer,
                edit
        );

        row.setPadding(
                new Insets(20)
        );

        row.setStyle(
                TravelerDashboard.cardStyle()
        );

        return row;
    }
}