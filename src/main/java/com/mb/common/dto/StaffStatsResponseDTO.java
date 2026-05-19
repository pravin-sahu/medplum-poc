package com.mb.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class StaffStatsResponseDTO {
    private long totalStaff;
    private long admins;
    private long activeStaff;
}