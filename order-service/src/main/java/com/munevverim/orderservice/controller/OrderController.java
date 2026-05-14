package com.munevverim.orderservice.controller;

import com.munevverim.orderservice.dto.OrderRequest;
import com.munevverim.orderservice.dto.OrderResponse;
import com.munevverim.orderservice.dto.OrderWithProductResponse;
import com.munevverim.orderservice.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(@RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping("/with-products")
    public List<OrderWithProductResponse> getAllOrdersWithProducts() {
        return orderService.getAllOrdersWithProducts();
    }
}