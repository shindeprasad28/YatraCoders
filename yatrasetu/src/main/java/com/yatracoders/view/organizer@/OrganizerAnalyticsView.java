package com.yatracoders.view.organizer;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class OrganizerAnalyticsView {

    private final OrganizerNavigation navigation = new OrganizerNavigation();

    private Scene scene;
    private Runnable callBack;


    // =========================================================
    // METRIC CARD
    // =========================================================

    private VBox metricCard(
            String title,
            String value,
            String change,
            String note,
            String accent
    ) {

        VBox box =
                OrganizerDashboard.card();

        box.setPrefHeight(
                142
        );

        box.setMinWidth(
                190
        );

        HBox.setHgrow(
                box,
                Priority.ALWAYS
        );

        Label titleLabel =
                OrganizerDashboard.label(
                        title,
                        10,
                        OrganizerDashboard.MUTED,
                        true
                );

        Label valueLabel =
                OrganizerDashboard.label(
                        value,
                        27,
                        OrganizerDashboard.WHITE,
                        true
                );

        Label changeLabel =
                OrganizerDashboard.label(
                        change,
                        12,
                        accent,
                        true
                );

        Label noteLabel =
                OrganizerDashboard.label(
                        note,
                        11,
                        OrganizerDashboard.MUTED,
                        false
                );

        HBox bottom =
                new HBox(
                        6,
                        changeLabel,
                        noteLabel
                );

        box.getChildren().addAll(
                titleLabel,
                valueLabel,
                bottom
        );

        return box;
    }

    // =========================================================
    // CHART CARD
    // =========================================================

    private VBox chartCard(
            String title,
            String subtitle
    ) {

        VBox box =
                OrganizerDashboard.card();

        box.setPrefHeight(
                360
        );

        box.getChildren().add(
                OrganizerDashboard.sectionTitle(
                        title,
                        subtitle
                )
        );

        return box;
    }

    // =========================================================
    // REVENUE CHART
    // =========================================================

    private LineChart<String, Number>
    createRevenueChart() {

        CategoryAxis xAxis =
                new CategoryAxis();

        NumberAxis yAxis =
                new NumberAxis();

        xAxis.setLabel(
                "Month"
        );

        yAxis.setLabel(
                "Revenue (₹)"
        );

        yAxis.setForceZeroInRange(
                false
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

        chart.setCreateSymbols(
                true
        );

        chart.setPrefHeight(
                285
        );

        chart.setStyle(
                "-fx-background-color:transparent;"
        );

        XYChart.Series<String, Number>
                series =
                new XYChart.Series<>();

        series.getData().addAll(

                new XYChart.Data<>(
                        "Jan",
                        52000
                ),

                new XYChart.Data<>(
                        "Feb",
                        57500
                ),

                new XYChart.Data<>(
                        "Mar",
                        61000
                ),

                new XYChart.Data<>(
                        "Apr",
                        69000
                ),

                new XYChart.Data<>(
                        "May",
                        72000
                ),

                new XYChart.Data<>(
                        "Jun",
                        71300
                ),

                new XYChart.Data<>(
                        "Jul",
                        76800
                ),

                new XYChart.Data<>(
                        "Aug",
                        84500
                )
        );

        chart.getData().add(
                series
        );

        return chart;
    }

    // =========================================================
    // BOOKING CHART
    // =========================================================

    private BarChart<String, Number>
    createBookingChart() {

        CategoryAxis xAxis =
                new CategoryAxis();

        NumberAxis yAxis =
                new NumberAxis();

        xAxis.setLabel(
                "Month"
        );

        yAxis.setLabel(
                "Bookings"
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
                285
        );

        XYChart.Series<String, Number>
                series =
                new XYChart.Series<>();

        series.getData().addAll(

                new XYChart.Data<>(
                        "Jan",
                        92
                ),

                new XYChart.Data<>(
                        "Feb",
                        104
                ),

                new XYChart.Data<>(
                        "Mar",
                        118
                ),

                new XYChart.Data<>(
                        "Apr",
                        126
                ),

                new XYChart.Data<>(
                        "May",
                        139
                ),

                new XYChart.Data<>(
                        "Jun",
                        151
                ),

                new XYChart.Data<>(
                        "Jul",
                        165
                ),

                new XYChart.Data<>(
                        "Aug",
                        186
                )
        );

        chart.getData().add(
                series
        );

        return chart;
    }

    // =========================================================
    // PIE CHART
    // =========================================================

    private PieChart createPieChart() {

        ObservableList<PieChart.Data>
                data =
                FXCollections.observableArrayList(

                        new PieChart.Data(
                                "Adventure Treks",
                                42
                        ),

                        new PieChart.Data(
                                "Weekend Treks",
                                25
                        ),

                        new PieChart.Data(
                                "Custom Trips",
                                18
                        ),

                        new PieChart.Data(
                                "Tours",
                                15
                        )
                );

        PieChart chart =
                new PieChart(
                        data
                );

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

        return chart;
    }

    // =========================================================
    // TREK PERFORMANCE
    // =========================================================

    private VBox performanceRow(
            String name,
            String revenue,
            double progress
    ) {

        VBox row =
                new VBox(7);

        HBox top =
                new HBox();

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label nameLabel =
                OrganizerDashboard.label(
                        name,
                        13,
                        OrganizerDashboard.WHITE,
                        true
                );

        Label revenueLabel =
                OrganizerDashboard.label(
                        revenue,
                        12,
                        OrganizerDashboard.ORANGE_LIGHT,
                        true
                );

        HBox.setHgrow(
                nameLabel,
                Priority.ALWAYS
        );

        top.getChildren().addAll(
                nameLabel,
                revenueLabel
        );

        ProgressBar bar =
                new ProgressBar(
                        progress
                );

        bar.setMaxWidth(
                Double.MAX_VALUE
        );

        bar.setPrefHeight(
                8
        );

        bar.setStyle(
                "-fx-accent:" +
                OrganizerDashboard.ORANGE +
                ";" +
                "-fx-control-inner-background:" +
                OrganizerDashboard.CARD_2 +
                ";"
        );

        row.getChildren().addAll(
                top,
                bar
        );

        return row;
    }

    // =========================================================
    // FUNNEL
    // =========================================================

    private VBox funnelRow(
            String name,
            String value,
            double progress
    ) {

        VBox row =
                new VBox(6);

        HBox top =
                new HBox();

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label nameLabel =
                OrganizerDashboard.label(
                        name,
                        12,
                        OrganizerDashboard.WHITE,
                        true
                );

        Label valueLabel =
                OrganizerDashboard.label(
                        value,
                        12,
                        OrganizerDashboard.GREEN,
                        true
                );

        HBox.setHgrow(
                nameLabel,
                Priority.ALWAYS
        );

        top.getChildren().addAll(
                nameLabel,
                valueLabel
        );

        ProgressBar bar =
                new ProgressBar(
                        progress
                );

        bar.setMaxWidth(
                Double.MAX_VALUE
        );

        bar.setPrefHeight(
                8
        );

        bar.setStyle(
                "-fx-accent:" +
                OrganizerDashboard.GREEN +
                ";" +
                "-fx-control-inner-background:" +
                OrganizerDashboard.CARD_2 +
                ";"
        );

        row.getChildren().addAll(
                top,
                bar
        );

        return row;
    }

    // =========================================================
    // INSIGHTS
    // =========================================================

    private HBox insightRow(
            String title,
            String value,
            String change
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
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-background-radius:10;"
        );

        VBox text =
                new VBox(
                        3,
                        OrganizerDashboard.label(
                                title,
                                11,
                                OrganizerDashboard.MUTED,
                                true
                        ),
                        OrganizerDashboard.label(
                                value,
                                21,
                                OrganizerDashboard.WHITE,
                                true
                        )
                );

        HBox.setHgrow(
                text,
                Priority.ALWAYS
        );

        Label changeLabel =
                OrganizerDashboard.label(
                        change,
                        11,
                        OrganizerDashboard.GREEN,
                        true
                );

        row.getChildren().addAll(
                text,
                changeLabel
        );

        return row;
    }

    // =========================================================
    // TABLE
    // =========================================================

    private TableView<TrekMetric>
    createPerformanceTable() {

        TableView<TrekMetric> table =
                new TableView<>();

        table.setPrefHeight(
                310
        );

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );

        table.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-control-inner-background:" +
                OrganizerDashboard.CARD_2 +
                ";" +
                "-fx-table-cell-border-color:" +
                OrganizerDashboard.BORDER +
                ";"
        );

        TableColumn<TrekMetric, String>
                trek =
                new TableColumn<>(
                        "Trek"
                );

        trek.setCellValueFactory(
                new PropertyValueFactory<>(
                        "trek"
                )
        );

        TableColumn<TrekMetric, String>
                bookings =
                new TableColumn<>(
                        "Bookings"
                );

        bookings.setCellValueFactory(
                new PropertyValueFactory<>(
                        "bookings"
                )
        );

        TableColumn<TrekMetric, String>
                revenue =
                new TableColumn<>(
                        "Revenue"
                );

        revenue.setCellValueFactory(
                new PropertyValueFactory<>(
                        "revenue"
                )
        );

        TableColumn<TrekMetric, String>
                rating =
                new TableColumn<>(
                        "Rating"
                );

        rating.setCellValueFactory(
                new PropertyValueFactory<>(
                        "rating"
                )
        );

        TableColumn<TrekMetric, String>
                status =
                new TableColumn<>(
                        "Status"
                );

        status.setCellValueFactory(
                new PropertyValueFactory<>(
                        "status"
                )
        );

        table.getColumns().addAll(
                trek,
                bookings,
                revenue,
                rating,
                status
        );

        table.setItems(
                FXCollections.observableArrayList(

                        new TrekMetric(
                                "Ladakh Adventure",
                                "42",
                                "₹28,400",
                                "4.9 ★",
                                "Top Performer"
                        ),

                        new TrekMetric(
                                "Valley of Flowers",
                                "36",
                                "₹21,800",
                                "4.8 ★",
                                "Growing"
                        ),

                        new TrekMetric(
                                "Spiti Adventure",
                                "31",
                                "₹18,600",
                                "4.8 ★",
                                "Strong"
                        ),

                        new TrekMetric(
                                "Manali Weekend",
                                "28",
                                "₹15,200",
                                "4.7 ★",
                                "Stable"
                        ),

                        new TrekMetric(
                                "Kashmir Great Lakes",
                                "21",
                                "₹12,900",
                                "4.9 ★",
                                "Stable"
                        )
                )
        );

        return table;
    }

    // =========================================================
    // TABLE MODEL
    // =========================================================

    public static class TrekMetric {

        private final String trek;
        private final String bookings;
        private final String revenue;
        private final String rating;
        private final String status;

        public TrekMetric(
                String trek,
                String bookings,
                String revenue,
                String rating,
                String status
        ) {

            this.trek = trek;
            this.bookings = bookings;
            this.revenue = revenue;
            this.rating = rating;
            this.status = status;
        }

        public String getTrek() {
            return trek;
        }

        public String getBookings() {
            return bookings;
        }

        public String getRevenue() {
            return revenue;
        }

        public String getRating() {
            return rating;
        }

        public String getStatus() {
            return status;
        }
    }


    public Scene getOrganizerAnalyticsViewScene(Runnable callBackScene) {

        VBox root = new VBox();

root.setSpacing(20);
        root.setPadding(
                new Insets(
                        24,
                        32,
                        80,
                        36
                )
        );

        root.setFillWidth(true);


        callBack = callBackScene;


        HBox summary =
                new HBox(14);

        summary.setFillHeight(
                true
        );

        summary.getChildren().addAll(

                metricCard(
                        "TOTAL REVENUE",
                        "₹84,500",
                        "+18.4%",
                        "vs last month",
                        OrganizerDashboard.ORANGE_LIGHT
                ),

                metricCard(
                        "TOTAL BOOKINGS",
                        "186",
                        "+12.8%",
                        "vs last month",
                        OrganizerDashboard.GREEN
                ),

                metricCard(
                        "ACTIVE TREKS",
                        "12",
                        "+2",
                        "this month",
                        OrganizerDashboard.GREEN
                ),

                metricCard(
                        "AVG. RATING",
                        "4.8 ★",
                        "+0.3",
                        "from 326 reviews",
                        OrganizerDashboard.ORANGE_LIGHT
                )
        );

        // =====================================================
        // REVENUE
        // =====================================================

        VBox revenueCard =
                chartCard(
                        "Revenue Overview",
                        "Monthly revenue performance"
                );

        LineChart<String, Number> revenue =
                createRevenueChart();

        revenueCard.getChildren().add(
                revenue
        );

        VBox.setVgrow(
                revenueCard,
                Priority.ALWAYS
        );

        // =====================================================
        // BOOKINGS
        // =====================================================

        VBox bookingsCard =
                chartCard(
                        "Booking Performance",
                        "Confirmed bookings by month"
                );

        BarChart<String, Number> bookings =
                createBookingChart();

        bookingsCard.getChildren().add(
                bookings
        );

        VBox.setVgrow(
                bookingsCard,
                Priority.ALWAYS
        );

        HBox charts =
                new HBox(
                        18,
                        revenueCard,
                        bookingsCard
                );

        HBox.setHgrow(
                revenueCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                bookingsCard,
                Priority.ALWAYS
        );

        revenueCard.setPrefWidth(
                560
        );

        bookingsCard.setPrefWidth(
                430
        );

        // =====================================================
        // TREK PERFORMANCE
        // =====================================================

        VBox trekCard =
                chartCard(
                        "Top Performing Treks",
                        "Revenue generated from published adventures"
                );

        trekCard.getChildren().addAll(

                performanceRow(
                        "Ladakh Adventure",
                        "₹28,400",
                        0.92
                ),

                performanceRow(
                        "Valley of Flowers",
                        "₹21,800",
                        0.76
                ),

                performanceRow(
                        "Spiti Adventure",
                        "₹18,600",
                        0.64
                ),

                performanceRow(
                        "Manali Weekend",
                        "₹15,200",
                        0.53
                ),

                performanceRow(
                        "Kashmir Great Lakes",
                        "₹12,900",
                        0.44
                )
        );

        // =====================================================
        // CONVERSION
        // =====================================================

        VBox funnelCard =
                chartCard(
                        "Traveler Conversion",
                        "How visitors move through your booking funnel"
                );

        funnelCard.getChildren().addAll(

                funnelRow(
                        "Profile / Trek Views",
                        "2,840",
                        1.00
                ),

                funnelRow(
                        "Trip Details Viewed",
                        "1,964",
                        0.69
                ),

                funnelRow(
                        "Booking Started",
                        "412",
                        0.145
                ),

                funnelRow(
                        "Booking Confirmed",
                        "186",
                        0.065
                )
        );

        HBox performance =
                new HBox(
                        18,
                        trekCard,
                        funnelCard
                );

        HBox.setHgrow(
                trekCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                funnelCard,
                Priority.ALWAYS
        );

        // =====================================================
        // TRAVELER INSIGHTS
        // =====================================================

        VBox travelerCard =
                chartCard(
                        "Traveler Insights",
                        "Current audience and retention"
                );

        travelerCard.getChildren().addAll(

                insightRow(
                        "Total Travelers",
                        "1,248",
                        "+14.2%"
                ),

                insightRow(
                        "Repeat Travelers",
                        "326",
                        "+9.8%"
                ),

                insightRow(
                        "New Travelers",
                        "922",
                        "+16.1%"
                ),

                insightRow(
                        "Custom Trip Requests",
                        "74",
                        "+22.4%"
                )
        );

        // =====================================================
        // CATEGORY MIX
        // =====================================================

        VBox categoryCard =
                chartCard(
                        "Trip Category Mix",
                        "Share of confirmed bookings"
                );

        PieChart pie =
                createPieChart();

        categoryCard.getChildren().add(
                pie
        );

        HBox insights =
                new HBox(
                        18,
                        travelerCard,
                        categoryCard
                );

        HBox.setHgrow(
                travelerCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                categoryCard,
                Priority.ALWAYS
        );

        // =====================================================
        // TABLE
        // =====================================================

        VBox tableCard =
                chartCard(
                        "Recent Performance",
                        "Latest trek-level results"
                );

        TableView<TrekMetric> table =
                createPerformanceTable();

        tableCard.getChildren().add(
                table
        );

        VBox.setVgrow(
                table,
                Priority.ALWAYS
        );

        // =====================================================
        // BACK BUTTON
        // =====================================================

        Button back =
                OrganizerDashboard.outlineButton(
                        "Back to Dashboard"
                );

        back.setMaxWidth(
                190
        );

        back.setOnAction(
                e -> navigation.showHome(scene)
        );

        // =====================================================
        // FINAL
        // =====================================================

        root.getChildren().addAll(

                OrganizerDashboard.sectionTitle(
                        "Organizer Analytics",
                        "Understand revenue, bookings, traveler behavior and trek performance."
                ),

                summary,

                charts,

                performance,

                insights,

                tableCard,

                back
        );
    
        OrganizerSidebar.SceneHolder sceneHolder =
                new OrganizerSidebar.SceneHolder();

        OrganizerSidebar sidebar =
                new OrganizerSidebar();

        BorderPane pageRoot =
                new BorderPane();

        pageRoot.setStyle(
                "-fx-background-color:" +
                OrganizerDashboard.BG + ";"
        );

        pageRoot.setLeft(
                sidebar.createSidebar(
                        sceneHolder,
                        "Analytics"
                )
        );

        OrganizerTopBar topBar =
                new OrganizerTopBar();

        pageRoot.setTop(
                topBar.createTopBar(
                        sceneHolder,
                        "Analytics",
                        "Track organizer performance, bookings and business insights."
                )
        );

        pageRoot.setCenter(
                root
        );

        scene =
                new Scene(
                        pageRoot,
                        1400,
                        850
                );

        sceneHolder.setScene(
                scene
        );

        return scene;
    }
}
