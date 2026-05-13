package com.mb.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.common.entities.OrderItem;

public interface OrderItemRepository
                extends JpaRepository<OrderItem, Long> {

}