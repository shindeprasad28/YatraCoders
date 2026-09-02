package com.yatracoders.view.admin;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class AdminSupportManagementView {


private Scene scene;

private VBox ticketList;
private VBox detailContainer;

private TextField searchField;
private ComboBox<String> statusFilter;

private final List<SupportTicket> tickets =
        new ArrayList<>();

private SupportTicket selectedTicket;

// Ticket ID received from Admin Notification.
private final String ticketIdToOpen;

// =========================================================
// CONSTRUCTORS
// =========================================================

public AdminSupportManagementView() {

    this.ticketIdToOpen = null;
}

public AdminSupportManagementView(
        String ticketIdToOpen
) {

    this.ticketIdToOpen = ticketIdToOpen;
}

// =========================================================
// TICKET MODEL
// =========================================================

private static class SupportTicket {

    private final String id;
    private final String userName;
    private final String userEmail;
    private final String userRole;

    private final String subject;
    private final String description;
    private final String category;

    private String priority;
    private String status;

    private final List<TicketMessage> messages =
            new ArrayList<>();

    public SupportTicket(
            String id,
            String userName,
            String userEmail,
            String userRole,
            String subject,
            String description,
            String category,
            String priority,
            String status
    ) {

        this.id = id;
        this.userName = userName;
        this.userEmail = userEmail;
        this.userRole = userRole;
        this.subject = subject;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.status = status;
    }
}

// =========================================================
// MESSAGE MODEL
// =========================================================

private static class TicketMessage {

    private final String sender;
    private final String message;
    private final boolean isAdmin;

    public TicketMessage(
            String sender,
            String message,
            boolean isAdmin
    ) {

        this.sender = sender;
        this.message = message;
        this.isAdmin = isAdmin;
    }
}

// =========================================================
// MAIN SCENE
// =========================================================

public Scene getAdminSupportManagementViewScene(
        Runnable callback
) {

    loadDemoTickets();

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
                    Sidebar.BG +
                    ";"
    );

    root.setLeft(
            new Sidebar().createSidebar(
                    holder,
                    "Admin",
                    "Support"
            )
    );

    root.setTop(
            new TopBar().createTopBar(
                    holder,
                    "Support Management",
                    "Manage and respond to user support tickets"
            )
    );

    root.setCenter(
            createMainContent()
    );

    scene =
            new Scene(
                    root,
                    1400,
                    850
            );

    // IMPORTANT:
    // Main content is already created here.
    // ticketList and detailContainer are now initialized.
    // Therefore notification ticket can safely auto-open.
    openTicketFromNotification();

    return scene;
}

// =========================================================
// OPEN EXACT TICKET FROM NOTIFICATION
// =========================================================

private void openTicketFromNotification() {

    if (ticketIdToOpen == null
            || ticketIdToOpen.isBlank()) {

        return;
    }

    for (SupportTicket ticket : tickets) {

        if (ticket.id.equalsIgnoreCase(
                ticketIdToOpen
        )) {

            selectedTicket = ticket;

            refreshTicketList();

            showTicketDetails(ticket);

            return;
        }
    }
}

// =========================================================
// MAIN CONTENT
// =========================================================

private VBox createMainContent() {

    VBox root =
            new VBox(16);

    root.setPadding(
            new Insets(20)
    );

    root.setStyle(
            "-fx-background-color:" +
                    Sidebar.BG +
                    ";"
    );

    HBox statistics =
            createStatistics();

    HBox toolbar =
            createToolbar();

    HBox supportArea =
            createSupportArea();

    VBox.setVgrow(
            supportArea,
            Priority.ALWAYS
    );

    root.getChildren().addAll(
            statistics,
            toolbar,
            supportArea
    );

    return root;
}

// =========================================================
// STATISTICS
// =========================================================

