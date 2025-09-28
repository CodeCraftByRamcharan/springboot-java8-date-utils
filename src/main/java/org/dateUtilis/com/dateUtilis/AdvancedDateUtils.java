package org.dateUtilis.com.dateUtilis;

import java.time.*;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class providing advanced date operations using Java 8 Date/Time API.
 */
public class AdvancedDateUtils {

    /**
     * Check if a given expiry date is already expired (before today).
     *
     * @param expiryDate the date to check
     * @return true if expiryDate is before today, false otherwise
     */
    public static boolean isExpired(LocalDate expiryDate) {
        return expiryDate.isBefore(LocalDate.now());
    }

    /**
     * Generate recurring dates based on a start date, number of months, and a specific day of the week.
     *
     * Example: Generate first Mondays for the next 3 months starting from a given date.
     *
     * @param start     start date
     * @param months    number of months to generate
     * @param dayOfWeek desired day of the week (e.g., MONDAY)
     * @return list of LocalDate objects representing recurring days
     */
    public static List<LocalDate> recurringDates(LocalDate start, int months, DayOfWeek dayOfWeek) {
        List<LocalDate> result = new ArrayList<>();
        LocalDate current = start.withDayOfMonth(1);
        for (int i = 0; i < months; i++) {
            LocalDate first = current.withDayOfMonth(1);
            while (first.getDayOfWeek() != dayOfWeek) {
                first = first.plusDays(1);
            }
            result.add(first);
            current = current.plusMonths(1);
        }
        return result;
    }

    /**
     * Get the number of days in a given month of a specific year.
     *
     * @param year  the year (e.g., 2025)
     * @param month the month (1 = January, 12 = December)
     * @return number of days in the month
     */
    public static int daysInMonth(int year, int month) {
        YearMonth ym = YearMonth.of(year, month);
        return ym.lengthOfMonth();
    }

    /**
     * Check if a given year is a leap year.
     *
     * @param year the year to check (e.g., 2024)
     * @return true if the year is a leap year, false otherwise
     */
    public static boolean isLeapYear(int year) {
        return Year.of(year).isLeap();
    }

    /**
     * Get the first day of a specific month and year.
     *
     * @param year  the year
     * @param month the month (1-12)
     * @return LocalDate representing the first day of the month
     */
    public static LocalDate firstDayOfMonth(int year, int month) {
        return YearMonth.of(year, month).atDay(1);
    }

    /**
     * Get the last day of a specific month and year.
     *
     * @param year  the year
     * @param month the month (1-12)
     * @return LocalDate representing the last day of the month
     */
    public static LocalDate lastDayOfMonth(int year, int month) {
        return YearMonth.of(year, month).atEndOfMonth();
    }

    /**
     * Calculate the age (in years) from a date of birth.
     *
     * @param dob LocalDate of birth
     * @return age in years
     */
    public static int calculateAge(LocalDate dob) {
        return Period.between(dob, LocalDate.now()).getYears();
    }

    /**
     * Find the next occurrence of a specific day of the week after a given date.
     *
     * @param date      starting date
     * @param dayOfWeek target day of the week
     * @return LocalDate of the next occurrence of the given day
     */
    public static LocalDate nextWeekday(LocalDate date, DayOfWeek dayOfWeek) {
        return date.with(TemporalAdjusters.next(dayOfWeek));
    }

    /**
     * Get the quarter (1 to 4) of the year for a given date.
     *
     * @param date LocalDate input
     * @return quarter number (1 = Jan-Mar, 2 = Apr-Jun, 3 = Jul-Sep, 4 = Oct-Dec)
     */
    public static int getQuarter(LocalDate date) {
        int month = date.getMonthValue();
        return ((month - 1) / 3) + 1;
    }
}
