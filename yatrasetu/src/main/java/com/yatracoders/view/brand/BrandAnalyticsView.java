package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class BrandAnalyticsView extends VBox {

    private final BrandDashboard dashboard;

    // =========================================================
    // COLORS
    // =========================================================

    private static final String BG = BrandDashboard.BG;
    private static final String CARD = BrandDashboard.CARD;
    private static final String CARD_2 = BrandDashboard.CARD_2;
    private static final String BORDER = BrandDashboard.BORDER;

    private static final String GREEN = BrandDashboard.GREEN;
    private static final String ORANGE = BrandDashboard.ORANGE;
    private static final String WHITE = BrandDashboard.WHITE;
    private static final String MUTED = BrandDashboard.MUTED;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public BrandAnalyticsView(
            BrandDashboard dashboard
    ) {

        this.dashboard = dashboard;

        setSpacing(18);

        setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );

        buildUI();
    }

    // =========================================================
    // BUILD UI
    // =========================================================

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header =
                BrandDashboard.sectionTitle(
                        "Brand Analytics",
                        "Track products, sponsorships, campaigns, earnings and business performance."
                );

        // =====================================================
        // METRIC CARDS
        // =====================================================

        HBox metrics =
                new HBox(14);

        metrics.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox earnings =
                BrandDashboard.statCard(
                        "TOTAL EARNINGS",
                        "₹1,84,500",
                        "+18.4% this month"
                );

        VBox campaigns =
                BrandDashboard.statCard(
                        "TOTAL CAMPAIGNS",
                        "42",
                        "+6 completed this month"
                );

        VBox organizers =
                BrandDashboard.statCard(
                        "ORGANIZERS",
                        "18",
                        "12 active partnerships"
                );

        VBox brands =
                BrandDashboard.statCard(
                        "PARTNERS",
                        "9",
                        "5 active collaborations"
                );

        metrics.getChildren().addAll(
                earnings,
                campaigns,
                organizers,
                brands
        );

        // =====================================================
        // ROW 1
        // EARNINGS + PROJECT PERFORMANCE
        // =====================================================

        HBox rowOne =
                new HBox(18);

        rowOne.setAlignment(
                Pos.TOP_LEFT
        );

        VBox earningsCard =
                createEarningsChart();

        VBox projectCard =
                createProjectChart();

        HBox.setHgrow(
                earningsCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                projectCard,
                Priority.ALWAYS
        );

        rowOne.getChildren().addAll(
                earningsCard,
                projectCard
        );

        // =====================================================
        // ROW 2
        // SERVICES + CONVERSION
        // =====================================================

        HBox rowTwo =
                new HBox(18);

        rowTwo.setAlignment(
                Pos.TOP_LEFT
        );

        VBox serviceCard =
                createTopServices();

        VBox conversionCard =
                createClientConversion();

        HBox.setHgrow(
                serviceCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                conversionCard,
                Priority.ALWAYS
        );

        rowTwo.getChildren().addAll(
                serviceCard,
                conversionCard
        );

        // =====================================================
        // ROW 3
        // INSIGHTS + CATEGORY MIX
        // =====================================================

        HBox rowThree =
                new HBox(18);

        rowThree.setAlignment(
                Pos.TOP_LEFT
        );

        VBox insightsCard =
                createPartnerInsights();

        VBox categoryCard =
                createCategoryMix();

        HBox.setHgrow(
                insightsCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                categoryCard,
                Priority.ALWAYS
        );

        rowThree.getChildren().addAll(
                insightsCard,
                categoryCard
        );

        // =====================================================
        // RECENT PERFORMANCE
        // =====================================================

        VBox recentPerformance =
                createRecentPerformance();

        // =====================================================
        // ADD ALL
        // =====================================================

        getChildren().addAll(
                header,
                metrics,
                rowOne,
                rowTwo,
                rowThree,
                recentPerformance
        );
    }

    // =========================================================
    // EARNINGS CHART
    // =========================================================

    private VBox createEarningsChart() {

        VBox box =
                BrandDashboard.card();

        Label title =
                BrandDashboard.label(
                        "Earnings Overview",
                        17,
                        WHITE,
                        true
                );

        Label subtitle =
                BrandDashboard.label(
                        "Monthly earnings generated from your products.",
                        11,
                        MUTED,
                        false
                );

        CategoryAxis xAxis =
                new CategoryAxis();

        NumberAxis yAxis =
                new NumberAxis();

        xAxis.setLabel(
                "Month"
        );

        yAxis.setLabel(
                "Earnings"
        );

        LineChart<String, Number> chart =
                new LineChart<>(
                        xAxis,
                        yAxis
                );

        chart.setLegendVisible(
                false
        );

        chart.setAnimated(
                false
        );

        chart.setPrefHeight(
                260
        );

        chart.setCreateSymbols(
                true
        );

        XYChart.Series<String, Number> series =
                new XYChart.Series<>();

        series.getData().addAll(
                new XYChart.Data<>("Jan", 18000),
                new XYChart.Data<>("Feb", 24500),
                new XYChart.Data<>("Mar", 21000),
                new XYChart.Data<>("Apr", 32000),
                new XYChart.Data<>("May", 41000),
                new XYChart.Data<>("Jun", 38000),
                new XYChart.Data<>("Jul", 50500)
        );

        chart.getData().add(
                series
        );

        styleChart(
                chart
        );

        box.getChildren().addAll(
                title,
                subtitle,
                chart
        );

        return box;
    }

    // =========================================================
    // PROJECT PERFORMANCE
    // =========================================================

    private VBox createProjectChart() {

        VBox box =
                BrandDashboard.card();

        Label title =
                BrandDashboard.label(
                        "Project Performance",
                        17,
                        WHITE,
                        true
                );

        Label subtitle =
                BrandDashboard.label(
                        "Completed campaigns across the last seven months.",
                        11,
                        MUTED,
                        false
                );

        CategoryAxis xAxis =
                new CategoryAxis();

        NumberAxis yAxis =
                new NumberAxis();

        xAxis.setLabel(
                "Month"
        );

        yAxis.setLabel(
                "Projects"
        );

        BarChart<String, Number> chart =
                new BarChart<>(
                        xAxis,
                        yAxis
                );

        chart.setLegendVisible(
                false
        );

        chart.setAnimated(
                false
        );

        chart.setPrefHeight(
                260
        );

        XYChart.Series<String, Number> series =
                new XYChart.Series<>();

        series.getData().addAll(
                new XYChart.Data<>("Jan", 4),
                new XYChart.Data<>("Feb", 6),
                new XYChart.Data<>("Mar", 5),
                new XYChart.Data<>("Apr", 8),
                new XYChart.Data<>("May", 11),
                new XYChart.Data<>("Jun", 9),
                new XYChart.Data<>("Jul", 14)
        );

        chart.getData().add(
                series
        );

        styleChart(
                chart
        );

        box.getChildren().addAll(
                title,
                subtitle,
                chart
        );

        return box;
    }

    // =========================================================
    // TOP SERVICES
    // =========================================================

    private VBox createTopServices() {

        VBox box =
                BrandDashboard.card();

        Label title =
                BrandDashboard.label(
                        "Top Performing Services",
                        17,
                        WHITE,
                        true
                );

        Label subtitle =
                BrandDashboard.label(
                        "Services generating the highest project demand.",
                        11,
                        MUTED,
                        false
                );

        box.getChildren().addAll(
                title,
                subtitle
        );

        box.getChildren().add(
                serviceRow(
                        "Photography",
                        "₹68,000",
                        0.88
                )
        );

        box.getChildren().add(
                serviceRow(
                        "Travel Guide",
                        "₹45,500",
                        0.70
                )
        );

        box.getChildren().add(
                serviceRow(
                        "Video Production",
                        "₹38,000",
                        0.60
                )
        );

        box.getChildren().add(
                serviceRow(
                        "Trip Planning",
                        "₹21,500",
                        0.45
                )
        );

        return box;
    }

    // =========================================================
    // SERVICE ROW
    // =========================================================

    private VBox serviceRow(
            String service,
            String amount,
            double progress
    ) {

        VBox row =
                new VBox(7);

        HBox top =
                new HBox();

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label serviceLabel =
                BrandDashboard.label(
                        service,
                        12,
                        WHITE,
                        true
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label amountLabel =
                BrandDashboard.label(
                        amount,
                        11,
                        GREEN,
                        true
                );

        top.getChildren().addAll(
                serviceLabel,
                spacer,
                amountLabel
        );

        ProgressBar progressBar =
                new ProgressBar(
                        progress
                );

        progressBar.setMaxWidth(
                Double.MAX_VALUE
        );

        progressBar.setPrefHeight(
                8
        );

        progressBar.setStyle(
                "-fx-accent:" +
                ORANGE +
                ";"
        );

        row.getChildren().addAll(
                top,
                progressBar
        );

        return row;
    }

    // =========================================================
    // CLIENT CONVERSION
    // =========================================================

    private VBox createClientConversion() {

        VBox box =
                BrandDashboard.card();

        Label title =
                BrandDashboard.label(
                        "Client Conversion",
                        17,
                        WHITE,
                        true
                );

        Label subtitle =
                BrandDashboard.label(
                        "How inquiries convert into completed campaigns.",
                        11,
                        MUTED,
                        false
                );

        box.getChildren().addAll(
                title,
                subtitle
        );

        box.getChildren().add(
                conversionRow(
                        "Service Views",
                        "1,240"
                )
        );

        box.getChildren().add(
                conversionRow(
                        "Service Inquiries",
                        "386"
                )
        );

        box.getChildren().add(
                conversionRow(
                        "Proposals Sent",
                        "214"
                )
        );

        box.getChildren().add(
                conversionRow(
                        "Projects Confirmed",
                        "96"
                )
        );

        box.getChildren().add(
                conversionRow(
                        "Projects Completed",
                        "78"
                )
        );

        return box;
    }

    // =========================================================
    // CONVERSION ROW
    // =========================================================

    private HBox conversionRow(
            String title,
            String value
    ) {

        HBox row =
                new HBox(10);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(
                        9,
                        0,
                        9,
                        0
                )
        );

        Label titleLabel =
                BrandDashboard.label(
                        title,
                        12,
                        MUTED,
                        false
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label valueLabel =
                BrandDashboard.label(
                        value,
                        14,
                        WHITE,
                        true
                );

        row.getChildren().addAll(
                titleLabel,
                spacer,
                valueLabel
        );

        return row;
    }

    // =========================================================
    // PARTNER INSIGHTS
    // =========================================================

    private VBox createPartnerInsights() {

        VBox box =
                BrandDashboard.card();

        Label title =
                BrandDashboard.label(
                        "Partner Insights",
                        17,
                        WHITE,
                        true
                );

        Label subtitle =
                BrandDashboard.label(
                        "Overview of your organizer and brand relationships.",
                        11,
                        MUTED,
                        false
                );

        box.getChildren().addAll(
                title,
                subtitle
        );

        box.getChildren().add(
                insightRow(
                        "Active Organizers",
                        "12"
                )
        );

        box.getChildren().add(
                insightRow(
                        "Active Brands",
                        "5"
                )
        );

        box.getChildren().add(
                insightRow(
                        "Pending Requests",
                        "7"
                )
        );

        box.getChildren().add(
                insightRow(
                        "Completed Collaborations",
                        "31"
                )
        );

        box.getChildren().add(
                insightRow(
                        "Repeat Clients",
                        "64%"
                )
        );

        return box;
    }

    // =========================================================
    // INSIGHT ROW
    // =========================================================

    private HBox insightRow(
            String title,
            String value
    ) {

        HBox row =
                new HBox();

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        Label titleLabel =
                BrandDashboard.label(
                        title,
                        12,
                        MUTED,
                        false
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label valueLabel =
                BrandDashboard.label(
                        value,
                        14,
                        GREEN,
                        true
                );

        row.getChildren().addAll(
                titleLabel,
                spacer,
                valueLabel
        );

        return row;
    }

    // =========================================================
    // CATEGORY MIX
    // =========================================================

    private VBox createCategoryMix() {

        VBox box =
                BrandDashboard.card();

        Label title =
                BrandDashboard.label(
                        "Service Category Mix",
                        17,
                        WHITE,
                        true
                );

        Label subtitle =
                BrandDashboard.label(
                        "Distribution of your completed project categories.",
                        11,
                        MUTED,
                        false
                );

        PieChart chart =
                new PieChart();

        chart.setLegendVisible(
                true
        );

        chart.setLabelsVisible(
                true
        );

        chart.setStartAngle(
                90
        );

        chart.setPrefHeight(
                270
        );

        ObservableList<PieChart.Data> data =
                FXCollections.observableArrayList(
                        new PieChart.Data(
                                "Photography",
                                35
                        ),
                        new PieChart.Data(
                                "Guiding",
                                25
                        ),
                        new PieChart.Data(
                                "Video",
                                20
                        ),
                        new PieChart.Data(
                                "Planning",
                                12
                        ),
                        new PieChart.Data(
                                "Other",
                                8
                        )
                );

        chart.setData(
                data
        );

        box.getChildren().addAll(
                title,
                subtitle,
                chart
        );

        return box;
    }

    // =========================================================
    // RECENT PERFORMANCE
    // =========================================================

    private VBox createRecentPerformance() {

        VBox box =
                BrandDashboard.card();

        Label title =
                BrandDashboard.label(
                        "Recent Performance",
                        17,
                        WHITE,
                        true
                );

        Label subtitle =
                BrandDashboard.label(
                        "Latest completed partner campaigns and earnings.",
                        11,
                        MUTED,
                        false
                );

        TableView<ProjectData> table =
                new TableView<>();

        table.setPrefHeight(
                300
        );

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        TableColumn<ProjectData, String> businessColumn =
                new TableColumn<>(
                        "Client"
                );

        businessColumn.setCellValueFactory(
                data ->
                        new javafx.beans.property.SimpleStringProperty(
                                data.getValue().business
                        )
        );

        TableColumn<ProjectData, String> serviceColumn =
                new TableColumn<>(
                        "Service"
                );

        serviceColumn.setCellValueFactory(
                data ->
                        new javafx.beans.property.SimpleStringProperty(
                                data.getValue().service
                        )
        );

        TableColumn<ProjectData, String> dateColumn =
                new TableColumn<>(
                        "Date"
                );

        dateColumn.setCellValueFactory(
                data ->
                        new javafx.beans.property.SimpleStringProperty(
                                data.getValue().date
                        )
        );

        TableColumn<ProjectData, String> amountColumn =
                new TableColumn<>(
                        "Amount"
                );

        amountColumn.setCellValueFactory(
                data ->
                        new javafx.beans.property.SimpleStringProperty(
                                data.getValue().amount
                        )
        );

        TableColumn<ProjectData, String> statusColumn =
                new TableColumn<>(
                        "Status"
                );

        statusColumn.setCellValueFactory(
                data ->
                        new javafx.beans.property.SimpleStringProperty(
                                data.getValue().status
                        )
        );

        table.getColumns().addAll(
                businessColumn,
                serviceColumn,
                dateColumn,
                amountColumn,
                statusColumn
        );

        ObservableList<ProjectData> rows =
                FXCollections.observableArrayList(

                        new ProjectData(
                                "Himalayan Trails",
                                "Photography",
                                "18 Jul 2026",
                                "₹18,000",
                                "Completed"
                        ),

                        new ProjectData(
                                "YatraSetu",
                                "Travel Guide",
                                "15 Jul 2026",
                                "₹12,500",
                                "Completed"
                        ),

                        new ProjectData(
                                "MountainPro",
                                "Video Production",
                                "12 Jul 2026",
                                "₹24,000",
                                "Completed"
                        ),

                        new ProjectData(
                                "Explore India",
                                "Trip Planning",
                                "09 Jul 2026",
                                "₹9,500",
                                "Completed"
                        ),

                        new ProjectData(
                                "GoHimalaya",
                                "Photography",
                                "05 Jul 2026",
                                "₹16,500",
                                "Completed"
                        )
                );

        table.setItems(
                rows
        );

        table.setStyle(
                "-fx-background-color:" +
                CARD_2 +
                ";" +
                "-fx-control-inner-background:" +
                CARD_2 +
                ";" +
                "-fx-table-cell-border-color:" +
                BORDER +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );

        box.getChildren().addAll(
                title,
                subtitle,
                table
        );

        return box;
    }

    // =========================================================
    // PROJECT DATA
    // =========================================================

    private static class ProjectData {

        private final String business;
        private final String service;
        private final String date;
        private final String amount;
        private final String status;

        private ProjectData(
                String business,
                String service,
                String date,
                String amount,
                String status
        ) {

            this.business = business;
            this.service = service;
            this.date = date;
            this.amount = amount;
            this.status = status;
        }
    }

    // =========================================================
    // CHART STYLE
    // =========================================================

    private void styleChart(
            Chart chart
    ) {

        chart.setStyle(
                "-fx-background-color:" +
                CARD +
                ";"
        );

        chart.lookupAll(
                ".chart-plot-background"
        ).forEach(
                node ->
                        node.setStyle(
                                "-fx-background-color:" +
                                CARD +
                                ";"
                        )
        );

        chart.lookupAll(
                ".chart-vertical-grid-lines"
        ).forEach(
                node ->
                        node.setStyle(
                                "-fx-stroke:" +
                                BORDER +
                                ";"
                        )
        );

        chart.lookupAll(
                ".chart-horizontal-grid-lines"
        ).forEach(
                node ->
                        node.setStyle(
                                "-fx-stroke:" +
                                BORDER +
                                ";"
                        )
        );
    }
}