private HBox createStatistics() {

    HBox root =
            new HBox(15);

    root.setAlignment(
            Pos.CENTER_LEFT
    );

    root.getChildren().addAll(

            createStatCard(
                    "Total Tickets",
                    String.valueOf(
                            tickets.size()
                    ),
                    "All support requests"
            ),

            createStatCard(
                    "Open",
                    String.valueOf(
                            countByStatus("Open")
                    ),
                    "Waiting for action"
            ),

            createStatCard(
                    "In Progress",
                    String.valueOf(
                            countByStatus("In Progress")
                    ),
                    "Currently being handled"
            ),

            createStatCard(
                    "Resolved",
                    String.valueOf(
                            countByStatus("Resolved")
                    ),
                    "Completed requests"
            )
    );

    return root;
}

private VBox createStatCard(
        String title,
        String value,
        String subtitle
) {

    VBox card =
            new VBox(6);

    card.setPadding(
            new Insets(15)
    );

    card.setPrefWidth(220);

    card.setStyle(
            cardStyle()
    );

    card.getChildren().addAll(

            createLabel(
                    title,
                    11,
                    Sidebar.MUTED,
                    false
            ),

            createLabel(
                    value,
                    25,
                    Sidebar.WHITE,
                    true
            ),

            createLabel(
                    subtitle,
                    10,
                    Sidebar.MUTED,
                    false
            )
    );

    return card;
}

// =========================================================
// TOOLBAR
// =========================================================

private HBox createToolbar() {

    HBox root =
            new HBox(12);

    root.setAlignment(
            Pos.CENTER_LEFT
    );

    searchField =
            new TextField();

    searchField.setPromptText(
            "Search by user, email, subject or ticket ID..."
    );

    searchField.setPrefWidth(430);

    searchField.setStyle(
            inputStyle()
    );

    searchField.textProperty().addListener(
            (observable, oldValue, newValue) ->
                    refreshTicketList()
    );

    statusFilter =
            new ComboBox<>();

    statusFilter.getItems().addAll(
            "All",
            "Open",
            "In Progress",
            "Resolved",
            "Closed"
    );

    statusFilter.setValue(
            "All"
    );

    statusFilter.setStyle(
            comboStyle()
    );

    statusFilter.valueProperty().addListener(
            (observable, oldValue, newValue) ->
                    refreshTicketList()
    );

    Button refreshButton =
            new Button("Refresh");

    refreshButton.setStyle(
            secondaryButtonStyle()
    );

    refreshButton.setOnAction(
            event -> refreshTicketList()
    );

    root.getChildren().addAll(
            searchField,
            statusFilter,
            refreshButton
    );

    return root;
}

// =========================================================
// SUPPORT AREA
// =========================================================

private HBox createSupportArea() {

    HBox root =
            new HBox(16);

    VBox ticketPanel =
            createTicketPanel();

    VBox detailsPanel =
            createDetailsPanel();

    ticketPanel.setPrefWidth(420);
    ticketPanel.setMinWidth(350);

    HBox.setHgrow(
            detailsPanel,
            Priority.ALWAYS
    );

    HBox.setHgrow(
            root,
            Priority.ALWAYS
    );

    root.getChildren().addAll(
            ticketPanel,
            detailsPanel
    );

    return root;
}

// =========================================================
// LEFT TICKET PANEL
// =========================================================

private VBox createTicketPanel() {

    VBox root =
            new VBox(12);

    root.setPadding(
            new Insets(16)
    );

    root.setStyle(
            cardStyle()
    );

    Label title =
            createLabel(
                    "Support Tickets",
                    18,
                    Sidebar.WHITE,
                    true
            );

    Label subtitle =
            createLabel(
                    "Select a ticket to view details",
                    11,
                    Sidebar.MUTED,
                    false
            );

    ticketList =
            new VBox(8);

    ScrollPane scrollPane =
            new ScrollPane(ticketList);

    scrollPane.setFitToWidth(true);

    scrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
    );

    scrollPane.setVbarPolicy(
            ScrollPane.ScrollBarPolicy.AS_NEEDED
    );

    scrollPane.setStyle(
            scrollStyle()
    );

    VBox.setVgrow(
            scrollPane,
            Priority.ALWAYS
    );

    root.getChildren().addAll(
            title,
            subtitle,
            scrollPane
    );

    refreshTicketList();

    return root;
}

// =========================================================
// REFRESH TICKET LIST
// =========================================================

