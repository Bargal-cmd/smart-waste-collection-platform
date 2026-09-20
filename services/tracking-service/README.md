# Tracking Service

Tracking Service is a microservice of the **Smart Waste Management Platform** responsible for real-time vehicle tracking, GPS location processing, route history, route deviation detection, geofencing, and live location updates.

The service receives vehicle location events through Apache Kafka, processes the location against the assigned route and configured geofences, stores route history, publishes route-deviation events, and provides REST and WebSocket APIs for tracking information.

---

# 📌 Service Information

| Property | Value |
|---|---|
| Service Name | `tracking-service` |
| Port | `8086` |
| Java | 21 |
| Database | PostgreSQL |
| Database Name | `tracking_db` |
| Kafka | `localhost:9092` |
| Kafka Consumer Group | `tracking-group` |
| Authentication | OAuth 2.0 / JWT |
| Identity Provider | WSO2 Identity Server |
| API Documentation | SpringDoc OpenAPI |
| Database Migration | Flyway |
| Real-Time Communication | WebSocket / STOMP |

---

# 🎯 Responsibilities

Tracking Service is responsible for:

- Receiving vehicle GPS location events
- Processing current vehicle locations
- Maintaining vehicle route history
- Detecting route deviations
- Detecting geofence entry and exit
- Maintaining local route and geofence caches
- Publishing route deviation events
- Publishing geofence transition events
- Providing current vehicle location APIs
- Providing location history APIs
- Providing route history APIs
- Providing route playback data
- Providing current vehicle locations by area
- Providing real-time location updates through WebSocket
- Kafka-based asynchronous communication
- JWT-based API security
- PostgreSQL persistence
- Flyway database migrations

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
                         │   Tracking Service   │
                         │      Port 8086       │
                         └──────────┬───────────┘
                                    │
              ┌─────────────────────┼─────────────────────┐
              │                     │                     │
              ▼                     ▼                     ▼
       ┌──────────────┐      ┌──────────────┐      ┌──────────────┐
       │ PostgreSQL   │      │    Kafka     │      │    WSO2      │
       │ tracking_db  │      │ localhost:   │      │ Identity     │
       │              │      │    9092      │      │   Server     │
       └──────────────┘      └──────┬───────┘      └──────────────┘
                                    │
                                    ▼
                            Kafka Event Streams
                                    │
                   ┌────────────────┼────────────────┐
                   ▼                ▼                ▼
             Vehicle Location   Geofence        Route Events
```

---

# 🔄 Tracking Processing Flow

```text
Vehicle Location Event
        │
        ▼
     Kafka
        │
        ▼
VehicleLocationEventConsumer
        │
        ├───────────────► Resolve Assigned Route
        │
        ├───────────────► Save Route History
        │
        ├───────────────► Calculate Route Deviation
        │                         │
        │                         └──► Publish Deviation Event
        │
        └───────────────► Geofence Detection
                                  │
                                  └──► ENTER / EXIT Event
```

The vehicle location consumer receives `VehicleLocationEvent` messages from Kafka and processes route history, route deviation, and geofence detection. :contentReference[oaicite:0]{index=0}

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
- Spring WebSocket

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

## Real-Time Communication

- WebSocket
- STOMP
- Spring Messaging

## API Documentation

- SpringDoc OpenAPI
- Swagger UI

---

# 📂 Project Structure

```text
tracking-service/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── smartwaste/
│   │   │           └── tracking/
│   │   │               │
│   │   │               ├── config/
│   │   │               │   ├── KafkaConsumerConfig.java
│   │   │               │   ├── OpenApiConfig.java
│   │   │               │   └── RequestIdMdcFilter.java
│   │   │               │
│   │   │               ├── controller/
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── request/
│   │   │               │   └── response/
│   │   │               │
│   │   │               ├── entity/
│   │   │               ├── exception/
│   │   │
│   │   │               ├── geofence/
│   │   │               │   ├── kafka/
│   │   │               │   └── model/
│   │   │               │
│   │   │               ├── kafka/
│   │   │               │   ├── consumer/
│   │   │               │   ├── mapper/
│   │   │               │   └── producer/
│   │   │
│   │   │               ├── mapper/
│   │   │               ├── repository/
│   │   │
│   │   │               ├── route/
│   │   │               │   ├── controller/
│   │   │               │   ├── detector/
│   │   │               │   ├── dto/
│   │   │               │   ├── entity/
│   │   │               │   ├── kafka/
│   │   │               │   ├── model/
│   │   │               │   ├── repository/
│   │   │               │   └── service/
│   │   │
│   │   │               ├── security/
│   │   │               ├── service/
│   │   │               ├── service/impl/
│   │   │               └── websocket/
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
http://localhost:8086
```

---

# 🗄️ PostgreSQL

Database configuration:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/tracking_db
    username: postgres
    password: root
    driver-class-name: org.postgresql.Driver
```

