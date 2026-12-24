package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonHierarchyTest {

    @Test
    void shouldCreatePatientSuccessfully() {
        Patient patient = new Patient("Arun", 25, "P101");

        assertEquals("Arun", patient.getName());
        assertEquals(25, patient.getAge());
        assertEquals("P101", patient.getPatientId());
        assertEquals("Patient", patient.getRole());
    }

    @Test
    void shouldCreateDoctorSuccessfully() {
        Doctor doctor = new Doctor("Dr. Kumar", 40, "Cardiology");

        assertEquals("Dr. Kumar", doctor.getName());
        assertEquals("Cardiology", doctor.getSpecialization());
        assertEquals("Doctor", doctor.getRole());
    }

    @Test
    void shouldRejectBlankPersonName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Patient(" ", 25, "P101")
        );
    }

    @Test
    void shouldRejectInvalidAge() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Doctor("Dr. Kumar", 0, "Cardiology")
        );
    }

    @Test
    void shouldRejectBlankPatientId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Patient("Arun", 25, " ")
        );
    }

    @Test
    void shouldRejectBlankSpecialization() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Doctor("Dr. Kumar", 40, " ")
        );
    }
}