package com.yatracoders.view.brand;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDate;
import java.time.YearMonth;

public class BrandCalendarView extends VBox {

    private final BrandDashboard dashboard;

    private YearMonth currentMonth;
    private GridPane calendarGrid;
    private Label monthLabel;

    public BrandCalendarView(BrandDashboard dashboard) {

        this.dashboard = dashboard;
        this.currentMonth = YearMonth.now();

        setSpacing(18);
        setPadding(new Insets(24, 32, 80, 36));

        buildUI();
    }

    private void buildUI() {

        // =====================================================
        // HEADER
        // =====================================================

        VBox header = new VBox(5);

        Label title = BrandDashboard.label(
                "Calendar",
                24,
                BrandDashboard.WHITE,
                true
        );

        Label subtitle = BrandDashboard.label(
                "Manage your availability, campaign schedules and brand campaigns and collaborations.",
                12,
                BrandDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // CALENDAR CARD
        // =====================================================

        VBox calendarCard = BrandDashboard.card();

        HBox calendarHeader = new HBox(10);

        calendarHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        Button previous =
                BrandDashboard.outlineButton("‹");

        Button next =
                BrandDashboard.outlineButton("›");

        monthLabel =
                BrandDashboard.label(
                        "",
                        18,
                        BrandDashboard.WHITE,
                        true
                );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button today =
                BrandDashboard.outlineButton(
                        "Today"
                );

        previous.setOnAction(
                e -> {
                    currentMonth =
                            currentMonth.minusMonths(1);
                    refreshCalendar();
                }
        );

        next.setOnAction(
                e -> {
                    currentMonth =
                            currentMonth.plusMonths(1);
                    refreshCalendar();
                }
        );

        today.setOnAction(
                e -> {
                    currentMonth =
                            YearMonth.now();
                    refreshCalendar();
                }
        );

        calendarHeader.getChildren().addAll(
                previous,
                monthLabel,
                spacer,
                today,
                next
        );

        calendarGrid = new GridPane();

        calendarGrid.setHgap(8);
        calendarGrid.setVgap(8);

        calendarGrid.setMaxWidth(
                Double.MAX_VALUE
        );

        calendarCard.getChildren().addAll(
                calendarHeader,
                calendarGrid
        );

        // =====================================================
        // LEGEND
        // =====================================================

        HBox legend = new HBox(18);

        legend.setAlignment(
                Pos.CENTER_LEFT
        );

        legend.getChildren().addAll(
                legendItem(
                        "●",
                        BrandDashboard.GREEN,
                        "Available"
                ),
                legendItem(
                        "●",
                        BrandDashboard.ORANGE,
                        "Booking"
                ),
                legendItem(
                        "●",
                        "#5C8DFF",
                        "Project"
                ),
                legendItem(
                        "●",
                        BrandDashboard.MUTED,
                        "Unavailable"
                )
        );

        // =====================================================
        // UPCOMING EVENTS
        // =====================================================

        VBox upcomingCard =
                BrandDashboard.card();

        upcomingCard.getChildren().add(
                BrandDashboard.label(
                        "Upcoming Schedule",
                        18,
                        BrandDashboard.WHITE,
                        true
                )
        );

        upcomingCard.getChildren().addAll(

                eventRow(
                        "18",
                        "Photography",
                        "Manali Trek",
                        "Organizer",
                        BrandDashboard.ORANGE
                ),

                eventRow(
                        "21",
                        "Brand Project",
                        "MountainPro Campaign",
                        "Brand",
                        "#5C8DFF"
                ),

                eventRow(
                        "25",
                        "Guide Service",
                        "Himalayan Adventure",
                        "Organizer",
                        BrandDashboard.GREEN
                )
        );

        // =====================================================
        // CLOSE
        // =====================================================

        HBox bottom = new HBox();

        bottom.setAlignment(
                Pos.CENTER_RIGHT
        );

        Button close =
                BrandDashboard.outlineButton(
                        "Close"
                );

        close.setOnAction(
                e -> dashboard.showHome()
        );

        bottom.getChildren().add(close);

        // =====================================================
        // ADD
        // =====================================================

        getChildren().addAll(
                header,
                calendarCard,
                legend,
                upcomingCard,
                bottom
        );

        refreshCalendar();
    }

    // =========================================================
    // REFRESH CALENDAR
    // =========================================================

    private void refreshCalendar() {

        calendarGrid.getChildren().clear();

        monthLabel.setText(
                currentMonth.getMonth()
                        .toString()
                        .substring(0, 1)
                        +
                        currentMonth.getMonth()
                                .toString()
                                .substring(1)
                                .toLowerCase()
                        +
                        " "
                        +
                        currentMonth.getYear()
        );

        String[] days = {
                "MON",
                "TUE",
                "WED",
                "THU",
                "FRI",
                "SAT",
                "SUN"
        };

        for (int i = 0; i < days.length; i++) {

            Label day =
                    BrandDashboard.label(
                            days[i],
                            10,
                            BrandDashboard.MUTED,
                            true
                    );

            day.setAlignment(
                    Pos.CENTER
            );

            day.setMaxWidth(
                    Double.MAX_VALUE
            );

            calendarGrid.add(
                    day,
                    i,
                    0
            );

            GridPane.setHgrow(
                    day,
                    Priority.ALWAYS
            );
        }

        LocalDate firstDay =
                currentMonth.atDay(1);

        int startColumn =
                firstDay.getDayOfWeek()
                        .getValue() - 1;

        int daysInMonth =
                currentMonth.lengthOfMonth();

        for (int day = 1;
             day <= daysInMonth;
             day++) {

            int index =
                    startColumn + day - 1;

            int row =
                    (index / 7) + 1;

            int column =
                    index % 7;

            LocalDate date =
                    currentMonth.atDay(day);

            calendarGrid.add(
                    createDayCell(date),
                    column,
                    row
            );
        }
    }

    // =========================================================
    // DAY CELL
    // =========================================================

    private VBox createDayCell(
            LocalDate date
    ) {

        VBox cell = new VBox(4);

        cell.setPadding(
                new Insets(10)
        );

        cell.setMinHeight(72);
        cell.setMaxWidth(
                Double.MAX_VALUE
        );

        cell.setAlignment(
                Pos.TOP_LEFT
        );

        String background =
                date.equals(LocalDate.now())
                        ? "#263D0C"
                        : BrandDashboard.CARD_2;

        cell.setStyle(
                "-fx-background-color:"
                + background
                + ";"
                + "-fx-background-radius:10;"
                + "-fx-border-color:"
                + BrandDashboard.BORDER
                + ";"
                + "-fx-border-radius:10;"
        );

        Label number =
                BrandDashboard.label(
                        String.valueOf(date.getDayOfMonth()),
                        12,
                        date.equals(LocalDate.now())
                                ? BrandDashboard.GREEN
                                : BrandDashboard.WHITE,
                        true
                );

        cell.getChildren().add(
                number
        );

        String event =
                getEventForDay(
                        date.getDayOfMonth()
                );

        if (event != null) {

            Label eventLabel =
                    BrandDashboard.label(
                            event,
                            9,
                            getEventColor(event),
                            true
                    );

            eventLabel.setWrapText(true);

            cell.getChildren().add(
                    eventLabel
            );
        }

        cell.setOnMouseClicked(
                e -> showDateDetails(date)
        );

        return cell;
    }

    // =========================================================
    // EVENTS
    // =========================================================

    private String getEventForDay(
            int day
    ) {

        if (day == 18) {
            return "Photography";
        }

        if (day == 21) {
            return "Brand Project";
        }

        if (day == 25) {
            return "Guide Service";
        }

        return null;
    }

    private String getEventColor(
            String event
    ) {

        if (event.equals("Photography")) {
            return BrandDashboard.ORANGE;
        }

        if (event.equals("Brand Project")) {
            return "#5C8DFF";
        }

        return BrandDashboard.GREEN;
    }

    // =========================================================
    // LEGEND ITEM
    // =========================================================

    private HBox legendItem(
            String symbol,
            String color,
            String text
    ) {

        HBox box = new HBox(5);

        box.setAlignment(
                Pos.CENTER_LEFT
        );

        Label dot =
                BrandDashboard.label(
                        symbol,
                        11,
                        color,
                        true
                );

        Label label =
                BrandDashboard.label(
                        text,
                        10,
                        BrandDashboard.MUTED,
                        false
                );

        box.getChildren().addAll(
                dot,
                label
        );

        return box;
    }

    // =========================================================
    // EVENT ROW
    // =========================================================

    private HBox eventRow(
            String date,
            String title,
            String description,
            String type,
            String color
    ) {

        HBox row = new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(12)
        );

        row.setStyle(
                "-fx-background-color:"
                + BrandDashboard.CARD_2
                + ";"
                + "-fx-background-radius:10;"
                + "-fx-border-color:"
                + BrandDashboard.BORDER
                + ";"
                + "-fx-border-radius:10;"
        );

        VBox dateBox = new VBox();

        dateBox.setAlignment(
                Pos.CENTER
        );

        dateBox.setMinWidth(45);

        dateBox.getChildren().add(
                BrandDashboard.label(
                        date,
                        18,
                        color,
                        true
                )
        );

        VBox info = new VBox(3);

        info.getChildren().addAll(

                BrandDashboard.label(
                        title,
                        13,
                        BrandDashboard.WHITE,
                        true
                ),

                BrandDashboard.label(
                        description,
                        10,
                        BrandDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label typeLabel =
                BrandDashboard.label(
                        type,
                        10,
                        color,
                        true
                );

        row.getChildren().addAll(
                dateBox,
                info,
                spacer,
                typeLabel
        );

        return row;
    }

    // =========================================================
    // DATE DETAILS
    // =========================================================

    private void showDateDetails(
            LocalDate date
    ) {

        String event =
                getEventForDay(
                        date.getDayOfMonth()
                );

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(
                "Calendar"
        );

        alert.setHeaderText(
                date.toString()
        );

        if (event == null) {

            alert.setContentText(
                    "No scheduled activity for this date."
            );

        } else {

            alert.setContentText(
                    "Scheduled activity:\n"
                    + event
            );
        }

        alert.showAndWait();
    }
}