package com.mb.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CatalogueStatsResponseDTO {
    private long totalTests;
    private long activeTests;
    private long inactiveTests;
}