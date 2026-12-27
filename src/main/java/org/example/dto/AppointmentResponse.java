package org.example.dto;

import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        String patientName,
        String doctorName,
        LocalDateTime appointmentTime
) {
}