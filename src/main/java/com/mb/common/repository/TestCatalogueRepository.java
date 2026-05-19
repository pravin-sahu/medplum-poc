package com.mb.common.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.mb.common.entities.TestCatalogue;

public interface TestCatalogueRepository
        extends JpaRepository<TestCatalogue, Long>, JpaSpecificationExecutor<TestCatalogue> {

    List<TestCatalogue> findByActiveTrue();

    boolean existsByCode(String code);

    Optional<TestCatalogue> findByCode(String code);

    Integer countByActiveTrue();

    Integer countByActiveFalse();

}