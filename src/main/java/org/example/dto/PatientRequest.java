package org.example.dto;

public record PatientRequest(
        String name,
        int age,
        String patientId
) {
    public PatientRequest {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }

        if (age <= 0 || age > 120) {
            throw new IllegalArgumentException("Invalid age.");
        }

        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("Patient ID is required.");
        }
    }
}