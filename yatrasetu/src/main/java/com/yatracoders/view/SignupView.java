package com.yatracoders.view;

import com.yatracoders.config.FirebaseAuthService;

import com.yatracoders.controller.TravelerController;
import com.yatracoders.controller.OrganizerController;
import com.yatracoders.controller.PartnerController;
import com.yatracoders.controller.BrandController;

import com.yatracoders.model.UserRole;
import com.yatracoders.model.Traveler;
import com.yatracoders.model.Organizer;
import com.yatracoders.model.Partner;
import com.yatracoders.model.Brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

public class SignupView {

        private static final String BG = "#04140F";
        private static final String CARD = "#0B241B";
        private static final String BORDER = "#194D3A";
        private static final String ORANGE = "#FF841D";
        private static final String WHITE = "#F5F4EE";
        private static final String MUTED = "#8FA39A";

        private final FirebaseAuthService authService = new FirebaseAuthService();
        private final TravelerController travelerController = new TravelerController();
        private final OrganizerController organizerController = new OrganizerController();
        private final PartnerController partnerController = new PartnerController();
        private final BrandController brandController = new BrandController();

        private Scene scene;

     
        public Scene getRoleSelectionScene() {

                BorderPane root = baseRoot();

                Button firstPageBackButton = createBackButton();

                ImageView topLogo = loadImage(
                                "/assets/images/logo-yt.png",
                                400,
                                200);

                topLogo.setPreserveRatio(true);

                StackPane topBar = new StackPane();

                topBar.setPrefHeight(200);
                topBar.setMinHeight(200);
                topBar.setMaxHeight(200);

                StackPane.setAlignment(
                                firstPageBackButton,
                                Pos.TOP_LEFT);

                StackPane.setMargin(
                                firstPageBackButton,
                                new Insets(28, 0, 0, 42));

                // Logo centered at the top
                StackPane.setAlignment(
                                topLogo,
                                Pos.TOP_CENTER);

                StackPane.setMargin(
                                topLogo,
                                new Insets(0, 0, 0, 0));

                topBar.getChildren().addAll(
                                topLogo,
                                firstPageBackButton);

                root.setTop(topBar);

             

                VBox content = new VBox(0);

                content.setMaxWidth(1080);

                content.setPadding(
                                new Insets(0, 24, 18, 12));

                // ---------------- HEADER ----------------

                VBox header = new VBox(0);
                header.setAlignment(Pos.CENTER);

                ImageView logo = loadImage(
                                "/assets/images/logo-yt.png",
                                400,
                                200);

                logo.setPreserveRatio(true);

              

                Label title = text(
                                "Select Your Path in the YatraSetu",
                                45,
                                WHITE,
                                true);

                HBox titleLine = new HBox(3);
                titleLine.setAlignment(Pos.CENTER);
                titleLine.getChildren().addAll(title);

             
                header.getChildren().addAll(
                               
                                titleLine,
                                 gap(5)

                );

                // ---------------- CARDS ----------------

                GridPane cards = new GridPane();

                cards.setHgap(25);
                cards.setVgap(25);
                cards.setPadding(new Insets(10, 0, 10, 0));

                ColumnConstraints c1 = new ColumnConstraints();
                c1.setPercentWidth(50);
                c1.setHgrow(Priority.ALWAYS);

                ColumnConstraints c2 = new ColumnConstraints();
                c2.setPercentWidth(50);
                c2.setHgrow(Priority.ALWAYS);

                cards.getColumnConstraints().addAll(c1, c2);

                addNewRoleCard(
                                cards,
                                0,
                                0,
                                UserRole.TRAVELER,
                                "/assets/icons/traveler.png",
                                "Traveler",
                                "Discover treks, journeys and unforgettable experiences.",
                                "#A4E52D");

                addNewRoleCard(
                                cards,
                                1,
                                0,
                                UserRole.ORGANIZER,
                                "/assets/icons/organizer.png",
                                "Travel Organizer",
                                "Manage trips, travelers, bookings and adventure operations.",
                                ORANGE);

                addNewRoleCard(
                                cards,
                                0,
                                1,
                                UserRole.PARTNER,
                                "/assets/icons/marketing-partner.png",
                                "Marketing Partner",
                                "Create travel content, campaigns and creative experiences.",
                                "#9B62FF");

                addNewRoleCard(
                                cards,
                                1,
                                1,
                                UserRole.BRAND,
                                "/assets/icons/brand.png",
                                "Brand / Sponsor",
                                "Partner with travel communities, organizers and experiences.",
                                ORANGE);


                content.getChildren().addAll(
                                header,
                                cards);

                StackPane scrollContent = new StackPane(content);
                scrollContent.setAlignment(Pos.TOP_CENTER);

                ScrollPane scroll = new ScrollPane(scrollContent);

                scroll.setFitToWidth(true);
                scroll.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scroll.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-background:transparent;" +
                                                "-fx-border-color:transparent;");

