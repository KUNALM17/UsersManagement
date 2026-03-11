# 👥 UsersManagement

> A robust RESTful backend service for managing users — built with **Spring Boot 3**, **Java 17**, **JPA/Hibernate**, and **MySQL**.

[![Java](https://img.shields.io/badge/Java-17-blue?logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.3-brightgreen?logo=springboot)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.x-blue?logo=mysql)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.x-red?logo=apachemaven)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow)](LICENSE)

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Database Setup](#database-setup)
- [Build & Run](#build--run)
- [API Endpoints](#api-endpoints)
- [Project Structure](#project-structure)
- [Entity Relationships](#entity-relationships)
- [Request / Response Examples](#request--response-examples)
- [Error Handling](#error-handling)
- [Testing](#testing)
- [Security](#security)
- [Database Schema](#database-schema)
- [Deployment](#deployment)
- [Contributing](#contributing)
- [License](#license)
- [Support & Contact](#support--contact)

---

## Overview

**UsersManagement** is a lightweight yet production-ready **Spring Boot REST API** designed to manage users in any application. It provides a clean, standardised HTTP interface for creating, reading, updating, and deleting user records backed by a relational MySQL database.

This service is ideal as:

- A standalone user-management microservice integrated into larger systems.
- A back-end foundation for web or mobile applications that require user profiles.
- A learning reference for Spring Boot REST API development with JPA.

---

## Features

| Feature | Description |
|---------|-------------|
| ✅ **Create User** | Register a new user with name, username, and email |
| ✅ **Read All Users** | Retrieve a pageable list of all users |
| ✅ **Read User by ID** | Fetch a single user by their unique identifier |
| ✅ **Update User** | Modify an existing user's details |
| ✅ **Delete User** | Remove a user record by ID |
| ✅ **Global Exception Handling** | Consistent JSON error responses with proper HTTP status codes |
| ✅ **Auto DDL** | Hibernate automatically creates/updates the database schema |
| ✅ **RESTful Design** | Standard HTTP verbs and resource-based URL structure |

---

## Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Java 17 |
| Framework | Spring Boot 3.5.3 |
| Web | Spring Web (Spring MVC) |
| Persistence | Spring Data JPA / Hibernate |
| Database | MySQL 8.x |
| Build Tool | Apache Maven |
| Testing | JUnit 5, Spring Boot Test |

---

## Prerequisites

Before you begin, ensure you have the following installed:

| Tool | Version | Download |
|------|---------|----------|
| JDK | 17 or later | [Adoptium](https://adoptium.net/) / [Oracle](https://www.oracle.com/java/technologies/downloads/) |
| Apache Maven | 3.6+ (or use included `mvnw`) | [maven.apache.org](https://maven.apache.org/download.cgi) |
| MySQL Server | 8.x | [mysql.com](https://dev.mysql.com/downloads/mysql/) |
| Git | Any recent version | [git-scm.com](https://git-scm.com/) |

> **Tip:** You can verify your installations with `java -version`, `mvn -version`, and `mysql --version`.

---

## Installation

### 1. Clone the repository

```bash
git clone https://github.com/KUNALM17/UsersManagement.git
cd UsersManagement
```

### 2. Create the MySQL database

```sql
CREATE DATABASE usermanagement;
```

### 3. Configure the application

Update the database credentials in `src/main/resources/application.properties` (see [Configuration](#configuration)).

---

## Configuration

Edit `src/main/resources/application.properties`:

```properties
# Application name
spring.application.name=UserManagement

# ─── DataSource ────────────────────────────────────────────────
spring.datasource.url=jdbc:mysql://localhost:3306/usermanagement
spring.datasource.username=<YOUR_MYSQL_USERNAME>
spring.datasource.password=<YOUR_MYSQL_PASSWORD>
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# ─── JPA / Hibernate ───────────────────────────────────────────
# "update" keeps existing data; use "create-drop" for a clean slate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

> **Security note:** Avoid committing real credentials. Consider using environment variables or a secrets manager in production:
> ```properties
> spring.datasource.username=${DB_USER}
> spring.datasource.password=${DB_PASSWORD}
> ```

---

## Database Setup

Hibernate's `ddl-auto=update` will automatically create the `user` table on first run. If you prefer to create it manually, use the following DDL:

```sql
CREATE DATABASE IF NOT EXISTS usermanagement;
USE usermanagement;

CREATE TABLE IF NOT EXISTS user (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    email    VARCHAR(255) NOT NULL,
    name     VARCHAR(255) NOT NULL
);
```

---

## Build & Run

### Using the Maven Wrapper (recommended)

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

### Using Maven directly

```bash
mvn spring-boot:run
```

### Build a JAR and run it

```bash
# 1. Package the application
mvn clean package -DskipTests

# 2. Run the JAR
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

The server starts on **`http://localhost:8080`** by default.

---

## API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|-------------|----------|
| `POST` | `/user` | Create a new user | User JSON | `200 OK` – Created user |
| `GET` | `/users` | Get all users | — | `200 OK` – Array of users |
| `GET` | `/user/{id}` | Get user by ID | — | `200 OK` – User object |
| `PUT` | `/user/{id}` | Update user by ID | User JSON | `200 OK` – Updated user |
| `DELETE` | `/user/{id}` | Delete user by ID | — | `200 OK` – Confirmation message |

---

## Project Structure

```
UsersManagement/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── UserManagementApplication.java   # Spring Boot entry point
│   │   │   ├── controller/
│   │   │   │   └── UserController.java          # REST controller – request/response handling
│   │   │   ├── model/
│   │   │   │   └── user.java                    # JPA entity – maps to `user` table
│   │   │   ├── repository/
│   │   │   │   └── UserRepo.java                # Spring Data JPA repository
│   │   │   └── exception/
│   │   │       ├── UserNotFoundException.java    # Custom runtime exception
│   │   │       └── UserNotFoundAdvice.java       # Global @ControllerAdvice handler
│   │   └── resources/
│   │       └── application.properties           # Application configuration
│   └── test/
│       └── java/com/example/demo/
│           └── UserManagementApplicationTests.java  # Context load test
├── pom.xml                                      # Maven build configuration
├── mvnw / mvnw.cmd                              # Maven wrapper scripts
└── README.md
```

### Layer Responsibilities

| Layer | Class | Responsibility |
|-------|-------|----------------|
| **Controller** | `UserController` | Handles HTTP requests, maps routes, returns responses |
| **Repository** | `UserRepo` | Abstracts all database interactions via JPA |
| **Model** | `user` | Defines the `user` table schema via JPA annotations |
| **Exception** | `UserNotFoundException` | Thrown when a user is not found by ID |
| **Advice** | `UserNotFoundAdvice` | Intercepts exceptions and returns structured error JSON |

---

## Entity Relationships

### `user` Entity

| Field | Type | Constraints | Description |
|-------|------|-------------|-------------|
| `id` | `Long` | `@Id`, `@GeneratedValue`, Primary Key | Auto-incremented unique identifier |
| `username` | `String` | — | User's login name |
| `email` | `String` | — | User's email address |
| `name` | `String` | — | User's display name |

> The entity is currently a standalone table with no foreign-key relationships. Future versions may include roles, addresses, or related entities.

---

## Request / Response Examples

### ➕ Create a User — `POST /user`

**Request:**
```http
POST http://localhost:8080/user
Content-Type: application/json

{
  "username": "kunalm17",
  "email": "kunal@example.com",
  "name": "Kunal M"
}
```

**Response `200 OK`:**
```json
{
  "id": 1,
  "username": "kunalm17",
  "email": "kunal@example.com",
  "name": "Kunal M"
}
```

---

### 📋 Get All Users — `GET /users`

**Request:**
```http
GET http://localhost:8080/users
```

**Response `200 OK`:**
```json
[
  {
    "id": 1,
    "username": "kunalm17",
    "email": "kunal@example.com",
    "name": "Kunal M"
  },
  {
    "id": 2,
    "username": "janedoe",
    "email": "jane@example.com",
    "name": "Jane Doe"
  }
]
```

---

### 🔍 Get User by ID — `GET /user/{id}`

**Request:**
```http
GET http://localhost:8080/user/1
```

**Response `200 OK`:**
```json
{
  "id": 1,
  "username": "kunalm17",
  "email": "kunal@example.com",
  "name": "Kunal M"
}
```

**Response `404 Not Found` (user does not exist):**
```json
{
  "Error Message:": "Couldn't find the user with Id1"
}
```

---

### ✏️ Update a User — `PUT /user/{id}`

**Request:**
```http
PUT http://localhost:8080/user/1
Content-Type: application/json

{
  "username": "kunal_updated",
  "email": "kunal_new@example.com",
  "name": "Kunal M Updated"
}
```

**Response `200 OK`:**
```json
{
  "id": 1,
  "username": "kunal_updated",
  "email": "kunal_new@example.com",
  "name": "Kunal M Updated"
}
```

---

### 🗑️ Delete a User — `DELETE /user/{id}`

**Request:**
```http
DELETE http://localhost:8080/user/1
```

**Response `200 OK`:**
```
User with Id 1 has been deleted.
```

**Response `404 Not Found` (user does not exist):**
```json
{
  "Error Message:": "Couldn't find the user with Id1"
}
```

---

## Error Handling

The application uses a global `@ControllerAdvice` to intercept exceptions and return consistent error responses.

| Exception | HTTP Status | Response Body |
|-----------|-------------|---------------|
| `UserNotFoundException` | `404 Not Found` | `{"Error Message:": "Couldn't find the user with Id{id}"}` |

**Exception class:**
```java
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {
        super("Couldn't find the user with Id" + id);
    }
}
```

**Global handler:**
```java
@ControllerAdvice
public class UserNotFoundAdvice {
    @ResponseBody
    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> exceptionHandler(UserNotFoundException exception) {
        Map<String, String> errorMap = new HashMap<>();
        errorMap.put("Error Message:", exception.getMessage());
        return errorMap;
    }
}
```

---

## Testing

The project uses **JUnit 5** with **Spring Boot Test**.

### Run all tests

```bash
./mvnw test
```

### Run a specific test class

```bash
./mvnw test -Dtest=UserManagementApplicationTests
```

### Current test coverage

| Test Class | Coverage |
|-----------|----------|
| `UserManagementApplicationTests` | Application context loads successfully |

> **Contributing tests?** Add unit tests for `UserController` and integration tests using `@SpringBootTest` + `MockMvc` or an in-memory H2 database.

---

## Security

> The current version does not include authentication or authorisation — it is intended as a foundational REST API. Consider adding the following for production use:

- **Spring Security** — HTTP Basic / JWT token-based authentication
- **HTTPS** — TLS/SSL termination at the load balancer or via embedded Tomcat
- **Password hashing** — BCrypt for storing passwords
- **Role-based access control** — `ADMIN` vs `USER` roles with method-level security
- **Input validation** — Bean Validation (`@NotBlank`, `@Email`, `@Size`) on the entity or DTO
- **Rate limiting** — Protect endpoints from abuse

**Minimum recommended dependency to add Spring Security:**
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
```

---

## Database Schema

```sql
-- Auto-generated by Hibernate (ddl-auto=update)
-- Equivalent manual DDL:

CREATE TABLE `user` (
  `id`       BIGINT        NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(255)  DEFAULT NULL,
  `email`    VARCHAR(255)  DEFAULT NULL,
  `name`     VARCHAR(255)  DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

---

## Deployment

### Option 1 — Run the JAR directly

```bash
mvn clean package -DskipTests
java -jar target/demo-0.0.1-SNAPSHOT.jar \
  --spring.datasource.url=jdbc:mysql://<DB_HOST>:3306/usermanagement \
  --spring.datasource.username=<USER> \
  --spring.datasource.password=<PASSWORD>
```

### Option 2 — Docker

Create a `Dockerfile` in the project root:

```dockerfile
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/demo-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build and run:

```bash
# Build image
docker build -t usersmanagement:latest .

# Run container
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/usermanagement \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=yourpassword \
  usersmanagement:latest
```

### Option 3 — Cloud (e.g., Railway, Render, AWS EC2)

1. Build the JAR (`mvn clean package`).
2. Upload to your cloud provider or set up a CI/CD pipeline.
3. Set environment variables for database credentials.
4. Expose port `8080`.

---

## Contributing

Contributions are welcome! Please follow these steps:

1. **Fork** the repository.
2. **Create a feature branch:**
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. **Make your changes** with clear, descriptive commit messages.
4. **Add or update tests** for your changes.
5. **Push** to your fork:
   ```bash
   git push origin feature/your-feature-name
   ```
6. **Open a Pull Request** against the `main` branch.

### Code Style Guidelines

- Follow Java naming conventions (PascalCase for classes, camelCase for methods/fields).
- Add Javadoc to public methods.
- Ensure all existing tests pass before submitting.

---

## License

This project is licensed under the **MIT License**.

```
MIT License

Copyright (c) 2026 Kunal M

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## Support & Contact

- 🐛 **Issues:** [GitHub Issues](https://github.com/KUNALM17/UsersManagement/issues)
- 💬 **Discussions:** [GitHub Discussions](https://github.com/KUNALM17/UsersManagement/discussions)
- 📧 **Email:** *(add your contact email here)*
- 🔗 **GitHub:** [@KUNALM17](https://github.com/KUNALM17)

---

<p align="center">Made with ❤️ by <a href="https://github.com/KUNALM17">Kunal M</a></p>
