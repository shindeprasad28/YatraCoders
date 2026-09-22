package com.yatracoders.view.admin;

import com.yatracoders.view.HomeStage;

import com.yatracoders.dao.AdminAnalyticsDao;
import com.yatracoders.dao.SubscriptionAnalyticsDao;
import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import com.yatracoders.view.traveler.TravelerDashboard;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.*;

public class AdminAnalyticsView {
        private final AdminAnalyticsDao dao = new AdminAnalyticsDao();
        private final SubscriptionAnalyticsDao subscriptionDao = new SubscriptionAnalyticsDao();
        private BorderPane contentRoot;

        public Scene getAdminAnalyticsViewScene(Runnable callback) {
                Sidebar.SceneHolder h = new Sidebar.SceneHolder();
                h.setNavigator(this::navigate);
                BorderPane root = new BorderPane();
                root.setStyle("-fx-background-color:" + TravelerDashboard.BG + ";");
                root.setLeft(new Sidebar().createSidebar(h, "Admin", "Analytics"));
                root.setTop(new TopBar().createTopBar(h, "Platform Analytics",
                                "Live platform statistics, trends and operational intelligence"));
                contentRoot = new BorderPane();
                root.setCenter(contentRoot);
                showLoading();
                loadData();
                return new Scene(root, HomeStage.homeStage.getWidth(), HomeStage.homeStage.getHeight());
        }

        private void showLoading() {
                contentRoot.setCenter(new StackPane(
                                label("Loading live analytics from Firebase...", 18, TravelerDashboard.MUTED, false)));
        }

        private void loadData() {
                new Thread(() -> {
                        Map<String, Long> c = dao.counts(), p = subscriptionDao.totalPlanCounts(),
                                        b = dao.bookingStatuses(), t = dao.tripStatuses(),
                                        u = subscriptionDao.premiumUsersByRole(),
                                        r = subscriptionDao.premiumRevenueByRole();
                        Map<String, Double> e = dao.monthlyEarnings();
                        Platform.runLater(() -> render(c, p, b, t, u, r, e));
                }, "admin-analytics-loader").start();
        }

        private void render(Map<String, Long> c, Map<String, Long> plans, Map<String, Long> bookings,
                        Map<String, Long> trips, Map<String, Long> users, Map<String, Long> revenue,
                        Map<String, Double> earnings) {
                VBox page = new VBox(18);
                page.setPadding(new Insets(22));
                HBox head = new HBox(12);
                head.setAlignment(Pos.CENTER_LEFT);
                VBox titles = new VBox(4);
                titles.getChildren().addAll(
                                label("ADMIN INTELLIGENCE CENTER", 12, TravelerDashboard.GREEN_BRIGHT, true),
                                label("Analytics & Performance", 30, TravelerDashboard.WHITE, true),
                                label("Live operational intelligence from Firebase", 14, TravelerDashboard.MUTED,
                                                false));
                Region sp = new Region();
                HBox.setHgrow(sp, Priority.ALWAYS);
                Button refresh = new Button("↻ Refresh Data");
                styleButton(refresh, false);
                refresh.setOnAction(x -> {
                        showLoading();
                        loadData();
                });
                head.getChildren().addAll(titles, sp, refresh);
                page.getChildren().add(head);
                GridPane grid = new GridPane();
                grid.setHgap(14);
                grid.setVgap(14);
                for (int i = 0; i < 4; i++) {
                        ColumnConstraints cc = new ColumnConstraints();
                        cc.setPercentWidth(25);
                        grid.getColumnConstraints().add(cc);
                }
                String[] keys = { "Travelers", "Organizers", "Partners", "Brands", "Trips", "Products", "Bookings",
                                "Subscriptions", "Payments" };
                String[] icons = { "♟", "⚑", "🤝", "▣", "⌖", "▣", "▦", "♛", "▤" };
                String[] colors = { "#1597E5", "#16B364", "#8B5CF6", "#F79009", "#F43F5E", "#06B6D4", "#EAB308",
                                "#EC4899", "#6366F1" };
                for (int i = 0; i < keys.length; i++)
                        grid.add(kpi(keys[i], icons[i], String.valueOf(c.getOrDefault(keys[i], 0L)), colors[i]), i % 4,
                                        i / 4);
                page.getChildren().add(section("Platform Overview", grid));
                HBox row1 = new HBox(16);
                row1.getChildren().addAll(chartCard("Free vs Premium Users", pie(plans)),
                                chartCard("Premium Users by Login", bar(loginOnly(users))));
                page.getChildren().add(section("Subscription Intelligence", row1));
                HBox rowPremiumRevenue = new HBox(16);
                rowPremiumRevenue.getChildren()
                                .add(chartCard("Premium Revenue by Login", currencyBar(loginOnly(revenue))));
                page.getChildren().add(section("Premium Revenue Analysis", rowPremiumRevenue));
                HBox row2 = new HBox(16);
                row2.getChildren().addAll(chartCard("Booking Status", bar(bookings)),
                                chartCard("Trip Status", bar(trips)),
                                chartCard("Monthly Subscription Earnings", line(earnings)));
                page.getChildren().add(section("Operational & Revenue Analysis", row2));
                VBox text = card();
                text.getChildren().add(label("Textual Analytics", 20, TravelerDashboard.WHITE, true));
                long total = c.getOrDefault("Travelers", 0L) + c.getOrDefault("Organizers", 0L)
                                + c.getOrDefault("Partners", 0L) + c.getOrDefault("Brands", 0L);
                double totalEarn = earnings.values().stream().mapToDouble(Double::doubleValue).sum();
                text.getChildren().addAll(insight("User ecosystem",
                                total + " total user, organizer, partner and brand records are currently available."),
                                insight("Subscription users", users.values().stream().mapToLong(Long::longValue).sum()
                                                + " unique users are represented in subscription plans."),
                                insight("Subscription earnings", "₹" + String.format("%,.2f", totalEarn)
                                                + " recorded across the displayed six-month payment window."),
                                insight("Demand",
                                                "" + c.getOrDefault("Bookings", 0L)
                                                                + " bookings are distributed across "
                                                                + c.getOrDefault("Trips", 0L) + " trips."));
                page.getChildren().add(text);
                ScrollPane scroll = new ScrollPane(page);
                scroll.setFitToWidth(true);
                scroll.setStyle("-fx-background:" + TravelerDashboard.BG + ";-fx-background-color:"
                                + TravelerDashboard.BG + ";");
                contentRoot.setCenter(scroll);
        }

