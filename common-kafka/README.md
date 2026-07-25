# 📦 Common Kafka Module

<div align="center">

![Java](https://img.shields.io/badge/Java-21-orange)
![Apache Kafka](https://img.shields.io/badge/Apache-Kafka-black)
![Spring Boot](https://img.shields.io/badge/Spring%20Kafka-Latest-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Multi--Module-red)

**Shared Kafka Library for Smart Waste Management Platform**

</div>

---

# Table of Contents

- Overview
- Purpose
- Features
- Module Structure
- Shared Components
- Kafka Topics
- Event Types
- Event Models
- Serialization
- Dependencies
- Integration
- Usage
- Future Enhancements

---

# Overview

The **common-kafka** module is a shared library that provides standardized Kafka configuration, topics, events, serializers, and utility classes for all microservices in the Smart Waste Management Platform.

Instead of implementing Kafka configuration separately in every service, all services depend on this module.

This ensures consistency, reduces code duplication, and simplifies maintenance.

---

# Purpose

The Common Kafka module provides:

- Shared Kafka Topics
- Shared Event Models
- Common Event Types
- Kafka Configuration
- Producer Configuration
- Consumer Configuration
- JSON Serialization
- JSON Deserialization

---

# Features

- Centralized Kafka Configuration
- Shared Event Classes
- Shared Topic Constants
- Shared Event Types
- Standardized JSON Messaging
- Reusable Across All Services
- Easy Integration
- Reduced Code Duplication

---

# Module Structure

```
common-kafka
│
├── config
│     ├── KafkaProducerConfig
│     ├── KafkaConsumerConfig
│     └── KafkaConfig
│
├── constants
│     └── KafkaTopics
│
├── enums
│     └── EventType
│
├── event
│     ├── DriverEvent
│     ├── VehicleEvent
│     ├── AssignmentEvent
│     └── VehicleLocationEvent
│
└── pom.xml
```

---

# Shared Components

## Kafka Configuration

Provides

- Producer Factory
- Consumer Factory
- Kafka Template
- Object Mapper
- JSON Serializer
- JSON Deserializer

---

## Kafka Topics

All topic names are centrally managed.

| Topic | Description |
|--------|-------------|
| driver-events | Driver Events |
| vehicle-events | Vehicle Events |
| assignment-events | Driver Assignment Events |
| vehicle-location | Vehicle GPS Updates |
| route-events | Route Events |
| notification-events | Notification Events |

---

# Event Types

Supported Event Types

## Driver Events

- DRIVER_CREATED
- DRIVER_UPDATED
- DRIVER_DELETED
- LICENSE_UPDATED

---

## Vehicle Events

- VEHICLE_CREATED
- VEHICLE_UPDATED
- VEHICLE_STATUS_CHANGED
- VEHICLE_DELETED

---

## Assignment Events

- ASSIGNED
- UNASSIGNED

---

## Route Events

- ROUTE_CREATED
- ROUTE_UPDATED
- ROUTE_DELETED

---

## Location Events

- LOCATION_UPDATED

---

## Notification Events

- NOTIFICATION_CREATED
- NOTIFICATION_SENT
- NOTIFICATION_FAILED

---

# Event Models

## DriverEvent

Contains

- Driver ID
- First Name
- Last Name
- Phone Number
- License Number
- License Type
- Driver Status
- License Expiry Date
- Event Type
- Event Time

---

## VehicleEvent

Contains

- Vehicle ID
- Vehicle Number
- Vehicle Type
- Vehicle Status
- Driver ID
- Event Type
- Event Time

---

## AssignmentEvent

Contains

- Assignment ID
- Driver ID
- Vehicle ID
- Event Type
- Event Time

---

## VehicleLocationEvent

Contains

- Vehicle ID
- Driver ID
- Latitude
- Longitude
- Speed
- Heading
- Location Time

---

# Serialization

All events are exchanged as JSON messages.

Example

```json
{
  "vehicleId": "53ad4299-9a12-493d-a860-7828912950f2",
  "vehicleNumber": "MH12AB1234",
  "vehicleType": "Garbage Truck",
  "vehicleStatus": "ACTIVE",
  "eventType": "VEHICLE_CREATED",
  "eventTime": "2026-07-25T16:00:00"
}
```

---

# Integration

Every microservice includes this dependency.

```xml
<dependency>
    <groupId>com.smartwaste</groupId>
    <artifactId>common-kafka</artifactId>
    <version>1.0.0</version>
</dependency>
```

---

# Current Usage

| Service | Producer | Consumer |
|----------|----------|----------|
| Driver Service | ✅ | ❌ |
| Vehicle Service | ✅ | ❌ |
| Driver Assignment Service | ✅ | ✅ |
| Notification Service | ❌ | ✅ |
| Route Service | ✅ (Planned) | ✅ (Planned) |

---

# Event Flow

```
                  Driver Service
                        │
                 driver-events
                        │
                        ▼

Vehicle Service ──► Kafka ◄── Driver Assignment Service
      │                  │             │
      │                  │             │
vehicle-events     assignment-events   │
      │                  │             │
      └──────────────┬───┘             │
                     ▼
          Notification Service
                     ▲
                     │
           vehicle-location
                     │
             Route Service
```

---

# Benefits

- Single source of truth
- Standardized event models
- Easy maintenance
- Reusable across services
- Consistent topic names
- Strong type safety
- Loose coupling between services
- Simplified onboarding for new microservices

---

# Future Enhancements

- Dead Letter Queue (DLQ)
- Retry Topics
- Schema Versioning
- Avro Serialization
- Protobuf Support
- Event Validation
- Event Metadata
- Distributed Tracing
- Event Auditing
- Kafka Streams Integration

---

# Author

Smart Waste Management Platform

Computer Engineering Project

Shared Kafka Library for Event-Driven Microservices