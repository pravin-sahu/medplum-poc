
package com.mb.common.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mb.common.dto.CatalogueStatsResponseDTO;
import com.mb.common.dto.TestCatalogueRequestDTO;
import com.mb.common.dto.TestCatalogueResponseDTO;
import com.mb.common.entities.TestCatalogue;

public interface TestCatalogueService {

    Page<TestCatalogueResponseDTO> getAll(Pageable pageable);

    TestCatalogueResponseDTO getById(Long id);

    List<TestCatalogueResponseDTO> getAllActive();

    Page<TestCatalogueResponseDTO> search(String keyword, Boolean active,
            Boolean qualitative, Pageable pageable);

    TestCatalogueResponseDTO create(TestCatalogueRequestDTO request);

    TestCatalogueResponseDTO update(Long id, TestCatalogueRequestDTO request);

    TestCatalogueResponseDTO deactivate(Long id);

    CatalogueStatsResponseDTO getStats();

}