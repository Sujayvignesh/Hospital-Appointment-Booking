package org.example;

import org.example.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AppointmentController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(AppointmentBookingService.class)
class AppointmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    void healthEndpointShouldWork() throws Exception {
        mockMvc.perform(get("/api/appointments/health"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Hospital Appointment API is running!"
                ));
    }

    @Test
    void getAppointmentsShouldReturnResults() throws Exception {
        mockMvc.perform(get("/api/appointments")
                        .param("patientName", "Arun"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").exists());
    }

    @Test
    void blankPatientNameShouldReturnBadRequest() throws Exception {
        mockMvc.perform(get("/api/appointments")
                        .param("patientName", " "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Bad Request"));
    }

    @Test
    void createAppointmentShouldRejectInvalidRequest() throws Exception {
        String request = """
                {
                    "patientName": "",
                    "doctorName": "Dr. Kumar",
                    "appointmentTime": "2099-01-01T10:00:00"
                }
                """;

        mockMvc.perform(post("/api/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());
    }

    @Test
    void duplicateDoctorAppointmentShouldReturnConflict() throws Exception {
        String firstRequest = """
                {
                    "patientName": "Arun",
                    "doctorName": "Dr. Kumar",
                    "appointmentTime": "2099-01-01T10:00:00"
                }
                """;

        String secondRequest = """
                {
                    "patientName": "Ravi",
                    "doctorName": "Dr. Kumar",
                    "appointmentTime": "2099-01-01T10:00:00"
                }
                """;

        mockMvc.perform(post("/api/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(firstRequest))
                .andExpect(status().isOk());

        mockMvc.perform(post("/api/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(secondRequest))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Conflict"));
    }
}
