package dateUtilis;


import org.dateUtilis.com.dateUtilis.BusinessCalendar;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class BusinessCalendarTest {

    @AfterEach
    void cleanup() {
        // Clear holidays after each test to avoid test pollution
        BusinessCalendar.clearHolidays();
    }

    @Test
    void testAddRemoveHoliday() {
        LocalDate holiday = LocalDate.of(2025, 9, 27);
        BusinessCalendar.addHoliday(holiday);
        assertTrue(BusinessCalendar.getHolidays().contains(holiday));

        BusinessCalendar.removeHoliday(holiday);
        assertFalse(BusinessCalendar.getHolidays().contains(holiday));
    }

    @Test
    void testIsWeekend() {
        LocalDate saturday = LocalDate.of(2025, 9, 27);
        LocalDate sunday = LocalDate.of(2025, 9, 28);
        LocalDate monday = LocalDate.of(2025, 9, 29);

        assertTrue(BusinessCalendar.isWeekend(saturday));
        assertTrue(BusinessCalendar.isWeekend(sunday));
        assertFalse(BusinessCalendar.isWeekend(monday));
    }

    @Test
    void testIsWorkingDay() {
        LocalDate weekday = LocalDate.of(2025, 9, 29); // Monday
        LocalDate weekend = LocalDate.of(2025, 9, 28); // Sunday
        LocalDate holiday = LocalDate.of(2025, 9, 30);

        BusinessCalendar.addHoliday(holiday);

        assertTrue(BusinessCalendar.isWorkingDay(weekday));
        assertFalse(BusinessCalendar.isWorkingDay(weekend));
        assertFalse(BusinessCalendar.isWorkingDay(holiday));
    }

    @Test
    void testNextWorkingDay() {
        LocalDate friday = LocalDate.of(2025, 9, 26);
        LocalDate next = BusinessCalendar.nextWorkingDay(friday);
        assertEquals(DayOfWeek.MONDAY, next.getDayOfWeek());

        // With holiday on Monday
        LocalDate mondayHoliday = LocalDate.of(2025, 9, 29);
        BusinessCalendar.addHoliday(mondayHoliday);
        next = BusinessCalendar.nextWorkingDay(friday);
        assertEquals(DayOfWeek.TUESDAY, next.getDayOfWeek());
    }

    @Test
    void testPreviousWorkingDay() {
        LocalDate monday = LocalDate.of(2025, 9, 29);
        LocalDate prev = BusinessCalendar.previousWorkingDay(monday);
        assertEquals(DayOfWeek.FRIDAY, prev.getDayOfWeek());

        // With holiday on Friday
        LocalDate fridayHoliday = LocalDate.of(2025, 9, 26);
        BusinessCalendar.addHoliday(fridayHoliday);
        prev = BusinessCalendar.previousWorkingDay(monday);
        assertEquals(DayOfWeek.THURSDAY, prev.getDayOfWeek());
    }

    @Test
    void testWorkingDaysBetween() {
        LocalDate start = LocalDate.of(2025, 9, 25); // Thursday
        LocalDate end = LocalDate.of(2025, 9, 30); // Tuesday

        List<LocalDate> workingDays = BusinessCalendar.workingDaysBetween(start, end);

        // Thursday, Friday, Monday, Tuesday (excluding Saturday, Sunday)
        assertEquals(4, workingDays.size());
        assertTrue(workingDays.contains(LocalDate.of(2025, 9, 25)));
        assertTrue(workingDays.contains(LocalDate.of(2025, 9, 26)));
        assertTrue(workingDays.contains(LocalDate.of(2025, 9, 29)));
        assertTrue(workingDays.contains(LocalDate.of(2025, 9, 30)));
    }

    @Test
    void testAddBusinessDays() {
        LocalDate start = LocalDate.of(2025, 9, 26); // Friday
        LocalDate result = BusinessCalendar.addBusinessDays(start, 1);
        assertEquals(DayOfWeek.MONDAY, result.getDayOfWeek()); // Skip weekend

        result = BusinessCalendar.addBusinessDays(start, 5);
        assertEquals(DayOfWeek.FRIDAY, result.getDayOfWeek());
    }
}