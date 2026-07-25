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

# Table of Contents

- Overview
- Features
- Technology Stack
- Responsibilities
- Architecture
- Project Structure
- Database Design
- Driver Status
- REST APIs
- Kafka Integration
- Event Flow
- Validation
- Exception Handling
- Configuration
- Running the Service
- Swagger Documentation
- Health Check
- Future Enhancements

---

# Overview

Driver Service is responsible for managing all driver-related operations within the Smart Waste Management Platform.

It provides REST APIs for creating, updating, retrieving, and deleting driver records while publishing Kafka events to notify other microservices about driver changes.

The service follows an event-driven microservices architecture.

---

# Features

- Create Driver
- Update Driver
- Delete Driver
- Get Driver by ID
- Get All Drivers
- Driver Status Management
- License Management
- Kafka Event Publishing
- PostgreSQL Persistence
- Flyway Database Migration
- Swagger API Documentation

---

# Technology Stack

| Technology | Version |
|------------|----------|
| Java | 21 |
| Spring Boot | 4.x |
| PostgreSQL | 17 |
| Apache Kafka | Latest |
| Spring Data JPA | Latest |
| Flyway | Latest |
| Maven | 3.9+ |
| Swagger/OpenAPI | Latest |
| Lombok | Latest |

---

# Responsibilities

Driver Service is responsible for:

- Managing driver information
- Maintaining license information
- Updating driver status
- Publishing Kafka events
- Providing REST APIs

The service is **not responsible** for:

- Vehicle Management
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
           Driver Service
            │          │
            ▼          ▼
      PostgreSQL     Kafka
                         │
          ┌──────────────┴──────────────┐
          ▼                             ▼
Notification Service      Driver Assignment Service
```

---

# Project Structure

```
driver-service
│
├── config
├── controller
├── dto
├── entity
├── exception
├── kafka
│   └── producer
├── mapper
├── repository
├── service
│   └── impl
├── validation
└── DriverServiceApplication.java
```

---

# Database Design

## Table : drivers

| Column | Type |
|---------|------|
| id | UUID |
| first_name | VARCHAR |
| last_name | VARCHAR |
| phone_number | VARCHAR |
| license_number | VARCHAR |
| license_type | VARCHAR |
| license_expiry_date | DATE |
| status | VARCHAR |
| created_at | TIMESTAMP |
| updated_at | TIMESTAMP |

---

# Driver Status

Supported Driver Status:

- ACTIVE
- INACTIVE
- SUSPENDED

---

# REST APIs

## Create Driver

```
POST /api/v1/drivers
```

---

## Get Driver

```
GET /api/v1/drivers/{id}
```

---

## Get All Drivers

```
GET /api/v1/drivers
```

---

## Update Driver

```
PUT /api/v1/drivers/{id}
```

---

## Delete Driver

```
DELETE /api/v1/drivers/{id}
```

---

# Kafka Integration

Driver Service acts as a **Kafka Producer**.

## Published Topic

```
driver-events
```

---

## Published Events

- DRIVER_CREATED
- DRIVER_UPDATED
- DRIVER_DELETED
- LICENSE_UPDATED

---

## Event Consumers

- Notification Service
- Driver Assignment Service

---

# Event Flow

```
Driver Created
       │
       ▼
 Driver Service
       │
       ▼
driver-events
       │
 ┌─────┴──────────┐
 ▼                ▼
Notification   Driver Assignment
Service        Service
```

---

# Validation

- First Name is required
- Last Name is required
- Phone Number is required
- License Number must be unique
- License Type is required
- License Expiry Date is required

---

# Exception Handling

Global exception handling is implemented.

Common Exceptions

- Driver Not Found
- Duplicate License Number
- Validation Failed
- Database Exception

---

# Configuration

application.yml

```yaml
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
http://localhost:8081/swagger-ui/index.html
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

# Author

Smart Waste Management Platform

Computer Engineering Project

Event-Driven Microservices Architecture