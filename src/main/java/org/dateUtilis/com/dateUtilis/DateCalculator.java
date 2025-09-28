package org.dateUtilis.com.dateUtilis;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;

/**
 * Utility class for basic date calculations.
 * Provides methods for adding days, calculating difference between dates,
 * and finding the next occurrence of a specific weekday.
 */
public class DateCalculator {

    /**
     * Add a number of days to a given date.
     *
     * @param date the starting LocalDate
     * @param days number of days to add (can be negative to subtract)
     * @return LocalDate after adding the specified number of days
     */
    public static LocalDate addDays(LocalDate date, int days) {
        return date.plusDays(days);
    }

    /**
     * Calculate the number of days between two dates.
     *
     * @param start start LocalDate
     * @param end   end LocalDate
     * @return number of days between start and end
     */
    public static long daysBetween(LocalDate start, LocalDate end) {
        return Duration.between(start.atStartOfDay(), end.atStartOfDay()).toDays();
    }

    /**
     * Find the next occurrence of a specific day of the week after a given date.
     *
     * @param date      starting LocalDate
     * @param dayOfWeek desired DayOfWeek (e.g., MONDAY)
     * @return LocalDate of the next occurrence of the given day
     */
    public static LocalDate nextWeekday(LocalDate date, DayOfWeek dayOfWeek) {
        LocalDate result = date;
        while (result.getDayOfWeek() != dayOfWeek) {
            result = result.plusDays(1);
        }
        return result;
    }
}
