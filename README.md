# Payment Service

A Spring Boot microservice that:
- **CALLS_API**: Calls REST API endpoints from Order Service (`/api/orders`)
- **CONSUMES_EVENT**: Consumes Kafka events from `order.created` topic

## Endpoints

- `GET /api/payments/order/{orderId}` - Get order details for payment processing

## Kafka Events

- Topic: `order.created`
- Consumes events and processes payments

## External API Calls

- Calls Order Service API: `http://localhost:8080/api/orders/{orderId}`

## Running

```bash
mvn spring-boot:run
```

Service runs on port 8081.