private void refreshTicketList() {

    if (ticketList == null) {
        return;
    }

    ticketList.getChildren().clear();

    String query = "";

    if (searchField != null
            && searchField.getText() != null) {

        query =
                searchField.getText()
                        .trim()
                        .toLowerCase();
    }

    String selectedStatus =
            "All";

    if (statusFilter != null
            && statusFilter.getValue() != null) {

        selectedStatus =
                statusFilter.getValue();
    }

    boolean found =
            false;

    for (SupportTicket ticket : tickets) {

        boolean matchesSearch =
                query.isEmpty()
                        || ticket.id.toLowerCase().contains(query)
                        || ticket.userName.toLowerCase().contains(query)
                        || ticket.userEmail.toLowerCase().contains(query)
                        || ticket.subject.toLowerCase().contains(query);

        boolean matchesStatus =
                selectedStatus.equals("All")
                        || ticket.status.equalsIgnoreCase(
                                selectedStatus
                        );

        if (matchesSearch
                && matchesStatus) {

            ticketList.getChildren().add(
                    createTicketItem(ticket)
            );

            found = true;
        }
    }

    if (!found) {

        Label noData =
                createLabel(
                        "No tickets found.",
                        12,
                        Sidebar.MUTED,
                        false
                );

        noData.setPadding(
                new Insets(20)
        );

        ticketList.getChildren().add(
                noData
        );
    }
}

// =========================================================
// TICKET ITEM
// =========================================================

private VBox createTicketItem(
        SupportTicket ticket
) {

    VBox item =
            new VBox(8);

    item.setPadding(
            new Insets(13)
    );

    boolean isSelected =
            selectedTicket == ticket;

    String background =
            isSelected
                    ? Sidebar.BORDER
                    : Sidebar.BG;

    item.setStyle(
            "-fx-background-color:" +
                    background +
                    ";" +
                    "-fx-background-radius:12;" +
                    "-fx-border-color:" +
                    (isSelected
                            ? Sidebar.ORANGE
                            : Sidebar.BORDER) +
                    ";" +
                    "-fx-border-width:" +
                    (isSelected ? "2" : "1") +
                    ";" +
                    "-fx-border-radius:12;" +
                    "-fx-cursor:hand;"
    );

    HBox topRow =
            new HBox(8);

    Label idLabel =
            createLabel(
                    "#" + ticket.id,
                    10,
                    Sidebar.ORANGE,
                    true
            );

    Region spacer =
            new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );

    Label status =
            createStatusBadge(
                    ticket.status
            );

    topRow.getChildren().addAll(
            idLabel,
            spacer,
            status
    );

    Label subject =
            createLabel(
                    ticket.subject,
                    13,
                    Sidebar.WHITE,
                    true
            );

    Label user =
            createLabel(
                    ticket.userName +
                            " • " +
                            ticket.userRole,
                    10,
                    Sidebar.MUTED,
                    false
            );

    Label info =
            createLabel(
                    ticket.category +
                            " • Priority: " +
                            ticket.priority,
                    10,
                    Sidebar.MUTED,
                    false
            );

    item.getChildren().addAll(
            topRow,
            subject,
            user,
            info
    );

    item.setOnMouseClicked(
            event -> {

                selectedTicket = ticket;

                refreshTicketList();

                showTicketDetails(ticket);
            }
    );

    return item;
}

// =========================================================
// DETAILS PANEL
// =========================================================

private VBox createDetailsPanel() {

    VBox root =
            new VBox();

    root.setPadding(
            new Insets(16)
    );

    root.setStyle(
            cardStyle()
    );

    detailContainer =
            new VBox(15);

    Label title =
            createLabel(
                    "Select a Support Ticket",
                    20,
                    Sidebar.WHITE,
                    true
            );

    Label subtitle =
            createLabel(
                    "Choose a ticket from the left to view ticket details and respond to the user.",
                    12,
                    Sidebar.MUTED,
                    false
            );

    detailContainer.getChildren().addAll(
            title,
            subtitle
    );

    ScrollPane scrollPane =
            new ScrollPane(
                    detailContainer
            );

    scrollPane.setFitToWidth(true);

    scrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
    );

    scrollPane.setVbarPolicy(
            ScrollPane.ScrollBarPolicy.AS_NEEDED
    );

    scrollPane.setStyle(
            scrollStyle()
    );

    VBox.setVgrow(
            scrollPane,
            Priority.ALWAYS
    );

    root.getChildren().add(
            scrollPane
    );

    return root;
}

