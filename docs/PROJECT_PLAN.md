# Java Application Development Plan

## Project Overview
**Project Name:** Enterprise Microservices Platform  
**Created:** December 26, 2025  
**Status:** Planning Phase  
**Architecture:** Monorepo → Microservices with Event-Driven Architecture

---

## 1. Long-Term Vision & Goals

### 🎯 Long-Term Vision
Build a production-ready, cloud-native microservices platform demonstrating enterprise best practices:

**Core Technologies:**
- ✅ **GraphQL API** for flexible data querying
- ✅ **Event-Driven Architecture** using Kafka for inter-service communication
- ✅ **Kubernetes Deployment** for container orchestration
- ✅ **Infrastructure as Code** using OpenTofu/Terraform + Helm Charts
- ✅ **Full Observability Stack** with Grafana & Prometheus
- ✅ **PostgreSQL** as primary database
- ✅ **Docker** containerization throughout
- ✅ **Configuration Management** for microservices coordination

### Project Goals
- [x] Create a scalable monorepo structure that can evolve into microservices
- [x] Implement modern DevOps practices (IaC, containerization, orchestration)
- [x] Build observable, maintainable, and production-ready services
- [x] Demonstrate event-driven architecture patterns
- [x] Learn and apply cloud-native best practices

---

## 2. Application Type
- [ ] Console Application (CLI)
- [x] **Web Application (Spring Boot)**
- [ ] Desktop Application (JavaFX, Swing)
- [x] **GraphQL API / Microservices**
- [ ] Mobile Backend
- [x] **Event-Driven Architecture with Kafka**

---

## 3. Core Features by Milestone

### Milestone 1: Foundation Service (MVP)
1. Single Spring Boot service with GraphQL API (order-service)
2. PostgreSQL database integration
3. Basic CRUD operations
4. Docker containerization
5. Local development setup

### Milestone 2: Observability & Monitoring
1. Prometheus metrics integration
2. Grafana dashboards
3. Structured logging
4. Health checks and readiness probes
5. Distributed tracing (Jaeger/Zipkin)

### Milestone 3: Kubernetes Deployment
1. Kubernetes manifests
2. Helm charts for service deployment
3. ConfigMaps and Secrets management
4. Service discovery
5. Local K8s testing (minikube/kind)

### Milestone 4: Infrastructure as Code
1. OpenTofu/Terraform setup
2. Automated infrastructure provisioning
3. PostgreSQL deployment via IaC
4. Networking and ingress configuration
5. Environment management (dev/staging/prod)

### Milestone 5: Second Service + Kafka
1. Create second microservice
2. Kafka cluster setup
3. Event producers and consumers
4. Schema registry (Avro)
5. Event-driven communication patterns

### Milestone 6: Configuration Management
1. Centralized config management (Spring Cloud Config / Consul / Vault)
2. Dynamic configuration updates
3. Secrets management
4. Service-to-service configuration sharing
5. Environment-specific configurations

### Milestone 7: Production Readiness
1. CI/CD pipeline
2. Automated testing (unit, integration, e2e)
3. Security hardening
4. Performance optimization
5. Documentation and runbooks

---

## 4. Technical Stack

### Core Framework
- [x] **Spring Boot 3.x** (Main framework)

### API Layer
- [x] **GraphQL** (Spring for GraphQL / Netflix DGS)
- [x] REST endpoints (for health/metrics)

### Database
- [x] **PostgreSQL** (Primary database)
- [ ] In-memory (H2 - dev only)

### Messaging & Events
- [x] **Apache Kafka** (Event streaming)
- [x] **Kafka Connect** (Data integration)
- [x] **Schema Registry** (Avro schemas)

### Containerization & Orchestration
- [x] **Docker** (Containerization)
- [x] **Docker Compose** (Local multi-container)
- [x] **Kubernetes (K8s)** (Orchestration)
- [x] **Helm** (K8s package manager)
- [x] **minikube/kind** (Local K8s)

