package controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.dateUtilis.com.DateUtilisApplication;
import org.dateUtilis.com.controller.AdvancedDateController;
import org.dateUtilis.com.dateUtilis.AdvancedDateUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = AdvancedDateController.class)
@ContextConfiguration(classes = DateUtilisApplication.class)
public class AdvancedDateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AdvancedDateUtils advancedDateUtils; // optional if you want to mock

    @Test
    void testDaysInMonth() throws Exception {
        mockMvc.perform(get("/api/advanced-date/days-in-month")
                        .param("year", "2025")
                        .param("month", "2"))
                .andExpect(status().isOk())
                .andExpect(content().string("28"));
    }

    @Test
    void testIsLeapYear() throws Exception {
        mockMvc.perform(get("/api/advanced-date/is-leap-year")
                        .param("year", "2024"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    @Test
    void testFirstDayOfMonth() throws Exception {
        String response = mockMvc.perform(get("/api/advanced-date/first-day-of-month")
                        .param("year", "2025")
                        .param("month", "9"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        // Deserialize JSON string into LocalDate
        LocalDate actualDate = objectMapper.readValue(response, LocalDate.class);

        assertEquals(LocalDate.of(2025, 9, 1), actualDate);
    }

    @Test
    void testCalculateAge() throws Exception {
        // For testing, use a fixed date
        mockMvc.perform(get("/api/advanced-date/age")
                        .param("dob", "2000-01-01"))
                .andExpect(status().isOk())
                .andExpect(result -> {
                    int age = Integer.parseInt(result.getResponse().getContentAsString());
                    assert(age > 20); // basic sanity check
                });
    }
}