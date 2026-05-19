package com.mb.common.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mb.common.entities.TestCatalogue;

public interface TestCatalogueDao {

    Page<TestCatalogue> findAll(Pageable pageable);

    Optional<TestCatalogue> findById(Long id);

    Optional<TestCatalogue> findByCode(String code);

    boolean existsByCode(String code);

    List<TestCatalogue> findAllActive();

    Page<TestCatalogue> search(String keyword, Boolean active,
            Boolean qualitative, Pageable pageable);

    TestCatalogue save(TestCatalogue test);

    Long countAll();

    Integer countActive();

    Integer countInactive();
}