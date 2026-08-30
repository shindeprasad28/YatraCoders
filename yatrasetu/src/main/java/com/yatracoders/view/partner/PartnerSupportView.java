package com.yatracoders.view.partner;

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
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;

/**

* ============================================================
* YATRASETU - PARTNER SUPPORT VIEW
* ============================================================
*
* Partner-facing support for:
*
* 1. Partner Services
* 2. Service Management
* 3. Service Visibility / Discovery
* 4. Organizer Connections
* 5. Brand Connections
* 6. Chat & Communication
* 7. Service Requests
* 8. Orders / Bookings
* 9. Payments / Earnings
* 10. Subscription
* 11. Notifications
* 12. Partner Profile
* 13. Partner Verification
* 14. Safety / Emergency Assistance
* 15. General Partner Support
*
* JavaFX + Inline Styling Only
* ============================================================
  */
  public class PartnerSupportView {

  private Scene scene;

  private VBox ticketContainer;

  private Label selectedCategoryLabel;

  private TextArea issueDescription;

  private File attachedFile;

  // =========================================================
  // COLORS
  // =========================================================

  private static final String BG = Sidebar.BG;
  private static final String CARD = Sidebar.CARD;
  private static final String BORDER = Sidebar.BORDER;
  private static final String WHITE = Sidebar.WHITE;
  private static final String TEXT = Sidebar.TEXT;
  private static final String MUTED = Sidebar.MUTED;

  private static final String GREEN = "#39E86A";
  private static final String ORANGE = "#FF841D";
  private static final String RED = "#FF4D4D";
  private static final String YELLOW = "#FFD166";

  // =========================================================
  // MAIN SCENE
  // =========================================================

  public Scene getSupportViewScene(
  Runnable callback
  ) {


   Sidebar.SceneHolder holder =
           new Sidebar.SceneHolder();

   holder.setNavigator(
           key -> navigate(
                   key,
                   callback
           )
   );

   BorderPane root =
           new BorderPane();

   root.setStyle(
           "-fx-background-color:" +
                   BG +
                   ";"
   );

   // =====================================================
   // SIDEBAR
   // =====================================================

   Sidebar sidebar =
           new Sidebar();

   root.setLeft(
           sidebar.createSidebar(
                   holder,
                   "Partner",
                   "Support"
           )
   );

   // =====================================================
   // TOP BAR
   // =====================================================

   TopBar topBar =
           new TopBar();

   root.setTop(
           topBar.createTopBar(
                   holder,
                   "Support",
                   "Get help with your YatraSetu partner services"
           )
   );

   // =====================================================
   // MAIN CONTENT
   // =====================================================

   VBox content =
           new VBox(18);

   content.setPadding(
           new Insets(28)
   );

   content.setStyle(
           "-fx-background-color:" +
                   BG +
                   ";"
   );

   // =====================================================
   // HERO
   // =====================================================

   VBox hero =
           createCard();

   Label heroTitle =
           label(
                   "How can we help you, Partner?",
                   24,
                   WHITE,
                   true
           );

   Label heroText =
           label(
                   "Get help with your services, organizer and brand connections, chats, requests, orders, payments, earnings, subscription, verification and your partner account.",
                   13,
                   TEXT,
                   false
           );

   HBox heroActions =
           new HBox(10);

   Button urgent =
           primaryButton(
                   "Emergency / Safety Help"
           );

   urgent.setStyle(
           "-fx-background-color:" +
                   RED +
                   ";" +
                   "-fx-text-fill:white;" +
                   "-fx-font-weight:bold;" +
                   "-fx-background-radius:10;" +
                   "-fx-padding:10 15;" +
                   "-fx-cursor:hand;"
   );

   urgent.setOnAction(
           e -> showEmergencyHelp()
   );

   Button contact =
           outlineButton(
                   "Contact Support"
           );

   contact.setOnAction(
           e -> showContactSupport()
   );

   heroActions.getChildren().addAll(
           urgent,
           contact
   );

   hero.getChildren().addAll(
           heroTitle,
           heroText,
           heroActions
   );

   // =====================================================
   // SUPPORT SERVICES TITLE
   // =====================================================

   Label serviceTitle =
           label(
                   "Partner Support Services",
                   18,
                   WHITE,
                   true
           );

   // =====================================================
   // SUPPORT SERVICES GRID
   // =====================================================

   GridPane services =
           new GridPane();

   services.setHgap(14);
   services.setVgap(14);

   // -----------------------------------------------------
   // ROW 1
   // -----------------------------------------------------

   addService(
           services,
           0,
           0,
           "Service Management",
           "Help with adding, editing, updating, activating, pausing or removing your partner services.",
           "SERVICE_MANAGEMENT"
   );

   addService(
           services,
           1,
           0,
           "Service Visibility",
           "Issues with your services appearing in Explore Services & Brands or being discovered by organizers.",
           "SERVICE_VISIBILITY"
   );

   addService(
           services,
           2,
           0,
           "Organizer Connections",
           "Help with connecting, communicating or receiving service requests from organizers.",
           "ORGANIZER_CONNECTION"
   );

   // -----------------------------------------------------
   // ROW 2
   // -----------------------------------------------------

   addService(
           services,
           0,
           1,
           "Brand Connections",
           "Help with connecting and communicating with brands or managing brand-related opportunities.",
           "BRAND_CONNECTION"
   );

   addService(
           services,
           1,
           1,
           "Chat & Communication",
           "Problems with conversations, messages, organizer chats, brand chats or communication requests.",
           "COMMUNICATION"
   );

   addService(
           services,
           2,
           1,
           "Service Requests",
           "Help with incoming service inquiries, requests, quotations, confirmations and request status.",
           "SERVICE_REQUEST"
   );

   // -----------------------------------------------------
   // ROW 3
   // -----------------------------------------------------

   addService(
           services,
           0,
           2,
           "Orders & Bookings",
           "Issues related to partner service orders, bookings, confirmations, customer details or order status.",
           "ORDERS"
   );

   addService(
           services,
           1,
           2,
           "Payments & Earnings",
           "Payment failures, partner earnings, settlements, transactions and payout-related issues.",
           "PAYMENT"
   );

   addService(
           services,
           2,
           2,
           "Subscription",
           "Help with your partner subscription plan, billing, renewal, upgrade or subscription status.",
           "SUBSCRIPTION"
   );

   // -----------------------------------------------------
   // ROW 4
   // -----------------------------------------------------

   addService(
           services,
           0,
           3,
           "Notifications",
           "Missing or delayed notifications related to services, chats, requests, orders, payments or subscriptions.",
           "NOTIFICATION"
   );

   addService(
           services,
           1,
           3,
           "Partner Profile",
           "Help with partner profile details, business information, contact information and account settings.",
           "PROFILE"
   );

   addService(
           services,
           2,
           3,
           "Partner Verification",
           "Issues related to verification documents, approval status, business verification or account verification.",
           "VERIFICATION"
   );

   // -----------------------------------------------------
   // ROW 5
   // -----------------------------------------------------

   addService(
           services,
           0,
           4,
           "Safety & Emergency",
           "Support for urgent safety concerns connected to your service, customer, organizer or business activity.",
           "SAFETY"
   );

   addService(
           services,
           1,
           4,
           "Explore Services & Brands",
           "Problems browsing services, finding partners, viewing brands or accessing connection opportunities.",
           "EXPLORE"
   );

   addService(
           services,
           2,
           4,
           "Other Partner Issue",
           "Any other problem related to your YatraSetu partner account or partner services.",
           "GENERAL"
   );

   // =====================================================
   // CREATE SUPPORT REQUEST
   // =====================================================

   VBox requestCard =
           createCard();

   Label requestTitle =
           label(
                   "Create Support Request",
                   18,
                   WHITE,
                   true
           );

   Label categoryText =
           label(
                   "Selected service",
                   11,
                   MUTED,
                   true
           );

   selectedCategoryLabel =
           label(
                   "General Partner Support",
                   13,
                   GREEN,
                   true
           );

   HBox selectedBox =
           new HBox(
                   10,
                   categoryText,
                   selectedCategoryLabel
           );

   selectedBox.setAlignment(
           Pos.CENTER_LEFT
   );

   issueDescription =
           new TextArea();

   issueDescription.setPromptText(
           "Describe your partner issue in detail..."
   );

   issueDescription.setPrefRowCount(
           4
   );

   issueDescription.setWrapText(
           true
   );

   styleTextArea(
           issueDescription
   );

   HBox requestActions =
           new HBox(10);

   Button attach =
           outlineButton(
                   "Attach Details"
           );

   attach.setOnAction(
           e -> showAttachmentInfo()
   );

   Button submit =
           primaryButton(
                   "Submit Support Request"
           );

   submit.setOnAction(
           e -> submitSupportRequest()
   );

   requestActions.getChildren().addAll(
           attach,
           submit
   );

   requestCard.getChildren().addAll(
           requestTitle,
           selectedBox,
           issueDescription,
           requestActions
   );

   // =====================================================
   // MY SUPPORT REQUESTS
   // =====================================================

   VBox requestsCard =
           createCard();

   Label requestsTitle =
           label(
                   "My Support Requests",
                   18,
                   WHITE,
                   true
           );

   ticketContainer =
           new VBox(8);

   createSampleRequests();

   requestsCard.getChildren().addAll(
           requestsTitle,
           ticketContainer
   );

   // =====================================================
   // ADD ALL CONTENT
   // =====================================================

   content.getChildren().addAll(
           hero,
           serviceTitle,
           services,
           requestCard,
           requestsCard
   );

   // =====================================================
   // SCROLL PANE
   // =====================================================

   ScrollPane scroll =
           new ScrollPane(
                   content
           );

   scroll.setFitToWidth(
           true
   );

   scroll.setHbarPolicy(
           ScrollPane.ScrollBarPolicy.NEVER
   );

   scroll.setStyle(
           "-fx-background-color:transparent;" +
                   "-fx-background:transparent;" +
                   "-fx-border-color:transparent;"
   );

   root.setCenter(
           scroll
   );

   scene =
           new Scene(
                   root,
                   1400,
                   850
           );

   return scene;
  

  }

  // =========================================================
  // SERVICE CARD
  // =========================================================

  private void addService(
  GridPane grid,
  int column,
  int row,
  String title,
  String description,
  String category
  ) {

   VBox card =
           new VBox(8);

   card.setPrefWidth(
           350
   );

   card.setPadding(
           new Insets(18)
   );

   card.setStyle(
           "-fx-background-color:" +
                   CARD +
                   ";" +
                   "-fx-background-radius:14;" +
                   "-fx-border-color:" +
                   BORDER +
                   ";" +
                   "-fx-border-radius:14;" +
                   "-fx-cursor:hand;"
   );

   Label titleLabel =
           label(
                   title,
                   14,
                   WHITE,
                   true
           );

   Label descriptionLabel =
           label(
                   description,
                   11,
                   MUTED,
                   false
           );

   descriptionLabel.setWrapText(
           true
   );

   Button help =
           new Button(
                   "Get Help →"
           );

   help.setStyle(
           "-fx-background-color:transparent;" +
                   "-fx-text-fill:" +
                   ORANGE +
                   ";" +
                   "-fx-font-size:11px;" +
                   "-fx-font-weight:bold;" +
                   "-fx-padding:5 0;" +
                   "-fx-cursor:hand;"
   );

   help.setOnAction(
           e -> selectService(
                   title,
                   category
           )
   );

   card.getChildren().addAll(
           titleLabel,
           descriptionLabel,
           help
   );

   grid.add(
           card,
           column,
           row
   );


  }

  // =========================================================
  // SELECT SERVICE
  // =========================================================

  private void selectService(
  String title,
  String category
  ) {

   selectedCategoryLabel.setText(
           title
   );

   issueDescription.setText(
           getCategoryTemplate(
                   category
           )
   );

   issueDescription.requestFocus();

   issueDescription.positionCaret(
           issueDescription
                   .getText()
                   .length()
   );
 

  }

  // =========================================================
  // CATEGORY TEMPLATE
  // =========================================================

  private String getCategoryTemplate(
  String category
  ) {


   switch (category) {

       case "SERVICE_MANAGEMENT":

           return
                   "Service Name:\n" +
                           "Service ID if available:\n" +
                           "Service Type:\n\n" +
                           "Describe the service management issue:";

       case "SERVICE_VISIBILITY":

           return
                   "Service Name:\n" +
                           "Service ID if available:\n" +
                           "Where should the service appear?\n\n" +
                           "Describe the service visibility or discovery issue:";

       case "ORGANIZER_CONNECTION":

           return
                   "Organizer Name:\n" +
                           "Related Service:\n" +
                           "Connection / Request ID if available:\n\n" +
                           "Describe the organizer connection issue:";

       case "BRAND_CONNECTION":

           return
                   "Brand Name:\n" +
                           "Related Service / Opportunity:\n" +
                           "Connection ID if available:\n\n" +
                           "Describe the brand connection issue:";

       case "COMMUNICATION":

           return
                   "Organizer / Brand Name:\n" +
                           "Related Service:\n" +
                           "Conversation ID if available:\n\n" +
                           "Describe the chat or communication issue:";

       case "SERVICE_REQUEST":

           return
                   "Service Request ID:\n" +
                           "Service Name:\n" +
                           "Organizer / Customer Name:\n\n" +
                           "Describe the service request issue:";

       case "ORDERS":

           return
                   "Order / Booking ID:\n" +
                           "Service Name:\n" +
                           "Organizer / Customer Name:\n\n" +
                           "Describe the order or booking issue:";

       case "PAYMENT":

           return
                   "Service / Order ID:\n" +
                           "Transaction ID:\n" +
                           "Expected Amount:\n" +
                           "Payout / Settlement Period:\n\n" +
                           "Describe the payment or earnings issue:";

       case "SUBSCRIPTION":

           return
                   "Current Partner Plan:\n" +
                           "Billing / Transaction ID if available:\n\n" +
                           "Describe the subscription or billing issue:";

       case "NOTIFICATION":

           return
                   "Notification Type:\n" +
                           "Related Service / Order / Request:\n\n" +
                           "Describe the missing or incorrect notification:";

       case "PROFILE":

           return
                   "Partner Profile Section:\n" +
                           "Business / Service Name:\n\n" +
                           "Describe the profile or account issue:";

       case "VERIFICATION":

           return
                   "Partner / Business ID if available:\n" +
                           "Verification Document Type:\n\n" +
                           "Describe the verification issue:";

       case "SAFETY":

           return
                   "Related Service:\n" +
                           "Current Location:\n" +
                           "Organizer / Customer Details:\n\n" +
                           "Describe the safety concern:";

       case "EXPLORE":

           return
                   "Search / Service / Brand Name:\n" +
                           "Problem Area:\n\n" +
                           "Describe the Explore Services & Brands issue:";

       default:

           return
                   "Partner Account / Service ID if available:\n\n" +
                           "Describe your YatraSetu partner issue:";
   }
  

  }

  // =========================================================
  // SUBMIT SUPPORT REQUEST
  // =========================================================

  private void submitSupportRequest() {

  
   String description =
           issueDescription
                   .getText()
                   .trim();

   if (description.isEmpty()) {

       showAlert(
               "Support Request",
               "Please describe your issue before submitting."
       );

       return;
   }

   String ticketId =
           "YS-PARTNER-" +
                   System.currentTimeMillis();

   String attachmentInfo =
           attachedFile == null
                   ? "No attachment"
                   : "Attachment: " +
                   attachedFile.getName();

   HBox ticket =
           createTicket(
                   ticketId,
                   selectedCategoryLabel.getText(),
                   "Submitted • Awaiting Support"
           );

   ticketContainer
           .getChildren()
           .add(
                   0,
                   ticket
           );

   issueDescription.clear();

   attachedFile = null;

   selectedCategoryLabel.setText(
           "General Partner Support"
   );

   showAlert(
           "Support Request Submitted",
           "Your partner support request " +
                   ticketId +
                   " has been created.\n\n" +
                   attachmentInfo +
                   "\n\n" +
                   "YatraSetu partner support will review your request."
   );
 

  }

  // =========================================================
  // SAMPLE REQUESTS
  // =========================================================

  private void createSampleRequests() {


   ticketContainer
           .getChildren()
           .addAll(

                   createTicket(
                           "YS-PARTNER-10241",
                           "Service Management",
                           "Resolved"
                   ),

                   createTicket(
                           "YS-PARTNER-10256",
                           "Payments & Earnings",
                           "In Review"
                   ),

                   createTicket(
                           "YS-PARTNER-10271",
                           "Organizer Connections",
                           "Awaiting Partner"
                   )
           );
  

  }

  // =========================================================
  // TICKET
  // =========================================================

  private HBox createTicket(
  String id,
  String category,
  String status
  ) {

 
   HBox row =
           new HBox(12);

   row.setAlignment(
           Pos.CENTER_LEFT
   );

   row.setPadding(
           new Insets(12)
   );

   row.setStyle(
           "-fx-background-color:" +
                   BG +
                   ";" +
                   "-fx-background-radius:10;" +
                   "-fx-border-color:" +
                   BORDER +
                   ";" +
                   "-fx-border-radius:10;"
   );

   VBox details =
           new VBox(3);

   Label idLabel =
           label(
                   id,
                   12,
                   WHITE,
                   true
           );

   Label categoryLabel =
           label(
                   category,
                   11,
                   MUTED,
                   false
           );

   details.getChildren().addAll(
           idLabel,
           categoryLabel
   );

   Region spacer =
           new Region();

   HBox.setHgrow(
           spacer,
           Priority.ALWAYS
   );

   Label statusLabel =
           label(
                   status,
                   10,
                   getStatusColor(status),
                   true
           );

   Button view =
           new Button(
                   "View"
           );

   styleSmallOutline(
           view
   );

   view.setOnAction(
           e -> showTicket(
                   id,
                   category,
                   status
           )
   );

   row.getChildren().addAll(
           details,
           spacer,
           statusLabel,
           view
   );

   return row;
  

  }

  // =========================================================
  // STATUS COLOR
  // =========================================================

  private String getStatusColor(
  String status
  ) {

  
   if ("Resolved".equals(status)) {
       return GREEN;
   }

   if ("In Review".equals(status)) {
       return ORANGE;
   }

   if ("Awaiting Partner".equals(status)) {
       return YELLOW;
   }

   if ("Submitted • Awaiting Support".equals(status)) {
       return ORANGE;
   }

   return MUTED;
  

  }

  // =========================================================
  // VIEW TICKET
  // =========================================================

  private void showTicket(
  String id,
  String category,
  String status
  ) {

  
   Alert alert =
           new Alert(
                   Alert.AlertType.INFORMATION
           );

   alert.setTitle(
           "Partner Support Request"
   );

   alert.setHeaderText(
           id
   );

   alert.setContentText(
           "Service: " +
                   category +
                   "\n\n" +
                   "Status: " +
                   status +
                   "\n\n" +
                   "YatraSetu partner support will keep this request updated."
   );

   alert.showAndWait();
  

  }

  // =========================================================
  // EMERGENCY HELP
  // =========================================================

  private void showEmergencyHelp() {

  
   Alert alert =
           new Alert(
                   Alert.AlertType.WARNING
           );

   alert.setTitle(
           "YatraSetu Partner Safety Support"
   );

   alert.setHeaderText(
           "Partner Safety Assistance"
   );

   alert.setContentText(
           "If you or someone involved with your service is currently in immediate danger, contact local emergency services first.\n\n" +

                   "For YatraSetu partner-side safety assistance, provide:\n\n" +

                   "• Related service\n" +
                   "• Current location\n" +
                   "• Organizer / customer details\n" +
                   "• Partner details\n" +
                   "• Nature of the incident\n\n" +

                   "YatraSetu support can assist with the platform and partner-service side of the issue."
   );

   alert.showAndWait();


  }

  // =========================================================
  // CONTACT SUPPORT
  // =========================================================

  private void showContactSupport() {


   Alert alert =
           new Alert(
                   Alert.AlertType.INFORMATION
           );

   alert.setTitle(
           "Contact YatraSetu Partner Support"
   );

   alert.setHeaderText(
           "YatraSetu Partner Support"
   );

   alert.setContentText(
           "Choose a partner support category and create a support request.\n\n" +

                   "Your request will receive a unique YatraSetu Partner Support ID."
   );

   alert.showAndWait();
  

  }

  // =========================================================
  // ATTACHMENT
  // =========================================================

  private void showAttachmentInfo() {

  
   FileChooser chooser =
           new FileChooser();

   chooser.setTitle(
           "Attach Supporting Image / File"
   );

   chooser.getExtensionFilters().addAll(

           new FileChooser.ExtensionFilter(
                   "Images",
                   "*.png",
                   "*.jpg",
                   "*.jpeg",
                   "*.webp"
           ),

           new FileChooser.ExtensionFilter(
                   "PDF Documents",
                   "*.pdf"
           ),

           new FileChooser.ExtensionFilter(
                   "All Supported Files",
                   "*.png",
                   "*.jpg",
                   "*.jpeg",
                   "*.webp",
                   "*.pdf"
           )
   );

   File file =
           chooser.showOpenDialog(
                   Login.homeStage
           );

   if (file == null) {
       return;
   }

   attachedFile = file;

   String existingText =
           issueDescription
                   .getText()
                   .trim();

   String attachmentText =
           "\n\nAttached File:\n" +
                   file.getName();

   if (!existingText.isEmpty()) {

       issueDescription.setText(
               existingText +
                       attachmentText
       );

   } else {

       issueDescription.setText(
               attachmentText
       );
   }

   issueDescription.positionCaret(
           issueDescription
                   .getText()
                   .length()
   );
  

  }

  // =========================================================
  // ALERT
  // =========================================================

  private void showAlert(
  String title,
  String message
  ) {

  
   Alert alert =
           new Alert(
                   Alert.AlertType.INFORMATION
           );

   alert.setTitle(
           title
   );

   alert.setHeaderText(
           null
   );

   alert.setContentText(
           message
   );

   alert.showAndWait();
  

  }

  // =========================================================
  // CARD
  // =========================================================

  private VBox createCard() {

  
   VBox box =
           new VBox(10);

   box.setPadding(
           new Insets(20)
   );

   box.setStyle(
           "-fx-background-color:" +
                   CARD +
                   ";" +
                   "-fx-background-radius:16;" +
                   "-fx-border-color:" +
                   BORDER +
                   ";" +
                   "-fx-border-radius:16;"
   );

   return box;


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
           "-fx-text-fill:" +
                   color +
                   ";" +
                   "-fx-font-size:" +
                   size +
                   "px;" +
                   "-fx-font-weight:" +
                   (
                           bold
                                   ? "bold"
                                   : "normal"
                   ) +
                   ";"
   );

   return label;


  }

  // =========================================================
  // PRIMARY BUTTON
  // =========================================================

  private Button primaryButton(
  String text
  ) {


   Button button =
           new Button(
                   text
           );

   button.setPrefHeight(
           42
   );

   button.setStyle(
           "-fx-background-color:" +
                   ORANGE +
                   ";" +
                   "-fx-text-fill:white;" +
                   "-fx-font-weight:bold;" +
                   "-fx-background-radius:10;" +
                   "-fx-padding:9 15;" +
                   "-fx-cursor:hand;"
   );

   return button;
  

  }

  // =========================================================
  // OUTLINE BUTTON
  // =========================================================

  private Button outlineButton(
  String text
  ) {

 
   Button button =
           new Button(
                   text
           );

   button.setPrefHeight(
           42
   );

   button.setStyle(
           "-fx-background-color:transparent;" +
                   "-fx-text-fill:" +
                   GREEN +
                   ";" +
                   "-fx-border-color:" +
                   GREEN +
                   ";" +
                   "-fx-border-radius:10;" +
                   "-fx-background-radius:10;" +
                   "-fx-padding:9 15;" +
                   "-fx-font-weight:bold;" +
                   "-fx-cursor:hand;"
   );

   return button;


  }

  // =========================================================
  // SMALL OUTLINE BUTTON
  // =========================================================

  private void styleSmallOutline(
  Button button
  ) {


   button.setStyle(
           "-fx-background-color:transparent;" +
                   "-fx-text-fill:" +
                   GREEN +
                   ";" +
                   "-fx-border-color:" +
                   BORDER +
                   ";" +
                   "-fx-border-radius:8;" +
                   "-fx-background-radius:8;" +
                   "-fx-padding:5 10;" +
                   "-fx-font-size:10px;" +
                   "-fx-cursor:hand;"
   );
 

  }

  // =========================================================
  // TEXT AREA STYLE
  // =========================================================

  private void styleTextArea(
  TextArea area
  ) {

  
   area.setStyle(
           "-fx-control-inner-background:" +
                   BG +
                   ";" +
                   "-fx-text-fill:" +
                   WHITE +
                   ";" +
                   "-fx-prompt-text-fill:" +
                   MUTED +
                   ";" +
                   "-fx-border-color:" +
                   BORDER +
                   ";" +
                   "-fx-border-radius:10;" +
                   "-fx-background-radius:10;" +
                   "-fx-padding:10;"
   );
 

  }

  // =========================================================
  // NAVIGATION
  // =========================================================

  private void navigate(
  String key,
  Runnable callback
  ) {

   if (Login.homeStage == null) {
       return;
   }

   switch (key) {

       case "Dashboard":

           Login.homeStage.setScene(
                   new PartnerDashboard(key)
                           .getPartnerDashboardScene(
                                   callback
                           )
           );

           break;

       case "Services":

           Login.homeStage.setScene(
                   new PartnerServicesView()
                           .getPartnerServicesViewScene(
                                   callback
                           )
           );

           break;

       case "Explore Services & Brands":

           Login.homeStage.setScene(
                   new PartnerExploreServices_Brands()
                           .getExploreViewScene(
                                   callback
                           )
           );

           break;

       case "Chat":

           Login.homeStage.setScene(
                   new PartnerChatView()
                           .getPartnerChatViewScene(
                                   callback
                           )
           );

           break;

       case "Subscription":

           Login.homeStage.setScene(
                   new PartnerSubscriptionView()
                           .getPartnerSubscriptionViewScene(
                                   callback
                           )
           );

           break;

       case "Profile":

           Login.homeStage.setScene(
                   new PartnerProfileView()
                           .getPartnerProfileViewScene(
                                   callback
                           )
           );

           break;

       case "Notification":

           Login.homeStage.setScene(
                   new PartnerNotificationView()
                           .getPartnerNotificationViewScene(
                                   callback
                           )
           );

           break;

       case "Support":

           Login.homeStage.setScene(
                   getSupportViewScene(
                           callback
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
