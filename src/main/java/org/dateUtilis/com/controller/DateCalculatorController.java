package org.dateUtilis.com.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.dateUtilis.com.dateUtilis.DateCalculator;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * Controller to perform date calculations.
 * Includes adding days, calculating days between dates,
 * and finding the next specific weekday.
 */
@RestController
@RequestMapping("/api/date-calculator")
public class DateCalculatorController {

    @GetMapping("/add-days")
    @Operation(
            summary = "Add days to a date",
            description = "Returns the date after adding the specified number of days to the given date."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Date returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid date format")
    })
    public LocalDate addDays(
            @Parameter(description = "Starting date in YYYY-MM-DD format", example = "2025-09-01")
            @RequestParam String date,
            @Parameter(description = "Number of days to add", example = "10")
            @RequestParam int days) {
        try {
            return DateCalculator.addDays(LocalDate.parse(date), days);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid date format. Expected yyyy-MM-dd");
        }
    }

    @GetMapping("/days-between")
    @Operation(
            summary = "Calculate days between two dates",
            description = "Returns the number of days between the start and end dates."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Days difference returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid date format")
    })
    public long daysBetween(
            @Parameter(description = "Start date in YYYY-MM-DD format", example = "2025-09-01")
            @RequestParam String start,
            @Parameter(description = "End date in YYYY-MM-DD format", example = "2025-09-10")
            @RequestParam String end) {
        try {
            return DateCalculator.daysBetween(LocalDate.parse(start), LocalDate.parse(end));
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid date format. Expected yyyy-MM-dd");
        }
    }

    @GetMapping("/next-weekday")
    @Operation(
            summary = "Get next specific weekday",
            description = "Returns the next date that falls on the specified day of the week after the given date."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Next weekday returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input format")
    })
    public LocalDate nextWeekday(
            @Parameter(description = "Starting date in YYYY-MM-DD format", example = "2025-09-01")
            @RequestParam String date,
            @Parameter(description = "Target day of the week", example = "MONDAY")
            @RequestParam DayOfWeek dayOfWeek) {
        try {
            return DateCalculator.nextWeekday(LocalDate.parse(date), dayOfWeek);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid input. Date format: yyyy-MM-dd");
        }
    }
}
