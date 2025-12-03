# Strict Hexagonal Architecture (DDD) Demo

This repository is a reference implementation of **Strict Domain-Driven Design (DDD)** and **Hexagonal Architecture (Ports & Adapters)** using Java and Spring Boot.

The primary goal of this project is to demonstrate how to keep the **Business Logic (Domain)** completely isolated from the **Framework (Infrastructure)**, ensuring long-term maintainability, testability, and independence from technology shifts.

## 🎯 Project Goal: The Strictness Challenge
The goal of this project is to answer "How do I do X in strict DDD?" without compromising.

**Maintenance Cycle:**
-   **Challenge:** Pick a typical "messy" requirement (e.g., reporting, 3rd party integrations).
-   **Solve:** Implement via Ports & Adapters.
-   **Reflect:** Update the documentation with the new pattern discovered during implementation.

## 🏗 Architectural Philosophy

This project strictly enforces the **Dependency Rule**: *Dependencies must only point inwards.*

1.  **Domain (Inner Circle):** Pure Java. No frameworks, no annotations, no reflection.
2.  **Application (Middle Circle):** Use Cases and Interfaces (Ports). Orchestrates the flow.
3.  **Infrastructure (Outer Circle):** The "Real World". Databases, REST Controllers, 3rd Party APIs, Spring Configuration.

### The "Strict" Implementation

Unlike typical Spring Boot projects, this architecture does **not** use `@Service` or `@Autowired` inside the Application or Domain layers.

* **Services are POJOs:** They are manually wired via `DomainConfig`.
* **Entities are Split:** We use a "Two-Model" strategy (`Order` vs `JpaOrderEntity`) to prevent database concerns from leaking into business rules.

-----

## 📂 Project Structure

The codebase is organized by architectural layer rather than technical function.

```text
com.example.hexagonal
├── domain                      # THE CORE (Pure Java)
│   ├── model                   # Aggregate Roots & Entities (Order)
│   ├── event                   # Domain Events (OrderCreatedEvent - Immutable Records)
│   └── exception               # Business Exceptions
│
├── application                 # THE ORCHESTRATION
│   ├── port
│   │   ├── in                  # Input Ports (Use Cases / APIs)
│   │   └── out                 # Output Ports (Interfaces for Infra)
│   │       ├── persistence     # DB Contracts
│   │       ├── publisher       # Event Bus Contracts
│   │       ├── feature         # Feature Flag Contracts
│   │       └── external        # 3rd Party API Contracts
│   └── service                 # Implementation of Use Cases (OrderService)
│
└── infrastructure              # THE ADAPTERS (Spring Boot lives here)
    ├── adapter
    │   ├── in                  # DRIVING ADAPTERS (Triggers the app)
    │   │   ├── web             # REST Controllers
    │   │   ├── job             # Scheduled Cron Jobs
    │   │   └── event           # Event Listeners (Internal consumers)
    │   │
    │   └── out                 # DRIVEN ADAPTERS (Triggered by the app)
    │       ├── persistence     # JPA Repositories & Entity Mappings
    │       ├── external        # HTTP Clients (e.g., Shipping Service)
    │       ├── feature         # Feature Flag SDKs (e.g., LaunchDarkly)
    │       └── publisher       # Spring ApplicationEventPublisher
    │
    └── config                  # Manual Bean Wiring (The Glue)
```

-----

## 🚀 Key Patterns & Implementations

### 1\. External Service Integration (`ShippingCostPort`)

Demonstrates how to communicate with third-party APIs without coupling the domain to HTTP libraries.

* **Port:** `ShippingCostPort` (Application)
* **Adapter:** `HttpShippingAdapter` (Infrastructure) uses `RestTemplate`.
* **DTO:** `ShippingResponse` lives in the Adapter, not the Domain.

### 2\. Feature Flags (`FeatureFlagPort`)

Demonstrates how to hide vendor-specific SDKs (like LaunchDarkly) behind a clean interface.

* **Port:** `FeatureFlagPort` (Application) - Returns simple `boolean`.
* **Adapter:** `LaunchDarklyAdapter` (Infrastructure) - Wraps the `LDClient`.

### 3\. Scheduled Jobs as Input Adapters

Demonstrates that a CRON job is just another way to drive a Use Case, similar to a REST Controller.

* **Component:** `OrderCleanupJob`
* **Action:** Injects the `CreateOrderUseCase` (or relevant input port) to trigger domain logic.

### 4\. Event-Driven Side Effects

Demonstrates decoupling primary logic (saving an order) from side effects (sending emails).

* **Flow:** `OrderService` -\> `EventPublisher` -\> `SpringEventPublisherAdapter` -\> `EmailNotificationListener`.
* **Data:** The listener consumes the pure `OrderCreatedEvent` from the Domain.

### 5\. Domain Event Persistence

Demonstrates the "Outbox Pattern" setup.

* **Entity:** `JpaStoredEvent` (Infrastructure) acts as an envelope to store pure Domain Events as JSON payloads in the database.

-----

## 🛠 wiring Configuration (`DomainConfig`)

Since `OrderService` is a pure Java class, Spring cannot auto-detect it. We use a configuration class to inject dependencies manually.

```java
@Configuration
public class DomainConfig {
    @Bean
    public OrderService orderService(
        OrderRepository repo, 
        EventPublisher publisher, 
        ShippingCostPort shipping,
        FeatureFlagPort featureFlags
    ) {
        return new OrderService(repo, publisher, shipping, featureFlags);
    }
}
```

-----

## ▶️ How to Run

1.  **Prerequisites:** Java 17+, Maven.
2.  **Clone the repo.**
3.  **Build:**
    ```bash
    mvn clean install
    ```
4.  **Run:**
    ```bash
    mvn spring-boot:run
    ```

## 🧪 Testing Strategy

* **Domain & Application Layers:** Tested with high-speed **Unit Tests** (JUnit 5 + Mockito). No Spring Context required. Execution time: \< 100ms.
* **Infrastructure Layer:** Tested with **Integration Tests** (`@SpringBootTest`, `@DataJpaTest`) to verify SQL queries and HTTP handling.