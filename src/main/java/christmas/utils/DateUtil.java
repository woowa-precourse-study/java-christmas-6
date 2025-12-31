package christmas.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

public final class DateUtil {

    private DateUtil() {
    }

    // 요일 구하기
    public static String getDayOfWeek(LocalDate date) {
        return date.getDayOfWeek().getDisplayName(TextStyle.NARROW, Locale.KOREAN); //토
        //return date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.KOREAN); //토요일
        //return date.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.US); // Sat
        //return date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.US); // Saturday
    }

    // 월 구하기
    public static int getMonth(LocalDate date) {
        return date.getMonthValue(); // 1 ~ 12
    }

    public static String formatMonth(LocalDate date) {
        return date.getMonth().getDisplayName(TextStyle.SHORT, Locale.KOREAN);  // 1월
        //return date.getMonth().getDisplayName(TextStyle.FULL, Locale.US); // January
        //return date.getMonth().getDisplayName(TextStyle.SHORT, Locale.US).toUpperCase(); // JAN
    }

    // 시간 구하기
    public static int getHour(LocalDateTime dateTime) {
        return dateTime.getHour(); // 0 ~ 23
    }

    public static int getMinute(LocalDateTime dateTime) {
        return dateTime.getMinute(); // 0 ~ 59
    }

    public static int getSecond(LocalDateTime dateTime) {
        return dateTime.getSecond(); // 0 ~ 59
    }

    // 포맷팅
    public static String formatDate(LocalDate date) {
        return date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    public static String formatTime(LocalDateTime dateTime) {
        return dateTime.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

}