// =========================================================
// SHOW TICKET DETAILS
// =========================================================

private void showTicketDetails(
        SupportTicket ticket
) {

    if (ticket == null
            || detailContainer == null) {

        return;
    }

    detailContainer.getChildren().clear();

    HBox header =
            new HBox(12);

    header.setAlignment(
            Pos.CENTER_LEFT
    );

    VBox titleBox =
            new VBox(5);

    Label subject =
            createLabel(
                    ticket.subject,
                    20,
                    Sidebar.WHITE,
                    true
            );

    Label id =
            createLabel(
                    "Ticket #" + ticket.id,
                    11,
                    Sidebar.ORANGE,
                    true
            );

    titleBox.getChildren().addAll(
            subject,
            id
    );

    Region spacer =
            new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );

    Label statusBadge =
            createStatusBadge(
                    ticket.status
            );

    header.getChildren().addAll(
            titleBox,
            spacer,
            statusBadge
    );

    detailContainer.getChildren().add(
            header
    );

    // =====================================================
    // USER DETAILS
    // =====================================================

    detailContainer.getChildren().add(
            createSectionTitle(
                    "User Details"
            )
    );

    VBox userCard =
            new VBox(8);

    userCard.setPadding(
            new Insets(14)
    );

    userCard.setStyle(
            innerCardStyle()
    );

    userCard.getChildren().addAll(

            createInfoRow(
                    "Name",
                    ticket.userName
            ),

            createInfoRow(
                    "Email",
                    ticket.userEmail
            ),

            createInfoRow(
                    "Role",
                    ticket.userRole
            )
    );

    detailContainer.getChildren().add(
            userCard
    );

    // =====================================================
    // ISSUE DETAILS
    // =====================================================

    detailContainer.getChildren().add(
            createSectionTitle(
                    "Issue Details"
            )
    );

    VBox issueCard =
            new VBox(10);

    issueCard.setPadding(
            new Insets(14)
    );

    issueCard.setStyle(
            innerCardStyle()
    );

    issueCard.getChildren().addAll(

            createInfoRow(
                    "Category",
                    ticket.category
            ),

            createInfoRow(
                    "Priority",
                    ticket.priority
            )
    );

    Label description =
            createLabel(
                    ticket.description,
                    12,
                    Sidebar.WHITE,
                    false
            );

    description.setPadding(
            new Insets(5, 0, 0, 0)
    );

    issueCard.getChildren().add(
            description
    );

    detailContainer.getChildren().add(
            issueCard
    );

    // =====================================================
    // ADMIN MANAGEMENT
    // =====================================================

    detailContainer.getChildren().add(
            createSectionTitle(
                    "Admin Management"
            )
    );

    detailContainer.getChildren().add(
            createManagementControls(ticket)
    );

    // =====================================================
    // CONVERSATION
    // =====================================================

    detailContainer.getChildren().add(
            createSectionTitle(
                    "Conversation"
            )
    );

    VBox messageContainer =
            new VBox(10);

    if (ticket.messages.isEmpty()) {

        messageContainer.getChildren().add(
                createMessageBubble(
                        ticket.userName,
                        ticket.description,
                        false
                )
        );

    } else {

        for (TicketMessage message
                : ticket.messages) {

            messageContainer.getChildren().add(
                    createMessageBubble(
                            message.sender,
                            message.message,
                            message.isAdmin
                    )
            );
        }
    }

    detailContainer.getChildren().add(
            messageContainer
    );

    // =====================================================
    // REPLY AREA
    // =====================================================

    detailContainer.getChildren().add(
            createSectionTitle(
                    "Reply to User"
            )
    );

    TextArea replyField =
            new TextArea();

    replyField.setPromptText(
            "Write your response..."
    );

    replyField.setPrefRowCount(4);

    replyField.setWrapText(true);

    replyField.setStyle(
            inputStyle()
    );

    Button sendButton =
            new Button(
                    "Send Reply"
            );

    sendButton.setStyle(
            primaryButtonStyle()
    );

    sendButton.setOnAction(
            event -> {

                String reply =
                        replyField.getText().trim();

                if (reply.isEmpty()) {

                    showError(
                            "Please enter a reply."
                    );

                    return;
                }

                ticket.messages.add(
                        new TicketMessage(
                                "Admin",
                                reply,
                                true
                        )
                );

                if (ticket.status.equalsIgnoreCase(
                        "Open"
                )) {

                    ticket.status =
                            "In Progress";
                }

                replyField.clear();

                showTicketDetails(ticket);

                refreshTicketList();
            }
    );

    detailContainer.getChildren().addAll(
            replyField,
            sendButton
    );
}

