package com.example.paymentservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class OrderClientService {

    private final WebClient webClient;

    public OrderClientService() {
        this.webClient = WebClient.builder()
                .baseUrl("http://localhost:8080")
                .build();
    }

    public Mono<String> getOrderById(String orderId) {
        return webClient.get()
                .uri("/api/orders/{orderId}", orderId)
                .retrieve()
                .bodyToMono(String.class);
    }
}
