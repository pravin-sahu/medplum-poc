package com.mb.common.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class ResultItemRequestDTO {

    @NotNull(message = "Order item ID is required")
    private Long orderItemId;

    @NotBlank(message = "Result value is required")
    private String resultValue;
}