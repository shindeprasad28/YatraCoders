package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;

import com.yatracoders.model.LoggedInUser;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import com.yatracoders.dao.AdminUserDao;
import com.yatracoders.model.AdminUser;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.UserRole;

import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class AdminDashboard {

public static final String BG = Sidebar.BG;
public static final String CARD = Sidebar.CARD;
public static final String CARD_2 = "#102E23";
public static final String BORDER = Sidebar.BORDER;

public static final String GREEN = "#194D3A";
public static final String GREEN_BRIGHT = "#39E86A";

public static final String ORANGE = Sidebar.ORANGE;
public static final String ORANGE_LIGHT = "#FFB36B";

public static final String WHITE = Sidebar.WHITE;
public static final String TEXT = Sidebar.TEXT;
public static final String MUTED = Sidebar.MUTED;

private Scene scene;

private final LoggedInUser currentUser;
private final String adminName;

public AdminDashboard() {

    currentUser = Login.getCurrentUser();

    if (currentUser != null
            && currentUser.getDisplayName() != null
            && !currentUser.getDisplayName().trim().isEmpty()) {

        adminName = currentUser.getDisplayName().trim();

    } else {

        adminName = "Admin";
    }
}

// =========================================================
// SCENE
// =========================================================

public Scene getAdminDashboardScene(
        Runnable callback
) {

    Sidebar.SceneHolder holder =
            new Sidebar.SceneHolder();

    holder.setNavigator(
            this::navigate
    );

    BorderPane root =
            new BorderPane();

    root.setStyle(
            "-fx-background-color:"
                    + Sidebar.BG
                    + ";"
    );

    root.setLeft(
            new Sidebar()
                    .createSidebar(
                            holder,
                            "Admin",
                            "Dashboard"
                    )
    );

    root.setTop(
            new TopBar()
                    .createTopBar(
                            holder,
                            "Dashboard",
                            "Welcome, " + adminName
                    )
    );

    ScrollPane scroll =
            new ScrollPane(
                    createDashboardContent()
            );

    scroll.setFitToWidth(true);

    scroll.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
    );

    scroll.setVbarPolicy(
            ScrollPane.ScrollBarPolicy.AS_NEEDED
    );

    scroll.setPannable(true);

    scroll.setStyle(
            "-fx-background-color:transparent;"
                    + "-fx-background:transparent;"
                    + "-fx-border-color:transparent;"
    );

    root.setCenter(scroll);

    scene =
            new Scene(
                    root,
                    HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
            );

    return scene;
}

// =========================================================
// BUTTON HELPERS
// =========================================================

public static Button primaryButton(
        String text
) {

    Button button = new Button(text);

    button.setPrefHeight(40);

    button.setStyle(
            "-fx-background-color:" + ORANGE + ";"
                    + "-fx-text-fill:white;"
                    + "-fx-font-size:11px;"
                    + "-fx-font-weight:bold;"
                    + "-fx-background-radius:10;"
                    + "-fx-padding:8 16;"
                    + "-fx-cursor:hand;"
    );

    return button;
}

public static Button outlineButton(
        String text
) {

    Button button = new Button(text);

    button.setPrefHeight(40);

    button.setStyle(
            "-fx-background-color:transparent;"
                    + "-fx-text-fill:" + WHITE + ";"
                    + "-fx-font-size:11px;"
                    + "-fx-font-weight:bold;"
                    + "-fx-border-color:" + BORDER + ";"
                    + "-fx-border-radius:10;"
                    + "-fx-background-radius:10;"
                    + "-fx-padding:8 16;"
                    + "-fx-cursor:hand;"
    );

    return button;
}

// =========================================================
// DASHBOARD CONTENT
// =========================================================

