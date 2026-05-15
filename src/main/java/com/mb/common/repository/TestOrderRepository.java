package com.mb.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.mb.common.entities.TestOrder;

public interface TestOrderRepository
        extends JpaRepository<TestOrder, Long>, JpaSpecificationExecutor<TestOrder> {

    boolean existsByOrderNumber(String orderNumber);
}