Database:

```text
tracking_db
```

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

The service uses:

```text
ddl-auto = validate
```

Hibernate validates the database schema instead of automatically creating or modifying it.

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

Migration files are stored in:

```text
src/main/resources/db/migration/
```

Flyway is responsible for version-controlled database schema changes.

---

# 📨 Kafka

Kafka server:

```text
localhost:9092
```

Tracking Service consumes vehicle location events and other platform events.

---

# 🚗 Vehicle Location Event

The main vehicle location consumer listens to:

```text
vehicle-location
```

Consumer group:

```text
tracking-location
```

The consumer receives:

```text
VehicleLocationEvent
```

and processes:

- Assigned route lookup
- Route history persistence
- Route deviation detection
- Geofence detection

The actual consumer configuration is:

```text
Topic:
vehicle-location

Consumer Group:
tracking-location
```

:contentReference[oaicite:1]{index=1}

---

# 📍 Vehicle Location Processing

When a vehicle location event is received:

```text
VehicleLocationEvent
        │
        ▼
Find assigned route
        │
        ├── Route found
        │      │
        │      ├── Save route history
        │      │
        │      ├── Calculate route deviation
        │      │
        │      └── Detect geofence transition
        │
        └── Route not found
               │
               └── Log warning
```

When a route is assigned to the vehicle, the location is stored in vehicle route history. :contentReference[oaicite:2]{index=2}

---

# 🗺️ Route Deviation Detection

Tracking Service calculates the minimum distance between the current vehicle location and the assigned route.

```text
Vehicle GPS Location
        │
        ▼
RouteDeviationDetector
        │
        ▼
Minimum Distance From Route
        │
        ▼
Compare With Threshold
        │
        ├── Within threshold
        │       │
        │       └── ON_ROUTE
        │
        └── Outside threshold
                │
                └── DEVIATED
```

The detector uses the configured deviation threshold and maintains vehicle route deviation state.

When a deviation begins, a `RouteDeviationEvent` is created and published. :contentReference[oaicite:3]{index=3}

---

# 🚨 Route Deviation Event

The generated event contains information such as:

```text
eventId
vehicleId
routeId
latitude
longitude
distanceFromRoute
deviationThreshold
eventType
eventTime
```

Event type:

```text
ROUTE_DEVIATION_DETECTED
```

The event is published using:

```text
RouteDeviationEventProducer
```

---

# 🛣️ Route History

Tracking Service maintains historical GPS points for vehicles assigned to routes.

Stored information includes:

```text
vehicleId
routeId
latitude
longitude
speed
heading
recordedAt
```

The location event consumer saves route history whenever an assigned route is available. :contentReference[oaicite:4]{index=4}

---

# 📚 Route History APIs

Base URL:

```text
/api/v1/route-history
```

---

## 1. Get Vehicle Route History

```http
GET /api/v1/route-history/vehicle/{vehicleId}
```

Query parameters:

```text
page
size
```

Defaults:

```text
page = 0
size = 20
```

Example:

```http
GET /api/v1/route-history/vehicle/{vehicleId}?page=0&size=20
```

Returns:

```text
PageResponse<VehicleRouteHistoryResponse>
```

---

## 2. Get Route History

```http
GET /api/v1/route-history/route/{routeId}
```

Example:

```http
GET /api/v1/route-history/route/{routeId}?page=0&size=20
```

Returns:

```text
PageResponse<VehicleRouteHistoryResponse>
```

---

## 3. Get Vehicle History By Time Range

```http
GET /api/v1/route-history/vehicle/{vehicleId}/range
```

Required parameters:

```text
start
end
```

Optional:

```text
page
size
```

The `start` and `end` parameters use ISO date-time format.

Example:

```http
GET /api/v1/route-history/vehicle/{vehicleId}/range?start=2026-09-20T08:00:00&end=2026-09-20T18:00:00&page=0&size=20
```

---

## 4. Vehicle Route Playback

```http
GET /api/v1/route-history/vehicle/{vehicleId}/playback
```

Query parameters:

```text
page
size
```

Example:

```http
GET /api/v1/route-history/vehicle/{vehicleId}/playback?page=0&size=20
```

