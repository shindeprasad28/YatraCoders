package com.yatracoders.view.organizerF;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class TripGroupsView {

    private Scene scene;
    private Runnable callBack;


    private static VBox viewRoot =
            new VBox();
private static boolean built = false;

    

    

    private static VBox group(
            String name,
            String members,
            String type,
            String image
    ) {

        VBox c =
                OrganizerDashboard.card();

        c.setPrefWidth(
                650
        );

        // Same compact card spacing
        c.setSpacing(8);

        HBox top =
                new HBox(
                        15
                );

        top.getChildren().add(
                OrganizerDashboard.tripImage(
                        image,
                        180,
                        105
                )
        );

        VBox info =
                new VBox(
                        7,
                        OrganizerDashboard.label(
                                name,
                                17,
                                OrganizerDashboard.TEXT,
                                true
                        ),
                        OrganizerDashboard.label(
                                members,
                                12,
                                OrganizerDashboard.MUTED,
                                false
                        ),
                        OrganizerDashboard.label(
                                type,
                                11,
                                OrganizerDashboard.GREEN,
                                true
                        )
                );

        top.getChildren().add(
                info
        );

        c.getChildren().add(
                top
        );

        Button open =
                OrganizerDashboard.primaryButton(
                        "Open Private Group"
                );

        open.setOnAction(
                e -> {
            Login.homeStage.setScene(
                new OrganizerChatsView().getOrganizerChatsViewScene(() -> Login.homeStage.setScene(scene))
        );
        }
        );

        c.getChildren().add(
                open
        );

        return c;
    }

    public Scene getTripGroupsViewScene(Runnable callBackScene) {
        callBack = callBackScene;
if (!built) {

viewRoot.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Private Trip Groups",
                        "Groups are created only after booking confirmation."
                )
        );

        viewRoot.getChildren().add(
                group(
                        "Rajmachi Night Trek",
                        "12 confirmed travelers",
                        "Normal Trip",
                        "/assets/images/rajmachi.jpeg"
                )
        );

        viewRoot.getChildren().add(
                group(
                        "Himachal Custom Adventure",
                        "4 confirmed travelers",
                        "Custom Trip",
                        "/assets/images/konkan.jpeg"
                )
        );

        viewRoot.getChildren().add(
                group(
                        "Harihar Fort Sunrise",
                        "8 confirmed travelers",
                        "Normal Trip",
                        "/assets/images/harihar.jpeg"
                )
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