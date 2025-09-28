package org.dateUtilis.com.dateUtilis;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * Utility class for converting between different date types and formats.
 * Supports conversion between String, LocalDate, LocalDateTime, and java.util.Date.
 */
public class DateConverter {

    /**
     * Convert a date string to a LocalDate using a specific pattern.
     *
     * @param date    the date as a String
     * @param pattern the date pattern (e.g., "yyyy-MM-dd")
     * @return LocalDate parsed from the string
     */
    public static LocalDate stringToLocalDate(String date, String pattern) {
        return LocalDate.parse(date, DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * Convert a LocalDate to a formatted string.
     *
     * @param date    LocalDate to format
     * @param pattern the pattern to format the date (e.g., "dd/MM/yyyy")
     * @return formatted date string
     */
    public static String localDateToString(LocalDate date, String pattern) {
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * Convert a java.util.Date to a LocalDateTime.
     *
     * @param date java.util.Date instance
     * @return LocalDateTime equivalent of the Date
     */
    public static LocalDateTime dateToLocalDateTime(Date date) {
        return Instant.ofEpochMilli(date.getTime())
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }

    /**
     * Convert a LocalDateTime to a java.util.Date.
     *
     * @param dateTime LocalDateTime to convert
     * @return Date equivalent of the LocalDateTime
     */
    public static Date localDateTimeToDate(LocalDateTime dateTime) {
        return Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());
    }
}
