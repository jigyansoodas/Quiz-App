# ✅ TODO – Quiz App Microservices Roadmap

This document tracks planned enhancements to evolve the project into a
**production-grade microservices system** using **Spring Boot, Spring Cloud, and Kubernetes**.

---

## 🧱 Phase 0 – Baseline (Completed)
- [x] API Gateway (Spring Cloud Gateway – WebFlux)
- [x] Quiz Service
- [x] Question Service
- [x] Service discovery with Eureka
- [x] Multiple service instances
- [x] Client-side load balancing
- [x] Request logging filters in services

---

## 🔐 Phase 1 – Authentication & Authorization

### User / Auth Service
- [ ] Create `user-service`
- [ ] User entity (id, username, password_hash, enabled)
- [ ] Role entity / enum (`USER`, `ADMIN`)
- [ ] User–Role mapping
- [ ] BCrypt password hashing
- [ ] User registration endpoint
- [ ] Login endpoint

### JWT
- [ ] Issue JWT from user-service
- [ ] JWT claims:
    - subject (username)
    - roles
    - issuedAt
    - expiry
- [ ] JWT expiry handling
- [ ] Refresh token support (optional)

### Gateway Security
- [ ] JWT validation at API Gateway
- [ ] Role extraction from JWT
- [ ] Role-based authorization in Gateway
- [ ] Public routes:
    - `/access/**`
    - `/actuator/**`
- [ ] Secure downstream services via Gateway only

---

## 🔍 Phase 2 – Observability

### Distributed Tracing
- [ ] Add Micrometer Tracing
- [ ] Integrate Zipkin / Tempo
- [ ] Propagate traceId across services
- [ ] Verify single trace across Gateway → Services

### Logging
- [ ] Structured JSON logging
- [ ] Correlation ID filter
- [ ] Log request & response metadata
- [ ] Centralized logging (ELK / Loki – optional)

---

## ⚡ Phase 3 – Resilience & Stability

- [ ] Add Resilience4j
    - Circuit breakers
    - Retries
    - Timeouts
    - Fallbacks
- [ ] Rate limiting at API Gateway
- [ ] Redis-backed rate limiter
- [ ] Protect auth & public APIs

---

## 🐳 Phase 4 – Dockerization

- [ ] Dockerfile for each service
- [ ] Multi-stage Docker builds
- [ ] JVM memory tuning
- [ ] `.dockerignore`
- [ ] Docker Compose setup:
    - Gateway
    - User Service
    - Quiz Service
    - Question Service
    - Redis
    - (Optional) Zipkin

---

## ☸️ Phase 5 – Kubernetes Deployment

### Kubernetes Fundamentals
- [ ] Kubernetes Deployment YAMLs
- [ ] Kubernetes Service YAMLs
- [ ] ConfigMaps for application configs
- [ ] Secrets for JWT & DB credentials

### Service Discovery (K8s-native)
- [ ] Remove Eureka dependency
- [ ] Use Kubernetes DNS-based discovery
- [ ] Gateway routes via service names

### Scaling
- [ ] Multiple replicas per service
- [ ] Horizontal Pod Autoscaler (HPA)
- [ ] Load testing (`k6` / `hey`)
- [ ] Observe pod scaling behavior

---

## 📦 Phase 6 – Advanced Enhancements (Optional)

- [ ] API versioning (`/api/v1`, `/api/v2`)
- [ ] Unified Swagger via API Gateway
- [ ] Canary deployments
- [ ] Blue/green deployments
- [ ] Graceful shutdown handling
- [ ] Database migrations (Flyway)
- [ ] Contract testing (Spring Cloud Contract)

---

## 🧠 Phase 7 – Engineering Polish

- [ ] Clean module boundaries
- [ ] Meaningful README
- [ ] Architecture diagram
- [ ] Sequence diagrams
- [ ] Consistent error response format
- [ ] Clean commit history

---

## 🎯 Final Goal

Build and deploy a **JWT-secured, cloud-native microservices system** with:
- API Gateway
- Observability
- Resilience patterns
- Docker & Kubernetes
- Autoscaling and production-ready security
