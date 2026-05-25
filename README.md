# Cloud Capstone Project

Microservice-based product catalog application built with Spring Boot, Spring Cloud Config, Eureka service discovery, Spring Cloud Gateway, OpenFeign, and Resilience4j.

The application exposes product endpoints through the gateway. The product application aggregates data from catalog and inventory services, while resilience settings protect these inter-service calls from slow or unavailable dependencies.

## Components

### Config Service

Module: `config-service`

Port: `8888`

Spring Cloud Config Server using the native profile. It serves configuration files from the root `configs/` directory.

Config source:

```text
configs/
```

Each service imports configuration from:

```yaml
spring.config.import: configserver:http://localhost:8888
```

### Registry Service

Module: `registry-service`

Port: `8761`

Eureka server used for service registration and discovery. Other services register here and discover each other by service name.

Eureka dashboard:

```text
http://localhost:8761
```

### Gateway Service

Module: `gateway-service`

Port: `8080`

Spring Cloud Gateway MVC entry point for client requests. It routes product API traffic to `product-service` through Eureka load balancing.

Configured route:

```text
/products/** -> lb://product-service
```

Public API examples:

```text
GET http://localhost:8080/products/{id}
GET http://localhost:8080/products?sku={sku}
```

### Product Service

Module: `product-service`

Port: `8081`

Main API used by end clients to retrieve available online store products. It exposes product lookup endpoints by `uniq_id` and by `sku`.

The service does not own the source product dataset directly. Instead, it aggregates data from the catalog and inventory applications using OpenFeign clients:

```text
catalog-service
inventory-service
```

Business logic:

- For lookup by `uniq_id`, call catalog to retrieve the product data for that `uniq_id`.
- Call inventory with the same `uniq_id` to check whether the product is available.
- Return the product only if inventory says it is available.
- For lookup by `sku`, call catalog to retrieve all products with that `sku`.
- Extract the returned products' `uniq_id` values and call inventory with that list.
- Filter out unavailable products before returning the response to the client.

Technical responsibilities:

- Protect outbound REST calls with Resilience4j circuit breaker and retry configuration.
- Return `503 Service Unavailable` through fallback behavior when dependent services are unavailable.

Actuator resilience endpoints are exposed by configuration:

```text
http://localhost:8081/actuator/health
http://localhost:8081/actuator/circuitbreakers
http://localhost:8081/actuator/circuitbreakerevents
http://localhost:8081/actuator/metrics
```

### Catalog Service

Module: `catalog-service`

Port: `8082`

Holds online store product data in memory. On startup, it loads products from the shared product dataset and indexes them for lookup.

Business logic:

- Store product records in memory from the dataset.
- Retrieve a single product by `uniq_id`.
- Retrieve a list of products by `sku`.
- Return catalog product data without applying inventory availability rules.

Product service calls this component through Feign.

Internal endpoints:

```text
GET http://localhost:8082/products/{id}
GET http://localhost:8082/products?sku={sku}
```

### Inventory Service

Module: `inventory-service`

Port: `8083`

Holds online store product availability data in memory. On startup, it reads product identifiers from the product dataset and generates a random availability status for each product.

Business logic:

- Generate availability status for each product `uniq_id`.
- Keep availability values in an in-memory data structure.
- Accept a list of product `uniq_id` values.
- Return availability for each requested product.

Product service calls this component through Feign to decide which products can be returned to end clients.

Internal endpoint:

```text
POST http://localhost:8083/inventory/availability
```

The availability ratio is configured in:

```text
configs/inventory-service.yml
```

### Common Module

Module: `common`

Shared DTOs and dataset resources used by the service modules.

## Configuration Files

Centralized service configuration lives in:

```text
configs/
```

Current service ports:

| Service | Port |
| --- | --- |
| config-service | 8888 |
| registry-service | 8761 |
| gateway-service | 8080 |
| product-service | 8081 |
| catalog-service | 8082 |
| inventory-service | 8083 |

When changing a service config file under `configs/`, restart the affected service so it fetches the updated configuration from Config Server.

## Resilience

`product-service` protects inter-component REST calls using Spring Cloud OpenFeign and Resilience4j.

Configured features:

- Feign connect and read timeouts.
- Circuit breaker support for Feign clients.
- Retry defaults.
- Actuator endpoints for circuit breaker state and events.

Useful configuration file:

```text
configs/product-service.yml
```

For circuit breaker demos, add synthetic delays in `catalog-service` or `inventory-service` that are longer than the Feign `readTimeout`. After enough failed calls, the circuit breaker should move from `CLOSED` to `OPEN`, and subsequent calls should fail quickly instead of waiting for the downstream timeout.

## Prerequisites

- Java 21
- Gradle installed locally, or restore/use the Gradle wrapper if your workflow keeps it outside version control

The project is configured for Spring Boot `4.0.5` and Spring Cloud `2025.1.1`.

## Build

If using a local Gradle installation:

```bash
gradle clean build
```

If using the Gradle wrapper locally:

```bash
./gradlew clean build
```

## Run Locally

Start services in this order:

1. Config Service
2. Registry Service
3. Catalog Service
4. Inventory Service
5. Product Service
6. Gateway Service

Using local Gradle:

```bash
gradle :config-service:bootRun
gradle :registry-service:bootRun
gradle :catalog-service:bootRun
gradle :inventory-service:bootRun
gradle :product-service:bootRun
gradle :gateway-service:bootRun
```

Using the Gradle wrapper:

```bash
./gradlew :config-service:bootRun
./gradlew :registry-service:bootRun
./gradlew :catalog-service:bootRun
./gradlew :inventory-service:bootRun
./gradlew :product-service:bootRun
./gradlew :gateway-service:bootRun
```

Run each command in a separate terminal session.

## Verify

Check Eureka registrations:

```text
http://localhost:8761
```

Call the application through the gateway:

```bash
curl http://localhost:8080/products/{id}
curl "http://localhost:8080/products?sku={sku}"
```

Check circuit breaker state:

```bash
curl http://localhost:8081/actuator/circuitbreakers
curl http://localhost:8081/actuator/circuitbreakerevents
```
