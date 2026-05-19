package com.mb.common.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mb.common.entities.Patient;

public interface PatientRepository
        extends JpaRepository<Patient, Long>, JpaSpecificationExecutor<Patient> {

    boolean existsByMobile(String mobile);

    @Query("SELECT COUNT(p) FROM Patient p WHERE p.createdAt >= :startOfDay")
    Integer countRegisteredToday(@Param("startOfDay") LocalDateTime startOfDay);

    Optional<Patient> findByMobile(String mobile);

}
