package org.example;

import java.util.ArrayList;
import java.util.List;

public class HospitalAppointmentService implements AppointmentOperations {

    private final List<String> appointments = new ArrayList<>();

    @Override
    public void bookAppointment(Patient patient, Doctor doctor) {

        if (patient == null || doctor == null) {
            throw new IllegalArgumentException(
                    "Patient and doctor details are required."
            );
        }

        String appointment = "Patient: " + patient.getName()
                + ", Doctor: " + doctor.getName()
                + ", Specialization: " + doctor.getSpecialization();

        appointments.add(appointment);

        System.out.println("Appointment booked successfully.");
    }

    @Override
    public void displayAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }

        for (String appointment : appointments) {
            System.out.println(appointment);
        }
    }
}