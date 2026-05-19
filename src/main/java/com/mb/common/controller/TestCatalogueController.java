
package com.mb.common.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mb.common.dto.CatalogueStatsResponseDTO;
import com.mb.common.dto.TestCatalogueRequestDTO;
import com.mb.common.dto.TestCatalogueResponseDTO;
import com.mb.common.service.TestCatalogueService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController

@RequestMapping("/api/catalogue")
@RequiredArgsConstructor

public class TestCatalogueController {

    private final TestCatalogueService testCatalogueService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public ResponseEntity<Page<TestCatalogueResponseDTO>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return ResponseEntity.ok(
                testCatalogueService.getAll(PageRequest.of(page, size, sort)));
    }

    @GetMapping("/stats")
    public ResponseEntity<CatalogueStatsResponseDTO> getStats() {
        return ResponseEntity.ok(testCatalogueService.getStats());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public ResponseEntity<TestCatalogueResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(testCatalogueService.getById(id));
    }

    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public ResponseEntity<List<TestCatalogueResponseDTO>> getAllActive() {
        return ResponseEntity.ok(testCatalogueService.getAllActive());
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public ResponseEntity<Page<TestCatalogueResponseDTO>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) Boolean qualitative,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return ResponseEntity.ok(
                testCatalogueService.search(
                        keyword, active, qualitative,
                        PageRequest.of(page, size, sort)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TestCatalogueResponseDTO> create(
            @Valid @RequestBody TestCatalogueRequestDTO request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(testCatalogueService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TestCatalogueResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody TestCatalogueRequestDTO request) {
        return ResponseEntity.ok(testCatalogueService.update(id, request));
    }

    @PatchMapping("/{id}/deactivate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TestCatalogueResponseDTO> deactivate(@PathVariable Long id) {
        return ResponseEntity.ok(testCatalogueService.deactivate(id));
    }

}