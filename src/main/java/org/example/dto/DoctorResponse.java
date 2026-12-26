package org.example.dto;

public record DoctorResponse(
        Long id,
        String name,
        int age,
        String specialization
) {
}