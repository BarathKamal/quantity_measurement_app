package com.app.quantitymeasurement.controller;

import com.app.quantitymeasurement.repository.QuantityMeasurementJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class QuantityMeasurementControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private QuantityMeasurementJpaRepository repository;

    @BeforeEach
    void clearHistory() {
        repository.deleteAll();
    }

    @Test
    void addEndpointPersistsResultAndMakesItAvailableInHistory() throws Exception {
        mockMvc.perform(post("/api/v1/quantities/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"thisQuantityDTO":{"value":1,"unit":"FEET","measurementType":"LengthUnit"},
                                 "thatQuantityDTO":{"value":12,"unit":"INCHES","measurementType":"LengthUnit"}}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("add"))
                .andExpect(jsonPath("$.resultValue").value(2.0))
                .andExpect(jsonPath("$.resultUnit").value("FEET"));

        mockMvc.perform(get("/api/v1/quantities/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].operation").value("add"));
        mockMvc.perform(get("/api/v1/quantities/count"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(1));
    }

    @Test
    void invalidRequestReturnsStructuredBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/quantities/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Validation Failed"));
    }
}
