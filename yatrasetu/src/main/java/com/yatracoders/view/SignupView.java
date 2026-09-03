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
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Full YatraSetu registration flow.
 *
 * Admin is intentionally excluded from public registration.
 * Traveler -> OTP verification -> active account.
 * Organizer/Partner/Brand -> pending -> Admin verification.
 */
public class SignupView {

    private static final String BG = "#04140F";
    private static final String CARD = "#0B241B";
    private static final String BORDER = "#194D3A";
    private static final String ORANGE = "#FF841D";
    private static final String WHITE = "#F5F4EE";
    private static final String MUTED = "#8FA39A";
    private final FirebaseAuthService authService = new FirebaseAuthService();

private final TravelerController travelerController =
        new TravelerController();

private final OrganizerController organizerController =
        new OrganizerController();

private final PartnerController partnerController =
        new PartnerController();

private final BrandController brandController =
        new BrandController();

    private Scene scene;

    public Scene getRoleSelectionScene() {
        BorderPane root = baseRoot();

        VBox content = new VBox(0);
        content.setMaxWidth(1040);
        content.setPadding(new Insets(34, 46, 38, 46));

        HBox top = new HBox();
        top.setAlignment(Pos.CENTER_LEFT);
        top.getChildren().addAll(
                brandMark(),
                spacer(),
                linkButton("← Back to Sign In", e -> Login.showLoginScene())
        );

        Label eyebrow = text("CREATE YOUR ACCOUNT", 10, ORANGE, true);
        Label title = text("Join YatraSetu", 34, WHITE, true);
        Label subtitle = text(
                "Choose how you want to be part of the YatraSetu travel community.",
                13, MUTED, false
        );

        HBox hero = new HBox(20);
        hero.setPadding(new Insets(24, 0, 18, 0));
        hero.setAlignment(Pos.CENTER_LEFT);

        StackPane heroVisual = new StackPane();
        heroVisual.setPrefSize(330, 170);
        heroVisual.setMinSize(330, 170);
        ImageView heroImage = loadImage("/assets/images/goa_image.jpeg", 330, 170);
        heroImage.setPreserveRatio(false);
        heroImage.setOpacity(0.72);
        Region heroOverlay = new Region();
        heroOverlay.setStyle(
                "-fx-background-color:linear-gradient(to right, rgba(11,36,27,0.12), rgba(11,36,27,0.82));"
        );
        VBox heroCopy = new VBox(5);
        heroCopy.setPadding(new Insets(18));
        heroCopy.getChildren().addAll(
                text("ONE COMMUNITY. MANY JOURNEYS.", 9, ORANGE, true),
                text("Choose your wayto explore.", 23, WHITE, true),
                text("Your account type decides the tools, dashboard and experiences you get.", 10, "#D2DED8", false)
        );
        heroVisual.getChildren().addAll(heroImage, heroOverlay, heroCopy);

        VBox heroRight = new VBox(6);
        heroRight.setMaxWidth(540);
        heroRight.getChildren().addAll(
                text("Built for every side of travel", 18, WHITE, true),
                text(
                        "Whether you travel, organize, provide services or represent a brand, " +
                        "YatraSetu gives you a focused experience without mixing roles.",
                        11, MUTED, false
                ),
                gap(5),
                text("Traveler  •  Organizer  •  Partner  •  Brand", 10, ORANGE, true)
        );
        hero.getChildren().addAll(heroVisual, heroRight);

        GridPane cards = new GridPane();
        cards.setHgap(16);
        cards.setVgap(16);
        cards.setPadding(new Insets(12, 0, 22, 0));

        addRoleCard(cards, 0, 0, UserRole.TRAVELER, "Traveler", "Explore • Connect • Travel",
                "Discover trips, join communities, chat with people and manage your complete journey.", "✦", "Instant activation after OTP");
        addRoleCard(cards, 1, 0, UserRole.ORGANIZER, "Organizer", "Create • Manage • Grow",
                "Publish trips, manage bookings, handle custom requests and build your travel business.", "◈", "Admin verification required");
        addRoleCard(cards, 0, 1, UserRole.PARTNER, "Partner", "Services • Leads • Business",
                "Offer travel services and collaborate with organizers and travelers across YatraSetu.", "◇", "Admin verification required");
        addRoleCard(cards, 1, 1, UserRole.BRAND, "Brand", "Products • Campaigns • Reach",
                "Connect your brand with the travel ecosystem through products, campaigns and partnerships.", "◆", "Admin verification required");

        ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(50);
        ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(50);
        cards.getColumnConstraints().addAll(c1, c2);

        HBox adminNote = new HBox(10);
        adminNote.setAlignment(Pos.CENTER_LEFT);
        adminNote.setPadding(new Insets(14));
        adminNote.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;"
        );
        adminNote.getChildren().addAll(
                text("ADMIN", 9, ORANGE, true),
                text("Admin accounts are managed privately and are not available for public sign up.", 10, MUTED, false)
        );