### Infrastructure as Code
- [x] **OpenTofu** (Open-source Terraform fork)
- [x] **Terraform** (Alternative to OpenTofu)
- [x] **Helm Charts** (K8s deployments)

### Observability Stack
- [x] **Prometheus** (Metrics collection)
- [x] **Grafana** (Dashboards & visualization)
- [x] **Micrometer** (Application metrics)
- [x] **Loki** (Log aggregation - optional)
- [x] **Jaeger/Zipkin** (Distributed tracing)
- [x] **Spring Boot Actuator** (Health & metrics endpoints)

### Configuration Management (Choose in Milestone 6)
- [x] **Spring Cloud Config** (Option 1)
- [x] **Consul** (Option 2 - service discovery + config)
- [x] **HashiCorp Vault** (Secrets management)

### Development Libraries
- [x] Lombok (reduce boilerplate)
- [x] JUnit 5 (testing)
- [x] Mockito (mocking)
- [x] TestContainers (integration testing)
- [x] Jackson (JSON processing)
- [x] Logback/SLF4J (logging)
- [x] MapStruct (object mapping)
- [x] Flyway/Liquibase (database migrations)

---

## 5. Project Structure

### Monorepo Structure
```
bradJava/                           # Root monorepo
├── services/                        # Microservices
│   ├── order-service/              # First service (Milestone 1)
│   │   ├── src/main/java/
│   │   │   └── com/bradjava/orderservice/
│   │   │       ├── OrderServiceApplication.java
│   │   │       ├── config/         # Spring configs
│   │   │       ├── graphql/        # GraphQL resolvers, schemas
│   │   │       ├── service/        # Business logic
│   │   │       ├── repository/     # Data access
│   │   │       ├── model/          # JPA entities
│   │   │       ├── dto/            # DTOs
│   │   │       ├── event/          # Kafka events
│   │   │       └── exception/      # Custom exceptions
│   │   ├── src/main/resources/
│   │   │   ├── application.yml
│   │   │   ├── schema.graphqls     # GraphQL schema
│   │   │   └── db/migration/       # Flyway migrations
│   │   ├── build.gradle.kts
│   │   └── Dockerfile
│   │
│   └── service-beta/               # Second service (Milestone 5)
│       └── [similar structure]
│
├── infrastructure/                  # IaC and deployment
│   ├── terraform/                  # OpenTofu/Terraform
│   │   ├── modules/
│   │   │   ├── kubernetes/
│   │   │   ├── postgresql/
│   │   │   ├── kafka/
│   │   │   └── monitoring/
│   │   ├── environments/
│   │   │   ├── dev/
│   │   │   ├── staging/
│   │   │   └── prod/
│   │   └── main.tf
│   │
│   ├── helm/                       # Helm charts
│   │   ├── order-service/
│   │   ├── service-beta/
│   │   ├── postgresql/
│   │   ├── kafka/
│   │   └── monitoring/
│   │
│   ├── kubernetes/                 # Raw K8s manifests
│   │   ├── base/
│   │   └── overlays/
│   │
│   └── docker-compose/             # Local development
│       ├── docker-compose.yml
│       └── docker-compose.dev.yml
│
├── shared/                         # Shared libraries
│   ├── common/                     # Common utilities
│   ├── events/                     # Kafka event schemas
│   └── clients/                    # Service clients
│
├── observability/                  # Monitoring configs
│   ├── grafana/
│   │   └── dashboards/
│   ├── prometheus/
│   │   └── rules/
│   └── jaeger/
│
├── docs/                           # Documentation
│   ├── architecture/
│   ├── runbooks/
│   └── api/
│
├── scripts/                        # Utility scripts
│   ├── setup-local.sh
│   ├── deploy.sh
│   └── test.sh
│
├── build.gradle.kts                # Root build file
├── settings.gradle.kts             # Multi-module config
├── docker-compose.yml              # Local environment
├── PROJECT_PLAN.md                 # This file!
└── README.md
```

