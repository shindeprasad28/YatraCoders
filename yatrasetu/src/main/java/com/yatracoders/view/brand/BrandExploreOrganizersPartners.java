package com.yatracoders.view.brand;

import com.yatracoders.view.HomeStage;

import com.yatracoders.dao.OrganizerDao;
import com.yatracoders.dao.PartnerDao;
import com.yatracoders.dao.PartnerServiceDao;
// import com.yatracoders.view.brand.BrandChatView;
import com.yatracoders.model.Organizer;
import com.yatracoders.model.Partner;
import com.yatracoders.model.PartnerService;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.ExploreCard;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class BrandExploreOrganizersPartners {

        private Scene scene;

        private final OrganizerDao organizerDao = new OrganizerDao();

        private final PartnerDao partnerDao = new PartnerDao();

        private final PartnerServiceDao partnerServiceDao = new PartnerServiceDao();

        private final FlowPane organizerCards = new FlowPane();

        private final FlowPane mixedProfileCards = new FlowPane();

        private final FlowPane partnerCards = new FlowPane();

        private final FlowPane partnerServiceCards = new FlowPane();

        private final List<Organizer> organizers = new ArrayList<>();

        private final List<Partner> partners = new ArrayList<>();

        private final List<PartnerService> services = new ArrayList<>();

        private TextField searchField;

        public Scene getBrandExploreScene(Runnable callback) {

                Sidebar.SceneHolder holder = new Sidebar.SceneHolder();

                holder.setNavigator(this::navigate);

                BorderPane pageRoot = new BorderPane();

                pageRoot.setStyle(
                                "-fx-background-color:" +
                                                Sidebar.BG +
                                                ";");

                pageRoot.setLeft(
                                new Sidebar().createSidebar(
                                                holder,
                                                "Brand",
                                                "Explore Organizer & Partner"));

                pageRoot.setTop(
                                new TopBar().createTopBar(
                                                holder,
                                                "Explore Organizers & Partners",
                                                "Discover travel organizers, partners and their services"));

                VBox content = createExploreContent();

                ScrollPane scrollPane = new ScrollPane(content);

                scrollPane.setFitToWidth(true);
                scrollPane.setFitToHeight(false);
                scrollPane.setPannable(true);

                scrollPane.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scrollPane.setVbarPolicy(
                                ScrollPane.ScrollBarPolicy.AS_NEEDED);

                scrollPane.setStyle(
                                "-fx-background-color:" +
                                                Sidebar.BG +
                                                ";" +
                                                "-fx-background:" +
                                                Sidebar.BG +
                                                ";" +
                                                "-fx-border-color:transparent;");

                VBox wrapper = new VBox(scrollPane);

                wrapper.setStyle(
                                "-fx-background-color:" +
                                                Sidebar.BG +
                                                ";");

                VBox.setVgrow(
                                scrollPane,
                                Priority.ALWAYS);

                pageRoot.setCenter(wrapper);

                scene = new Scene(
                                pageRoot,
                                HomeStage.homeStage.getWidth(),
                                HomeStage.homeStage.getHeight());

                loadAllData();

                return scene;
        }

        private VBox createExploreContent() {

                VBox root = new VBox(25);

                root.setPadding(
                                // new Insets(5, 10, 40, 10));
                                new Insets(34, 54, 70, 54) );


                root.setFillWidth(true);
                root.setMinHeight(1000);

                root.setStyle(
                                "-fx-background-color:" +
                                                Sidebar.BG +
                                                ";");

                // =====================================================
                // SEARCH
                // =====================================================

                HBox searchBox = new HBox(10);

                searchBox.setAlignment(
                                Pos.CENTER_LEFT);

                searchField = new TextField();

                searchField.setPromptText(
                                "Search organizers, partners or services...");

                searchField.setPrefHeight(46);
                searchField.setPrefWidth(520);

                searchField.setStyle(
                                inputStyle());

                Button searchButton = new Button("Search");

                searchButton.setPrefHeight(46);
                searchButton.setPrefWidth(105);

                searchButton.setStyle(
                                searchButtonStyle());

                searchButton.setOnAction(
                                event -> applySearch());

                searchField.setOnAction(
                                event -> applySearch());

                searchBox.getChildren().addAll(
                                searchField,
                                searchButton);

                // =====================================================
                // FILTERS
                // =====================================================

                HBox filters = new HBox(10);

                filters.setAlignment(
                                Pos.CENTER_LEFT);

                Label allChip = chip("All");
                Label organizerChip = chip("Organizers");
                Label partnerChip = chip("Partners");
                Label serviceChip = chip("Services");

                allChip.setOnMouseClicked(
                                event -> showAllSections());

                organizerChip.setOnMouseClicked(
                                event -> showOnlyOrganizers());

                partnerChip.setOnMouseClicked(
                                event -> showOnlyPartners());

                serviceChip.setOnMouseClicked(
                                event -> showOnlyServices());

                filters.getChildren().addAll(
                                allChip,
                                organizerChip,
                                partnerChip,
                                serviceChip,
                                chip("Adventure"),
                                chip("Trekking"),
                                chip("Transport"),
                                chip("Accommodation"));

                // =====================================================
                // FEATURED
                // =====================================================

                VBox featured = featuredProfile();

                // =====================================================
                // ORGANIZERS SECTION
                // =====================================================

                Label organizersTitle = ExploreCard.label(
                                "Organizers",
                                22,
                                Sidebar.WHITE,
                                true);

                configurePane(organizerCards);

                VBox organizersSection = new VBox(15);

                organizersSection.getChildren().addAll(
                                organizersTitle,
                                organizerCards);

                // =====================================================
                // PARTNERS SECTION
                // =====================================================

                Label partnersTitle = ExploreCard.label(
                                "Partners",
                                22,
                                Sidebar.WHITE,
                                true);

                configurePane(partnerCards);

                VBox partnersSection = new VBox(15);

                partnersSection.getChildren().addAll(
                                partnersTitle,
                                partnerCards);

                // =====================================================
                // PARTNER SERVICES SECTION
                // =====================================================

                Label servicesTitle = ExploreCard.label(
                                "Partner Services",
                                22,
                                Sidebar.WHITE,
                                true);

                Label servicesSubtitle = ExploreCard.label(
                                "Explore services published by travel and business partners",
                                13,
                                Sidebar.TEXT,
                                false);

                configurePane(partnerServiceCards);

                VBox servicesSection = new VBox(10);

                servicesSection.getChildren().addAll(
                                servicesTitle,
                                servicesSubtitle,
                                partnerServiceCards);

                // =====================================================
                // ADD ALL SECTIONS
                // =====================================================

                configurePane(mixedProfileCards);

                Label profilesTitle = ExploreCard.label(
                                "Organizers & Partners", 22, Sidebar.WHITE, true);

                VBox profilesSection = new VBox(15);
                profilesSection.getChildren().addAll(profilesTitle, mixedProfileCards);

                root.getChildren().addAll(
                                searchBox,
                                filters,
                                featured,
                                profilesSection,
                                servicesSection);

                return root;
        }

        private void configurePane(FlowPane pane) {

                pane.setHgap(30);
                pane.setVgap(18);
                pane.setPrefWrapLength(900);
                pane.setPadding(new Insets(5));
        }

        // =========================================================
        // LOAD FIRESTORE DATA
        // =========================================================

        private void loadAllData() {

                organizerCards.getChildren().clear();
                partnerCards.getChildren().clear();
                mixedProfileCards.getChildren().clear();
                partnerServiceCards.getChildren().clear();

                organizers.clear();
                partners.clear();
                services.clear();

                try {
                        List<Organizer> organizerData = organizerDao.getAllApprovedOrganizers();

                        if (organizerData != null) {
                                organizers.addAll(organizerData);
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                }

                try {
                        List<Partner> partnerData = partnerDao.getAllAvailable();

                        if (partnerData != null) {
                                partners.addAll(partnerData);
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                }

                try {
                        List<PartnerService> serviceData = partnerServiceDao.getAllPublished();

                        if (serviceData != null) {
                                services.addAll(serviceData);
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                }

                for (Organizer organizer : organizers) {
                        mixedProfileCards.getChildren().add(createOrganizerCard(organizer));
                }

                for (Partner partner : partners) {
                        mixedProfileCards.getChildren().add(createPartnerProfileCard(partner));
                }

                for (PartnerService service : services) {
                        partnerServiceCards.getChildren().add(
                                        createPartnerServiceCard(service));
                }
        }

        // =========================================================
        // ORGANIZER PROFILE CARD
        // =========================================================

        private VBox createOrganizerCard(Organizer organizer) {

                System.out.println("From Profile Card: " + organizer.getProfileImageUrl());

                String name = firstNonBlank(
                                organizer.getOrganizationName(),
                                organizer.getOwnerName(),
                                "Organizer");

                String location = firstNonBlank(
                                organizer.getLocation(),
                                "Location not specified");

                String category = firstNonBlank(
                                organizer.getOrganizationType(),
                                "Travel Organizer");

                String service = firstNonBlank(
                                organizer.getSpecialization(),
                                organizer.getBio(),
                                "Travel and adventure services");

                String image = firstNonBlank(
                                organizer.getProfileImageUrl(),
                                "/assets/images/winter.png");

                return createProfileCard(
                                image,
                                "ORGANIZER",
                                name,
                                location,
                                category,
                                service,
                                "Organizer");
        }

        // =========================================================
        // PARTNER PROFILE CARD
        // =========================================================

        private VBox createPartnerProfileCard(Partner partner) {

                String name = firstNonBlank(
                                partner.getBusinessName(),
                                partner.getContactName(),
                                "Partner");

                String location = firstNonBlank(
                                partner.getLocation(),
                                "Location not specified");

                String category = firstNonBlank(
                                partner.getServiceCategory(),
                                "Travel Partner");

                String profileDescription = firstNonBlank(
                                partner.getDescription(),
                                "Travel services and collaboration opportunities");

                String image = firstNonBlank(
                                partner.getProfileImageUrl(),
                                "/assets/images/transport.jpeg");

                /*
                 * This is only the Partner Profile card.
                 * Partner services are displayed separately below.
                 */

                return createProfileCard(
                                image,
                                "PARTNER",
                                name,
                                location,
                                category,
                                profileDescription,
                                "Partner");
        }

        // =========================================================
        // GENERIC PROFILE CARD
        // =========================================================

        private VBox createProfileCard(String imagePath, String badge, String name,
                        String location, String category, String service,
                        String type) {
                System.out.println(
                                "==================================================================================================================");

                System.out.println("In journey of Profile Card Creation: " + name + " | Type: " + type
                                + " | Image Path: " + imagePath);
                return ExploreCard.createCard(
                                imagePath,
                                badge,
                                name,
                                location,
                                category,
                                service,

                                "View Profile",
                                () -> openProfileView(
                                                imagePath,
                                                name,
                                                type,
                                                category,
                                                location,
                                                service,
                                                this::showCurrentScene),

                                "Connect",
                                () -> openChat(
                                                getProfileUid(type, name),
                                                name,
                                                type));
        }

        // =========================================================
        // SEPARATE PARTNER SERVICE CARD
        // =========================================================

        private VBox createPartnerServiceCard(PartnerService service) {
                String serviceName = firstNonBlank(service.getName(), "Travel Service");
                String partnerName = firstNonBlank(service.getPartnerName(), "Partner");
                String category = firstNonBlank(service.getCategory(), service.getServiceType(), "Travel Services");
                String location = firstNonBlank(service.getLocation(), service.getServiceArea(),
                                "Location not specified");
                String description = firstNonBlank(service.getDescription(),
                                "Professional service offered by " + partnerName);
                String duration = firstNonBlank(service.getDuration(), "Duration not specified");
                String pricingUnit = firstNonBlank(service.getPricingUnit(), "service");
                String priceText = service.getPrice() > 0 ? "₹" + service.getPrice() + " / " + pricingUnit
                                : "Price on request";
                List<String> images = service.getImageUrls();
                String partnerUid = firstNonBlank(service.getPartnerUid(), "");

                return ExploreCard.createCard(
                                images, "PARTNER SERVICE", serviceName,
                                location,
                                category + " • " + partnerName,
                                duration + " • " + priceText,
                                "", null,
                                "Connect", () -> openChat(partnerUid, partnerName, "Partner"));
        }

        private void loadServiceImage(
                        ImageView imageView,
                        String imageUrl) {

                try {

                        if (imageUrl != null
                                        && !imageUrl.trim().isEmpty()) {

                                imageView.setImage(
                                                new Image(
                                                                imageUrl,
                                                                270,
                                                                150,
                                                                true,
                                                                true,
                                                                true));

                        } else {

                                imageView.setImage(
                                                ExploreCard.loadImage(
                                                                "/assets/images/transport.jpeg",
                                                                270,
                                                                150).getImage());
                        }

                } catch (Exception e) {

                        imageView.setImage(
                                        ExploreCard.loadImage(
                                                        "/assets/images/transport.jpeg",
                                                        270,
                                                        150).getImage());
                }
        }

        // =========================================================
        // SEARCH
        // =========================================================

        private void applySearch() {

                String keyword = searchField.getText()
                                .trim()
                                .toLowerCase();

                organizerCards.getChildren().clear();
                partnerCards.getChildren().clear();
                mixedProfileCards.getChildren().clear();
                partnerServiceCards.getChildren().clear();

                for (Organizer organizer : organizers) {

                        String searchable = (firstNonBlank(
                                        organizer.getOrganizationName(),
                                        organizer.getOwnerName(),
                                        "") +
                                        " " +
                                        firstNonBlank(
                                                        organizer.getLocation(),
                                                        "",
                                                        "")
                                        +
                                        " " +
                                        firstNonBlank(
                                                        organizer.getOrganizationType(),
                                                        "",
                                                        "")
                                        +
                                        " " +
                                        firstNonBlank(
                                                        organizer.getSpecialization(),
                                                        "",
                                                        ""))
                                        .toLowerCase();

                        if (keyword.isEmpty()
                                        || searchable.contains(keyword)) {

                                mixedProfileCards.getChildren().add(createOrganizerCard(organizer));
                        }
                }

                for (Partner partner : partners) {

                        String searchable = (firstNonBlank(
                                        partner.getBusinessName(),
                                        partner.getContactName(),
                                        "") +
                                        " " +
                                        firstNonBlank(
                                                        partner.getLocation(),
                                                        "",
                                                        "")
                                        +
                                        " " +
                                        firstNonBlank(
                                                        partner.getServiceCategory(),
                                                        "",
                                                        "")
                                        +
                                        " " +
                                        firstNonBlank(
                                                        partner.getDescription(),
                                                        "",
                                                        ""))
                                        .toLowerCase();

                        if (keyword.isEmpty()
                                        || searchable.contains(keyword)) {

                                mixedProfileCards.getChildren().add(createPartnerProfileCard(partner));
                        }
                }

                for (PartnerService service : services) {

                        String searchable = (firstNonBlank(
                                        service.getName(),
                                        "",
                                        "") +
                                        " " +
                                        firstNonBlank(
                                                        service.getPartnerName(),
                                                        "",
                                                        "")
                                        +
                                        " " +
                                        firstNonBlank(
                                                        service.getCategory(),
                                                        "",
                                                        "")
                                        +
                                        " " +
                                        firstNonBlank(
                                                        service.getDescription(),
                                                        "",
                                                        "")
                                        +
                                        " " +
                                        firstNonBlank(
                                                        service.getLocation(),
                                                        "",
                                                        ""))
                                        .toLowerCase();

                        if (keyword.isEmpty()
                                        || searchable.contains(keyword)) {

                                partnerServiceCards.getChildren().add(
                                                createPartnerServiceCard(service));
                        }
                }
        }

        // =========================================================
        // SECTION FILTERS
        // =========================================================

        private void showAllSections() {

                organizerCards.setVisible(true);
                organizerCards.setManaged(true);

                partnerCards.setVisible(true);
                partnerCards.setManaged(true);

                partnerServiceCards.setVisible(true);
                partnerServiceCards.setManaged(true);
        }

        private void showOnlyOrganizers() {

                organizerCards.setVisible(true);
                organizerCards.setManaged(true);

                partnerCards.setVisible(false);
                partnerCards.setManaged(false);

                partnerServiceCards.setVisible(false);
                partnerServiceCards.setManaged(false);
        }

        private void showOnlyPartners() {

                organizerCards.setVisible(false);
                organizerCards.setManaged(false);

                partnerCards.setVisible(true);
                partnerCards.setManaged(true);

                partnerServiceCards.setVisible(false);
                partnerServiceCards.setManaged(false);
        }

        private void showOnlyServices() {

                organizerCards.setVisible(false);
                organizerCards.setManaged(false);

                partnerCards.setVisible(false);
                partnerCards.setManaged(false);

                partnerServiceCards.setVisible(true);
                partnerServiceCards.setManaged(true);
        }

        // =========================================================
        // FILTER CHIP
        // =========================================================

        private Label chip(String text) {

                Label label = ExploreCard.label(
                                text,
                                12,
                                Sidebar.TEXT,
                                true);

                label.setPadding(
                                new Insets(11, 18, 11, 18));

                label.setStyle(
                                "-fx-background-color:" +
                                                Sidebar.CARD +
                                                ";" +
                                                "-fx-border-color:" +
                                                Sidebar.BORDER +
                                                ";" +
                                                "-fx-border-radius:20;" +
                                                "-fx-background-radius:20;" +
                                                "-fx-cursor:hand;" +
                                                "-fx-text-fill:" +
                                                Sidebar.TEXT +
                                                ";");

                return label;
        }

        // =========================================================
        // FEATURED PROFILE
        // =========================================================

        private VBox featuredProfile() {

                VBox hero = new VBox();
                hero.setPrefHeight(300);
                hero.setMaxWidth(Double.MAX_VALUE);

                StackPane banner = new StackPane();
                banner.setPrefHeight(300);
                banner.setMaxWidth(Double.MAX_VALUE);

                banner.setStyle(
                                "-fx-background-color:" + Sidebar.CARD +
                                                ";-fx-background-radius:28;" +
                                                "-fx-border-color:" + Sidebar.BORDER +
                                                ";-fx-border-width:1;" +
                                                "-fx-border-radius:28;");

                ImageView background = ExploreCard.loadImage(
                                "/assets/images/winter.png",
                                1200,
                                300);

                background.setPreserveRatio(false);
                background.setOpacity(0.60);

                // background.fitWidthProperty().bind(
                //                 banner.widthProperty());

                // background.fitHeightProperty().bind(
                //                 banner.heightProperty());

                Rectangle imageClip = new Rectangle();
                imageClip.widthProperty().bind(
                                banner.widthProperty());
                imageClip.heightProperty().bind(
                                banner.heightProperty());
                imageClip.setArcWidth(56);
                imageClip.setArcHeight(56);

                background.setClip(imageClip);

                Region overlay = new Region();
                overlay.setMaxSize(
                                Double.MAX_VALUE,
                                Double.MAX_VALUE);
                overlay.setStyle(
                                "-fx-background-color:rgba(0,0,0,0.48);" +
                                                "-fx-background-radius:28;");

                VBox copy = new VBox(12);
                copy.setPadding(new Insets(34, 42, 34, 42));
                copy.setMaxWidth(700);
                copy.setAlignment(Pos.CENTER_LEFT);

                Label badge = ExploreCard.label(
                                "FEATURED ORGANIZER",
                                11,
                                Sidebar.GREEN_BRIGHT,
                                true);

                badge.setStyle(
                                "-fx-background-color:rgba(39,174,96,.18);" +
                                                "-fx-border-color:rgba(39,174,96,.55);" +
                                                "-fx-border-radius:6;" +
                                                "-fx-background-radius:6;" +
                                                "-fx-padding:7 12;");

                Label title = ExploreCard.label(
                                "Discover Travel Opportunities",
                                38,
                                Sidebar.WHITE,
                                true);

                Label description = ExploreCard.label(
                                "Connect with experienced organizers and discover " +
                                                "published services from travel partners.",
                                15,
                                Sidebar.TEXT,
                                false);

                Button explore = ExploreCard.createPrimaryButton(
                                "Explore Now  →");

                explore.setOnAction(
                                event -> showAllSections());

                copy.getChildren().addAll(
                                badge,
                                title,
                                description,
                                explore);

                StackPane.setAlignment(copy, Pos.CENTER_LEFT);

                banner.getChildren().addAll(
                                background,
                                overlay,
                                copy);

                banner.setOnMouseEntered(event -> {
                        banner.setScaleX(1.01);
                        banner.setScaleY(1.01);
                });

                banner.setOnMouseExited(event -> {
                        banner.setScaleX(1.0);
                        banner.setScaleY(1.0);
                });
                hero.getChildren().add(banner);

                return hero;
        }

        // =========================================================
        // OPEN PROFILE
        // =========================================================

        private void openProfileView(
                        String imagePath,
                        String name,
                        String type,
                        String category,
                        String location,
                        String service,
                        Runnable callback) {
                System.out.println("Name: " + name);
                System.out.println("Opening profile view for: " + name + " with image: " + imagePath);

                if (HomeStage.homeStage == null) {
                        return;
                }

                String profileId = name.toLowerCase()
                                .replace(" ", "_");

                String description = service +
                                " solutions and collaboration opportunities for brands and travel businesses.";

                HomeStage.homeStage.setScene(
                                new BrandExploreProfileView()
                                                .getBrandExploreProfileViewScene(
                                                                imagePath,
                                                                profileId,
                                                                name,
                                                                type,
                                                                category,
                                                                location,
                                                                description,
                                                                callback));
        }

        private String getProfileUid(String type, String name) {
                if ("Organizer".equalsIgnoreCase(type)) {
                        for (Organizer o : organizers)
                                if (firstNonBlank(o.getOrganizationName(), o.getOwnerName(), "Organizer")
                                                .equalsIgnoreCase(name))
                                        return o.getUid();
                } else if ("Partner".equalsIgnoreCase(type)) {
                        for (Partner p : partners)
                                if (firstNonBlank(p.getBusinessName(), p.getContactName(), "Partner")
                                                .equalsIgnoreCase(name))
                                        return p.getUid();
                }
                return "";
        }

        private void openChat(String otherUid, String otherName, String otherType) {

                if (otherUid == null || otherUid.trim().isEmpty()) {
                        System.out.println(
                                        "Chat cannot open: profile UID is missing.");
                        return;
                }

                if (otherName == null || otherName.trim().isEmpty()) {
                        otherName = "Profile";
                }

                if (otherType == null || otherType.trim().isEmpty()) {
                        otherType = "Organizer";
                }

                /*
                 * Always open the Brand chat screen.
                 * BrandChatView creates/selects the conversation for
                 * the exact Organizer or Partner profile.
                 */
                BrandChatView.openChatFromProfile(
                                otherName,
                                otherType,
                                "",
                                otherUid);
        }

        // =========================================================
        // HELPER
        // =========================================================

        private String firstNonBlank(String... values) {

                for (String value : values) {

                        if (value != null
                                        && !value.trim().isEmpty()) {

                                return value.trim();
                        }
                }

                return "";
        }

        // =========================================================
        // STYLES
        // =========================================================

        private String inputStyle() {

                return "-fx-background-color:" +
                                Sidebar.CARD +
                                ";" +
                                "-fx-background-radius:12;" +
                                "-fx-border-color:" +
                                Sidebar.BORDER +
                                ";" +
                                "-fx-border-radius:12;" +
                                "-fx-text-fill:" +
                                Sidebar.WHITE +
                                ";" +
                                "-fx-prompt-text-fill:#71847B;" +
                                "-fx-padding:0 16;" +
                                "-fx-font-size:13px;";
        }

        private String searchButtonStyle() {

                return "-fx-background-color:" +
                                Sidebar.ORANGE +
                                ";" +
                                "-fx-text-fill:white;" +
                                "-fx-font-size:13px;" +
                                "-fx-font-weight:bold;" +
                                "-fx-background-radius:12;" +
                                "-fx-padding:0 18;" +
                                "-fx-cursor:hand;";
        }

        // =========================================================
        // NAVIGATION
        // =========================================================

        private void navigate(String key) {

                if (HomeStage.homeStage == null) {
                        return;
                }

                switch (key) {

                        case "Dashboard":

                                HomeStage.homeStage.setScene(
                                                new BrandDashboard()
                                                                .getBrandDashboardScene(
                                                                                this::showCurrentScene));

                                break;

                        case "Products":

                                HomeStage.homeStage.setScene(
                                                new BrandProductsView()
                                                                .getBrandProductsViewScene(
                                                                                this::showCurrentScene));

                                break;

                        case "Explore Organizer & Partner":

                                HomeStage.homeStage.setScene(
                                                new BrandExploreOrganizersPartners()
                                                                .getBrandExploreScene(
                                                                                this::showCurrentScene));

                                break;

                        case "Chat":

                                HomeStage.homeStage.setScene(
                                                new BrandChatView()
                                                                .getBrandChatViewScene(
                                                                                this::showCurrentScene));

                                break;

                        case "Subscription":

                                HomeStage.homeStage.setScene(
                                                new BrandSubscriptionView()
                                                                .getBrandSubscriptionViewScene(
                                                                                this::showCurrentScene));

                                break;

                        case "Profile":

                                HomeStage.homeStage.setScene(
                                                new BrandProfileView()
                                                                .getBrandProfileViewScene(
                                                                                this::showCurrentScene));

                                break;

                        case "Notification":

                                HomeStage.homeStage.setScene(
                                                new BrandNotificationView()
                                                                .getBrandNotificationViewScene(
                                                                                this::showCurrentScene));

                                break;

                        case "Support":

                                HomeStage.homeStage.setScene(
                                                new BrandSupportView()
                                                                .getSupportViewScene(
                                                                                this::showCurrentScene));

                                break;

                        case "Logout":

                                Login.logout();

                                break;

                        default:

                                break;
                }
        }

        // =========================================================
        // SHOW CURRENT SCENE
        // =========================================================

        private void showCurrentScene() {

                if (HomeStage.homeStage != null
                                && scene != null) {

                        HomeStage.homeStage.setScene(scene);
                }
        }
}
