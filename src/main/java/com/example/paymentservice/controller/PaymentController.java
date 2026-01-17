package com.example.paymentservice.controller;

import com.example.paymentservice.service.OrderClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final OrderClientService orderClientService;

    public PaymentController(OrderClientService orderClientService) {
        this.orderClientService = orderClientService;
    }

    @GetMapping("/order/{orderId}")
    public Mono<ResponseEntity<String>> getOrderForPayment(@PathVariable String orderId) {
        return orderClientService.getOrderById(orderId)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
