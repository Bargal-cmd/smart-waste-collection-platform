# 👤 Driver Service

<div align="center">

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-blue)
![Apache Kafka](https://img.shields.io/badge/Apache-Kafka-black)
![Flyway](https://img.shields.io/badge/Flyway-Database%20Migration-red)
![Swagger](https://img.shields.io/badge/OpenAPI-Swagger-green)

**Driver Management Microservice for Smart Waste Management Platform**

</div>

---

# 📑 Table of Contents

- [Overview](#-overview)
- [Responsibilities](#-responsibilities)
- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Database Design](#-database-design)
- [Driver Status](#-driver-status)
- [REST APIs](#-rest-apis)
- [Kafka Integration](#-kafka-integration)
- [Event Flow](#-event-flow)
- [Request ID Propagation](#-request-id-propagation)
- [Validation](#-validation)
- [Exception Handling](#-exception-handling)
- [Security](#-security)
- [Configuration](#-configuration)
- [Running the Service](#-running-the-service)
- [Swagger Documentation](#-swagger-documentation)
- [Health Check](#-health-check)
- [API Gateway Integration](#-api-gateway-integration)
- [Future Enhancements](#-future-enhancements)

---

# 📌 Overview

Driver Service is responsible for managing driver-related operations within the Smart Waste Management Platform.

It provides REST APIs for:

- Creating drivers
- Retrieving drivers
- Listing drivers
- Updating drivers
- Updating driver licenses
- Deleting drivers

The service also publishes driver lifecycle events through Apache Kafka so that other microservices can react to driver changes.

The service follows an **event-driven microservices architecture**.

---

# 🎯 Responsibilities

Driver Service is responsible for:

- Managing driver information
- Maintaining driver license information
- Updating driver records
- Updating driver license details
- Publishing driver events
- Providing paginated driver APIs
- PostgreSQL persistence
- Flyway database migrations
- JWT-based API security
- Swagger/OpenAPI documentation
- Health monitoring

The service is **not responsible for**:

- Vehicle management
- Route planning
- Notification delivery
- Driver-vehicle assignment logic
- Identity management

These responsibilities belong to their respective services.

---

# ✨ Features

- ✅ Create Driver
- ✅ Get Driver by ID
- ✅ Get All Drivers
- ✅ Update Driver
- ✅ Update Driver License
- ✅ Delete Driver
- ✅ Driver Status Management
- ✅ License Management
- ✅ Kafka Event Publishing
- ✅ PostgreSQL Persistence
- ✅ Flyway Database Migration
- ✅ OAuth 2.0 / JWT Security
- ✅ Swagger / OpenAPI Documentation
- ✅ Pagination
- ✅ Sorting
- ✅ Request ID Logging
- ✅ Actuator Health Monitoring

---

# 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| Java | 21 |
| Spring Boot | 4.x |
| Spring Web | REST APIs |
| Spring Data JPA | Database persistence |
| PostgreSQL | Relational database |
| Apache Kafka | Event-driven communication |
| Spring Kafka | Kafka producer |
| Flyway | Database migration |
| Spring Security | API security |
| OAuth 2.0 Resource Server | JWT validation |
| WSO2 Identity Server | Identity Provider |
| SpringDoc OpenAPI | Swagger documentation |
| Spring Boot Actuator | Monitoring |
| Maven | Build tool |
| Lombok | Boilerplate reduction |

---

# 🏗️ Architecture

```text
                         ┌──────────────────────┐
                         │     API Gateway      │
                         │       :8080          │
                         └──────────┬───────────┘
                                    │
                                    │ REST
                                    ▼
                         ┌──────────────────────┐
                         │    Driver Service    │
                         │       :8082          │
                         └──────────┬───────────┘
                                    │
                     ┌──────────────┼──────────────┐
                     │              │              │
                     ▼              ▼              ▼
               PostgreSQL         Kafka          WSO2
                driver_db        :9092        Identity Server
                                    │
                         ┌──────────┴──────────┐
                         ▼                     ▼
                Notification Service   Assignment Service
```

---

# 🔄 Event-Driven Architecture

Driver Service publishes driver changes to Kafka.

```text
Client
  │
  ▼
API Gateway
  │
  ▼
Driver Service
  │
  ├──────────────► PostgreSQL
  │
  ▼
DriverEventProducer
  │
  ▼
driver-events
  │
  ├──────────────► Notification Service
  │
  └──────────────► Driver Assignment Service
```

---

# 📂 Project Structure

```text
driver-service/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── smartwaste/
│   │   │           └── driver/
│   │   │               │
│   │   │               ├── config/
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   └── DriverController.java
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── request/
│   │   │               │   │   ├── DriverRequest.java
│   │   │               │   │   └── LicenseUpdateRequest.java
│   │   │               │   └── response/
│   │   │               │       ├── DriverResponse.java
│   │   │               │       └── PageResponse.java
│   │   │               │
│   │   │               ├── entity/
│   │   │               ├── exception/
│   │   │               ├── kafka/
│   │   │               │   └── producer/
│   │   │               │       └── DriverEventProducer.java
│   │   │               ├── mapper/
│   │   │               ├── repository/
│   │   │               ├── service/
│   │   │               │   └── impl/
│   │   │               └── validation/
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

# 🗄️ Database Design

Database:

```text
driver_db
```

Main table:

```text
drivers
```

Current driver data model contains:

| Column | Type |
|---|---|
| `id` | UUID |
| `first_name` | VARCHAR |
| `last_name` | VARCHAR |
| `phone_number` | VARCHAR |
| `license_number` | VARCHAR |
| `license_type` | VARCHAR |
| `license_expiry_date` | DATE |
| `status` | VARCHAR |
| `created_at` | TIMESTAMP |
| `updated_at` | TIMESTAMP |

---

# 🚦 Driver Status

The project README defines the following driver statuses:

```text
ACTIVE
INACTIVE
SUSPENDED
```

These statuses represent the driver's current operational state.

---

# 🌐 REST APIs

Base URL:

```text
/api/v1/drivers
```

The controller requires Bearer authentication and validates request bodies using Jakarta Bean Validation. fileciteturn71file1L25-L35

---

## 1. Create Driver

```http
POST /api/v1/drivers
```

Request body:

```text
DriverRequest
```

Response:

```text
201 Created
```

The controller calls:

```text
driverService.createDriver(request)
```

and returns:

```text
DriverResponse
```

---

## 2. Get Driver By ID

```http
GET /api/v1/drivers/{id}
```

Path parameter:

```text
id = UUID
```

Response:

```text
200 OK
```

Response type:

```text
DriverResponse
```

---

## 3. Get All Drivers

```http
GET /api/v1/drivers
```

Query parameters:

```text
page
size
sort
```

Defaults:

```text
page = 0
size = 20
sort = createdAt,desc
```

Validation:

```text
page >= 0
size >= 1
size <= 100
```

Example:

```http
GET /api/v1/drivers?page=0&size=20&sort=createdAt,desc
```

Response:

```text
PageResponse<DriverResponse>
```

The controller explicitly applies these pagination and sorting defaults. fileciteturn71file1L69-L104

---

## 4. Update Driver

```http
PUT /api/v1/drivers/{id}
```

Request body:

```text
DriverRequest
```

Response:

```text
200 OK
```

---

## 5. Update Driver License

```http
PATCH /api/v1/drivers/{id}/license
```

Request body:

```text
LicenseUpdateRequest
```

Response:

```text
200 OK
```

The license update is a separate partial-update operation implemented using `PATCH`. fileciteturn71file1L121-L133

---

## 6. Delete Driver

```http
DELETE /api/v1/drivers/{id}
```

Response:

```text
204 No Content
```

---

# 📋 API Summary

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/v1/drivers` | Create driver |
| `GET` | `/api/v1/drivers/{id}` | Get driver |
| `GET` | `/api/v1/drivers` | Get paginated drivers |
| `PUT` | `/api/v1/drivers/{id}` | Update driver |
| `PATCH` | `/api/v1/drivers/{id}/license` | Update license |
| `DELETE` | `/api/v1/drivers/{id}` | Delete driver |

---

# 📄 Pagination

The driver listing API returns:

```text
PageResponse<DriverResponse>
```

Parameters:

| Parameter | Default | Validation |
|---|---:|---|
| `page` | `0` | `>= 0` |
| `size` | `20` | `1 - 100` |
| `sort` | `createdAt,desc` | String |

Example:

```http
GET /api/v1/drivers?page=0&size=20&sort=createdAt,desc
```

---

# 📨 Kafka Integration

Driver Service acts as a **Kafka Producer**.

Kafka broker:

```text
localhost:9092
```

The producer uses:

```text
KafkaTemplate<String, Object>
```

and publishes:

```text
DriverEvent
```

to:

```text
KafkaTopics.DRIVER_EVENTS
```

fileciteturn71file2L16-L25

---

# 📡 Published Kafka Topic

```text
driver-events
```

---

# 📨 Published Events

The Driver Service publishes driver lifecycle events including:

```text
DRIVER_CREATED
DRIVER_UPDATED
DRIVER_DELETED
LICENSE_UPDATED
```

These events allow other services to react without making synchronous calls to Driver Service.

---

# 🔗 Request ID Propagation

The Kafka producer reads the request ID from the logging MDC:

```java
String requestId = MDC.get("requestId");
```

It then adds the value to the Kafka message using:

```text
X-Request-ID
```

header.

Flow:

```text
HTTP Request
     │
     ▼
Request ID
     │
     ▼
MDC
     │
     ▼
Driver Service
     │
     ▼
DriverEventProducer
     │
     ▼
Kafka Message
     │
     └── X-Request-ID
```

The producer explicitly adds `X-Request-ID` to the Kafka message before publishing. fileciteturn71file2L21-L41

---

# 🔄 Event Flow

```text
Driver Created
      │
      ▼
Driver Service
      │
      ▼
DriverEventProducer
      │
      ▼
driver-events
      │
      ├─────────────────────┐
      ▼                     ▼
Notification Service   Assignment Service
```

The same pattern applies to driver updates, deletions, and license updates.

---

# 🔐 Security

Driver Service is configured as an OAuth 2.0 Resource Server.

WSO2 Identity Server:

```text
https://localhost:9443
```

JWT issuer:

```text
https://localhost:9443/oauth2/token
```

JWKS endpoint:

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

fileciteturn71file3L25-L30

REST requests should provide:

```http
Authorization: Bearer <ACCESS_TOKEN>
```

---

# ✅ Validation

The driver controller uses Jakarta Bean Validation for request bodies.

Pagination validation:

```text
page >= 0
size >= 1
size <= 100
```

The request DTOs used by the controller include:

```text
DriverRequest
LicenseUpdateRequest
```

---

# ⚠️ Exception Handling

The project README defines global exception handling for common cases including:

```text
Driver Not Found
Duplicate License Number
Validation Failed
Database Exception
```

The service uses centralized exception handling rather than returning ad-hoc error responses from individual controller methods.

---

# ⚙️ Configuration

## Service

```text
Port: 8082
Application Name: driver-service
```

The application configuration sets the service port to `8082` and the application name to `driver-service`. fileciteturn71file3L1-L6

---

## PostgreSQL

Database:

```text
driver_db
```

Connection:

```text
jdbc:postgresql://localhost:5432/driver_db
```

Username:

```text
postgres
```

Local development password:

```text
root
```

fileciteturn71file3L8-L11

> For production, credentials should be provided through environment variables or a secret-management system.

---

## JPA

Hibernate configuration:

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true
```

The service validates the existing schema rather than automatically creating or modifying it. fileciteturn71file3L13-L16

---

## Flyway

Flyway is enabled:

```yaml
spring:
  flyway:
    enabled: true
    locations: classpath:db/migration
```

Migration files:

```text
src/main/resources/db/migration/
```

fileciteturn71file3L18-L20

---

## Kafka

```yaml
spring:
  kafka:
    bootstrap-servers: localhost:9092
```

fileciteturn71file3L22-L23

---

# 📚 Swagger / OpenAPI

Swagger UI:

```text
http://localhost:8082/swagger-ui.html
```

OpenAPI specification:

```text
http://localhost:8082/v3/api-docs
```

Configuration:

```yaml
springdoc:
  swagger-ui:
    path: /swagger-ui.html

  api-docs:
    path: /v3/api-docs
```

fileciteturn71file3L32-L36

---

# 🩺 Health Check

Actuator exposes:

```text
health
info
```

Health endpoint:

```http
GET http://localhost:8082/actuator/health
```

Expected response:

```json
{
  "status": "UP"
}
```

Configuration:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info
```

fileciteturn71file3L38-L42

---

# 📝 Logging

The console logging pattern includes the request ID:

```text
%d{yyyy-MM-dd HH:mm:ss.SSS}
%-5level
[%thread]
[%X{requestId:-N/A}]
%logger{36}
-
%msg%n
```

This supports request tracing across the microservice architecture. fileciteturn71file3L43-L45

---

# 🌐 API Gateway Integration

Driver Service runs directly on:

```text
http://localhost:8082
```

The API Gateway exposes Driver Service through:

```text
http://localhost:8080/api/v1/drivers
```

Direct API:

```text
http://localhost:8082/api/v1/drivers
```

Gateway API:

```text
http://localhost:8080/api/v1/drivers
```

For the admin web dashboard, the API Gateway endpoint should be used.

---

# 🧪 Testing

## Health

```http
GET http://localhost:8082/actuator/health
```

---

## Swagger

```text
http://localhost:8082/swagger-ui.html
```

---

## Get All Drivers

```http
GET http://localhost:8082/api/v1/drivers?page=0&size=20&sort=createdAt,desc
```

---

## Get Driver

```http
GET http://localhost:8082/api/v1/drivers/{driverId}
```

---

## Create Driver

```http
POST http://localhost:8082/api/v1/drivers
```

Headers:

```http
Authorization: Bearer <ACCESS_TOKEN>
Content-Type: application/json
```

Request body:

```text
DriverRequest
```

---

## Update Driver

```http
PUT http://localhost:8082/api/v1/drivers/{driverId}
```

Headers:

```http
Authorization: Bearer <ACCESS_TOKEN>
Content-Type: application/json
```

---

## Update License

```http
PATCH http://localhost:8082/api/v1/drivers/{driverId}/license
```

Headers:

```http
Authorization: Bearer <ACCESS_TOKEN>
Content-Type: application/json
```

Request body:

```text
LicenseUpdateRequest
```

---

## Delete Driver

```http
DELETE http://localhost:8082/api/v1/drivers/{driverId}
```

---

# 🚀 Running the Service

## Prerequisites

Make sure the following are running:

```text
Java 21
Maven
PostgreSQL
Apache Kafka
WSO2 Identity Server
```

---

## 1. Start PostgreSQL

Create/use:

```text
driver_db
```

Connection:

```text
localhost:5432
```

---

## 2. Start Kafka

Kafka:

```text
localhost:9092
```

---

## 3. Start WSO2

WSO2:

```text
https://localhost:9443
```

Required endpoints:

```text
https://localhost:9443/oauth2/token
https://localhost:9443/oauth2/jwks
```

---

## 4. Build

From the project root:

```bash
mvn clean install
```

---

## 5. Run Driver Service

```bash
mvn spring-boot:run
```

Service:

```text
http://localhost:8082
```

---

# 🔄 Complete Driver Flow

```text
                       Client
                         │
                         ▼
                  API Gateway :8080
                         │
                         ▼
                  Driver Service
                         │
              ┌──────────┴──────────┐
              │                     │
              ▼                     ▼
         PostgreSQL               Kafka
          driver_db          driver-events
                                    │
                         ┌──────────┴──────────┐
                         ▼                     ▼
                 Notification Service   Assignment Service
```

---

# 🧩 Service Boundaries

## Driver Service

Owns:

```text
Driver
Driver Profile
Driver License
Driver Status
Driver Events
```

## Driver Assignment Service

Owns:

```text
Driver-Vehicle Assignment
Assignment Lifecycle
```

## Vehicle Service

Owns:

```text
Vehicle
Vehicle Status
Vehicle Location
```

## Notification Service

Consumes:

```text
Driver Events
```

and generates notifications based on relevant driver changes.

---

# 📌 Important Endpoints

| Endpoint | Description |
|---|---|
| `POST /api/v1/drivers` | Create driver |
| `GET /api/v1/drivers` | List drivers |
| `GET /api/v1/drivers/{id}` | Get driver |
| `PUT /api/v1/drivers/{id}` | Update driver |
| `PATCH /api/v1/drivers/{id}/license` | Update license |
| `DELETE /api/v1/drivers/{id}` | Delete driver |
| `GET /actuator/health` | Health check |
| `GET /actuator/info` | Service information |
| `/swagger-ui.html` | Swagger UI |
| `/v3/api-docs` | OpenAPI specification |

---

# 🎯 Key Capabilities

```text
                    Driver Service
                          │
          ┌───────────────┼───────────────┐
          │               │               │
          ▼               ▼               ▼
     REST APIs        PostgreSQL         Kafka
          │               │               │
          │               │               ▼
          │               │        Driver Events
          │               │               │
          ▼               ▼               ├──► Notification
       Driver          driver_db           │
     Management                           └──► Assignment
```

---

# 🚧 Future Enhancements

Potential future enhancements:

- Driver Availability Tracking
- License Expiry Alerts
- Driver Performance Metrics
- Driver Attendance
- Redis Cache
- Audit Logs
- Prometheus Metrics
- Grafana Dashboard
- Docker Deployment
- Kubernetes Deployment

---

# 🏁 Quick Start

```bash
# Build the project
mvn clean install

# Start infrastructure
# PostgreSQL
# Kafka
# WSO2 Identity Server

# Start Driver Service
mvn spring-boot:run
```

Service:

```text
http://localhost:8082
```

Swagger:

```text
http://localhost:8082/swagger-ui.html
```

Health:

```text
http://localhost:8082/actuator/health
```

Drivers:

```text
http://localhost:8082/api/v1/drivers
```

Gateway:

```text
http://localhost:8080/api/v1/drivers
```

---

# 📄 Project

**Smart Waste Management Platform**

**Service:** Driver Service

**Architecture:**

```text
Event-Driven Microservices Architecture
```
