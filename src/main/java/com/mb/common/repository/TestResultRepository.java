
package com.mb.common.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.common.entities.TestResult;

public interface TestResultRepository
        extends JpaRepository<TestResult, Long> {

    List<TestResult> findByOrderItemId(Long orderItemId);

    Optional<TestResult> findByOrderItemId_Id(Long orderItemId);

    

}