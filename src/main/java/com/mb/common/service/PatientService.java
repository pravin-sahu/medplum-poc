
package com.mb.common.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mb.common.dto.PatientRequestDTO;
import com.mb.common.dto.PatientResponseDTO;
import com.mb.common.dto.PatientStatsResponseDTO;
import com.mb.common.entities.Patient;

public interface PatientService {

    Page<PatientResponseDTO> getAll(Pageable pageable);

    PatientResponseDTO getById(Long id);

    PatientResponseDTO create(PatientRequestDTO request);

    PatientResponseDTO update(Long id, PatientRequestDTO request);

    Page<PatientResponseDTO> search(String keyword,

            Pageable pageable);

    PatientStatsResponseDTO getStats();
}