package com.mb.common.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mb.common.dto.ReportResponseDTO;
import com.mb.common.service.ReportService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/{id}/report")
    public ResponseEntity<ReportResponseDTO> getReport(@PathVariable Long id) {
        return ResponseEntity.ok(reportService.getReport(id));
    }
}