private VBox createDashboardContent() {

    /*
     * आता Firebase login architecture वापरत आहोत.
     *
     * जुना DemoAuthStore पूर्णपणे remove केला आहे.
     *
     * त्यामुळे खाली dashboard open करण्यासाठी
     * placeholder counts ठेवले आहेत.
     *
     * पुढच्या step मध्ये FirebaseUserDao मधून
     * real counts आणता येतील.
     */

    List<AdminUser> liveUsers = new AdminUserDao().findAllUsers();
    int totalUsers = liveUsers.size();
    int verifiedUsers = 0;
    int pendingUsers = 0;
    int organizerCount = 0;
    int partnerCount = 0;
    int brandCount = 0;
    int travelerCount = 0;

    for (AdminUser user : liveUsers) {
        if (user.isVerifiedByAdmin()) verifiedUsers++;
        if (user.getStatus() == AccountStatus.PENDING) pendingUsers++;
        if (user.getRole() == UserRole.ORGANIZER) organizerCount++;
        if (user.getRole() == UserRole.PARTNER) partnerCount++;
        if (user.getRole() == UserRole.BRAND) brandCount++;
        if (user.getRole() == UserRole.TRAVELER) travelerCount++;
    }

    VBox content =
            new VBox(20);

    content.setPadding(
            new Insets(
                    24,
                    28,
                    40,
                    28
            )
    );

    content.setFillWidth(true);

    content.setStyle(
            "-fx-background-color:"
                    + Sidebar.BG
                    + ";"
    );

    // =====================================================
    // WELCOME
    // =====================================================

    VBox welcomeBox =
            new VBox(5);

    welcomeBox.getChildren().addAll(

            label(
                    "Welcome back, " + adminName,
                    26,
                    Sidebar.WHITE,
                    true
            ),

            label(
                    "Manage users, verification requests, platform activity and YatraSetu operations.",
                    12,
                    Sidebar.MUTED,
                    false
            )
    );

    // =====================================================
    // ADMIN PROFILE SUMMARY
    // =====================================================

    VBox identityCard =
            card();

    HBox identity =
            new HBox(15);

    identity.setAlignment(
            Pos.CENTER_LEFT
    );

    Label avatar =
            new Label(
                    getInitials(
                            adminName
                    )
            );

    avatar.setPrefSize(
            58,
            58
    );

    avatar.setAlignment(
            Pos.CENTER
    );

    avatar.setStyle(
            "-fx-background-color:"
                    + Sidebar.ORANGE
                    + ";"
                    + "-fx-text-fill:white;"
                    + "-fx-font-size:19px;"
                    + "-fx-font-weight:bold;"
                    + "-fx-background-radius:30;"
    );

    VBox adminInfo =
            new VBox(5);

    String email =
            currentUser != null
                    && currentUser.getEmail() != null
                    ? currentUser.getEmail()
                    : "";

    adminInfo.getChildren().addAll(

            label(
                    adminName,
                    18,
                    Sidebar.WHITE,
                    true
            ),

            label(
                    "Platform Administrator",
                    11,
                    Sidebar.GREEN,
                    true
            ),

            label(
                    email,
                    11,
                    Sidebar.MUTED,
                    false
            )
    );

    Region spacer =
            new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );

    Button profileButton =
            actionButton(
                    "Profile"
            );

    profileButton.setOnAction(
            e -> navigate("Profile")
    );

    identity.getChildren().addAll(
            avatar,
            adminInfo,
            spacer,
            profileButton
    );

    identityCard.getChildren().add(
            identity
    );

    // =====================================================
    // PLATFORM OVERVIEW
    // =====================================================

    Label statsTitle =
            label(
                    "PLATFORM OVERVIEW",
                    12,
                    Sidebar.MUTED,
                    true
            );

    GridPane stats =
            new GridPane();

    stats.setHgap(14);
    stats.setVgap(14);

    VBox totalUsersCard =
            statCard(
                    "Total Users",
                    String.valueOf(totalUsers),
                    "All registered accounts"
            );

    VBox verifiedUsersCard =
            statCard(
                    "Verified Users",
                    String.valueOf(verifiedUsers),
                    "Approved and active"
            );

    VBox pendingCard =
            statCard(
                    "Pending Verification",
                    String.valueOf(pendingUsers),
                    pendingUsers == 0
                            ? "No pending requests"
                            : "Requires your action"
            );

    VBox businessUsersCard =
            statCard(
                    "Business Accounts",
                    String.valueOf(
                            organizerCount
                                    + partnerCount
                                    + brandCount
                    ),
                    "Organizer, Partner & Brand"
            );

    stats.add(
            totalUsersCard,
            0,
            0
    );

    stats.add(
            verifiedUsersCard,
            1,
            0
    );

    stats.add(
            pendingCard,
            2,
            0
    );

    stats.add(
            businessUsersCard,
            3,
            0
    );

    for (int i = 0; i < 4; i++) {

        GridPane.setHgrow(
                stats.getChildren().get(i),
                Priority.ALWAYS
        );
    }

    // =====================================================
    // VERIFICATION STATUS
    // =====================================================

    VBox verificationCard =
            card();

    HBox verificationHeader =
            new HBox();

    verificationHeader.setAlignment(
            Pos.CENTER_LEFT
    );

    VBox verificationText =
            new VBox(5);

    verificationText.getChildren().addAll(

            label(
                    "ACCOUNT VERIFICATION",
                    12,
                    Sidebar.MUTED,
                    true
            ),

            label(
                    pendingUsers == 0
                            ? "All current verification requests have been processed."
                            : pendingUsers
                            + " account verification request"
                            + (pendingUsers == 1
                            ? " is waiting for review."
                            : "s are waiting for review."),
                    13,
                    Sidebar.TEXT,
                    false
            )
    );

    Region verificationSpacer =
            new Region();

    HBox.setHgrow(
            verificationSpacer,
            Priority.ALWAYS
    );

    Button manageVerification =
            actionButton(
                    pendingUsers == 0
                            ? "View Users"
                            : "Review Requests"
            );

    manageVerification.setOnAction(
            e -> navigate("Users")
    );

    verificationHeader.getChildren().addAll(
            verificationText,
            verificationSpacer,
            manageVerification
    );

    verificationCard.getChildren().add(
            verificationHeader
    );

    // =====================================================
    // USER BREAKDOWN
    // =====================================================

    VBox userBreakdownCard =
            card();

    userBreakdownCard.getChildren().add(
            label(
                    "ACCOUNT BREAKDOWN",
                    12,
                    Sidebar.MUTED,
                    true
            )
    );

    GridPane breakdown =
            new GridPane();

    breakdown.setHgap(12);
    breakdown.setVgap(12);

    breakdown.add(
            smallInfoCard(
                    "Organizers",
                    String.valueOf(organizerCount)
            ),
            0,
            0
    );

    breakdown.add(
            smallInfoCard(
                    "Partners",
                    String.valueOf(partnerCount)
            ),
            1,
            0
    );

    breakdown.add(
            smallInfoCard(
                    "Brands",
                    String.valueOf(brandCount)
            ),
            2,
            0
    );

    for (int i = 0; i < 3; i++) {

        GridPane.setHgrow(
                breakdown.getChildren().get(i),
                Priority.ALWAYS
        );
    }

    userBreakdownCard.getChildren().add(
            breakdown
    );

    // =====================================================
    // PLATFORM MANAGEMENT
    // =====================================================

    VBox managementCard =
            card();

    HBox managementHeader =
            new HBox();

    managementHeader.setAlignment(
            Pos.CENTER_LEFT
    );

    VBox managementText =
            new VBox(5);

    managementText.getChildren().addAll(

            label(
                    "PLATFORM MANAGEMENT",
                    12,
                    Sidebar.MUTED,
                    true
            ),

            label(
                    "Access payments, communities, disputes, support requests and platform analytics.",
                    13,
                    Sidebar.TEXT,
                    false
            )
    );

    Region managementSpacer =
            new Region();

    HBox.setHgrow(
            managementSpacer,
            Priority.ALWAYS
    );

    Button analyticsButton =
            actionButton(
                    "Analytics"
            );

    analyticsButton.setOnAction(
            e -> navigate("Analytics")
    );

    managementHeader.getChildren().addAll(
            managementText,
            managementSpacer,
            analyticsButton
    );

    managementCard.getChildren().add(
            managementHeader
    );

    // =====================================================
    // QUICK ACTIONS
    // =====================================================

    Label quickTitle =
            label(
                    "QUICK ACTIONS",
                    12,
                    Sidebar.MUTED,
                    true
            );

    HBox quickActions =
            new HBox(10);

    Button usersButton =
            actionButton(
                    "Users"
            );

    usersButton.setOnAction(
            e -> navigate("Users")
    );

    Button paymentsButton =
            actionButton(
                    "Payments"
            );

    paymentsButton.setOnAction(
            e -> navigate("Payments")
    );

    Button communitiesButton =
            actionButton(
                    "Travel Chat Controls"
            );

    communitiesButton.setOnAction(
            e -> navigate("Travel Chat Controls")
    );

    Button supportButton =
            actionButton(
                    "Support/Tickets"
            );

    supportButton.setOnAction(
            e -> navigate("Support/Tickets")
    );

    quickActions.getChildren().addAll(
            usersButton,
            paymentsButton,
            communitiesButton,
            supportButton
    );

    content.getChildren().addAll(
            welcomeBox,
            identityCard,
            statsTitle,
            stats,
            verificationCard,
            userBreakdownCard,
            managementCard,
            quickTitle,
            quickActions
    );

    return content;
}

