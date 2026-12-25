
package org.example;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentBookingService {

    private final List<Appointment> appointments = new ArrayList<>();

    public Appointment bookAppointment(Appointment appointment) {

        boolean duplicate = appointments.stream()
                .anyMatch(existing ->
                        existing.getDoctorName().equalsIgnoreCase(
                                appointment.getDoctorName())
                                && existing.getAppointmentTime().equals(
                                appointment.getAppointmentTime()));

        if (duplicate) {
            throw new IllegalStateException(
                    "This doctor already has an appointment at this time.");
        }

        appointments.add(appointment);
        return appointment;
    }
}
