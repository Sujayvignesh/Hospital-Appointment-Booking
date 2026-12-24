package org.example;

public class HospitalAppointmentBooking {

    public static void main(String[] args) {

        long startTime = System.nanoTime();

        Patient patient = new Patient("Arun", 25, "P101");

        Doctor doctor = new Doctor(
                "Dr. Kumar", 40, "Cardiology"
        );

        // Polymorphism: interface reference to implementation object
        AppointmentOperations service =
                new HospitalAppointmentService();

        service.bookAppointment(patient, doctor);
        service.displayAppointments();

        System.out.println("Patient Role: " + patient.getRole());
        System.out.println("Doctor Role: " + doctor.getRole());

        long endTime = System.nanoTime();

        double executionTimeMs = (endTime - startTime) / 1_000_000.0;

        System.out.printf(
                "Execution Time: %.3f ms%n",
                executionTimeMs
        );
    }
}