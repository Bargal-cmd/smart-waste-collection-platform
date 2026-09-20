# Route Service

Route Service is a core microservice of the **Smart Waste Management Platform** responsible for managing routes, corporations, operational areas, route points, geofences, and route-geofence associations.

The service also publishes route-related events through Apache Kafka so that other microservices, especially Tracking Service, can maintain local route information and perform real-time route monitoring.

---

# 📌 Service Information

| Property | Value |
|---|---|
| Service Name | `Route-service` |
| Port | `8085` |
| Database | PostgreSQL |
| Database Name | `route_db` |
| Kafka | `localhost:9092` |
| Authentication | OAuth 2.0 / JWT |
| Identity Provider | WSO2 Identity Server |
| Database Migration | Flyway |
| API Documentation | SpringDoc OpenAPI |
| Monitoring | Spring Boot Actuator |

---

# 🎯 Responsibilities

Route Service manages:

- Corporations
- Operational areas
- Waste collection routes
- Route points
- Geofences
- Route-geofence assignments
- Route lifecycle events
- Route point events
- Geofence events
- Route-geofence events

The service is also responsible for publishing route configuration changes through Kafka.

---

# 🏗️ Architecture

```text
                         ┌──────────────────────┐
                         │     API Gateway      │
                         │      Port 8080       │
                         └──────────┬───────────┘
                                    │
                                    │ REST
                                    ▼
                         ┌──────────────────────┐
                         │    Route Service     │
                         │      Port 8085       │
                         └──────────┬───────────┘
                                    │
              ┌─────────────────────┼─────────────────────┐
              │                     │                     │
              ▼                     ▼                     ▼
       ┌──────────────┐      ┌──────────────┐      ┌──────────────┐
       │ PostgreSQL   │      │    Kafka     │      │    WSO2      │
       │   route_db   │      │ localhost:   │      │ Identity     │
       │              │      │    9092      │      │   Server     │
       └──────────────┘      └──────┬───────┘      └──────────────┘
                                    │
                                    ▼
                            Tracking Service
```

---

# 🛠️ Technology Stack

## Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- OAuth 2.0 Resource Server
- Spring Kafka

## Database

- PostgreSQL
- Hibernate / JPA
- Flyway

## Messaging

- Apache Kafka
- Spring Kafka
- Shared `common-kafka` module

## Authentication

- WSO2 Identity Server
- OAuth 2.0
- JWT
- JWKS

## API Documentation

- SpringDoc OpenAPI
- Swagger UI

## Monitoring

- Spring Boot Actuator

---

# 📂 Project Structure

```text
Route-service/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── smartwaste/
│   │   │           └── route/
│   │   │               │
│   │   │               ├── config/
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   ├── AreaController.java
│   │   │               │   ├── CorporationController.java
│   │   │               │   └── RouteController.java
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── request/
│   │   │               │   └── response/
│   │   │               │
│   │   │               ├── entity/
│   │   │               ├── enums/
│   │   │               ├── event/
│   │   │               ├── exception/
│   │   │               │
│   │   │               ├── geofence/
│   │   │               │   ├── controller/
│   │   │               │   ├── dto/
│   │   │               │   ├── entity/
│   │   │               │   ├── kafka/
│   │   │               │   ├── repository/
│   │   │               │   ├── service/
│   │   │               │   └── service/impl/
│   │   │               │
│   │   │               ├── kafka/
│   │   │               │   ├── mapper/
│   │   │               │   └── producer/
│   │   │               │
│   │   │               ├── mapper/
│   │   │               ├── repository/
│   │   │               │
│   │   │               ├── routepoint/
│   │   │               │   ├── controller/
│   │   │               │   ├── dto/
│   │   │               │   ├── entity/
│   │   │               │   ├── kafka/
│   │   │               │   ├── repository/
│   │   │               │   ├── service/
│   │   │               │   └── service/impl/
│   │   │               │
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

---

# ⚙️ Configuration

The Route Service runs on:

```text
http://localhost:8085
```

Application name:

```text
Route-service
```

:contentReference[oaicite:1]{index=1}

---

# 🗄️ PostgreSQL

Database configuration:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/route_db
    username: postgres
    password: root
```

Database:

```text
route_db
```

The service uses PostgreSQL as its persistent database. :contentReference[oaicite:2]{index=2}

> For production environments, database credentials should be provided through environment variables or a secret-management system.

---

# JPA Configuration

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true
    properties:
      hibernate:
        format_sql: true
