# Vehicle Service

Vehicle Service is a microservice of the **Smart Waste Management Platform** responsible for managing waste-collection vehicles and their GPS location data.

The service provides REST APIs for:

- Vehicle management
- Vehicle status management
- Vehicle GPS location updates
- Latest vehicle location retrieval
- Vehicle location history
- Pagination, filtering, and sorting
- Kafka-based event publishing
- PostgreSQL persistence
- Flyway database migrations
- OAuth 2.0 / JWT security using WSO2 Identity Server
- Swagger / OpenAPI documentation
- Health monitoring through Spring Boot Actuator

---

## 📌 Service Information

| Property | Value |
|---|---|
| Service Name | `vehicle-service` |
| Port | `8081` |
| Java | 21 |
| Database | PostgreSQL |
| Database Name | `vehicle_db` |
| Kafka | `localhost:9092` |
| Kafka Consumer Group | `vehicle-group` |
| Authentication | OAuth 2.0 / JWT |
| Identity Provider | WSO2 Identity Server |
| API Documentation | SpringDoc OpenAPI |
| Database Migration | Flyway |

---

# 🏗️ Architecture

```text
                         ┌──────────────────────┐
                         │     API Gateway      │
                         │      Port 8080       │
                         └──────────┬───────────┘
                                    │
                                    │ HTTP
                                    ▼
                         ┌──────────────────────┐
                         │   Vehicle Service    │
                         │      Port 8081       │
                         └──────────┬───────────┘
                                    │
                ┌───────────────────┼───────────────────┐
                │                   │                   │
                ▼                   ▼                   ▼
        ┌──────────────┐     ┌──────────────┐    ┌──────────────┐
        │ PostgreSQL   │     │    Kafka     │    │    WSO2      │
        │  vehicle_db  │     │ localhost:   │    │ Identity     │
        │              │     │    9092      │    │   Server     │
        └──────────────┘     └──────┬───────┘    └──────────────┘
                                    │
                                    ▼
                           Other Microservices
```

---

# ✨ Responsibilities

Vehicle Service is responsible for:

### Vehicle Management

- Create a vehicle
- Retrieve a vehicle by ID
- Retrieve paginated vehicles
- Filter vehicles by status
- Sort vehicles
- Update vehicle status
- Delete a vehicle

### Vehicle Location Management

- Save vehicle GPS locations
- Retrieve the latest location of a vehicle
- Retrieve paginated vehicle location history
- Publish location events through Kafka

### Infrastructure

- PostgreSQL database persistence
- Flyway database migrations
- JWT authentication
- Kafka event communication
- Request correlation ID logging
- Health monitoring
- OpenAPI / Swagger documentation

---

# 🛠️ Technology Stack

## Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- Spring OAuth2 Resource Server
- Spring Kafka
- Spring Boot Actuator

## Database

- PostgreSQL
- Hibernate / JPA
- Flyway

## Messaging

- Apache Kafka
- Spring Kafka
- JSON serialization
- Shared `common-kafka` module

## Authentication

- WSO2 Identity Server
- OAuth 2.0
- JWT
- JWKS

## API Documentation

- SpringDoc OpenAPI
- Swagger UI

## Build

- Maven
- Lombok

---

# 📂 Project Structure

```text
vehicle-service/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── smartwaste/
│   │   │           └── vehicle/
│   │   │               │
│   │   │               ├── controller/
│   │   │               ├── dto/
│   │   │               │   ├── request/
│   │   │               │   └── response/
│   │   │               ├── entity/
│   │   │               ├── enums/
│   │   │               ├── repository/
│   │   │               ├── service/
│   │   │               └── ...
│   │   │
│   │   └── resources/
│   │       ├── db/
│   │       │   └── migration/
│   │       └── application.yml
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

---

# ⚙️ Configuration

The service runs on:

```text
http://localhost:8081
```

---

## 🗄️ PostgreSQL Configuration

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/vehicle_db
    username: postgres
    password: root
    driver-class-name: org.postgresql.Driver
```

Database:

```text
vehicle_db
```

PostgreSQL must be running before starting the service.

