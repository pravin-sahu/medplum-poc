package com.mb.common.service;

import com.mb.common.dto.ReportResponseDTO;

public interface ReportService {

    ReportResponseDTO getReport(Long orderId);

}