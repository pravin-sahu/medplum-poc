package com.mb.common.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.util.List;

@Getter
public class OrderRequestDTO {

    @NotNull(message = "Patient ID is required")
    private Long patientId;

    @NotEmpty(message = "At least one test must be selected")
    private List<Long> testIds;
}