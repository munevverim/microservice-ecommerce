package com.munevverim.orderservice.dto;

public record OrderRequest(
        Long productId,
        Integer quantity
) {
}