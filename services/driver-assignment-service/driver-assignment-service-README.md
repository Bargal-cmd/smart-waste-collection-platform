# Driver Assignment Service

Driver Assignment Service is responsible for managing assignments between drivers and vehicles in the Smart Waste Management Platform.

The service provides REST APIs for creating, retrieving, updating, and deleting assignments. It also publishes assignment lifecycle events through Apache Kafka so that other microservices can react to assignment changes.

---

## 📌 Service Information

| Property | Value |
|---|---|
| Service Name | `driver-assignment-service` |
| Port | `8083` |
| Database | PostgreSQL |
| Database Name | `assignment_db` |
| Kafka | `localhost:9092` |
| Kafka Consumer Group | `assignment-group` |
| Authentication | OAuth 2.0 Resource Server / JWT |
| Identity Provider | WSO2 Identity Server |
| Database Migration | Flyway |
| API Documentation | SpringDoc OpenAPI |
| Monitoring | Spring Boot Actuator |

The service is configured to run on port `8083` with application name `driver-assignment-service`. fileciteturn70file2L1-L6

---

# 🎯 Responsibilities

The Driver Assignment Service manages:

- Driver-vehicle assignments
- Assignment creation
- Assignment retrieval
- Assignment listing
- Assignment updates
- Assignment deletion
- Assignment lifecycle events
- Kafka event publishing
- PostgreSQL persistence
- Flyway database migrations
- JWT-based API security
- Swagger/OpenAPI documentation
- Actuator monitoring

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
                         │ Driver Assignment    │
                         │      Service         │
                         │       :8083          │
                         └──────────┬───────────┘
                                    │
                     ┌──────────────┼──────────────┐
                     │              │              │
                     ▼              ▼              ▼
               PostgreSQL         Kafka          WSO2
               assignment_db     :9092        Identity Server
                                    │
                                    ▼
                           Other Microservices
```

---

# 🔄 Event-Driven Architecture

Assignment changes are published as Kafka events.

```text
Assignment REST API
        │
        ▼
Assignment Service
        │
        ▼
AssignmentEventProducer
        │
        ▼
Apache Kafka
        │
        ▼
Assignment Event Consumers
        │
        ▼
Other Microservices
```

The service publishes `AssignmentEvent` messages using the shared `KafkaTopics.ASSIGNMENT_EVENTS` topic and propagates the `X-Request-ID` header from the request MDC. fileciteturn70file1L16-L27 fileciteturn70file1L29-L41

---

# 🛠️ Technology Stack

The supplied service configuration shows the following technologies:

- Java / Spring Boot application
- Spring Web REST APIs
- Spring Data JPA
- PostgreSQL
- Flyway
- Spring Security
- OAuth 2.0 Resource Server
- Spring Kafka
- Apache Kafka
- SpringDoc OpenAPI
- Spring Boot Actuator
- Jakarta Bean Validation
- Lombok

---

# 📂 Project Structure

```text
driver-assignment-service/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── smartwaste/
│   │   │           └── assignment/
│   │   │               │
│   │   │               ├── config/
│   │   │               │   ├── OpenApiConfig.java
│   │   │               │   └── RequestIdMdcFilter.java
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   └── AssignmentController.java
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── request/
│   │   │               │   │   ├── CreateAssignmentRequest.java
│   │   │               │   │   └── UpdateAssignmentRequest.java
│   │   │               │   └── response/
│   │   │               │       ├── AssignmentResponse.java
│   │   │               │       └── PageResponse.java
│   │   │               │
│   │   │               ├── entity/
│   │   │               ├── enums/
│   │   │               ├── exception/
│   │   │               ├── kafka/
│   │   │               │   ├── consumer/
│   │   │               │   ├── mapper/
│   │   │               │   └── producer/
│   │   │               │       └── AssignmentEventProducer.java
│   │   │               ├── mapper/
│   │   │               ├── repository/
│   │   │               ├── security/
│   │   │               ├── service/
│   │   │               └── service/impl/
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

The package structure shown in the current project includes configuration, controller, DTO, entity, enum, exception, Kafka, mapper, repository, security, service, and validation-related components.

---

# 🌐 REST API

Base URL:

```text
/api/v1/assignments
```

The controller is protected with the Swagger security requirement:

```text
Bearer Authentication
```

and validates incoming request bodies using `@Valid`. fileciteturn70file0L23-L33

---

## 1. Create Assignment

```http
POST /api/v1/assignments
```

Request body:

```text
CreateAssignmentRequest
```

Example structure should follow the current `CreateAssignmentRequest` DTO.

Response:

```text
201 Created
```

The controller calls:

```text
assignmentService.createAssignment(request)
```

and returns an `AssignmentResponse`. fileciteturn70file0L38-L51

---

## 2. Get Assignment By ID

```http
GET /api/v1/assignments/{id}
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
AssignmentResponse
```

The controller delegates to:

```text
assignmentService.getAssignmentById(id)
```

fileciteturn70file0L54-L65

