
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HospitalAppointmentBookingTest {

    @Test
    void applicationNameShouldNotBeEmpty() {
        String applicationName = "Hospital Appointment Booking";

        assertNotNull(applicationName);
        assertFalse(applicationName.isBlank());
    }

    @Test
    void appointmentStatusShouldBeValid() {
        String status = "BOOKED";

        assertEquals("BOOKED", status);
    }
}
