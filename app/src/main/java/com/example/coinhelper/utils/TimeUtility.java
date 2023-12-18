package com.example.coinhelper.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimeUtility {

    public static boolean isInCurrentMonth(String timeStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH:mm");
        LocalDateTime givenTime = LocalDateTime.parse(timeStr, formatter);
        LocalDateTime currentTime = LocalDateTime.now();

        return givenTime.getMonth() == currentTime.getMonth() &&
                givenTime.getYear() == currentTime.getYear();
    }

    public static boolean isToday(String timeStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH:mm");
        LocalDateTime givenTime = LocalDateTime.parse(timeStr, formatter);
        LocalDate givenDate = givenTime.toLocalDate();
        LocalDate currentDate = LocalDate.now();

        return givenDate.isEqual(currentDate);
    }


}
