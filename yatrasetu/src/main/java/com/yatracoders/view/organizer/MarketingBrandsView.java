package com.yatracoders.view.organizer;

import com.yatracoders.model.organizer.Brand;
import com.yatracoders.model.organizer.BrandPartnership;
import com.yatracoders.model.organizer.CreativePartner;
import com.yatracoders.model.organizer.MarketingCampaign;
import com.yatracoders.model.organizer.MarketingTool;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;

import java.util.Arrays;
import java.util.List;

/**
 * Unified Marketing & Brands workspace.
 *
 * Brands, partnerships, creative freelancers, campaigns
 * and marketing tools are intentionally kept in one section.
 */
public class MarketingBrandsView extends VBox {

    private final OrganizerDashboard dashboard;

    private final List<MarketingTool> tools = Arrays.asList(
            new MarketingTool(
                    "AI Poster Generator",
                    "Generate high-converting travel posters from itinerary details.",
                    "Try Now",
                    true
            ),
            new MarketingTool(
                    "AI Caption Generator",
                    "Create emotional captions for Instagram, LinkedIn and Facebook.",
                    "Launch Editor",
                    true
            ),
            new MarketingTool(
                    "Campaign Scheduler",
                    "Automate posts across platforms at the best engagement times.",
                    "View Calendar",
                    false
            ),
            new MarketingTool(
                    "Offer Creator",
                    "Create promotional offers for upcoming treks and tours.",
                    "Create Offer",
                    false
            )
    );

    private final List<Brand> brands = Arrays.asList(
            new Brand(
                    "AdventureGear India",
                    "Outdoor Equipment",
                    4.8,
                    "24K Followers",
                    "Open for Partnership",
                    "Trekking equipment and outdoor essentials for adventure communities."
            ),
            new Brand(
                    "TravelNest",
                    "Hospitality",
                    4.9,
                    "31K Followers",
                    "Open for Partnership",
                    "Hospitality partnership for travel campaigns and weekend experiences."
            ),
            new Brand(
                    "Mountain Brew",
                    "Travel Nutrition",
                    4.7,
                    "18K Followers",
                    "Negotiation",
                    "Nutrition and beverage partnership for trekking communities."
            )
    );

    private final List<CreativePartner> creativePartners = Arrays.asList(
            new CreativePartner(
                    "Sarah Jenkins",
                    "Himalayan Specialist",
                    4.9,
                    "Verified • 120 projects",
                    "Starting ₹450 / project",
                    true
            ),
            new CreativePartner(
                    "Marco V. Rossi",
                    "Action Cinematography",
                    5.0,
                    "Verified • 85 projects",
                    "Starting ₹800 / day",
                    true
            ),
            new CreativePartner(
                    "Kenji Tan",
                    "Social Media Expert",
                    4.8,
                    "Verified • 96 projects",
                    "Starting ₹60 / hour",
                    true
            )
    );

    private final List<MarketingCampaign> campaigns = Arrays.asList(
            new MarketingCampaign(
                    "Monsoon Trek 2026",
                    "Instagram + Facebook",
                    "Active",
                    "124.8K",
                    "4.2x",
                    "Reach"
            ),
            new MarketingCampaign(
                    "Bali Escape Ads",
                    "Instagram",
                    "Active",
                    "78K",
                    "3.8x",
                    "Goal"
            ),
            new MarketingCampaign(
                    "Iceland Winter Sale",
                    "Facebook",
                    "Active",
                    "42K",
                    "3.2x",
                    "Goal"
            )
    );

    private final List<BrandPartnership> partnerships = Arrays.asList(
            new BrandPartnership(
                    "AdventureGear India",
                    "Monsoon Trek Sponsor",
                    "Active",
                    "₹50,000"
            ),
            new BrandPartnership(
                    "Mountain Brew",
                    "Travel Nutrition Partnership",
                    "Negotiation",
                    "Equipment + Promotion"
            ),
            new BrandPartnership(
                    "TravelNest",
                    "Weekend Travel Campaign",
                    "Pending",
                    "Campaign Collaboration"
            )
    );