// =========================================================
// MANAGEMENT CONTROLS
// =========================================================

private HBox createManagementControls(
        SupportTicket ticket
) {

    HBox root =
            new HBox(10);

    root.setAlignment(
            Pos.CENTER_LEFT
    );

    ComboBox<String> statusBox =
            new ComboBox<>();

    statusBox.getItems().addAll(
            "Open",
            "In Progress",
            "Resolved",
            "Closed"
    );

    statusBox.setValue(
            ticket.status
    );

    statusBox.setStyle(
            comboStyle()
    );

    ComboBox<String> priorityBox =
            new ComboBox<>();

    priorityBox.getItems().addAll(
            "Low",
            "Medium",
            "High",
            "Urgent"
    );

    priorityBox.setValue(
            ticket.priority
    );

    priorityBox.setStyle(
            comboStyle()
    );

    Button saveButton =
            new Button(
                    "Save Changes"
            );

    saveButton.setStyle(
            primaryButtonStyle()
    );

    saveButton.setOnAction(
            event -> {

                ticket.status =
                        statusBox.getValue();

                ticket.priority =
                        priorityBox.getValue();

                refreshTicketList();

                showTicketDetails(ticket);

                showInfo(
                        "Ticket updated successfully."
                );
            }
    );

    Button resolveButton =
            new Button(
                    "Resolve"
            );

    resolveButton.setStyle(
            secondaryButtonStyle()
    );

    resolveButton.setOnAction(
            event -> {

                ticket.status =
                        "Resolved";

                refreshTicketList();

                showTicketDetails(ticket);

                showInfo(
                        "Ticket marked as resolved."
                );
            }
    );

    root.getChildren().addAll(
            statusBox,
            priorityBox,
            saveButton,
            resolveButton
    );

    return root;
}

// =========================================================
// MESSAGE BUBBLE
// =========================================================

private HBox createMessageBubble(
        String sender,
        String message,
        boolean isAdmin
) {

    HBox row =
            new HBox();

    row.setAlignment(
            isAdmin
                    ? Pos.CENTER_RIGHT
                    : Pos.CENTER_LEFT
    );

    VBox bubble =
            new VBox(5);

    bubble.setPadding(
            new Insets(12)
    );

    bubble.setMaxWidth(
            600
    );

    String bubbleBackground =
            isAdmin
                    ? Sidebar.ORANGE
                    : Sidebar.BG;

    String bubbleBorder =
            isAdmin
                    ? ""
                    : "-fx-border-color:" +
                            Sidebar.BORDER +
                            ";" +
                            "-fx-border-radius:12;";

    bubble.setStyle(
            "-fx-background-color:" +
                    bubbleBackground +
                    ";" +
                    "-fx-background-radius:12;" +
                    bubbleBorder
    );

    Label senderLabel =
            createLabel(
                    sender,
                    10,
                    isAdmin
                            ? "white"
                            : Sidebar.MUTED,
                    true
            );

    Label messageLabel =
            createLabel(
                    message,
                    12,
                    Sidebar.WHITE,
                    false
            );

    messageLabel.setMaxWidth(
            560
    );

    bubble.getChildren().addAll(
            senderLabel,
            messageLabel
    );

    row.getChildren().add(
            bubble
    );

    return row;
}

// =========================================================
// HELPERS
// =========================================================

