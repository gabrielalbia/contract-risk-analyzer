# Contract Risk Analyzer API

REST API developed with Spring Boot for automated contract risk classification.

## Overview

This project simulates a Contract Lifecycle Management (CLM) backend system that evaluates contracts and automatically assigns a risk level based on predefined business rules.

The system was built following enterprise backend architecture standards.

---

## Architecture

- Controller Layer (REST endpoints)
- Service Layer (Business logic)
- Repository Layer (Data access via JPA)
- Model Layer (Entities + Enum)

---

## How to Run

Clone the repository and run:

mvnw spring-boot:run

Then access:

http://localhost:8080/contracts

---

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 Database (in-memory)
- Jakarta Validation
- OpenAPI / Swagger
- Maven

---

## Business Rule (Risk Evaluation)

A contract is classified as:

- **HIGH Risk**
  - Value > 500000
  - OR Duration > 24 months

- **LOW Risk**
  - Otherwise

---

## 📚 API Documentation

Swagger UI available at:

http://localhost:8080/swagger-ui/index.html

---

## API Endpoints

### List Contracts
GET /contracts

### Create Contract

POST `/contracts`

Example request:

```json
{
  "clientName": "Example Corp",
  "value": 800000,
  "durationMonths": 36,
  "description": "Includes penalty clause"
}

## 👨‍💻 Author

Gabriel