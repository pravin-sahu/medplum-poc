package com.mb.common.dao;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mb.common.entities.TestOrder;
import com.mb.common.enums.OrderStatus;

public interface OrderDao {

    Page<TestOrder> findAll(Pageable pageable);

    TestOrder findById(Long id);

    TestOrder findByOrderNumber(String orderNumber);

    boolean existsByOrderNumber(String orderNumber);

    Page<TestOrder> search(String keyword, OrderStatus status, Pageable pageable);

    TestOrder save(TestOrder order);

    long countByStatus(OrderStatus status);

    Long countAll();

    Integer countCreatedToday();
}