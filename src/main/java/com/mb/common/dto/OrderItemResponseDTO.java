package com.mb.common.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemResponseDTO {
    private Long id;
    private Long testId;
    private String testName;
    private String testCode;
    private String unit;
    private Double refRangeLow;
    private Double refRangeHigh;
    private boolean qualitative;  //result bhi add kr skte hai 
}