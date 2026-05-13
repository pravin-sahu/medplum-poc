package com.mb.common.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StaffResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String role;
    private boolean active;

}