// =========================================================
// STAT CARD
// =========================================================

private VBox statCard(String title, String value, String note) {
    VBox box = card();
    box.setMinHeight(150);
    HBox row = new HBox(14);
    row.setAlignment(Pos.CENTER_LEFT);

    Label icon = new Label(iconFor(title));
    icon.setPrefSize(58, 58);
    icon.setAlignment(Pos.CENTER);
    icon.setStyle("-fx-background-color:" + colorFor(title) + ";-fx-background-radius:18;-fx-text-fill:white;-fx-font-size:28px;-fx-font-weight:bold;");

    VBox text = new VBox(4);
    text.getChildren().addAll(label(title, 12, Sidebar.MUTED, true), label(value, 30, Sidebar.WHITE, true), label(note, 11, Sidebar.TEXT, false));
    row.getChildren().addAll(icon, text);
    box.getChildren().add(row);
    return box;
}

private String iconFor(String title) {
    if (title.contains("Total")) return "👥";
    if (title.contains("Verified")) return "✓";
    if (title.contains("Pending")) return "⏳";
    if (title.contains("Business")) return "🏢";
    if (title.contains("Organizer")) return "🎯";
    if (title.contains("Partner")) return "🤝";
    if (title.contains("Brand")) return "🛍";
    return "🧳";
}