        private VBox kpi(String name, String icon, String value, String color) {
                VBox b = card();
                b.setPrefHeight(118);
                b.setMinHeight(118);
                HBox row = new HBox(12);
                row.setAlignment(Pos.CENTER_LEFT);
                Label ic = label(icon, 34, "#F5F4EE", true);
                ic.setMinSize(62, 62);
                ic.setPrefSize(62, 62);
                ic.setAlignment(Pos.CENTER);
                ic.setStyle("-fx-background-color:" + color
                                + "; -fx-background-radius:16; -fx-text-fill:#F5F4EE; -fx-font-size:30px;");
                VBox info = new VBox(3);
                info.setAlignment(Pos.CENTER_LEFT);
                info.getChildren().addAll(label(name, 14, TravelerDashboard.WHITE, true),
                                label(value, 29, TravelerDashboard.WHITE, true),
                                label("● Live records", 12, TravelerDashboard.GREEN_BRIGHT, false));
                Region sp = new Region();
                HBox.setHgrow(sp, Priority.ALWAYS);
                Label chart = label("▮▮▮", 20, color, true);
                row.getChildren().addAll(ic, info, sp, chart);
                b.getChildren().add(row);
                return b;
        }

        private Chart chartBase(Chart c) {
                c.setLegendVisible(true);
                c.setAnimated(false);
                c.setPrefHeight(270);
                return c;
        }

        private <T> Map<String, T> loginOnly(Map<String, T> source) {
                Map<String, T> result = new LinkedHashMap<>();
                for (String role : Arrays.asList("Brand", "Partner", "Organizer")) {
                        if (source.containsKey(role))
                                result.put(role, source.get(role));
                        else if (source.containsKey(role.toLowerCase()))
                                result.put(role, source.get(role.toLowerCase()));
                        else
                                result.put(role, null);
                }
                return result;
        }

        private PieChart pie(Map<String, Long> d) {
                PieChart p = new PieChart();
                d.forEach((k, v) -> p.getData().add(new PieChart.Data(k, v)));
                return (PieChart) chartBase(p);
        }