private Label createSectionTitle(
        String text
) {

    return createLabel(
            text,
            14,
            Sidebar.WHITE,
            true
    );
}

private HBox createInfoRow(
        String key,
        String value
) {

    HBox row =
            new HBox(15);

    row.setAlignment(
            Pos.CENTER_LEFT
    );

    Label keyLabel =
            createLabel(
                    key,
                    11,
                    Sidebar.MUTED,
                    false
            );

    keyLabel.setPrefWidth(
            100
    );

    Label valueLabel =
            createLabel(
                    value,
                    12,
                    Sidebar.WHITE,
                    true
            );

    HBox.setHgrow(
            valueLabel,
            Priority.ALWAYS
    );

    row.getChildren().addAll(
            keyLabel,
            valueLabel
    );

    return row;
}

private Label createStatusBadge(
        String status
) {

    Label badge =
            new Label(status);

    badge.setStyle(
            "-fx-background-color:" +
                    Sidebar.BG +
                    ";" +
                    "-fx-text-fill:" +
                    Sidebar.WHITE +
                    ";" +
                    "-fx-border-color:" +
                    Sidebar.BORDER +
                    ";" +
                    "-fx-border-radius:20;" +
                    "-fx-background-radius:20;" +
                    "-fx-padding:5 10;" +
                    "-fx-font-size:10px;" +
                    "-fx-font-weight:bold;"
    );

    return badge;
}

private int countByStatus(
        String status
) {

    int count = 0;

    for (SupportTicket ticket : tickets) {

        if (ticket.status.equalsIgnoreCase(
                status
        )) {

            count++;
        }
    }

    return count;
}

// =========================================================
// DEMO TICKETS
// =========================================================

