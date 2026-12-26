
package org.example.service;

import org.example.entity.PatientEntity;
import org.example.entity.DoctorEntity;
import org.example.entity.AppointmentEntity;
import org.example.repository.PatientRepository;
import org.example.repository.DoctorRepository;
import org.example.repository.AppointmentRepository;
import org.example.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class HospitalJpaService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public HospitalJpaService(
            PatientRepository patientRepository,
            DoctorRepository doctorRepository,
            AppointmentRepository appointmentRepository) {

        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public PatientEntity savePatient(
            String name, int age, String patientId) {

        if (patientRepository.existsByPatientId(patientId)) {
            throw new IllegalArgumentException(
                    "Patient ID already exists.");
        }

        return patientRepository.save(
                new PatientEntity(name, age, patientId));
    }

    public DoctorEntity saveDoctor(
            String name, int age, String specialization) {

        return doctorRepository.save(
                new DoctorEntity(name, age, specialization));
    }

    public AppointmentEntity bookAppointment(
            Long patientId,
            Long doctorId,
            LocalDateTime appointmentTime) {

        PatientEntity patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found."));

        DoctorEntity doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found."));

        return appointmentRepository.save(
                new AppointmentEntity(
                        patient, doctor, appointmentTime));
    }

    @Transactional(readOnly = true)
    public List<AppointmentEntity> getPatientAppointments(
            Long patientId) {

        if (!patientRepository.existsById(patientId)) {
            throw new ResourceNotFoundException(
                    "Patient not found.");
        }

        return appointmentRepository
                .findAppointmentsByPatientId(patientId);
    }

    @Transactional(readOnly = true)
    public List<AppointmentEntity> getDoctorAppointments(
            Long doctorId,
            LocalDateTime startTime,
            LocalDateTime endTime) {

        if (!doctorRepository.existsById(doctorId)) {
            throw new ResourceNotFoundException(
                    "Doctor not found.");
        }

        if (startTime == null || endTime == null ||
                startTime.isAfter(endTime)) {
            throw new IllegalArgumentException(
                    "Invalid appointment time range.");
        }

        return appointmentRepository
                .findDoctorAppointmentsBetween(
                        doctorId, startTime, endTime);
    }
}