```

Hibernate uses:

```text
ddl-auto = validate
```

This means Hibernate validates the existing database schema instead of automatically creating or modifying database tables.

SQL logging is enabled and formatted for easier development/debugging.

---

# 🔄 Flyway

Flyway is enabled:

```yaml
spring:
  flyway:
    enabled: true
    locations: classpath:db/migration
```

Migration files are located under:

```text
src/main/resources/db/migration/
```

Flyway is responsible for managing database schema changes.

---

# 📨 Kafka

Kafka server:

```text
localhost:9092
```

:contentReference[oaicite:3]{index=3}

Route Service uses Kafka for event-driven communication with other microservices.

Important event streams include:

```text
route-events
route-geofence-events
route-point-events
geofence-events
```

---

# 🛣️ Route Management

Route management is handled by:

```text
RouteController
```

Base URL:

```text
/api/v1/routes
```

The Route Service manages route configuration and publishes route lifecycle events.

---

# 🚦 Route Lifecycle

The route event flow is:

```text
Route API
   │
   ▼
Route Service
   │
   ├── Create Route
   ├── Update Route
   └── Delete Route
   │
   ▼
RouteEventProducer
   │
   ▼
Kafka
   │
   ▼
Tracking Service
```

The `RouteEventProducer` publishes `RouteEvent` messages through the shared Kafka topic configuration and also propagates the request correlation ID. :contentReference[oaicite:4]{index=4}

---

# 🏢 Corporation Management

Base URL:

```text
/api/v1/corporations
```

Corporations are managed using:

```text
CorporationController
```

---

## Create Corporation

```http
POST /api/v1/corporations
```

Request body:

```text
CreateCorporationRequest
```

Response:

```text
201 Created
```

---

## Get All Corporations

```http
GET /api/v1/corporations
```

Query parameters:

```text
page
size
```

Defaults:

```text
page = 0
size = 10
```

Response:

```text
PageResponse<CorporationResponse>
```

---

## Get Corporation By ID

```http
GET /api/v1/corporations/{id}
```

Path parameter:

```text
id = UUID
```

Response:

```text
200 OK
```

---

## Update Corporation

```http
PUT /api/v1/corporations/{id}
```

Request body:

```text
UpdateCorporationRequest
```

Response:

```text
200 OK
```

---

## Delete Corporation

```http
DELETE /api/v1/corporations/{id}
```

Response:

```text
204 No Content
```

These corporation operations are implemented by `CorporationController`. :contentReference[oaicite:5]{index=5} :contentReference[oaicite:6]{index=6} :contentReference[oaicite:7]{index=7}

---

# 🗺️ Area Management

Base URL:

```text
/api/v1/areas
```

Areas represent operational/geographical areas managed by the Route Service.

---

## Create Area

```http
POST /api/v1/areas
```

Request:

```text
CreateAreaRequest
```

Response:

```text
201 Created
```

---

## Get All Areas

```http
GET /api/v1/areas
```

Query parameters:

```text
page
size
```

Defaults:

```text
page = 0
size = 10
```

---

## Get Area By ID

```http
GET /api/v1/areas/{id}
```

---

## Get Areas By Corporation

```http
GET /api/v1/areas/corporation/{corporationId}
```

Query parameters:

```text
page
size
```

Defaults:

```text
page = 0
size = 10
```

---

## Update Area

```http
PUT /api/v1/areas/{id}
```

Request:

```text
UpdateAreaRequest
```

---

## Delete Area

```http
DELETE /api/v1/areas/{id}
```

Response:

```text
204 No Content
```

These endpoints are implemented by `AreaController`. :contentReference[oaicite:8]{index=8} :contentReference[oaicite:9]{index=9} :contentReference[oaicite:10]{index=10} :contentReference[oaicite:11]{index=11}

---

# 📍 Geofence Management

Geofences are circular geographic zones represented by:

```text
name
latitude
longitude
radius
active
```

Base URL:

```text
/api/v1/geofences
```

The `GeofenceController` exposes CRUD operations for geofences. :contentReference[oaicite:12]{index=12}

---

## Create Geofence

```http
POST /api/v1/geofences
```

Request:

```text
CreateGeofenceRequest
```

Response:

```text
201 Created
```

---

## Get Geofence By ID

```http
GET /api/v1/geofences/{id}
```

---

## Get All Geofences

```http
GET /api/v1/geofences
```

Query parameters:

```text
page
size
```

Defaults:

```text
page = 0
size = 10
```

Response:

```text
PageResponse<GeofenceResponse>
```

---

## Update Geofence

```http
PUT /api/v1/geofences/{id}
```

Request:

```text
UpdateGeofenceRequest
```

Response:

```text
200 OK
```

---

## Delete Geofence

```http
DELETE /api/v1/geofences/{id}
```

Response:

```text
204 No Content
```

---

# 🔗 Route-Geofence Association

A route can have one or more geofences assigned to it.

Base URL:

```text
/api/v1/routes
```

The association is managed through:

```text
RouteGeofenceController
```

---

## Assign Geofence To Route

```http
POST /api/v1/routes/{routeId}/geofences/{geofenceId}
```

Path parameters:

```text
routeId
geofenceId
```

Response:

```text
204 No Content
```

:contentReference[oaicite:13]{index=13}

---

## Get Geofences Assigned To Route

```http
GET /api/v1/routes/{routeId}/geofences
```

Response:

```text
List<Geofence>
```

:contentReference[oaicite:14]{index=14}

---

## Remove Geofence From Route

```http
DELETE /api/v1/routes/{routeId}/geofences/{geofenceId}
```

Response:

```text
204 No Content
```

:contentReference[oaicite:15]{index=15}

---

# 📨 Geofence Events

Whenever geofence configuration changes, Route Service publishes a `GeofenceEvent`.

Kafka topic:

```text
geofence-events
```

The event key is the geofence ID.

```text
GeofenceController
        │
        ▼