Returns:

```text
PageResponse<RouteHistoryPointResponse>
```

The route-history controller exposes vehicle, route, time-range, and playback endpoints under `/api/v1/route-history`. :contentReference[oaicite:5]{index=5} :contentReference[oaicite:6]{index=6} :contentReference[oaicite:7]{index=7}

---

# 📡 Tracking REST APIs

Base URL:

```text
/api/v1/tracking
```

---

## 1. Update Vehicle Location

```http
POST /api/v1/tracking
```

Request body:

```text
CreateLocationRequest
```

Response:

```text
LocationResponse
```

HTTP status:

```text
201 Created
```

The tracking controller validates the request before passing it to `TrackingService`. :contentReference[oaicite:8]{index=8}

---

## 2. Get Current Vehicle Location

```http
GET /api/v1/tracking/{vehicleId}
```

Example:

```http
GET /api/v1/tracking/{vehicleId}
```

Response:

```text
LocationResponse
```

HTTP status:

```text
200 OK
```

:contentReference[oaicite:9]{index=9}

---

## 3. Get Location History

```http
GET /api/v1/tracking/history/{vehicleId}
```

Query parameters:

| Parameter | Default | Validation |
|---|---:|---|
| `page` | `0` | `>= 0` |
| `size` | `20` | `1 - 100` |

Example:

```http
GET /api/v1/tracking/history/{vehicleId}?page=0&size=20
```

Response:

```text
PageResponse<LocationResponse>
```

:contentReference[oaicite:10]{index=10}

---

## 4. Get Current Locations By Area

```http
GET /api/v1/tracking/areas/{areaId}/vehicles
```

Path parameter:

```text
areaId
```

Response:

```text
PageResponse<LocationResponse>
```

Example:

```http
GET /api/v1/tracking/areas/{areaId}/vehicles
```

:contentReference[oaicite:11]{index=11}

---

# 📋 Tracking API Summary

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/v1/tracking` | Update vehicle location |
| `GET` | `/api/v1/tracking/{vehicleId}` | Get current vehicle location |
| `GET` | `/api/v1/tracking/history/{vehicleId}` | Get location history |
| `GET` | `/api/v1/tracking/areas/{areaId}/vehicles` | Get current vehicle locations by area |

---

# 🛰️ Geofencing

Tracking Service contains a dedicated geofencing module.

```text
com.smartwaste.tracking.geofence
```

Main responsibilities include:

- Maintaining geofence information
- Consuming geofence configuration events
- Detecting vehicle entry
- Detecting vehicle exit
- Publishing geofence transition events

---

# 📍 Geofence Processing

```text
Vehicle GPS Location
        │
        ▼
GeofenceDetector
        │
        ▼
Find Assigned Route
        │
        ▼
Find Geofences Assigned To Route
        │
        ▼
Calculate Distance
        │
        ▼
Check Inside / Outside
        │
        ├──────────────┐
        ▼              ▼
     ENTERED         EXITED
        │              │
        └──────┬───────┘
               ▼
      Geofence Transition Event
```

The geofence detector is triggered after processing the incoming vehicle location event. :contentReference[oaicite:12]{index=12}

---

# 🗺️ Route Events

Tracking Service maintains route information locally through Kafka events.

Relevant components include:

```text
RouteEventConsumer
RoutePointEventConsumer
RouteCache
RoutePointCache
```

This allows Tracking Service to perform route-based processing without requiring synchronous REST calls to Route Service.

---

# 📌 Route Point Processing

Tracking Service consumes route-point events and maintains route points locally.

The route points are used by the route deviation detector to calculate the vehicle's distance from the planned route.

```text
Route Service
     │
     │ Route Point Event
     ▼
   Kafka
     │
     ▼
Tracking Service
     │
     ▼
RoutePointEventConsumer
     │
     ▼
RoutePointCache
     │
     ▼
RouteDeviationDetector
```

---

# 🔌 WebSocket Real-Time Tracking

Tracking Service provides real-time vehicle location updates through WebSocket.

WebSocket components include:

```text
WebSocketConfig
WebSocketAuthInterceptor
WebSocketAuthorizationInterceptor
LocationWebSocketPublisher
```

The WebSocket endpoint is:

```text
/ws/tracking
```

The application uses STOMP messaging for real-time communication.

---

# 📡 WebSocket Architecture

```text
Vehicle Location
       │
       ▼
