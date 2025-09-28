package controller;



import com.fasterxml.jackson.databind.ObjectMapper;
import org.dateUtilis.com.DateUtilisApplication;
import org.dateUtilis.com.controller.DateConverterController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = DateConverterController.class)
@ContextConfiguration(classes = DateUtilisApplication.class)
class DateConverterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testStringToLocalDate() throws Exception {
        String response = mockMvc.perform(get("/api/date-converter/string-to-localdate")
                        .param("date", "27-09-2025")
                        .param("pattern", "dd-MM-yyyy"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        LocalDate actual = objectMapper.readValue(response, LocalDate.class);
        LocalDate expected = LocalDate.of(2025, 9, 27);

        assertEquals(expected, actual);
    }

    @Test
    void testLocalDateToString() throws Exception {
        String response = mockMvc.perform(get("/api/date-converter/localdate-to-string")
                        .param("date", "2025-09-27")
                        .param("pattern", "dd/MM/yyyy"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        // Response is plain string, so no JSON quotes to parse
        assertEquals("27/09/2025", response);
    }
/*
    @Test
    void testDateToLocalDateTime() throws Exception {
        long millis = new Date(1257894000000L).getTime(); // 2009-11-10T00:00:00

        String response = mockMvc.perform(get("/api/date-converter/date-to-localdatetime")
                        .param("millis", String.valueOf(millis)))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        LocalDateTime actual = objectMapper.readValue(response, LocalDateTime.class);
        LocalDateTime expected = LocalDateTime.of(2009, 11, 10, 0, 0);

        assertEquals(expected, actual);
    }

    @Test
    void testLocalDateTimeToDate() throws Exception {
        String response = mockMvc.perform(get("/api/date-converter/localdatetime-to-date")
                        .param("localDateTime", "2025-09-27T10:15:30"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Date actual = objectMapper.readValue(response, Date.class);
        Date expected = java.sql.Timestamp.valueOf("2025-09-27T10:15:30");

        assertEquals(expected, actual);
    }*/
}