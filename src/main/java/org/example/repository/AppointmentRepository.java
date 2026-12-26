package org.example.repository;

import org.example.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<AppointmentEntity, Long> {

    @Query("""
            SELECT a FROM AppointmentEntity a
            JOIN FETCH a.patient
            JOIN FETCH a.doctor
            WHERE a.patient.id = :patientId
            ORDER BY a.appointmentTime DESC
            """)
    List<AppointmentEntity> findAppointmentsByPatientId(
            @Param("patientId") Long patientId);

    @Query("""
        SELECT a FROM AppointmentEntity a
        JOIN FETCH a.patient
        JOIN FETCH a.doctor
        WHERE a.doctor.id = :doctorId
        AND a.appointmentTime >= :startTime
        AND a.appointmentTime <= :endTime
        ORDER BY a.appointmentTime
        """)
    List<AppointmentEntity> findDoctorAppointmentsBetween(
            @Param("doctorId") Long doctorId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);
}