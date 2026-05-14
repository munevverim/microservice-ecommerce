package com.munevverim.orderservice.dto;

import java.math.BigDecimal;

public record OrderResponse(
        Long id,
        Long productId,
        Integer quantity,
        BigDecimal totalPrice
) {
}