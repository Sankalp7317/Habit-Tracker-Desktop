package com.example.habittrackerdesktop.controller;

import com.example.habittrackerdesktop.service.CalendarService;
import com.example.habittrackerdesktop.util.ThemeManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.time.LocalDate;
import java.time.YearMonth;

public class CalendarController {

    @FXML
    private Label monthLabel;

    @FXML
    private GridPane calendarGrid;

    private YearMonth currentMonth = YearMonth.now();

    private final CalendarService calendarService =
            new CalendarService();

    @FXML
    public void initialize() {

        drawCalendar();

    }

    private void drawCalendar() {

        calendarGrid.getChildren().clear();

        monthLabel.setText(
                currentMonth.getMonth() + " " +
                        currentMonth.getYear());

        boolean dark =
                ThemeManager.getTheme().equals("dark");

        String[] days = {
                "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"
        };

        for (int i = 0; i < 7; i++) {

            Label label = new Label(days[i]);

            label.setStyle("""
                    -fx-font-size:15;
                    -fx-font-weight:bold;
                    -fx-text-fill:%s;
                    """.formatted(
                    dark ? "white" : "#1F2937"
            ));

            calendarGrid.add(label, i, 0);

        }

        LocalDate firstDay =
                currentMonth.atDay(1);

        int start =
                firstDay.getDayOfWeek().getValue() - 1;

        int length =
                currentMonth.lengthOfMonth();

        int row = 1;
        int col = start;

        for (int day = 1; day <= length; day++) {

            LocalDate date =
                    currentMonth.atDay(day);

            Button button =
                    new Button(String.valueOf(day));

            button.setPrefSize(60, 60);

            button.setStyle("""
                    -fx-font-size:15;
                    -fx-font-weight:bold;
                    -fx-background-radius:10;
                    -fx-border-radius:10;
                    """);

            int completed =
                    calendarService.getCompletedHabits(date);

            int total =
                    calendarService.getTotalHabits();

            if (date.equals(LocalDate.now())) {

                button.setStyle(button.getStyle() + """
                        -fx-background-color:#3B82F6;
                        -fx-text-fill:white;
                        """);

            }

            else if (total > 0 && completed == total) {

                button.setStyle(button.getStyle() + """
                        -fx-background-color:#22C55E;
                        -fx-text-fill:white;
                        """);

            }

            else if (completed > 0) {

                button.setStyle(button.getStyle() + """
                        -fx-background-color:#FACC15;
                        -fx-text-fill:black;
                        """);

            }

            else {

                if (dark) {

                    button.setStyle(button.getStyle() + """
                            -fx-background-color:#2B2B2B;
                            -fx-border-color:#444444;
                            -fx-text-fill:white;
                            """);

                } else {

                    button.setStyle(button.getStyle() + """
                            -fx-background-color:white;
                            -fx-border-color:#E5E7EB;
                            -fx-text-fill:black;
                            """);

                }

            }

            calendarGrid.add(button, col, row);

            col++;

            if (col == 7) {

                col = 0;
                row++;

            }

        }

    }

    @FXML
    private void previousMonth() {

        currentMonth =
                currentMonth.minusMonths(1);

        drawCalendar();

    }

    @FXML
    private void nextMonth() {

        currentMonth =
                currentMonth.plusMonths(1);

        drawCalendar();


    }

    @FXML
    private void goToday() {

        currentMonth =
                YearMonth.now();

        drawCalendar();

    }

}