---

## 3. Get All Assignments

```http
GET /api/v1/assignments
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
GET /api/v1/assignments?page=0&size=20&sort=createdAt,desc
```

Response:

```text
PageResponse<AssignmentResponse>
```

fileciteturn70file0L68-L102

---

## 4. Update Assignment

```http
PUT /api/v1/assignments/{id}
```

Path parameter:

```text
id = UUID
```

Request body:

```text
UpdateAssignmentRequest
```

Response:

```text
200 OK
```

The controller delegates to:

```text
assignmentService.updateAssignment(id, request)
```

fileciteturn70file0L105-L117

---

## 5. Delete Assignment

```http
DELETE /api/v1/assignments/{id}
```

Path parameter:

```text
id = UUID
```

Response:

```text
204 No Content
```

fileciteturn70file0L120-L130

---

# 📋 API Summary

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/v1/assignments` | Create assignment |
| `GET` | `/api/v1/assignments/{id}` | Get assignment |
| `GET` | `/api/v1/assignments` | Get paginated assignments |
| `PUT` | `/api/v1/assignments/{id}` | Update assignment |
| `DELETE` | `/api/v1/assignments/{id}` | Delete assignment |

---

# 📄 Pagination

The assignment list API returns:

```text
PageResponse<AssignmentResponse>
```

Pagination parameters:

| Parameter | Default | Validation |
|---|---:|---|
| `page` | `0` | `>= 0` |
| `size` | `20` | `1 - 100` |
| `sort` | `createdAt,desc` | String |

Example:

```http
GET /api/v1/assignments?page=0&size=20&sort=createdAt,desc
```

---

# 📨 Kafka Integration

Kafka broker:

```text
localhost:9092
```

The service is configured with:

```yaml
spring:
  kafka:
    bootstrap-servers: localhost:9092
```

fileciteturn70file2L33-L34

---

# 📤 Assignment Event Producer

Class:

```text
AssignmentEventProducer
```

The producer uses:

```text
KafkaTemplate<String, Object>
```

and publishes:

```text
AssignmentEvent
```

to:

```text
KafkaTopics.ASSIGNMENT_EVENTS
```

fileciteturn70file1L16-L25

---

## Event Publishing Flow

```text
Create / Update / Delete Assignment
              │
              ▼
      Assignment Service
              │
              ▼
     AssignmentEventProducer
              │
              ▼
      AssignmentEvent
              │
              ▼
     assignment-events
              │
              ▼
       Other Services
```

---

# 🔗 Request ID Propagation

The producer reads the request ID from MDC:

```java
String requestId = MDC.get("requestId");
```

It then adds it to the Kafka message using:

```text
X-Request-ID
```

header.

```java
.setHeader(
    REQUEST_ID_HEADER,
    requestId
)
```

This allows downstream services to correlate Kafka events with the originating HTTP request. fileciteturn70file1L21-L38

---

# 📡 Kafka Consumer Configuration

The service is also configured as a Kafka consumer.

Consumer group:

```text
assignment-group
```

Offset behavior:

```text
earliest
```

Key deserializer:

```text
StringDeserializer
```

Value deserializer:

```text
JsonDeserializer
```

Trusted packages:

```text
*
```

fileciteturn70file2L40-L50

---

# 🔐 Security

The service is configured as an OAuth 2.0 Resource Server.

WSO2 Identity Server endpoints:

```text
https://localhost:9443/oauth2/token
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

fileciteturn70file2L26-L31

REST requests should provide:

```http
Authorization: Bearer <ACCESS_TOKEN>
```

---

# 📚 Swagger / OpenAPI

Swagger UI:

```text
http://localhost:8083/swagger-ui.html
```

OpenAPI specification:

```text
http://localhost:8083/v3/api-docs
```

Configuration:

```yaml
springdoc:
  api-docs:
    path: /v3/api-docs

  swagger-ui:
    path: /swagger-ui.html
```

fileciteturn70file2L58-L63

---

# 🩺 Actuator

The service exposes:

```text
health
info
metrics
```

Configuration:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

fileciteturn70file2L52-L56

Health:

```http
GET http://localhost:8083/actuator/health
```

Metrics:

```http
GET http://localhost:8083/actuator/metrics
```

---

# 🗄️ PostgreSQL

Database:

```text
assignment_db
```

Connection:

```text
jdbc:postgresql://localhost:5432/assignment_db
```

Username:

```text
postgres
```

The current local configuration uses:

```text
password = root
```

fileciteturn70file2L8-L12

> For production deployment, credentials should be supplied through environment variables or a secret-management system rather than committed configuration.

---

# 🔄 JPA Configuration

Hibernate schema behavior:

```text
ddl-auto = validate
```

SQL logging:

```text
show-sql = true
```

Formatted SQL:

```text
hibernate.format_sql = true
```

fileciteturn70file2L14-L20

`validate` means Hibernate validates the existing database schema instead of automatically creating or modifying it.

---

# 🔄 Flyway

