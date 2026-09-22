package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;

import com.yatracoders.dao.SubscriptionDao;
import com.yatracoders.model.Subscription;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.text.SimpleDateFormat;
import java.util.*;

public class AdminSubscriptionManagementView {
    private Scene scene;
    private final SubscriptionDao dao = new SubscriptionDao();
    private final ObservableList<Subscription> subscriptions = FXCollections.observableArrayList();
    private final VBox partnerBox = new VBox(14);
    private final VBox brandBox = new VBox(14);
    private final VBox organiserBox = new VBox(14);
    private Label totalLabel, activeLabel, expiredLabel, revenueLabel;

    public Scene getAdminSubscriptionManagementViewScene(Runnable back) {
        Sidebar.SceneHolder holder = new Sidebar.SceneHolder();
        holder.setNavigator(this::navigate);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#071512;");
        root.setLeft(new Sidebar().createSidebar(holder, "Admin", "Subscriptions"));
        root.setTop(new TopBar().createTopBar(holder, "Subscriptions", "Manage platform subscriptions"));

        VBox content = new VBox(18);
        content.setPadding(new Insets(24));

        HBox heading = new HBox(12);
        heading.setAlignment(Pos.CENTER_LEFT);
        VBox headingText = new VBox(4);
        headingText.getChildren().addAll(
                label("Subscription Management", 28, "#F4FFF9", true),
                label("Overview and active tier subscriptions across Partners, Brands, and Organisers.", 13, "#91AAA1",
                        false));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Button refresh = button("↻  Refresh Data");
        refresh.setOnAction(e -> loadData());
        heading.getChildren().addAll(headingText, spacer, refresh);

        HBox stats = new HBox(14);
        stats.getChildren().addAll(
                statCard("Total Subscriptions", "0", "All registered plans", "#2DD4A7"),
                statCard("Active Plans", "0", "Currently active", "#6EE7B7"),
                statCard("Expired Plans", "0", "Require renewal", "#F59E0B"),
                statCard("Collected Revenue", "₹0", "Subscription payments", "#A78BFA"));

        HBox subscriptionColumns = new HBox(18);
        subscriptionColumns.setAlignment(Pos.TOP_CENTER);
        subscriptionColumns.setFillHeight(true);

        VBox partnerSection = section("Partner Subscriptions", "Partner plans and service usage", partnerBox);
        VBox brandSection = section("Brand Subscriptions", "Brand plans and marketplace usage", brandBox);
        VBox organiserSection = section("Organiser Subscriptions", "Organiser plans and trip usage", organiserBox);

        for (VBox column : new VBox[] { partnerSection, brandSection, organiserSection }) {
            column.setPrefWidth(360);
            column.setMinWidth(300);
            HBox.setHgrow(column, Priority.ALWAYS);
        }

        subscriptionColumns.getChildren().addAll(partnerSection, brandSection, organiserSection);
        ScrollPane subscriptionScroll = new ScrollPane(subscriptionColumns);
        subscriptionScroll.setFitToWidth(true);
        subscriptionScroll.setFitToHeight(false);
        subscriptionScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        subscriptionScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        subscriptionScroll.setStyle("-fx-background:#071512; -fx-background-color:transparent;");

        content.getChildren().addAll(heading, stats, subscriptionScroll);

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background:#071512; -fx-background-color:#071512;");
        root.setCenter(scroll);

        scene = new Scene(root, HomeStage.homeStage.getWidth(),
                HomeStage.homeStage.getHeight());
        loadData();
        return scene;
    }

