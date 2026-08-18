package com.yatracoders.view.partner;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PartnerSubscriptionView extends VBox {

    public PartnerSubscriptionView(PartnerDashboard dashboard) {

        setSpacing(18);

        getChildren().add(
                PartnerDashboard.sectionTitle(
                        "Partner Subscription",
                        "Choose the plan that fits your professional service business."
                )
        );

        HBox plans = new HBox(18);

        plans.getChildren().addAll(
                plan(
                        "STARTER",
                        "₹399 / month",
                        "Create professional services",
                        "Basic portfolio visibility",
                        "Find organizers and brands",
                        "Basic analytics"
                ),
                plan(
                        "PRO PARTNER",
                        "₹799 / month",
                        "Unlimited service listings",
                        "Priority organizer and brand discovery",
                        "Unlimited project requests",
                        "Advanced analytics",
                        "Priority support"
                ),
                plan(
                        "BUSINESS",
                        "₹1,499 / month",
                        "Everything in Pro",
                        "Featured profile visibility",
                        "Advanced business analytics",
                        "Campaign and client management",
                        "Premium support"
                )
        );

        getChildren().add(plans);
    }

    private VBox plan(String name, String price, String... features) {

        VBox card = PartnerDashboard.card();
        card.setPrefWidth(300);

        card.getChildren().addAll(
                PartnerDashboard.label(name, 12, PartnerDashboard.GREEN, true),
                PartnerDashboard.label(price, 25, PartnerDashboard.TEXT, true)
        );

        for (String feature : features) {
            card.getChildren().add(
                    PartnerDashboard.label(
                            "✓ " + feature,
                            12,
                            PartnerDashboard.MUTED,
                            false
                    )
            );
        }

        Button select = PartnerDashboard.primaryButton(
                name.equals("PRO PARTNER") ? "Current Plan" : "Choose Plan"
        );

        card.getChildren().add(select);
        return card;
    }
}
