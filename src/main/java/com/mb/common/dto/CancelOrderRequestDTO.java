package com.mb.common.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class CancelOrderRequestDTO {

    @NotBlank(message = "Cancel reason is required")
    private String cancelReason;
}