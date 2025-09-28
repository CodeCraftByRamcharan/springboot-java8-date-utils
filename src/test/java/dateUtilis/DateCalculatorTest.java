package dateUtilis;

import org.dateUtilis.com.dateUtilis.DateCalculator;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DateCalculatorTest {

    @Test
    void testAddDays() {
        LocalDate date = LocalDate.of(2025, 9, 27);
        LocalDate result = DateCalculator.addDays(date, 5);
        assertEquals(LocalDate.of(2025, 10, 2), result);

        result = DateCalculator.addDays(date, -3);
        assertEquals(LocalDate.of(2025, 9, 24), result);
    }

    @Test
    void testDaysBetween() {
        LocalDate start = LocalDate.of(2025, 9, 27);
        LocalDate end = LocalDate.of(2025, 10, 2);
        long days = DateCalculator.daysBetween(start, end);
        assertEquals(5, days);

        // Reverse order
        days = DateCalculator.daysBetween(end, start);
        assertEquals(-5, days);
    }

    @Test
    void testNextWeekday() {
        LocalDate date = LocalDate.of(2025, 9, 27); // Saturday
        LocalDate nextMonday = DateCalculator.nextWeekday(date, DayOfWeek.MONDAY);
        assertEquals(DayOfWeek.MONDAY, nextMonday.getDayOfWeek());
        assertTrue(nextMonday.isAfter(date));

        LocalDate date2 = LocalDate.of(2025, 9, 29); // Monday
        LocalDate nextMonday2 = DateCalculator.nextWeekday(date2, DayOfWeek.MONDAY);
        assertEquals(DayOfWeek.MONDAY, nextMonday2.getDayOfWeek());
        assertEquals(date2, nextMonday2); // should return same date if same day
    }
}
