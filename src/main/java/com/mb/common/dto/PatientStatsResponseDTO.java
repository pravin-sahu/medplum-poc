package com.mb.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PatientStatsResponseDTO {
    private long totalPatients;
    private long registeredToday;
    private long pendingOrders;
}