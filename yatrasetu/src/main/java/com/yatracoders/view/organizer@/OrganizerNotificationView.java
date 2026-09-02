package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class OrganizerNotificationView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    private VBox notification(
            String title,
            String message,
            String time,
            boolean unread
    ) {

        VBox card =
                new VBox(5);

        card.setPadding(
                new Insets(13)
        );

        String background =
                unread
                        ? "#15251C"
                        : OrganizerDashboard.CARD;

        card.setStyle(
                "-fx-background-color:" +
                        background +
                        ";" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:" +
                        OrganizerDashboard.BORDER +
                        ";" +
                        "-fx-border-radius:12;"
        );

        HBox top =
                new HBox(8);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label dot =
                OrganizerDashboard.label(
                        unread ? "●" : "○",
                        10,
                        unread
                                ? OrganizerDashboard.ORANGE
                                : OrganizerDashboard.MUTED,
                        true
                );

        Label titleLabel =
                OrganizerDashboard.label(
                        title,
                        13,
                        OrganizerDashboard.WHITE,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label timeLabel =
                OrganizerDashboard.label(
                        time,
                        10,
                        OrganizerDashboard.MUTED,
                        false
                );

        top.getChildren().addAll(
                dot,
                titleLabel,
                spacer,
                timeLabel
        );

        Label messageLabel =
                OrganizerDashboard.label(
                        message,
                        11,
                        OrganizerDashboard.MUTED,
                        false
                );

        card.getChildren().addAll(
                top,
                messageLabel
        );

        return card;
    }

    private void markAllRead() {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Notifications"
        );

        alert.setHeaderText(null);

        alert.setContentText(
                "All notifications marked as read."
        );

        alert.showAndWait();
    }


    public Scene getOrganizerNotificationViewScene(Runnable callBackScene) {

        VBox root = new VBox();

root.setSpacing(12);
        root.setPadding(new Insets(20));
        root.setMaxWidth(700);


        callBack = callBackScene;


        HBox header = new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox heading = new VBox(3);

        heading.getChildren().addAll(

                OrganizerDashboard.label(
                        "Notifications",
                        21,
                        OrganizerDashboard.WHITE,
                        true
                ),

                OrganizerDashboard.label(
                        "Recent organizer updates",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button markAll =
                OrganizerDashboard.outlineButton(
                        "Mark all read"
                );

        markAll.setOnAction(
                e -> markAllRead()
        );

        header.getChildren().addAll(
                heading,
                spacer,
                markAll
        );

        VBox notificationList =
                new VBox(10);

        notificationList.getChildren().addAll(

                notification(
                        "Custom Trip Request",
                        "A traveler sent a new custom trip request.",
                        "2 min ago",
                        true
                ),

                notification(
                        "Brand Sponsorship",
                        "MountainPro sent a sponsorship request.",
                        "18 min ago",
                        true
                ),

                notification(
                        "Booking Confirmed",
                        "A traveler confirmed the Manali Trek booking.",
                        "1 hour ago",
                        true
                ),

                notification(
                        "New Message",
                        "You received a message from Rahul.",
                        "3 hours ago",
                        false
                ),

                notification(
                        "Subscription",
                        "Your Organizer subscription is active.",
                        "Yesterday",
                        false
                )
        );

        Button close =
                OrganizerDashboard.outlineButton(
                        "Close"
                );

        close.setOnAction(
                e -> if (callBack != null) { callBack.run(); }
        );

        HBox bottom =
                new HBox(close);

        bottom.setAlignment(
                Pos.CENTER_RIGHT
        );

        root.getChildren().addAll(
                header,
                notificationList,
                bottom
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
                        "Dashboard"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Notifications",
                        "Review important organizer updates and notifications."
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