private void loadDemoTickets() {

    if (!tickets.isEmpty()) {
        return;
    }

    SupportTicket ticket1 =
            new SupportTicket(
                    "SUP-1001",
                    "Rahul Patil",
                    "rahul@example.com",
                    "Traveler",
                    "Booking payment issue",
                    "My payment was completed but the booking is still showing as pending.",
                    "Payment",
                    "High",
                    "Open"
            );

    ticket1.messages.add(
            new TicketMessage(
                    "Rahul Patil",
                    "My payment was completed but the booking is still pending.",
                    false
            )
    );

    SupportTicket ticket2 =
            new SupportTicket(
                    "SUP-1002",
                    "Priya Sharma",
                    "priya@example.com",
                    "Organizer",
                    "Unable to update trip details",
                    "I am unable to update the itinerary of my published trip.",
                    "Trip Management",
                    "Medium",
                    "In Progress"
            );

    ticket2.messages.add(
            new TicketMessage(
                    "Priya Sharma",
                    "Please help me update my trip itinerary.",
                    false
            )
    );

    ticket2.messages.add(
            new TicketMessage(
                    "Admin",
                    "We are checking the issue. Please wait for our update.",
                    true
            )
    );

    SupportTicket ticket3 =
            new SupportTicket(
                    "SUP-1003",
                    "Amit Deshmukh",
                    "amit@example.com",
                    "Partner",
                    "Service verification question",
                    "I want to know the verification process for adding my travel service.",
                    "Verification",
                    "Low",
                    "Resolved"
            );

    SupportTicket ticket4 =
            new SupportTicket(
                    "SUP-1004",
                    "TravelPro Agency",
                    "support@travelpro.com",
                    "Partner",
                    "Profile update required",
                    "We need help updating our agency profile and service information.",
                    "Profile",
                    "Medium",
                    "Closed"
            );

    // Each ticket is added separately.
    // No addAll overload issue.

    tickets.add(ticket1);
    tickets.add(ticket2);
    tickets.add(ticket3);
    tickets.add(ticket4);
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
                    new AdminDashboard()
                            .getAdminDashboardScene(
                                    callback
                            )
            );

            break;


        /*    case "Users" ->
                    Login.homeStage.setScene(
                            new AdminUserManagementView()
                                    .getAdminUserManagementViewScene(
                                            () -> Login.homeStage.setScene(scene)
                                    )
                    );
                    */

        case "Travel Chat Controlls":

            Login.homeStage.setScene(
                    new AdminTravelerChatManagementView()
                            .getAdminTravelerChatControlScene(
                                    callback
                            )
            );

            break;

                case "Payments":

            Login.homeStage.setScene(
                    new AdminPaymentManagementView()
                            .getAdminPaymentManagementViewScene(
                                    callback
                            )
            );

            break;    

        case "Support/Ticekts":

            Login.homeStage.setScene(
                    new AdminSupportManagementView()
                            .getAdminSupportManagementViewScene(
                                    callback
                            )
            );

            break;

              case "Analytics":

            Login.homeStage.setScene(
                    new AdminAnalyticsView()
                            .getAdminAnalyticsViewScene(
                                    callback
                            )
            );

            break;


     

        case "Notification":

            Login.homeStage.setScene(
                    new AdminNotificationView()
                            .getAdminNotificationViewScene(
                                    callback
                            )
            );

            break;

        case "Profile":

            Login.homeStage.setScene(
                    new AdminProfileView()
                            .getAdminProfileViewScene(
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
// STYLES
// =========================================================

private String cardStyle() {

    return "-fx-background-color:" +
            Sidebar.CARD +
            ";" +
            "-fx-background-radius:16;" +
            "-fx-border-color:" +
            Sidebar.BORDER +
            ";" +
            "-fx-border-radius:16;";
}

private String innerCardStyle() {

    return "-fx-background-color:" +
            Sidebar.BG +
            ";" +
            "-fx-background-radius:11;" +
            "-fx-border-color:" +
            Sidebar.BORDER +
            ";" +
            "-fx-border-radius:11;";
}

private String inputStyle() {

    return "-fx-background-color:" +
            Sidebar.BG +
            ";" +
            "-fx-text-fill:" +
            Sidebar.WHITE +
            ";" +
            "-fx-prompt-text-fill:" +
            Sidebar.MUTED +
            ";" +
            "-fx-background-radius:10;" +
            "-fx-border-color:" +
            Sidebar.BORDER +
            ";" +
            "-fx-border-radius:10;" +
            "-fx-padding:10;";
}

private String comboStyle() {

    return "-fx-background-color:" +
            Sidebar.BG +
            ";" +
            "-fx-text-fill:" +
            Sidebar.WHITE +
            ";" +
            "-fx-background-radius:10;" +
            "-fx-border-color:" +
            Sidebar.BORDER +
            ";" +
            "-fx-border-radius:10;";
}

private String primaryButtonStyle() {

    return "-fx-background-color:" +
            Sidebar.ORANGE +
            ";" +
            "-fx-text-fill:white;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:9;" +
            "-fx-padding:9 14;" +
            "-fx-cursor:hand;";
}

private String secondaryButtonStyle() {

    return "-fx-background-color:" +
            Sidebar.BG +
            ";" +
            "-fx-text-fill:" +
            Sidebar.WHITE +
            ";" +
            "-fx-border-color:" +
            Sidebar.BORDER +
            ";" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;" +
            "-fx-padding:9 14;" +
            "-fx-cursor:hand;";
}

private String scrollStyle() {

    return "-fx-background:transparent;" +
            "-fx-background-color:transparent;" +
            "-fx-border-color:transparent;";
}

// =========================================================
// ALERTS
// =========================================================

private void showError(
        String message
) {

    Alert alert =
            new Alert(
                    Alert.AlertType.ERROR
            );

    alert.setTitle("Error");
    alert.setHeaderText(null);
    alert.setContentText(message);

    alert.showAndWait();
}

private void showInfo(
        String message
) {

    Alert alert =
            new Alert(
                    Alert.AlertType.INFORMATION
            );

    alert.setTitle(
            "YatraSetu Admin"
    );

    alert.setHeaderText(null);
    alert.setContentText(message);

    alert.showAndWait();
}

// =========================================================
// LABEL HELPER
// =========================================================

private Label createLabel(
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
            "-fx-text-fill:" +
                    color +
                    ";" +
                    "-fx-font-size:" +
                    size +
                    "px;" +
                    "-fx-font-weight:" +
                    (bold
                            ? "bold"
                            : "normal") +
                    ";"
    );

    return label;
}
}
