package com.yatracoders.view.partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDate;
import java.time.YearMonth;

public class PartnerCalendarView extends VBox {

    private final PartnerDashboard dashboard;

    private YearMonth currentMonth;
    private GridPane calendarGrid;
    private Label monthLabel;

    public PartnerCalendarView(PartnerDashboard dashboard) {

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

        Label title = PartnerDashboard.label(
                "Calendar",
                24,
                PartnerDashboard.WHITE,
                true
        );

        Label subtitle = PartnerDashboard.label(
                "Manage your availability, bookings and partner projects.",
                12,
                PartnerDashboard.MUTED,
                false
        );

        header.getChildren().addAll(
                title,
                subtitle
        );

        // =====================================================
        // CALENDAR CARD
        // =====================================================

        VBox calendarCard = PartnerDashboard.card();

        HBox calendarHeader = new HBox(10);

        calendarHeader.setAlignment(
                Pos.CENTER_LEFT
        );

        Button previous =
                PartnerDashboard.outlineButton("‹");

        Button next =
                PartnerDashboard.outlineButton("›");

        monthLabel =
                PartnerDashboard.label(
                        "",
                        18,
                        PartnerDashboard.WHITE,
                        true
                );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button today =
                PartnerDashboard.outlineButton(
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
                        PartnerDashboard.GREEN,
                        "Available"
                ),
                legendItem(
                        "●",
                        PartnerDashboard.ORANGE,
                        "Booking"
                ),
                legendItem(
                        "●",
                        "#5C8DFF",
                        "Project"
                ),
                legendItem(
                        "●",
                        PartnerDashboard.MUTED,
                        "Unavailable"
                )
        );

        // =====================================================
        // UPCOMING EVENTS
        // =====================================================

        VBox upcomingCard =
                PartnerDashboard.card();

        upcomingCard.getChildren().add(
                PartnerDashboard.label(
                        "Upcoming Schedule",
                        18,
                        PartnerDashboard.WHITE,
                        true
                )
        );

        upcomingCard.getChildren().addAll(

                eventRow(
                        "18",
                        "Photography",
                        "Manali Trek",
                        "Organizer",
                        PartnerDashboard.ORANGE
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
                        PartnerDashboard.GREEN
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
                PartnerDashboard.outlineButton(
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
                    PartnerDashboard.label(
                            days[i],
                            10,
                            PartnerDashboard.MUTED,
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
                        : PartnerDashboard.CARD_2;

        cell.setStyle(
                "-fx-background-color:"
                + background
                + ";"
                + "-fx-background-radius:10;"
                + "-fx-border-color:"
                + PartnerDashboard.BORDER
                + ";"
                + "-fx-border-radius:10;"
        );

        Label number =
                PartnerDashboard.label(
                        String.valueOf(date.getDayOfMonth()),
                        12,
                        date.equals(LocalDate.now())
                                ? PartnerDashboard.GREEN
                                : PartnerDashboard.WHITE,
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
                    PartnerDashboard.label(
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
            return PartnerDashboard.ORANGE;
        }

        if (event.equals("Brand Project")) {
            return "#5C8DFF";
        }

        return PartnerDashboard.GREEN;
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
                PartnerDashboard.label(
                        symbol,
                        11,
                        color,
                        true
                );

        Label label =
                PartnerDashboard.label(
                        text,
                        10,
                        PartnerDashboard.MUTED,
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
                + PartnerDashboard.CARD_2
                + ";"
                + "-fx-background-radius:10;"
                + "-fx-border-color:"
                + PartnerDashboard.BORDER
                + ";"
                + "-fx-border-radius:10;"
        );

        VBox dateBox = new VBox();

        dateBox.setAlignment(
                Pos.CENTER
        );

        dateBox.setMinWidth(45);

        dateBox.getChildren().add(
                PartnerDashboard.label(
                        date,
                        18,
                        color,
                        true
                )
        );

        VBox info = new VBox(3);

        info.getChildren().addAll(

                PartnerDashboard.label(
                        title,
                        13,
                        PartnerDashboard.WHITE,
                        true
                ),

                PartnerDashboard.label(
                        description,
                        10,
                        PartnerDashboard.MUTED,
                        false
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label typeLabel =
                PartnerDashboard.label(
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