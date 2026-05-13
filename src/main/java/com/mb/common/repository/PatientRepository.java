package com.mb.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.common.entities.Patient;

public interface PatientRepository
        extends JpaRepository<Patient, Long> {

    boolean existsByMobile(String mobile);
}