> For production, database credentials should be supplied using environment variables or a secret-management solution.

---

# JPA Configuration

```yaml
spring:
  jpa:
    open-in-view: false
    hibernate:
      ddl-auto: validate
    show-sql: true
```

The service uses:

```text
ddl-auto = validate
```

Hibernate therefore validates the database schema instead of automatically creating or modifying tables.

SQL formatting is enabled:

```yaml
hibernate:
  format_sql: true
```

---

# 🔄 Flyway Database Migration

Flyway is enabled:

```yaml
spring:
  flyway:
    enabled: true
    locations: classpath:db/migration
    baseline-on-migrate: true
```

Migration files are located at:

```text
src/main/resources/db/migration/
```

Example:

```text
V1__create_vehicle_table.sql
V2__add_vehicle_status.sql
V3__...
```

Flyway manages database schema changes using versioned migrations.

---

# 📨 Kafka Configuration

Kafka server:

```text
localhost:9092
```

Configured location topic:

```text
vehicle-location-updated
```

Consumer group:

```text
vehicle-group
```

---

## Kafka Producer Configuration

```yaml
producer:
  retries: 3
  acks: all
  key-serializer: org.apache.kafka.common.serialization.StringSerializer
  value-serializer: org.springframework.kafka.support.serializer.JsonSerializer
```

Important settings:

| Property | Value | Purpose |
|---|---:|---|
| `retries` | `3` | Retries failed Kafka sends |
| `acks` | `all` | Requires acknowledgement from all required replicas |
| `enable.idempotence` | `true` | Helps prevent duplicate producer writes |
| `delivery.timeout.ms` | `120000` | Maximum delivery time |
| `request.timeout.ms` | `30000` | Kafka request timeout |
| `retry.backoff.ms` | `1000` | Retry delay |

---

# 🔐 Security

Vehicle Service is an OAuth 2.0 Resource Server.

Authentication is handled using JWT access tokens issued by **WSO2 Identity Server**.

## Token Issuer

```text
https://localhost:9443/oauth2/token
```

## JWKS Endpoint

```text
https://localhost:9443/oauth2/jwks
```

Configuration:

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://localhost:9443/oauth2/token
          jwk-set-uri: https://localhost:9443/oauth2/jwks
