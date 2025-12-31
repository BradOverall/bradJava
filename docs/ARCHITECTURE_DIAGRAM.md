# Architecture Diagrams

## Overview
This document contains visual representations of the system architecture across different milestones.

---

## 1. Milestone 1: Foundation Service (Current Target)

```
┌─────────────────────────────────────────────────────────────┐
│                        CLIENT                                │
│                    (GraphQL Client)                          │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           │ HTTP/GraphQL
                           │
┌──────────────────────────▼──────────────────────────────────┐
│                   SERVICE-ALPHA                              │
│  ┌────────────────────────────────────────────────────┐     │
│  │          Spring Boot Application                   │     │
│  │  ┌──────────────────────────────────────────┐     │     │
│  │  │    GraphQL API Layer                     │     │     │
│  │  │  - Queries, Mutations, Resolvers         │     │     │
│  │  └──────────────┬───────────────────────────┘     │     │
│  │                 │                                  │     │
│  │  ┌──────────────▼───────────────────────────┐     │     │
│  │  │    Service Layer                         │     │     │
│  │  │  - Business Logic                        │     │     │
│  │  └──────────────┬───────────────────────────┘     │     │
│  │                 │                                  │     │
│  │  ┌──────────────▼───────────────────────────┐     │     │
│  │  │    Repository Layer (JPA)                │     │     │
│  │  │  - Data Access                           │     │     │
│  │  └──────────────┬───────────────────────────┘     │     │
│  └─────────────────┼──────────────────────────────────┘     │
└────────────────────┼────────────────────────────────────────┘
                     │
                     │ JDBC
                     │
┌────────────────────▼────────────────────────────────────────┐
│                    PostgreSQL                                │
│                  (Docker Container)                          │
└─────────────────────────────────────────────────────────────┘
```

**Components:**
- **Client**: Any GraphQL client (Postman, GraphiQL, Frontend)
- **Service-Alpha**: Spring Boot microservice with GraphQL API
- **PostgreSQL**: Database for persistent storage

---

## 2. Milestone 2: Adding Observability

```
┌──────────────┐
│   CLIENT     │
└──────┬───────┘
       │
       │ GraphQL
       │
┌──────▼────────────────────────────────────────────────┐
│              SERVICE-ALPHA                             │
│  ┌─────────────────────────────────────────────┐      │
│  │  GraphQL API + Business Logic               │      │
│  │  - Spring Boot Actuator                     │      │
│  │  - Micrometer Metrics                       │      │
│  │  - Structured Logging (JSON)                │      │
│  │  - Distributed Tracing                      │      │
│  └─────┬──────────────┬──────────────┬─────────┘      │
│        │              │              │                 │
└────────┼──────────────┼──────────────┼─────────────────┘
         │              │              │
         │ Metrics      │ Logs         │ Traces
         │              │              │
┌────────▼────┐  ┌──────▼─────┐  ┌────▼────────┐
│ Prometheus  │  │    Loki    │  │   Jaeger    │
│  (Metrics)  │  │   (Logs)   │  │  (Traces)   │
└────────┬────┘  └──────┬─────┘  └────┬────────┘
         │              │              │
         └──────────────┴──────────────┘
                        │
                 ┌──────▼──────┐
                 │   Grafana   │
                 │ (Dashboard) │
                 └─────────────┘
```

**Added Components:**
- **Prometheus**: Scrapes and stores metrics
- **Grafana**: Visualization dashboards
- **Jaeger**: Distributed tracing
- **Loki** (optional): Log aggregation

---

## 3. Milestone 5: Two Services + Kafka (Event-Driven)

