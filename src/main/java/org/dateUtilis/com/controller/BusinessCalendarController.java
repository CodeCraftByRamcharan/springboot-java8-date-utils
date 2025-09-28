package org.dateUtilis.com.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.dateUtilis.com.dateUtilis.BusinessCalendar;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * Controller to manage business days and holidays.
 * Provides APIs to add holidays, check if a date is a working day,
 * and get the next working day.
 */
@RestController
@RequestMapping("/api/business-calendar")
public class BusinessCalendarController {

    @PostMapping("/add-holidays")
    @Operation(
            summary = "Add holidays",
            description = "Adds a list of dates to the business calendar as holidays."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Holidays added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid date format in request body")
    })
    public String addHolidays(
            @Parameter(description = "List of holiday dates in YYYY-MM-DD format", example = "[\"2025-12-25\",\"2025-01-01\"]")
            @RequestBody List<String> holidays) {
        try {
            holidays.forEach(h -> BusinessCalendar.addHoliday(LocalDate.parse(h)));
            return "Holidays added!";
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid date format in request body. Expected yyyy-MM-dd");
        }
    }

    @GetMapping("/is-working-day")
    @Operation(
            summary = "Check if a date is a working day",
            description = "Returns true if the provided date is a working day (not a weekend or holiday)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Working day status returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid date format")
    })
    public boolean isWorkingDay(
            @Parameter(description = "Date to check in YYYY-MM-DD format", example = "2025-12-25")
            @RequestParam String date) {
        try {
            return BusinessCalendar.isWorkingDay(LocalDate.parse(date));
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid date format. Expected yyyy-MM-dd");
        }
    }

    @GetMapping("/next-working-day")
    @Operation(
            summary = "Get the next working day",
            description = "Returns the next working day after the provided date, skipping weekends and holidays."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Next working day returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid date format")
    })
    public LocalDate nextWorkingDay(
            @Parameter(description = "Starting date in YYYY-MM-DD format", example = "2025-12-25")
            @RequestParam String date) {
        try {
            return BusinessCalendar.nextWorkingDay(LocalDate.parse(date));
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid date format. Expected yyyy-MM-dd");
        }
    }
}
