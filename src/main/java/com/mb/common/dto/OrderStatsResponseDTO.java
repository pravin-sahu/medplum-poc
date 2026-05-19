package com.mb.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrderStatsResponseDTO {
    private long totalOrders;
    private long pendingOrders;
    private long reportedOrders;
    private long cancelledOrders;
    private long todayOrders;
}