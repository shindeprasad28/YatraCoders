package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;

import com.yatracoders.dao.AdminUserDao;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.AdminUser;
import com.yatracoders.model.UserRole;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * YatraSetu Admin - User Management
 *
 * Uses:
 * AdminUserDao
 * AdminUser
 * UserRole
 * AccountStatus
 *
 * Data Source:
 * Firebase Firestore
 *
 * Collections:
 * travelers
 * organizers
 * partners
 * brands
 * admins
 */
public class AdminUserManagementView {

    private Scene scene;

    private final AdminUserDao adminUserDao =
            new AdminUserDao();

    private final List<AdminUser> allUsers =
            new ArrayList<>();

    private VBox usersContainer;

    private TextField searchField;

    private String selectedRole = "All";

    private Label allButton;
    private Label travelerButton;
    private Label organizerButton;
    private Label partnerButton;
    private Label brandButton;

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getAdminUserManagementViewScene(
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
                                "User Management"
                        )
        );

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "User Management",
                                "Manage registered users and account verification"
                        )
        );

        ScrollPane scroll =
                new ScrollPane(
                        createContent()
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
    // CONTENT
    // =========================================================

    private VBox createContent() {

        refreshUsers();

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
        // PAGE HEADER
        // =====================================================

        VBox header =
                new VBox(5);

        header.getChildren().addAll(

                label(
                        "User Management",
                        26,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "View user profiles, monitor account status and approve pending registrations.",
                        12,
                        Sidebar.MUTED,
                        false
                )
        );

        // =====================================================
        // OVERVIEW STATS
        // =====================================================

        GridPane stats =
                new GridPane();

        stats.setHgap(14);
        stats.setVgap(14);

        stats.add(
                statCard(
                        "Total Users",
                        String.valueOf(
                                getTotalNonAdminUsers()
                        ),
                        "Registered platform users"
                ),
                0,
                0
        );

        stats.add(
                statCard(
                        "Verified",
                        String.valueOf(
                                getVerifiedUsers()
                        ),
                        "Accounts ready to access"
                ),
                1,
                0
        );

        stats.add(
                statCard(
                        "Pending Approval",
                        String.valueOf(
                                getPendingUsers()
                        ),
                        "Requires admin action"
                ),
                2,
                0
        );

        stats.add(
                statCard(
                        "Administrators",
                        String.valueOf(
                                getAdminCount()
                        ),
                        "Private platform accounts"
                ),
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
        // SEARCH + FILTER
        // =====================================================

        VBox controlsCard =
                card();

        Label controlsTitle =
                label(
                        "FIND USERS",
                        11,
                        Sidebar.MUTED,
                        true
                );

        searchField =
                new TextField();

        searchField.setPromptText(
                "Search by name or email..."
        );

        searchField.setPrefHeight(44);

        searchField.setStyle(
                inputStyle()
        );

        searchField.textProperty()
                .addListener(
                        (obs, oldValue, newValue) ->
                                renderUsers()
                );

        FlowPane filters =
                new FlowPane();

        filters.setHgap(8);
        filters.setVgap(8);

        allButton =
                filterButton("All");

        travelerButton =
                filterButton("Traveler");

        organizerButton =
                filterButton("Organizer");

        partnerButton =
                filterButton("Partner");

        brandButton =
                filterButton("Brand");

        allButton.setOnMouseClicked(
                e -> selectRole("All")
        );

        travelerButton.setOnMouseClicked(
                e -> selectRole("Traveler")
        );

        organizerButton.setOnMouseClicked(
                e -> selectRole("Organizer")
        );

        partnerButton.setOnMouseClicked(
                e -> selectRole("Partner")
        );

        brandButton.setOnMouseClicked(
                e -> selectRole("Brand")
        );

        filters.getChildren().addAll(
                allButton,
                travelerButton,
                organizerButton,
                partnerButton,
                brandButton
        );

        controlsCard.getChildren().addAll(
                controlsTitle,
                searchField,
                filters
        );

        updateFilterStyles();

        // =====================================================
        // USERS SECTION
        // =====================================================

        Label usersTitle =
                label(
                        "REGISTERED USERS",
                        12,
                        Sidebar.MUTED,
                        true
                );

        usersContainer =
                new VBox(10);

        renderUsers();

        content.getChildren().addAll(
                header,
                stats,
                controlsCard,
                usersTitle,
                usersContainer
        );

        return content;
    }

    // =========================================================
    // LOAD USERS FROM FIREBASE
    // =========================================================

    private void refreshUsers() {

        allUsers.clear();

        try {

            List<AdminUser> users =
                    adminUserDao.findAllUsers();

            if (users != null) {
                allUsers.addAll(users);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================================================
    // RENDER USERS
    // =========================================================

    private void renderUsers() {

        if (usersContainer == null) {
            return;
        }

        usersContainer
                .getChildren()
                .clear();

        String query =
                searchField == null
                        ? ""
                        : safe(
                                searchField.getText(),
                                ""
                        ).toLowerCase();

        boolean found =
                false;

        for (AdminUser user : allUsers) {

            if (!matchesRole(user)) {
                continue;
            }

            if (!matchesSearch(
                    user,
                    query
            )) {
                continue;
            }

            usersContainer
                    .getChildren()
                    .add(
                            createUserRow(user)
                    );

            found = true;
        }

        if (!found) {

            VBox empty =
                    card();

            empty.setAlignment(
                    Pos.CENTER
            );

            empty.setMinHeight(130);

            empty.getChildren().addAll(

                    label(
                            "No users found",
                            16,
                            Sidebar.WHITE,
                            true
                    ),

                    label(
                            "Try changing your search or selected role.",
                            11,
                            Sidebar.MUTED,
                            false
                    )
            );

            usersContainer
                    .getChildren()
                    .add(empty);
        }
    }

    // =========================================================
    // USER ROW
    // =========================================================

    private VBox createUserRow(
            AdminUser user
    ) {

        VBox row =
                card();

        row.setSpacing(12);

        HBox main =
                new HBox(15);

        main.setAlignment(
                Pos.CENTER_LEFT
        );

        Label avatar =
                new Label(
                        getInitials(
                                user.getDisplayName()
                        )
                );

        avatar.setPrefSize(
                52,
                52
        );

        avatar.setMinSize(
                52,
                52
        );

        avatar.setMaxSize(
                52,
                52
        );

        avatar.setAlignment(
                Pos.CENTER
        );

        avatar.setStyle(
                "-fx-background-color:"
                        + Sidebar.ORANGE
                        + ";"
                        + "-fx-text-fill:white;"
                        + "-fx-font-size:16px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:26;"
        );

        VBox info =
                new VBox(4);

        info.getChildren().addAll(

                label(
                        safe(
                                user.getDisplayName(),
                                "User"
                        ),
                        15,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        safe(
                                user.getEmail(),
                                ""
                        ),
                        11,
                        Sidebar.MUTED,
                        false
                ),

                roleStatusRow(user)
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        VBox actions =
                new VBox(7);

        actions.setAlignment(
                Pos.CENTER_RIGHT
        );

        Button detailsButton =
                actionButton(
                        "View Details"
                );

        detailsButton.setOnAction(
                e -> openUserDetails(user)
        );

        actions.getChildren().add(
                detailsButton
        );

        if (canApprove(user)) {

            Button approveButton =
                    secondaryButton(
                            "Approve"
                    );

            approveButton.setOnAction(
                    e -> approveUser(user)
            );

            actions.getChildren().add(
                    approveButton
            );
        }

        main.getChildren().addAll(
                avatar,
                info,
                spacer,
                actions
        );

        row.getChildren().add(
                main
        );

        return row;
    }

    // =========================================================
    // APPROVE USER
    // =========================================================

    private boolean canApprove(
            AdminUser user
    ) {

        if (user == null) {
            return false;
        }

        if (user.getRole() == UserRole.ADMIN) {
            return false;
        }

        if (user.getStatus() == AccountStatus.ACTIVE) {
            return false;
        }

        return user.getStatus() == AccountStatus.PENDING;
    }

    private void approveUser(
            AdminUser user
    ) {

        if (user == null) {
            return;
        }

        boolean approved =
                adminUserDao.approveUser(user);

        if (approved) {

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Account Approved",
                    safe(
                            user.getDisplayName(),
                            "User"
                    ) + "'s account has been approved successfully."
            );

            refreshUsers();

            rebuildCurrentScene();

        } else {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Approval Failed",
                    "Unable to approve this account. Please check the Firebase connection and try again."
            );
        }
    }

    // =========================================================
    // ROLE + STATUS
    // =========================================================

    private HBox roleStatusRow(
            AdminUser user
    ) {

        HBox box =
                new HBox(8);

        box.setAlignment(
                Pos.CENTER_LEFT
        );

        Label role =
                pill(
                        formatRole(
                                user.getRole()
                        ),
                        Sidebar.GREEN
                );

        boolean verified =
                user.isVerified();

        String statusText =
                verified
                        ? "Verified"
                        : formatStatus(
                                user.getStatus()
                        );

        String statusColor =
                verified
                        ? Sidebar.GREEN
                        : Sidebar.ORANGE;

        Label status =
                pill(
                        statusText,
                        statusColor
                );

        box.getChildren().addAll(
                role,
                status
        );

        return box;
    }

    // =========================================================
    // USER DETAILS
    // =========================================================

    private void openUserDetails(
            AdminUser user
    ) {

        if (HomeStage.homeStage == null) {
            return;
        }

        HomeStage.homeStage.setScene(
                getUserDetailsScene(user)
        );
    }

    private Scene getUserDetailsScene(
            AdminUser user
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
                                "User Management"
                        )
        );

        root.setTop(
                new TopBar()
                        .createTopBar(
                                holder,
                                "User Details",
                                "Complete account information"
                        )
        );

        ScrollPane scroll =
                new ScrollPane(
                        createUserDetailsContent(user)
                );

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setStyle(
                "-fx-background-color:transparent;"
                        + "-fx-background:transparent;"
                        + "-fx-border-color:transparent;"
        );

        root.setCenter(scroll);

        return new Scene(
                root,
                HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight()
        );
    }

    // =========================================================
    // USER DETAILS CONTENT
    // =========================================================

    private VBox createUserDetailsContent(
            AdminUser user
    ) {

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

        content.setStyle(
                "-fx-background-color:"
                        + Sidebar.BG
                        + ";"
        );

        // =====================================================
        // BACK
        // =====================================================

        HBox top =
                new HBox();

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Button backButton =
                secondaryButton(
                        "← Back to Users"
                );

        backButton.setOnAction(
                e -> rebuildCurrentScene()
        );

        top.getChildren().add(
                backButton
        );

        // =====================================================
        // PROFILE SUMMARY
        // =====================================================

        VBox profileCard =
                card();

        HBox profileHeader =
                new HBox(18);

        profileHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        Label avatar =
                new Label(
                        getInitials(
                                user.getDisplayName()
                        )
                );

        avatar.setPrefSize(
                72,
                72
        );

        avatar.setMinSize(
                72,
                72
        );

        avatar.setMaxSize(
                72,
                72
        );

        avatar.setAlignment(
                Pos.CENTER
        );

        avatar.setStyle(
                "-fx-background-color:"
                        + Sidebar.ORANGE
                        + ";"
                        + "-fx-text-fill:white;"
                        + "-fx-font-size:22px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:36;"
        );

        VBox userInfo =
                new VBox(5);

        userInfo.getChildren().addAll(

                label(
                        safe(
                                user.getDisplayName(),
                                "User"
                        ),
                        22,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        safe(
                                user.getEmail(),
                                "-"
                        ),
                        12,
                        Sidebar.MUTED,
                        false
                ),

                roleStatusRow(user)
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        boolean verified =
                user.isVerified();

        Label accountState =
                label(
                        verified
                                ? "ACCOUNT ACTIVE"
                                : formatStatus(
                                        user.getStatus()
                                ),
                        10,
                        verified
                                ? Sidebar.GREEN
                                : Sidebar.ORANGE,
                        true
                );

        profileHeader.getChildren().addAll(
                avatar,
                userInfo,
                spacer,
                accountState
        );

        profileCard.getChildren().add(
                profileHeader
        );

        // =====================================================
        // ACCOUNT INFORMATION
        // =====================================================

        Label accountTitle =
                label(
                        "ACCOUNT INFORMATION",
                        12,
                        Sidebar.MUTED,
                        true
                );

        GridPane accountGrid =
                new GridPane();

        accountGrid.setHgap(14);
        accountGrid.setVgap(14);

        addInfoCard(
                accountGrid,
                0,
                0,
                "DISPLAY NAME",
                user.getDisplayName()
        );

        addInfoCard(
                accountGrid,
                1,
                0,
                "EMAIL ADDRESS",
                user.getEmail()
        );

        addInfoCard(
                accountGrid,
                0,
                1,
                "ACCOUNT ROLE",
                formatRole(
                        user.getRole()
                )
        );

        addInfoCard(
                accountGrid,
                1,
                1,
                "ACCOUNT STATUS",
                formatStatus(
                        user.getStatus()
                )
        );

        // =====================================================
        // PROFILE INFORMATION
        // =====================================================

        Label profileTitle =
                label(
                        "SIGNUP & PROFILE INFORMATION",
                        12,
                        Sidebar.MUTED,
                        true
                );

        VBox profileInfoCard =
                card();

        Map<String, String> profile =
                user.getProfile();

        if (profile == null
                || profile.isEmpty()) {

            profileInfoCard
                    .getChildren()
                    .add(
                            label(
                                    "No additional signup or profile information is available.",
                                    12,
                                    Sidebar.MUTED,
                                    false
                            )
                    );

        } else {

            GridPane profileGrid =
                    new GridPane();

            profileGrid.setHgap(14);
            profileGrid.setVgap(14);

            int column = 0;
            int row = 0;

            for (Map.Entry<String, String> entry
                    : profile.entrySet()) {

                String key =
                        entry.getKey();

                if (shouldHideProfileField(key)) {
                    continue;
                }

                addInfoCard(
                        profileGrid,
                        column,
                        row,
                        formatKey(key),
                        entry.getValue()
                );

                column++;

                if (column >= 2) {

                    column = 0;
                    row++;
                }
            }

            if (profileGrid.getChildren().isEmpty()) {

                profileInfoCard
                        .getChildren()
                        .add(
                                label(
                                        "No additional profile information is available.",
                                        12,
                                        Sidebar.MUTED,
                                        false
                                )
                        );

            } else {

                profileInfoCard
                        .getChildren()
                        .add(profileGrid);
            }
        }

        // =====================================================
        // ROLE RELATED DATA
        // =====================================================

        Label activityTitle =
                label(
                        "ROLE ACTIVITY & RELATED DATA",
                        12,
                        Sidebar.MUTED,
                        true
                );

        VBox futureCard =
                card();

        futureCard.getChildren().addAll(

                label(
                        getRoleSectionTitle(
                                user.getRole()
                        ),
                        16,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        getRoleSectionDescription(
                                user.getRole()
                        ),
                        12,
                        Sidebar.TEXT,
                        false
                )
        );

        FlowPane sections =
                new FlowPane();

        sections.setHgap(12);
        sections.setVgap(12);

        for (String section
                : getRoleSections(
                        user.getRole()
                )) {

            sections.getChildren().add(
                    futureSectionCard(section)
            );
        }

        futureCard.getChildren().add(
                sections
        );

        // =====================================================
        // APPROVE ACTION
        // =====================================================

        if (canApprove(user)) {

            Button approve =
                    actionButton(
                            "Approve Account"
                    );

            approve.setOnAction(
                    e -> approveUser(user)
            );

            futureCard.getChildren().add(
                    approve
            );
        }

        content.getChildren().addAll(
                top,
                profileCard,
                accountTitle,
                accountGrid,
                profileTitle,
                profileInfoCard,
                activityTitle,
                futureCard
        );

        return content;
    }

    // =========================================================
    // PROFILE FIELD FILTER
    // =========================================================

    private boolean shouldHideProfileField(
            String key
    ) {

        if (key == null) {
            return true;
        }

        return key.equalsIgnoreCase("password")
                || key.equalsIgnoreCase("confirmPassword")
                || key.equalsIgnoreCase("uid")
                || key.equalsIgnoreCase("role")
                || key.equalsIgnoreCase("status")
                || key.equalsIgnoreCase("verifiedByAdmin")
                || key.equalsIgnoreCase("createdAt")
                || key.equalsIgnoreCase("updatedAt");
    }

    // =========================================================
    // ROLE SECTIONS
    // =========================================================

    private String[] getRoleSections(
            UserRole role
    ) {

        if (role == null) {
            return new String[0];
        }

        switch (role) {

            case TRAVELER:
                return new String[]{
                        "Booked Trips",
                        "Custom Trips",
                        "Communities",
                        "Reviews"
                };

            case ORGANIZER:
                return new String[]{
                        "Created Trips",
                        "Trip Bookings",
                        "Custom Requests",
                        "Communities"
                };

            case PARTNER:
                return new String[]{
                        "Services",
                        "Service Requests",
                        "Orders",
                        "Business Activity"
                };

            case BRAND:
                return new String[]{
                        "Products",
                        "Campaigns",
                        "Collaborations",
                        "Orders"
                };

            case ADMIN:
                return new String[]{
                        "Admin Activity",
                        "Verification Actions",
                        "Support Actions",
                        "Platform Management"
                };

            default:
                return new String[0];
        }
    }

    private String getRoleSectionTitle(
            UserRole role
    ) {

        if (role == null) {
            return "Account Activity";
        }

        switch (role) {

            case TRAVELER:
                return "Traveler Activity";

            case ORGANIZER:
                return "Organizer Business Activity";

            case PARTNER:
                return "Partner Business Activity";

            case BRAND:
                return "Brand Activity";

            case ADMIN:
                return "Administrator Activity";

            default:
                return "Account Activity";
        }
    }

    private String getRoleSectionDescription(
            UserRole role
    ) {

        if (role == null) {
            return "Related account activity will appear here.";
        }

        switch (role) {

            case TRAVELER:
                return "Trips, bookings, communities and other traveler activity will appear here.";

            case ORGANIZER:
                return "Created trips, bookings, custom requests and organizer activity will appear here.";

            case PARTNER:
                return "Services, requests, orders and related partner activity will appear here.";

            case BRAND:
                return "Products, campaigns, collaborations and brand activity will appear here.";

            case ADMIN:
                return "Administrative activity and platform actions can be connected here.";

            default:
                return "Related account activity will appear here.";
        }
    }

    private VBox futureSectionCard(
            String title
    ) {

        VBox box =
                new VBox(6);

        box.setPrefWidth(190);
        box.setMinHeight(90);

        box.setPadding(
                new Insets(14)
        );

        box.setStyle(
                "-fx-background-color:#071B14;"
                        + "-fx-background-radius:12;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:12;"
        );

        box.getChildren().addAll(

                label(
                        title,
                        12,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        "No data connected yet",
                        10,
                        Sidebar.MUTED,
                        false
                )
        );

        return box;
    }

    // =========================================================
    // INFO CARD
    // =========================================================

    private void addInfoCard(
            GridPane grid,
            int column,
            int row,
            String title,
            String value
    ) {

        VBox box =
                new VBox(6);

        box.setPadding(
                new Insets(14)
        );

        box.setMinHeight(82);

        box.setMaxWidth(
                Double.MAX_VALUE
        );

        box.setStyle(
                "-fx-background-color:"
                        + Sidebar.CARD
                        + ";"
                        + "-fx-background-radius:14;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:14;"
        );

        box.getChildren().addAll(

                label(
                        title,
                        9,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        safe(
                                value,
                                "-"
                        ),
                        12,
                        Sidebar.WHITE,
                        false
                )
        );

        grid.add(
                box,
                column,
                row
        );

        GridPane.setHgrow(
                box,
                Priority.ALWAYS
        );
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    private VBox statCard(
            String title,
            String value,
            String note
    ) {

        VBox box =
                card();

        box.setMinHeight(115);

        box.getChildren().addAll(

                label(
                        title,
                        11,
                        Sidebar.MUTED,
                        true
                ),

                label(
                        value,
                        25,
                        Sidebar.WHITE,
                        true
                ),

                label(
                        note,
                        10,
                        Sidebar.TEXT,
                        false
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
    // BUTTONS
    // =========================================================

    private Button actionButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(40);

        button.setStyle(
                "-fx-background-color:"
                        + Sidebar.ORANGE
                        + ";"
                        + "-fx-text-fill:white;"
                        + "-fx-font-size:11px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:10;"
                        + "-fx-padding:7 15;"
                        + "-fx-cursor:hand;"
        );

        return button;
    }

    private Button secondaryButton(
            String text
    ) {

        Button button =
                new Button(text);

        button.setPrefHeight(40);

        button.setStyle(
                "-fx-background-color:#102E23;"
                        + "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-font-size:11px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:10;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:10;"
                        + "-fx-padding:7 15;"
                        + "-fx-cursor:hand;"
        );

        return button;
    }

    private Label filterButton(
            String text
    ) {

        Label button =
                new Label(text);

        button.setPadding(
                new Insets(
                        8,
                        14,
                        8,
                        14
                )
        );

        button.setStyle(
                "-fx-background-color:#102E23;"
                        + "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-font-size:11px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:10;"
                        + "-fx-border-color:"
                        + Sidebar.BORDER
                        + ";"
                        + "-fx-border-radius:10;"
                        + "-fx-cursor:hand;"
        );

        return button;
    }

    // =========================================================
    // FILTER
    // =========================================================

    private void selectRole(
            String role
    ) {

        selectedRole =
                role == null
                        ? "All"
                        : role;

        updateFilterStyles();

        renderUsers();
    }

    private void updateFilterStyles() {

        updateFilterStyle(
                allButton,
                "All"
        );

        updateFilterStyle(
                travelerButton,
                "Traveler"
        );

        updateFilterStyle(
                organizerButton,
                "Organizer"
        );

        updateFilterStyle(
                partnerButton,
                "Partner"
        );

        updateFilterStyle(
                brandButton,
                "Brand"
        );
    }

    private void updateFilterStyle(
            Label button,
            String role
    ) {

        if (button == null) {
            return;
        }

        boolean selected =
                role.equals(selectedRole);

        button.setStyle(
                "-fx-background-color:"
                        + (
                        selected
                                ? Sidebar.ORANGE
                                : "#102E23"
                )
                        + ";"
                        + "-fx-text-fill:"
                        + Sidebar.WHITE
                        + ";"
                        + "-fx-font-size:11px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-radius:10;"
                        + "-fx-border-color:"
                        + (
                        selected
                                ? Sidebar.ORANGE
                                : Sidebar.BORDER
                )
                        + ";"
                        + "-fx-border-radius:10;"
                        + "-fx-cursor:hand;"
        );
    }

    private boolean matchesRole(
            AdminUser user
    ) {

        if (user == null) {
            return false;
        }

        if ("All".equals(selectedRole)) {
            return true;
        }

        return formatRole(
                user.getRole()
        ).equalsIgnoreCase(
                selectedRole
        );
    }

    private boolean matchesSearch(
            AdminUser user,
            String query
    ) {

        if (user == null) {
            return false;
        }

        if (query == null
                || query.isEmpty()) {

            return true;
        }

        String name =
                safe(
                        user.getDisplayName(),
                        ""
                ).toLowerCase();

        String email =
                safe(
                        user.getEmail(),
                        ""
                ).toLowerCase();

        return name.contains(query)
                || email.contains(query);
    }

    // =========================================================
    // COUNTS
    // =========================================================

    private int getTotalNonAdminUsers() {

        int count = 0;

        for (AdminUser user : allUsers) {

            if (user != null
                    && user.getRole() != UserRole.ADMIN) {

                count++;
            }
        }

        return count;
    }

    private int getVerifiedUsers() {

        int count = 0;

        for (AdminUser user : allUsers) {

            if (user != null
                    && user.getRole() != UserRole.ADMIN
                    && user.getStatus() == AccountStatus.ACTIVE) {

                count++;
            }
        }

        return count;
    }

    private int getPendingUsers() {

        int count = 0;

        for (AdminUser user : allUsers) {

            if (user != null
                    && user.getRole() != UserRole.ADMIN
                    && user.getStatus() == AccountStatus.PENDING) {

                count++;
            }
        }

        return count;
    }

    private int getAdminCount() {

        int count = 0;

        for (AdminUser user : allUsers) {

            if (user != null
                    && user.getRole() == UserRole.ADMIN) {

                count++;
            }
        }

        return count;
    }

    // =========================================================
    // PILL
    // =========================================================

    private Label pill(
            String text,
            String color
    ) {

        Label label =
                new Label(
                        text
                );

        label.setPadding(
                new Insets(
                        4,
                        9,
                        4,
                        9
                )
        );

        label.setStyle(
                "-fx-text-fill:"
                        + color
                        + ";"
                        + "-fx-font-size:9px;"
                        + "-fx-font-weight:bold;"
                        + "-fx-background-color:#071B14;"
                        + "-fx-background-radius:12;"
                        + "-fx-border-color:"
                        + color
                        + ";"
                        + "-fx-border-radius:12;"
        );

        return label;
    }

    // =========================================================
    // INPUT
    // =========================================================

    private String inputStyle() {

        return "-fx-background-color:#071B14;"
                + "-fx-text-fill:"
                + Sidebar.WHITE
                + ";"
                + "-fx-prompt-text-fill:"
                + Sidebar.MUTED
                + ";"
                + "-fx-font-size:12px;"
                + "-fx-background-radius:10;"
                + "-fx-border-color:"
                + Sidebar.BORDER
                + ";"
                + "-fx-border-radius:10;"
                + "-fx-padding:0 14;";
    }

    // =========================================================
    // LABEL
    // =========================================================

    private Label label(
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

        label.setWrapText(
                true
        );

        label.setStyle(
                "-fx-text-fill:"
                        + color
                        + ";"
                        + "-fx-font-size:"
                        + size
                        + "px;"
                        + "-fx-font-weight:"
                        + (
                        bold
                                ? "bold"
                                : "normal"
                )
                        + ";"
        );

        return label;
    }

    // =========================================================
    // ALERT
    // =========================================================

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message
    ) {

        Alert alert =
                new Alert(type);

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }

    // =========================================================
    // HELPERS
    // =========================================================

    private String formatRole(
            UserRole role
    ) {

        if (role == null) {
            return "User";
        }

        switch (role) {

            case TRAVELER:
                return "Traveler";

            case ORGANIZER:
                return "Organizer";

            case PARTNER:
                return "Partner";

            case BRAND:
                return "Brand";

            case ADMIN:
                return "Admin";

            default:
                return "User";
        }
    }

    private String formatStatus(
            AccountStatus status
    ) {

        if (status == null) {
            return "Unknown";
        }

        switch (status) {

            case ACTIVE:
                return "Verified";

            case PENDING:
                return "Pending";

            case REJECTED:
                return "Rejected";

            case SUSPENDED:
                return "Suspended";

            default:
                return "Unknown";
        }
    }

    private String formatKey(
            String key
    ) {

        if (key == null
                || key.trim().isEmpty()) {

            return "INFORMATION";
        }

        StringBuilder result =
                new StringBuilder();

        for (
                int i = 0;
                i < key.length();
                i++
        ) {

            char c =
                    key.charAt(i);

            if (i > 0
                    && Character.isUpperCase(c)) {

                result.append(" ");
            }

            if (i == 0) {

                result.append(
                        Character.toUpperCase(c)
                );

            } else {

                result.append(c);
            }
        }

        return result
                .toString()
                .toUpperCase();
    }

    private String safe(
            String value,
            String fallback
    ) {

        return value == null
                || value.trim().isEmpty()
                ? fallback
                : value.trim();
    }

    private String getInitials(
            String name
    ) {

        if (name == null
                || name.trim().isEmpty()) {

            return "US";
        }

        String[] parts =
                name.trim()
                        .split(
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
    // REFRESH CURRENT SCENE
    // =========================================================

    private void rebuildCurrentScene() {

        if (HomeStage.homeStage == null) {
            return;
        }

        HomeStage.homeStage.setScene(
                getAdminUserManagementViewScene(
                        null
                )
        );
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(
            String key
    ) {

        if (HomeStage.homeStage == null
                || key == null) {

            return;
        }

        switch (key) {

            case "Dashboard":

                HomeStage.homeStage.setScene(
                        new AdminDashboard()
                                .getAdminDashboardScene(
                                        () -> rebuildCurrentScene()
                                )
                );

                break;

            case "Users":

                rebuildCurrentScene();

                break;

            case "Payments":

                HomeStage.homeStage.setScene(
                        new AdminPaymentManagementView()
                                .getAdminPaymentManagementViewScene(
                                        () -> rebuildCurrentScene()
                                )
                );

                break;

            case "Travel Chat Controlls":

                HomeStage.homeStage.setScene(
                        new AdminTravelerChatManagementView()
                                .getAdminTravelerChatControlScene(
                                        () -> rebuildCurrentScene()
                                )
                );

                break;

            case "Support/Ticekts":

                HomeStage.homeStage.setScene(
                        new AdminSupportManagementView()
                                .getAdminSupportManagementViewScene(
                                        () -> rebuildCurrentScene()
                                )
                );

                break;

            case "Analytics":

                HomeStage.homeStage.setScene(
                        new AdminAnalyticsView()
                                .getAdminAnalyticsViewScene(
                                        () -> rebuildCurrentScene()
                                )
                );

                break;

            case "About Us":

                HomeStage.homeStage.setScene(
                        new AboutUsView()
                                .getAboutUsViewScene(
                                        () -> rebuildCurrentScene()
                                )
                );

                break;

            case "Profile":

                HomeStage.homeStage.setScene(
                        new AdminProfileView()
                                .getAdminProfileViewScene(
                                        () -> rebuildCurrentScene()
                                )
                );

                break;

            case "Notification":

                HomeStage.homeStage.setScene(
                        new AdminNotificationView()
                                .getAdminNotificationViewScene(
                                        () -> rebuildCurrentScene()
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
