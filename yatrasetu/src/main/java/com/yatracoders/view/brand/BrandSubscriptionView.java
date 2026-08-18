package com.yatracoders.view.brand;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BrandSubscriptionView extends VBox {

    public BrandSubscriptionView(BrandDashboard dashboard) {

        setSpacing(18);

        getChildren().add(
                BrandDashboard.sectionTitle(
                        "Brand Subscription",
                        "Choose the plan that fits your brand, sponsorship and campaign activity."
                )
        );

        HBox plans = new HBox(18);

        plans.getChildren().addAll(
                plan(
                        "STARTER",
                        "₹599 / month",
                        "Create brand profile",
                        "Basic product visibility",
                        "Find organizers and partners",
                        "Basic analytics"
                ),
                plan(
                        "PRO BRAND",
                        "₹1,199 / month",
                        "Unlimited products and campaigns",
                        "Priority organizer discovery",
                        "Sponsorship management",
                        "Advanced analytics",
                        "Priority support"
                ),
                plan(
                        "BUSINESS",
                        "₹2,499 / month",
                        "Everything in Pro",
                        "Featured brand visibility",
                        "Advanced campaign analytics",
                        "Partner management",
                        "Premium support"
                )
        );

        getChildren().add(plans);
    }

    private VBox plan(String name, String price, String... features) {

        VBox card = BrandDashboard.card();
        card.setPrefWidth(300);

        card.getChildren().addAll(
                BrandDashboard.label(name, 12, BrandDashboard.GREEN, true),
                BrandDashboard.label(price, 25, BrandDashboard.TEXT, true)
        );

        for (String feature : features) {
            card.getChildren().add(
                    BrandDashboard.label(
                            "✓ " + feature,
                            12,
                            BrandDashboard.MUTED,
                            false
                    )
            );
        }

        Button select = BrandDashboard.primaryButton(
                name.equals("PRO BRAND") ? "Current Plan" : "Choose Plan"
        );

        card.getChildren().add(select);
        return card;
    }
}
