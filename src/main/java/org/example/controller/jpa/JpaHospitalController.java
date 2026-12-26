package org.example.controller.jpa;

import org.example.dto.*;
import org.example.entity.*;
import org.example.service.HospitalJpaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/jpa")
public class JpaHospitalController {

    private final HospitalJpaService hospitalJpaService;

    public JpaHospitalController(HospitalJpaService hospitalJpaService) {
        this.hospitalJpaService = hospitalJpaService;
    }

    @PostMapping("/patients")
    @ResponseStatus(HttpStatus.CREATED)
    public PatientResponse createPatient(
            @RequestBody PatientRequest request) {

        PatientEntity patient = hospitalJpaService.savePatient(
                request.name(), request.age(), request.patientId());

        return new PatientResponse(
                patient.getId(), patient.getName(),
                patient.getAge(), patient.getPatientId());
    }

    @PostMapping("/doctors")
    @ResponseStatus(HttpStatus.CREATED)
    public DoctorResponse createDoctor(
            @RequestBody DoctorRequest request) {

        DoctorEntity doctor = hospitalJpaService.saveDoctor(
                request.name(), request.age(), request.specialization());

        return new DoctorResponse(
                doctor.getId(), doctor.getName(),
                doctor.getAge(), doctor.getSpecialization());
    }

    @PostMapping("/appointments")
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentResponse bookAppointment(
            @RequestBody AppointmentRequest request) {

        AppointmentEntity appointment =
                hospitalJpaService.bookAppointment(
                        request.patientId(),
                        request.doctorId(),
                        request.appointmentTime());

        return toResponse(appointment);
    }

    @GetMapping("/patients/{patientId}/appointments")
    public List<AppointmentResponse> getPatientAppointments(
            @PathVariable Long patientId) {

        return hospitalJpaService
                .getPatientAppointments(patientId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/doctors/{doctorId}/appointments")
    public List<AppointmentResponse> getDoctorAppointments(
            @PathVariable Long doctorId,
            @RequestParam LocalDateTime startTime,
            @RequestParam LocalDateTime endTime) {

        return hospitalJpaService
                .getDoctorAppointments(doctorId, startTime, endTime)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private AppointmentResponse toResponse(
            AppointmentEntity appointment) {

        return new AppointmentResponse(
                appointment.getId(),
                appointment.getPatient().getName(),
                appointment.getDoctor().getName(),
                appointment.getAppointmentTime());
    }
}