    public MarketingBrandsView(
            OrganizerDashboard dashboard
    ) {

        this.dashboard = dashboard;

        setSpacing(20);

        setPadding(
                new Insets(
                        24,
                        32,
                        32,
                        36
                )
        );

        setFillWidth(true);

        build();
    }

    private void build() {

        // =====================================================
        // HEADER
        // =====================================================

        getChildren().add(
                OrganizerDashboard.sectionTitle(
                        "Marketing & Brands",
                        "Create campaigns, discover brands and manage creative partnerships from one workspace."
                )
        );

        // =====================================================
        // PERFORMANCE SUMMARY
        // =====================================================

        HBox stats = new HBox(14);

        stats.getChildren().addAll(
                stat(
                        "ACTIVE REACH",
                        "124.8K",
                        "+12%"
                ),
                stat(
                        "CAMPAIGN ROI",
                        "4.2x",
                        "+0.5x"
                ),
                stat(
                        "ACTIVE CAMPAIGNS",
                        "8",
                        "Running"
                ),
                stat(
                        "ENGAGEMENT RATE",
                        "18.6%",
                        "Healthy"
                )
        );

        for (javafx.scene.Node node : stats.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }

        getChildren().add(stats);

        // =====================================================
        // MARKETING TOOLS + CREATIVE MARKETPLACE
        // =====================================================

        HBox workspace = new HBox(18);

        VBox toolsBox = OrganizerDashboard.card();
        VBox marketplaceBox = OrganizerDashboard.card();

        HBox.setHgrow(
                toolsBox,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                marketplaceBox,
                Priority.ALWAYS
        );

        toolsBox.setPrefWidth(500);
        marketplaceBox.setPrefWidth(500);

        toolsBox.getChildren().add(
                OrganizerDashboard.label(
                        "AI Marketing Tools",
                        20,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        toolsBox.getChildren().add(
                OrganizerDashboard.label(
                        "Create content and automate campaign operations.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        for (MarketingTool tool : tools) {
            toolsBox.getChildren().add(
                    toolCard(tool)
            );
        }

        marketplaceBox.getChildren().add(
                OrganizerDashboard.label(
                        "Creative Marketplace",
                        20,
                        OrganizerDashboard.WHITE,
                        true
                )
        );

        marketplaceBox.getChildren().add(
                OrganizerDashboard.label(
                        "Hire travel-specialist creatives for your campaigns.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        for (CreativePartner partner : creativePartners) {
            marketplaceBox.getChildren().add(
                    creativeCard(partner)
            );
        }

        Button browse =
                OrganizerDashboard.outlineButton(
                        "Browse More Creatives"
                );

        browse.setMaxWidth(
                Double.MAX_VALUE
        );

        marketplaceBox.getChildren().add(browse);

        workspace.getChildren().addAll(
                toolsBox,
                marketplaceBox
        );

        getChildren().add(workspace);

        // =====================================================
        // BRANDS + PARTNERSHIPS
        // =====================================================

        HBox brandRow = new HBox(18);

        VBox brandsBox = OrganizerDashboard.card();
        VBox partnershipsBox = OrganizerDashboard.card();

        HBox.setHgrow(brandsBox, Priority.ALWAYS);
        HBox.setHgrow(partnershipsBox, Priority.ALWAYS);

        brandsBox.setPrefWidth(500);
        partnershipsBox.setPrefWidth(500);

        brandsBox.getChildren().addAll(
                OrganizerDashboard.label(
                        "Discover Brands",
                        20,
                        OrganizerDashboard.WHITE,
                        true
                ),
                OrganizerDashboard.label(
                        "Find sponsors and campaign partners matching your travel audience.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        TextField search =
                new TextField();

        search.setPromptText(
                "Search brands..."
        );

        search.setPrefHeight(42);

        search.setStyle(
                OrganizerDashboard.inputStyle()
        );

        brandsBox.getChildren().add(search);

        for (Brand brand : brands) {
            brandsBox.getChildren().add(
                    brandCard(brand)
            );
        }

        partnershipsBox.getChildren().addAll(
                OrganizerDashboard.label(
                        "My Partnerships",
                        20,
                        OrganizerDashboard.WHITE,
                        true
                ),
                OrganizerDashboard.label(
                        "Track active sponsorships and incoming collaboration opportunities.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        for (BrandPartnership partnership : partnerships) {
            partnershipsBox.getChildren().add(
                    partnershipRow(partnership)
            );
        }

        brandRow.getChildren().addAll(
                brandsBox,
                partnershipsBox
        );

        getChildren().add(brandRow);

        // =====================================================
        // ACTIVE CAMPAIGNS
        // =====================================================

        VBox campaignsBox =
                OrganizerDashboard.card();

        campaignsBox.getChildren().addAll(
                OrganizerDashboard.label(
                        "Active Campaigns",
                        20,
                        OrganizerDashboard.WHITE,
                        true
                ),
                OrganizerDashboard.label(
                        "Monitor your current promotional campaigns.",
                        12,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        for (MarketingCampaign campaign : campaigns) {
            campaignsBox.getChildren().add(
                    campaignRow(campaign)
            );
        }

        getChildren().add(campaignsBox);
    }

    private VBox toolCard(
            MarketingTool tool
    ) {

        VBox card =
                new VBox(8);

        card.setPadding(
                new Insets(14)
        );

        card.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                OrganizerDashboard.BORDER +
                ";" +
                "-fx-border-radius:12;"
        );

        HBox top = new HBox(10);

        VBox info = new VBox(4);

        info.getChildren().addAll(
                OrganizerDashboard.label(
                        tool.getName(),
                        15,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        tool.getDescription(),
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        HBox.setHgrow(
                info,
                Priority.ALWAYS
        );

        top.getChildren().add(info);

        if (tool.isProFeature()) {
            top.getChildren().add(
                    OrganizerDashboard.label(
                            "PRO",
                            9,
                            OrganizerDashboard.GREEN,
                            true
                    )
            );
        }

        Button action =
                OrganizerDashboard.outlineButton(
                        tool.getAction()
                );

        action.setMaxWidth(
                Double.MAX_VALUE
        );

        card.getChildren().addAll(
                top,
                action
        );

        return card;
    }

    private VBox creativeCard(
            CreativePartner partner
    ) {

        VBox card = new VBox(6);

        card.setPadding(new Insets(12));

        card.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:12;"
        );

        HBox top = new HBox(8);

        Label verified =
                OrganizerDashboard.label(
                        partner.isVerified()
                                ? "✓ Verified"
                                : "",
                        10,
                        OrganizerDashboard.GREEN,
                        true
                );

        Region spacer = new Region();
        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        top.getChildren().addAll(
                OrganizerDashboard.label(
                        partner.getName(),
                        15,
                        OrganizerDashboard.TEXT,
                        true
                ),
                spacer,
                verified
        );

        card.getChildren().addAll(
                top,
                OrganizerDashboard.label(
                        partner.getSpecialization(),
                        12,
                        OrganizerDashboard.GREEN,
                        true
                ),
                OrganizerDashboard.label(
                        "★ " + partner.getRating() +
                        " • " + partner.getExperience(),
                        11,
                        OrganizerDashboard.MUTED,
                        false
                ),
                OrganizerDashboard.label(
                        partner.getPricing(),
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        Button hire =
                OrganizerDashboard.primaryButton(
                        "Hire Now"
                );

        card.getChildren().add(hire);

        return card;
    }

    private VBox brandCard(
            Brand brand
    ) {

        VBox card = new VBox(6);

        card.setPadding(new Insets(12));

        card.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:12;"
        );

        HBox top = new HBox(8);

        VBox info = new VBox(3);

        info.getChildren().addAll(
                OrganizerDashboard.label(
                        brand.getName(),
                        15,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        brand.getCategory(),
                        11,
                        OrganizerDashboard.GREEN,
                        true
                )
        );

        HBox.setHgrow(info, Priority.ALWAYS);

        top.getChildren().add(info);

        top.getChildren().add(
                OrganizerDashboard.label(
                        "★ " + brand.getRating(),
                        11,
                        OrganizerDashboard.TEXT,
                        true
                )
        );

        card.getChildren().addAll(
                top,
                OrganizerDashboard.label(
                        brand.getFollowers(),
                        11,
                        OrganizerDashboard.MUTED,
                        false
                ),
                OrganizerDashboard.label(
                        "Status: " + brand.getStatus(),
                        11,
                        OrganizerDashboard.GREEN,
                        true
                ),
                OrganizerDashboard.label(
                        brand.getDescription(),
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        HBox actions = new HBox(8);

        Button profile =
                OrganizerDashboard.outlineButton(
                        "View Profile"
                );

        Button message =
                OrganizerDashboard.outlineButton(
                        "Message"
                );

        Button partnership =
                OrganizerDashboard.primaryButton(
                        "Partnership"
                );

        actions.getChildren().addAll(
                profile,
                message,
                partnership
        );

        card.getChildren().add(actions);

        return card;
    }

    private HBox partnershipRow(
            BrandPartnership partnership
    ) {

        HBox row = new HBox(12);

        row.setPadding(
                new Insets(12)
        );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;"
        );

        VBox info = new VBox(3);

        info.getChildren().addAll(
                OrganizerDashboard.label(
                        partnership.getBrandName(),
                        14,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        partnership.getCampaign(),
                        11,
                        OrganizerDashboard.MUTED,
                        false
                ),
                OrganizerDashboard.label(
                        partnership.getValue(),
                        11,
                        OrganizerDashboard.GREEN,
                        true
                )
        );

        HBox.setHgrow(
                info,
                Priority.ALWAYS
        );

        row.getChildren().add(info);

        row.getChildren().add(
                OrganizerDashboard.label(
                        partnership.getStatus(),
                        10,
                        partnership.getStatus().equals("Active")
                                ? OrganizerDashboard.GREEN
                                : OrganizerDashboard.ORANGE_LIGHT,
                        true
                )
        );

        return row;
    }

    private HBox campaignRow(
            MarketingCampaign campaign
    ) {

        HBox row = new HBox(12);

        row.setPadding(
                new Insets(12)
        );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;"
        );

        VBox info = new VBox(3);

        info.getChildren().addAll(
                OrganizerDashboard.label(
                        campaign.getName(),
                        15,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        campaign.getPlatform(),
                        11,
                        OrganizerDashboard.MUTED,
                        false
                )
        );

        HBox.setHgrow(
                info,
                Priority.ALWAYS
        );

        row.getChildren().add(info);

        row.getChildren().addAll(
                OrganizerDashboard.label(
                        campaign.getReach(),
                        13,
                        OrganizerDashboard.GREEN,
                        true
                ),
                OrganizerDashboard.label(
                        campaign.getRoi(),
                        13,
                        OrganizerDashboard.ORANGE_LIGHT,
                        true
                )
        );

        return row;
    }

    private VBox stat(
            String title,
            String value,
            String change
    ) {

        VBox card =
                OrganizerDashboard.card();

        card.getChildren().addAll(
                OrganizerDashboard.label(
                        title,
                        10,
                        OrganizerDashboard.MUTED,
                        true
                ),
                OrganizerDashboard.label(
                        value,
                        25,
                        OrganizerDashboard.TEXT,
                        true
                ),
                OrganizerDashboard.label(
                        change,
                        11,
                        OrganizerDashboard.GREEN,
                        true
                )
        );

        return card;
    }
}
