# Employee Management & Leave Management System

## Project Overview

A REST API-based backend application for managing
employees, departments, and employee leave requests.

This project is being developed using Spring Boot
and follows a layered architecture with clean
coding practices.

## Technology Stack

- Java 17
- Spring Boot 4.2.0
- Spring Web MVC
- Maven
- JUnit
- Postman
- Git and GitHub
- IntelliJ IDEA

### Planned Technologies

- Spring Data JPA
- Hibernate
- MySQL 8
- Bean Validation
- Mockito

## Project Modules

### Employee Management

- Employee CRUD operations
- Search employees by name
- Filter employees by department
- Pagination and sorting

### Department Management

- Department CRUD operations
- Employee and department relationships

### Leave Management

- Apply for leave
- Approve or reject leave requests
- Employee leave history
- Leave status tracking

## Planned Architecture

Controller -> Service -> Repository -> Database

The application will follow a layered architecture
to maintain separation of concerns and improve
code maintainability.

## Getting Started

### Prerequisites

- Java 17
- Git

### Run the Application

```bash
./mvnw spring-boot:run
```

For Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on:

http://localhost:8080

### Run Tests

```powershell
.\mvnw.cmd clean test
```

## Development Progress

- [x] Spring Boot project initialization
- [x] Maven configuration
- [x] Application startup verification
- [x] Postman connectivity verification
- [x] Application context smoke test
- [x] Git initialization
- [ ] Spring MVC and REST APIs
- [ ] MySQL database integration
- [ ] Employee Management
- [ ] DTO and validation
- [ ] Global exception handling
- [ ] Department Management
- [ ] Leave Management
- [ ] Pagination and sorting
- [ ] Unit and integration testing
- [ ] Final API documentation

## Project Status

Currently under active development.

## Author

Harsh Badone