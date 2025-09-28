package org.dateUtilis.com.dateUtilis;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Utility class for business calendar operations.
 * Handles weekends, holidays, working days, and business day calculations.
 */
public class BusinessCalendar {

    // Set of holidays. Can be modified at runtime.
    private static final Set<LocalDate> holidays = new HashSet<>();

    /**
     * Add a holiday to the calendar.
     *
     * @param date LocalDate to mark as holiday
     */
    public static void addHoliday(LocalDate date) {
        holidays.add(date);
    }

    /**
     * Remove a holiday from the calendar.
     *
     * @param date LocalDate to remove from holidays
     */
    public static void removeHoliday(LocalDate date) {
        holidays.remove(date);
    }

    /**
     * Clear all holidays from the calendar.
     */
    public static void clearHolidays() {
        holidays.clear();
    }

    /**
     * Check if a given date is a working day.
     * A working day is a day that is not a weekend and not a holiday.
     *
     * @param date LocalDate to check
     * @return true if it is a working day, false otherwise
     */
    public static boolean isWorkingDay(LocalDate date) {
        return !(isWeekend(date) || holidays.contains(date));
    }

    /**
     * Get the next working day after a given date.
     *
     * @param date starting LocalDate
     * @return next LocalDate that is a working day
     */
    public static LocalDate nextWorkingDay(LocalDate date) {
        LocalDate next = date.plusDays(1);
        while (!isWorkingDay(next)) {
            next = next.plusDays(1);
        }
        return next;
    }

    /**
     * Get the previous working day before a given date.
     *
     * @param date starting LocalDate
     * @return previous LocalDate that is a working day
     */
    public static LocalDate previousWorkingDay(LocalDate date) {
        LocalDate prev = date.minusDays(1);
        while (!isWorkingDay(prev)) {
            prev = prev.minusDays(1);
        }
        return prev;
    }

    /**
     * Get a copy of the holidays set.
     *
     * @return Set of holidays
     */
    public static Set<LocalDate> getHolidays() {
        return new HashSet<>(holidays);
    }

    /**
     * Check if a given date falls on a weekend (Saturday or Sunday).
     *
     * @param date LocalDate to check
     * @return true if weekend, false otherwise
     */
    public static boolean isWeekend(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY;
    }

    /**
     * Get all working days between two dates (inclusive).
     * Weekends are excluded; holidays are not considered.
     *
     * @param start start LocalDate
     * @param end   end LocalDate
     * @return List of working days
     */
    public static List<LocalDate> workingDaysBetween(LocalDate start, LocalDate end) {
        List<LocalDate> days = new ArrayList<>();
        LocalDate current = start;
        while (!current.isAfter(end)) {
            if (!isWeekend(current)) {
                days.add(current);
            }
            current = current.plusDays(1);
        }
        return days;
    }

    /**
     * Add a number of business days to a start date.
     * Only weekdays (Mon-Fri) are counted; weekends are skipped.
     *
     * @param start        starting LocalDate
     * @param businessDays number of business days to add
     * @return LocalDate after adding the business days
     */
    public static LocalDate addBusinessDays(LocalDate start, int businessDays) {
        LocalDate result = start;
        int added = 0;
        while (added < businessDays) {
            result = result.plusDays(1);
            if (!isWeekend(result)) {
                added++;
            }
        }
        return result;
    }
}
