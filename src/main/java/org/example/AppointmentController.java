
package org.example;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentBookingService bookingService;

    public AppointmentController(AppointmentBookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/health")
    public String health() {
        return "Hospital Appointment API is running!";
    }

    @GetMapping
    public List<String> getAppointments(
            @RequestParam(required = false) String patientName,
            @RequestParam(required = false) String doctorName) {

        if (patientName != null && patientName.isBlank()) {
            throw new IllegalArgumentException(
                    "Patient name cannot be blank.");
        }

        if (doctorName != null && doctorName.isBlank()) {
            throw new IllegalArgumentException(
                    "Doctor name cannot be blank.");
        }

        return List.of(
                        "Patient: Arun, Doctor: Dr. Kumar",
                        "Patient: Ravi, Doctor: Dr. Priya"
                ).stream()
                .filter(a -> patientName == null ||
                        a.toLowerCase().contains(patientName.toLowerCase()))
                .filter(a -> doctorName == null ||
                        a.toLowerCase().contains(doctorName.toLowerCase()))
                .toList();
    }

    @PostMapping
    public String createAppointment(@RequestBody AppointmentRequest request) {

        if (request == null) {
            throw new IllegalArgumentException(
                    "Invalid appointment details.");
        }

        Appointment appointment = new Appointment(
                request.patientName(),
                request.doctorName(),
                request.appointmentTime()
        );

        bookingService.bookAppointment(appointment);

        return "Appointment created successfully for "
                + appointment.getPatientName();
    }
}
