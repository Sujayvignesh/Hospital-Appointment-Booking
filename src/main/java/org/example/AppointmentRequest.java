package org.example;

import java.time.LocalDateTime;

public record AppointmentRequest(
        String patientName,
        String doctorName,
        LocalDateTime appointmentTime
) {
}