---

## 6. Development Milestones (Detailed Breakdown)

### 🎯 Milestone 1: Foundation Service (2-3 weeks)
**Goal:** Single working service with GraphQL + PostgreSQL

#### Tasks:
- [ ] Set up monorepo structure (multi-module Gradle)
- [ ] Create order-service Spring Boot project
- [ ] Add Spring for GraphQL dependency
- [ ] Set up PostgreSQL with Docker Compose
- [ ] Implement basic domain model (e.g., User, Product, Order)
- [ ] Create JPA repositories
- [ ] Implement GraphQL schema and resolvers
- [ ] Add Flyway database migrations
- [ ] Create Dockerfile for service
- [ ] Write basic unit and integration tests
- [ ] Document API in README

**Success Criteria:**
- ✅ Service runs locally with Docker Compose
- ✅ GraphQL queries and mutations work
- ✅ Data persists in PostgreSQL
- ✅ Tests pass

---

### 📊 Milestone 2: Observability & Monitoring (1-2 weeks)
**Goal:** Full observability stack running

#### Tasks:
- [ ] Add Spring Boot Actuator
- [ ] Integrate Micrometer for Prometheus metrics
- [ ] Set up Prometheus server (Docker Compose)
- [ ] Create custom business metrics
- [ ] Set up Grafana (Docker Compose)
- [ ] Create service dashboards in Grafana
- [ ] Add structured JSON logging
- [ ] Implement distributed tracing (Jaeger)
- [ ] Create health check endpoints
- [ ] Document monitoring setup

**Success Criteria:**
- ✅ Prometheus scraping metrics
- ✅ Grafana dashboards showing service health
- ✅ Logs are structured and queryable
- ✅ Traces visible in Jaeger

---

### ☸️ Milestone 3: Kubernetes Deployment (2 weeks)
**Goal:** Service running in local Kubernetes

#### Tasks:
- [ ] Install minikube or kind locally
- [ ] Create base Kubernetes manifests (Deployment, Service, ConfigMap)
- [ ] Create Helm chart for order-service
- [ ] Add PostgreSQL to K8s (StatefulSet or Helm chart)
- [ ] Configure service discovery
- [ ] Set up Ingress controller
- [ ] Add resource limits and requests
- [ ] Configure liveness and readiness probes
- [ ] Test rolling updates
- [ ] Document K8s deployment process

**Success Criteria:**
- ✅ Service runs in local K8s cluster
- ✅ Can access GraphQL API via Ingress
- ✅ Rolling updates work without downtime
- ✅ Pods auto-restart on failure

---

### 🏗️ Milestone 4: Infrastructure as Code (1-2 weeks)
**Goal:** Automated infrastructure provisioning

#### Tasks:
- [ ] Set up OpenTofu/Terraform project structure
- [ ] Create modules for: K8s, PostgreSQL, networking
- [ ] Define environment configurations (dev/staging/prod)
- [ ] Automate Helm chart deployments via Terraform
- [ ] Create Terraform state management (S3 + DynamoDB / TF Cloud)
- [ ] Add PostgreSQL provisioning
- [ ] Configure networking and security groups
- [ ] Create destroy and update workflows
- [ ] Document IaC usage and patterns

**Success Criteria:**
- ✅ `terraform apply` provisions full environment
- ✅ Changes are reproducible across environments
- ✅ State is safely managed
- ✅ Documentation is clear

---

### 🚀 Milestone 5: Second Service + Kafka (2-3 weeks)
**Goal:** Two services communicating via Kafka events

#### Tasks:
- [ ] Create service-beta with similar structure
- [ ] Set up Kafka cluster (Docker Compose + K8s)
- [ ] Add Kafka dependencies to both services
- [ ] Define event schemas (Avro)
- [ ] Set up Schema Registry
- [ ] Implement event producers in order-service
- [ ] Implement event consumers in service-beta
- [ ] Add dead letter queue handling
- [ ] Create monitoring for Kafka lag
- [ ] Write integration tests for event flow
- [ ] Document event architecture

