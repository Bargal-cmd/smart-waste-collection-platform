API Gateway

The API Gateway is the single entry point for the Smart Waste Management Platform.

It receives client requests and routes them to the appropriate backend microservice. It also provides centralized JWT authentication, request correlation, circuit-breaker protection, Swagger/OpenAPI aggregation, and monitoring.

1. Service Information

| Property | Value |

|---|---|
| Service Name | API Gateway |

| Application Name | api-gateway |

| Port | 8080 |

| Java Version | 21 |

| Spring Cloud Version | 2025.1.2 |

| Gateway | Spring Cloud Gateway Server WebMVC |

| Authentication | OAuth2 Resource Server / JWT |

| Identity Provider | WSO2 Identity Server |

| Resilience | Resilience4j |

| API Documentation | SpringDoc OpenAPI |

2. Responsibilities

The API Gateway is responsible for:

- Single entry point for client applications

- Routing requests to backend microservices

- JWT authentication

- OAuth2 Resource Server integration

- Request ID / correlation ID propagation

- Circuit-breaker protection

- Downstream service failure isolation

- Swagger/OpenAPI aggregation

- Health monitoring

- Circuit-breaker monitoring

3. Architecture


                         Client

                           |

                           v

                   +---------------+

                   |  API Gateway  |

                   |     :8080     |

                   +-------+-------+

                           |

        +------------------+------------------+---------+------------------+

        |         |          |        |       |         |                  |

        v         v          v        v       v         v                  v

     Driver    Vehicle   Assignment Notification    Route service   Tracking Service

      :8082     :8081       :8083       :8084          :8085            :8086


The API Gateway does not own business data. It forwards requests to the appropriate microservice.

---

\## 4. Backend Services

Service	Port	Gateway Path

