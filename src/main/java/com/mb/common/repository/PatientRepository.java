package com.mb.common.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.mb.common.entities.Patient;

public interface PatientRepository
        extends JpaRepository<Patient, Long>,JpaSpecificationExecutor<Patient>  {

    boolean existsByMobile(String mobile);

    Optional<Patient> findByMobile(String mobile);


}