**Success Criteria:**
- ✅ Events flow from service-alpha to service-beta
- ✅ Schema evolution works correctly
- ✅ Kafka monitoring in Grafana
- ✅ Error handling and retry logic works

---

### ⚙️ Milestone 6: Configuration Management (1 week)
**Goal:** Centralized config for microservices

#### Tasks:
- [ ] Evaluate options: Spring Cloud Config vs Consul vs Vault
- [ ] Set up chosen config management tool
- [ ] Move configs from application.yml to central store
- [ ] Implement dynamic config refresh
- [ ] Set up Vault for secrets management
- [ ] Integrate services with config server
- [ ] Create environment-specific configs
- [ ] Add config change notifications
- [ ] Document configuration patterns

**Success Criteria:**
- ✅ Services fetch config from central location
- ✅ Config changes without restart (where applicable)
- ✅ Secrets are encrypted and secure
- ✅ Easy to manage across environments

---

### 🎓 Milestone 7: Production Readiness (2-3 weeks)
**Goal:** Production-grade platform

#### Tasks:
- [ ] Set up CI/CD pipeline (GitHub Actions / GitLab CI / Jenkins)
- [ ] Add comprehensive test coverage (>80%)
- [ ] Implement security scanning (Snyk, Trivy)
- [ ] Add API authentication (JWT / OAuth2)
- [ ] Implement rate limiting
- [ ] Add request correlation IDs
- [ ] Create operational runbooks
- [ ] Perform load testing (JMeter / Gatling)
- [ ] Set up alerting (Alertmanager)
- [ ] Create complete documentation
- [ ] Disaster recovery procedures

**Success Criteria:**
- ✅ Automated deployment pipeline works
- ✅ Security vulnerabilities addressed
- ✅ Performance meets requirements
- ✅ Team can operate the platform

---

## 7. Design Patterns & Best Practices

### Application Patterns
- [x] **Repository Pattern** (Data access abstraction)
- [x] **Service Layer Pattern** (Business logic)
- [x] **Builder Pattern** (Complex object construction)
- [x] **Dependency Injection** (Spring framework)
- [x] **SOLID Principles** (Clean code)

### Microservices Patterns
- [x] **Database per Service** (Data isolation)
- [x] **Event Sourcing** (Kafka events)
- [x] **CQRS** (Command Query Responsibility Segregation - optional)
- [x] **Saga Pattern** (Distributed transactions)
- [x] **Circuit Breaker** (Resilience4j)
- [x] **API Gateway** (Single entry point)
- [x] **Service Discovery** (K8s native)
- [x] **Sidecar Pattern** (Istio/Envoy - future)

### Cloud-Native Patterns
- [x] **12-Factor App** principles
- [x] **Health Check Pattern** (Actuator)
- [x] **Externalized Configuration**
- [x] **Retry and Timeout** patterns
- [x] **Bulkhead Isolation**

---

## 8. Code Quality & Standards
- [x] Follow Java naming conventions
- [x] Add JavaDoc comments for public APIs
- [x] Implement proper exception handling
- [x] Use meaningful variable/method names
- [x] Keep methods small and focused (max 20-30 lines)
- [x] Write clean, readable code
- [x] Use SonarQube for code quality checks
- [x] Follow Spring Boot best practices

---

## 9. Testing Strategy
- [x] Unit tests for business logic (JUnit 5, Mockito)
- [x] Integration tests for data layer (TestContainers)
- [x] GraphQL API tests
- [x] Contract tests (Spring Cloud Contract)
- [x] End-to-end tests
- [x] Performance tests (Gatling/JMeter)
- [x] Code coverage target: **80%+**

---

## 10. Key Decisions & Open Questions

