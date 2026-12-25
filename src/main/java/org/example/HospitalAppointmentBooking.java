package org.example;

import java.time.LocalDateTime;

public class HospitalAppointmentBooking {

    public static void main(String[] args) {

        long startTime = System.nanoTime();

        HospitalCollectionService service =
                new HospitalCollectionService();

        // MAP: Register and find patients
        Patient patient = new Patient("Arun", 25, "P101");
        service.registerPatient(patient);

        System.out.println("Patient Found: "
                + service.findPatient("P101").getName());

        // SET: Store unique specializations
        service.addSpecialization("Cardiology");
        service.addSpecialization("Neurology");
        service.addSpecialization("Cardiology");

        System.out.println("Unique Specializations: "
                + service.getSpecializations());

        // SORTED LIST: Store appointments by time
        Appointment later = new Appointment(
                "Arun", "Dr. Kumar",
                LocalDateTime.now().plusDays(3)
        );

        Appointment earlier = new Appointment(
                "Ravi", "Dr. Priya",
                LocalDateTime.now().plusDays(1)
        );

        service.addAppointment(later);
        service.addAppointment(earlier);

        System.out.println("Appointments Sorted by Time:");

        for (Appointment appointment :
                service.getAppointmentsSortedByTime()) {

            System.out.println(
                    appointment.getPatientName() + " - "
                            + appointment.getAppointmentTime()
            );
        }

        long endTime = System.nanoTime();

        double executionTime =
                (endTime - startTime) / 1_000_000.0;

        System.out.printf("Execution Time: %.3f ms%n", executionTime);
    }
}