Tracking Service
       │
       ├──────────────► Kafka
       │
       └──────────────► WebSocket Publisher
                              │
                              ▼
                       STOMP WebSocket
                              │
                              ▼
                           Dashboard
```

Vehicle-specific live location messages are published through:

```text
/topic/vehicles/{vehicleId}/location
```

---

# 🔐 WebSocket Security

WebSocket connections are authenticated using the same JWT-based security architecture.

Relevant components:

```text
WebSocketAuthInterceptor
WebSocketAuthorizationInterceptor
WebSocketConfig
```

The client must establish an authenticated STOMP connection before subscribing to protected location topics.

---

# 📨 Kafka Event Architecture

```text
                         Kafka
                           │
       ┌───────────────────┼───────────────────┐
       │                   │                   │
       ▼                   ▼                   ▼
vehicle-location    geofence-events    route events
       │                   │                   │
       ▼                   ▼                   ▼
VehicleLocation      GeofenceEvent       RouteEvent
Consumer             Consumer            Consumer
       │                   │                   │
       └───────────────┬───┴───────────────────┘
                       ▼
                Tracking Service
```

---

# 🔁 Vehicle Location Event Flow

```text
Vehicle Service
      │
      │ VehicleLocationEvent
      ▼
Kafka: vehicle-location
      │
      ▼
VehicleLocationEventConsumer
      │
      ├──► RouteCache
      │
      ├──► VehicleRouteHistoryRepository
      │
      ├──► RouteDeviationDetector
      │
      ├──► RouteDeviationEventProducer
      │
      └──► GeofenceDetector
```

The consumer explicitly reads `VehicleLocationEvent`, resolves the assigned route, saves route history, performs deviation detection, and invokes geofence detection. :contentReference[oaicite:13]{index=13} :contentReference[oaicite:14]{index=14} :contentReference[oaicite:15]{index=15}

---

# 🔐 Security

Tracking Service is configured as an OAuth 2.0 Resource Server.

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://localhost:9443/oauth2/token
          jwk-set-uri: https://localhost:9443/oauth2/jwks
```

Required request header:

```http
Authorization: Bearer <ACCESS_TOKEN>
```

REST controllers use:

```java
@SecurityRequirement(name = "Bearer Authentication")
```

---

# 📚 Swagger / OpenAPI

OpenAPI:

```text
http://localhost:8086/v3/api-docs
```

Swagger UI:

```text
http://localhost:8086/swagger-ui.html
```

---

# 🩺 Actuator

The following Actuator endpoints are exposed:

```text
/actuator/health
/actuator/info
/actuator/metrics
```

Health:

```http
GET http://localhost:8086/actuator/health
```

Metrics:

```http
GET http://localhost:8086/actuator/metrics
```

---

# 📝 Logging

The service uses request correlation IDs in its logging pattern:

```text
%d{yyyy-MM-dd HH:mm:ss.SSS} %-5level [%thread] [%X{requestId:-N/A}] %logger{36} - %msg%n
```

The Kafka location consumer also reads the `correlationId` Kafka header and places it into the logging MDC.

This allows event processing to retain the request correlation ID across asynchronous Kafka communication. :contentReference[oaicite:16]{index=16}

---

# 📊 Monitoring

The service exposes:

```text
Health
Info
Metrics
```

Spring Kafka logging:

```text
org.springframework.kafka = INFO
```

Hibernate SQL logging:

```text
org.hibernate.SQL = DEBUG
```

---

# 🌐 API Gateway Integration

The Tracking Service is accessed through the API Gateway.

Tracking Service:

```text
http://localhost:8086
```

Gateway:

```text
http://localhost:8080
```

The gateway routes Tracking Service APIs using:

```text
/api/v1/tracking/**
/api/v1/route-history/**
```

Therefore, clients can access:

```text
http://localhost:8080/api/v1/tracking
```

and:

```text
http://localhost:8080/api/v1/route-history
```

---

# 🔄 Complete Tracking Architecture