    private VBox section(String title, String description, VBox records) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(18));
        String sectionAccent = title.toLowerCase().contains("brand") ? "#F59E0B" : "#00C896";
        String sectionBackground = title.toLowerCase().contains("brand") ? "#171A12" : "#0D211B";
        box.setStyle("-fx-background-color:" + sectionBackground + ";"
                + "-fx-border-color:" + sectionAccent + "; -fx-border-width:1.2;"
                + "-fx-border-radius:16; -fx-background-radius:16;");
        HBox titleRow = new HBox(8);
        titleRow.setAlignment(Pos.CENTER_LEFT);
        Region accent = new Region();
        accent.setPrefSize(4, 22);
        accent.setStyle("-fx-background-color:" + sectionAccent + "; -fx-background-radius:3;");
        titleRow.getChildren().addAll(accent, label(title, 19, "#F4FFF9", true));
        box.getChildren().addAll(titleRow, label(description, 14, "#91AAA1", false), records);
        return box;
    }

    private VBox statCard(String name, String value, String description, String accent) {
        VBox card = new VBox(7);
        card.setPadding(new Insets(16));
        card.setPrefWidth(250);
        card.setStyle("-fx-background-color:#0D211B;"
                + "-fx-border-color:#294B3C; -fx-border-width:1;"
                + "-fx-border-radius:14; -fx-background-radius:14;");
        Label valueLabel = label(value, 30, accent, true);
        card.getChildren().addAll(label(name, 14, "#91AAA1", false), valueLabel,
                label(description, 13, "#6F8B80", false));
        if (name.startsWith("Total"))
            totalLabel = valueLabel;
        if (name.startsWith("Active"))
            activeLabel = valueLabel;
        if (name.startsWith("Expired"))
            expiredLabel = valueLabel;
        if (name.startsWith("Collected"))
            revenueLabel = valueLabel;
        return card;
    }

    private void loadData() {
        try {
            subscriptions.setAll(dao.all());
            long active = subscriptions.stream().filter(this::isActive).count();
            long expired = subscriptions.size() - active;
            long revenue = subscriptions.stream().mapToLong(Subscription::getPlanPrice).sum();
            totalLabel.setText(String.valueOf(subscriptions.size()));
            activeLabel.setText(String.valueOf(active));
            expiredLabel.setText(String.valueOf(expired));
            revenueLabel.setText("₹" + revenue);
            fill(partnerBox, byRole("PARTNER"));
            fill(brandBox, byRole("BRAND"));
            List<Subscription> organisers = new ArrayList<>();
            for (Subscription s : subscriptions) {
                String role = safe(s.getRole()).toUpperCase();
                if (role.equals("ORGANIZER") || role.equals("ORGANISER"))
                    organisers.add(s);
            }
            fill(organiserBox, organisers);
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Unable to load subscriptions: " + e.getMessage()).showAndWait();
        }
    }

    private List<Subscription> byRole(String role) {
        List<Subscription> result = new ArrayList<>();
        for (Subscription s : subscriptions)
            if (safe(s.getRole()).equalsIgnoreCase(role))
                result.add(s);
        return result;
    }

    private void fill(VBox box, List<Subscription> records) {
        box.getChildren().clear();
        if (records.isEmpty()) {
            box.getChildren().add(label("No subscriptions found", 15, "#6F8B80", false));
            return;
        }
        for (Subscription s : records)
            box.getChildren().add(subscriptionCard(s));
    }

    private VBox subscriptionCard(Subscription s) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(14));
        String role = safe(s.getRole()).toUpperCase();
        String cardAccent = role.contains("BRAND") ? "#F59E0B" : "#00C896";
        card.setStyle("-fx-background-color:#102A21;"
                + "-fx-border-color:" + cardAccent + "; -fx-border-width:1;"
                + "-fx-border-radius:12; -fx-background-radius:12;");

        HBox top = new HBox(10);
        top.setAlignment(Pos.CENTER_LEFT);
        VBox identity = new VBox(3);
        identity.getChildren().addAll(
                label(value(s.getUserName(), "Unnamed User"), 17, "#F4FFF9", true),
                label(value(s.getEmail(), "No email"), 13, "#91AAA1", false));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label status = label(value(s.getStatus(), "Unknown").toUpperCase(), 13, isActive(s) ? "#6EE7B7" : "#F59E0B",
                true);
        status.setStyle("-fx-background-color:" + (isActive(s) ? "#123D2D" : "#49351A") + "; -fx-border-color:"
                + (isActive(s) ? "#6EE7B7" : "#F59E0B")
                + "; -fx-border-width:1; -fx-padding:6 10; -fx-background-radius:20; -fx-border-radius:20;");
        top.getChildren().addAll(identity, spacer, status);

        GridPane details = new GridPane();
        details.setHgap(28);
        details.setVgap(8);
        addDetail(details, 0, 0, "Plan", value(s.getPlanName(), "Not specified"));
        addDetail(details, 1, 0, "Role", value(s.getRole(), "Not specified"));
        addDetail(details, 2, 0, "Price", "₹" + s.getPlanPrice());
        addDetail(details, 3, 0, "Payment", value(s.getPaymentStatus(), "Unknown"));
        addDetail(details, 0, 1, "Start Date", date(s.getStartDate()));
        addDetail(details, 1, 1, "Expiry Date", date(s.getExpiryDate()));
        addDetail(details, 2, 1, "Trips Used", s.getTripsUsed() + " / " + s.getTripLimit());
        addDetail(details, 3, 1, "Services Used", s.getServicesUsed() + " / " + s.getServiceLimit());

        card.getChildren().addAll(top, details, label("UID: " + value(s.getUserName(), "N/A"), 12, "#55766A", false));
        return card;
    }

    private void addDetail(GridPane grid, int col, int row, String key, String value) {
        VBox cell = new VBox(2);
        cell.getChildren().addAll(label(key, 12, "#6F8B80", false), label(value, 14, "#D7E9E0", true));
        grid.add(cell, col, row);
    }

    private boolean isActive(Subscription s) {
        String status = safe(s.getStatus()).toLowerCase();
        if (status.contains("active"))
            return true;
        return s.getExpiryDate() > System.currentTimeMillis() && !status.contains("expired");
    }

    private String date(long value) {
        return value <= 0 ? "—" : new SimpleDateFormat("dd MMM yyyy").format(new Date(value));
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }

    private String value(String value, String fallback) {
        return safe(value).isEmpty() ? fallback : value;
    }

    private Label label(String text, double size, String color, boolean bold) {
        Label label = new Label(text == null ? "" : text);
        label.setWrapText(true);
        label.setFont(Font.font("System",
                bold ? javafx.scene.text.FontWeight.BOLD : javafx.scene.text.FontWeight.NORMAL, size));
        label.setTextFill(Color.web(color));
        return label;
    }

    private Button button(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color:#163B30;"
                + "-fx-text-fill:#FFFFFF; -fx-font-size:12px; -fx-font-weight:bold;"
                + "-fx-padding:9 14; -fx-background-radius:10; -fx-cursor:hand;"
                + "-fx-border-color:#F59E0B; -fx-border-width:1; -fx-border-radius:10;");
        return button;
    }

    private void navigate(String key) {
        if (HomeStage.homeStage == null)
            return;
        switch (key) {
            case "Dashboard":
                HomeStage.homeStage.setScene(new AdminDashboard().getAdminDashboardScene(() -> openCurrent()));
                break;
            case "Payments":
                HomeStage.homeStage.setScene(
                        new AdminPaymentManagementView().getAdminPaymentManagementViewScene(() -> openCurrent()));
                break;
            case "Subscriptions":
            case "Subscription":
                openCurrent();
                break;
            case "Support/Tickets":
            case "Support/Ticekts":
                HomeStage.homeStage.setScene(
                        new AdminSupportManagementView().getAdminSupportManagementViewScene(() -> openCurrent()));
                break;
            case "Analytics":
                HomeStage.homeStage.setScene(new AdminAnalyticsView().getAdminAnalyticsViewScene(() -> openCurrent()));
                break;
            case "About Us":
                HomeStage.homeStage.setScene(new AboutUsView().getAboutUsViewScene(() -> openCurrent()));
                break;
            case "Logout":
                Login.logout();
                break;
            default:
                break;
        }
    }

    private void openCurrent() {
        if (HomeStage.homeStage != null)
            HomeStage.homeStage.setScene(getAdminSubscriptionManagementViewScene(this::openDashboard));
    }

    private void openDashboard() {
        if (HomeStage.homeStage != null)
            HomeStage.homeStage.setScene(new AdminDashboard().getAdminDashboardScene(this::openCurrent));
    }
}
