package com.munevverim.orderservice.service;

import com.munevverim.orderservice.client.ProductClient;
import com.munevverim.orderservice.dto.OrderRequest;
import com.munevverim.orderservice.dto.OrderResponse;
import com.munevverim.orderservice.dto.OrderWithProductResponse;
import com.munevverim.orderservice.dto.ProductResponse;
import com.munevverim.orderservice.entity.Order;
import com.munevverim.orderservice.event.OrderCreatedEvent;
import com.munevverim.orderservice.exception.OrderNotFoundException;
import com.munevverim.orderservice.producer.OrderProducer;
import com.munevverim.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final ProductClient productClient;
    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    public OrderService(
            ProductClient productClient,
            OrderRepository orderRepository,
            OrderProducer orderProducer
    ) {
        this.productClient = productClient;
        this.orderRepository = orderRepository;
        this.orderProducer = orderProducer;
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        return mapToResponse(order);
    }

    public OrderResponse createOrder(OrderRequest request) {
        ProductResponse product = productClient.getProductById(request.productId());

        BigDecimal totalPrice = product.price()
                .multiply(BigDecimal.valueOf(request.quantity()));

        Order order = new Order(
                request.productId(),
                request.quantity(),
                totalPrice
        );

        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent(
                savedOrder.getId(),
                savedOrder.getProductId(),
                savedOrder.getQuantity(),
                savedOrder.getTotalPrice()
        );

        orderProducer.sendOrderCreatedEvent(event);

        return mapToResponse(savedOrder);
    }

    public List<OrderWithProductResponse> getAllOrdersWithProducts() {
        return orderRepository.findAll()
                .stream()
                .map(order -> {
                    ProductResponse product = productClient.getProductById(order.getProductId());

                    return new OrderWithProductResponse(
                            order.getId(),
                            order.getProductId(),
                            product.name(),
                            order.getQuantity(),
                            product.price(),
                            product.price().multiply(BigDecimal.valueOf(order.getQuantity()))
                    );
                })
                .toList();
    }

    private OrderResponse mapToResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getProductId(),
                order.getQuantity(),
                order.getTotalPrice()
        );
    }
}