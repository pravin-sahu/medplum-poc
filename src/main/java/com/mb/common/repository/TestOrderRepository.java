package com.mb.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.common.entities.TestOrder;



public interface TestOrderRepository
        extends JpaRepository<TestOrder, Long> {

    boolean existsByOrderNumber(String orderNumber);
}