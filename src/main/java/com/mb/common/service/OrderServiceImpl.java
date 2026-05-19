package com.mb.common.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mb.common.dao.OrderDao;
import com.mb.common.dao.OrderItemDao;
import com.mb.common.dao.PatientDao;
import com.mb.common.dao.TestCatalogueDao;
import com.mb.common.dto.CancelOrderRequestDTO;
import com.mb.common.dto.OrderItemResponseDTO;
import com.mb.common.dto.OrderRequestDTO;
import com.mb.common.dto.OrderResponseDTO;
import com.mb.common.dto.OrderStatsResponseDTO;
import com.mb.common.entities.OrderItem;
import com.mb.common.entities.Patient;
import com.mb.common.entities.TestCatalogue;
import com.mb.common.entities.TestOrder;
import com.mb.common.enums.OrderStatus;
import com.mb.common.exception.DuplicateResourceException;
import com.mb.common.exception.InvalidRequestException;
import com.mb.common.exception.ResourceNotFound;
import com.mb.common.utils.OrderNumberGenerator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {
    private final OrderDao orderDAO;
    private final OrderItemDao orderItemDAO;
    private final PatientDao patientDAO;
    private final TestCatalogueDao testCatalogueDAO;
    private final OrderNumberGenerator orderNumberGenerator;

    public Page<OrderResponseDTO> getAll(Pageable pageable) {
        return orderDAO.findAll(pageable)
                .map(this::toResponseDTO);
    }

    public OrderResponseDTO getById(Long id) {
        TestOrder order = orderDAO.findById(id);

        return toResponseDTO(order);
    }

    public Page<OrderResponseDTO> search(String keyword,
            OrderStatus status,
            Pageable pageable) {
        return orderDAO.search(keyword, status, pageable)
                .map(this::toResponseDTO);
    }

    public OrderResponseDTO create(OrderRequestDTO request) {

        Patient patient = patientDAO.findById(request.getPatientId());

        List<TestCatalogue> tests = request.getTestIds().stream()
                .map(testId -> testCatalogueDAO.findById(testId)
                        .orElseThrow(() -> new ResourceNotFound("Test not found: " + testId)))
                .toList();

        tests.forEach(test -> {
            if (!test.isActive()) {
                throw new InvalidRequestException("Test is inactive: " + test.getName());
            }
        });

        long distinctCount = request.getTestIds().stream().distinct().count();
        if (distinctCount != request.getTestIds().size()) {
            throw new DuplicateResourceException("Duplicate tests in order are not allowed");
        }

        TestOrder order = new TestOrder();
        order.setOrderNumber(orderNumberGenerator.generate());
        order.setPatient(patient);
        order.setStatus(OrderStatus.PENDING);
        order.setCollectedAt(LocalDateTime.now());

        List<OrderItem> items = tests.stream().map(test -> {
            OrderItem item = new OrderItem();
            item.setTestOrder(order);
            item.setTest(test);
            return item;
        }).toList();

        order.setOrderItems(items);

        return toResponseDTO(orderDAO.save(order));
    }

    public OrderResponseDTO cancel(Long id, CancelOrderRequestDTO request) {
        TestOrder order = orderDAO.findById(id);

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new InvalidRequestException(
                    "Only PENDING orders can be cancelled. Current status: " + order.getStatus());
        }

        order.setStatus(OrderStatus.CANCELLED);
        order.setCancelReason(request.getCancelReason());

        return toResponseDTO(orderDAO.save(order));
    }

    public OrderResponseDTO toResponseDTO(TestOrder order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setStatus(order.getStatus().name());
        dto.setCollectedAt(order.getCollectedAt());
        dto.setReportedAt(order.getReportedAt());
        dto.setCancelReason(order.getCancelReason());
        dto.setCreatedAt(order.getCreatedAt());

        Patient p = order.getPatient();
        dto.setPatientId(p.getId());
        dto.setPatientName(p.getName());
        dto.setPatientMobile(p.getMobile());
        dto.setPatientAge(p.getAge());
        dto.setPatientGender(p.getGender().name());
        dto.setReferringDoctor(p.getReferringDoctor());

        List<OrderItemResponseDTO> itemDTOs = order.getOrderItems()
                .stream()
                .map(this::toItemResponseDTO)
                .toList();
        dto.setOrderItems(itemDTOs);

        return dto;
    }

    private OrderItemResponseDTO toItemResponseDTO(OrderItem item) {
        OrderItemResponseDTO dto = new OrderItemResponseDTO();
        dto.setId(item.getId());
        dto.setTestId(item.getTest().getId());
        dto.setTestName(item.getTest().getName());
        dto.setTestCode(item.getTest().getCode());
        dto.setUnit(item.getTest().getUnit());
        dto.setRefRangeLow(item.getTest().getRefRangeLow());
        dto.setRefRangeHigh(item.getTest().getRefRangeHigh());
        dto.setQualitative(
                item.getTest().getRefRangeLow() == null &&
                        item.getTest().getRefRangeHigh() == null);
        return dto;
    }

    public OrderStatsResponseDTO getStats() {
        return new OrderStatsResponseDTO(
                orderDAO.countAll(),
                orderDAO.countByStatus(OrderStatus.PENDING),
                orderDAO.countByStatus(OrderStatus.REPORTED),
                orderDAO.countByStatus(OrderStatus.CANCELLED),
                orderDAO.countCreatedToday());
    }
}