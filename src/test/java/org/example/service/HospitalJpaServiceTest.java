
package org.example.service;

import org.example.entity.PatientEntity;
import org.example.entity.DoctorEntity;
import org.example.entity.AppointmentEntity;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.PatientRepository;
import org.example.repository.DoctorRepository;
import org.example.repository.AppointmentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HospitalJpaServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private HospitalJpaService hospitalService;

    @Test
    void savePatientSuccessfully() {
        when(patientRepository.existsByPatientId("P101"))
                .thenReturn(false);

        when(patientRepository.save(any(PatientEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertNotNull(hospitalService.savePatient("Arun", 25, "P101"));

        verify(patientRepository).save(any(PatientEntity.class));
    }

    @Test
    void rejectDuplicatePatient() {
        when(patientRepository.existsByPatientId("P101"))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> hospitalService.savePatient("Arun", 25, "P101"));

        verify(patientRepository, never()).save(any());
    }

    @Test
    void saveDoctorSuccessfully() {
        when(doctorRepository.save(any(DoctorEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertNotNull(hospitalService.saveDoctor("Kumar", 40, "Cardiology"));

        verify(doctorRepository).save(any(DoctorEntity.class));
    }

    @Test
    void bookAppointmentSuccessfully() {
        when(patientRepository.findById(1L))
                .thenReturn(Optional.of(mock(PatientEntity.class)));

        when(doctorRepository.findById(2L))
                .thenReturn(Optional.of(mock(DoctorEntity.class)));

        when(appointmentRepository.save(any(AppointmentEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        LocalDateTime time = LocalDateTime.now().plusDays(1);

        assertNotNull(hospitalService.bookAppointment(1L, 2L, time));

        verify(appointmentRepository).save(any(AppointmentEntity.class));
    }

    @Test
    void rejectAppointmentWhenPatientNotFound() {
        when(patientRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> hospitalService.bookAppointment(
                        1L, 2L, LocalDateTime.now()));

        verify(appointmentRepository, never()).save(any());
    }

    @Test
    void rejectAppointmentWhenDoctorNotFound() {
        when(patientRepository.findById(1L))
                .thenReturn(Optional.of(mock(PatientEntity.class)));

        when(doctorRepository.findById(2L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> hospitalService.bookAppointment(
                        1L, 2L, LocalDateTime.now()));

        verify(appointmentRepository, never()).save(any());
    }

    @Test
    void getPatientAppointmentsSuccessfully() {
        when(patientRepository.existsById(1L)).thenReturn(true);
        when(appointmentRepository.findAppointmentsByPatientId(1L))
                .thenReturn(List.of());

        assertNotNull(hospitalService.getPatientAppointments(1L));

        verify(appointmentRepository).findAppointmentsByPatientId(1L);
    }

    @Test
    void rejectAppointmentsForMissingPatient() {
        when(patientRepository.existsById(999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class,
                () -> hospitalService.getPatientAppointments(999L));

        verify(appointmentRepository, never())
                .findAppointmentsByPatientId(anyLong());
    }

    @Test
    void rejectInvalidDoctorTimeRange() {
        when(doctorRepository.existsById(2L)).thenReturn(true);

        LocalDateTime start = LocalDateTime.now().plusDays(2);
        LocalDateTime end = LocalDateTime.now();

        assertThrows(IllegalArgumentException.class,
                () -> hospitalService.getDoctorAppointments(2L, start, end));

        verify(appointmentRepository, never())
                .findDoctorAppointmentsBetween(anyLong(), any(), any());
    }
}