        content.getChildren().addAll(top, gap(34), eyebrow, gap(7), title, gap(6), subtitle, hero, cards, adminNote);

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color:transparent; -fx-background:transparent; -fx-border-color:transparent;");
        root.setCenter(scroll);

        scene = new Scene(root, 1440, 900);
        return scene;
    }

    private void addRoleCard(GridPane grid, int col, int row, UserRole role, String title,
                              String kicker, String description, String icon, String status) {
        VBox card = new VBox(0);
        card.setMinHeight(255);
        card.setPadding(new Insets(0));
        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:18;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:18;"
        );

        StackPane imageBox = new StackPane();
        imageBox.setPrefHeight(88);
        imageBox.setMinHeight(88);

        String imagePath;
        switch (role) {
            case TRAVELER: imagePath = "/assets/images/traveler.jpeg"; break;
            case ORGANIZER: imagePath = "/assets/images/organizer.jpeg"; break;
            case PARTNER: imagePath = "/assets/images/partner.jpeg"; break;
            case BRAND: imagePath = "/assets/images/brand.jpeg"; break;
            default: imagePath = "/assets/images/konkan.jpeg";
        }

        ImageView image = loadImage(imagePath, 490, 88);
        image.setPreserveRatio(false);
        image.setOpacity(0.68);

        Region imageOverlay = new Region();
        imageOverlay.setStyle(
                "-fx-background-color:linear-gradient(to bottom, rgba(4,20,15,0.05), rgba(11,36,27,0.96));"
        );
        imageBox.getChildren().addAll(image, imageOverlay);

        HBox iconRow = new HBox();
        iconRow.setAlignment(Pos.CENTER_LEFT);
        iconRow.setPadding(new Insets(0, 22, 0, 22));
        Label iconLabel = text(icon, 24, ORANGE, true);
        Region push = spacer();
        Label roleTag = text(status, 8, "#D2DED8", true);
        iconRow.getChildren().addAll(iconLabel, push, roleTag);
        StackPane.setAlignment(iconRow, Pos.BOTTOM_LEFT);

        imageBox.getChildren().add(iconRow);

        VBox body = new VBox(0);
        body.setPadding(new Insets(17, 22, 20, 22));

        Label titleLabel = text(title, 20, WHITE, true);
        Label kickerLabel = text(kicker, 9, ORANGE, true);
        Label desc = text(description, 10, MUTED, false);
        desc.setWrapText(true);

        Button continueButton = new Button("Continue as " + title + "  →");
        continueButton.setMaxWidth(Double.MAX_VALUE);
        continueButton.setPrefHeight(42);
        continueButton.setStyle(
                "-fx-background-color:#102E23;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:9;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-cursor:hand;"
        );
        continueButton.setOnAction(e -> Login.homeStage.setScene(getRoleSignupScene(role)));

        body.getChildren().addAll(
                titleLabel, gap(3), kickerLabel, gap(8), desc, gap(15), continueButton
        );
        card.getChildren().addAll(imageBox, body);
        grid.add(card, col, row);
    }

    public Scene getRoleSignupScene(UserRole role) {
        BorderPane root = baseRoot();

        VBox page = new VBox(0);
        page.setPadding(new Insets(28, 42, 30, 42));

        HBox top = new HBox();
        top.setAlignment(Pos.CENTER_LEFT);
        top.getChildren().addAll(
                brandMark(),
                spacer(),
                linkButton("← Change account type", e -> Login.homeStage.setScene(getRoleSelectionScene()))
        );

        VBox card = new VBox(0);
        card.setMaxWidth(940);
        card.setPadding(new Insets(30));
        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:20;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:20;"
        );

        HBox heading = new HBox(14);
        heading.setAlignment(Pos.CENTER_LEFT);
        heading.getChildren().addAll(
                text(roleSymbol(role), 27, ORANGE, true),
                new VBox(4,
                        text(roleTitle(role) + " account", 26, WHITE, true),
                        text(roleSubtitle(role), 11, MUTED, false)
                )
        );

        StackPane formHero = new StackPane();
        formHero.setPrefHeight(105);
        formHero.setMinHeight(105);
        String formImagePath;
        switch (role) {
            case TRAVELER: formImagePath = "/assets/images/konkan.jpeg"; break;
            case ORGANIZER: formImagePath = "/assets/images/rajmachi.jpeg"; break;
            case PARTNER: formImagePath = "/assets/images/harihar.jpeg"; break;
            case BRAND: formImagePath = "/assets/images/goa_image.jpeg"; break;
            default: formImagePath = "/assets/images/konkan.jpeg";
        }
        ImageView formImage = loadImage(formImagePath, 900, 105);
        formImage.setPreserveRatio(false);
        formImage.setOpacity(0.62);
        Region formOverlay = new Region();
        formOverlay.setStyle(
                "-fx-background-color:linear-gradient(to right, rgba(4,20,15,0.18), rgba(11,36,27,0.95));"
        );
        HBox formHeroCopy = new HBox();
        formHeroCopy.setAlignment(Pos.CENTER_LEFT);
        formHeroCopy.setPadding(new Insets(18));
        formHeroCopy.getChildren().addAll(
                text("WELCOME TO YATRASETU  •  " + roleTitle(role).toUpperCase(), 10, ORANGE, true)
        );
        formHero.getChildren().addAll(formImage, formOverlay, formHeroCopy);

        HBox progress = new HBox(7);
        progress.setPadding(new Insets(22, 0, 20, 0));
        Region p1 = progressSegment(true);
        Region p2 = progressSegment(true);
        Region p3 = progressSegment(false);
        HBox.setHgrow(p1, Priority.ALWAYS);
        HBox.setHgrow(p2, Priority.ALWAYS);
        HBox.setHgrow(p3, Priority.ALWAYS);
        progress.getChildren().addAll(p1, p2, p3);

        Map<String, TextInputControl> inputs = new LinkedHashMap<>();
        VBox fields = new VBox(0);

        if (role == UserRole.TRAVELER) {
            section(fields, "PERSONAL INFORMATION");
            addTextField(fields, inputs, "fullName", "Full name", "e.g. Aniket Birajdar");
            twoFields(fields, inputs,
                    "email", "Email address", "you@example.com",
                    "phone", "Mobile number", "+91 XXXXX XXXXX");
            twoFields(fields, inputs,
                    "location", "Current location", "City, State",
                    "bio", "Travel style", "Trekker, explorer, backpacker...");
        } else if (role == UserRole.ORGANIZER) {
            section(fields, "ORGANIZATION INFORMATION");
            addTextField(fields, inputs, "organizationName", "Organization name", "Your travel company / group name");
            twoFields(fields, inputs,
                    "ownerName", "Contact person", "Owner / manager name",
                    "email", "Business email", "business@example.com");
            twoFields(fields, inputs,
                    "phone", "Business phone", "+91 XXXXX XXXXX",
                    "location", "Office location", "City, State");
            twoFields(fields, inputs,
                    "organizationType", "Organization type", "Adventure travel organizer",
                    "specialization", "Specialization", "Trekking, camping, tours...");
            twoFields(fields, inputs,
                    "experience", "Experience", "e.g. 8 years",
                    "registrationNumber", "Registration number", "Business registration ID");
            addTextArea(fields, inputs, "bio", "About organization", "Tell travelers about your experience, services and style.");
        } else {
            section(fields, "BUSINESS INFORMATION");
            addTextField(fields, inputs, "businessName", role == UserRole.BRAND ? "Brand name" : "Business name", "Enter your business name");
            twoFields(fields, inputs,
                    "contactName", "Contact person", "Full name",
                    "email", "Business email", "business@example.com");
            twoFields(fields, inputs,
                    "phone", "Phone number", "+91 XXXXX XXXXX",
                    "location", "Business location", "City, State");
            addTextArea(fields, inputs, "description", "About", "Tell us about your business and what you offer.");
        }

        section(fields, "ACCOUNT SECURITY");
        PasswordField password = new PasswordField();
        password.setPromptText("Create a strong password");
        password.setPrefHeight(46);
        password.setStyle(inputStyle());
        inputs.put("password", password);

        PasswordField confirm = new PasswordField();
        confirm.setPromptText("Re-enter your password");
        confirm.setPrefHeight(46);
        confirm.setStyle(inputStyle());
        inputs.put("confirmPassword", confirm);

        HBox securityFields = new HBox(14);
        VBox passBox = fieldBox("Password", password);
        VBox confirmBox = fieldBox("Confirm password", confirm);
        HBox.setHgrow(passBox, Priority.ALWAYS);
        HBox.setHgrow(confirmBox, Priority.ALWAYS);
        securityFields.getChildren().addAll(passBox, confirmBox);
        fields.getChildren().add(securityFields);

        CheckBox terms = new CheckBox("I agree to the YatraSetu Terms of Service and Privacy Policy.");
        terms.setStyle("-fx-text-fill:" + MUTED + "; -fx-font-size:10px;");
        terms.setPadding(new Insets(18, 0, 5, 0));
        fields.getChildren().add(terms);

        Label status = text("", 10, "#FF7777", false);
        status.setWrapText(true);
        status.setPadding(new Insets(8, 0, 8, 0));

        Button create = primaryButton(

            
            role == UserRole.TRAVELER ? "Create Traveler Account" : "Submit for Verification"
        );
        create.setPrefHeight(48);
        create.setMaxWidth(Double.MAX_VALUE);
        create.setOnAction(e -> handleSignup(role, inputs, password, confirm, terms, status));

        Label bottomInfo = text(
                role == UserRole.TRAVELER
                        ? "You will verify your email/phone with an OTP before the account becomes active."
                        : "Your registration will remain pending until a YatraSetu Admin verifies your account.",
                10, MUTED, false
        );
        bottomInfo.setWrapText(true);

        card.getChildren().addAll(heading, gap(14), formHero, progress, fields, status, create, gap(10), bottomInfo);

        StackPane cardWrap = new StackPane(card);
        VBox.setVgrow(cardWrap, Priority.ALWAYS);
        page.getChildren().addAll(top, gap(22), cardWrap);

        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color:transparent; -fx-background:transparent; -fx-border-color:transparent;");
        root.setCenter(scroll);

        scene = new Scene(root, 1440, 900);
        return scene;
    }

    private void handleSignup(
        UserRole role,
        Map<String, TextInputControl> inputs,
        PasswordField password,
        PasswordField confirm,
        CheckBox terms,
        Label status
) {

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
                displayName
        );

        boolean saved = false;

        switch (role) {

            case TRAVELER:
                saved = registerTraveler(
                        uid,
                        inputs,
                        email
                );
                break;

            case ORGANIZER:
                saved = registerOrganizer(
                        uid,
                        inputs,
                        email
                );
                break;

            case PARTNER:
                saved = registerPartner(
                        uid,
                        inputs,
                        email
                );
                break;

            case BRAND:
                saved = registerBrand(
                        uid,
                        inputs,
                        email
                );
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
                    "Your Traveler account has been created successfully."
            );

        } else {

            showInfo(
                    "Registration submitted",
                    roleTitle(role)
                            + " account created successfully.\n\n"
                            + "Your application is now PENDING ADMIN VERIFICATION.\n\n"
                            + "You can sign in after Admin approval."
            );
        }

        Login.showLoginScene();

    } catch (Exception e) {

        e.printStackTrace();

        setStatus(
                status,
                "Registration failed: " + e.getMessage(),
                false
        );
    }
}