Flyway is enabled:

```yaml
spring:
  flyway:
    enabled: true
    locations: classpath:db/migration
    baseline-on-migrate: true
```

Migration files are located under:

```text
src/main/resources/db/migration/
```

fileciteturn70file2L22-L25

---

# 📝 Logging

Console logging includes the request ID:

```text
%d{yyyy-MM-dd HH:mm:ss.SSS}
%-5level
[%thread]
[%X{requestId:-N/A}]
%logger{36}
-
%msg%n
```

This supports request tracing across the microservice architecture. fileciteturn70file2L65-L67

The current logging configuration enables:

```text
org.hibernate.SQL = DEBUG
org.springframework.kafka = INFO
com.smartwaste.assignment = DEBUG
```

fileciteturn70file2L68-L71

---

# 🌐 API Gateway Integration

The service is intended to be accessed through the API Gateway.

Direct service:

```text
http://localhost:8083
```

Through API Gateway:

```text
http://localhost:8080
```

Assignment API through Gateway:

```text
http://localhost:8080/api/v1/assignments
```

For frontend/admin-dashboard integration, use the API Gateway endpoint rather than directly exposing the service.

---

# 🧪 Testing

## Health Check

```http
GET http://localhost:8083/actuator/health
```

---

## Swagger

```text
http://localhost:8083/swagger-ui.html
```

---

## Get Assignments

```http
GET http://localhost:8083/api/v1/assignments?page=0&size=20&sort=createdAt,desc
```

---

## Get Assignment By ID

```http
GET http://localhost:8083/api/v1/assignments/{assignmentId}
```

---

## Create Assignment

```http
POST http://localhost:8083/api/v1/assignments
```

Header:

```http
Authorization: Bearer <ACCESS_TOKEN>
Content-Type: application/json
```

Request body should follow:

```text
CreateAssignmentRequest
```

---

## Update Assignment

```http
PUT http://localhost:8083/api/v1/assignments/{assignmentId}
```

Header:

```http
Authorization: Bearer <ACCESS_TOKEN>
Content-Type: application/json
```

Request body should follow:

```text
UpdateAssignmentRequest
```

---

## Delete Assignment

```http
DELETE http://localhost:8083/api/v1/assignments/{assignmentId}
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
assignment_db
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

Required JWT endpoints:

```text
https://localhost:9443/oauth2/token
https://localhost:9443/oauth2/jwks
```

---

## 4. Build the Project

From the project root:

```bash
mvn clean install
```

---

## 5. Run Driver Assignment Service

```bash
mvn spring-boot:run
```

Service:

```text
http://localhost:8083
```

---

# 🔄 Complete Assignment Flow

```text
                         Client
                           │
                           ▼
                    API Gateway :8080
                           │
                           ▼
              Driver Assignment Service
                           │
                 ┌─────────┴─────────┐
                 │                   │
                 ▼                   ▼
            PostgreSQL             Kafka
          assignment_db        assignment-events
                                     │
                                     ▼
                              Other Services
```

---

# 🧩 Service Boundary

Driver Assignment Service owns:

```text
Assignment
```

Driver Service owns:

```text
Driver
```

Vehicle Service owns:

```text
Vehicle
```

The assignment service connects these domain concepts through assignment records and publishes assignment events when assignment state changes.

---

# 📌 Important Endpoints

| Endpoint | Description |
|---|---|
| `POST /api/v1/assignments` | Create assignment |
| `GET /api/v1/assignments` | List assignments |
| `GET /api/v1/assignments/{id}` | Get assignment |
| `PUT /api/v1/assignments/{id}` | Update assignment |
| `DELETE /api/v1/assignments/{id}` | Delete assignment |
| `GET /actuator/health` | Health check |
| `GET /actuator/metrics` | Metrics |
| `/swagger-ui.html` | Swagger UI |
| `/v3/api-docs` | OpenAPI specification |

---

# 🎯 Key Capabilities

```text
                  Driver Assignment Service
                             │
             ┌───────────────┼───────────────┐
             │               │               │
             ▼               ▼               ▼
        REST APIs         PostgreSQL        Kafka
             │               │               │
             │               │               ▼
             │               │       Assignment Events
             │               │
             ▼               ▼
       Assignment       assignment_db
       Management
```

---

# 🏁 Quick Start

```bash
# Build complete project
mvn clean install

# Start infrastructure
# PostgreSQL
# Kafka
# WSO2 Identity Server

# Start Driver Assignment Service
mvn spring-boot:run
```

Service:

```text
http://localhost:8083
```

Swagger:

```text
http://localhost:8083/swagger-ui.html
```

Health:

```text
http://localhost:8083/actuator/health
```

Assignments:

```text
http://localhost:8083/api/v1/assignments
```

Gateway:

```text
http://localhost:8080/api/v1/assignments
```

---

# 📄 Project

**Smart Waste Management Platform**

**Service:** Driver Assignment Service

**Architecture:**

```text
Event-Driven Microservices Architecture
```
