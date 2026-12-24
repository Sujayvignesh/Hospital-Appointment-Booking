package org.example;

public class Doctor extends Person {

    private String specialization;

    public Doctor(String name, int age, String specialization) {
        super(name, age);

        if (specialization == null || specialization.isBlank()) {
            throw new IllegalArgumentException("Specialization is required.");
        }

        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public String getRole() {
        return "Doctor";
    }
}