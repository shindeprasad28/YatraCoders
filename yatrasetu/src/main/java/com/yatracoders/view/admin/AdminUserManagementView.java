package com.yatracoders.view.admin;

import com.yatracoders.config.DemoAuthStore;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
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
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**

* YatraSetu Admin - User Management
*
* Current:
* * Shows all registered users from DemoAuthStore
* * Search users
* * Filter by role
* * Shows pending / verified status
* * Approve pending Organizer / Partner / Brand accounts
* * Opens complete basic profile details on user selection
*
* Future-ready:
* * User detail section has extension points for:
* Traveler  -> Trips, Bookings, Communities
* Organizer -> Created Trips, Bookings, Custom Requests
* Partner   -> Services, Orders
* Brand     -> Products, Campaigns, Collaborations
*
* No fake activity data is added here.
  */
  public class AdminUserManagementView {

  private Scene scene;

  private final List<DemoAuthStore.User> allUsers =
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
                   1400,
                   850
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
                           DemoAuthStore
                                   .getPendingUsers()
                                   .size()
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
  // LOAD USERS
  // =========================================================

  private void refreshUsers() {

  
   allUsers.clear();

   /*
    * DemoAuthStore currently exposes individual users
    * through known registrations/authentication.
    *
    * For production/Firebase later, replace this source
    * with the repository/service call without changing UI.
    */

   allUsers.clear();
allUsers.addAll(DemoAuthStore.getAllUsers());

   /*
    * IMPORTANT:
    * Newly registered users can be added here automatically
    * later when DemoAuthStore exposes getAllUsers().
    *
    * Recommended future DemoAuthStore method:
    *
    * public static synchronized List<User> getAllUsers()
    *
    * Then replace the above seed loading with:
    *
    * allUsers.addAll(DemoAuthStore.getAllUsers());
    */
  

  }

  private void addUserIfPresent(
  String email
  ) {

  
   DemoAuthStore.User user =
           DemoAuthStore.findByEmail(
                   email
           );

   if (user != null) {
       allUsers.add(user);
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
                   : searchField
                   .getText()
                   .trim()
                   .toLowerCase();

   boolean found =
           false;

   for (
           DemoAuthStore.User user
           : allUsers
   ) {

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
                       createUserRow(
                               user
                       )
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
  DemoAuthStore.User user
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
           e -> openUserDetails(
                   user
           )
   );

   actions.getChildren().add(
           detailsButton
   );

   if (
           user.getRole()
                   != DemoAuthStore.Role.ADMIN
                   && !user.isVerified()
   ) {

       Button approveButton =
               secondaryButton(
                       "Approve"
               );

       approveButton.setOnAction(
               e -> {

                   DemoAuthStore.verifyUser(
                           user.getEmail()
                   );

                   refreshUsers();

                   if (
                           Login.homeStage
                                   != null
                   ) {

                       Login.homeStage.setScene(
                               getAdminUserManagementViewScene(
                                       () -> Login.homeStage.setScene(
                                               scene
                                       )
                               )
                       );
                   }
               }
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
  // ROLE + STATUS
  // =========================================================

  private HBox roleStatusRow(
  DemoAuthStore.User user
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

   String statusText =
           user.isVerified()
                   ? "Verified"
                   : "Pending";

   String statusColor =
           user.isVerified()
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
  DemoAuthStore.User user
  ) {

  
   if (
           Login.homeStage
                   == null
   ) {
       return;
   }

   Login.homeStage.setScene(
           getUserDetailsScene(
                   user
           )
   );
  

  }

  private Scene getUserDetailsScene(
  DemoAuthStore.User user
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
                   createUserDetailsContent(
                           user
                   )
           );

   scroll.setFitToWidth(true);

   scroll.setHbarPolicy(
           ScrollPane.ScrollBarPolicy.NEVER
   );

   scroll.setStyle(
           "-fx-background-color:transparent;"
                   + "-fx-background:transparent;"
                   + "-fx-border-color:transparent;"
   );

   root.setCenter(scroll);

   return new Scene(
           root,
           1400,
           850
   );
  

  }

  // =========================================================
  // USER DETAILS CONTENT
  // =========================================================

  private VBox createUserDetailsContent(
  DemoAuthStore.User user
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
   // BACK + HEADER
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
           e -> Login.homeStage.setScene(
                   getAdminUserManagementViewScene(
                           null
                   )
           )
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
                   user.getEmail(),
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

   Label accountState =
           label(
                   user.isVerified()
                           ? "ACCOUNT ACTIVE"
                           : "AWAITING APPROVAL",
                   10,
                   user.isVerified()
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
   // BASIC ACCOUNT INFORMATION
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
           user.isVerified()
                   ? "Verified / Active"
                   : "Pending Admin Approval"
   );

   // =====================================================
   // PROFILE INFORMATION
   // =====================================================

   Label profileTitle =
           label(
                   "PROFILE INFORMATION",
                   12,
                   Sidebar.MUTED,
                   true
           );

   VBox profileInfoCard =
           card();

   Map<String, String> profile =
           user.getProfile();

   if (
           profile == null
                   || profile.isEmpty()
   ) {

       profileInfoCard
               .getChildren()
               .add(
                       label(
                               "No additional profile information is available yet.",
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

       int column =
               0;

       int row =
               0;

       for (
               Map.Entry<String, String> entry
               : profile.entrySet()
       ) {

           if (
                   "password".equalsIgnoreCase(
                           entry.getKey()
                   )
                           || "confirmPassword".equalsIgnoreCase(
                           entry.getKey()
                   )
           ) {
               continue;
           }

           addInfoCard(
                   profileGrid,
                   column,
                   row,
                   formatKey(
                           entry.getKey()
                   ),
                   entry.getValue()
           );

           column++;

           if (column >= 2) {

               column = 0;
               row++;
           }
       }

       profileInfoCard
               .getChildren()
               .add(profileGrid);
   }

   // =====================================================
   // FUTURE ROLE DATA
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
                   getFutureSectionTitle(
                           user.getRole()
                   ),
                   16,
                   Sidebar.WHITE,
                   true
           ),

           label(
                   getFutureSectionDescription(
                           user.getRole()
                   ),
                   12,
                   Sidebar.TEXT,
                   false
           ),

           label(
                   "This section is ready to connect with the corresponding module data when those repositories / stores are added.",
                   11,
                   Sidebar.MUTED,
                   false
           )
   );

   // =====================================================
   // FUTURE SECTION CARDS
   // =====================================================

   FlowPane futureSections =
           new FlowPane();

   futureSections.setHgap(12);
   futureSections.setVgap(12);

   for (
           String section
           : getFutureSections(
                   user.getRole()
           )
   ) {

       futureSections
               .getChildren()
               .add(
                       futureSectionCard(
                               section
                       )
               );
   }

   futureCard.getChildren().add(
           futureSections
   );

   // =====================================================
   // ADMIN ACTION
   // =====================================================

   if (
           user.getRole()
                   != DemoAuthStore.Role.ADMIN
                   && !user.isVerified()
   ) {

       Button approve =
               actionButton(
                       "Approve Account"
               );

       approve.setOnAction(
               e -> {

                   DemoAuthStore.verifyUser(
                           user.getEmail()
                   );

                   Login.homeStage.setScene(
                           getAdminUserManagementViewScene(
                                   null
                           )
                   );
               }
       );

       futureCard
               .getChildren()
               .add(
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
  // FUTURE ROLE SECTIONS
  // =========================================================

  private String[] getFutureSections(
  DemoAuthStore.Role role
  ) {

  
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

  private String getFutureSectionTitle(
  DemoAuthStore.Role role
  ) {

  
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

  private String getFutureSectionDescription(
  DemoAuthStore.Role role
  ) {

  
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
           role.equals(
                   selectedRole
           );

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
  DemoAuthStore.User user
  ) {

  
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
  DemoAuthStore.User user,
  String query
  ) {

 
   if (
           query == null
                   || query.isEmpty()
   ) {
       return true;
   }

   String name =
           safe(
                   user.getDisplayName(),
                   ""
           )
                   .toLowerCase();

   String email =
           safe(
                   user.getEmail(),
                   ""
           )
                   .toLowerCase();

   return name.contains(query)
           || email.contains(query);
  

  }

  // =========================================================
  // COUNTS
  // =========================================================

  private int getTotalNonAdminUsers() {

   int count =
           0;

   for (
           DemoAuthStore.User user
           : allUsers
   ) {

       if (
               user.getRole()
                       != DemoAuthStore.Role.ADMIN
       ) {
           count++;
       }
   }

   return count;
  

  }

  private int getVerifiedUsers() {

 
   int count =
           0;

   for (
           DemoAuthStore.User user
           : allUsers
   ) {

       if (
               user.getRole()
                       != DemoAuthStore.Role.ADMIN
                       && user.isVerified()
       ) {
           count++;
       }
   }

   return count;
  

  }

  private int getAdminCount() {

 
   int count =
           0;

   for (
           DemoAuthStore.User user
           : allUsers
   ) {

       if (
               user.getRole()
                       == DemoAuthStore.Role.ADMIN
       ) {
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
  // HELPERS
  // =========================================================

  private String formatRole(
  DemoAuthStore.Role role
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

  private String formatKey(
  String key
  ) {

  
   if (
           key == null
                   || key.trim().isEmpty()
   ) {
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

       if (
               i > 0
                       && Character.isUpperCase(c)
       ) {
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

  
   if (
           name == null
                   || name.trim().isEmpty()
   ) {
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
  // NAVIGATION
  // =========================================================

  private void navigate(
  String key
  ) {

  
   if (
           Login.homeStage == null
   ) {
       return;
   }

   switch (key) {

       case "Dashboard":

           Login.homeStage.setScene(
                   new AdminDashboard()
                           .getAdminDashboardScene(
                                   () -> Login.homeStage.setScene(scene)
                           )
           );

           break;

       case "Users":

           Login.homeStage.setScene(
                   getAdminUserManagementViewScene(
                           null
                   )
           );

           break;

       case "Payments":

           Login.homeStage.setScene(
                   new AdminPaymentManagementView()
                           .getAdminPaymentManagementViewScene(
                                   () -> Login.homeStage.setScene(scene)
                           )
           );

           break;

        case "Travel Chat Controlls" :
                Login.homeStage.setScene(
                        new AdminTravelerChatManagementView()
                                .getAdminTravelerChatControlScene(
                                        () -> Login.homeStage.setScene(
                                                scene
                                        )
                                )
                );

            case "Support/Ticekts":

                Login.homeStage.setScene(
                        new AdminSupportManagementView()
                                .getAdminSupportManagementViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

 case "Analytics":
                        Login.homeStage.setScene(
                                new AdminAnalyticsView()
                                .getAdminAnalyticsViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(scene)
                                )
                        );
                        break;       

 

            case "Profile":

                Login.homeStage.setScene(
                        new AdminProfileView()
                                .getAdminProfileViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
                                                        )
                                )
                );

                break;

            case "Notification":

                Login.homeStage.setScene(
                        new AdminNotificationView()
                                .getAdminNotificationViewScene(
                                        () ->
                                                Login.homeStage
                                                        .setScene(
                                                                scene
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
