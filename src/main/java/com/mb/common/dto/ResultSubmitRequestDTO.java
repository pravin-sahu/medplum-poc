package com.mb.common.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;

import java.util.List;

@Getter
public class ResultSubmitRequestDTO {

    @NotEmpty(message = "Results list cannot be empty")
    private List<ResultItemRequestDTO> results;
}   