```

Protected APIs require:

```http
Authorization: Bearer <ACCESS_TOKEN>
```

---

# 🚗 Vehicle APIs

Base URL:

```text
/api/v1/vehicles
```

---

## 1. Create Vehicle

### Request

```http
POST /api/v1/vehicles
```

### Response

```text
201 Created
```

### Request Body

The endpoint accepts:

```text
VehicleRequest
```

Example request structure should follow the current `VehicleRequest` DTO.

---

## 2. Get Vehicle By ID

```http
GET /api/v1/vehicles/{id}
```

### Path Parameter

| Parameter | Type | Description |
|---|---|---|
| `id` | UUID | Vehicle ID |

### Response

```text
200 OK
```

Returns:

```text
VehicleResponse
```

---

## 3. Get All Vehicles

```http
GET /api/v1/vehicles
```

This endpoint supports:

- Pagination
- Status filtering
- Sorting

### Query Parameters

| Parameter | Required | Default | Description |
|---|---|---:|---|
| `page` | No | `0` | Page number |
| `size` | No | `20` | Number of records per page |
| `status` | No | — | Filter by `VehicleStatus` |
| `sort` | No | `createdAt,desc` | Sorting field and direction |

### Example

```http
GET /api/v1/vehicles?page=0&size=20
```

### With Status Filter

```http
GET /api/v1/vehicles?page=0&size=20&status=AVAILABLE
```

### With Sorting

```http
GET /api/v1/vehicles?page=0&size=20&sort=createdAt,desc
```

### Validation

`page`:

```text
page >= 0
```

`size`:

```text
1 <= size <= 100
```

### Response

```text
200 OK
```

Returns:

```text
PageResponse<VehicleResponse>
```

---

## 4. Update Vehicle Status

```http
PATCH /api/v1/vehicles/{id}/status
```

### Path Parameter

| Parameter | Type | Description |
|---|---|---|
| `id` | UUID | Vehicle ID |

### Request Body

```text
VehicleStatusUpdateRequest
```

### Response

```text
200 OK
```

Returns:

```text
VehicleResponse
```

---

## 5. Delete Vehicle

```http
DELETE /api/v1/vehicles/{id}
```

### Path Parameter

| Parameter | Type | Description |
|---|---|---|
| `id` | UUID | Vehicle ID |

### Response

```text
204 No Content
```

---

# 📍 Vehicle Location APIs

Base URL:

```text
/api/v1/vehicle-locations
```

These APIs manage GPS location information for vehicles.

---

## 1. Save Vehicle Location

```http
POST /api/v1/vehicle-locations
```

### Description

Saves a new GPS location for a vehicle.

### Request Body

```text
VehicleLocationRequest
```

### Response

```text
201 Created
```

Returns:

```text
VehicleLocationResponse
```

### Documented Errors

```text
400 Bad Request
404 Not Found
```

---

## 2. Get Latest Vehicle Location

```http
GET /api/v1/vehicle-locations/{vehicleId}/latest
```

### Path Parameter

| Parameter | Type | Description |
|---|---|---|
| `vehicleId` | UUID | Vehicle ID |

### Response

```text
200 OK
```

Returns:

```text
VehicleLocationResponse
```

If no location is available:

```text
404 Not Found
```

---

## 3. Get Vehicle Location History

```http
GET /api/v1/vehicle-locations/{vehicleId}/history
```

### Path Parameter

| Parameter | Type | Description |
|---|---|---|
| `vehicleId` | UUID | Vehicle ID |

### Query Parameters

| Parameter | Required | Default | Validation |
|---|---|---:|---|
| `page` | No | `0` | `>= 0` |
| `size` | No | `20` | `1 - 100` |

### Example

```http
GET /api/v1/vehicle-locations/50cb5ff7-8193-4627-9805-ce0948c779f7/history?page=0&size=20
```

### Response

```text
200 OK
```

Returns:

```text
PageResponse<VehicleLocationResponse>
```

---

# 📋 API Summary

## Vehicle Management

| Method | Endpoint | Purpose | Status |
|---|---|---|---|
| `POST` | `/api/v1/vehicles` | Create vehicle | `201` |
| `GET` | `/api/v1/vehicles/{id}` | Get vehicle | `200` |
| `GET` | `/api/v1/vehicles` | Get vehicles | `200` |
| `PATCH` | `/api/v1/vehicles/{id}/status` | Update vehicle status | `200` |
| `DELETE` | `/api/v1/vehicles/{id}` | Delete vehicle | `204` |

## Location Management

| Method | Endpoint | Purpose | Status |
|---|---|---|---|
| `POST` | `/api/v1/vehicle-locations` | Save GPS location | `201` |
| `GET` | `/api/v1/vehicle-locations/{vehicleId}/latest` | Get latest location | `200` |
| `GET` | `/api/v1/vehicle-locations/{vehicleId}/history` | Get location history | `200` |

---

# 📦 DTOs

The Vehicle Service uses request and response DTOs to separate the API contract from persistence entities.

## Vehicle Request

```text
VehicleRequest
```

Used when creating a vehicle.

## Vehicle Response

```text
VehicleResponse
```

Used when returning vehicle information.

## Vehicle Status Update Request

```text
VehicleStatusUpdateRequest
```

Used for updating vehicle status.

## Vehicle Location Request

```text
VehicleLocationRequest
```

Used when submitting GPS location data.

## Vehicle Location Response

```text
VehicleLocationResponse
```

Used when returning GPS location information.

## Page Response

```text
PageResponse<T>
```

Used for paginated vehicle and location responses.

---

# 📄 Pagination

The Vehicle Service uses a standard paginated response:

```text
PageResponse<T>
```

The response contains:

```text
content
page
size
totalElements
totalPages
first
last
```

Example structure:

```json
{
  "content": [],
  "page": 0,
  "size": 20,
  "totalElements": 0,
  "totalPages": 0,
  "first": true,
  "last": true
}
```

---

# 📡 Vehicle Location Flow

```text
GPS Device / Client
        │
        │ POST location
        ▼
