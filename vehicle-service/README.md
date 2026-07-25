# 🚛 Vehicle Service

<div align="center">

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-blue)
![Kafka](https://img.shields.io/badge/Apache-Kafka-black)
![Flyway](https://img.shields.io/badge/Flyway-Database%20Migration-red)
![Swagger](https://img.shields.io/badge/OpenAPI-Swagger-green)

**Vehicle Management Microservice for Smart Waste Management Platform**

</div>

---

# Table of Contents

- Overview
- Features
- Technology Stack
- Architecture
- Responsibilities
- Project Structure
- Database Design
- REST APIs
- Kafka Integration
- Validation
- Exception Handling
- Configuration
- Running the Service
- Swagger Documentation
- Health Check
- Future Enhancements

---

# Overview

Vehicle Service is responsible for managing all waste collection vehicles in the Smart Waste Management Platform.

This microservice provides APIs to create, update, retrieve, and delete vehicle information. It also publishes Kafka events whenever a vehicle is created, updated, deleted, or its status changes so that other services remain synchronized.

The service follows an event-driven microservices architecture and communicates asynchronously with other services through Apache Kafka.

---

# Features

- Create Vehicle
- Update Vehicle
- Delete Vehicle
- Get Vehicle by ID
- Get All Vehicles
- Vehicle Status Management
- Kafka Event Publishing
- PostgreSQL Persistence
- Flyway Database Migration
- Swagger API Documentation
- Health Monitoring using Spring Boot Actuator

---

# Technology Stack

| Technology | Version |
|------------|----------|
| Java | 21 |
| Spring Boot | 4.x |
| Spring Data JPA | Latest |
| PostgreSQL | 17 |
| Flyway | Latest |
| Apache Kafka | Latest |
| Maven | 3.9+ |
| Swagger / OpenAPI | Latest |
| Lombok | Latest |

---

# Responsibilities

The Vehicle Service is responsible for:

- Managing vehicle information
- Tracking vehicle status
- Maintaining driver association
- Publishing vehicle events
- Providing REST APIs
- Persisting vehicle data

It is **not responsible** for:

- Driver Management
- Route Planning
- Notification Delivery
- Authentication
- Assignment Logic

---

# Architecture

```
                Client
                   │
                   ▼
            API Gateway
                   │
                   ▼
          Vehicle Service
           │           │
           │           │
           ▼           ▼
     PostgreSQL      Kafka
                        │
                        ▼
     Notification Service
     Driver Assignment Service
```

---

# Project Structure

```
vehicle-service
│
├── config
├── controller
├── dto
├── entity
├── exception
├── kafka
│   ├── producer
│   └── mapper
├── mapper
├── repository
├── service
│   └── impl
├── validation
└── VehicleServiceApplication.java
```

---

# Database Design

## Table : vehicle

| Column | Type |
|---------|------|
| id | UUID |
| vehicle_number | VARCHAR |
| vehicle_type | VARCHAR |
| vehicle_status | VARCHAR |
| driver_id | UUID |
| created_at | TIMESTAMP |
| updated_at | TIMESTAMP |

---

# Vehicle Status

Supported statuses

- AVAILABLE
- ACTIVE
- INACTIVE
- MAINTENANCE
- ON_ROUTE

---

# REST APIs

## Create Vehicle

POST

```
/api/v1/vehicles
```

---

## Get Vehicle

GET

```
/api/v1/vehicles/{id}
```

---

## Get All Vehicles

GET

```
/api/v1/vehicles
```

---

## Update Vehicle

PUT

```
/api/v1/vehicles/{id}
```

---

## Delete Vehicle

DELETE

```
/api/v1/vehicles/{id}
```

---

# Kafka Integration

Vehicle Service acts as a **Kafka Producer**.

Published Topic

```
vehicle-events
```

Published Events

- VEHICLE_CREATED
- VEHICLE_UPDATED
- VEHICLE_DELETED
- VEHICLE_STATUS_CHANGED

Consumers include

- Notification Service
- Driver Assignment Service

---

# Event Flow

```
Vehicle Created
        │
        ▼
Vehicle Service
        │
        ▼
Kafka
(vehicle-events)
        │
 ┌──────┴────────┐
 ▼               ▼
Notification   Driver Assignment
Service        Service
```

---

# Validation

Vehicle Number

- Required
- Unique

Vehicle Type

- Required

Vehicle Status

- Required

Driver ID

- Optional

---

# Exception Handling

Global Exception Handler

Common Exceptions

- Vehicle Not Found
- Duplicate Vehicle Number
- Validation Failed
- Database Exception

---

# Configuration

application.yml

```
spring:
  datasource:
    url:
    username:
    password:

  kafka:
    bootstrap-servers:

  flyway:
    enabled: true
```

---

# Running the Service

Clone the repository

```bash
git clone <repository-url>
```

Build

```bash
mvn clean install
```

Run

```bash
mvn spring-boot:run
```

---

# Swagger Documentation

```
http://localhost:8082/swagger-ui/index.html
```

---

# Health Check

```
GET

/actuator/health
```

Expected Response

```json
{
  "status": "UP"
}
```

---

# Dependencies

- PostgreSQL
- Apache Kafka
- Common Kafka Module
- Flyway

---

# Future Enhancements

- GPS Tracking Integration
- Vehicle Maintenance Scheduling
- Fuel Consumption Tracking
- Vehicle Capacity Management
- Redis Caching
- Audit Logging
- Prometheus Metrics
- Grafana Dashboard
- Kubernetes Deployment

---

# Author

Smart Waste Management Platform

Computer Engineering Project

Event-Driven Microservices Architecture