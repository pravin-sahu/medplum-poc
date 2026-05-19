package com.mb.common.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mb.common.dao.TestCatalogueDao;
import com.mb.common.dto.CatalogueStatsResponseDTO;
import com.mb.common.dto.TestCatalogueRequestDTO;
import com.mb.common.dto.TestCatalogueResponseDTO;
import com.mb.common.entities.TestCatalogue;
import com.mb.common.exception.DuplicateResourceException;
import com.mb.common.exception.InvalidRequestException;
import com.mb.common.exception.ResourceNotFound;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TestCatalogueImpl implements TestCatalogueService {

    private final TestCatalogueDao testCatalogueDAO;
    private final ModelMapper modelMapper;

    public Page<TestCatalogueResponseDTO> getAll(Pageable pageable) {
        return testCatalogueDAO.findAll(pageable)
                .map(this::toResponseDTO);
    }

    public TestCatalogueResponseDTO getById(Long id) {
        TestCatalogue test = testCatalogueDAO.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Test not found"));
        return toResponseDTO(test);
    }

    public List<TestCatalogueResponseDTO> getAllActive() {
        return testCatalogueDAO.findAllActive()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public Page<TestCatalogueResponseDTO> search(String keyword, Boolean active,
            Boolean qualitative, Pageable pageable) {
        return testCatalogueDAO.search(keyword, active, qualitative, pageable)
                .map(this::toResponseDTO);
    }

    public TestCatalogueResponseDTO create(TestCatalogueRequestDTO request) {

        if (testCatalogueDAO.existsByCode(request.getCode().toUpperCase())) {
            throw new DuplicateResourceException("Test code already exists: " + request.getCode());
        }

        validateRange(request.getRefRangeLow(), request.getRefRangeHigh());

        TestCatalogue test = toEntity(request);
        return toResponseDTO(testCatalogueDAO.save(test));
    }

    public TestCatalogueResponseDTO update(Long id, TestCatalogueRequestDTO request) {
        TestCatalogue test = testCatalogueDAO.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Test not found"));

        if (!test.getCode().equalsIgnoreCase(request.getCode())
                && testCatalogueDAO.existsByCode(request.getCode().toUpperCase())) {
            throw new DuplicateResourceException("Test code already exists: " + request.getCode());
        }

        validateRange(request.getRefRangeLow(), request.getRefRangeHigh());

        test.setName(request.getName());
        test.setCode(request.getCode().toUpperCase());
        test.setUnit(request.getUnit());
        test.setRefRangeLow(request.getRefRangeLow());
        test.setRefRangeHigh(request.getRefRangeHigh());

        return toResponseDTO(testCatalogueDAO.save(test));
    }

    public TestCatalogueResponseDTO deactivate(Long id) {
        TestCatalogue test = testCatalogueDAO.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Test not found"));

        if (!test.isActive()) {
            throw new DuplicateResourceException("Test is already inactive");
        }

        test.setActive(false);
        return toResponseDTO(testCatalogueDAO.save(test));
    }

    public void validateRange(Double low, Double high) {

        if ((low == null) != (high == null)) {
            throw new InvalidRequestException(
                    "Both refRangeLow and refRangeHigh must be provided together, or both left empty");
        }

        if (low != null && low >= high) {
            throw new InvalidRequestException("refRangeLow must be less than refRangeHigh");
        }
    }

    private TestCatalogueResponseDTO toResponseDTO(TestCatalogue test) {
        TestCatalogueResponseDTO dto = modelMapper.map(test, TestCatalogueResponseDTO.class);

        dto.setQualitative(test.getRefRangeLow() == null && test.getRefRangeHigh() == null);
        return dto;
    }

    private TestCatalogue toEntity(TestCatalogueRequestDTO request) {
        TestCatalogue test = modelMapper.map(request, TestCatalogue.class);
        test.setCode(request.getCode().toUpperCase());
        test.setActive(true);
        return test;
    }

    public CatalogueStatsResponseDTO getStats() {
        return new CatalogueStatsResponseDTO(
                testCatalogueDAO.countAll(),
                testCatalogueDAO.countActive(),
                testCatalogueDAO.countInactive());
    }

}