private String colorFor(String title) {
    if (title.contains("Verified")) return "#16803C";
    if (title.contains("Pending")) return "#B86B00";
    if (title.contains("Business")) return "#2563EB";
    if (title.contains("Organizer")) return "#7C3AED";
    if (title.contains("Partner")) return "#0891B2";
    if (title.contains("Brand")) return "#DB2777";
    if (title.contains("Traveler")) return "#0D9488";
    return "#16A34A";
}

// =========================================================
// SMALL INFO CARD
// =========================================================

private VBox smallInfoCard(
        String title,
        String value
) {

    VBox box =
            new VBox(5);

    box.setPadding(
            new Insets(14)
    );

    box.setMaxWidth(
            Double.MAX_VALUE
    );

    box.setStyle(
            "-fx-background-color:"
                    + Sidebar.BG
                    + ";"
                    + "-fx-background-radius:12;"
                    + "-fx-border-color:"
                    + Sidebar.BORDER
                    + ";"
                    + "-fx-border-radius:12;"
    );

    box.getChildren().addAll(

            label(
                    title,
                    11,
                    Sidebar.MUTED,
                    true
            ),

            label(
                    value,
                    22,
                    Sidebar.WHITE,
                    true
            )
    );

    return box;
}

// =========================================================
// CARD
// =========================================================

private VBox card() {

    VBox box =
            new VBox(10);

    box.setPadding(
            new Insets(18)
    );

    box.setMaxWidth(
            Double.MAX_VALUE
    );

    box.setStyle(
            "-fx-background-color:"
                    + Sidebar.CARD
                    + ";"
                    + "-fx-background-radius:16;"
                    + "-fx-border-color:"
                    + Sidebar.BORDER
                    + ";"
                    + "-fx-border-radius:16;"
    );

    return box;
}

// =========================================================
// ACTION BUTTON
// =========================================================

private Button actionButton(
        String text
) {

    Button button =
            new Button(text);

    button.setPrefHeight(42);

    button.setStyle(
            "-fx-background-color:"
                    + Sidebar.ORANGE
                    + ";"
                    + "-fx-text-fill:white;"
                    + "-fx-font-weight:bold;"
                    + "-fx-background-radius:10;"
                    + "-fx-padding:8 16;"
                    + "-fx-cursor:hand;"
    );

    return button;
}

