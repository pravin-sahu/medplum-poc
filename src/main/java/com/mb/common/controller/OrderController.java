package com.mb.common.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mb.common.dto.CancelOrderRequestDTO;
import com.mb.common.dto.OrderRequestDTO;
import com.mb.common.dto.OrderResponseDTO;
import com.mb.common.dto.OrderStatsResponseDTO;
import com.mb.common.enums.OrderStatus;
import com.mb.common.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

        private final OrderService orderService;

        @GetMapping
        public ResponseEntity<Page<OrderResponseDTO>> getAll(
                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "10") int size,
                        @RequestParam(defaultValue = "createdAt") String sortBy,
                        @RequestParam(defaultValue = "desc") String sortDir) {

                Sort sort = sortDir.equalsIgnoreCase("desc")
                                ? Sort.by(sortBy).descending()
                                : Sort.by(sortBy).ascending();

                return ResponseEntity.ok(
                                orderService.getAll(PageRequest.of(page, size, sort)));
        }

        @GetMapping("/stats")
        public ResponseEntity<OrderStatsResponseDTO> getStats() {
                return ResponseEntity.ok(orderService.getStats());
        }

        @GetMapping("/{id}")
        public ResponseEntity<OrderResponseDTO> getById(@PathVariable Long id) {
                return ResponseEntity.ok(orderService.getById(id));
        }

        @GetMapping("/search")
        public ResponseEntity<Page<OrderResponseDTO>> search(
                        @RequestParam(required = false) String keyword,
                        @RequestParam(required = false) OrderStatus status,
                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "10") int size,
                        @RequestParam(defaultValue = "createdAt") String sortBy,
                        @RequestParam(defaultValue = "desc") String sortDir) {

                Sort sort = sortDir.equalsIgnoreCase("desc")
                                ? Sort.by(sortBy).descending()
                                : Sort.by(sortBy).ascending();

                return ResponseEntity.ok(
                                orderService.search(keyword, status, PageRequest.of(page, size, sort)));
        }

        @PostMapping
        public ResponseEntity<OrderResponseDTO> create(
                        @Valid @RequestBody OrderRequestDTO request) {
                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(orderService.create(request));
        }

        @PatchMapping("/{id}/cancel")
        public ResponseEntity<OrderResponseDTO> cancel(
                        @PathVariable Long id,
                        @Valid @RequestBody CancelOrderRequestDTO request) {
                return ResponseEntity.ok(orderService.cancel(id, request));
        }

}