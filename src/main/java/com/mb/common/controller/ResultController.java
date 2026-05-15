package com.mb.common.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mb.common.dto.OrderResponseDTO;
import com.mb.common.dto.ResultSubmitRequestDTO;
import com.mb.common.service.ResultService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/results")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class ResultController {

    private final ResultService resultService;

    @PostMapping("/{orderId}")
    public ResponseEntity<OrderResponseDTO> submitResults(
            @PathVariable Long orderId,
            @Valid @RequestBody ResultSubmitRequestDTO request) {
        return ResponseEntity.ok(resultService.submitResults(orderId, request));
    }
}