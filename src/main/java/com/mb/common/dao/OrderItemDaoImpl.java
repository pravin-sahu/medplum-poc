

package com.mb.common.dao;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.mb.common.entities.OrderItem;
import com.mb.common.repository.OrderItemRepository;

import lombok.RequiredArgsConstructor;

@Repository
@Transactional
@RequiredArgsConstructor
public class OrderItemDaoImpl  implements OrderItemDao{

     private final OrderItemRepository orderItemRepository;
    public List<OrderItem> findByOrderId(Long orderId) {
        return orderItemRepository.findByTestOrderId(orderId);
    }

    
    public OrderItem save(OrderItem item) {
        return orderItemRepository.save(item);
    }

    
    public List<OrderItem> saveAll(List<OrderItem> items) {
        return orderItemRepository.saveAll(items);
    }
}