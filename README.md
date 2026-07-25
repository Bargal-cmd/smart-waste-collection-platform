# ♻️ Smart Waste Management Platform

<div align="center">

# Event-Driven Smart Waste Management Platform

A scalable microservices-based waste management system built using **Spring Boot**, **Apache Kafka**, **PostgreSQL**, and **Java 21**.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![Apache Kafka](https://img.shields.io/badge/Apache-Kafka-black)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-blue)
![Docker](https://img.shields.io/badge/Docker-Planned-blue)
![Kubernetes](https://img.shields.io/badge/Kubernetes-Planned-326CE5)

</div>

---

# 📖 Overview

Smart Waste Management Platform is a distributed microservices application designed to manage municipal waste collection efficiently.

The platform uses **Apache Kafka** for asynchronous communication between services and follows the **Database per Service** pattern to achieve loose coupling and scalability.

---

# ✨ Features

- Microservices Architecture
- Event-Driven Communication
- Apache Kafka Integration
- PostgreSQL Database
- Flyway Database Migration
- REST APIs
- Swagger/OpenAPI Documentation
- Health Monitoring with Spring Boot Actuator
- Database Per Service
- Modular Architecture
- Shared Kafka Library
- Ready for Docker & Kubernetes

---

# 🏗️ System Architecture

```
                        Client
                           │
                           ▼
                     API Gateway
                           │
     ┌─────────────────────┼─────────────────────┐
     ▼                     ▼                     ▼
Driver Service      Vehicle Service     Route Service (Planned)
     │                     │                     │
     │                     │                     │
     ├──────────────┐       │                     │
     ▼              ▼       ▼                     ▼
driver-events   vehicle-events        route-events
            └────────────┬──────────────┘
                         ▼
                  Apache Kafka
                         │
         ┌───────────────┴────────────────┐
         ▼                                ▼
Driver Assignment Service       Notification Service
```

---

# 📦 Project Structure

```
smart-waste-platform
│
├── common-kafka
│
├── driver-service
│
├── vehicle-service
│
├── driver-assignment-service
│
├── notification-service
│
├── api-gateway                 (Planned)
│
├── identity-service            (Planned)
│
├── route-service               (Planned)
│
├── docs
│
└── README.md
```

---

# 🧩 Microservices

| Service | Description | Status |
|----------|-------------|--------|
| Driver Service | Driver Management | ✅ Completed |
| Vehicle Service | Vehicle Management | ✅ Completed |
| Driver Assignment Service | Driver-Vehicle Assignment | ✅ Completed |
| Notification Service | Notification Management | ✅ Completed |
| Common Kafka | Shared Kafka Library | ✅ Completed |
| API Gateway | API Routing | 🚧 Planned |
| Identity Service | Authentication & Authorization | 🚧 Planned |
| Route Service | Route Management | 🚧 Planned |

---

# 📡 Kafka Topics

| Topic | Producer | Consumer |
|--------|----------|----------|
| driver-events | Driver Service | Notification, Driver Assignment |
| vehicle-events | Vehicle Service | Notification, Driver Assignment |
| assignment-events | Driver Assignment | Notification |
| vehicle-location | Route Service (Planned) | Notification |
| route-events | Route Service (Planned) | Notification |
| notification-events | Notification Service (Future) | Future Services |

---

# 🔄 Event Flow

```
Driver Created
      │
      ▼
Driver Service
      │
      ▼
driver-events
      │
      ▼
Driver Assignment Service
      │
      ▼
assignment-events
      │
      ▼
Notification Service
```

Vehicle events follow the same architecture.

---

# 💾 Database Architecture

Each microservice owns its own database.

```
Driver Service
      │
driver_db

Vehicle Service
      │
vehicle_db

Driver Assignment Service
      │
assignment_db

Notification Service
      │
notification_db
```

This architecture ensures:

- Loose Coupling
- Independent Deployment
- Independent Scaling
- Fault Isolation

---

# 🛠️ Technology Stack

| Technology | Version |
|------------|----------|
| Java | 21 |
| Spring Boot | 4.x |
| Spring Data JPA | Latest |
| PostgreSQL | 17 |
| Apache Kafka | Latest |
| Flyway | Latest |
| Maven | 3.9+ |
| Swagger/OpenAPI | Latest |
| Lombok | Latest |

---

# 🚀 Getting Started

## Clone Repository

```bash
git clone https://github.com/<your-username>/smart-waste-platform.git
```

---

## Build Project

```bash
mvn clean install
```

---

## Start Kafka

Start Kafka and Zookeeper before running the services.

---

## Run Services

Start the services in the following order:

1. Driver Service
2. Vehicle Service
3. Driver Assignment Service
4. Notification Service

---

# 📚 Service Documentation

| Service | Documentation |
|----------|---------------|
| Driver Service | `driver-service/README.md` |
| Vehicle Service | `vehicle-service/README.md` |
| Driver Assignment Service | `driver-assignment-service/README.md` |
| Notification Service | `notification-service/README.md` |
| Common Kafka | `common-kafka/README.md` |

---

# ✅ Completed Modules

- Driver Management
- Vehicle Management
- Driver Assignment
- Notification Management
- Shared Kafka Module
- Kafka Producers
- Kafka Consumers
- PostgreSQL Integration
- Flyway Migration
- Swagger Documentation
- Global Exception Handling

---

# 🚧 Planned Modules

- API Gateway
- Identity Service
- Route Service
- GPS Tracking
- Redis Cache
- Email Notifications
- SMS Notifications
- Push Notifications
- Docker Deployment
- Kubernetes Deployment
- Prometheus Monitoring
- Grafana Dashboards

---

# 📈 Development Roadmap

| Phase | Status |
|--------|--------|
| Common Kafka Module | ✅ Completed |
| Driver Service | ✅ Completed |
| Vehicle Service | ✅ Completed |
| Driver Assignment Service | ✅ Completed |
| Notification Service | ✅ Completed |
| Route Service | 🚧 Planned |
| API Gateway | 🚧 Planned |
| Identity Service | 🚧 Planned |
| Docker | 🚧 Planned |
| Kubernetes | 🚧 Planned |

---

# 🤝 Contributing

1. Fork the repository.
2. Create a feature branch.
3. Commit your changes.
4. Push to your branch.
5. Open a Pull Request.

---

# 📄 License

This project is developed for educational and research purposes.

---

# 👨‍💻 Author

**Rahul Bargal**

**Smart Waste Management Platform**

**Computer Engineering Project**

**Built with Spring Boot, Apache Kafka, PostgreSQL, and Java 21**