```
┌─────────────┐                              ┌─────────────┐
│  CLIENT A   │                              │  CLIENT B   │
└──────┬──────┘                              └──────┬──────┘
       │ GraphQL                                    │ GraphQL
       │                                            │
┌──────▼──────────────────┐            ┌───────────▼────────────────┐
│   SERVICE-ALPHA         │            │    SERVICE-BETA            │
│  ┌──────────────────┐   │            │   ┌──────────────────┐    │
│  │ GraphQL API      │   │            │   │ GraphQL API      │    │
│  │ Business Logic   │   │            │   │ Business Logic   │    │
│  │                  │   │            │   │                  │    │
│  │ Kafka Producer ──┼───┼────────┐   │   │ Kafka Consumer   │    │
│  └──────┬───────────┘   │        │   │   └────▲─────────────┘    │
│         │               │        │   │        │                   │
│  ┌──────▼───────────┐   │        │   │   ┌────┴─────────────┐    │
│  │  PostgreSQL-A    │   │        │   │   │  PostgreSQL-B    │    │
│  └──────────────────┘   │        │   │   └──────────────────┘    │
└─────────────────────────┘        │   └───────────────────────────┘
                                   │
                     ┌─────────────▼───────────────┐
                     │      Apache Kafka           │
                     │  ┌────────────────────┐     │
                     │  │  Topic: events     │     │
                     │  └────────────────────┘     │
                     │  ┌────────────────────┐     │
                     │  │ Schema Registry    │     │
                     │  │   (Avro Schemas)   │     │
                     │  └────────────────────┘     │
                     └────────────┬────────────────┘
                                  │
                                  │ Consume
                                  │
                     ┌────────────▼────────────────┐
                     │      SERVICE-BETA           │
                     │   (Event Consumer)          │
                     └─────────────────────────────┘
```

**Flow:**
1. Service-Alpha performs action → Publishes event to Kafka
2. Kafka stores event in topic with schema validation
3. Service-Beta consumes event → Processes it → Updates its own database

**Key Concept**: Each service has its own database (Database per Service pattern)

---

## 4. Complete Architecture (Milestone 7: Production Ready)

```
                                  ┌─────────────┐
                                  │   CLIENTS   │
                                  └──────┬──────┘
                                         │
                                         │ HTTPS
                                         │
                              ┌──────────▼──────────┐
                              │  Kubernetes Ingress │
                              │   (Load Balancer)   │
                              └──────────┬──────────┘
                                         │
                 ┌───────────────────────┼────────────────────────┐
                 │                       │                        │
        ┌────────▼─────────┐   ┌────────▼─────────┐   ┌─────────▼────────┐
        │  SERVICE-ALPHA   │   │  SERVICE-BETA    │   │  SERVICE-GAMMA   │
        │  (Pod/Container) │   │  (Pod/Container) │   │  (Pod/Container) │
        └────────┬─────────┘   └────────┬─────────┘   └─────────┬────────┘
                 │                      │                        │
                 └──────────────────────┼────────────────────────┘
                                        │
                           ┌────────────▼────────────┐
                           │    Apache Kafka         │
                           │   (Event Streaming)     │
                           └────────────┬────────────┘
                                        │
                 ┌──────────────────────┼────────────────────────┐
                 │                      │                        │
        ┌────────▼─────────┐   ┌───────▼──────────┐   ┌────────▼─────────┐
        │  PostgreSQL-A    │   │  PostgreSQL-B    │   │  PostgreSQL-C    │
        │  (StatefulSet)   │   │  (StatefulSet)   │   │  (StatefulSet)   │
        └──────────────────┘   └──────────────────┘   └──────────────────┘

┌──────────────────────────────────────────────────────────────────────────┐
│                    OBSERVABILITY LAYER                                    │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  ┌─────────────┐  │
│  │  Prometheus  │  │   Grafana    │  │    Jaeger    │  │    Loki     │  │
│  │  (Metrics)   │  │ (Dashboards) │  │   (Traces)   │  │   (Logs)    │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  └─────────────┘  │
└──────────────────────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────────────────────┐
│                  CONFIGURATION & SECRETS                                  │
│  ┌─────────────────────────┐      ┌──────────────────────────────┐      │
│  │  Spring Cloud Config    │      │    HashiCorp Vault           │      │
│  │  (App Configuration)    │      │    (Secrets Management)      │      │
│  └─────────────────────────┘      └──────────────────────────────┘      │
└──────────────────────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────────────────────┐
│                    INFRASTRUCTURE (Kubernetes)                            │
│              Managed by: OpenTofu/Terraform + Helm Charts                │
└──────────────────────────────────────────────────────────────────────────┘
```

---

## 5. Data Flow Diagram (Event-Driven Example)

**Scenario: User creates an order in Service-Alpha**

