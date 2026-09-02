package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CustomTripChatView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    // =========================================================
    // CONVERSATION ITEM
    // =========================================================

    private VBox conversation(
            String name,
            String last,
            boolean active
    ) {

        VBox c =
                new VBox(
                        4,
                        OrganizerDashboard.label(
                                name,
                                13,
                                OrganizerDashboard.TEXT,
                                true
                        ),
                        OrganizerDashboard.label(
                                last,
                                11,
                                OrganizerDashboard.MUTED,
                                false
                        )
                );

        c.setPadding(
                new Insets(
                        12
                )
        );

        c.setStyle(
                "-fx-background-color:" +
                        (
                                active
                                        ? OrganizerDashboard.GREEN_DARK
                                        : OrganizerDashboard.CARD_2
                        ) +
                        ";" +
                        "-fx-background-radius:10;"
        );

        return c;
    }

    // =========================================================
    // MESSAGE BUBBLE
    // =========================================================

    private Label bubble(
            String text,
            boolean own
    ) {

        Label label =
                OrganizerDashboard.label(
                        text,
                        12,
                        OrganizerDashboard.TEXT,
                        false
                );

        label.setPadding(
                new Insets(
                        10
                )
        );

        label.setMaxWidth(
                450
        );

        label.setWrapText(
                true
        );

        label.setStyle(
                "-fx-background-color:" +
                        (
                                own
                                        ? OrganizerDashboard.GREEN_DARK
                                        : OrganizerDashboard.CARD_2
                        ) +
                        ";" +
                        "-fx-background-radius:12;"
        );

        return label;
    }

    // =========================================================
    // QUOTE DIALOG
    // =========================================================

    private void showQuoteDialog() {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Create Custom Trip Quote"
        );

        VBox box =
                new VBox(
                        10
                );

        TextField price =
                new TextField();

        price.setPromptText(
                "Total price"
        );

        price.setStyle(
                OrganizerDashboard.inputStyle()
        );

        TextArea notes =
                new TextArea();

        notes.setPromptText(
                "Quote notes and inclusions"
        );

        notes.setWrapText(
                true
        );

        notes.setStyle(
                OrganizerDashboard.inputStyle()
        );

        box.getChildren().addAll(

                OrganizerDashboard.label(
                        "Quote",
                        18,
                        OrganizerDashboard.TEXT,
                        true
                ),

                price,

                notes
        );

        dialog.getDialogPane()
                .setContent(
                        box
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        ButtonType.CANCEL,
                        ButtonType.OK
                );

        dialog.showAndWait();
    }


    public Scene getCustomTripChatViewScene(Runnable callBackScene) {

        VBox root = new VBox();

// PAGE LAYOUT

        root.setSpacing(20);

        root.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        root.setFillWidth(true);

    

        callBack = callBackScene;


        // =====================================================
        // PAGE HEADER
        // =====================================================

        root.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Private Custom Trip Chats",
                        "Private Traveler ↔ Organizer negotiation before the final quote."
                )
        );

        // =====================================================
        // MAIN CHAT LAYOUT
        // =====================================================

        HBox layout =
                new HBox(
                        16
                );

        layout.setAlignment(
                Pos.TOP_LEFT
        );

        // =====================================================
        // CONVERSATIONS LIST
        // =====================================================

        VBox chats =
                OrganizerDashboard.card();

        chats.setPrefWidth(
                310
        );

        chats.setSpacing(
                8
        );

        chats.getChildren().add(
                OrganizerDashboard.label(
                        "CONVERSATIONS",
                        11,
                        OrganizerDashboard.GREEN,
                        true
                )
        );

        chats.getChildren().addAll(

                conversation(
                        "Rahul Patil",
                        "Can we add one more day?",
                        true
                ),

                conversation(
                        "Sana Kulkarni",
                        "I sent the updated budget.",
                        false
                ),

                conversation(
                        "Aarav Mehta",
                        "Quote received.",
                        false
                )
        );

        // =====================================================
        // ACTIVE CONVERSATION
        // =====================================================

        VBox conversation =
                OrganizerDashboard.card();

        conversation.setPrefWidth(
                650
        );

        conversation.setSpacing(
                8
        );

        conversation.getChildren().addAll(

                OrganizerDashboard.label(
                        "Rahul Patil",
                        18,
                        OrganizerDashboard.TEXT,
                        true
                ),

                OrganizerDashboard.label(
                        "Himachal • 5 Days • 4 Travelers",
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        // =====================================================
        // MESSAGES
        // =====================================================

        VBox messages =
                new VBox(
                        10
                );

        messages.getChildren().add(

                bubble(
                        "Hi, we want a private Himachal trip for 4 people.",
                        false
                )
        );

        messages.getChildren().add(

                bubble(
                        "Sure. I can customize the itinerary according to your budget.",
                        true
                )
        );

        messages.getChildren().add(

                bubble(
                        "Can we add one more day and include a local guide?",
                        false
                )
        );

        conversation.getChildren().add(
                messages
        );

        // =====================================================
        // MESSAGE INPUT
        // =====================================================

        TextArea input =
                new TextArea();

        input.setPromptText(
                "Write a private message..."
        );

        input.setPrefRowCount(
                3
        );

        input.setWrapText(
                true
        );

        input.setStyle(
                OrganizerDashboard.inputStyle()
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        Button send =
                OrganizerDashboard.primaryButton(
                        "Send Message"
                );

        Button quote =
                OrganizerDashboard.outlineButton(
                        "Create Quote"
                );

        quote.setOnAction(
                e -> showQuoteDialog()
        );

        HBox actions =
                new HBox(
                        8,
                        send,
                        quote
                );

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        conversation.getChildren().addAll(
                input,
                actions
        );

        // =====================================================
        // ADD MAIN LAYOUT
        // =====================================================

        layout.getChildren().addAll(
                chats,
                conversation
        );

        HBox.setHgrow(
                conversation,
                Priority.ALWAYS
        );

        root.getChildren().add(
                layout
        );
    
        OrganizerSidebar.SceneHolder sceneHolder =
                new OrganizerSidebar.SceneHolder();

        OrganizerSidebar sidebar =
                new OrganizerSidebar();

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Chats"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Custom Trip Chat",
                        "Manage traveler requests and custom trip conversations."
                )
        );

        pageRoot.setCenter(
                root
        );

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        sceneHolder.setScene(
                scene
        );

        return scene;
    }
}
