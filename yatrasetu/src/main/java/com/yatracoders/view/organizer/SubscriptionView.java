package com.yatracoders.view.organizer;

import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class SubscriptionView extends VBox {

    public SubscriptionView(
            OrganizerDashboard dashboard
    ) {

        setSpacing(18);

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Organizer Subscription",
                        "Choose the plan that fits your adventure business."
                )
        );

        HBox plans =
                new HBox(18);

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

        getChildren().add(plans);
    }

    private VBox plan(
            String name,
            String price,
            String... features
    ) {

        VBox c =
                OrganizerDashboard.card();

        c.setPrefWidth(300);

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

        Button select =
                OrganizerDashboard.primaryButton(
                        name.equals("PRO ORGANIZER")
                                ? "Current Plan"
                                : "Choose Plan"
                );

        c.getChildren().add(select);

        return c;
    }
}