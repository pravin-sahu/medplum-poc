package com.mb.common.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mb.common.dto.CancelOrderRequestDTO;

import com.mb.common.dto.OrderRequestDTO;
import com.mb.common.dto.OrderResponseDTO;
import com.mb.common.dto.OrderStatsResponseDTO;
import com.mb.common.entities.TestOrder;
import com.mb.common.enums.OrderStatus;

public interface OrderService {

    Page<OrderResponseDTO> getAll(Pageable pageable);

    OrderResponseDTO getById(Long id);

    Page<OrderResponseDTO> search(String keyword,
            OrderStatus status,
            Pageable pageable);

    OrderResponseDTO create(OrderRequestDTO request);

    OrderResponseDTO cancel(Long id, CancelOrderRequestDTO request);

    OrderResponseDTO toResponseDTO(TestOrder order);

    OrderStatsResponseDTO getStats();
        
}