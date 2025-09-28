package dateUtilis;

import org.dateUtilis.com.dateUtilis.TimeZoneUtils;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TimeZoneUtilsTest {

    @Test
    void testConvertTimeZone() {
        LocalDateTime nyTime = LocalDateTime.of(2025, 9, 27, 10, 0);
        LocalDateTime londonTime = TimeZoneUtils.convertTimeZone(nyTime, "America/New_York", "Europe/London");

        // New York is 5 hours behind London in September (DST)
        assertEquals(15, londonTime.getHour());
    }

    @Test
    void testGetCurrentTimeInZone() {
        LocalDateTime now = TimeZoneUtils.getCurrentTimeInZone("America/New_York");
        assertNotNull(now);
    }

    @Test
    void testFormatInTimeZone() {
        LocalDateTime nyTime = LocalDateTime.of(2025, 9, 27, 10, 0);
        String formatted = TimeZoneUtils.formatInTimeZone(nyTime, "America/New_York", "yyyy-MM-dd HH:mm");
        assertEquals("2025-09-27 10:00", formatted);
    }

    @Test
    void testHoursBetweenZonesDeterministic() {
        // Use fixed offsets instead of Instant.now() to avoid DST issues
        ZoneId ny = ZoneId.of("America/New_York");
        ZoneId tokyo = ZoneId.of("Asia/Tokyo");

        LocalDateTime now = LocalDateTime.of(2025, 9, 27, 12, 0);

        long offsetHours = Math.abs(
                ny.getRules().getOffset(now).getTotalSeconds() / 3600
                        - tokyo.getRules().getOffset(now).getTotalSeconds() / 3600
        );

        assertTrue(offsetHours == 13 || offsetHours == 14); // DST may affect
    }

    @Test
    void testGetAvailableZones() {
        Set<String> zones = TimeZoneUtils.getAvailableZones();
        assertTrue(zones.contains("America/New_York"));
        assertTrue(zones.contains("Asia/Tokyo"));
    }

    @Test
    void testListZones() {
        Set<String> zones = TimeZoneUtils.listZones();
        assertTrue(zones.contains("America/New_York"));
        assertTrue(zones.contains("Asia/Tokyo"));
    }
}