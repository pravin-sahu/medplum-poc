package com.mb.common.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mb.common.entities.TestOrder;
import com.mb.common.enums.OrderStatus;

public interface TestOrderRepository
        extends JpaRepository<TestOrder, Long>, JpaSpecificationExecutor<TestOrder> {

    @EntityGraph(attributePaths = { "patient", "orderItems", "orderItems.test" })
    Page<TestOrder> findAll(Pageable pageable);

    @EntityGraph(attributePaths = { "patient", "orderItems", "orderItems.test" })
    Page<TestOrder> findAll(Specification spec, Pageable pageable);

    Optional<TestOrder> findByOrderNumber(String orderNumber);

    boolean existsByOrderNumber(String orderNumber);

    @EntityGraph(attributePaths = { "patient", "orderItems", "orderItems.test", "orderItems.result" })
    Optional<TestOrder> findById(Long id);

    Integer countByStatus(OrderStatus status);

    @Query("SELECT COUNT(o) FROM TestOrder o WHERE o.createdAt >= :startOfDay")
    Integer countCreatedToday(@Param("startOfDay") LocalDateTime startOfDay);
}