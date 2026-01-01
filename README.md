# Quiz App

A **production-style microservices project** built using **Spring Boot**, **Spring Cloud**, and **API Gateway** concepts.
This project demonstrates authentication, service discovery, load balancing, and scalable backend design.

## 🛠 Tech Stack

- **Java 17**
- **Spring Boot**
- **Spring Cloud Gateway (WebFlux)**
- **Spring Security (JWT)**
- **Eureka Service Registry**
- **Spring Cloud LoadBalancer**
- **Feign Clients**
- **PostgreSQL**
- **Maven**
- **Docker & Kubernetes (planned)**

## 🧩 Services

### 🔐 API Gateway
- Single entry point for all APIs
- JWT authentication
- Request routing by path
- Load balancing across service instances
- Centralized security & filtering

### 🧪 Quiz Service
- Create and fetch quizzes
- Supports category & difficulty filters
- Runs multiple instances for load testing

### ❓ Question Service
- CRUD operations for questions
- Case-insensitive category filtering
- Randomized question selection

### 👤 User Service (Planned)
- User registration & login
- Role management (USER / ADMIN)
- JWT issuance

## 🚀 Running the Project Locally

### Prerequisites
- Java 17+
- Maven
- PostgreSQL

### Start Order
```bash
# 1. Service Registry
cd service-registry
mvn spring-boot:run

# 2. API Gateway
cd api-gateway
mvn spring-boot:run

# 3. Quiz Service (run multiple instances if needed)
cd quiz-service
mvn spring-boot:run

# 4. Question Service (run multiple instances if needed)
cd question-service
mvn spring-boot:run