package com.salesflow.company.dto;

import java.time.Instant;

public record CompanyResponse(
        Long id,
        String name,
        Instant createdAt
) {
}
