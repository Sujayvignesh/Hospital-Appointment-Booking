package org.example.dto;

public record PatientResponse(
        Long id,
        String name,
        int age,
        String patientId
) {
}