private boolean registerTraveler(
        String uid,
        Map<String, TextInputControl> inputs,
        String email
) {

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
        String email
) {

    Organizer organizer = new Organizer();

    organizer.setUid(uid);
    organizer.setOrganizationName(
            value(inputs, "organizationName")
    );

    organizer.setOwnerName(
            value(inputs, "ownerName")
    );

    organizer.setEmail(email);
    organizer.setPhone(value(inputs, "phone"));
    organizer.setLocation(value(inputs, "location"));

    organizer.setOrganizationType(
            value(inputs, "organizationType")
    );

    organizer.setSpecialization(
            value(inputs, "specialization")
    );

    organizer.setExperience(
            value(inputs, "experience")
    );

    organizer.setRegistrationNumber(
            value(inputs, "registrationNumber")
    );

    organizer.setBio(value(inputs, "bio"));

    return organizerController.register(organizer);
} private boolean registerPartner(
        String uid,
        Map<String, TextInputControl> inputs,
        String email
) {

    Partner partner = new Partner();

    partner.setUid(uid);
    partner.setBusinessName(
            value(inputs, "businessName")
    );

    partner.setContactName(
            value(inputs, "contactName")
    );

    partner.setEmail(email);
    partner.setPhone(value(inputs, "phone"));
    partner.setLocation(value(inputs, "location"));

    partner.setDescription(
            value(inputs, "description")
    );

    return partnerController.register(partner);
} private boolean registerBrand(
        String uid,
        Map<String, TextInputControl> inputs,
        String email
) {

    Brand brand = new Brand();

    brand.setUid(uid);
    brand.setBusinessName(
            value(inputs, "businessName")
    );

    brand.setContactName(
            value(inputs, "contactName")
    );

    brand.setEmail(email);
    brand.setPhone(value(inputs, "phone"));
    brand.setLocation(value(inputs, "location"));

    brand.setDescription(
            value(inputs, "description")
    );

    return brandController.register(brand);
}



    private void twoFields(VBox parent, Map<String, TextInputControl> inputs,
                           String key1, String title1, String prompt1,
                           String key2, String title2, String prompt2) {
        HBox row = new HBox(14);
        VBox a = new VBox(6);
        VBox b = new VBox(6);
        TextField f1 = new TextField();
        TextField f2 = new TextField();
        f1.setPromptText(prompt1); f2.setPromptText(prompt2);
        f1.setPrefHeight(46); f2.setPrefHeight(46);
        f1.setStyle(inputStyle()); f2.setStyle(inputStyle());
        inputs.put(key1, f1); inputs.put(key2, f2);
        a.getChildren().addAll(text(title1, 9, MUTED, true), f1);
        b.getChildren().addAll(text(title2, 9, MUTED, true), f2);
        HBox.setHgrow(a, Priority.ALWAYS); HBox.setHgrow(b, Priority.ALWAYS);
        row.getChildren().addAll(a, b);
        row.setPadding(new Insets(0, 0, 14, 0));
        parent.getChildren().add(row);
    }

    private void addTextField(VBox parent, Map<String, TextInputControl> inputs,
                              String key, String title, String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefHeight(46);
        field.setStyle(inputStyle());
        inputs.put(key, field);
        parent.getChildren().add(fieldBox(title, field));
    }

    private void addTextArea(VBox parent, Map<String, TextInputControl> inputs,
                             String key, String title, String prompt) {
        TextArea area = new TextArea();
        area.setPromptText(prompt);
        area.setPrefRowCount(3);
        area.setWrapText(true);
        area.setStyle(inputStyle() + "-fx-padding:10;");
        inputs.put(key, area);
        parent.getChildren().add(fieldBox(title, area));
    }

    private void section(VBox parent, String title) {
        Label l = text(title, 9, ORANGE, true);
        l.setPadding(new Insets(12, 0, 12, 0));
        parent.getChildren().add(l);
    }

    private VBox fieldBox(String title, Control input) {
        VBox box = new VBox(6);
        box.setPadding(new Insets(0, 0, 14, 0));
        box.getChildren().addAll(text(title, 9, MUTED, true), input);
        return box;
    }

    private String value(Map<String, TextInputControl> inputs, String key) {
        TextInputControl input = inputs.get(key);
        return input == null ? "" : input.getText().trim();
    }



    private String displayName(UserRole  role, Map<String, TextInputControl> inputs) {
        if (role == UserRole .TRAVELER) return value(inputs, "fullName");
        if (role == UserRole .ORGANIZER) return value(inputs, "organizationName");
        return value(inputs, "businessName");
    }

    private String roleTitle(UserRole  role) {
        switch (role) {
            case TRAVELER: return "Traveler";
            case ORGANIZER: return "Organizer";
            case PARTNER: return "Partner";
            case BRAND: return "Brand";
            default: return "Account";
        }
    }

    private String roleSubtitle(UserRole  role) {
        switch (role) {
            case TRAVELER: return "Create your personal travel account and start exploring.";
            case ORGANIZER: return "Register your travel organization and grow your business on YatraSetu.";
            case PARTNER: return "Register your service business and connect with the travel ecosystem.";
            case BRAND: return "Create your brand presence and unlock travel partnership opportunities.";
            default: return "";
        }
    }

    private String roleSymbol(UserRole  role) {
        switch (role) {
            case TRAVELER: return "✦";
            case ORGANIZER: return "◈";
            case PARTNER: return "◇";
            case BRAND: return "◆";
            default: return "•";
        }
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    private BorderPane baseRoot() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + BG + ";");
        return root;
    }

    private HBox brandMark() {
        HBox box = new HBox(10);
        box.setAlignment(Pos.CENTER_LEFT);

        ImageView logo = loadLogo(44, 44);
        VBox name = new VBox(1);
        name.getChildren().addAll(
                text("YatraSetu", 19, WHITE, true),
                text("LET'S EXPLORE TOGETHER", 7, MUTED, true)
        );

        box.getChildren().addAll(logo, name);
        return box;
    }

    private ImageView loadImage(String path, double width, double height) {
        try {
            Image image = new Image(
                    SignupView.class.getResourceAsStream(path)
            );
            ImageView view = new ImageView(image);
            view.setFitWidth(width);
            view.setFitHeight(height);
            view.setPreserveRatio(true);
            return view;
        } catch (Exception ex) {
            return new ImageView();
        }
    }

    private ImageView loadLogo(double width, double height) {
        return loadImage("/assets/images/logo-yt.png", width, height);
    }

    private Region spacer() {
        Region r = new Region();
        HBox.setHgrow(r, Priority.ALWAYS);
        VBox.setVgrow(r, Priority.ALWAYS);
        return r;
    }

    private Region gap(double h) {
        Region r = new Region();
        r.setMinHeight(h); r.setPrefHeight(h);
        return r;
    }

    private Region progressSegment(boolean active) {
        Region r = new Region();
        r.setPrefHeight(4);
        r.setStyle("-fx-background-color:" + (active ? ORANGE : BORDER) + "; -fx-background-radius:5;");
        return r;
    }

    private Button primaryButton(String text) {
        Button b = new Button(text);
        b.setStyle("-fx-background-color:" + ORANGE + "; -fx-text-fill:white; -fx-font-size:12px; -fx-font-weight:bold; -fx-background-radius:10; -fx-cursor:hand;");
        return b;
    }

    private Hyperlink linkButton(String value, javafx.event.EventHandler<javafx.event.ActionEvent> handler) {
        Hyperlink h = new Hyperlink(value);
        h.setStyle("-fx-text-fill:" + ORANGE + "; -fx-font-size:11px; -fx-font-weight:bold; -fx-padding:4;");
        h.setOnAction(handler);
        return h;
    }

    private Label text(String value, double size, String color, boolean bold) {
        Label l = new Label(value);
        l.setWrapText(true);
        l.setStyle("-fx-text-fill:" + color + "; -fx-font-size:" + size + "px; -fx-font-weight:" + (bold ? "bold" : "normal") + ";");
        return l;
    }

    private String inputStyle() {
        return "-fx-background-color:" + BG + "; -fx-text-fill:" + WHITE + "; -fx-prompt-text-fill:" + MUTED + "; -fx-font-size:12px; -fx-background-radius:10; -fx-border-color:" + BORDER + "; -fx-border-radius:10; -fx-padding:0 14;";
    }

    private void setStatus(Label label, String value, boolean success) {
        label.setText(value);
        label.setStyle("-fx-text-fill:" + (success ? "#39E86A" : "#FF7777") + "; -fx-font-size:10px;");
    }

    private void showInfo(String title, String message) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title); a.setHeaderText(null); a.setContentText(message); a.showAndWait();
    }
}
