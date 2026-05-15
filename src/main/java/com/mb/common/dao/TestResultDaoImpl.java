package com.mb.common.dao;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.mb.common.entities.TestResult;
import com.mb.common.repository.OrderItemRepository;
import com.mb.common.repository.TestResultRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class TestResultDaoImpl implements TestResultDao {

    private final TestResultRepository testResultRepository;

    public List<TestResult> findByOrderItemId(Long orderItemId) {
        return testResultRepository.findByOrderItemId(orderItemId);
    }

    public TestResult save(TestResult result) {
        return testResultRepository.save(result);
    }

    public List<TestResult> saveAll(List<TestResult> results) {
        return testResultRepository.saveAll(results);
    }

}