GeofenceService
        │
        ▼
GeofenceEventProducer
        │
        ▼
Kafka
        │
        ▼
Tracking Service
```

The producer explicitly publishes `GeofenceEvent` to `geofence-events` using the geofence ID as the Kafka key. :contentReference[oaicite:16]{index=16}

---

# 🔗 Route-Geofence Events

Changes to route-geofence associations are published using:

```text
RouteGeofenceEventProducer
```

The producer uses:

```text
KafkaTopics.ROUTE_GEOFENCE_EVENTS
```

and uses the route ID as the Kafka key. :contentReference[oaicite:17]{index=17}

These events allow Tracking Service to maintain its local route-geofence mapping without making synchronous calls to Route Service.

---

# 📌 Route Point Management

Route points define the planned path of a route.

Base URL:

```text
/api/v1/routes
```

Route points are managed by:

```text
RoutePointController
```

---

## Add Route Point

```http
POST /api/v1/routes/{routeId}/points
```

Request:

```text
CreateRoutePointRequest
```

Response:

```text
201 Created
```

:contentReference[oaicite:18]{index=18}

---

## Get Route Points

```http
GET /api/v1/routes/{routeId}/points
```

Response:

```text
List<RoutePointResponse>
```

:contentReference[oaicite:19]{index=19}

---

## Delete Route Point

```http
DELETE /api/v1/routes/points/{pointId}
```

Response:

```text
204 No Content
```

:contentReference[oaicite:20]{index=20}

---

# 📨 Route Point Events

Route point changes are published through:

```text
RoutePointEventProducer
```

The producer publishes to:

```text
KafkaTopics.ROUTE_POINT_EVENTS
```

and uses:

```text
routeId
```

as the Kafka key. :contentReference[oaicite:21]{index=21}

Flow:

```text
Route Point API
      │
      ▼
RoutePointService
      │
      ▼
RoutePointEventProducer
      │
      ▼
Kafka
      │
      ▼
Tracking Service
      │
      ▼
RoutePointCache
```

Tracking Service can then use the locally cached route points for route deviation detection.

---

# 🗺️ Route Deviation Architecture

Route Service owns the planned route configuration.

Tracking Service performs the actual GPS deviation detection.

```text
                 Route Service
                      │
          ┌───────────┴───────────┐
          │                       │
          ▼                       ▼
     Route Events          Route Point Events
          │                       │
          └───────────┬───────────┘
                      ▼
                    Kafka
                      │
                      ▼
              Tracking Service
                      │
                      ▼
           RouteDeviationDetector
                      │
                      ▼
             Deviation Event
```

This keeps route configuration and real-time tracking responsibilities separated.

---

# 📍 Geofence Architecture

```text
                    Route Service
                         │
              ┌──────────┴──────────┐
              │                     │
              ▼                     ▼
        Geofence CRUD       Route-Geofence Mapping
              │                     │
              ▼                     ▼
       geofence-events      route-geofence-events
              │                     │
              └──────────┬──────────┘
                         ▼
                       Kafka
                         │
                         ▼
                 Tracking Service
                         │
                         ▼
                  Geofence Cache
                         │
                         ▼
                 Geofence Detector
