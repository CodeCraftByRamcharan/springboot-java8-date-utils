package controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.dateUtilis.com.DateUtilisApplication;
import org.dateUtilis.com.controller.BusinessCalendarController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(controllers = BusinessCalendarController.class)
@ContextConfiguration(classes = DateUtilisApplication.class)
public class BusinessCalendarControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddHolidays() throws Exception {
        List<String> holidays = List.of("2025-12-25", "2025-01-01");

        mockMvc.perform(post("/api/business-calendar/add-holidays")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(holidays)))
                .andExpect(status().isOk())
                .andExpect(content().string("Holidays added!"));
    }

    @Test
    void testIsWorkingDay() throws Exception {
        // First add a holiday
        List<String> holidays = List.of("2025-12-25");
        mockMvc.perform(post("/api/business-calendar/add-holidays")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(holidays)))
                .andExpect(status().isOk());

        // Test: 2025-12-25 is holiday -> not a working day
        mockMvc.perform(get("/api/business-calendar/is-working-day")
                        .param("date", "2025-12-25"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));

        // Test: 2025-12-26 should be a working day (if not weekend)
        mockMvc.perform(get("/api/business-calendar/is-working-day")
                        .param("date", "2025-12-26"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    @Test
    void testNextWorkingDay() throws Exception {
        // Add 2025-12-25 as a holiday
        List<String> holidays = List.of("2025-12-25");
        mockMvc.perform(post("/api/business-calendar/add-holidays")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(holidays)))
                .andExpect(status().isOk());

        // 2025-12-25 (holiday) -> next working day expected 2025-12-26
        String response = mockMvc.perform(get("/api/business-calendar/next-working-day")
                        .param("date", "2025-12-25"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        LocalDate actualDate = objectMapper.readValue(response, LocalDate.class);
        LocalDate expectedDate = LocalDate.of(2025, 12, 26);

        org.junit.jupiter.api.Assertions.assertEquals(expectedDate, actualDate);
    }
}
