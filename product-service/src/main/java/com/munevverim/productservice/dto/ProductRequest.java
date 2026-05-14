package com.munevverim.productservice.dto;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        BigDecimal price
) {
}