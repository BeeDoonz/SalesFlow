package com.salesflow.company.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CompanyRequest(
    @NotBlank(message = "Company name cannot be empty")
    @Size(max = 150, message = "Company name cannot be longer than 150 characters")
    String name
) {

}