### ✅ Decisions Made
1. ✅ **Database:** PostgreSQL
2. ✅ **API Style:** GraphQL (primary), REST (health/metrics)
3. ✅ **Messaging:** Apache Kafka
4. ✅ **Orchestration:** Kubernetes
5. ✅ **IaC Tool:** OpenTofu (primary) / Terraform (fallback)
6. ✅ **Monitoring:** Prometheus + Grafana
7. ✅ **Containerization:** Docker
8. ✅ **Architecture:** Monorepo → Microservices

### ❓ Questions to Answer as We Build
1. **Config Management:** Spring Cloud Config, Consul, or Vault? (Milestone 6)
   - *Recommendation: Start with Spring Cloud Config, add Vault for secrets*

2. **Schema Registry:** Confluent Schema Registry or Apicurio?
   - *Recommendation: Confluent (standard choice)*

3. **Service Mesh:** Do we need Istio/Linkerd or keep it simple?
   - *Recommendation: Skip for now, add in Milestone 7+ if needed*

4. **Domain Model:** What business domain for order-service?
   - *Options: E-commerce, Banking, Social, IoT, Healthcare*
   - *Recommendation: E-commerce (Order/Product/Customer - clear event flows)*

5. **GraphQL Implementation:** Spring for GraphQL or Netflix DGS?
   - *Recommendation: Spring for GraphQL (official, well-integrated)*

6. **Tracing:** Jaeger or Zipkin?
   - *Recommendation: Jaeger (more features, better K8s integration)*

7. **Local K8s:** minikube, kind, or k3s?
   - *Recommendation: kind (lightweight, fast)*

8. **CI/CD Platform:** GitHub Actions, GitLab CI, or Jenkins?
   - *Recommendation: GitHub Actions (if using GitHub)*

---

## 11. Current Status

### What we have:
- ✅ Basic Gradle project setup
- ✅ Simple Main.java with hello world
- ✅ Comprehensive project plan with milestones
- ✅ Technology stack defined
- ✅ Architecture vision established

### Current Milestone: **Planning → Milestone 1 Preparation**

### Next Immediate Steps:
1. ✅ **Review and approve this plan**
2. 🔄 **Choose domain model for order-service** (e.g., E-commerce)
3. 🔄 **Answer open questions** (or defer to appropriate milestone)
4. 🔄 **Begin Milestone 1: Foundation Service**

---

## 12. Technology Decision Matrix

| Category | Technology | Why? | When? |
|----------|-----------|------|-------|
| **Framework** | Spring Boot 3.x | Industry standard, excellent ecosystem | M1 |
| **API** | GraphQL | Flexible querying, reduces over-fetching | M1 |
| **Database** | PostgreSQL | Robust, ACID, JSON support | M1 |
| **Messaging** | Apache Kafka | Event streaming, high throughput | M5 |
| **Container** | Docker | Standard containerization | M1 |
| **Orchestration** | Kubernetes | Industry standard, cloud-agnostic | M3 |
| **IaC** | OpenTofu | Open-source Terraform alternative | M4 |
| **Monitoring** | Prometheus + Grafana | De-facto standard for K8s | M2 |
| **Tracing** | Jaeger | CNCF project, K8s native | M2 |
| **Config** | Spring Cloud Config | Start simple, evolve | M6 |
| **Secrets** | HashiCorp Vault | Industry standard | M6 |
| **Package Manager** | Helm | K8s package management | M3 |

---

## 13. Architecture Notes & Considerations

### Monorepo Benefits
- ✅ Shared code and dependencies
- ✅ Atomic cross-service changes
- ✅ Simplified CI/CD
- ✅ Easier refactoring

### Event-Driven Architecture Benefits
- ✅ Loose coupling between services
- ✅ Scalability and resilience
- ✅ Audit trail and replay capability
- ✅ Async processing

### Observability Strategy
**Three Pillars:**
1. **Metrics** (Prometheus): System and business metrics
2. **Logs** (Structured JSON): Debugging and troubleshooting  
3. **Traces** (Jaeger): Request flow across services