        private BarChart<String, Number> bar(Map<String, Long> d) {
                CategoryAxis x = new CategoryAxis();
                NumberAxis y = new NumberAxis();
                BarChart<String, Number> b = new BarChart<>(x, y);
                b.setLegendVisible(false);
                XYChart.Series<String, Number> s = new XYChart.Series<>();
                d.forEach((k, v) -> s.getData().add(new XYChart.Data<>(k, v)));
                b.getData().add(s);
                return (BarChart<String, Number>) chartBase(b);
        }

        private BarChart<String, Number> currencyBar(Map<String, Long> d) {
                CategoryAxis x = new CategoryAxis();
                NumberAxis y = new NumberAxis();
                y.setLabel("Revenue (₹)");
                BarChart<String, Number> b = new BarChart<>(x, y);
                b.setLegendVisible(false);
                XYChart.Series<String, Number> s = new XYChart.Series<>();
                d.forEach((k, v) -> s.getData().add(new XYChart.Data<>(k, v)));
                b.getData().add(s);
                return (BarChart<String, Number>) chartBase(b);
        }

        private LineChart<String, Number> line(Map<String, Double> d) {
                CategoryAxis x = new CategoryAxis();
                NumberAxis y = new NumberAxis();
                LineChart<String, Number> l = new LineChart<>(x, y);
                l.setLegendVisible(false);
                XYChart.Series<String, Number> s = new XYChart.Series<>();
                d.forEach((k, v) -> s.getData().add(new XYChart.Data<>(k, v)));
                l.getData().add(s);
                return (LineChart<String, Number>) chartBase(l);
        }

        private VBox chartCard(String title, Chart chart) {
                VBox b = card();
                b.setPrefWidth(400);
                b.getChildren().addAll(label(title, 17, TravelerDashboard.WHITE, true), chart);
                return b;
        }

        private VBox section(String title, Node n) {
                VBox b = new VBox(10);
                b.getChildren().addAll(label(title, 20, TravelerDashboard.WHITE, true), n);
                return b;
        }

        private VBox insight(String t, String s) {
                VBox b = new VBox(3);
                b.getChildren().addAll(label(t, 14, TravelerDashboard.GREEN_BRIGHT, true),
                                label(s, 13, TravelerDashboard.TEXT, false));
                return b;
        }

        private VBox card() {
                VBox b = new VBox(10);
                b.setPadding(new Insets(16));
                b.setStyle("-fx-background-color:" + TravelerDashboard.CARD
                                + ";-fx-background-radius:14;-fx-border-color:" + TravelerDashboard.BORDER
                                + ";-fx-border-radius:14;");
                HBox.setHgrow(b, Priority.ALWAYS);
                return b;
        }

        private Label label(String t, double z, String c, boolean bold) {
                Label l = new Label(t);
                l.setWrapText(true);
                l.setStyle("-fx-text-fill:" + c + ";-fx-font-size:" + z + "px;-fx-font-weight:"
                                + (bold ? "bold" : "normal") + ";");
                return l;
        }

        private void styleButton(Button b, boolean p) {
                b.setStyle("-fx-background-color:" + (p ? TravelerDashboard.ORANGE : TravelerDashboard.CARD_2)
                                + ";-fx-text-fill:" + TravelerDashboard.WHITE
                                + ";-fx-padding:10 16;-fx-background-radius:9;-fx-border-color:"
                                + TravelerDashboard.BORDER + ";-fx-border-radius:9;");
        }

        private void navigate(String k) {
                if (HomeStage.homeStage == null)
                        return;
                switch (k) {
                        case "Dashboard":
                                HomeStage.homeStage.setScene(new AdminDashboard().getAdminDashboardScene(null));
                                break;
                        case "Users":
                        case "User Management":
                                HomeStage.homeStage.setScene(
                                                new AdminUserManagementView().getAdminUserManagementViewScene(null));
                                break;
                        case "Subscriptions":
                                HomeStage.homeStage.setScene(new AdminSubscriptionManagementView()
                                                .getAdminSubscriptionManagementViewScene(null));
                                break;
                        case "Payments":
                                HomeStage.homeStage.setScene(new AdminPaymentManagementView()
                                                .getAdminPaymentManagementViewScene(null));
                                break;
                        case "About Us":
                                HomeStage.homeStage.setScene(new AboutUsView().getAboutUsViewScene(null));
                                break;
                        case "Logout":
                                Login.logout();
                                break;
                        default:
                                break;
                }
        }
}
