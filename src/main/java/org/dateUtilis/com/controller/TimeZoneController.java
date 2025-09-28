package org.dateUtilis.com.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.dateUtilis.com.dateUtilis.TimeZoneUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * Controller to handle timezone-related operations.
 * Includes conversion between time zones, formatting,
 * getting current time in a zone, and listing available zones.
 */
@RestController
@RequestMapping("/api/timezone")
public class TimeZoneController {

    @GetMapping("/convert")
    @Operation(
            summary = "Convert date-time between time zones",
            description = "Converts a LocalDateTime from a source time zone to a target time zone."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "LocalDateTime converted successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input. Date or zone format incorrect")
    })
    public LocalDateTime convertTimeZone(
            @Parameter(description = "DateTime in ISO_LOCAL_DATE_TIME format", example = "2025-09-27T10:30:00")
            @RequestParam String dateTime,
            @Parameter(description = "Source time zone ID", example = "America/New_York")
            @RequestParam String fromZone,
            @Parameter(description = "Target time zone ID", example = "Asia/Tokyo")
            @RequestParam String toZone) {
        try {
            return TimeZoneUtils.convertTimeZone(LocalDateTime.parse(dateTime), fromZone, toZone);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid input. Date format: yyyy-MM-ddTHH:mm:ss, valid zones required");
        }
    }

    @GetMapping("/current-time")
    @Operation(
            summary = "Get current time in a time zone",
            description = "Returns the current LocalDateTime in the specified time zone."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Current time returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid time zone")
    })
    public LocalDateTime getCurrentTime(
            @Parameter(description = "Time zone ID", example = "Europe/London")
            @RequestParam String zone) {
        try {
            return TimeZoneUtils.getCurrentTimeInZone(zone);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid time zone: " + zone);
        }
    }

    @GetMapping("/format")
    @Operation(
            summary = "Format date-time in a time zone",
            description = "Formats a LocalDateTime in the specified time zone using the given pattern."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Date-time formatted successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input. Date, zone, or pattern incorrect")
    })
    public String formatInTimeZone(
            @Parameter(description = "DateTime in ISO_LOCAL_DATE_TIME format", example = "2025-09-27T10:30:00")
            @RequestParam String dateTime,
            @Parameter(description = "Time zone ID", example = "Asia/Tokyo")
            @RequestParam String zone,
            @Parameter(description = "Pattern for formatting", example = "yyyy-MM-dd HH:mm:ss")
            @RequestParam String pattern) {
        try {
            return TimeZoneUtils.formatInTimeZone(LocalDateTime.parse(dateTime), zone, pattern);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid input. Date format: yyyy-MM-ddTHH:mm:ss, valid zone and pattern required");
        }
    }

    @GetMapping("/hours-diff")
    @Operation(
            summary = "Get hours difference between two time zones",
            description = "Returns the absolute difference in hours between the two specified time zones."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Difference in hours calculated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid time zones provided")
    })
    public long hoursBetweenZones(
            @Parameter(description = "First time zone ID", example = "America/New_York")
            @RequestParam String zone1,
            @Parameter(description = "Second time zone ID", example = "Asia/Tokyo")
            @RequestParam String zone2) {
        try {
            return TimeZoneUtils.hoursBetweenZones(zone1, zone2);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid time zones provided");
        }
    }

    @GetMapping("/list-zones")
    @Operation(
            summary = "List all available time zones",
            description = "Returns a set of all available Zone IDs recognized by Java."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of available zones returned successfully")
    })
    public Set<String> listZones() {
        return TimeZoneUtils.listZones();
    }
}