// =========================================================
// LABEL
// =========================================================

Label label(
        String text,
        double size,
        String color,
        boolean bold
) {

    Label label =
            new Label(
                    text == null
                            ? ""
                            : text
            );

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
                    + ";"
    );

    return label;
}

// =========================================================
// INITIALS
// =========================================================

private String getInitials(
        String name
) {

    if (name == null
            || name.trim().isEmpty()) {

        return "AD";
    }

    String[] parts =
            name.trim().split(
                    "\\s+"
            );

    if (parts.length == 1) {

        return parts[0]
                .substring(
                        0,
                        Math.min(
                                2,
                                parts[0].length()
                        )
                )
                .toUpperCase();
    }

    return (
            parts[0].charAt(0)
                    + ""
                    + parts[1].charAt(0)
    ).toUpperCase();
}

// =========================================================
// NAVIGATION
// =========================================================

private void navigate(
        String key
) {

    if (HomeStage.homeStage == null) {
        return;
    }

    switch (key) {

 case "Dashboard":

    HomeStage.homeStage.setScene(
            getAdminDashboardScene(null)
    );

    break;


case "Users":
case "User Management":

    AdminUserManagementView userManagementView =
            new AdminUserManagementView();

    HomeStage.homeStage.setScene(
            userManagementView.getAdminUserManagementViewScene(
                    () -> HomeStage.homeStage.setScene(
                            getAdminDashboardScene(null)
                    )
            )
    );

    break;


case "Payments":

    HomeStage.homeStage.setScene(
            new AdminPaymentManagementView()
                    .getAdminPaymentManagementViewScene(
                            () -> HomeStage.homeStage.setScene(
                                    getAdminDashboardScene(null)
                            )
                    )
    );

    break;


case "Subscriptions":

    HomeStage.homeStage.setScene(
            new AdminSubscriptionManagementView()
                    .getAdminSubscriptionManagementViewScene(
                            () -> HomeStage.homeStage.setScene(
                                    getAdminDashboardScene(null)
                            )
                    )
    );

    break;


case "Travel Chat Controls":
case "Travel Chat Controlls":

    HomeStage.homeStage.setScene(
            new AdminTravelerChatManagementView()
                    .getAdminTravelerChatControlScene(
                            () -> HomeStage.homeStage.setScene(
                                    getAdminDashboardScene(null)
                            )
                    )
    );

    break;


case "Support/Tickets":
case "Support/Ticekts":

    HomeStage.homeStage.setScene(
            new AdminSupportManagementView()
                    .getAdminSupportManagementViewScene(
                            () -> HomeStage.homeStage.setScene(
                                    getAdminDashboardScene(null)
                            )
                    )
    );

    break;


case "Analytics":

    HomeStage.homeStage.setScene(
            new AdminAnalyticsView()
                    .getAdminAnalyticsViewScene(
                            () -> HomeStage.homeStage.setScene(
                                    getAdminDashboardScene(null)
                            )
                    )
    );

    break;


case "About Us":
case "AboutUs":

    HomeStage.homeStage.setScene(
            new AboutUsView()
                    .getAboutUsViewScene(
                            () -> HomeStage.homeStage.setScene(
                                    getAdminDashboardScene(null)
                            )
                    )
    );

    break;


case "Notification":

    HomeStage.homeStage.setScene(
            new AdminNotificationView()
                    .getAdminNotificationViewScene(
                            () -> HomeStage.homeStage.setScene(
                                    getAdminDashboardScene(null)
                            )
                    )
    );

    break;


case "Profile":

    HomeStage.homeStage.setScene(
            new AdminProfileView()
                    .getAdminProfileViewScene(
                            () -> HomeStage.homeStage.setScene(
                                    getAdminDashboardScene(null)
                            )
                    )
    );

    break;


case "Logout":

    Login.logout();

    break;

        default:
            break;
    }
}

// =========================================================
// BACK
// =========================================================

public void back(
        Runnable callback
) {

    if (callback != null) {
        callback.run();
    }
}


}
