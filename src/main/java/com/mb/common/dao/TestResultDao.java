
package com.mb.common.dao;

import java.util.List;

import com.mb.common.entities.TestResult;

public interface TestResultDao {

    List<TestResult> findByOrderItemId(Long orderItemId);

    TestResult save(TestResult result);

    List<TestResult> saveAll(List<TestResult> results);

}