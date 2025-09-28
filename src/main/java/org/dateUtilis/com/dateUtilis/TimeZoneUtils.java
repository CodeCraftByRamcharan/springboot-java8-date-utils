package org.dateUtilis.com.dateUtilis;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Set;

/**
 * Utility class for working with time zones.
 * Supports converting LocalDateTime between zones, formatting dates,
 * calculating time differences, and listing available zones.
 */
public class TimeZoneUtils {

    /**
     * Convert a LocalDateTime from one timezone to another.
     *
     * @param dateTime LocalDateTime to convert
     * @param fromZone source time zone ID (e.g., "America/New_York")
     * @param toZone   target time zone ID (e.g., "Asia/Tokyo")
     * @return LocalDateTime in the target time zone
     */
    public static LocalDateTime convertTimeZone(LocalDateTime dateTime, String fromZone, String toZone) {
        ZonedDateTime zonedDateTime = dateTime.atZone(ZoneId.of(fromZone));
        return zonedDateTime.withZoneSameInstant(ZoneId.of(toZone)).toLocalDateTime();
    }

    /**
     * Get the current time in a specific time zone.
     *
     * @param zone time zone ID (e.g., "Europe/London")
     * @return current LocalDateTime in the specified zone
     */
    public static LocalDateTime getCurrentTimeInZone(String zone) {
        return LocalDateTime.now(ZoneId.of(zone));
    }

    /**
     * Format a LocalDateTime in a given timezone using a specific pattern.
     *
     * @param dateTime LocalDateTime to format
     * @param zone     time zone ID
     * @param pattern  date-time format pattern (e.g., "yyyy-MM-dd HH:mm:ss")
     * @return formatted date-time string
     */
    public static String formatInTimeZone(LocalDateTime dateTime, String zone, String pattern) {
        ZonedDateTime zonedDateTime = dateTime.atZone(ZoneId.of(zone));
        return zonedDateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * Calculate the difference in hours between two time zones at the current instant.
     *
     * @param zone1 first time zone ID
     * @param zone2 second time zone ID
     * @return absolute difference in hours between the two zones
     */
    public static long hoursBetweenZones(String zone1, String zone2) {
        ZoneId z1 = ZoneId.of(zone1);
        ZoneId z2 = ZoneId.of(zone2);

        Instant now = Instant.now();

        ZoneOffset offset1 = z1.getRules().getOffset(now);
        ZoneOffset offset2 = z2.getRules().getOffset(now);

        // Difference in seconds divided by 3600 to get hours
        return Math.abs(offset1.getTotalSeconds() - offset2.getTotalSeconds()) / 3600;
    }

    /**
     * Get all available zone IDs in the system.
     *
     * @return Set of zone ID strings
     */
    public static Set<String> getAvailableZones() {
        return ZoneId.getAvailableZoneIds();
    }

    /**
     * Alias for getAvailableZones() to list all zones.
     *
     * @return Set of zone ID strings
     */
    public static Set<String> listZones() {
        return ZoneId.getAvailableZoneIds();
    }
}
