package com.example.habittrackerdesktop.controller;

import com.example.habittrackerdesktop.service.CalendarService;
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

        String[] days = {
                "Mon","Tue","Wed","Thu","Fri","Sat","Sun"
        };

        for(int i=0;i<7;i++){

            Label day =
                    new Label(days[i]);

            day.setStyle(
                    "-fx-font-weight:bold;");

            calendarGrid.add(day,i,0);

        }

        LocalDate first =
                currentMonth.atDay(1);

        int firstDay =
                first.getDayOfWeek().getValue()-1;

        int daysInMonth =
                currentMonth.lengthOfMonth();

        int row=1;
        int col=firstDay;

        for(int day=1;day<=daysInMonth;day++){

            LocalDate date =
                    currentMonth.atDay(day);

            Button button =
                    new Button(String.valueOf(day));

            button.setPrefSize(60,60);
            int completed =
                    calendarService.getCompletedHabits(date);

            int total =
                    calendarService.getTotalHabits();

            if(date.equals(LocalDate.now())){

                button.setStyle("""
        -fx-background-color:#3B82F6;
        -fx-text-fill:white;
        -fx-background-radius:10;
        """);

            }else if(total>0){

                if(completed==0){

                    button.setStyle("""
            -fx-background-color:white;
            -fx-border-color:#E5E7EB;
            -fx-background-radius:10;
            """);

                }else if(completed<total){

                    button.setStyle("""
            -fx-background-color:#FACC15;
            -fx-background-radius:10;
            """);

                }else{

                    button.setStyle("""
            -fx-background-color:#22C55E;
            -fx-text-fill:white;
            -fx-background-radius:10;
            """);

                }

            }

            button.setStyle("""
                    -fx-background-color:white;
                    -fx-border-color:#E5E7EB;
                    -fx-background-radius:10;
                    -fx-border-radius:10;
                    """);

            calendarGrid.add(button,col,row);

            col++;

            if(col==7){

                col=0;

                row++;

            }

        }

    }

    @FXML
    private void previousMonth(){

        currentMonth =
                currentMonth.minusMonths(1);

        drawCalendar();

    }

    @FXML
    private void nextMonth(){

        currentMonth =
                currentMonth.plusMonths(1);

        drawCalendar();

    }

    @FXML
    private void goToday(){

        currentMonth =
                YearMonth.now();

        drawCalendar();

    }

}