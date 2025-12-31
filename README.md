# BradJava - Microservices Learning Platform

A hands-on journey to learn Java backend development, microservices architecture, and cloud-native technologies.

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.1-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue.svg)](https://www.postgresql.org/)
[![GraphQL](https://img.shields.io/badge/GraphQL-Spring-e10098.svg)](https://spring.io/projects/spring-graphql)

---

## 🎯 Purpose

This project is a **comprehensive learning platform** to master:
- ✅ Java backend development with Spring Boot
- ✅ Microservices architecture patterns
- ✅ GraphQL API design
- ✅ Event-driven architecture with Kafka
- ✅ Container orchestration with Kubernetes
- ✅ Infrastructure as Code (IaC)
- ✅ Observability and monitoring

**Philosophy:** Start simple, understand deeply, build incrementally.

---

## 🚀 Quick Start

### Prerequisites
- Java 21
- Docker & Docker Compose
- Gradle 9.2.1+ (wrapper included)

### Run the Application

```bash
# 1. Start PostgreSQL
docker-compose up -d postgres

# 2. Run Spring Boot
cd order-service
./gradlew bootRun

# 3. Access endpoints
# GraphiQL UI: http://localhost:8080/graphiql
# Health Check: http://localhost:8080/actuator/health
# Metrics: http://localhost:8080/actuator/metrics
```

---

## 📍 Current Progress

**✅ Milestone 1: Foundation Service** (COMPLETED!)

### Current Features
- ✅ Spring Boot 4.0.1 application running
- ✅ PostgreSQL 16 integration with HikariCP
- ✅ GraphQL API with GraphiQL playground
- ✅ Spring Boot Actuator monitoring
- ✅ Prometheus metrics ready
- ✅ Docker containerization
- ✅ Multi-module Gradle structure
- ✅ Comprehensive documentation

### What is a Monorepo?
A **monorepo** (monolithic repository) is a single repository that contains multiple projects or modules. This allows you to:
- Manage related projects together
- Share common code easily
- Build everything with one command
- Learn incrementally by adding modules one at a time

### What is Gradle?
**Gradle** is a build automation tool that:
- Compiles your Java code
- Manages dependencies (libraries you need)
- Runs tests
- Packages your application

Think of it like a project manager for your code!

---

## 📁 Project Structure

```
bradJava/
├── order-service/                    # First microservice (Milestone 1)
│   ├── src/main/java/               # Application source code
│   │   └── com/orderservice/orderservice/
│   │       └── OrderServiceApplication.java
│   ├── src/main/resources/
│   │   └── application.yml          # Spring Boot configuration
│   ├── src/test/                    # Test code
│   └── build.gradle                 # Service dependencies
├── docs/                            # Documentation
│   ├── PROJECT_PLAN.md              # Complete roadmap (7 milestones)
│   ├── SUCCESS_CONFIRMATION.md      # Setup verification
│   ├── QUICK_START.md               # Command reference
│   ├── GITHUB_SETUP.md              # Git & GitHub guide
│   └── RUNNING_CONFIRMATION.md      # App running confirmation
├── docker-compose.yml               # PostgreSQL container
├── build.gradle.kts                 # Root build configuration
├── settings.gradle.kts              # Multi-module setup
├── gradle.properties                # Java 21 configuration
└── README.md                        # This file
```

---

## 🚀 Quick Start

### 1. Verify Setup (2 minutes)
```bash
# Check Gradle version
./gradlew --version

# List projects (should show just root)
./gradlew projects

# Test build (should succeed!)
./gradlew build
```

### 2. Read Getting Started Guide (10 minutes)
```bash
# Open this file
cat GETTING_STARTED.md
```

### 3. Understand the Structure (10 minutes)
```bash
# Read the detailed explanation
cat docs/STEP1_UNDERSTANDING_STRUCTURE.md
```

---

## 📚 Learning Path

```
✅ Step 1: Understand Gradle Monorepo Structure     (YOU ARE HERE!)
⬜ Step 2: Create First Module (Hello World)
⬜ Step 3: Add Dependencies and Libraries
⬜ Step 4: Create a Simple REST API
⬜ Step 5: Add Database Support
⬜ Step 6: Add GraphQL
⬜ Step 7: Add Testing
... one step at a time!
```

**Take your time!** Understanding beats speed.

---

## 📖 Key Learning Resources

### For Step 1 (Now)
- **This Project's Guides**: See `docs/` folder
- **Gradle Basics**: https://docs.gradle.org/current/userguide/getting_started.html
- **Monorepo Concept**: https://martinfowler.com/bliki/Monorepo.html

### Complete Resource List
- See `docs/LEARNING_RESOURCES.md` for 100+ curated resources
- Includes: courses, tutorials, documentation, books, communities

---

## ❓ Understanding Check

By the end of Step 1, you should understand:
- ✅ What a monorepo is
- ✅ What Gradle does
- ✅ The purpose of each file
- ✅ How to run basic Gradle commands

**Questions?** Read `docs/STEP1_UNDERSTANDING_STRUCTURE.md`

---

## ⏭️ Next Steps

Once you understand this structure, we'll:
1. Add a simple "hello world" module
2. Learn Java package structure
3. Write your first Java class
4. Run it with Gradle

**When ready, just say:** "I'm ready for Step 2!"

---

## 🎓 Learning Goals

### Overall Project Goals
- Master Java fundamentals
- Understand backend architecture
- Learn Spring Boot (later!)
- Build microservices (much later!)
- Deploy to Kubernetes (eventually!)

### Immediate Goals (Step 1)
- Understand Gradle monorepo structure
- Run basic Gradle commands
- Read and understand configuration files

---

## 📝 Commands Reference

```bash
# Build everything
./gradlew build

# List all projects/modules
./gradlew projects

# Check Gradle version
./gradlew --version

# Clean build artifacts
./gradlew clean

# Stop Gradle daemon (if needed)
./gradlew --stop
```

---

**Take your time! Ask questions! Understanding the foundation is crucial.**

See `GETTING_STARTED.md` for your next steps.


