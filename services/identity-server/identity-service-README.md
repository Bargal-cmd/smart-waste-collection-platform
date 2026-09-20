# 🔐 Identity Service

<div align="center">

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-blue)
![WSO2](https://img.shields.io/badge/WSO2-Identity%20Server-red)
![SCIM](https://img.shields.io/badge/SCIM-2.0-blue)
![Swagger](https://img.shields.io/badge/OpenAPI-Swagger-green)
![Resilience4j](https://img.shields.io/badge/Resilience4j-Circuit%20Breaker-orange)

**Identity, User, Role and Group Management Microservice for Smart Waste Management Platform**

</div>

---

# 📑 Table of Contents

- [Overview](#-overview)
- [Responsibilities](#-responsibilities)
- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Identity Architecture](#-identity-architecture)
- [User Management](#-user-management)
- [Role Management](#-role-management)
- [Group Management](#-group-management)
- [Authorization Scopes](#-authorization-scopes)
- [WSO2 Integration](#-wso2-integration)
- [SCIM Integration](#-scim-integration)
- [Database](#-database)
- [REST APIs](#-rest-apis)
- [Security](#-security)
- [Resilience4j](#-resilience4j)
- [Monitoring](#-monitoring)
- [Swagger / OpenAPI](#-swagger--openapi)
- [Configuration](#-configuration)
- [Running the Service](#-running-the-service)
- [API Gateway Integration](#-api-gateway-integration)
- [Security Notes](#-security-notes)
- [Future Enhancements](#-future-enhancements)

---

# 📌 Overview

Identity Service is responsible for identity and access-management operations within the Smart Waste Management Platform.

It provides application-level APIs for:

- User management
- Role management
- Group management
- Role assignment
- Group membership management
- Password reset
- WSO2 Identity Server integration
- SCIM integration
- JWT-based authorization
- Audit-related components
- Resilience and monitoring

The service runs on:

```text
Port: 8087
Application Name: identity-service
```

---

# 🎯 Responsibilities

Identity Service is responsible for:

- Managing application users
- Creating users in the identity system
- Listing users
- Retrieving users by ID
- Updating users
- Deleting users
- Resetting user passwords
- Retrieving roles
- Assigning roles to users
- Removing roles from users
- Retrieving roles assigned to a user
- Creating and managing groups
- Adding users to groups
- Removing users from groups
- Integrating with WSO2 Identity Server
- Communicating with WSO2 through SCIM
- Enforcing scope-based authorization
- Providing audit-related functionality
- Providing resilience around WSO2 communication

The service does not replace WSO2 Identity Server. WSO2 remains the external identity provider and SCIM system configured for this project.

---

# ✨ Features

- ✅ User Management
- ✅ Role Management
- ✅ Group Management
- ✅ Role Assignment
- ✅ Group Membership Management
- ✅ Password Reset
- ✅ WSO2 Identity Server Integration
- ✅ SCIM 2.0 Integration
- ✅ OAuth 2.0 Resource Server
- ✅ JWT Validation
- ✅ Scope-Based Authorization
- ✅ PostgreSQL Persistence
- ✅ Flyway Database Migration
- ✅ Swagger / OpenAPI
- ✅ Spring Boot Actuator
- ✅ Prometheus Metrics
- ✅ Resilience4j Circuit Breaker
- ✅ Resilience4j Retry
- ✅ Audit Components
- ✅ Request Authorization using `@PreAuthorize`

---

# 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| Java | 21 |
| Spring Boot | 4.x |
| Spring Security | Security and authorization |
| OAuth 2.0 Resource Server | JWT validation |
| WSO2 Identity Server | Identity Provider |
| SCIM 2.0 | User / identity provisioning |
| PostgreSQL | Local application database |
| Spring Data JPA | Persistence |
| Flyway | Database migration |
| SpringDoc OpenAPI | API documentation |
| Resilience4j | Circuit breaker and retry |
| Spring Boot Actuator | Monitoring |
| Prometheus | Metrics endpoint |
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
                         │   Identity Service   │
                         │       :8087          │
                         └───────┬───────┬──────┘
                                 │       │
                    ┌────────────┘       └─────────────┐
                    │                                  │
                    ▼                                  ▼
             ┌──────────────┐                  ┌──────────────┐
             │  PostgreSQL  │                  │     WSO2     │
             │ identity_db  │                  │   Identity   │
             └──────────────┘                  │    Server    │
                                               │    :9443     │
                                               └──────┬───────┘
                                                      │
                                                      ▼
                                                   SCIM 2.0
```

---

# 🧩 Identity Architecture

```text
                         Client / Admin Dashboard
                                  │
                                  ▼
                           API Gateway :8080
                                  │
                                  ▼
                         Identity Service :8087
                                  │
              ┌───────────────────┼───────────────────┐
              │                   │                   │
              ▼                   ▼                   ▼
         User APIs           Role APIs           Group APIs
              │                   │                   │
              └───────────────────┼───────────────────┘
                                  ▼
                         Identity Service Layer
                                  │
                                  ▼
                          WSO2 Client Layer
                                  │
                                  ▼
                         WSO2 Identity Server
                                  │
                                  ▼
                              SCIM 2.0
```

The project structure separates WSO2 client components, authentication services, user services, group services, role services, security, audit components, DTOs, and exception handling.

---

# 📂 Project Structure

```text
identity-service/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── smartwaste/
│   │   │           └── identity/
│   │   │
│   │   │               ├── auth/
│   │   │               │   ├── dto/
│   │   │               │   ├── service/
│   │   │               │   └── service/impl/
│   │   │               │
│   │   │               ├── audit/
│   │   │               │   ├── annotation/
│   │   │               │   ├── aspect/
│   │   │               │   ├── entity/
│   │   │               │   ├── enums/
│   │   │               │   ├── repository/
│   │   │               │   ├── service/
│   │   │               │   ├── service/impl/
│   │   │               │   └── util/
│   │   │               │
│   │   │               ├── client/
│   │   │               │   └── impl/
│   │   │               │
│   │   │               ├── config/
│   │   │               ├── controller/
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── request/
│   │   │               │   ├── response/
│   │   │               │   └── scim/
│   │   │               │
│   │   │               ├── exception/
│   │   │               │
│   │   │               ├── group/
│   │   │               │   ├── client/
│   │   │               │   ├── client/impl/
│   │   │               │   ├── controller/
│   │   │               │   ├── dto/
│   │   │               │   ├── service/
│   │   │               │   └── service/impl/
│   │   │               │
│   │   │               ├── security/
│   │   │               │
│   │   │               ├── service/
│   │   │               │   └── service/impl/
│   │   │               │
│   │   │               └── user/
│   │   │                   └── dto/request/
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

# 👥 User Management

Base endpoint:

```text
/api/v1/users
```

User management is protected by dedicated internal user-management scopes.

## Create User

```http
POST /api/v1/users
```

Required scope:

```text
internal_user_mgt_create
```

Response:

```text
201 Created
```

The request uses:

```text
CreateUserRequest
```

and returns:

```text
CreateUserResponse
```

---

## Get Users

```http
GET /api/v1/users?page=0&size=10
```

Required scope:

```text
internal_user_mgt_list
```

Defaults:

```text
page = 0
size = 10
```

Response:

```text
PageResponse<UserResponse>
```

---

## Get User By ID

```http
GET /api/v1/users/{id}
```

Required scope:

```text
internal_user_mgt_view
```

Response:

```text
UserResponse
```

---

## Update User

```http
PATCH /api/v1/users/{id}
```

Required scope:

```text
internal_user_mgt_update
```

Request:

```text
UpdateUserRequest
```

Response:

```text
UserResponse
```

---

## Delete User

```http
DELETE /api/v1/users/{id}
```

Required scope:

```text
internal_user_mgt_delete
```

Response:

```text
204 No Content
```

---

## Reset User Password

```http
POST /api/v1/users/{id}/reset-password
```

Required scope:

```text
internal_user_mgt_update
```

Request:

```text
ResetPasswordRequest
```

Response:

```text
204 No Content
```

The User Controller implements all of these operations and applies the corresponding `@PreAuthorize` scopes. fileciteturn72file1L30-L43 fileciteturn72file1L59-L68 fileciteturn72file1L75-L83 fileciteturn72file1L89-L106 fileciteturn72file1L118-L126

---

# 👤 User API Summary

| Method | Endpoint | Required Scope | Purpose |
|---|---|---|---|
| `POST` | `/api/v1/users` | `internal_user_mgt_create` | Create user |
| `GET` | `/api/v1/users` | `internal_user_mgt_list` | List users |
| `GET` | `/api/v1/users/{id}` | `internal_user_mgt_view` | Get user |
| `PATCH` | `/api/v1/users/{id}` | `internal_user_mgt_update` | Update user |
| `DELETE` | `/api/v1/users/{id}` | `internal_user_mgt_delete` | Delete user |
| `POST` | `/api/v1/users/{id}/reset-password` | `internal_user_mgt_update` | Reset password |

---

# 🛡️ Role Management

Base endpoint:

```text
/api/v1/roles
```

The Role Controller uses scope-based authorization.

---

## Get All Roles

```http
GET /api/v1/roles
```

Required scope:

```text
internal_role_mgt_view
```

Response:

```text
List<RoleResponse>
```

---

## Get Role By ID

```http
GET /api/v1/roles/{id}
```

Required scope:

```text
internal_role_mgt_view
```

Response:

```text
RoleResponse
```

---

## Assign Role To User

```http
POST /api/v1/roles/{roleId}/users/{userId}
```

Required scope:

```text
internal_role_mgt_update
```

Response:

```text
204 No Content
```

---

## Remove Role From User

```http
DELETE /api/v1/roles/{roleId}/users/{userId}
```

Required scope:

```text
internal_role_mgt_update
```

Response:

```text
204 No Content
```

---

## Get User Roles

```http
GET /api/v1/roles/users/{userId}/roles
```

Required scope:

```text
internal_role_mgt_view
```

Response:

```text
List<RoleResponse>
```

The Role Controller defines these endpoints and their required scopes. fileciteturn72file0L21-L34 fileciteturn72file0L47-L63 fileciteturn72file0L77-L93

---

# 📋 Role API Summary

| Method | Endpoint | Required Scope | Purpose |
|---|---|---|---|
| `GET` | `/api/v1/roles` | `internal_role_mgt_view` | Get roles |
| `GET` | `/api/v1/roles/{id}` | `internal_role_mgt_view` | Get role |
| `POST` | `/api/v1/roles/{roleId}/users/{userId}` | `internal_role_mgt_update` | Assign role |
| `DELETE` | `/api/v1/roles/{roleId}/users/{userId}` | `internal_role_mgt_update` | Remove role |
| `GET` | `/api/v1/roles/users/{userId}/roles` | `internal_role_mgt_view` | Get user's roles |

---

# 👥 Group Management

Base endpoint:

```text
/api/v1/groups
```

Group management is protected using dedicated group-management scopes.

---

## Create Group

```http
POST /api/v1/groups
```

Required scope:

```text
internal_group_mgt_create
```

Request:

```text
CreateGroupRequest
```

Response:

```text
201 Created
```

---

## Get Groups

```http
GET /api/v1/groups?page=0&size=10
```

Required scope:

```text
internal_group_mgt_view
```

Defaults:

```text
page = 0
size = 10
```

Response:

```text
PageResponse<GroupResponse>
```

---

## Get Group By ID

```http
GET /api/v1/groups/{id}
```

Required scope:

```text
internal_group_mgt_view
```

Response:

```text
GroupResponse
```

---

## Add Group Member

```http
POST /api/v1/groups/{groupId}/members/{userId}
```

Required scope:

```text
internal_group_mgt_update
```

Response:

```text
204 No Content
```

---

## Remove Group Member

```http
DELETE /api/v1/groups/{groupId}/members/{userId}
```

Required scope:

```text
internal_group_mgt_update
```

Response:

```text
204 No Content
```

---

## Delete Group

```http
DELETE /api/v1/groups/{id}
```

Required scope:

```text
internal_group_mgt_delete
```

Response:

```text
204 No Content
```

The Group Controller implements these group and membership operations with scope-based authorization. fileciteturn72file2L24-L38 fileciteturn72file2L53-L70 fileciteturn72file2L84-L100 fileciteturn72file2L114-L121

---

# 📋 Group API Summary

| Method | Endpoint | Required Scope | Purpose |
|---|---|---|---|
| `POST` | `/api/v1/groups` | `internal_group_mgt_create` | Create group |
| `GET` | `/api/v1/groups` | `internal_group_mgt_view` | List groups |
| `GET` | `/api/v1/groups/{id}` | `internal_group_mgt_view` | Get group |
| `POST` | `/api/v1/groups/{groupId}/members/{userId}` | `internal_group_mgt_update` | Add member |
| `DELETE` | `/api/v1/groups/{groupId}/members/{userId}` | `internal_group_mgt_update` | Remove member |
| `DELETE` | `/api/v1/groups/{id}` | `internal_group_mgt_delete` | Delete group |

---

# 🔑 Authorization Scopes

The current controllers use scope-based authorization through Spring Security `@PreAuthorize`.

## User Management

```text
internal_user_mgt_create
internal_user_mgt_list
internal_user_mgt_view
internal_user_mgt_update
internal_user_mgt_delete
```

## Role Management

```text
internal_role_mgt_view
internal_role_mgt_update
```

## Group Management

```text
internal_group_mgt_create
internal_group_mgt_view
internal_group_mgt_update
internal_group_mgt_delete
```

The scope becomes a Spring Security authority in the form:

```text
SCOPE_<scope>
```

Example:

```text
SCOPE_internal_user_mgt_create
```

---

# 🔐 Security

Identity Service is configured as an OAuth 2.0 Resource Server.

WSO2 Identity Server is used for JWT issuance and identity management.

JWT configuration:

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://localhost:9443/oauth2/token
          jwk-set-uri: https://localhost:9443/oauth2/jwks
```

fileciteturn72file3L27-L32

All three supplied controllers declare:

```text
Bearer Authentication
```

as their Swagger security requirement.

Authorization is enforced at method level using:

```java
@PreAuthorize(...)
```

---

# 🔄 WSO2 Integration

The service is configured to communicate with WSO2 Identity Server at:

```text
https://localhost:9443
```

Configured SCIM base URL:

```text
https://localhost:9443/scim2
```

Configuration:

```yaml
wso2:
  base-url: https://localhost:9443
  scim-base-url: https://localhost:9443/scim2
```

fileciteturn72file3L59-L61

The project structure contains dedicated WSO2 client components and implementations:

```text
client/
client/impl/
group/client/
group/client/impl/
```

This keeps communication with the external identity system separate from the REST controllers and application services.

---

# 🔗 SCIM Integration

SCIM 2.0 is used as the identity-system integration layer.

Base URL:

```text
https://localhost:9443/scim2
```

The project contains SCIM-related DTO packages:

```text
dto/scim/
group/dto/scim/
```

and dedicated WSO2 client components.

Conceptually:

```text
Identity Service
      │
      ▼
WSO2 Client
      │
      ▼
SCIM 2.0
      │
      ▼
WSO2 Identity Server
```

---

# 🗄️ Database

Database:

```text
identity_db
```

Connection:

```text
jdbc:postgresql://localhost:5432/identity_db
```

Local development username:

```text
postgres
```

The supplied configuration uses a local development database credential.

fileciteturn72file3L8-L11

---

# 🔄 JPA Configuration

Hibernate:

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: validate
```

SQL logging:

```yaml
show-sql: true
```

Formatted SQL:

```yaml
hibernate:
  format_sql: true
```

fileciteturn72file3L15-L20

The application validates the existing schema rather than automatically generating or modifying it.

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

fileciteturn72file3L22-L25

Migration files:

```text
src/main/resources/db/migration/
```

---

# 🛡️ Resilience4j

The Identity Service contains Resilience4j configuration for WSO2 integration.

Configured resilience mechanisms:

```text
Circuit Breaker
Retry
```

Instance:

```text
wso2
```

The configuration explicitly excludes common HTTP client errors such as:

```text
400 Bad Request
401 Unauthorized
403 Forbidden
404 Not Found
409 Conflict
```

from the configured circuit-breaker and retry handling.

This prevents expected client-side errors from being treated as transient infrastructure failures.

fileciteturn72file3L75-L94

---

# 📊 Monitoring

Actuator exposes:

```text
health
info
metrics
circuitbreakers
prometheus
```

Configuration:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,circuitbreakers,prometheus
```

fileciteturn72file3L34-L38

Health details are enabled:

```yaml
management:
  endpoint:
    health:
      show-details: always
```

The application also enables circuit-breaker health indicators.

---

# 📈 Metrics

The application adds the application name as a metric tag:

```text
application = ${spring.application.name}
```

HTTP server request metrics are configured with percentile histograms.

fileciteturn72file3L43-L51

Prometheus endpoint:

```text
/actuator/prometheus
```

---

# 📚 Swagger / OpenAPI

Swagger UI:

```text
http://localhost:8087/swagger-ui.html
```

OpenAPI specification:

```text
http://localhost:8087/v3/api-docs
```

Configuration:

```yaml
springdoc:
  swagger-ui:
    path: /swagger-ui.html

  api-docs:
    path: /v3/api-docs
```

fileciteturn72file3L53-L57

---

# 🩺 Health Check

Health endpoint:

```http
GET http://localhost:8087/actuator/health
```

Information endpoint:

```http
GET http://localhost:8087/actuator/info
```

Metrics:

```http
GET http://localhost:8087/actuator/metrics
```

Circuit breakers:

```http
GET http://localhost:8087/actuator/circuitbreakers
```

Prometheus:

```http
GET http://localhost:8087/actuator/prometheus
```

---

# ⚙️ Configuration

## Service

```text
Port: 8087
Application Name: identity-service
```

fileciteturn72file3L1-L6

## PostgreSQL

```text
Database: identity_db
Host: localhost
Port: 5432
```

## WSO2

```text
Base URL: https://localhost:9443
SCIM URL: https://localhost:9443/scim2
```

## JWT

```text
Issuer: https://localhost:9443/oauth2/token
JWKS: https://localhost:9443/oauth2/jwks
```

---

# 🚀 Running the Service

## Prerequisites

Make sure the following are running:

```text
Java 21
Maven
PostgreSQL
WSO2 Identity Server
```

---

## 1. Start PostgreSQL

Create/use:

```text
identity_db
```

Connection:

```text
localhost:5432
```

---

## 2. Start WSO2 Identity Server

WSO2:

```text
https://localhost:9443
```

Required endpoints:

```text
https://localhost:9443/oauth2/token
https://localhost:9443/oauth2/jwks
https://localhost:9443/scim2
```

---

## 3. Build

From the project root:

```bash
mvn clean install
```

---

## 4. Run Identity Service

```bash
mvn spring-boot:run
```

Service:

```text
http://localhost:8087
```

---

# 🧪 Testing

## Health

```http
GET http://localhost:8087/actuator/health
```

## Swagger

```text
http://localhost:8087/swagger-ui.html
```

## Users

```http
GET http://localhost:8087/api/v1/users?page=0&size=10
```

## Roles

```http
GET http://localhost:8087/api/v1/roles
```

## Groups

```http
GET http://localhost:8087/api/v1/groups?page=0&size=10
```

All protected API requests require a valid WSO2 access token containing the scope required by the endpoint.

Example:

```http
Authorization: Bearer <ACCESS_TOKEN>
```

---

# 🌐 API Gateway Integration

Identity Service runs directly on:

```text
http://localhost:8087
```

The service can be exposed through the API Gateway using routes configured for the identity APIs.

For the admin dashboard, use the API Gateway as the public entry point once the corresponding identity-service gateway routes are configured.

Direct service endpoints:

```text
http://localhost:8087/api/v1/users
http://localhost:8087/api/v1/roles
http://localhost:8087/api/v1/groups
```

---

# 🔄 Complete User Management Flow

```text
                    Admin / Client
                          │
                          ▼
                   API Gateway
                          │
                          ▼
                 Identity Service
                       :8087
                          │
             ┌────────────┼────────────┐
             │            │            │
             ▼            ▼            ▼
           Users        Roles        Groups
             │            │            │
             └────────────┼────────────┘
                          │
                          ▼
                     WSO2 Client
                          │
                          ▼
                 WSO2 Identity Server
                          │
                          ▼
                       SCIM 2.0
```

---

# 🔄 Role Assignment Flow

```text
Admin
  │
  ▼
POST /api/v1/roles/{roleId}/users/{userId}
  │
  ▼
Identity Service
  │
  ▼
Role Service
  │
  ▼
WSO2 / Identity System
```

Required scope:

```text
internal_role_mgt_update
```

---

# 🔄 Group Membership Flow

```text
Admin
  │
  ▼
POST /api/v1/groups/{groupId}/members/{userId}
  │
  ▼
Identity Service
  │
  ▼
Group Service
  │
  ▼
WSO2 / Identity System
```

Required scope:

```text
internal_group_mgt_update
```

---

# 🔐 Admin Dashboard Integration

The Identity Service provides the backend capabilities required for an administration dashboard.

Possible dashboard modules based on the implemented APIs:

```text
┌──────────────────────────────┐
│       Admin Dashboard        │
├──────────────────────────────┤
│ Users                        │
│                              │
│ Roles                        │
│                              │
│ Groups                       │
│                              │
│ Role Assignment              │
│                              │
│ Group Membership             │
│                              │
│ Password Reset               │
└──────────────────────────────┘
```

The dashboard can use:

```text
/api/v1/users
/api/v1/roles
/api/v1/groups
```

through the API Gateway.

---

# 📝 Logging

The supplied configuration enables detailed logging for:

```text
org.springframework.security = DEBUG
org.springframework.security.oauth2 = TRACE
org.hibernate.SQL = DEBUG
org.hibernate.orm.jdbc.bind = TRACE
```

fileciteturn72file3L68-L73

These settings are useful during local security, OAuth, SCIM, and database troubleshooting.

For production, logging levels should be reviewed to avoid excessive logs and sensitive information exposure.

---

# 🔒 Security Notes

## Do not commit WSO2 secrets

The local `application.yml` contains WSO2 client credentials and administrative credentials.

These values **must not be committed to a public Git repository**.

Use environment variables or a secret-management solution instead.

Recommended pattern:

```yaml
wso2:
  base-url: ${WSO2_BASE_URL}
  scim-base-url: ${WSO2_SCIM_BASE_URL}
  client-id: ${WSO2_CLIENT_ID}
  client-secret: ${WSO2_CLIENT_SECRET}
  admin-username: ${WSO2_ADMIN_USERNAME}
  admin-password: ${WSO2_ADMIN_PASSWORD}
```

Example environment variables:

```text
WSO2_BASE_URL
WSO2_SCIM_BASE_URL
WSO2_CLIENT_ID
WSO2_CLIENT_SECRET
WSO2_ADMIN_USERNAME
WSO2_ADMIN_PASSWORD
```

Do not place real secrets in this README.

---

# 📌 Important Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/v1/users` | Create user |
| `GET` | `/api/v1/users` | List users |
| `GET` | `/api/v1/users/{id}` | Get user |
| `PATCH` | `/api/v1/users/{id}` | Update user |
| `DELETE` | `/api/v1/users/{id}` | Delete user |
| `POST` | `/api/v1/users/{id}/reset-password` | Reset password |
| `GET` | `/api/v1/roles` | Get roles |
| `GET` | `/api/v1/roles/{id}` | Get role |
| `POST` | `/api/v1/roles/{roleId}/users/{userId}` | Assign role |
| `DELETE` | `/api/v1/roles/{roleId}/users/{userId}` | Remove role |
| `GET` | `/api/v1/roles/users/{userId}/roles` | Get user roles |
| `POST` | `/api/v1/groups` | Create group |
| `GET` | `/api/v1/groups` | List groups |
| `GET` | `/api/v1/groups/{id}` | Get group |
| `POST` | `/api/v1/groups/{groupId}/members/{userId}` | Add member |
| `DELETE` | `/api/v1/groups/{groupId}/members/{userId}` | Remove member |
| `DELETE` | `/api/v1/groups/{id}` | Delete group |
| `GET` | `/actuator/health` | Health |
| `GET` | `/actuator/metrics` | Metrics |
| `GET` | `/actuator/prometheus` | Prometheus metrics |
| `/swagger-ui.html` | Swagger UI | API documentation |
| `/v3/api-docs` | OpenAPI | API specification |

---

# 🧩 Service Boundaries

## Identity Service

Owns:

```text
Application Users
Roles
Groups
Role Assignments
Group Memberships
Password Reset
Identity Integration
Authorization
```

## WSO2 Identity Server

Provides the external identity-management platform integrated through:

```text
OAuth 2.0
JWT
SCIM 2.0
```

## API Gateway

Provides the external entry point for the microservice platform.

---

# 🚧 Future Enhancements

Potential future enhancements:

- Role-permission management UI
- Group-permission management UI
- Advanced user search and filtering
- User activation/deactivation APIs
- Bulk user operations
- Audit-log APIs
- Audit-log dashboard
- Password-policy management
- Token/session management
- Redis caching for identity lookups
- Expanded Prometheus dashboards
- Grafana dashboards
- Centralized secret management
- Docker deployment
- Kubernetes deployment

---

# 🏁 Quick Start

```bash
# Build project
mvn clean install

# Start infrastructure
# PostgreSQL
# WSO2 Identity Server

# Start Identity Service
mvn spring-boot:run
```

Service:

```text
http://localhost:8087
```

Swagger:

```text
http://localhost:8087/swagger-ui.html
```

Health:

```text
http://localhost:8087/actuator/health
```

Users:

```text
http://localhost:8087/api/v1/users
```

Roles:

```text
http://localhost:8087/api/v1/roles
```

Groups:

```text
http://localhost:8087/api/v1/groups
```

---

# 📄 Project

**Smart Waste Management Platform**

**Service:** Identity Service

**Architecture:**

```text
Microservices + OAuth 2.0 + JWT + WSO2 + SCIM 2.0
```
