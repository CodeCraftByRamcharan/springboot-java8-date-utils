package controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.dateUtilis.com.DateUtilisApplication;
import org.dateUtilis.com.controller.TimeZoneController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = TimeZoneController.class)
@ContextConfiguration(classes = DateUtilisApplication.class)
public class TimeZoneControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testConvertTimeZone() throws Exception {
        String response = mockMvc.perform(get("/api/timezone/convert")
                        .param("dateTime", "2025-09-27T10:00:00")
                        .param("fromZone", "America/New_York")
                        .param("toZone", "Europe/London"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        LocalDateTime actual = objectMapper.readValue(response, LocalDateTime.class);

        // NY 10:00 -> London 15:00 (5 hour difference in September)
        LocalDateTime expected = LocalDateTime.of(2025, 9, 27, 15, 0);

        assertEquals(expected, actual);
    }

    @Test
    void testGetCurrentTime() throws Exception {
        String response = mockMvc.perform(get("/api/timezone/current-time")
                        .param("zone", "Asia/Tokyo"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        LocalDateTime actual = objectMapper.readValue(response, LocalDateTime.class);

        // Just check that we actually got a valid datetime back
        assertTrue(actual.getYear() >= 2025); // should be current/future year
    }

    @Test
    void testFormatInTimeZone() throws Exception {
        String response = mockMvc.perform(get("/api/timezone/format")
                        .param("dateTime", "2025-09-27T10:00:00")
                        .param("zone", "Europe/Paris")
                        .param("pattern", "dd/MM/yyyy HH:mm"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertEquals("27/09/2025 10:00", response.replace("\"", ""));
    }

    @Test
    void testListZones() throws Exception {
        String response = mockMvc.perform(get("/api/timezone/list-zones"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Set<String> zones = objectMapper.readValue(response, Set.class);

        assertTrue(zones.contains("America/New_York"));
        assertTrue(zones.contains("Asia/Tokyo"));
    }
}
