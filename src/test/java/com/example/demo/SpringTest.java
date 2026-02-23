package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class SpringTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testShowPage() throws Exception {
        mockMvc.perform(get("/showPage"))
            .andExpect(status().isOk())
            .andExpect(view().name("showPage"));
    }

    @Test
    void testViewReportPage() throws Exception {
        mockMvc.perform(get("/viewReport"))
            .andExpect(status().isOk())
            .andExpect(view().name("viewReport"));
    }

    @Test
    void testToInvokeSubmitSurveyInSurveyService() throws Exception {
        mockMvc.perform(post("/showPage")
            .param("name", "Test User")
            .param("emailId", "test@example.com")
            .param("ratingForBKJ", "5.0")
            .param("ratingForCFG", "3.0")
            .param("ratingForOthers", "2.0"))
            .andExpect(status().isOk())
            .andExpect(view().name("showPage"));
    }
}
