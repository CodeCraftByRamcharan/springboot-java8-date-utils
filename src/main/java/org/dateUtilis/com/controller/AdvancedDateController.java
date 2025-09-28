package org.dateUtilis.com.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.dateUtilis.com.dateUtilis.AdvancedDateUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

/**
 * Controller to provide advanced date-related APIs.
 * Includes functionality like days in a month, leap year check,
 * first day of month, and age calculation.
 */
@RestController
@RequestMapping("/api/advanced-date")
public class AdvancedDateController {

    @GetMapping("/days-in-month")
    @Operation(
            summary = "Get number of days in a given month",
            description = "Returns the total number of days for the specified year and month."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Number of days returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid month value")
    })
    public int daysInMonth(
            @Parameter(description = "Year in YYYY format", example = "2025") @RequestParam int year,
            @Parameter(description = "Month number (1-12)", example = "9") @RequestParam int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }
        return AdvancedDateUtils.daysInMonth(year, month);
    }

    @GetMapping("/is-leap-year")
    @Operation(
            summary = "Check if a year is a leap year",
            description = "Returns true if the given year is a leap year, false otherwise."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Leap year status returned successfully")
    })
    public boolean isLeapYear(
            @Parameter(description = "Year in YYYY format", example = "2024") @RequestParam int year) {
        return AdvancedDateUtils.isLeapYear(year);
    }

    @GetMapping("/first-day-of-month")
    @Operation(
            summary = "Get first day of a month",
            description = "Returns the LocalDate representing the first day of the specified month and year."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "First day returned successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid month value")
    })
    public LocalDate firstDayOfMonth(
            @Parameter(description = "Year in YYYY format", example = "2025") @RequestParam int year,
            @Parameter(description = "Month number (1-12)", example = "9") @RequestParam int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }
        return AdvancedDateUtils.firstDayOfMonth(year, month);
    }

    @GetMapping("/age")
    @Operation(
            summary = "Calculate age from date of birth",
            description = "Returns the age in years calculated from the provided date of birth."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Age calculated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid date format for dob")
    })
    public int calculateAge(
            @Parameter(description = "Date of birth in YYYY-MM-DD format", example = "1990-05-20") @RequestParam String dob) {
        try {
            LocalDate dateOfBirth = LocalDate.parse(dob);
            return AdvancedDateUtils.calculateAge(dateOfBirth);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid date format for dob. Expected format: yyyy-MM-dd");
        }
    }
}
