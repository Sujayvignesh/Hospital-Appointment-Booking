package org.example.dto;

public record DoctorRequest(
        String name,
        int age,
        String specialization
) {
    public DoctorRequest {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }

        if (age <= 0 || age > 120) {
            throw new IllegalArgumentException("Invalid age.");
        }

        if (specialization == null || specialization.isBlank()) {
            throw new IllegalArgumentException(
                    "Specialization is required.");
        }
    }
}