### Security Considerations
- 🔒 Use HTTPS/TLS everywhere
- 🔒 Store secrets in Vault, not in code
- 🔒 Implement least privilege access
- 🔒 Regular dependency scanning
- 🔒 Network policies in K8s

### Performance Targets
- Response time: <200ms for 95th percentile
- Availability: 99.9% (3 nines)
- Kafka lag: <1 second
- Database queries: <50ms

### Cost Optimization
- Use resource limits to prevent waste
- Auto-scaling based on metrics
- Efficient container images (distroless)
- Connection pooling for DB and Kafka

---

## 14. Timeline & Roadmap

### Estimated Timeline (Based on part-time development)

| Milestone | Duration | Target Completion | Status |
|-----------|----------|-------------------|--------|
| **Planning** | 1 week | Week 1 | 🟡 In Progress |
| **M1: Foundation** | 2-3 weeks | Week 4 | ⚪ Not Started |
| **M2: Observability** | 1-2 weeks | Week 6 | ⚪ Not Started |
| **M3: Kubernetes** | 2 weeks | Week 8 | ⚪ Not Started |
| **M4: IaC** | 1-2 weeks | Week 10 | ⚪ Not Started |
| **M5: Kafka + Service 2** | 2-3 weeks | Week 13 | ⚪ Not Started |
| **M6: Config Management** | 1 week | Week 14 | ⚪ Not Started |
| **M7: Production Ready** | 2-3 weeks | Week 17 | ⚪ Not Started |

**Total Estimated Time:** ~17 weeks (4 months)

### Flexible Approach
- Can work on milestones independently
- Can pause/resume at any milestone boundary
- Each milestone delivers working, demonstrable value
- Milestones can be re-ordered (except M1 is prerequisite)

---

## 15. Learning Resources

