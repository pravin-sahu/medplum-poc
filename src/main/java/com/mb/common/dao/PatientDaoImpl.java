
package com.mb.common.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.mb.common.entities.Patient;
import com.mb.common.enums.Gender;
import com.mb.common.exception.ResourceNotFound;
import com.mb.common.repository.PatientRepository;
import com.mb.common.specs.PatientSpecification;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class PatientDaoImpl implements PatientDao {

    private final PatientRepository patientRepository;

    public Page<Patient> findAll(Pageable pageable) {
        return patientRepository.findAll(pageable);
    }

    public Patient findById(Long id) {
        return patientRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Patient doesn't exist!"));
    }

    public Patient findByMobile(String mobile) {
        return patientRepository.findByMobile(mobile).orElseThrow(() -> new ResourceNotFound(

                "Patient with mobile" + mobile + " doesn't exist!"));

    }

    public boolean existsByMobile(String mobile) {
        return patientRepository.existsByMobile(mobile);
    }

    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }

    public Page<Patient> search(String keyword, Pageable pageable) {

        Specification<Patient> spec = Specification
                .where(PatientSpecification.hasKeyword(keyword));

        return patientRepository.findAll(spec, pageable);
    }

    public Integer countRegisteredToday() {
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        return patientRepository.countRegisteredToday(startOfDay);
    }

    public Long countAll() {
        return patientRepository.count();
    }

}