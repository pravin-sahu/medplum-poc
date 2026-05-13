
package com.mb.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.common.entities.TestResult;

public interface TestResultRepository
                extends JpaRepository<TestResult, Long> {

}