                scroll.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-background:transparent;" +
                                                "-fx-border-color:transparent;");

                root.setCenter(scroll);

                scene = new Scene(root, HomeStage.homeStage.getWidth(),
                                HomeStage.homeStage.getHeight());

                return scene;

        }

        private Button createBackButton() {
                Button backButton = new Button("←  Back");
                backButton.setFocusTraversable(false);
                backButton.setPrefHeight(38);
                backButton.setPadding(new Insets(7, 16, 7, 16));
                backButton.setStyle(
                                "-fx-background-color:rgba(255,132,29,0.14);" +
                                                "-fx-text-fill:" + WHITE + ";" +
                                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:12;" +
                                                "-fx-border-color:" + ORANGE + ";" +
                                                "-fx-border-width:1;" +
                                                "-fx-border-radius:12;" +
                                                "-fx-cursor:hand;");

                backButton.setOnMouseEntered(e -> backButton.setStyle(
                                "-fx-background-color:" + ORANGE + ";" +
                                                "-fx-text-fill:#07140F;" +
                                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:12;" +
                                                "-fx-border-color:" + ORANGE + ";" +
                                                "-fx-border-radius:12;" +
                                                "-fx-cursor:hand;"));

                backButton.setOnMouseExited(e -> backButton.setStyle(
                                "-fx-background-color:rgba(255,132,29,0.14);" +
                                                "-fx-text-fill:" + WHITE + ";" +
                                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:12;" +
                                                "-fx-border-color:" + ORANGE + ";" +
                                                "-fx-border-width:1;" +
                                                "-fx-border-radius:12;" +
                                                "-fx-cursor:hand;"));

                backButton.setOnAction(e -> navigateBackToLogin());
                return backButton;
        }

        private void navigateBackToLogin() {
                // Login.java already exposes this public method.
                Login.showLoginScene();
        }

        private Button createFormBackButton() {
                Button backButton = new Button("←  Back");
                // Button backButton = new createBackButton("←  Back");
                Button firstPageBackButton = createBackButton();

                backButton.setFocusTraversable(false);
                backButton.setPrefHeight(38);
                backButton.setPadding(new Insets(7, 16, 7, 16));
                 backButton.setStyle(
                                "-fx-background-color:rgba(255,132,29,0.14);" +
                                                "-fx-text-fill:" + WHITE + ";" +
                                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:12;" +
                                                "-fx-border-color:" + ORANGE + ";" +
                                                "-fx-border-width:1;" +
                                                "-fx-border-radius:12;" +
                                                "-fx-cursor:hand;");

                backButton.setOnMouseEntered(e -> backButton.setStyle(
                                "-fx-background-color:" + ORANGE + ";" +
                                                "-fx-text-fill:#07140F;" +
                                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:12;" +
                                                "-fx-border-color:" + ORANGE + ";" +
                                                "-fx-border-radius:12;" +
                                                "-fx-cursor:hand;"));

                backButton.setOnMouseExited(e -> backButton.setStyle(
                                "-fx-background-color:rgba(255,132,29,0.14);" +
                                                "-fx-text-fill:" + WHITE + ";" +
                                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:12;" +
                                                "-fx-border-color:" + ORANGE + ";" +
                                                "-fx-border-width:1;" +
                                                "-fx-border-radius:12;" +
                                                "-fx-cursor:hand;"));

                backButton.setOnAction(e -> {
                        if (HomeStage.homeStage != null) {
                                HomeStage.homeStage.setScene(getRoleSelectionScene());
                        }
                });
                return backButton;
        }

        // =========================================================
        // NEW ROLE CARD
        // =========================================================

        private void addNewRoleCard(
                        GridPane grid,
                        int col,
                        int row,
                        UserRole role,
                        String icon,
                        String title,
                        String description,
                        String accent) {

                // Compact fixed-height card: icon on the left, text in the middle,
                // and the arrow vertically centered on the right.
                HBox card = new HBox(24);

                card.setPrefHeight(205);
                card.setMinHeight(205);
                card.setMaxHeight(205);
                card.setMaxWidth(Double.MAX_VALUE);
                card.setPadding(new Insets(12, 18, 12, 18));
                card.setAlignment(Pos.CENTER_LEFT);

                String normalStyle = "-fx-background-color:#050B09;" +
                                "-fx-background-radius:12;" +
                                "-fx-border-color:" + accent + ";" +
                                "-fx-border-width:1;" +
                                "-fx-border-radius:12;";

                String hoverStyle = "-fx-background-color:#0A1510;" +
                                "-fx-background-radius:12;" +
                                "-fx-border-color:" + accent + ";" +
                                "-fx-border-width:2;" +
                                "-fx-border-radius:12;" +
                                "-fx-cursor:hand;";

                card.setStyle(normalStyle);

              

                StackPane iconBox = new StackPane();
                iconBox.setPrefWidth(116);
                iconBox.setMinWidth(116);
                iconBox.setMaxWidth(116);
                iconBox.setPrefHeight(160);
                iconBox.setMinHeight(160);
                iconBox.setMaxHeight(160);
                iconBox.setAlignment(Pos.CENTER);

                ImageView iconView = new ImageView();
                iconView.setFitWidth(104);
                iconView.setFitHeight(104);
                iconView.setPreserveRatio(true);
                iconView.setSmooth(true);

                try {
                        InputStream iconStream = getClass().getResourceAsStream(icon);
                        if (iconStream != null) {
                                iconView.setImage(new Image(iconStream));
                        } else {
                                System.err.println("Role icon not found: " + icon);
                        }
                } catch (Exception ex) {
                        System.err.println("Unable to load role icon: " + icon);
                        ex.printStackTrace();
                }

                iconBox.getChildren().add(iconView);

                // -----------------------------------------------------
                // TEXT CONTENT
                // -----------------------------------------------------

                VBox content = new VBox(5);
                content.setAlignment(Pos.CENTER_LEFT);
                content.setMaxWidth(Double.MAX_VALUE);
                HBox.setHgrow(content, Priority.ALWAYS);

                Label titleLabel = text(title, 25, WHITE, true);

                Label descriptionLabel = text(
                                description,
                                15,
                                "#D4BFB5",
                                false);
                descriptionLabel.setWrapText(true);
                descriptionLabel.setMaxWidth(Double.MAX_VALUE);

                content.getChildren().addAll(titleLabel, descriptionLabel);

            

                StackPane arrowBox = new StackPane();
                arrowBox.setPrefWidth(34);
                arrowBox.setMinWidth(34);
                arrowBox.setMaxWidth(34);
                arrowBox.setAlignment(Pos.CENTER);

                Label arrow = text("→", 30, accent, true);
                arrowBox.getChildren().add(arrow);

                card.getChildren().addAll(iconBox, content, arrowBox);

              

                card.setOnMouseEntered(e -> {
                        card.setStyle(hoverStyle);
                        card.setTranslateY(-3);
                });

                card.setOnMouseExited(e -> {
                        card.setStyle(normalStyle);
                        card.setTranslateY(0);
                });

                card.setOnMouseClicked(e -> {
                        if (HomeStage.homeStage != null) {
                                HomeStage.homeStage.setScene(getRoleSignupScene(role));
                        }
                });

                GridPane.setHgrow(card, Priority.ALWAYS);
                GridPane.setVgrow(card, Priority.ALWAYS);
                grid.add(card, col, row);
        }

    

        public Scene getRoleSignupScene(UserRole role) {

                BorderPane root = baseRoot();

                VBox page = new VBox(0);

                page.setPadding(
                                new Insets(28, 42, 30, 42));

                // ---------------- TOP BAR ----------------

                HBox top = new HBox(12);

                top.setAlignment(Pos.CENTER_LEFT);

                Button formBackButton = createFormBackButton();

                Hyperlink changeRole = linkButton(
                                "Change account type",
                                e -> {
                                        if (HomeStage.homeStage != null) {
                                                HomeStage.homeStage.setScene(getRoleSelectionScene());
                                        }
                                });

                top.getChildren().addAll(formBackButton);

                // ---------------- MAIN CARD ----------------

                VBox card = new VBox(0);

                card.setMaxWidth(940);

                card.setPadding(
                                new Insets(30));

                card.setStyle(
                                "-fx-background-color:" + CARD + ";" +
                                                "-fx-background-radius:20;" +
                                                "-fx-border-color:" + BORDER + ";" +
                                                "-fx-border-radius:20;");

                // ---------------- HEADING ----------------

                HBox heading = new HBox(14);

                heading.setAlignment(
                                Pos.CENTER_LEFT);

                VBox headingText = new VBox(4);

                headingText.getChildren().addAll(

                                text(
                                                roleTitle(role) + " account",
                                                26,
                                                WHITE,
                                                true),

                                text(
                                                roleSubtitle(role),
                                                11,
                                                MUTED,
                                                false));

                heading.getChildren().addAll(

                                text(
                                                roleSymbol(role),
                                                27,
                                                ORANGE,
                                                true),

                                headingText);

                // ---------------- HERO IMAGE ----------------

                StackPane formHero = new StackPane();

                formHero.setPrefHeight(105);

                formHero.setMinHeight(105);

                String formImagePath;

                switch (role) {

                        case TRAVELER:
                                formImagePath = "/assets/images/konkan.jpeg";
                                break;

                        case ORGANIZER:
                                formImagePath = "/assets/images/rajmachi.jpeg";
                                break;

                        case PARTNER:
                                formImagePath = "/assets/images/harihar.jpeg";
                                break;

                        case BRAND:
                                formImagePath = "/assets/images/goa_image.jpeg";
                                break;

                        default:
                                formImagePath = "/assets/images/konkan.jpeg";
                }

                ImageView formImage = loadImage(
                                formImagePath,
                                900,
                                105);

                formImage.setPreserveRatio(false);

                formImage.setOpacity(0.62);

                Region formOverlay = new Region();

                formOverlay.setStyle(
                                "-fx-background-color:" +
                                                "linear-gradient(to right," +
                                                "rgba(4,20,15,0.18)," +
                                                "rgba(11,36,27,0.95));");

                HBox formHeroCopy = new HBox();

                formHeroCopy.setAlignment(
                                Pos.CENTER_LEFT);

                formHeroCopy.setPadding(
                                new Insets(18));

                formHeroCopy.getChildren().add(

                                text(
                                                "WELCOME TO YATRASETU  •  "
                                                                + roleTitle(role).toUpperCase(),
                                                10,
                                                ORANGE,
                                                true));

                formHero.getChildren().addAll(
                                formImage,
                                formOverlay,
                                formHeroCopy);

                // ---------------- PROGRESS ----------------

                HBox progress = new HBox(7);

                progress.setPadding(
                                new Insets(22, 0, 20, 0));

                Region p1 = progressSegment(true);
                Region p2 = progressSegment(true);
                Region p3 = progressSegment(false);

                HBox.setHgrow(
                                p1,
                                Priority.ALWAYS);

                HBox.setHgrow(
                                p2,
                                Priority.ALWAYS);

                HBox.setHgrow(
                                p3,
                                Priority.ALWAYS);

                progress.getChildren().addAll(
                                p1,
                                p2,
                                p3);

                // ---------------- INPUTS ----------------

                Map<String, TextInputControl> inputs = new LinkedHashMap<>();

                VBox fields = new VBox(0);

                // =====================================================
                // TRAVELER
                // =====================================================

                if (role == UserRole.TRAVELER) {

                        section(
                                        fields,
                                        "PERSONAL INFORMATION");

                        addTextField(
                                        fields,
                                        inputs,
                                        "fullName",
                                        "Full name",
                                        "e.g. Aniket Birajdar");

                        twoFields(
                                        fields,
                                        inputs,
                                        "email",
                                        "Email address",
                                        "you@example.com",
                                        "phone",
                                        "Mobile number",
                                        "+91 XXXXX XXXXX");

                        twoFields(
                                        fields,
                                        inputs,
                                        "location",
                                        "Current location",
                                        "City, State",
                                        "bio",
                                        "Travel style",
                                        "Trekker, explorer, backpacker...");
                }

                // =====================================================
                // ORGANIZER
                // =====================================================

                else if (role == UserRole.ORGANIZER) {

                        section(
                                        fields,
                                        "ORGANIZATION INFORMATION");

                        addTextField(
                                        fields,
                                        inputs,
                                        "organizationName",
                                        "Organization name",
                                        "Your travel company / group name");

                        twoFields(
                                        fields,
                                        inputs,
                                        "ownerName",
                                        "Contact person",
                                        "Owner / manager name",
                                        "email",
                                        "Business email",
                                        "business@example.com");

                        twoFields(
                                        fields,
                                        inputs,
                                        "phone",
                                        "Business phone",
                                        "+91 XXXXX XXXXX",
                                        "location",
                                        "Office location",
                                        "City, State");

                        twoFields(
                                        fields,
                                        inputs,
                                        "organizationType",
                                        "Organization type",
                                        "Adventure travel organizer",
                                        "specialization",
                                        "Specialization",
                                        "Trekking, camping, tours...");

                        twoFields(
                                        fields,
                                        inputs,
                                        "experience",
                                        "Experience",
                                        "e.g. 8 years",
                                        "registrationNumber",
                                        "Registration number",
                                        "Business registration ID");

                        addTextArea(
                                        fields,
                                        inputs,
                                        "bio",
                                        "About organization",
                                        "Tell travelers about your experience, services and style.");
                }

          
                // PARTNER / BRAND

                else {

                        section(
                                        fields,
                                        "BUSINESS INFORMATION");

                        addTextField(
                                        fields,
                                        inputs,
                                        "businessName",
                                        role == UserRole.BRAND
                                                        ? "Brand name"
                                                        : "Business name",
                                        "Enter your business name");

                        twoFields(
                                        fields,
                                        inputs,
                                        "contactName",
                                        "Contact person",
                                        "Full name",
                                        "email",
                                        "Business email",
                                        "business@example.com");

                        twoFields(
                                        fields,
                                        inputs,
                                        "phone",
                                        "Phone number",
                                        "+91 XXXXX XXXXX",
                                        "location",
                                        "Business location",
                                        "City, State");

                        addTextArea(
                                        fields,
                                        inputs,
                                        "description",
                                        "About",
                                        "Tell us about your business and what you offer.");
                }

                // PASSWORD

                section(
                                fields,
                                "ACCOUNT SECURITY");

                PasswordField password = new PasswordField();

                password.setPromptText(
                                "Create a strong password");

                password.setPrefHeight(46);

                password.setStyle(
                                inputStyle());

                inputs.put(
                                "password",
                                password);

                PasswordField confirm = new PasswordField();

                confirm.setPromptText(
                                "Re-enter your password");

                confirm.setPrefHeight(46);

                confirm.setStyle(
                                inputStyle());

                inputs.put(
                                "confirmPassword",
                                confirm);

                HBox securityFields = new HBox(14);

                VBox passBox = fieldBox(
                                "Password",
                                password);

                VBox confirmBox = fieldBox(
                                "Confirm password",
                                confirm);

                HBox.setHgrow(
                                passBox,
                                Priority.ALWAYS);

                HBox.setHgrow(
                                confirmBox,
                                Priority.ALWAYS);

                securityFields.getChildren().addAll(
                                passBox,
                                confirmBox);

                fields.getChildren().add(
                                securityFields);

                // ---------------- TERMS ----------------

                CheckBox terms = new CheckBox(
                                "I agree to the YatraSetu Terms of Service and Privacy Policy.");

                terms.setStyle(
                                "-fx-text-fill:" + MUTED +
                                                "; -fx-font-size:10px;");

                terms.setPadding(
                                new Insets(18, 0, 5, 0));

                fields.getChildren().add(
                                terms);

                // ---------------- STATUS ----------------

                Label status = text(
                                "",
                                10,
                                "#FF7777",
                                false);

                status.setWrapText(true);

                status.setPadding(
                                new Insets(8, 0, 8, 0));

                // ---------------- CREATE BUTTON ----------------

                Button create = primaryButton(

                                role == UserRole.TRAVELER
                                                ? "Create Traveler Account"
                                                : "Submit for Verification");

                create.setPrefHeight(48);

                create.setMaxWidth(
                                Double.MAX_VALUE);

                create.setOnAction(e ->

                handleSignup(
                                role,
                                inputs,
                                password,
                                confirm,
                                terms,
                                status));

                Label bottomInfo = text(

                                role == UserRole.TRAVELER
                                                ? "You will verify your email/phone with an OTP before the account becomes active."
                                                : "Your registration will remain pending until a YatraSetu Admin verifies your account.",

                                10,
                                MUTED,
                                false);

                bottomInfo.setWrapText(true);

                card.getChildren().addAll(
                                heading,
                                gap(14),
                                formHero,
                                progress,
                                fields,
                                status,
                                create,
                                gap(10),
                                bottomInfo);

                StackPane cardWrap = new StackPane(card);

                VBox.setVgrow(
                                cardWrap,
                                Priority.ALWAYS);

                page.getChildren().addAll(
                                top,
                                gap(22),
                                cardWrap);

                ScrollPane scroll = new ScrollPane(page);

                scroll.setFitToWidth(true);

                scroll.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-background:transparent;" +
                                                "-fx-border-color:transparent;");

                root.setCenter(scroll);

                scene = new Scene(
                                root,
                                HomeStage.homeStage.getWidth(),
                                HomeStage.homeStage.getHeight());

                return scene;
        }

        // =========================================================
        private void handleSignup(
                        UserRole role,
                        Map<String, TextInputControl> inputs,
                        PasswordField password,
                        PasswordField confirm,
                        CheckBox terms,
                        Label status) {

                String email = value(inputs, "email");
                String pass = password.getText();
                String confirmPass = confirm.getText();
                String displayName = displayName(role, inputs);

                if (displayName.isEmpty()) {
                        setStatus(status,
                                        "Please complete the required name field.",
                                        false);
                        return;
                }

                if (email.isEmpty() || !isValidEmail(email)) {
                        setStatus(status,
                                        "Please enter a valid email address.",
                                        false);
                        return;
                }

                if (pass.length() < 6) {
                        setStatus(status,
                                        "Password must contain at least 6 characters.",
                                        false);
                        return;
                }

                if (!pass.equals(confirmPass)) {
                        setStatus(status,
                                        "Passwords do not match.",
                                        false);
                        return;
                }

                if (!terms.isSelected()) {
                        setStatus(status,
                                        "Please accept the Terms of Service and Privacy Policy.",
                                        false);
                        return;
                }

                try {

                        // Firebase Authentication duplicate check
                        if (authService.userExists(email)) {
                                setStatus(status,
                                                "An account already exists with this email.",
                                                false);
                                return;
                        }

                        // Create Firebase Auth account
                        String uid = authService.createUser(
                                        email,
                                        pass,
                                        displayName);

                        boolean saved = false;

                        switch (role) {

                                case TRAVELER:
                                        saved = registerTraveler(
                                                        uid,
                                                        inputs,
                                                        email);
                                        break;

                                case ORGANIZER:
                                        saved = registerOrganizer(
                                                        uid,
                                                        inputs,
                                                        email);
                                        break;

                                case PARTNER:
                                        saved = registerPartner(
                                                        uid,
                                                        inputs,
                                                        email);
                                        break;

                                case BRAND:
                                        saved = registerBrand(
                                                        uid,
                                                        inputs,
                                                        email);
                                        break;

                                default:
                                        setStatus(status,
                                                        "Invalid account type.",
                                                        false);
                                        return;
                        }

                        // If Firestore save failed, delete Firebase Auth user
                        if (!saved) {

                                authService.deleteUser(uid);

                                setStatus(status,
                                                "Account could not be saved. Please try again.",
                                                false);
                                return;
                        }

                        if (role == UserRole.TRAVELER) {

                                showInfo(
                                                "Account created",
                                                "Your Traveler account has been created successfully.");

                        } else {

                                showInfo(
                                                "Registration submitted",
                                                roleTitle(role)
                                                                + " account created successfully.\n\n"
                                                                + "Your application is now PENDING ADMIN VERIFICATION.\n\n"
                                                                + "You can sign in after Admin approval.");
                        }

                        Login.showLoginScene();

                } catch (Exception e) {

                        e.printStackTrace();

                        setStatus(
                                        status,
                                        "Registration failed: " + e.getMessage(),
                                        false);
                }
        }

        private boolean registerTraveler(
                        String uid,
                        Map<String, TextInputControl> inputs,
                        String email) {

                Traveler traveler = new Traveler();

                traveler.setUid(uid);
                traveler.setFullName(value(inputs, "fullName"));
                traveler.setEmail(email);
                traveler.setPhone(value(inputs, "phone"));
                traveler.setLocation(value(inputs, "location"));
                traveler.setBio(value(inputs, "bio"));

                traveler.setEmailVerified(false);
                traveler.setPhoneVerified(false);

                return travelerController.register(traveler);
        }

        private boolean registerOrganizer(
                        String uid,
                        Map<String, TextInputControl> inputs,
                        String email) {

                Organizer organizer = new Organizer();

                organizer.setUid(uid);
                organizer.setOrganizationName(
                                value(inputs, "organizationName"));

                organizer.setOwnerName(
                                value(inputs, "ownerName"));

                organizer.setEmail(email);
                organizer.setPhone(value(inputs, "phone"));
                organizer.setLocation(value(inputs, "location"));

                organizer.setOrganizationType(
                                value(inputs, "organizationType"));

                organizer.setSpecialization(
                                value(inputs, "specialization"));

                organizer.setExperience(
                                value(inputs, "experience"));

                organizer.setRegistrationNumber(
                                value(inputs, "registrationNumber"));

                organizer.setBio(value(inputs, "bio"));

                return organizerController.register(organizer);
        }

        private boolean registerPartner(
                        String uid,
                        Map<String, TextInputControl> inputs,
                        String email) {

                Partner partner = new Partner();

                partner.setUid(uid);
                partner.setBusinessName(
                                value(inputs, "businessName"));

                partner.setContactName(
                                value(inputs, "contactName"));

                partner.setEmail(email);
                partner.setPhone(value(inputs, "phone"));
                partner.setLocation(value(inputs, "location"));

                partner.setDescription(
                                value(inputs, "description"));

                return partnerController.register(partner);
        }

        private boolean registerBrand(
                        String uid,
                        Map<String, TextInputControl> inputs,
                        String email) {

                Brand brand = new Brand();

                brand.setUid(uid);
                brand.setBusinessName(
                                value(inputs, "businessName"));

                brand.setContactName(
                                value(inputs, "contactName"));

                brand.setEmail(email);
                brand.setPhone(value(inputs, "phone"));
                brand.setLocation(value(inputs, "location"));

                brand.setDescription(
                                value(inputs, "description"));

                return brandController.register(brand);
        }

        private void twoFields(
                        VBox parent,
                        Map<String, TextInputControl> inputs,
                        String key1,
                        String title1,
                        String prompt1,
                        String key2,
                        String title2,
                        String prompt2) {

                HBox row = new HBox(14);

                VBox a = new VBox(6);

                VBox b = new VBox(6);

                TextField f1 = new TextField();

                TextField f2 = new TextField();

                f1.setPromptText(prompt1);
                f2.setPromptText(prompt2);

                f1.setPrefHeight(46);
                f2.setPrefHeight(46);

                f1.setStyle(inputStyle());
                f2.setStyle(inputStyle());

                inputs.put(
                                key1,
                                f1);

                inputs.put(
                                key2,
                                f2);

                a.getChildren().addAll(
                                text(title1, 9, MUTED, true),
                                f1);

                b.getChildren().addAll(
                                text(title2, 9, MUTED, true),
                                f2);

                HBox.setHgrow(
                                a,
                                Priority.ALWAYS);

                HBox.setHgrow(
                                b,
                                Priority.ALWAYS);

                row.getChildren().addAll(
                                a,
                                b);

                row.setPadding(
                                new Insets(0, 0, 14, 0));

                parent.getChildren().add(
                                row);
        }

        // =========================================================
        // TEXT FIELD
        // =========================================================

        private void addTextField(
                        VBox parent,
                        Map<String, TextInputControl> inputs,
                        String key,
                        String title,
                        String prompt) {

                TextField field = new TextField();

                field.setPromptText(prompt);

                field.setPrefHeight(46);

                field.setStyle(
                                inputStyle());

                inputs.put(
                                key,
                                field);

                parent.getChildren().add(
                                fieldBox(
                                                title,
                                                field));
        }

        // =========================================================
        // TEXT AREA
        // =========================================================

        private void addTextArea(
                        VBox parent,
                        Map<String, TextInputControl> inputs,
                        String key,
                        String title,
                        String prompt) {

                TextArea area = new TextArea();

                area.setPromptText(prompt);

                area.setPrefRowCount(3);

                area.setWrapText(true);

                area.setStyle(
                                inputStyle()
                                                + "-fx-padding:10;");

                inputs.put(
                                key,
                                area);

                parent.getChildren().add(
                                fieldBox(
                                                title,
                                                area));
        }

        // =========================================================
        // SECTION
        // =========================================================

        private void section(
                        VBox parent,
                        String title) {

                Label label = text(
                                title,
                                9,
                                ORANGE,
                                true);

                label.setPadding(
                                new Insets(
                                                12,
                                                0,
                                                12,
                                                0));

                parent.getChildren().add(
                                label);
        }

        // =========================================================
        // FIELD BOX
        // =========================================================

        private VBox fieldBox(
                        String title,
                        Control input) {

                VBox box = new VBox(6);

                box.setPadding(
                                new Insets(
                                                0,
                                                0,
                                                14,
                                                0));

                box.getChildren().addAll(
                                text(
                                                title,
                                                9,
                                                MUTED,
                                                true),
                                input);

                return box;
        }

        // =========================================================
        // GET VALUE
        // =========================================================

        private String value(
                        Map<String, TextInputControl> inputs,
                        String key) {

                TextInputControl input = inputs.get(key);

                return input == null
                                ? ""
                                : input.getText().trim();
        }

        // =========================================================
        // DISPLAY NAME
        // =========================================================

        private String displayName(
                        UserRole role,
                        Map<String, TextInputControl> inputs) {

                if (role == UserRole.TRAVELER) {

                        return value(
                                        inputs,
                                        "fullName");
                }

                if (role == UserRole.ORGANIZER) {

                        return value(
                                        inputs,
                                        "organizationName");
                }

                return value(
                                inputs,
                                "businessName");
        }

     

        private String roleTitle(UserRole role) {

                switch (role) {

                        case TRAVELER:
                                return "Traveler";

                        case ORGANIZER:
                                return "Organizer";

                        case PARTNER:
                                return "Partner";

                        case BRAND:
                                return "Brand";

                        default:
                                return "Account";
                }
        }

        // =========================================================
        // ROLE SUBTITLE
        // =========================================================

        private String roleSubtitle(UserRole role) {

                switch (role) {

                        case TRAVELER:
                                return "Create your personal travel account and start exploring.";

                        case ORGANIZER:
                                return "Register your travel organization and grow your business on YatraSetu.";

                        case PARTNER:
                                return "Register your service business and connect with the travel ecosystem.";

                        case BRAND:
                                return "Create your brand presence and unlock travel partnership opportunities.";

                        default:
                                return "";
                }
        }

        // =========================================================
        // ROLE SYMBOL
        // =========================================================

        private String roleSymbol(UserRole role) {

                switch (role) {

                        case TRAVELER:
                                return "✦";

                        case ORGANIZER:
                                return "◈";

                        case PARTNER:
                                return "◇";

                        case BRAND:
                                return "◆";

                        default:
                                return "•";
                }
        }

        // =========================================================
        // EMAIL VALIDATION
        // =========================================================

        private boolean isValidEmail(
                        String email) {

                return email.matches(
                                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
        }

        
        private BorderPane baseRoot() {

                BorderPane root = new BorderPane();

                Image backgroundImage = new Image(
                                getClass().getResourceAsStream(
                                                "/assets/images/signup-background.png"));

                BackgroundSize backgroundSize = new BackgroundSize(
                                1.0,
                                1.0,
                                true,
                                true,
                                false,
                                true);

                BackgroundImage background = new BackgroundImage(
                                backgroundImage,
                                BackgroundRepeat.NO_REPEAT,
                                BackgroundRepeat.NO_REPEAT,
                                BackgroundPosition.CENTER,
                                backgroundSize);

                root.setBackground(new Background(background));

                return root;
        }

     

        private HBox brandMark() {

                HBox box = new HBox(10);

                box.setAlignment(
                                Pos.CENTER_LEFT);

                ImageView logo = loadLogo(
                                44,
                                44);

                VBox name = new VBox(1);

                name.getChildren().addAll(

                                text(
                                                "YatraSetu",
                                                19,
                                                WHITE,
                                                true),

                                text(
                                                "LET'S EXPLORE TOGETHER",
                                                7,
                                                MUTED,
                                                true));

                box.getChildren().addAll(
                                logo,
                                name);

                return box;
        }

       
        private ImageView loadImage(
                        String path,
                        double width,
                        double height) {

                try {

                        Image image = new Image(
                                        SignupView.class
                                                        .getResourceAsStream(path));

                        ImageView view = new ImageView(image);

                        view.setFitWidth(width);

                        view.setFitHeight(height);

                        view.setPreserveRatio(true);

                        return view;

                } catch (Exception ex) {

                        return new ImageView();
                }
        }

        private ImageView loadLogo(
                        double width,
                        double height) {

                return loadImage(
                                "/assets/images/logo-yt.png",
                                width,
                                height);
        }

     

        private Region spacer() {

                Region r = new Region();

                HBox.setHgrow(
                                r,
                                Priority.ALWAYS);

                VBox.setVgrow(
                                r,
                                Priority.ALWAYS);

                return r;
        }

       

        private Region gapWidth(double width) {

                Region r = new Region();
                r.setMinWidth(width);
                r.setPrefWidth(width);
                r.setMaxWidth(width);
                return r;
        }


        private Region gap(
                        double height) {

                Region r = new Region();

                r.setMinHeight(height);

                r.setPrefHeight(height);

                return r;
        }

        

        private Region progressSegment(
                        boolean active) {

                Region r = new Region();

                r.setPrefHeight(4);

                r.setStyle(
                                "-fx-background-color:"
                                                + (active
                                                                ? ORANGE
                                                                : BORDER)
                                                + ";"
                                                + "-fx-background-radius:5;");

                return r;
        }

       

        private Button primaryButton(
                        String value) {

                Button button = new Button(value);

                button.setStyle(
                                "-fx-background-color:"
                                                + ORANGE
                                                + ";"
                                                + "-fx-text-fill:white;"
                                                + "-fx-font-size:12px;"
                                                + "-fx-font-weight:bold;"
                                                + "-fx-background-radius:10;"
                                                + "-fx-cursor:hand;");

                return button;
        }

     
        private Hyperlink linkButton(
                        String value,
                        javafx.event.EventHandler<javafx.event.ActionEvent> handler) {

                Hyperlink link = new Hyperlink(value);

                link.setStyle(
                                "-fx-text-fill:"
                                                + ORANGE
                                                + ";"
                                                + "-fx-font-size:11px;"
                                                + "-fx-font-weight:bold;"
                                                + "-fx-padding:4;");

                link.setOnAction(handler);

                return link;
        }

      
        private Label text(
                        String value,
                        double size,
                        String color,
                        boolean bold) {

                Label label = new Label(value);

                label.setWrapText(true);

                label.setStyle(
                                "-fx-text-fill:"
                                                + color
                                                + ";"
                                                + "-fx-font-size:"
                                                + size
                                                + "px;"
                                                + "-fx-font-weight:"
                                                + (bold
                                                                ? "bold"
                                                                : "normal")
                                                + ";");

                return label;
        }

       
        private String inputStyle() {

                return "-fx-background-color:"
                                + BG
                                + ";"
                                + "-fx-text-fill:"
                                + WHITE
                                + ";"
                                + "-fx-prompt-text-fill:"
                                + MUTED
                                + ";"
                                + "-fx-font-size:12px;"
                                + "-fx-background-radius:10;"
                                + "-fx-border-color:"
                                + BORDER
                                + ";"
                                + "-fx-border-radius:10;"
                                + "-fx-padding:0 14;";
        }

     

        private void setStatus(
                        Label label,
                        String value,
                        boolean success) {

                label.setText(value);

                label.setStyle(
                                "-fx-text-fill:"
                                                + (success
                                                                ? "#39E86A"
                                                                : "#FF7777")
                                                + ";"
                                                + "-fx-font-size:10px;");
        }

    
        private void showInfo(
                        String title,
                        String message) {

                Alert alert = new Alert(
                                Alert.AlertType.INFORMATION);

                alert.setTitle(title);

                alert.setHeaderText(null);

                alert.setContentText(message);

                alert.showAndWait();
        }
}
