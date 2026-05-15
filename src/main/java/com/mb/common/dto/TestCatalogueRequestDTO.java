package com.mb.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class TestCatalogueRequestDTO {

    @NotBlank(message = "Test name is required")
    private String name;

    @NotBlank(message = "Test code is required")
    private String code;

    private String unit;

    private Double refRangeLow;

    private Double refRangeHigh;
}