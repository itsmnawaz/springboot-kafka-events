# Spring Boot Order Service with Kafka Events

An order management REST API that publishes domain events to Kafka topics on every state change. Demonstrates event-driven architecture with Spring Boot and Spring Kafka.

## Features
- 📦 **Order CRUD** — Create and manage orders via REST
- 📨 **Kafka Event Publishing** — Publishes `ORDER_CREATED`, `ORDER_UPDATED`, `ORDER_CANCELLED` events
- 📥 **Kafka Consumer** — Listens on all three topics and logs received events
- 🗃️ **H2 Database** — In-memory DB for dev; swap PostgreSQL for prod
- ✅ **Validation** — Bean validation on all request DTOs
- 🧪 **Unit Tests** — Mockito tests for service layer

## Tech Stack
| Layer | Technology |
|-------|------------|
| Framework | Spring Boot 3.2 |
| Messaging | Apache Kafka + Spring Kafka |
| ORM | Spring Data JPA |
| Database | H2 (dev) |
| Testing | JUnit 5 + Mockito |

## Getting Started
```bash
# Start Kafka (Docker)
docker-compose up -d

# Run the app
mvn spring-boot:run
```

## API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/orders` | List all orders |
| GET | `/api/orders/:id` | Get order by ID |
| POST | `/api/orders` | Create order → publishes ORDER_CREATED |
| PATCH | `/api/orders/:id/status` | Update status → publishes ORDER_UPDATED or ORDER_CANCELLED |

## Example
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId":"cust-1","productId":"prod-1","quantity":2,"totalAmount":49.99}'
```

## docker-compose.yml (Kafka)
```yaml
version: '3'
services:
  zookeeper:
    image: confluentinc/cp-zookeeper:7.5.0
    environment: { ZOOKEEPER_CLIENT_PORT: 2181 }
  kafka:
    image: confluentinc/cp-kafka:7.5.0
    ports: ["9092:9092"]
    environment:
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
```

## License: MIT
