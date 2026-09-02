package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class CustomTripRequestsView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    // =========================================================
    // BUILD
    // =========================================================


    // =========================================================
    // REQUEST CARD
    // =========================================================

    private VBox request(
            String traveler,
            String destination,
            String group,
            String budget,
            String status
    ) {

        VBox card =
                OrganizerDashboard.card();

        card.setSpacing(8);

        // =====================================================
        // HEADER
        // =====================================================

        HBox header =
                new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        Label travelerLabel =
                OrganizerDashboard.label(
                        traveler,
                        18,
                        OrganizerDashboard.TEXT,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                OrganizerDashboard.label(
                        status,
                        12,
                        status.equals("Quote Sent")
                                ? OrganizerDashboard.GREEN
                                : OrganizerDashboard.ORANGE_LIGHT,
                        true
                );

        header.getChildren().addAll(
                travelerLabel,
                spacer,
                statusLabel
        );

        // =====================================================
        // DETAILS
        // =====================================================

        Label destinationLabel =
                OrganizerDashboard.label(
                        destination,
                        14,
                        OrganizerDashboard.TEXT,
                        false
                );

        Label groupLabel =
                OrganizerDashboard.label(
                        group,
                        13,
                        OrganizerDashboard.MUTED,
                        false
                );

        Label budgetLabel =
                OrganizerDashboard.label(
                        budget,
                        13,
                        OrganizerDashboard.GREEN,
                        true
                );

        card.getChildren().addAll(
                header,
                destinationLabel,
                groupLabel,
                budgetLabel
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        HBox actions =
                new HBox(8);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        // =====================================================
        // PRIVATE CHAT
        // =====================================================

        Button chatButton =
                OrganizerDashboard.primaryButton(
                        status.equals("New Request")
                                ? "Accept & Chat"
                                : "Open Private Chat"
                );

        chatButton.setOnAction(
                e -> navigation.showCustomTripChat(
                        scene,
                        traveler,
                        destination,
                        group,
                        budget,
                        status
                )
        );

        // =====================================================
        // REJECT
        // =====================================================

        Button reject =
                OrganizerDashboard.outlineButton(
                        "Reject"
                );

        reject.setOnAction(
                e -> {

                    statusLabel.setText(
                            "Rejected"
                    );

                    statusLabel.setStyle(
                            "-fx-text-fill:" +
                                    OrganizerDashboard.MUTED +
                                    ";" +
                                    "-fx-font-size:12px;" +
                                    "-fx-font-weight:bold;"
                    );

                    chatButton.setDisable(
                            true
                    );

                    reject.setDisable(
                            true
                    );

                    card.setOpacity(
                            0.6
                    );
                }
        );

        actions.getChildren().addAll(
                chatButton,
                reject
        );

        card.getChildren().add(
                actions
        );

        return card;
    }


    public Scene getCustomTripRequestsViewScene(Runnable callBackScene) {

        VBox root = new VBox();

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


        root.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Custom Trip Requests",
                        "Review traveler requests and negotiate privately before creating the final quote."
                )
        );

        root.getChildren().add(
                request(
                        "Rahul Patil",
                        "Himachal • 5 Days",
                        "4 Travelers",
                        "₹35,000 / person",
                        "New Request"
                )
        );

        root.getChildren().add(
                request(
                        "Sana Kulkarni",
                        "Konkan • 3 Days",
                        "6 Travelers",
                        "₹12,000 / person",
                        "Negotiating"
                )
        );

        root.getChildren().add(
                request(
                        "Aarav Mehta",
                        "Ladakh • 7 Days",
                        "2 Travelers",
                        "₹70,000 / person",
                        "Quote Sent"
                )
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
                        "Trip Operations"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Custom Trip Requests",
                        "Review and manage incoming custom trip requests."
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
