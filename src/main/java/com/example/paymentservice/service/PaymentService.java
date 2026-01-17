package com.example.paymentservice.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final OrderClientService orderClientService;

    public PaymentService(OrderClientService orderClientService) {
        this.orderClientService = orderClientService;
    }

    @KafkaListener(topics = "order.created", groupId = "payment-service-group")
    public void consumeOrderCreatedEvent(String message) {
        System.out.println("Received order.created event: " + message);
        // Process payment for the order
        processPayment(message);
    }

    private void processPayment(String orderEvent) {
        // Extract orderId from event and call order service
        // This demonstrates CALLS_API relationship
        String orderId = extractOrderId(orderEvent);
        if (orderId != null) {
            orderClientService.getOrderById(orderId)
                    .subscribe(order -> {
                        System.out.println("Fetched order details: " + order);
                        // Process payment logic here
                    });
        }
    }

    private String extractOrderId(String json) {
        // Simple extraction - in production use proper JSON parsing
        if (json.contains("\"orderId\"")) {
            int start = json.indexOf("\"orderId\"") + 10;
            int end = json.indexOf("\"", start);
            return json.substring(start, end);
        }
        return null;
    }
}
