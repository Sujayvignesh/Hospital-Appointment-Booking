package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class HospitalCollectionService {

    private final MapRepository<Patient, String> patientRepository =
            new MapRepository<>(Patient::getPatientId);

    private final SetRepository<String> specializationRepository =
            new SetRepository<>();

    private final SortedListRepository<Appointment> appointmentRepository =
            new SortedListRepository<>(
                    Comparator.comparing(Appointment::getAppointmentTime)
            );

    public void registerPatient(Patient patient) {
        patientRepository.save(patient);
    }

    public Patient findPatient(String patientId) {
        return patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found."));
    }

    public void addSpecialization(String specialization) {
        specializationRepository.save(specialization);
    }

    public Set<String> getSpecializations() {
        return specializationRepository.findAll();
    }

    public void addAppointment(Appointment appointment) {
        appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsSortedByTime() {
        return appointmentRepository.findAll();
    }
}