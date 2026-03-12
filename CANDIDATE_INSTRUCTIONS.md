# Order Service — Interview Exercise

Welcome! In this exercise you'll be working with a small Spring Boot application called **Order Service**. It exposes a REST API for managing customer orders and integrates with an external Inventory Service to check product stock levels.

---

## Getting Started

**Prerequisites:** Java 17+, Maven 3.8+

### 1. Start the Mock Inventory Service (Terminal 1)

A simple mock inventory service is included so you can test the full flow. Start it first:

```bash
cd mock-inventory
mvn spring-boot:run
```

This runs on port 8081 and responds to `GET /api/inventory/{productCode}` with stock data. You can verify it's working:

```bash
curl http://localhost:8081/api/inventory/LAPTOP-001
```

Available product codes: `LAPTOP-001` (25 in stock), `MOUSE-042` (150 in stock), `KBD-007` (0 in stock).

### 2. Start the Order Service (Terminal 2)

```bash
cd order-service
mvn spring-boot:run
```

If the app starts successfully, you should be able to hit:
- `GET http://localhost:8080/api/orders` — list all orders
- `GET http://localhost:8080/api/orders/1` — get order by ID

The app uses an in-memory H2 database pre-loaded with sample data. You can view the H2 console at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:orderdb`, user: `sa`, no password).

**Note:** The order service may not start or behave correctly right away — that's intentional!

---

## Part 1: Debugging (40 minutes)

The application has **several bugs** that prevent it from starting or behaving correctly. Your task:

1. Try to start the application and observe what happens.
2. Read through the codebase and use the error output to identify and fix each bug.
3. For each bug, briefly explain **what was wrong** and **why your fix works**.

**Tip:** Start by looking at how the pieces connect: How does a request flow from the controller to the service layer? How are beans wired together? How does the app talk to the external service?

---

## Part 2: Feature Implementation (50 minutes)

Once the app is running and the existing endpoints work, implement the following feature:

### `GET /api/orders/{id}/availability`

This endpoint should:

1. Look up the order by its ID in the database.
2. For each item in the order, call the Inventory Service to check stock using the existing `InventoryClient`.
3. Return a JSON response that shows each item's product name, ordered quantity, available quantity, and whether the order can be fulfilled (i.e., available quantity >= ordered quantity).
4. Handle error cases gracefully:
   - Order not found → return 404
   - Inventory service unreachable for an item → indicate "unknown" availability for that item instead of failing the whole request

**Example response:**
```json
{
  "orderId": 1,
  "customerName": "Alice Johnson",
  "items": [
    {
      "productCode": "LAPTOP-001",
      "productName": "Business Laptop 15\"",
      "orderedQuantity": 2,
      "availableQuantity": 25,
      "canFulfill": true
    },
    {
      "productCode": "MOUSE-042",
      "productName": "Wireless Mouse",
      "orderedQuantity": 2,
      "availableQuantity": 150,
      "canFulfill": true
    }
  ]
}
```

You may create any new classes you need (DTOs, response objects, etc.).

**Testing tip:** Use the mock inventory service to verify the happy path. To test error handling, try stopping the mock service and hitting your endpoint again — items should show as "unavailable" rather than the whole request failing.

---

## Project Structure

```
order-service/              ← the main app (port 8080)
├── pom.xml
├── src/main/java/com/example/orderservice/
│   ├── OrderServiceApplication.java        — App entry point
│   ├── config/
│   │   └── AppConfig.java                  — Bean configuration
│   ├── controller/
│   │   └── OrderController.java            — REST endpoints
│   ├── model/
│   │   ├── Order.java                      — Order entity
│   │   ├── OrderItem.java                  — Order line item entity
│   │   └── InventoryResponse.java          — DTO for inventory API response
│   ├── repository/
│   │   └── OrderRepository.java            — Database access
│   └── service/
│       ├── OrderService.java               — Order business logic
│       └── InventoryClient.java            — HTTP client for inventory API
└── src/main/resources/
    ├── application.properties               — App configuration
    └── data.sql                             — Seed data

mock-inventory/             ← test helper (port 8081)
├── pom.xml
└── src/main/java/.../MockInventoryApplication.java
```

Good luck!
