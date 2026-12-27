package org.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "patients")
public class PatientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private int age;

    @Column(nullable = false, unique = true, length = 50)
    private String patientId;

    protected PatientEntity() {
    }

    public PatientEntity(String name, int age, String patientId) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }

        if (age <= 0 || age > 120) {
            throw new IllegalArgumentException("Invalid age.");
        }

        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("Patient ID is required.");
        }

        this.name = name;
        this.age = age;
        this.patientId = patientId;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPatientId() {
        return patientId;
    }
}