### GraphQL
- [GraphQL Official Docs](https://graphql.org/)
- [Spring for GraphQL](https://spring.io/projects/spring-graphql)

### Kafka
- [Kafka Documentation](https://kafka.apache.org/documentation/)
- [Kafka: The Definitive Guide](https://www.confluent.io/resources/kafka-the-definitive-guide/)

### Kubernetes
- [Kubernetes Docs](https://kubernetes.io/docs/)
- [Kubernetes Patterns](https://www.oreilly.com/library/view/kubernetes-patterns/9781492050278/)

### Observability
- [Prometheus Docs](https://prometheus.io/docs/)
- [Grafana Tutorials](https://grafana.com/tutorials/)

### Infrastructure as Code
- [OpenTofu Docs](https://opentofu.org/docs/)
- [Terraform Best Practices](https://www.terraform-best-practices.com/)

---

## 16. Tool Versions (Target)

These are the recommended versions we'll use. Versions will be locked in during Milestone 1 setup.

| Tool/Framework | Target Version | Notes |
|----------------|----------------|-------|
| **Java** | 21 LTS | Latest LTS version |
| **Spring Boot** | 3.2.x | Latest stable 3.x |
| **Spring for GraphQL** | 1.2.x | Compatible with Spring Boot 3.2 |
| **PostgreSQL** | 16.x | Latest stable |
| **Apache Kafka** | 3.6.x | Latest stable |
| **Kubernetes** | 1.28+ | Local: kind 0.20+ |
| **Helm** | 3.13+ | Package manager for K8s |
| **OpenTofu** | 1.6+ | Open-source Terraform fork |
| **Terraform** | 1.6+ | Alternative to OpenTofu |
| **Docker** | 24.x+ | Latest stable |
| **Prometheus** | 2.48+ | Metrics collection |
| **Grafana** | 10.2+ | Visualization |
| **Jaeger** | 1.51+ | Distributed tracing |
| **Gradle** | 8.5+ | Build tool |

**Note:** Exact versions will be pinned in `build.gradle.kts` and Docker Compose files during implementation.

---

## 17. Glossary of Terms

### Architecture & Patterns
- **API Gateway:** Single entry point for all client requests to microservices
- **CQRS:** Command Query Responsibility Segregation - separate read and write operations
- **DGS:** Domain Graph Service (Netflix's GraphQL framework)
- **DTO:** Data Transfer Object - object that carries data between processes
- **IaC:** Infrastructure as Code - managing infrastructure through code
- **JPA:** Java Persistence API - Java specification for ORM
- **Monorepo:** Single repository containing multiple projects/services
- **ORM:** Object-Relational Mapping - database access technique
- **Saga Pattern:** Distributed transaction pattern for microservices
- **Sidecar Pattern:** Deploy helper components alongside main application

### Technologies & Tools
- **Actuator:** Spring Boot module for monitoring and management
- **Avro:** Data serialization framework (used with Kafka)
- **CNCF:** Cloud Native Computing Foundation
- **Flyway:** Database migration tool
- **Helm:** Package manager for Kubernetes (like npm for K8s)
- **Istio:** Service mesh for microservices
- **K8s:** Kubernetes (K + 8 letters + s)
- **kind:** Kubernetes IN Docker - local K8s clusters
- **Liquibase:** Database schema change management
- **Loki:** Log aggregation system by Grafana Labs
- **Micrometer:** Application metrics facade (like SLF4J for metrics)
- **OpenTofu:** Open-source fork of Terraform
- **Resilience4j:** Fault tolerance library (circuit breaker, retry, etc.)
- **Schema Registry:** Central repository for event schemas
- **SLF4J:** Simple Logging Facade for Java
- **TestContainers:** Library for integration testing with Docker

### Operations & DevOps
- **CI/CD:** Continuous Integration / Continuous Deployment
- **DLQ:** Dead Letter Queue - for failed message processing
- **Ingress:** K8s resource managing external access to services
- **Runbook:** Step-by-step operational procedures
- **StatefulSet:** K8s resource for stateful applications (like databases)

### Observability
- **Distributed Tracing:** Track requests across multiple services
- **Metrics:** Quantitative measurements (CPU, memory, request rate)
- **Structured Logging:** Logs in consistent, parseable format (JSON)
- **Three Pillars:** Metrics, Logs, and Traces (observability foundation)

### Security
- **JWT:** JSON Web Token - token-based authentication
- **OAuth2:** Authorization framework
- **TLS:** Transport Layer Security (successor to SSL)
- **Vault:** HashiCorp's secrets management tool

### Performance
- **95th Percentile:** 95% of requests complete faster than this time
- **Bulkhead Isolation:** Isolate resources to prevent cascading failures
- **Circuit Breaker:** Prevent calls to failing services
- **SLA:** Service Level Agreement
- **Three Nines (99.9%):** 99.9% uptime = ~8.76 hours downtime per year

---

## 18. Instructions for Use

### How to Use This Plan
1. ✅ **Review** this plan and ensure alignment with goals
2. ✅ **Make decisions** on open questions (Section 10)
3. ✅ **Start Milestone 1** when ready
4. ✅ **Check off tasks** as you complete them
5. ✅ **Update status** regularly
6. ✅ **Refer back** to this document throughout development
7. ✅ **Update tool versions** (Section 16) as you lock them in

### When You're Ready to Start Building
Just say: **"Let's start Milestone 1!"** and we'll begin by:
1. Restructuring the project to monorepo format
2. Setting up the first service with Spring Boot
3. Adding GraphQL and PostgreSQL
4. Creating Docker Compose for local development
5. Pinning specific versions in build files

### If You Want to Customize
- Change the domain model (e.g., different business context)
- Adjust milestones based on priority
- Add/remove technologies based on preferences
- Modify timeline based on available time
- Update tool versions based on latest releases

---

**This document is your roadmap—let's build something awesome! 🚀**

**Ready to begin? Let me know and we'll kick off Milestone 1!**

