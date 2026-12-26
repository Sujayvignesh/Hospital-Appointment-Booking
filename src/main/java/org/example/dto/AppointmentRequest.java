package org.example.dto;

import java.time.LocalDateTime;

public record AppointmentRequest(
        Long patientId,
        Long doctorId,
        LocalDateTime appointmentTime
) {
    public AppointmentRequest {
        if (patientId == null || patientId <= 0) {
            throw new IllegalArgumentException("Invalid patient ID.");
        }

        if (doctorId == null || doctorId <= 0) {
            throw new IllegalArgumentException("Invalid doctor ID.");
        }

        if (appointmentTime == null ||
                !appointmentTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Appointment must be in the future.");
        }
    }
}