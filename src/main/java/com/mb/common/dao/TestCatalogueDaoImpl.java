package com.mb.common.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.mb.common.entities.TestCatalogue;
import com.mb.common.repository.TestCatalogueRepository;
import com.mb.common.specs.TestCatalogueSpecification;

import lombok.RequiredArgsConstructor;

@Transactional
@Repository
@RequiredArgsConstructor
public class TestCatalogueDaoImpl implements TestCatalogueDao {

    
    private final TestCatalogueRepository testCatalogueRepository;


    public Page<TestCatalogue> findAll(Pageable pageable) {
        return testCatalogueRepository.findAll(pageable);
    }

    
    public Optional<TestCatalogue> findById(Long id) {
        return testCatalogueRepository.findById(id);
    }


    public Optional<TestCatalogue> findByCode(String code) {
        return testCatalogueRepository.findByCode(code);
    }


    public boolean existsByCode(String code) {
        return testCatalogueRepository.existsByCode(code);
    }


    public List<TestCatalogue> findAllActive() {
        Specification<TestCatalogue> spec =
            Specification.where(TestCatalogueSpecification.isActive(true));
        return testCatalogueRepository.findAll(spec);
    }

  
    public Page<TestCatalogue> search(String keyword, Boolean active,
                                      Boolean qualitative, Pageable pageable) {
        Specification<TestCatalogue> spec = Specification
                .where(TestCatalogueSpecification.hasKeyword(keyword))
                .and(TestCatalogueSpecification.isActive(active))
                .and(TestCatalogueSpecification.isQualitative(qualitative));

        return testCatalogueRepository.findAll(spec, pageable);
    }

  
    public TestCatalogue save(TestCatalogue test) {
        return testCatalogueRepository.save(test);
    }

    
public Long countAll() {
    return testCatalogueRepository.count();
}

public Integer countActive() {
    return testCatalogueRepository.countByActiveTrue();
}

public Integer countInactive() {
    return testCatalogueRepository.countByActiveFalse();
}
}