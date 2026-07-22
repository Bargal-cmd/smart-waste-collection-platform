# 🚛 Vehicle Service

Vehicle Service is a Spring Boot microservice of the **Smart Waste Management Platform**. It is responsible for managing waste collection vehicles, storing live GPS locations, and publishing real-time location updates to Apache Kafka.

---

# Features

## Vehicle Management

- Create Vehicle
- Update Vehicle
- Get Vehicle by ID
- Get All Vehicles
- Delete Vehicle

---

## Vehicle Location Tracking

- Save Vehicle Location
- Get Current Vehicle Location
- Get Vehicle Location History

---

## Event Streaming

Whenever a new vehicle location is saved, the service publishes a Kafka event to:

```
vehicle-location-updated
```

This event can be consumed by:

- Tracking Service
- Notification Service
- Analytics Service

---

# Tech Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate ORM
- PostgreSQL
- Flyway
- Spring Validation
- Lombok
- Spring Kafka
- Spring Security
- Spring Boot Actuator
- Swagger / OpenAPI
- Docker
- Apache Kafka

---

# Project Structure

```
vehicle-service
│
├── config
├── constant
├── controller
├── dto
│   ├── request
│   └── response
├── entity
├── event
├── exception
├── kafka
├── mapper
├── repository
├── service
│   └── impl
└── validation
```

---

# Database

PostgreSQL

Tables

- vehicle
- vehicle_locations

Database migration is managed using Flyway.

---

# REST APIs

## Vehicle APIs

| Method | Endpoint |
|----------|---------------------------|
| POST | /api/v1/vehicles |
| GET | /api/v1/vehicles |
| GET | /api/v1/vehicles/{id} |
| PUT | /api/v1/vehicles/{id} |
| DELETE | /api/v1/vehicles/{id} |

---

## Vehicle Location APIs

| Method | Endpoint |
|----------|-----------------------------------------------|
| POST | /api/v1/vehicle-locations |
| GET | /api/v1/vehicle-locations/{vehicleId} |
| GET | /api/v1/vehicle-locations/{vehicleId}/history |

---

# Kafka

## Producer Topic

```
vehicle-location-updated
```

Published Event

```json
{
  "vehicleId": "53ad4299-9a12-493d-a860-7828912950f2",
  "latitude": 18.5204,
  "longitude": 73.8567,
  "speed": 35.5,
  "heading": 90.0,
  "recordedAt": "2026-07-22T16:33:59"
}
```

---

# Running the Service

## Clone Repository

```bash
git clone <repository-url>
```

---

## Start PostgreSQL

Make sure PostgreSQL is running.

---

## Start Kafka

```bash
docker compose up -d
```

Verify topics

```bash
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --list
```

---

## Run Application

```bash
mvn spring-boot:run
```

or

```bash
./mvnw spring-boot:run
```

---

# Swagger

```
http://localhost:8081/swagger-ui/index.html
```

---

# Health Check

```
http://localhost:8081/actuator/health
```

---

# Testing

Vehicle APIs tested using:

- Swagger UI
- Postman

Kafka tested using:

```bash
docker exec -it kafka /opt/kafka/bin/kafka-console-consumer.sh \
--bootstrap-server localhost:9092 \
--topic vehicle-location-updated \
--from-beginning
```

Successfully verified:

- Vehicle CRUD
- Vehicle Location CRUD
- Kafka Event Publishing
- Kafka Consumer

---

# Future Enhancements

- Driver Assignment
- Route Management
- Real-time Tracking Dashboard
- Geofencing
- Redis Caching
- PostGIS Integration
- Dead Letter Queue (DLQ)
- Kafka Retry Mechanism
- Kubernetes Deployment
- Prometheus & Grafana Monitoring

---

# Author

Rahul Bargal

Smart Waste Management Platform