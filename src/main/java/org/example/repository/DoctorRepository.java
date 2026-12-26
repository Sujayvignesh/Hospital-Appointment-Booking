package org.example.repository;

import org.example.entity.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository
        extends JpaRepository<DoctorEntity, Long> {

    List<DoctorEntity> findBySpecializationIgnoreCase(
            String specialization);

    List<DoctorEntity> findByNameContainingIgnoreCase(String name);
}