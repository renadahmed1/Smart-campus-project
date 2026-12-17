package com.smartcampus.smart_campus.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServiceRequestR {
    @NotNull
    private Long serviceTypeId;
    @NotBlank
    @Size(max = 2000)
    private String description;
}