┌───────────────────────┐
│     API Gateway       │
│       :8080           │
└───────────┬───────────┘
            │
            ▼
┌───────────────────────┐
│   Vehicle Service     │
│       :8081           │
└───────────┬───────────┘
            │
            ├──────────────► PostgreSQL
            │
            │
            └──────────────► Kafka
                                  │
                                  ▼
                           Other Services
```

---

# 🔄 Vehicle Management Flow

```text
Client
  │
  │ POST /api/v1/vehicles
  ▼
API Gateway
  │
  ▼
Vehicle Service
  │
  ├── Validate request
  │
  ├── Check vehicle
  │
  ├── Save vehicle
  │
  ├── PostgreSQL
  │
  └── Publish Kafka event
```

---

# 🌐 API Gateway Integration

The API Gateway forwards Vehicle Service requests to:

```text
http://localhost:8081
```

Configured gateway paths:

```text
/api/v1/vehicles/**
/api/v1/vehicle-locations/**
```

Therefore, clients can access Vehicle Service through:

```text
http://localhost:8080/api/v1/vehicles
```

and:

```text
http://localhost:8080/api/v1/vehicle-locations
```

instead of directly accessing port `8081`.

---

# 📨 Kafka Events

Vehicle Service uses the shared:

```text
common-kafka
```

module.

Vehicle-related events supported by the platform include:

```text
VEHICLE_CREATED
VEHICLE_UPDATED
VEHICLE_STATUS_CHANGED
VEHICLE_DELETED
LOCATION_UPDATED
```

The location update flow is designed to support event-driven communication with other microservices such as Tracking Service.

---

# 🧩 Common Kafka Module

The service includes:

```xml
<dependency>
    <groupId>com.smartwaste</groupId>
    <artifactId>common-kafka</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

The shared module provides common Kafka event contracts used across the platform.

---

# 🩺 Actuator

Spring Boot Actuator exposes:

```text
/actuator/health
/actuator/info
```

Health check:

```http
GET http://localhost:8081/actuator/health
```

Example:

```json
{
  "status": "UP"
}
```

---

# 📚 Swagger / OpenAPI

Swagger UI:

```text
http://localhost:8081/swagger-ui.html
```

OpenAPI specification:

```text
http://localhost:8081/v3/api-docs
```

The controllers are secured using:

```java
@SecurityRequirement(name = "Bearer Authentication")
```

Therefore, protected API operations require a valid bearer token.

---

# 📝 Logging

The service uses a request correlation ID in its console logging pattern:

```text
%d{yyyy-MM-dd HH:mm:ss.SSS} %-5level [%thread] [%X{requestId:-N/A}] %logger{36} - %msg%n
```

The request ID allows requests to be traced across the microservice architecture.

Example:

```text
2026-09-20 20:30:10.123 INFO
[http-nio-8081-exec-1]
[abc-123]
com.smartwaste.vehicle...
```

---

# 💬 Application Messages

Configured vehicle messages include:

```text
Vehicle created successfully.
Vehicle updated successfully.
Vehicle deleted successfully.
Vehicle retrieved successfully.
Vehicles retrieved successfully.
Vehicle not found with id: %s
Vehicle with this number already exists.
```

---

# 🚀 Running the Service

## Prerequisites

Make sure the following are running:

```text
Java 21
Maven
PostgreSQL
Kafka
WSO2 Identity Server
```

---

## 1. Start PostgreSQL

Create/use the database:

```text
vehicle_db
```

The configured connection is:

```text
jdbc:postgresql://localhost:5432/vehicle_db
```

---

## 2. Start Kafka

Kafka must be available at:

```text
localhost:9092
```

---

## 3. Start WSO2 Identity Server

WSO2 should be available at:

```text
https://localhost:9443
```

Required endpoints:

```text
https://localhost:9443/oauth2/token
https://localhost:9443/oauth2/jwks
```

---

## 4. Build Project

From the project root:

```bash
mvn clean install
```

---

## 5. Run Vehicle Service

```bash
mvn spring-boot:run
```

The service starts on:

```text
http://localhost:8081
```

---

# 🧪 Testing

## Health

```http
GET http://localhost:8081/actuator/health
```

---

## Swagger

```text
http://localhost:8081/swagger-ui.html
```

---

## OpenAPI

```text
http://localhost:8081/v3/api-docs
```

---

## Vehicle API

```http
GET http://localhost:8081/api/v1/vehicles?page=0&size=20
```

---

## Latest Location

```http
GET http://localhost:8081/api/v1/vehicle-locations/{vehicleId}/latest
```

---

## Location History

```http
GET http://localhost:8081/api/v1/vehicle-locations/{vehicleId}/history?page=0&size=20
```

---

# 🔐 Authentication Example

Requests to secured endpoints require an access token:

```http
Authorization: Bearer <ACCESS_TOKEN>
```

Example:

```http
GET http://localhost:8081/api/v1/vehicles
Authorization: Bearer eyJ...
```

---

# 📦 Maven Dependencies

Major dependencies used by the service:

```text
spring-boot-starter-actuator
spring-boot-starter-data-jpa
spring-boot-starter-flyway
spring-boot-starter-web
flyway-database-postgresql
spring-boot-starter-security
spring-boot-starter-oauth2-resource-server
spring-boot-starter-oauth2-client
postgresql
lombok
common-kafka
jackson-datatype-jsr310
spring-kafka
springdoc-openapi-starter-webmvc-ui
spring-boot-configuration-processor
```

---

# 🔧 Important Configuration

| Configuration | Value |
|---|---|
| Server Port | `8081` |
| Database | `vehicle_db` |
| PostgreSQL | `localhost:5432` |
| Kafka | `localhost:9092` |
| Kafka Topic | `vehicle-location-updated` |
| Kafka Consumer Group | `vehicle-group` |
| WSO2 | `https://localhost:9443` |
| Swagger UI | `/swagger-ui.html` |
| OpenAPI | `/v3/api-docs` |
| Health | `/actuator/health` |
| Vehicle API | `/api/v1/vehicles` |
| Location API | `/api/v1/vehicle-locations` |

---

# 🔗 Service Integration

Vehicle Service is part of the Smart Waste Management Platform.

```text
                         Smart Waste Platform
                                  │
                                  ▼
                         ┌─────────────────┐
                         │   API Gateway   │
                         │      :8080      │
                         └────────┬────────┘
                                  │
                                  ▼
                         ┌─────────────────┐
                         │ Vehicle Service │
                         │      :8081      │
                         └────────┬────────┘
                                  │
                 ┌────────────────┼────────────────┐
                 │                │                │
                 ▼                ▼                ▼
            PostgreSQL          Kafka           WSO2
            vehicle_db         :9092            :9443
                                  │
                                  ▼
                         Other Microservices
```

---

# 🎯 Key Features

- 🚗 Vehicle CRUD management
- 🔄 Vehicle status management
- 📍 GPS location management
- 🕐 Latest location retrieval
- 🗺️ Location history
- 📄 Pagination
- 🔎 Vehicle status filtering
- ↕️ Sorting
- 📨 Kafka event communication
- 🔐 OAuth 2.0 / JWT security
- 🗄️ PostgreSQL persistence
- 🔄 Flyway migrations
- 📚 Swagger / OpenAPI
- 🩺 Actuator health monitoring
- 🔗 Request correlation ID logging

---

# 🏁 Quick Start

```bash
# Build entire project
mvn clean install

# Start infrastructure
# PostgreSQL
# Kafka
# WSO2 Identity Server

# Run Vehicle Service
mvn spring-boot:run
```

Service:

```text
http://localhost:8081
```

Swagger:

```text
http://localhost:8081/swagger-ui.html
```

Health:

```text
http://localhost:8081/actuator/health
```

API:

```text
http://localhost:8081/api/v1/vehicles
```

Location API:

```text
http://localhost:8081/api/v1/vehicle-locations
```

---

## 📄 License

This project is part of the Smart Waste Management Platform.