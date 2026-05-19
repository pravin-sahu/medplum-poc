package com.mb.common.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.mb.common.entities.TestOrder;
import com.mb.common.enums.OrderStatus;
import com.mb.common.exception.ResourceNotFound;
import com.mb.common.repository.OrderItemRepository;
import com.mb.common.repository.TestOrderRepository;
import com.mb.common.specs.OrderSpecification;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class OrderDaoImpl implements OrderDao {

    private final TestOrderRepository orderRepository;

    public Page<TestOrder> findAll(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

    public TestOrder findById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Order Not Found!"));
    }

    public TestOrder findByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFound("Order Not Found!"));
    }

    public boolean existsByOrderNumber(String orderNumber) {
        return orderRepository.existsByOrderNumber(orderNumber);
    }

    public Page<TestOrder> search(String keyword, OrderStatus status, Pageable pageable) {
        Specification<TestOrder> spec = Specification
                .where(OrderSpecification.hasKeyword(keyword))
                .and(OrderSpecification.hasStatus(status));
        return orderRepository.findAll(spec, pageable);
    }

    public TestOrder save(TestOrder order) {
        return orderRepository.save(order);
    }

    public long countByStatus(OrderStatus status) {
        return orderRepository.countByStatus(status);
    }

    public Long countAll() {
        return orderRepository.count();
    }

    public Integer countCreatedToday() {
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        return orderRepository.countCreatedToday(startOfDay);
    }
}