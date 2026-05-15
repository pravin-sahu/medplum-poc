package com.mb.common.dto;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class OrderResponseDTO {
    private Long id;
    private String orderNumber;
    private String status;
    private LocalDateTime collectedAt;
    private LocalDateTime reportedAt;
    private String cancelReason;

 
    private Long patientId;
    private String patientName;
    private String patientMobile;
    private Integer patientAge;
    private String patientGender;
    private String referringDoctor;

   
    private List<OrderItemResponseDTO> orderItems;

    private LocalDateTime createdAt;
}