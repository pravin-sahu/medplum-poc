package com.mb.common.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class PatientResponseDTO {
    private Long id;
    private String name;
    private String mobile;
    private Integer age;
    private String gender;

    private LocalDateTime createdAt;
}   