package com.mb.common.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mb.common.dto.PatientRequestDTO;
import com.mb.common.dto.PatientResponseDTO;
import com.mb.common.dto.PatientStatsResponseDTO;
import com.mb.common.entities.Patient;
import com.mb.common.service.PatientService;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

        private final PatientService patientService;

        @GetMapping
        public ResponseEntity<Page<PatientResponseDTO>> getAll(
                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "10") int size,
                        @RequestParam(defaultValue = "createdAt") String sortBy,
                        @RequestParam(defaultValue = "desc") String sortDir) {

                Sort sort = sortDir.equalsIgnoreCase("desc")
                                ? Sort.by(sortBy).descending()
                                : Sort.by(sortBy).ascending();

                return ResponseEntity.ok(
                                patientService.getAll(PageRequest.of(page, size, sort)));
        }

        @GetMapping("/{id}")
        public ResponseEntity<PatientResponseDTO> getById(@PathVariable Long id) {
                return ResponseEntity.ok(patientService.getById(id));
        }

        @PostMapping
        public ResponseEntity<PatientResponseDTO> create(
                        @Valid @RequestBody PatientRequestDTO request) {
                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(patientService.create(request));
        }

        @PutMapping("/{id}")
        public ResponseEntity<PatientResponseDTO> update(
                        @PathVariable Long id,
                        @Valid @RequestBody PatientRequestDTO request) {
                return ResponseEntity.ok(patientService.update(id, request));
        }

        @GetMapping("/search")
        public ResponseEntity<Page<PatientResponseDTO>> search(
                        @RequestParam(required = false) String keyword,

                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "10") int size,
                        @RequestParam(defaultValue = "createdAt") String sortBy,
                        @RequestParam(defaultValue = "desc") String sortDir) {

                Sort sort = sortDir.equalsIgnoreCase("desc")
                                ? Sort.by(sortBy).descending()
                                : Sort.by(sortBy).ascending();

                return ResponseEntity.ok(
                                patientService.search(
                                                keyword,
                                                PageRequest.of(page, size, sort)));
        }

        @GetMapping("/stats")
        public ResponseEntity<PatientStatsResponseDTO> getStats() {
                return ResponseEntity.ok(patientService.getStats());
        }

}