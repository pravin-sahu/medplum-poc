
package com.mb.common.dao;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mb.common.entities.Patient;
import com.mb.common.enums.Gender;

public interface PatientDao {

    Page<Patient> findAll(Pageable pageable);

    Patient findById(Long id);

    Patient findByMobile(String mobile);

    boolean existsByMobile(String mobile);

    Page<Patient> search(String keyword,
            Pageable pageable);

    Patient save(Patient patient);

    Integer countRegisteredToday();

    Long countAll();

}