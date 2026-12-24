package org.example;

public class Patient extends Person {

    private String patientId;

    public Patient(String name, int age, String patientId) {
        super(name, age);

        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("Patient ID is required.");
        }

        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    @Override
    public String getRole() {
        return "Patient";
    }
}
