package com.mb.common.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TestCatalogueResponseDTO {
    private Long id;
    private String name;
    private String code;
    private String unit;
    private Double refRangeLow;
    private Double refRangeHigh;
    private boolean active;
    private boolean qualitative;   
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}       