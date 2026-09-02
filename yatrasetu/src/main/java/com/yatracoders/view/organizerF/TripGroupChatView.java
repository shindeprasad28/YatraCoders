package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class TripGroupChatView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    private static VBox message(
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

    public Scene getTripGroupChatViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

viewRoot.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Trip Group Chat",
                        "Organizer + confirmed travelers only."
                )
        );

        // =====================================================
        // CHAT CARD
        // =====================================================

        VBox chat =
                OrganizerDashboard.card();

        // Same compact card spacing
        chat.setSpacing(8);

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

        // =====================================================
        // MESSAGES
        // =====================================================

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

        // =====================================================
        // MESSAGE INPUT
        // =====================================================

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

        viewRoot.getChildren().add(
                chat
        );

            // Same page spacing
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
                "Trip Operations"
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