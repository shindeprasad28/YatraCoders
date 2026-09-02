package com.yatracoders.view.admin;

import com.yatracoders.view.Login;
import com.yatracoders.view.common.Sidebar;
import com.yatracoders.view.common.TopBar;
import com.yatracoders.view.traveler.TravelerDashboard;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class AdminAnalyticsView {

    private Scene scene;
    private BorderPane contentRoot;

    private String selectedPeriod = "30 Days";

    public Scene getAdminAnalyticsViewScene(Runnable callBackScene) {

        Sidebar.SceneHolder sceneHolder = new Sidebar.SceneHolder();
        sceneHolder.setNavigator(this::navigate);

        BorderPane pageRoot = new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" + TravelerDashboard.BG + ";"
        );

        Sidebar sidebar = new Sidebar();

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Admin",
                        "Analytics"
                )
        );

        TopBar topBar = new TopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Platform Analytics",
                        "Advanced intelligence, revenue trends, growth and operational performance"
                )
        );

        contentRoot = new BorderPane();

        contentRoot.setStyle(
                "-fx-background-color:" + TravelerDashboard.BG + ";"
        );

        pageRoot.setCenter(contentRoot);

        buildAnalytics();

        scene = new Scene(
                pageRoot,
                1400,
                850
        );

        return scene;
    }

    // =========================================================
    // BUILD ANALYTICS
    // =========================================================

    private void buildAnalytics() {

        VBox page = new VBox(22);

        page.setPadding(
                new Insets(10, 20, 35, 20)
        );

        // =====================================================
        // HEADER
        // =====================================================

        HBox header = new HBox();

        header.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(6);

        Label eyebrow = TravelerDashboard.label(
                "ADMIN INTELLIGENCE CENTER",
                11,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        Label title = TravelerDashboard.label(
                "Analytics & Performance",
                30,
                TravelerDashboard.WHITE,
                true
        );

        Label subtitle = TravelerDashboard.label(
                "Monitor growth, revenue intelligence, conversion performance and platform health.",
                14,
                TravelerDashboard.MUTED,
                false
        );

        titleBox.getChildren().addAll(
                eyebrow,
                title,
                subtitle
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button refreshButton =
                TravelerDashboard.outlineButton("↻ Refresh Data");

        refreshButton.setOnAction(e -> buildAnalytics());

        header.getChildren().addAll(
                titleBox,
                spacer,
                refreshButton
        );

        // =====================================================
        // FILTER BAR
        // =====================================================

        HBox filterBar = createFilterBar();

        // =====================================================
        // EXECUTIVE KPI
        // =====================================================

        Label overviewTitle = TravelerDashboard.label(
                "Executive Performance Overview",
                20,
                TravelerDashboard.WHITE,
                true
        );

        GridPane metricsGrid = createFourColumnGrid();

        metricsGrid.add(
                advancedMetricCard(
                        "₹",
                        "Total Platform Revenue",
                        "₹8.46L",
                        "+18.6%",
                        "vs previous period",
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),
                0,
                0
        );

        metricsGrid.add(
                advancedMetricCard(
                        "👥",
                        "Monthly Active Users",
                        "12,840",
                        "+8.4%",
                        "1,924 new users",
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),
                1,
                0
        );

        metricsGrid.add(
                advancedMetricCard(
                        "📅",
                        "Total Bookings",
                        "1,964",
                        "+12.1%",
                        "63 bookings today",
                        TravelerDashboard.ORANGE_LIGHT,
                        true
                ),
                2,
                0
        );

        metricsGrid.add(
                advancedMetricCard(
                        "◎",
                        "Booking Conversion",
                        "7.82%",
                        "+1.14%",
                        "Above platform benchmark",
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),
                3,
                0
        );

        // =====================================================
        // REVENUE INTELLIGENCE
        // =====================================================

        Label revenueTitle = TravelerDashboard.label(
                "Revenue Intelligence",
                20,
                TravelerDashboard.WHITE,
                true
        );

        HBox revenueSection = new HBox(18);

        VBox revenueTrend = createAdvancedRevenueTrendCard();
        VBox revenueSources = createRevenueSourceCard();

        HBox.setHgrow(revenueTrend, Priority.ALWAYS);
        HBox.setHgrow(revenueSources, Priority.ALWAYS);

        revenueTrend.setMinWidth(0);
        revenueSources.setMinWidth(320);

        revenueTrend.setPrefWidth(720);
        revenueSources.setPrefWidth(390);

        revenueSection.getChildren().addAll(
                revenueTrend,
                revenueSources
        );

        // =====================================================
        // GROWTH INTELLIGENCE
        // =====================================================

        Label growthTitle = TravelerDashboard.label(
                "Growth Intelligence",
                20,
                TravelerDashboard.WHITE,
                true
        );

        HBox growthSection = new HBox(18);

        VBox userGrowth = createUserGrowthChartCard();
        VBox roleDistribution = createRoleDistributionCard();

        HBox.setHgrow(userGrowth, Priority.ALWAYS);
        HBox.setHgrow(roleDistribution, Priority.ALWAYS);

        userGrowth.setMinWidth(0);
        roleDistribution.setMinWidth(320);

        userGrowth.setPrefWidth(720);
        roleDistribution.setPrefWidth(390);

        growthSection.getChildren().addAll(
                userGrowth,
                roleDistribution
        );

        // =====================================================
        // CONVERSION + OPERATIONAL
        // =====================================================

        Label conversionTitle = TravelerDashboard.label(
                "Conversion & Operational Intelligence",
                20,
                TravelerDashboard.WHITE,
                true
        );

        HBox conversionSection = new HBox(18);

        VBox funnelCard = createConversionFunnelCard();
        VBox operationalCard = createOperationalIntelligenceCard();

        HBox.setHgrow(funnelCard, Priority.ALWAYS);
        HBox.setHgrow(operationalCard, Priority.ALWAYS);

        funnelCard.setMinWidth(0);
        operationalCard.setMinWidth(320);

        funnelCard.setPrefWidth(600);
        operationalCard.setPrefWidth(500);

        conversionSection.getChildren().addAll(
                funnelCard,
                operationalCard
        );

        // =====================================================
        // ACTIVITY ANALYSIS
        // =====================================================

        Label activityTitle = TravelerDashboard.label(
                "User Activity & Demand Pattern",
                20,
                TravelerDashboard.WHITE,
                true
        );

        HBox activitySection = new HBox(18);

        VBox activityChart = createActivityChartCard();
        VBox heatmap = createPeakActivityCard();

        HBox.setHgrow(activityChart, Priority.ALWAYS);
        HBox.setHgrow(heatmap, Priority.ALWAYS);

        activityChart.setMinWidth(0);
        heatmap.setMinWidth(360);

        activityChart.setPrefWidth(650);
        heatmap.setPrefWidth(450);

        activitySection.getChildren().addAll(
                activityChart,
                heatmap
        );

        // =====================================================
        // ADVANCED INSIGHTS
        // =====================================================

        Label insightTitle = TravelerDashboard.label(
                "Advanced Platform Insights",
                20,
                TravelerDashboard.WHITE,
                true
        );

        HBox insightSection = new HBox(18);

        VBox predictiveCard = createPredictiveInsightsCard();
        VBox topPerformanceCard = createTopActivityCard();
        VBox platformHealthCard = createPlatformHealthCard();

        HBox.setHgrow(predictiveCard, Priority.ALWAYS);
        HBox.setHgrow(topPerformanceCard, Priority.ALWAYS);
        HBox.setHgrow(platformHealthCard, Priority.ALWAYS);

        predictiveCard.setMinWidth(0);
        topPerformanceCard.setMinWidth(0);
        platformHealthCard.setMinWidth(0);

        predictiveCard.setPrefWidth(360);
        topPerformanceCard.setPrefWidth(430);
        platformHealthCard.setPrefWidth(350);

        insightSection.getChildren().addAll(
                predictiveCard,
                topPerformanceCard,
                platformHealthCard
        );

        page.getChildren().addAll(
                header,
                filterBar,

                overviewTitle,
                metricsGrid,

                revenueTitle,
                revenueSection,

                growthTitle,
                growthSection,

                conversionTitle,
                conversionSection,

                activityTitle,
                activitySection,

                insightTitle,
                insightSection
        );

        setScrollContent(page);
    }

    // =========================================================
    // FILTER BAR
    // =========================================================

    private HBox createFilterBar() {

        HBox bar = new HBox(10);

        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setPadding(new Insets(15));

        bar.setStyle(
                TravelerDashboard.cardStyle()
        );

        Label label = TravelerDashboard.label(
                "Analytics Period:",
                12,
                TravelerDashboard.MUTED,
                true
        );

        Button sevenDays = createPeriodButton("7 Days");
        Button thirtyDays = createPeriodButton("30 Days");
        Button threeMonths = createPeriodButton("3 Months");
        Button oneYear = createPeriodButton("1 Year");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Circle statusDot = new Circle(4);
        statusDot.setStyle(
                "-fx-fill:" + TravelerDashboard.GREEN_BRIGHT + ";"
        );

        Label live = TravelerDashboard.label(
                "Live analytics",
                11,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        Label updated = TravelerDashboard.label(
                "Last sync: Just now",
                11,
                TravelerDashboard.MUTED,
                false
        );

        bar.getChildren().addAll(
                label,
                sevenDays,
                thirtyDays,
                threeMonths,
                oneYear,
                spacer,
                statusDot,
                live,
                updated
        );

        return bar;
    }

    private Button createPeriodButton(String period) {

        Button button;

        if (period.equals(selectedPeriod)) {
            button = TravelerDashboard.primaryButton(period);
        } else {
            button = TravelerDashboard.outlineButton(period);
        }

        button.setOnAction(e -> {
            selectedPeriod = period;
            buildAnalytics();
        });

        return button;
    }

    // =========================================================
    // ADVANCED KPI CARD
    // =========================================================

    private VBox advancedMetricCard(
            String icon,
            String title,
            String value,
            String trend,
            String detail,
            String accent,
            boolean positive
    ) {

        VBox card = new VBox(11);

        card.setPadding(new Insets(18));
        card.setPrefHeight(165);

        card.setStyle(
                TravelerDashboard.cardStyle()
        );

        HBox top = new HBox();

        top.setAlignment(Pos.CENTER_LEFT);

        StackPane iconBox = new StackPane();

        iconBox.setPrefSize(40, 40);
        iconBox.setStyle(
                "-fx-background-color:" + TravelerDashboard.CARD_2 + ";" +
                "-fx-background-radius:12;"
        );

        Label iconLabel = TravelerDashboard.label(
                icon,
                18,
                accent,
                true
        );

        iconBox.getChildren().add(iconLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label titleLabel = TravelerDashboard.label(
                title,
                10,
                TravelerDashboard.MUTED,
                true
        );

        top.getChildren().addAll(
                iconBox,
                spacer,
                titleLabel
        );

        Label valueLabel = TravelerDashboard.label(
                value,
                27,
                TravelerDashboard.WHITE,
                true
        );

        HBox trendRow = new HBox(7);
        trendRow.setAlignment(Pos.CENTER_LEFT);

        Label trendLabel = TravelerDashboard.label(
                (positive ? "↑ " : "↓ ") + trend,
                11,
                positive
                        ? TravelerDashboard.GREEN_BRIGHT
                        : TravelerDashboard.ORANGE_LIGHT,
                true
        );

        Label detailLabel = TravelerDashboard.label(
                detail,
                10,
                TravelerDashboard.MUTED,
                false
        );

        trendRow.getChildren().addAll(
                trendLabel,
                detailLabel
        );

        card.getChildren().addAll(
                top,
                valueLabel,
                trendRow
        );

        return card;
    }

    // =========================================================
    // REVENUE TREND - REAL AREA CHART
    // =========================================================

    private VBox createAdvancedRevenueTrendCard() {

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        HBox header = new HBox();

        header.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(4);

        titleBox.getChildren().addAll(
                TravelerDashboard.label(
                        "Revenue Performance Trend",
                        18,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Daily revenue pattern and platform growth momentum",
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        VBox statBox = new VBox(2);
        statBox.setAlignment(Pos.CENTER_RIGHT);

        statBox.getChildren().addAll(
                TravelerDashboard.label(
                        "₹8.46L",
                        20,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                ),
                TravelerDashboard.label(
                        "↑ 18.6% growth",
                        10,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                )
        );

        header.getChildren().addAll(
                titleBox,
                spacer,
                statBox
        );

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setTickLabelFill(
                javafx.scene.paint.Color.web(
                        TravelerDashboard.MUTED
                )
        );

        yAxis.setTickLabelFill(
                javafx.scene.paint.Color.web(
                        TravelerDashboard.MUTED
                )
        );

        xAxis.setStyle(
                "-fx-font-size:10px;"
        );

        yAxis.setStyle(
                "-fx-font-size:10px;"
        );

        AreaChart<String, Number> chart =
                new AreaChart<>(xAxis, yAxis);

        chart.setLegendVisible(false);
        chart.setCreateSymbols(true);
        chart.setAnimated(false);

        chart.setPrefHeight(270);
        chart.setMinHeight(270);

        chart.setStyle(
                "-fx-background-color:transparent;"
        );

        XYChart.Series<String, Number> series =
                new XYChart.Series<>();

        series.getData().add(
                new XYChart.Data<>("Aug 01", 52000)
        );
        series.getData().add(
                new XYChart.Data<>("Aug 05", 68000)
        );
        series.getData().add(
                new XYChart.Data<>("Aug 10", 61000)
        );
        series.getData().add(
                new XYChart.Data<>("Aug 15", 79000)
        );
        series.getData().add(
                new XYChart.Data<>("Aug 20", 87000)
        );
        series.getData().add(
                new XYChart.Data<>("Aug 25", 96000)
        );
        series.getData().add(
                new XYChart.Data<>("Today", 113000)
        );

        chart.getData().add(series);

        card.getChildren().addAll(
                header,
                chart
        );

        return card;
    }

    // =========================================================
    // REVENUE SOURCES
    // =========================================================

    private VBox createRevenueSourceCard() {

        VBox card = new VBox(16);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        card.getChildren().addAll(
                TravelerDashboard.label(
                        "Revenue Mix",
                        18,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Contribution by business channel",
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        card.getChildren().addAll(
                advancedSourceRow(
                        "Trip Bookings",
                        "₹5.42L",
                        64.1,
                        TravelerDashboard.GREEN_BRIGHT
                ),
                advancedSourceRow(
                        "Marketplace",
                        "₹1.78L",
                        21.1,
                        TravelerDashboard.ORANGE_LIGHT
                ),
                advancedSourceRow(
                        "Subscriptions",
                        "₹92K",
                        10.9,
                        TravelerDashboard.GREEN_BRIGHT
                ),
                advancedSourceRow(
                        "Other Fees",
                        "₹32K",
                        3.9,
                        TravelerDashboard.ORANGE_LIGHT
                )
        );

        return card;
    }

    private VBox advancedSourceRow(
            String title,
            String amount,
            double percentage,
            String accent
    ) {

        VBox box = new VBox(7);

        HBox top = new HBox();

        Label titleLabel = TravelerDashboard.label(
                title,
                12,
                TravelerDashboard.WHITE,
                true
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label amountLabel = TravelerDashboard.label(
                amount,
                12,
                accent,
                true
        );

        Label percentageLabel = TravelerDashboard.label(
                String.format("%.1f%%", percentage),
                10,
                TravelerDashboard.MUTED,
                false
        );

        top.getChildren().addAll(
                titleLabel,
                spacer,
                percentageLabel,
                amountLabel
        );

        StackPane progressTrack = new StackPane();

        progressTrack.setPrefHeight(7);
        progressTrack.setMaxWidth(Double.MAX_VALUE);

        progressTrack.setStyle(
                "-fx-background-color:" +
                        TravelerDashboard.CARD_2 + ";" +
                "-fx-background-radius:10;"
        );

        Region fill = new Region();

        fill.setPrefHeight(7);
        fill.setMaxWidth(Double.MAX_VALUE);

        fill.setStyle(
                "-fx-background-color:" + accent + ";" +
                "-fx-background-radius:10;"
        );

        StackPane.setAlignment(fill, Pos.CENTER_LEFT);

        fill.prefWidthProperty().bind(
                progressTrack.widthProperty()
                        .multiply(percentage / 100.0)
        );

        progressTrack.getChildren().add(fill);

        box.getChildren().addAll(
                top,
                progressTrack
        );

        return box;
    }

    // =========================================================
    // USER GROWTH CHART
    // =========================================================

    private VBox createUserGrowthChartCard() {

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        card.getChildren().addAll(
                TravelerDashboard.label(
                        "User Acquisition Growth",
                        18,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "New registrations compared across recent weeks",
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setStyle("-fx-font-size:10px;");
        yAxis.setStyle("-fx-font-size:10px;");

        xAxis.setTickLabelFill(
                javafx.scene.paint.Color.web(
                        TravelerDashboard.MUTED
                )
        );

        yAxis.setTickLabelFill(
                javafx.scene.paint.Color.web(
                        TravelerDashboard.MUTED
                )
        );

        LineChart<String, Number> chart =
                new LineChart<>(xAxis, yAxis);

        chart.setLegendVisible(false);
        chart.setCreateSymbols(true);
        chart.setAnimated(false);

        chart.setPrefHeight(270);

        XYChart.Series<String, Number> users =
                new XYChart.Series<>();

        users.getData().add(
                new XYChart.Data<>("Week 1", 482)
        );
        users.getData().add(
                new XYChart.Data<>("Week 2", 658)
        );
        users.getData().add(
                new XYChart.Data<>("Week 3", 794)
        );
        users.getData().add(
                new XYChart.Data<>("Week 4", 968)
        );
        users.getData().add(
                new XYChart.Data<>("Week 5", 1142)
        );

        chart.getData().add(users);

        card.getChildren().add(chart);

        return card;
    }

    // =========================================================
    // ROLE DISTRIBUTION - DONUT STYLE
    // =========================================================

    private VBox createRoleDistributionCard() {

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        card.getChildren().addAll(
                TravelerDashboard.label(
                        "User Distribution",
                        18,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Current platform composition",
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        PieChart pieChart = new PieChart(
                FXCollections.observableArrayList(
                        new PieChart.Data("Travelers", 85.2),
                        new PieChart.Data("Organizers", 4.9),
                        new PieChart.Data("Partners", 5.6),
                        new PieChart.Data("Brands", 4.3)
                )
        );

        pieChart.setLegendVisible(false);
        pieChart.setLabelsVisible(false);
        pieChart.setAnimated(false);

        pieChart.setPrefHeight(175);

        StackPane donutContainer = new StackPane();

        Circle center = new Circle(48);

        center.setStyle(
                "-fx-fill:" + TravelerDashboard.BG + ";"
        );

        VBox centerText = new VBox(2);
        centerText.setAlignment(Pos.CENTER);

        centerText.getChildren().addAll(
                TravelerDashboard.label(
                        "12.8K",
                        19,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Users",
                        10,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        donutContainer.getChildren().addAll(
                pieChart,
                center,
                centerText
        );

        VBox roles = new VBox(8);

        roles.getChildren().addAll(
                roleLegend("Travelers", "10,942", "85.2%"),
                roleLegend("Organizers", "628", "4.9%"),
                roleLegend("Partners", "716", "5.6%"),
                roleLegend("Brands", "554", "4.3%")
        );

        card.getChildren().addAll(
                donutContainer,
                roles
        );

        return card;
    }

    private HBox roleLegend(
            String role,
            String count,
            String percentage
    ) {

        HBox row = new HBox(8);

        row.setAlignment(Pos.CENTER_LEFT);

        Circle dot = new Circle(4);

        dot.setStyle(
                "-fx-fill:" + TravelerDashboard.GREEN_BRIGHT + ";"
        );

        Label roleLabel = TravelerDashboard.label(
                role,
                11,
                TravelerDashboard.WHITE,
                false
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label percentageLabel = TravelerDashboard.label(
                percentage,
                10,
                TravelerDashboard.MUTED,
                false
        );

        Label countLabel = TravelerDashboard.label(
                count,
                11,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        row.getChildren().addAll(
                dot,
                roleLabel,
                spacer,
                percentageLabel,
                countLabel
        );

        return row;
    }

    // =========================================================
    // CONVERSION FUNNEL
    // =========================================================

    private VBox createConversionFunnelCard() {

        VBox card = new VBox(14);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        card.getChildren().addAll(
                TravelerDashboard.label(
                        "Booking Conversion Funnel",
                        18,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Understand where users drop before completing a booking",
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        card.getChildren().addAll(
                funnelRow("Trip Discovery", "25,140", 100),
                funnelRow("Trip Details Viewed", "14,892", 78),
                funnelRow("Booking Started", "4,628", 52),
                funnelRow("Payment Initiated", "2,518", 34),
                funnelRow("Booking Completed", "1,964", 26)
        );

        return card;
    }

    private VBox funnelRow(
            String stage,
            String count,
            double widthPercent
    ) {

        VBox box = new VBox(5);

        HBox textRow = new HBox();

        Label stageLabel = TravelerDashboard.label(
                stage,
                11,
                TravelerDashboard.WHITE,
                true
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label countLabel = TravelerDashboard.label(
                count,
                11,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        textRow.getChildren().addAll(
                stageLabel,
                spacer,
                countLabel
        );

        StackPane track = new StackPane();

        track.setPrefHeight(18);
        track.setMaxWidth(Double.MAX_VALUE);

        track.setStyle(
                "-fx-background-color:" +
                        TravelerDashboard.CARD_2 + ";" +
                "-fx-background-radius:8;"
        );

        Region fill = new Region();

        fill.setPrefHeight(18);

        fill.prefWidthProperty().bind(
                track.widthProperty()
                        .multiply(widthPercent / 100.0)
        );

        fill.setStyle(
                "-fx-background-color:" +
                        TravelerDashboard.GREEN_BRIGHT + ";" +
                "-fx-background-radius:8;"
        );

        StackPane.setAlignment(fill, Pos.CENTER_LEFT);

        track.getChildren().add(fill);

        box.getChildren().addAll(
                textRow,
                track
        );

        return box;
    }

    // =========================================================
    // OPERATIONAL INTELLIGENCE
    // =========================================================

    private VBox createOperationalIntelligenceCard() {

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        card.getChildren().add(
                TravelerDashboard.label(
                        "Operational Intelligence",
                        18,
                        TravelerDashboard.WHITE,
                        true
                )
        );

        card.getChildren().addAll(
                operationalRow(
                        "Payment Success Rate",
                        "98.7%",
                        "+0.8%",
                        TravelerDashboard.GREEN_BRIGHT
                ),
                operationalRow(
                        "Trip Completion Rate",
                        "63.5%",
                        "+4.2%",
                        TravelerDashboard.GREEN_BRIGHT
                ),
                operationalRow(
                        "Avg Support Resolution",
                        "4.2 hrs",
                        "↓ 18 min",
                        TravelerDashboard.GREEN_BRIGHT
                ),
                operationalRow(
                        "Cancellation Rate",
                        "3.8%",
                        "↓ 0.6%",
                        TravelerDashboard.GREEN_BRIGHT
                )
        );

        return card;
    }

    private VBox operationalRow(
            String title,
            String value,
            String change,
            String accent
    ) {

        VBox box = new VBox(5);

        HBox top = new HBox();

        Label titleLabel = TravelerDashboard.label(
                title,
                11,
                TravelerDashboard.MUTED,
                false
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label valueLabel = TravelerDashboard.label(
                value,
                15,
                TravelerDashboard.WHITE,
                true
        );

        top.getChildren().addAll(
                titleLabel,
                spacer,
                valueLabel
        );

        Label changeLabel = TravelerDashboard.label(
                change + " from previous period",
                10,
                accent,
                true
        );

        box.getChildren().addAll(
                top,
                changeLabel
        );

        return box;
    }

    // =========================================================
    // ACTIVITY CHART
    // =========================================================

    private VBox createActivityChartCard() {

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        card.getChildren().addAll(
                TravelerDashboard.label(
                        "Daily User Activity",
                        18,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Sessions and engagement pattern throughout the week",
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();

        LineChart<String, Number> chart =
                new LineChart<>(xAxis, yAxis);

        chart.setAnimated(false);
        chart.setLegendVisible(false);
        chart.setCreateSymbols(true);
        chart.setPrefHeight(260);

        XYChart.Series<String, Number> series =
                new XYChart.Series<>();

        series.getData().add(
                new XYChart.Data<>("Mon", 4200)
        );
        series.getData().add(
                new XYChart.Data<>("Tue", 5100)
        );
        series.getData().add(
                new XYChart.Data<>("Wed", 4700)
        );
        series.getData().add(
                new XYChart.Data<>("Thu", 6300)
        );
        series.getData().add(
                new XYChart.Data<>("Fri", 8100)
        );
        series.getData().add(
                new XYChart.Data<>("Sat", 10200)
        );
        series.getData().add(
                new XYChart.Data<>("Sun", 9300)
        );

        chart.getData().add(series);

        card.getChildren().add(chart);

        return card;
    }

    // =========================================================
    // PEAK ACTIVITY HEATMAP
    // =========================================================

    private VBox createPeakActivityCard() {

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        card.getChildren().addAll(
                TravelerDashboard.label(
                        "Demand Heatmap",
                        18,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Peak activity windows",
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        GridPane heatmap = new GridPane();

        heatmap.setHgap(7);
        heatmap.setVgap(7);

        String[] days = {
                "M", "T", "W", "T", "F", "S", "S"
        };

        String[] times = {
                "9AM", "12PM", "3PM", "6PM", "9PM"
        };

        for (int col = 0; col < days.length; col++) {

            Label day = TravelerDashboard.label(
                    days[col],
                    9,
                    TravelerDashboard.MUTED,
                    true
            );

            day.setAlignment(Pos.CENTER);
            day.setPrefWidth(28);

            heatmap.add(day, col + 1, 0);
        }

        int[][] activity = {
                {35, 48, 55, 62, 42, 72, 68},
                {42, 58, 63, 71, 66, 88, 84},
                {38, 52, 68, 76, 72, 94, 90},
                {28, 46, 61, 82, 78, 96, 92},
                {20, 35, 48, 70, 85, 98, 95}
        };

        for (int row = 0; row < times.length; row++) {

            Label time = TravelerDashboard.label(
                    times[row],
                    9,
                    TravelerDashboard.MUTED,
                    false
            );

            heatmap.add(time, 0, row + 1);

            for (int col = 0; col < days.length; col++) {

                Rectangle cell = new Rectangle(28, 22);

                int value = activity[row][col];

                String opacity =
                        String.format("%.2f",
                                Math.max(0.18,
                                        value / 100.0)
                        );

                cell.setStyle(
                        "-fx-fill:" +
                                TravelerDashboard.GREEN_BRIGHT +
                                opacity + ";"
                );

                Tooltip.install(
                        cell,
                        new Tooltip(
                                times[row] + " • " +
                                days[col] + " : " +
                                value + "% activity"
                        )
                );

                heatmap.add(
                        cell,
                        col + 1,
                        row + 1
                );
            }
        }

        VBox peakBox = new VBox(4);

        peakBox.setPadding(
                new Insets(10, 0, 0, 0)
        );

        peakBox.getChildren().addAll(
                TravelerDashboard.label(
                        "Peak Window",
                        10,
                        TravelerDashboard.MUTED,
                        true
                ),
                TravelerDashboard.label(
                        "Saturday • 6PM – 9PM",
                        14,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                )
        );

        card.getChildren().addAll(
                heatmap,
                peakBox
        );

        return card;
    }

    // =========================================================
    // PREDICTIVE INSIGHTS
    // =========================================================

    private VBox createPredictiveInsightsCard() {

        VBox card = new VBox(13);

        card.setPadding(new Insets(20));

        card.setStyle(
                TravelerDashboard.cardStyle()
        );

        card.getChildren().addAll(
                TravelerDashboard.label(
                        "Growth Forecast",
                        18,
                        TravelerDashboard.WHITE,
                        true
                ),
                TravelerDashboard.label(
                        "Data-driven next period estimates",
                        11,
                        TravelerDashboard.MUTED,
                        false
                )
        );

        card.getChildren().addAll(
                predictionRow(
                        "Revenue Forecast",
                        "₹9.72L",
                        "↑ Expected +14.8%"
                ),
                predictionRow(
                        "Expected Bookings",
                        "2,210",
                        "↑ High demand expected"
                ),
                predictionRow(
                        "New Users Forecast",
                        "3,840",
                        "↑ Acquisition momentum"
                )
        );

        VBox anomaly = new VBox(5);

        anomaly.setPadding(new Insets(10));

        anomaly.setStyle(
                "-fx-background-color:" +
                        TravelerDashboard.CARD_2 + ";" +
                "-fx-background-radius:10;"
        );

        anomaly.getChildren().addAll(
                TravelerDashboard.label(
                        "⚡ Anomaly Detection",
                        10,
                        TravelerDashboard.ORANGE_LIGHT,
                        true
                ),
                TravelerDashboard.label(
                        "Marketplace demand is 22% above normal baseline.",
                        10,
                        TravelerDashboard.WHITE,
                        false
                )
        );

        card.getChildren().add(anomaly);

        return card;
    }

    private HBox predictionRow(
            String title,
            String value,
            String trend
    ) {

        HBox row = new HBox();

        row.setAlignment(Pos.CENTER_LEFT);

        VBox left = new VBox(3);

        left.getChildren().addAll(
                TravelerDashboard.label(
                        title,
                        11,
                        TravelerDashboard.MUTED,
                        false
                ),
                TravelerDashboard.label(
                        value,
                        17,
                        TravelerDashboard.WHITE,
                        true
                )
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label trendLabel = TravelerDashboard.label(
                trend,
                9,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        row.getChildren().addAll(
                left,
                spacer,
                trendLabel
        );

        return row;
    }

    // =========================================================
    // TOP PERFORMANCE
    // =========================================================

    private VBox createTopActivityCard() {

        VBox card = new VBox(12);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        card.getChildren().add(
                TravelerDashboard.label(
                        "Top Performing Areas",
                        18,
                        TravelerDashboard.WHITE,
                        true
                )
        );

        card.getChildren().addAll(
                insightRow(
                        "🏆",
                        "Most Popular Trip",
                        "Rajmachi Night Trek",
                        "286 bookings"
                ),
                insightRow(
                        "🛍",
                        "Top Marketplace",
                        "Trekking Equipment",
                        "₹78.4K"
                ),
                insightRow(
                        "🧭",
                        "Top Organizer",
                        "Explore Maharashtra",
                        "18 trips"
                ),
                insightRow(
                        "🏷",
                        "Top Campaign",
                        "Adventure Ready 2026",
                        "24.8K reach"
                )
        );

        return card;
    }

    // =========================================================
    // PLATFORM HEALTH
    // =========================================================

    private VBox createPlatformHealthCard() {

        VBox card = new VBox(13);

        card.setPadding(new Insets(20));
        card.setStyle(TravelerDashboard.cardStyle());

        card.getChildren().add(
                TravelerDashboard.label(
                        "Platform Health",
                        18,
                        TravelerDashboard.WHITE,
                        true
                )
        );

        card.getChildren().addAll(
                healthRow(
                        "Core Platform",
                        "99.99% Uptime",
                        TravelerDashboard.GREEN_BRIGHT
                ),
                healthRow(
                        "Booking Engine",
                        "Operational",
                        TravelerDashboard.GREEN_BRIGHT
                ),
                healthRow(
                        "Payment Processing",
                        "98.7% Success",
                        TravelerDashboard.GREEN_BRIGHT
                ),
                healthRow(
                        "Support Queue",
                        "14 Open",
                        TravelerDashboard.ORANGE_LIGHT
                )
        );

        VBox scoreBox = new VBox(3);

        scoreBox.setPadding(
                new Insets(10, 0, 0, 0)
        );

        scoreBox.getChildren().addAll(
                TravelerDashboard.label(
                        "Overall Platform Score",
                        10,
                        TravelerDashboard.MUTED,
                        true
                ),
                TravelerDashboard.label(
                        "96 / 100  Excellent",
                        17,
                        TravelerDashboard.GREEN_BRIGHT,
                        true
                )
        );

        card.getChildren().add(scoreBox);

        return card;
    }

    // =========================================================
    // INSIGHT ROW
    // =========================================================

    private HBox insightRow(
            String icon,
            String title,
            String mainValue,
            String detail
    ) {

        HBox row = new HBox(10);

        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(6, 0, 6, 0));

        Label iconLabel = TravelerDashboard.label(
                icon,
                17,
                TravelerDashboard.GREEN_BRIGHT,
                true
        );

        VBox text = new VBox(3);

        text.getChildren().addAll(
                TravelerDashboard.label(
                        title,
                        9,
                        TravelerDashboard.MUTED,
                        true
                ),
                TravelerDashboard.label(
                        mainValue,
                        12,
                        TravelerDashboard.WHITE,
                        true
                )
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label detailLabel = TravelerDashboard.label(
                detail,
                9,
                TravelerDashboard.ORANGE_LIGHT,
                true
        );

        row.getChildren().addAll(
                iconLabel,
                text,
                spacer,
                detailLabel
        );

        return row;
    }

    // =========================================================
    // HEALTH ROW
    // =========================================================

    private HBox healthRow(
            String title,
            String status,
            String color
    ) {

        HBox row = new HBox();

        row.setAlignment(Pos.CENTER_LEFT);

        Label titleLabel = TravelerDashboard.label(
                title,
                11,
                TravelerDashboard.WHITE,
                false
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label statusLabel = TravelerDashboard.label(
                "● " + status,
                10,
                color,
                true
        );

        row.getChildren().addAll(
                titleLabel,
                spacer,
                statusLabel
        );

        return row;
    }

    // =========================================================
    // GRID HELPERS
    // =========================================================

    private GridPane createFourColumnGrid() {

        GridPane grid = new GridPane();

        grid.setHgap(16);
        grid.setVgap(16);

        for (int i = 0; i < 4; i++) {

            ColumnConstraints column =
                    new ColumnConstraints();

            column.setPercentWidth(25);
            column.setHgrow(Priority.ALWAYS);

            grid.getColumnConstraints().add(column);
        }

        return grid;
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void navigate(String key) {

        if (Login.homeStage == null) {
            return;
        }

        switch (key) {

            case "Dashboard" ->
                    Login.homeStage.setScene(
                            new AdminDashboard()
                                    .getAdminDashboardScene(
                                            () -> Login.homeStage.setScene(scene)
                                    )
                    );

        /*    case "Users" ->
                    Login.homeStage.setScene(
                            new AdminUserManagementView()
                                    .getAdminUserManagementViewScene(
                                            () -> Login.homeStage.setScene(scene)
                                    )
                    );
                    */

            case "Payments" ->
                    Login.homeStage.setScene(
                            new AdminPaymentManagementView()
                                    .getAdminPaymentManagementViewScene(
                                            () -> Login.homeStage.setScene(scene)
                                    )
                    );

            case "" ->
                    Login.homeStage.setScene(
                            new AdminTravelerChatManagementView()
                                    .getAdminTravelerChatControlScene(
                                            () -> Login.homeStage.setScene(scene)
                                    )
                    );

            case "Disputes" ->
                    Login.homeStage.setScene(
                            new AdminSupportManagementView()
                                    .getAdminSupportManagementViewScene(
                                            () -> Login.homeStage.setScene(scene)
                                    )
                    );

            case "Analytics" -> {
                // Already on analytics page
            }

            case "Notifications" ->
                    Login.homeStage.setScene(
                            new AdminNotificationView()
                                    .getAdminNotificationViewScene(
                                            () -> Login.homeStage.setScene(scene)
                                    )
                    );

            case "Profile" ->
                    Login.homeStage.setScene(
                            new AdminProfileView()
                                    .getAdminProfileViewScene(
                                            () -> Login.homeStage.setScene(scene)
                                    )
                    );

            case "Logout" ->
                    Login.homeStage.close();

            default -> {
            }
        }
    }

    // =========================================================
    // SCROLL CONTENT
    // =========================================================

    private void setScrollContent(VBox content) {

        ScrollPane scroll = new ScrollPane(content);

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setPannable(true);

        scroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        contentRoot.setCenter(scroll);
    }
}