```

Route Service owns:

```text
Geofence configuration
Route-geofence association
```

Tracking Service owns:

```text
GPS processing
ENTER detection
EXIT detection
```

---

# 🔐 Security

The Route Service is configured as an OAuth 2.0 Resource Server.

WSO2 Identity Server:

```text
https://localhost:9443
```

Token issuer:

```text
https://localhost:9443/oauth2/token
```

JWKS:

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

:contentReference[oaicite:22]{index=22}

Protected endpoints require:

```http
Authorization: Bearer <ACCESS_TOKEN>
```

---

# 📚 Swagger / OpenAPI

Swagger UI:

```text
http://localhost:8085/swagger-ui.html
```

OpenAPI:

```text
http://localhost:8085/v3/api-docs
```

Configuration:

```yaml
springdoc:
  swagger-ui:
    path: /swagger-ui.html

  api-docs:
    path: /v3/api-docs
```

:contentReference[oaicite:23]{index=23}

---

# 🩺 Actuator

Exposed Actuator endpoints:

```text
/actuator/health
/actuator/info
```

Configuration:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info
```

:contentReference[oaicite:24]{index=24}

Health check:

```http
GET http://localhost:8085/actuator/health
```

---

# 📝 Logging

The service uses a request correlation ID in its console logging pattern:

```text
%d{yyyy-MM-dd HH:mm:ss.SSS} %-5level [%thread] [%X{requestId:-N/A}] %logger{36} - %msg%n
```

This allows requests to be traced across the microservice architecture.

:contentReference[oaicite:25]{index=25}

---

# 📋 API Summary

## Corporation

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/v1/corporations` | Create corporation |
| `GET` | `/api/v1/corporations` | Get corporations |
| `GET` | `/api/v1/corporations/{id}` | Get corporation |
| `PUT` | `/api/v1/corporations/{id}` | Update corporation |
| `DELETE` | `/api/v1/corporations/{id}` | Delete corporation |

---

## Area

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/v1/areas` | Create area |
| `GET` | `/api/v1/areas` | Get areas |
| `GET` | `/api/v1/areas/{id}` | Get area |
| `GET` | `/api/v1/areas/corporation/{corporationId}` | Get corporation areas |
| `PUT` | `/api/v1/areas/{id}` | Update area |
| `DELETE` | `/api/v1/areas/{id}` | Delete area |

---

## Geofence

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/v1/geofences` | Create geofence |
| `GET` | `/api/v1/geofences` | Get geofences |
| `GET` | `/api/v1/geofences/{id}` | Get geofence |
| `PUT` | `/api/v1/geofences/{id}` | Update geofence |
| `DELETE` | `/api/v1/geofences/{id}` | Delete geofence |

---

## Route-Geofence

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/v1/routes/{routeId}/geofences/{geofenceId}` | Assign geofence |
| `GET` | `/api/v1/routes/{routeId}/geofences` | Get route geofences |
| `DELETE` | `/api/v1/routes/{routeId}/geofences/{geofenceId}` | Remove geofence |

---

## Route Points

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/v1/routes/{routeId}/points` | Add route point |
| `GET` | `/api/v1/routes/{routeId}/points` | Get route points |
| `DELETE` | `/api/v1/routes/points/{pointId}` | Delete route point |

---

# 🔄 Complete Event-Driven Flow

```text
                         Route Service
                              │
             ┌────────────────┼────────────────┐
             │                │                │
             ▼                ▼                ▼
        Route Event      Geofence Event    Route Point Event
             │                │                │
             ▼                ▼                ▼
        route-events    geofence-events   route-point-events
             │                │                │
             └────────────────┼────────────────┘
                              ▼
                            Kafka
                              │
                              ▼
                     Tracking Service
                              │
             ┌────────────────┼────────────────┐
             │                │                │
             ▼                ▼                ▼
         RouteCache     GeofenceCache    RoutePointCache
             │                │                │
             └────────────────┼────────────────┘
                              ▼
                    Real-Time GPS Processing
                              │
                 ┌────────────┴────────────┐
                 ▼                         ▼
          Route Deviation             Geofence
             Detection                Detection
