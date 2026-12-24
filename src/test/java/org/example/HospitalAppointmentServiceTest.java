package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HospitalAppointmentServiceTest {

    @Test
    void shouldBookAppointmentSuccessfully() {
        Patient patient = new Patient("Arun", 25, "P101");
        Doctor doctor = new Doctor("Dr. Kumar", 40, "Cardiology");

        HospitalAppointmentService service =
                new HospitalAppointmentService();

        assertDoesNotThrow(
                () -> service.bookAppointment(patient, doctor)
        );
    }

    @Test
    void shouldRejectNullPatient() {
        Doctor doctor = new Doctor("Dr. Kumar", 40, "Cardiology");
        HospitalAppointmentService service =
                new HospitalAppointmentService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.bookAppointment(null, doctor)
        );
    }

    @Test
    void shouldRejectNullDoctor() {
        Patient patient = new Patient("Arun", 25, "P101");
        HospitalAppointmentService service =
                new HospitalAppointmentService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.bookAppointment(patient, null)
        );
    }
}