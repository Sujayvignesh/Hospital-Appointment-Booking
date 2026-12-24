
package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {

    @Test
    void shouldCreateValidAppointment() {
        Appointment appointment = new Appointment(
                "Sujay",
                "Dr. Kumar",
                LocalDateTime.now().plusDays(1)
        );

        assertEquals("Sujay", appointment.getPatientName());
        assertEquals("Dr. Kumar", appointment.getDoctorName());
    }

    @Test
    void shouldRejectEmptyPatientName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Appointment(
                        "",
                        "Dr. Kumar",
                        LocalDateTime.now().plusDays(1)
                )
        );
    }

    @Test
    void shouldRejectPastAppointment() {
        assertThrows(IllegalArgumentException.class, () ->
                new Appointment(
                        "Sujay",
                        "Dr. Kumar",
                        LocalDateTime.now().minusDays(1)
                )
        );
    }
}
