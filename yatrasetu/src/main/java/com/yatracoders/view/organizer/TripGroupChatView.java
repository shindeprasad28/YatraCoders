package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class TripGroupChatView extends VBox {

    public TripGroupChatView(
            OrganizerDashboard dashboard
    ) {

        setSpacing(18);

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Trip Group Chat",
                        "Organizer + confirmed travelers only."
                )
        );

        VBox chat =
                OrganizerDashboard.card();

        chat.getChildren().addAll(
                OrganizerDashboard.label(
                        "Rajmachi Night Trek",
                        19,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        "12 confirmed travelers",
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        chat.getChildren().add(
                message(
                        "Organizer",
                        "Meeting point is Lonavala station at 6:30 PM."
                )
        );

        chat.getChildren().add(
                message(
                        "Rohan",
                        "Should we carry rain jackets?"
                )
        );

        TextArea input =
                new TextArea();

        input.setPromptText(
                "Message the trip group..."
        );

        input.setStyle(
                OrganizerDashboard.inputStyle()
        );

        Button send =
                OrganizerDashboard.primaryButton(
                        "Send"
                );

        chat.getChildren().addAll(
                input,
                send
        );

        getChildren().add(chat);
    }

    private VBox message(
            String sender,
            String text
    ) {

        VBox b =
                new VBox(
                        3,
                        OrganizerDashboard.label(
                                sender,
                                11,
                                OrganizerDashboard.GREEN,
                                true
                        ),
                        OrganizerDashboard.label(
                                text,
                                13,
                                OrganizerDashboard.TEXT,
                                false
                        )
                );

        b.setPadding(
                new Insets(10)
        );

        b.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;"
        );

        return b;
    }
}