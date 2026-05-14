package com.munevverim.notificationservice.consumer;


import com.munevverim.notificationservice.config.RabbitMQConfig;
import com.munevverim.notificationservice.event.OrderCreatedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderNotificationConsumer {

    @RabbitListener(queues = RabbitMQConfig.ORDER_CREATED_QUEUE)
    public void handleOrderCreatedEvent(OrderCreatedEvent event) {
        System.out.println("Yeni sipariş bildirimi alındı:");
        System.out.println("Order ID: " + event.orderId());
        System.out.println("Product ID: " + event.productId());
        System.out.println("Quantity: " + event.quantity());
        System.out.println("Total Price: " + event.totalPrice());
    }
}