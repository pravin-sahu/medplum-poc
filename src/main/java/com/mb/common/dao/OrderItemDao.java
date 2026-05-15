
package com.mb.common.dao;

import java.util.List;

import com.mb.common.entities.OrderItem;

public interface OrderItemDao {

    List<OrderItem> findByOrderId(Long orderId);

    OrderItem save(OrderItem item);

    List<OrderItem> saveAll(List<OrderItem> items);
}