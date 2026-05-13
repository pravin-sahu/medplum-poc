
package com.mb.common.service;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mb.common.dao.PatientDao;
import com.mb.common.dto.PatientRequestDTO;
import com.mb.common.dto.PatientResponseDTO;
import com.mb.common.entities.Patient;
import com.mb.common.exception.DuplicateResourceException;
import com.mb.common.repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {


    private final PatientDao patientDao;
    private final ModelMapper modelMapper;

    public Page<PatientResponseDTO> getAll(Pageable pageable) {
        return patientDao.findAll(pageable)
                .map(p -> modelMapper.map(p, PatientResponseDTO.class));
    }

    public PatientResponseDTO getById(Long id) {
        Patient patient = patientDao.findById(id);
                
        return modelMapper.map(patient, PatientResponseDTO.class);
    }

    public PatientResponseDTO create(PatientRequestDTO request) {
       
        if (patientDao.existsByMobile(request.getMobile())) {
            throw new DuplicateResourceException("Mobile number already registered");
        }

        Patient patient = modelMapper.map(request, Patient.class);
        return modelMapper.map(patientDao.save(patient), PatientResponseDTO.class);
    }

    public PatientResponseDTO update(Long id, PatientRequestDTO request) {
        Patient patient = patientDao.findById(id);
       
        if (!patient.getMobile().equals(request.getMobile())
                && patientDao.existsByMobile(request.getMobile())) {
            throw new DuplicateResourceException("Mobile number already registered");
        }

        modelMapper.map(request, patient); 
        return modelMapper.map(patientDao.save(patient), PatientResponseDTO.class);
    }

    public Page<PatientResponseDTO> search(String keyword, Pageable pageable) {
        return patientDao.search(keyword, pageable)
                .map(p -> modelMapper.map(p, PatientResponseDTO.class));
    }
}