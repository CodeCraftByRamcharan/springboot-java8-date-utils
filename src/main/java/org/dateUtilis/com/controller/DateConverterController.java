package org.dateUtilis.com.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.dateUtilis.com.dateUtilis.DateConverter;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * Controller to handle date conversion operations.
 * Includes conversions between strings, LocalDate, LocalDateTime, and java.util.Date.
 */
@RestController
@RequestMapping("/api/date-converter")
public class DateConverterController {

    @GetMapping("/string-to-localdate")
    @Operation(
            summary = "Convert string to LocalDate",
            description = "Converts a date string to a LocalDate object using the provided pattern."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "LocalDate returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid date string or pattern")
    })
    public LocalDate stringToLocalDate(
            @Parameter(description = "Date string to convert", example = "2025-09-27")
            @RequestParam String date,
            @Parameter(description = "Pattern for parsing the date", example = "yyyy-MM-dd")
            @RequestParam String pattern) {
        try {
            return DateConverter.stringToLocalDate(date, pattern);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid date or pattern. Example pattern: yyyy-MM-dd");
        }
    }

    @GetMapping("/localdate-to-string")
    @Operation(
            summary = "Convert LocalDate to string",
            description = "Converts a LocalDate object to a formatted string using the given pattern."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formatted date string returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid date or pattern")
    })
    public String localDateToString(
            @Parameter(description = "LocalDate string to convert", example = "2025-09-27")
            @RequestParam String date,
            @Parameter(description = "Pattern for formatting the LocalDate", example = "dd/MM/yyyy")
            @RequestParam String pattern) {
        try {
            LocalDate localDate = LocalDate.parse(date);
            return DateConverter.localDateToString(localDate, pattern);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid date or pattern. Example date: yyyy-MM-dd");
        }
    }

    @GetMapping("/date-to-localdatetime")
    @Operation(
            summary = "Convert milliseconds to LocalDateTime",
            description = "Converts a java.util.Date represented by milliseconds since epoch to LocalDateTime."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "LocalDateTime returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid milliseconds timestamp")
    })
    public LocalDateTime dateToLocalDateTime(
            @Parameter(description = "Milliseconds since epoch", example = "1695763200000")
            @RequestParam long millis) {
        try {
            return DateConverter.dateToLocalDateTime(new Date(millis));
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid milliseconds timestamp");
        }
    }

    @GetMapping("/localdatetime-to-date")
    @Operation(
            summary = "Convert LocalDateTime to Date",
            description = "Converts a LocalDateTime object to java.util.Date."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Date returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid LocalDateTime format")
    })
    public Date localDateTimeToDate(
            @Parameter(description = "LocalDateTime string to convert", example = "2025-09-27T10:30:00")
            @RequestParam String localDateTime) {
        try {
            return DateConverter.localDateTimeToDate(LocalDateTime.parse(localDateTime));
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid LocalDateTime format. Expected: yyyy-MM-ddTHH:mm:ss");
        }
    }
}
