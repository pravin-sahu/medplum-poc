package com.mb.common.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReportResultItemDTO {
    private String testName;
    private String testCode;
    private String unit;
    private Double refRangeLow;
    private Double refRangeHigh;
    private String refRangeDisplay;  
    private String resultValue;
    private String flag;             
    private boolean abnormal;        
}