package com.mb.common.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mb.common.dao.OrderDao;
import com.mb.common.dao.OrderItemDao;
import com.mb.common.dao.TestResultDao;
import com.mb.common.dto.OrderResponseDTO;
import com.mb.common.dto.ResultItemRequestDTO;
import com.mb.common.dto.ResultSubmitRequestDTO;
import com.mb.common.entities.OrderItem;
import com.mb.common.entities.TestCatalogue;
import com.mb.common.entities.TestOrder;
import com.mb.common.entities.TestResult;
import com.mb.common.enums.OrderStatus;
import com.mb.common.enums.ResultFlag;
import com.mb.common.exception.InvalidRequestException;
import com.mb.common.exception.ResourceNotFound;

import lombok.RequiredArgsConstructor;

@Service    
@RequiredArgsConstructor
@Transactional
public class ResultServiceImpl implements ResultService {

    private final OrderDao orderDAO;
    private final OrderItemDao orderItemDAO;
    private final TestResultDao resultDAO;
    private final FlaggingService flaggingService;
    private final OrderService orderService;

    public OrderResponseDTO submitResults(Long orderId,
            ResultSubmitRequestDTO request) {

        TestOrder order = orderDAO.findById(orderId);
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new InvalidRequestException(
                    "Results can only be submitted for PENDING orders. " +
                            "Current status: " + order.getStatus());
        }

        Map<Long, OrderItem> orderItemMap = order.getOrderItems()
                .stream()
                .collect(Collectors.toMap(OrderItem::getId, item -> item));

        List<Long> submittedItemIds = request.getResults()
                .stream()
                .map(ResultItemRequestDTO::getOrderItemId)
                .toList();

        submittedItemIds.forEach(itemId -> {
            if (!orderItemMap.containsKey(itemId)) {
                throw new InvalidRequestException(
                        "Order item " + itemId + " does not belong to order " + orderId);
            }
        });

        if (submittedItemIds.size() != order.getOrderItems().size()) {
            throw new InvalidRequestException(
                    "All " + order.getOrderItems().size() +
                            " tests must have results submitted together");
        }

        List<TestResult> results = new ArrayList<>();

        for (ResultItemRequestDTO resultRequest : request.getResults()) {
            OrderItem item = orderItemMap.get(resultRequest.getOrderItemId());
            TestCatalogue test = item.getTest();

            ResultFlag flag = flaggingService.computeFlag(
                    resultRequest.getResultValue(),
                    test.getRefRangeLow(),
                    test.getRefRangeHigh());

            TestResult result = new TestResult();
            result.setOrderItem(item);
            result.setResultValue(resultRequest.getResultValue());
            result.setFlag(flag);
            results.add(result);
        }

        resultDAO.saveAll(results);

        order.setStatus(OrderStatus.REPORTED);
        order.setReportedAt(LocalDateTime.now());

        try {
            TestOrder saved = orderDAO.save(order);
            return orderService.toResponseDTO(saved);
        } catch (ObjectOptimisticLockingFailureException e) {

            throw new InvalidRequestException(
                    "Results were already submitted for this order by another user");
        }
    }

}