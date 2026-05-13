package com.mb.common.dto;

import com.mb.common.enums.Gender;

import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class PatientRequestDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Mobile is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile must be 10 digits")
    private String mobile;

    @NotNull(message = "Age is required")
    @Min(value = 1, message = "Age must be at least 1")
    @Max(value = 120, message = "Age must be at most 120")
    private Integer age;

    @NotNull(message = "Gender is required")
    private Gender gender;

}