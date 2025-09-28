package controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.dateUtilis.com.DateUtilisApplication;
import org.dateUtilis.com.controller.DateCalculatorController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.time.DayOfWeek;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = DateCalculatorController.class)
@ContextConfiguration(classes = DateUtilisApplication.class)
public class DateCalculatorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddDays() throws Exception {
        String response = mockMvc.perform(get("/api/date-calculator/add-days")
                        .param("date", "2025-09-27")
                        .param("days", "5"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        LocalDate actual = objectMapper.readValue(response, LocalDate.class);
        LocalDate expected = LocalDate.of(2025, 10, 2);

        assertEquals(expected, actual);
    }

    @Test
    void testDaysBetween() throws Exception {
        String response = mockMvc.perform(get("/api/date-calculator/days-between")
                        .param("start", "2025-09-01")
                        .param("end", "2025-09-27"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long actual = Long.parseLong(response);
        long expected = 26; // difference between Sep 1 and Sep 27

        assertEquals(expected, actual);
    }

    @Test
    void testNextWeekday() throws Exception {
        String response = mockMvc.perform(get("/api/date-calculator/next-weekday")
                        .param("date", "2025-09-27")  // 2025-09-27 is a Saturday
                        .param("dayOfWeek", DayOfWeek.MONDAY.toString()))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        LocalDate actual = objectMapper.readValue(response, LocalDate.class);
        LocalDate expected = LocalDate.of(2025, 9, 29); // next Monday

        assertEquals(expected, actual);
    }
}