Driver Service	8082	/api/v1/drivers/**

Vehicle Service	8081	/api/v1/vehicles/**

Vehicle Location	8081	/api/v1/vehicle-locations/**

Driver Assignment	8083	/api/v1/assignments/**

Notification Service	8084	/api/v1/notifications/**

Route Service	8085	/api/v1/routes/**

Geofence	8085	/api/v1/geofences/**

Corporation	8085	/api/v1/corporations/**

Area	8085	/api/v1/areas/**

Tracking Service	8086	/api/v1/tracking/**

Route History	8086	/api/v1/route-history/**

5\. Gateway Routes

Driver Service

/api/v1/drivers/**

        ↓

http://localhost:8082

Circuit breaker:

driverServiceCircuitBreaker

Vehicle Service

/api/v1/vehicles/**

/api/v1/vehicle-locations/**

        ↓

http://localhost:8081

Circuit breaker:

vehicleServiceCircuitBreaker

Driver Assignment Service

/api/v1/assignments/**

        ↓

http://localhost:8083

Circuit breaker:

assignmentServiceCircuitBreaker

Notification Service

/api/v1/notifications/**

        ↓

http://localhost:8084

Circuit breaker:

notificationServiceCircuitBreaker

Route Service

/api/v1/routes/**

/api/v1/geofences/**

/api/v1/corporations/**

/api/v1/areas/**

        ↓

http://localhost:8085

Circuit breaker:

routeServiceCircuitBreaker

Tracking Service

/api/v1/tracking/**

/api/v1/route-history/**

        ↓

http://localhost:8086

Circuit breaker:

trackingServiceCircuitBreaker

6\. Authentication

The API Gateway is configured as an OAuth2 Resource Server.

Incoming requests contain a JWT access token:

Authorization: Bearer \<ACCESS_TOKEN>

Authentication flow:

Client

  |

  | JWT Access Token

  v

API Gateway

  |

  | Validate JWT

  v

WSO2 Identity Server

WSO2 configuration:

spring:

  security:

    oauth2:

      resourceserver:

        jwt:

          issuer-uri: https://localhost:9443/oauth2/token

          jwk-set-uri: https://localhost:9443/oauth2/jwks

7\. OAuth2 Scopes

The platform uses OAuth2 scopes for authorization.

Examples:

route.read

route.write

vehicle.read

vehicle.write

tracking.read

tracking.write

Spring Security represents scopes as authorities:

SCOPE_route.read

SCOPE_route.write

SCOPE_vehicle.read

SCOPE_vehicle.write

SCOPE_tracking.read

SCOPE_tracking.write

8\. Request ID / Correlation ID

Business routes use the RequestId filter.

This allows requests to be traced across the microservices and Kafka-based event flows.

Example:

Client

  |

  | Request

  v

API Gateway

  |

  | Request ID

  v

Vehicle Service

  |

  | Kafka Event

  v

Tracking Service

  |

  | Kafka Event

  v

Notification Service

Example correlation ID:

402d433d-042d-4fb9-b97e-516596839adf

The correlation ID can be used to trace a request across service logs and asynchronous Kafka events.

9\. Circuit Breaker

The API Gateway uses Resilience4j Circuit Breaker to protect the platform from failures in downstream services.

Configured circuit breakers:

driverServiceCircuitBreaker

vehicleServiceCircuitBreaker

assignmentServiceCircuitBreaker

notificationServiceCircuitBreaker

routeServiceCircuitBreaker

trackingServiceCircuitBreaker

Architecture:

                 API Gateway

                      |

             +--------+--------+

             | Circuit Breaker |

             +--------+--------+

                      |

                Backend Service

Circuit Breaker Configuration

Each service uses the following configuration:

Property	Value

Sliding Window Type	COUNT_BASED

Sliding Window Size	10

Minimum Number of Calls	10

Failure Rate Threshold	50%

Wait Duration in Open State	10s

Permitted Half-Open Calls	3

Automatic Transition	Enabled

10\. Time Limiter

Each configured circuit breaker has a timeout of:

5 seconds

If the downstream service does not respond within the configured timeout, the resilience layer can treat the request as a failure.

11\. Swagger / OpenAPI

The API Gateway aggregates OpenAPI documentation from the backend services.

Swagger UI:

http://localhost:8080/swagger-ui.html

Available services:

Driver Service

Vehicle Service

Assignment Service

Notification Service

Route Service

Tracking Service

OpenAPI Routes

/driver/v3/api-docs

/vehicle/v3/api-docs

/assignment/v3/api-docs

/notification/v3/api-docs

/route/v3/api-docs

/tracking/v3/api-docs

These are rewritten by the Gateway to the corresponding backend:

Driver Service

http://localhost:8082/v3/api-docs

Vehicle Service

http://localhost:8081/v3/api-docs

Assignment Service

http://localhost:8083/v3/api-docs

Notification Service

http://localhost:8084/v3/api-docs

Route Service

http://localhost:8085/v3/api-docs

Tracking Service

http://localhost:8086/v3/api-docs

12\. Actuator

The Gateway exposes the following monitoring endpoints:

/actuator/health

/actuator/info

/actuator/circuitbreakers

/actuator/circuitbreakerevents

Base URL:

http://localhost:8080/actuator

Health:

http://localhost:8080/actuator/health

Health details are enabled.

13\. Logging

The following components have detailed logging configured:

org.springframework.security       → TRACE

org.springframework.security.oauth2 → TRACE

org.springframework.cloud.gateway  → DEBUG

io.github.resilience4j              → DEBUG

These logging levels are useful during development and debugging.

For production deployment, logging levels should be reviewed.

14\. Example Request

Clients should normally communicate with backend services through the Gateway.

Direct service request

http://localhost:8081/api/v1/vehicles

Gateway request

http://localhost:8080/api/v1/vehicles

The Gateway forwards:

Client

  |

  | GET /api/v1/vehicles

  v

API Gateway :8080

  |

  | Route

  v

Vehicle Service :8081

15\. Vehicle Location Flow

Vehicle location requests enter through the API Gateway:

POST /api/v1/vehicle-locations

Flow:

Client

   |

   v

API Gateway :8080

   |

   v

Vehicle Service :8081

   |

   | Kafka: vehicle-location

   v

Tracking Service :8086

   |

   +--------------------+

   |                    |

   v                    v

Route History      Route Deviation

                        |

                        v

                  Geofence Detection

                        |

                        v

                     Kafka

                        |

                        v

                Notification Service

16\. Geofence Flow

The Gateway exposes the Route Service geofence APIs:

/api/v1/geofences/**

Route/geofence assignment:

POST /api/v1/routes/{routeId}/geofences/{geofenceId}

Flow:

Admin Client

     |

     v

API Gateway

     |

     v

Route Service

     |

     | Kafka

     v

Tracking Service

     |

     v

Geofence Detection

17\. Route History

The Gateway forwards route-history requests to Tracking Service:

/api/v1/route-history/**

Example:

GET /api/v1/route-history/vehicle/{vehicleId}

Flow:

Client

  |

  v

API Gateway :8080

  |

  v

Tracking Service :8086

  |

  v

Vehicle Route History

18\. Technology Stack

Java 21

Spring Boot

Spring Cloud Gateway Server WebMVC

Spring Security

OAuth2 Resource Server

OAuth2 Client

Resilience4j

SpringDoc OpenAPI

Lombok

Maven

19\. Maven Dependencies

The API Gateway uses:

spring-cloud-starter-gateway-server-webmvc

spring-cloud-starter-circuitbreaker-reactor-resilience4j

spring-boot-starter-security

spring-boot-starter-oauth2-resource-server

spring-boot-starter-oauth2-client

springdoc-openapi-starter-webmvc-ui

lombok

spring-boot-starter-test

Spring Cloud dependency management uses:

Spring Cloud 2025.1.2

20\. Running the Service

From the service directory:

cd api-gateway

Run:

mvn spring-boot:run

Or build the service:

mvn clean package

Run the generated application:

java -jar target/api-gateway-0.0.1-SNAPSHOT.jar

The Gateway runs on:

http://localhost:8080

21\. Required Services

For complete platform functionality, the corresponding backend services should be running:

API Gateway              : 8080

Vehicle Service          : 8081

Driver Service           : 8082

Driver Assignment        : 8083

Notification Service     : 8084

Route Service            : 8085

Tracking Service         : 8086

WSO2 Identity Server:

https://localhost:9443

22\. Health Check

After starting the Gateway:

curl http://localhost:8080/actuator/health

Expected response:

{

  "status": "UP"

}

23\. Swagger UI

Open:

http://localhost:8080/swagger-ui.html

The Swagger UI provides access to the API documentation of:

Driver Service

Vehicle Service

Assignment Service

Notification Service

Route Service

Tracking Service

24\. Project Structure

api-gateway/

│

├── src/

│   ├── main/

│   │   ├── java/

│   │   │   └── com/

│   │   │       └── smartwaste/

│   │   │           └── gateway/

│   │   │

│   │   └── resources/

│   │       └── application.yml

│   │

│   └── test/

│

├── pom.xml

└── README.md

25\. Service Status

---

\## Current Gateway capabilities:

 Microservice routing

 Driver Service routing

 Vehicle Service routing

 Vehicle Location routing

 Driver Assignment routing

 Notification routing

 Route routing

 Geofence routing

 Corporation routing

 Area routing

 Tracking routing

 Route History routing

 JWT authentication

 OAuth2 Resource Server

 WSO2 integration

 OAuth2 scope support

 Request ID propagation

 Resilience4j Circuit Breakers

 Time Limiter

 Swagger/OpenAPI aggregation

 Actuator health monitoring

 Circuit-breaker monitoring

26\. Future Improvements

---

Potential production improvements:

Externalize backend service URLs

Docker/Kubernetes service discovery

Centralized configuration

Rate limiting

Distributed tracing

Metrics collection

Production CORS configuration

HTTPS/TLS termination

Centralized error handling

Gateway request/response auditing

27\. Related Services

api-gateway

vehicle-service

driver-service

driver-assignment-service

notification-service

route-service

tracking-service

identity-service

common-kafka

Smart Waste Management Platform

The API Gateway provides the unified API entry point for the Smart Waste Management Platform and connects client applications with the platform's backend microservices.