```text
                         ┌─────────────────┐
                         │   API Gateway   │
                         │      :8080      │
                         └────────┬────────┘
                                  │
                   ┌──────────────┴──────────────┐
                   │                             │
                   ▼                             ▼
          REST Tracking APIs             Route History APIs
                   │                             │
                   └──────────────┬──────────────┘
                                  ▼
                         ┌─────────────────┐
                         │ Tracking Service│
                         │      :8086      │
                         └────────┬────────┘
                                  │
              ┌───────────────────┼───────────────────┐
              │                   │                   │
              ▼                   ▼                   ▼
          PostgreSQL            Kafka             WebSocket
          tracking_db           :9092             /ws/tracking
              │                   │                   │
              │          ┌────────┼────────┐          │
              │          │        │        │          │
              │          ▼        ▼        ▼          ▼
              │      Vehicle   Geofence   Route     Dashboard
              │      Events    Events    Events
              │
              └───────────────────────────────────────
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

Database:

```text
tracking_db
```

Connection:

```text
jdbc:postgresql://localhost:5432/tracking_db
```

---

## 2. Start Kafka

Kafka:

```text
localhost:9092
```

---

## 3. Start WSO2

WSO2 Identity Server:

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

## 5. Run Tracking Service

```bash
mvn spring-boot:run
```

Service:

```text
http://localhost:8086
```

---

# 🧪 Testing

## Health

```http
GET http://localhost:8086/actuator/health
```

---

## Swagger

```text
http://localhost:8086/swagger-ui.html
```

---

## OpenAPI

```text
http://localhost:8086/v3/api-docs
```

---

## Current Vehicle Location

```http
GET http://localhost:8086/api/v1/tracking/{vehicleId}
```

---

## Location History

```http
GET http://localhost:8086/api/v1/tracking/history/{vehicleId}?page=0&size=20
```

---

## Route History

```http
GET http://localhost:8086/api/v1/route-history/vehicle/{vehicleId}?page=0&size=20
```

---

## Route Playback

```http
GET http://localhost:8086/api/v1/route-history/vehicle/{vehicleId}/playback?page=0&size=20
```

---

# 🔧 Important Configuration

| Configuration | Value |
|---|---|
| Server Port | `8086` |
| Database | `tracking_db` |
| PostgreSQL | `localhost:5432` |
| Kafka | `localhost:9092` |
| Kafka Consumer Group | `tracking-group` |
| Location Consumer Group | `tracking-location` |
| Vehicle Location Topic | `vehicle-location` |
| WSO2 | `https://localhost:9443` |
| Swagger | `/swagger-ui.html` |
| OpenAPI | `/v3/api-docs` |
| Health | `/actuator/health` |
| Metrics | `/actuator/metrics` |
| Tracking API | `/api/v1/tracking` |
| Route History API | `/api/v1/route-history` |
| WebSocket | `/ws/tracking` |

---

# 🎯 Key Features

- 📍 Real-time vehicle GPS tracking
- 🛰️ Kafka-based location processing
- 🗺️ Route-aware tracking
- 🚨 Route deviation detection
- 📐 Distance-based deviation calculation
- 🛣️ Vehicle route history
- ▶️ Route playback
- 🧭 Geofence detection
- 🟢 Geofence entry detection
- 🔴 Geofence exit detection
- 📡 Real-time WebSocket updates
- 📍 Current vehicle location
- 🏙️ Current vehicle locations by area
- 📄 Paginated history
- 🔐 OAuth 2.0 / JWT security
- 📨 Event-driven microservice communication
- 🗄️ PostgreSQL persistence
- 🔄 Flyway migrations
- 📚 Swagger / OpenAPI
- 🩺 Actuator monitoring
- 🔗 Correlation ID propagation

---

# 🧩 Service Integration

Tracking Service integrates with other services primarily through Kafka.

```text
┌──────────────────────┐
│   Vehicle Service    │
│        :8081         │
└──────────┬───────────┘
           │
           │ VehicleLocationEvent
           ▼
      ┌───────────┐
      │   Kafka   │
      └─────┬─────┘
            │
            ▼
┌──────────────────────────┐
│     Tracking Service     │
│          :8086            │
└────────────┬─────────────┘
             │
     ┌───────┼────────┬─────────────┐
     ▼       ▼        ▼             ▼
 Route    Geofence  Route        WebSocket
History  Detection Deviation      Clients
     │       │        │             │
     └───────┴────────┴─────────────┘
```

---

# 🏁 Quick Start

```bash
# From project root
mvn clean install

# Start infrastructure
# PostgreSQL
# Kafka
# WSO2 Identity Server

# Run Tracking Service
mvn spring-boot:run
```

Service:

```text
http://localhost:8086
```

Swagger:

```text
http://localhost:8086/swagger-ui.html
```

Health:

```text
http://localhost:8086/actuator/health
```

Tracking API:

```text
http://localhost:8086/api/v1/tracking
```

Route History API:

```text
http://localhost:8086/api/v1/route-history
```

WebSocket:

```text
/ws/tracking
```

---

## 📄 License

This project is part of the Smart Waste Management Platform.