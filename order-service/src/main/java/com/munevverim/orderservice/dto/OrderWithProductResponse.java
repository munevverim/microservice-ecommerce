package com.munevverim.orderservice.dto;

import java.math.BigDecimal;

public record OrderWithProductResponse(
        Long id,
        Long productId,
        String productName,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice
) {
}