```
┌─────────┐
│  USER   │
└────┬────┘
     │ 1. GraphQL Mutation
     │    createOrder(...)
     │
┌────▼────────────────────────────────┐
│      SERVICE-ALPHA                  │
│  ┌────────────────────────────┐     │
│  │ 1. Validate order          │     │
│  │ 2. Save to PostgreSQL-A    │     │
│  │ 3. Publish OrderCreated    │     │
│  │    event to Kafka          │     │
│  └────────────┬───────────────┘     │
└───────────────┼─────────────────────┘
                │
                │ OrderCreated Event
                │ { orderId, userId, items, total }
                │
┌───────────────▼─────────────────────┐
│         Apache Kafka                │
│  Topic: orders.created              │
└───────────────┬─────────────────────┘
                │
                │ Consume event
                │
┌───────────────▼─────────────────────┐
│      SERVICE-BETA                   │
│  (Inventory Service)                │
│  ┌────────────────────────────┐     │
│  │ 1. Consume OrderCreated    │     │
│  │ 2. Reserve inventory       │     │
│  │ 3. Update PostgreSQL-B     │     │
│  │ 4. Publish InventoryReserved│    │
│  └────────────┬───────────────┘     │
└───────────────┼─────────────────────┘
                │
                │ InventoryReserved Event
                │
┌───────────────▼─────────────────────┐
│      SERVICE-GAMMA                  │
│  (Notification Service)             │
│  ┌────────────────────────────┐     │
│  │ 1. Consume event           │     │
│  │ 2. Send notification       │     │
│  └────────────────────────────┘     │
└─────────────────────────────────────┘
```

---

## Draw.io Recommendations

### Best Chart Type for This Project:
**Use: "Basic Flowchart" or "Cloud Architecture"**

#### For Draw.io:
1. **File → New → Basic → Flowchart** (for simple diagrams)
2. **File → New → Cloud → AWS/Azure/GCP** (for cloud architecture)
   - Even though we're not AWS-specific, these templates have great containers, databases, and service icons

### Recommended Shapes:
- **Services/Microservices**: Use rectangles with rounded corners
- **Databases**: Use cylinder shapes
- **Message Queues (Kafka)**: Use queue/stack icon or double-ended arrows
- **Clients**: Use person icon or simple rectangle
- **Kubernetes Pod**: Use hexagon or special container icon
- **Arrows**: 
  - Solid line for synchronous calls (HTTP, GraphQL)
  - Dashed line for asynchronous (Kafka events)

### Shape Libraries to Enable in Draw.io:
1. **Flowchart** (basic shapes)
2. **Cloud → Kubernetes** (if available)
3. **Networking** (for connections)
4. **Software Design** (UML, components)

### Color Scheme Suggestions:
- **Services**: Blue (#4A90E2)
- **Databases**: Green (#7ED321)
- **Kafka/Messaging**: Orange (#F5A623)
- **Monitoring Tools**: Purple (#9013FE)
- **Infrastructure**: Gray (#D8D8D8)

### Layers to Create:
1. **Client Layer** (top)
2. **API Gateway / Ingress** (entry point)
3. **Service Layer** (microservices)
4. **Data Layer** (databases)
5. **Infrastructure Layer** (K8s, monitoring)

---

## Quick Start Templates

### Milestone 1 - Simple (ASCII)
```
[Client] --GraphQL--> [Service-Alpha] --JDBC--> [PostgreSQL]
```

### Milestone 5 - Event Flow (ASCII)
```
[Service-Alpha] --event--> [Kafka] --event--> [Service-Beta]
      |                                            |
      v                                            v
[PostgreSQL-A]                              [PostgreSQL-B]
```

---

## Next Steps

1. ✅ Review these diagrams
2. ✅ Open draw.io and select "Basic Flowchart" template
3. ✅ Recreate Milestone 1 diagram (simplest one)
4. ✅ Save as `architecture-m1.drawio` or export as PNG/SVG
5. ✅ Store in `/docs/diagrams/` folder (create if needed)

---

**Pro Tips for Draw.io:**
- Use **Ctrl/Cmd + D** to duplicate shapes quickly
- Group related components with **Ctrl/Cmd + G**
- Use layers for different milestones (View → Layers)
- Export as both `.drawio` (editable) and `.png` (for documentation)
- Use "Arrange → Insert → Layout" for auto-alignment

**Ready to visualize your architecture! 🎨**

