package com.yatracoders.view.organizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class SubscriptionView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    private VBox plan(
            String name,
            String price,
            String... features
    ) {

        VBox c =
                OrganizerDashboard.card();

        c.setPrefWidth(
                300
        );

        // Same compact card spacing
        c.setSpacing(
                8
        );

        c.getChildren().addAll(

                OrganizerDashboard.label(
                        name,
                        12,
                        OrganizerDashboard.GREEN,
                        true
                ),

                OrganizerDashboard.label(
                        price,
                        25,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        // =====================================================
        // FEATURES
        // =====================================================

        for (String feature : features) {

            c.getChildren().add(
                    OrganizerDashboard.label(
                            "✓ " + feature,
                            12,
                            OrganizerDashboard.MUTED,
                            false
                    )
            );
        }

        // =====================================================
        // PLAN ACTION
        // =====================================================

        Button select =
                OrganizerDashboard.primaryButton(
                        name.equals("PRO ORGANIZER")
                                ? "Current Plan"
                                : "Choose Plan"
                );

        select.setMaxWidth(
                Double.MAX_VALUE
        );

        c.getChildren().add(
                select
        );

        return c;
    }


    public Scene getSubscriptionViewScene(Runnable callBackScene) {

        VBox root = new VBox();

// Same page spacing
        root.setSpacing(20);

        // Same page padding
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
                        "Organizer Subscription",
                        "Choose the plan that fits your adventure business."
                )
        );

        // =====================================================
        // SUBSCRIPTION PLANS
        // =====================================================

        HBox plans =
                new HBox(
                        18
                );

        plans.setAlignment(
                Pos.TOP_LEFT
        );

        plans.getChildren().addAll(

                plan(
                        "STARTER",
                        "₹499 / month",
                        "Create treks",
                        "Basic analytics",
                        "Community"
                ),

                plan(
                        "PRO ORGANIZER",
                        "₹999 / month",
                        "Unlimited treks",
                        "Brand partnerships",
                        "Custom trip negotiations",
                        "Private groups",
                        "Advanced analytics"
                ),

                plan(
                        "BUSINESS",
                        "₹1,999 / month",
                        "Everything in Pro",
                        "Priority support",
                        "Advanced business analytics",
                        "Partner management"
                )
        );

        root.getChildren().add(
                plans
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
                        "Subscription"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Subscription",
                        "Manage your organizer subscription plan and benefits."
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