```

---

# 🌐 API Gateway Integration

Route Service is accessed through the API Gateway.

Direct service:

```text
http://localhost:8085
```

Gateway:

```text
http://localhost:8080
```

Route-related APIs are exposed through:

```text
/api/v1/routes/**
/api/v1/geofences/**
/api/v1/corporations/**
/api/v1/areas/**
```

Recommended client access:

```text
http://localhost:8080/api/v1/routes
```

```text
http://localhost:8080/api/v1/geofences
```

```text
http://localhost:8080/api/v1/corporations
```

```text
http://localhost:8080/api/v1/areas
```

---

# 🚀 Running the Service

## Prerequisites

Make sure these services are running:

```text
Java 21
Maven
PostgreSQL
Kafka
WSO2 Identity Server
```

---

## 1. Start PostgreSQL

Database:

```text
route_db
```

Connection:

```text
jdbc:postgresql://localhost:5432/route_db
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

## 4. Build the Project

From the project root:

```bash
mvn clean install
```

---

## 5. Run Route Service

```bash
mvn spring-boot:run
```

Service:

```text
http://localhost:8085
```

---

# 🧪 Testing

## Health

```http
GET http://localhost:8085/actuator/health
```

---

## Swagger

```text
http://localhost:8085/swagger-ui.html
```

---

## OpenAPI

```text
http://localhost:8085/v3/api-docs
```

---

## Get Areas

```http
GET http://localhost:8085/api/v1/areas?page=0&size=10
```

---

## Get Corporations

```http
GET http://localhost:8085/api/v1/corporations?page=0&size=10
```

---

## Get Geofences

```http
GET http://localhost:8085/api/v1/geofences?page=0&size=10
```

---

## Get Route Geofences

```http
GET http://localhost:8085/api/v1/routes/{routeId}/geofences
```

---

## Get Route Points

```http
GET http://localhost:8085/api/v1/routes/{routeId}/points
```

---

# 🔧 Important Configuration

| Configuration | Value |
|---|---|
| Service Port | `8085` |
| Database | `route_db` |
| PostgreSQL | `localhost:5432` |
| Kafka | `localhost:9092` |
| WSO2 | `https://localhost:9443` |
| Swagger UI | `/swagger-ui.html` |
| OpenAPI | `/v3/api-docs` |
| Health | `/actuator/health` |
| Route API | `/api/v1/routes` |
| Area API | `/api/v1/areas` |
| Corporation API | `/api/v1/corporations` |
| Geofence API | `/api/v1/geofences` |
| Route Point API | `/api/v1/routes/{routeId}/points` |

---

# 🎯 Key Features

- 🛣️ Route management
- 🏢 Corporation management
- 🗺️ Area management
- 📍 Geofence management
- 🔗 Route-geofence assignment
- 📌 Route point management
- 📨 Route Kafka events
- 📨 Geofence Kafka events
- 📨 Route-geofence Kafka events
- 📨 Route point Kafka events
- 🔐 OAuth 2.0 / JWT security
- 🗄️ PostgreSQL persistence
- 🔄 Flyway database migrations
- 📚 Swagger / OpenAPI
- 🩺 Actuator monitoring
- 🔗 Correlation ID propagation
- 🔄 Event-driven integration with Tracking Service

---

# 🧩 Service Responsibilities

```text
┌─────────────────────────────────────────────┐
│               Route Service                 │
├─────────────────────────────────────────────┤
│                                             │
│  Corporation                                │
│      │                                      │
│      ▼                                      │
│  Area                                        │
│      │                                      │
│      ▼                                      │
│  Route                                       │
│      │                                      │
│      ├──────────────► Route Points           │
│      │                                      │
│      └──────────────► Geofences              │
│                                             │
│  Configuration changes                      │
│          │                                  │
│          ▼                                  │
│        Kafka                                │
│          │                                  │
└──────────┼──────────────────────────────────┘
           │
           ▼
   Tracking Service
```

---

# 🏁 Quick Start

```bash
# Build project
mvn clean install

# Start infrastructure
# PostgreSQL
# Kafka
# WSO2 Identity Server

# Start Route Service
mvn spring-boot:run
```

Service:

```text
http://localhost:8085
```

Swagger:

```text
http://localhost:8085/swagger-ui.html
```

Health:

```text
http://localhost:8085/actuator/health
```

Route API:

```text
http://localhost:8085/api/v1/routes
```

Geofence API:

```text
http://localhost:8085/api/v1/geofences
```

Area API:

```text
http://localhost:8085/api/v1/areas
```

Corporation API:

```text
http://localhost:8085/api/v1/corporations
```

---

## 📄 License

This project is part of the Smart Waste Management Platform.