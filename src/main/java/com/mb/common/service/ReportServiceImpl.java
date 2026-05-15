
package com.mb.common.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mb.common.dao.OrderDao;
import com.mb.common.dto.ReportResponseDTO;
import com.mb.common.dto.ReportResultItemDTO;
import com.mb.common.entities.OrderItem;
import com.mb.common.entities.Patient;
import com.mb.common.entities.TestCatalogue;
import com.mb.common.entities.TestOrder;
import com.mb.common.entities.TestResult;
import com.mb.common.enums.OrderStatus;
import com.mb.common.enums.ResultFlag;
import com.mb.common.exception.InvalidRequestException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final OrderDao orderDAO;

    public ReportResponseDTO getReport(Long orderId) {

        TestOrder order = orderDAO.findById(orderId);

        if (order.getStatus() != OrderStatus.REPORTED) {
            throw new InvalidRequestException(
                    "Report is only available for REPORTED orders. " +
                            "Current status: " + order.getStatus());
        }

        return toReportDTO(order);
    }

    private ReportResponseDTO toReportDTO(TestOrder order) {
        ReportResponseDTO dto = new ReportResponseDTO();

        dto.setOrderId(order.getId());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setStatus(order.getStatus().name());
        dto.setCollectedAt(order.getCollectedAt());
        dto.setReportedAt(order.getReportedAt());

        Patient p = order.getPatient();
        dto.setPatientId(p.getId());
        dto.setPatientName(p.getName());
        dto.setPatientMobile(p.getMobile());
        dto.setPatientAge(p.getAge());
        dto.setPatientGender(p.getGender().name());
        dto.setReferringDoctor(p.getReferringDoctor());

        List<ReportResultItemDTO> resultDTOs = order.getOrderItems()
                .stream()
                .map(this::toResultItemDTO)
                .toList();

        dto.setResults(resultDTOs);

        dto.setTotalTests(resultDTOs.size());
        long abnormalCount = resultDTOs.stream()
                .filter(ReportResultItemDTO::isAbnormal)
                .count();
        dto.setAbnormalCount(abnormalCount);
        dto.setHasAbnormal(abnormalCount > 0);

        return dto;
    }

    private ReportResultItemDTO toResultItemDTO(OrderItem item) {
        ReportResultItemDTO dto = new ReportResultItemDTO();

        TestCatalogue test = item.getTest();
        dto.setTestName(test.getName());
        dto.setTestCode(test.getCode());
        dto.setUnit(test.getUnit());
        dto.setRefRangeLow(test.getRefRangeLow());
        dto.setRefRangeHigh(test.getRefRangeHigh());
        dto.setRefRangeDisplay(formatRange(test.getRefRangeLow(), test.getRefRangeHigh()));

        TestResult result = item.getResult();
        if (result != null) {
            dto.setResultValue(result.getResultValue());
            dto.setFlag(result.getFlag().name());
            dto.setAbnormal(
                    result.getFlag() == ResultFlag.LOW ||
                            result.getFlag() == ResultFlag.HIGH);
        }

        return dto;
    }

    private String formatRange(Double low, Double high) {
        if (low == null || high == null)
            return "—";
        return low + " – " + high;
    }
}