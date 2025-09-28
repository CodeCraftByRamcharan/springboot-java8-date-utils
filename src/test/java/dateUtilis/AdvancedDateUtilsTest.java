package dateUtilis;


import org.dateUtilis.com.dateUtilis.AdvancedDateUtils;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdvancedDateUtilsTest {

    @Test
    void testIsExpired() {
        LocalDate past = LocalDate.of(2020, 1, 1);
        LocalDate future = LocalDate.now().plusDays(1);

        assertTrue(AdvancedDateUtils.isExpired(past));
        assertFalse(AdvancedDateUtils.isExpired(future));
    }

    @Test
    void testRecurringDates() {
        LocalDate start = LocalDate.of(2025, 9, 1);
        List<LocalDate> dates = AdvancedDateUtils.recurringDates(start, 3, DayOfWeek.MONDAY);

        assertEquals(3, dates.size());
        assertEquals(DayOfWeek.MONDAY, dates.get(0).getDayOfWeek());
        assertEquals(DayOfWeek.MONDAY, dates.get(1).getDayOfWeek());
        assertEquals(DayOfWeek.MONDAY, dates.get(2).getDayOfWeek());
    }

    @Test
    void testDaysInMonth() {
        assertEquals(31, AdvancedDateUtils.daysInMonth(2025, 1)); // January
        assertEquals(28, AdvancedDateUtils.daysInMonth(2025, 2)); // Non-leap year
        assertEquals(29, AdvancedDateUtils.daysInMonth(2024, 2)); // Leap year
    }

    @Test
    void testIsLeapYear() {
        assertTrue(AdvancedDateUtils.isLeapYear(2024));
        assertFalse(AdvancedDateUtils.isLeapYear(2025));
    }

    @Test
    void testFirstAndLastDayOfMonth() {
        LocalDate first = AdvancedDateUtils.firstDayOfMonth(2025, 9);
        LocalDate last = AdvancedDateUtils.lastDayOfMonth(2025, 9);

        assertEquals(LocalDate.of(2025, 9, 1), first);
        assertEquals(LocalDate.of(2025, 9, 30), last);
    }

    @Test
    void testCalculateAge() {
        LocalDate dob = LocalDate.now().minusYears(30);
        assertEquals(30, AdvancedDateUtils.calculateAge(dob));
    }

    @Test
    void testNextWeekday() {
        LocalDate date = LocalDate.of(2025, 9, 27); // Saturday
        LocalDate nextMonday = AdvancedDateUtils.nextWeekday(date, DayOfWeek.MONDAY);

        assertEquals(DayOfWeek.MONDAY, nextMonday.getDayOfWeek());
        assertTrue(nextMonday.isAfter(date));
    }

    @Test
    void testGetQuarter() {
        assertEquals(1, AdvancedDateUtils.getQuarter(LocalDate.of(2025, 1, 10)));
        assertEquals(2, AdvancedDateUtils.getQuarter(LocalDate.of(2025, 5, 10)));
        assertEquals(3, AdvancedDateUtils.getQuarter(LocalDate.of(2025, 8, 10)));
        assertEquals(4, AdvancedDateUtils.getQuarter(LocalDate.of(2025, 11, 10)));
    }
}