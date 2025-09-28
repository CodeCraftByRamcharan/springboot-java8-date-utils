package dateUtilis;

import org.dateUtilis.com.dateUtilis.DateConverter;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class DateConverterTest {


    @Test
    void testStringToLocalDate() {
        String dateStr = "27-09-2025";
        String pattern = "dd-MM-yyyy";

        LocalDate date = DateConverter.stringToLocalDate(dateStr, pattern);
        assertEquals(LocalDate.of(2025, 9, 27), date);
    }

    @Test
    void testLocalDateToString() {
        LocalDate date = LocalDate.of(2025, 9, 27);
        String pattern = "dd/MM/yyyy";

        String str = DateConverter.localDateToString(date, pattern);
        assertEquals("27/09/2025", str);
    }

    @Test
    void testDateToLocalDateTime() {
        LocalDateTime now = LocalDateTime.now();
        Date date = Date.from(now.atZone(java.time.ZoneId.systemDefault()).toInstant());

        LocalDateTime result = DateConverter.dateToLocalDateTime(date);
        assertEquals(now.getYear(), result.getYear());
        assertEquals(now.getMonth(), result.getMonth());
        assertEquals(now.getDayOfMonth(), result.getDayOfMonth());
    }

    @Test
    void testLocalDateTimeToDate() {
        LocalDateTime dateTime = LocalDateTime.of(2025, 9, 27, 10, 30);
        Date date = DateConverter.localDateTimeToDate(dateTime);

        LocalDateTime result = date.toInstant()
                .atZone(java.time.ZoneId.systemDefault())
                .toLocalDateTime();

        assertEquals(dateTime, result);
    }
}
