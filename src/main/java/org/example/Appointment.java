
package org.example;

import java.time.LocalDateTime;
import java.util.Objects;
public class Appointment {

    private final String patientName;
    private final String doctorName;
    private final LocalDateTime appointmentTime;

    public Appointment(String patientName, String doctorName,
                       LocalDateTime appointmentTime) {

        if (patientName == null || patientName.isBlank()) {
            throw new IllegalArgumentException("Patient name is required.");
        }

        if (doctorName == null || doctorName.isBlank()) {
            throw new IllegalArgumentException("Doctor name is required.");
        }

        if (appointmentTime == null ||
                !appointmentTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Appointment must be scheduled in the future.");
        }

        this.patientName = patientName;
        this.doctorName = doctorName;
        this.appointmentTime = appointmentTime;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Appointment other)) return false;

        return Objects.equals(patientName, other.patientName)
                && Objects.equals(doctorName, other.doctorName)
                && Objects.equals(appointmentTime, other.appointmentTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patientName, doctorName, appointmentTime);
    }
}
