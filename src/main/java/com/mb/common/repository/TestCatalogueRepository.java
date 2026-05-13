package com.mb.common.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.common.entities.TestCatalogue;


public interface TestCatalogueRepository
        extends JpaRepository<TestCatalogue, Long> {

    List<TestCatalogue> findByActiveTrue();

    boolean existsByCode(String code);
}