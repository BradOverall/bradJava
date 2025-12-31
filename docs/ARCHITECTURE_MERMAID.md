# Architecture Diagrams (Mermaid)

> **Note**: These diagrams use Mermaid syntax and will render as visual diagrams in:
> - GitHub/GitLab
> - IntelliJ IDEA (with Mermaid plugin)
> - VS Code (with Mermaid extension)
> - Many documentation platforms

---

## 1. Milestone 1: Foundation Service (Simple Architecture)

```mermaid
graph TB
    Client[Client<br/>GraphQL Client]
    
    subgraph ServiceAlpha["SERVICE-ALPHA (Spring Boot)"]
        GraphQLAPI[GraphQL API Layer<br/>Queries & Mutations]
        ServiceLayer[Service Layer<br/>Business Logic]
        RepoLayer[Repository Layer<br/>JPA/Hibernate]
        
        GraphQLAPI --> ServiceLayer
        ServiceLayer --> RepoLayer
    end
    
    DB[(PostgreSQL<br/>Docker Container)]
    
    Client -->|HTTP/GraphQL| GraphQLAPI
    RepoLayer -->|JDBC| DB
    
    style Client fill:#E3F2FD
    style ServiceAlpha fill:#BBDEFB
    style GraphQLAPI fill:#4A90E2,color:#fff
    style ServiceLayer fill:#64B5F6,color:#fff
    style RepoLayer fill:#64B5F6,color:#fff
    style DB fill:#7ED321,color:#fff
```

---

## 2. Milestone 2: With Observability

```mermaid
graph TB
    Client[Client]
    
    subgraph ServiceAlpha["SERVICE-ALPHA"]
        API[GraphQL API<br/>+ Spring Actuator<br/>+ Micrometer<br/>+ Structured Logging]
    end
    
    DB[(PostgreSQL)]
    
    Prometheus[Prometheus<br/>Metrics Collection]
    Jaeger[Jaeger<br/>Distributed Tracing]
    Loki[Loki<br/>Log Aggregation]
    Grafana[Grafana<br/>Dashboards]
    
    Client -->|GraphQL| API
    API -->|JDBC| DB
    
    API -.->|Metrics| Prometheus
    API -.->|Traces| Jaeger
    API -.->|Logs| Loki
    
    Prometheus --> Grafana
    Jaeger --> Grafana
    Loki --> Grafana
    
    style Client fill:#E3F2FD
    style API fill:#4A90E2,color:#fff
    style DB fill:#7ED321,color:#fff
    style Prometheus fill:#9013FE,color:#fff
    style Jaeger fill:#9013FE,color:#fff
    style Loki fill:#9013FE,color:#fff
    style Grafana fill:#9013FE,color:#fff
```

---

## 3. Milestone 5: Event-Driven Architecture (Two Services + Kafka)

```mermaid
graph TB
    ClientA[Client A]
    ClientB[Client B]
    
    subgraph ServiceAlpha["SERVICE-ALPHA"]
        API_A[GraphQL API]
        Logic_A[Business Logic]
        Producer[Kafka Producer]
        DB_A[(PostgreSQL-A)]
        
        API_A --> Logic_A
        Logic_A --> Producer
        Logic_A --> DB_A
    end
    
    subgraph Kafka["Apache Kafka"]
        Topic[Topic: events]
        Schema[Schema Registry<br/>Avro]
    end
    
    subgraph ServiceBeta["SERVICE-BETA"]
        Consumer[Kafka Consumer]
        Logic_B[Business Logic]
        API_B[GraphQL API]
        DB_B[(PostgreSQL-B)]
        
        Consumer --> Logic_B
        Logic_B --> API_B
        Logic_B --> DB_B
    end
    
    ClientA -->|GraphQL| API_A
    ClientB -->|GraphQL| API_B
    
    Producer -.->|Publish Event| Topic
    Topic -.->|Consume Event| Consumer
    
    style ClientA fill:#E3F2FD
    style ClientB fill:#E3F2FD
    style API_A fill:#4A90E2,color:#fff
    style API_B fill:#4A90E2,color:#fff
    style Logic_A fill:#64B5F6,color:#fff
    style Logic_B fill:#64B5F6,color:#fff
    style DB_A fill:#7ED321,color:#fff
    style DB_B fill:#7ED321,color:#fff
    style Topic fill:#F5A623,color:#fff
    style Schema fill:#F5A623,color:#fff
    style Producer fill:#FFA500,color:#fff
    style Consumer fill:#FFA500,color:#fff
```

---

## 4. Complete Production Architecture

```mermaid
graph TB
    Clients[Clients<br/>Web/Mobile]
    
    subgraph K8s["Kubernetes Cluster"]
        Ingress[Ingress Controller<br/>Load Balancer]
        
        subgraph Services["Microservices"]
            Alpha[SERVICE-ALPHA<br/>Pod]
            Beta[SERVICE-BETA<br/>Pod]
            Gamma[SERVICE-GAMMA<br/>Pod]
        end
        
        subgraph Messaging["Event Streaming"]
            Kafka[Apache Kafka<br/>StatefulSet]
        end
        
        subgraph Databases["Data Layer"]
            DB_A[(PostgreSQL-A<br/>StatefulSet)]
            DB_B[(PostgreSQL-B<br/>StatefulSet)]
            DB_C[(PostgreSQL-C<br/>StatefulSet)]
        end
        
        subgraph Observability["Observability Stack"]
            Prom[Prometheus]
            Graf[Grafana]
            Jaeg[Jaeger]
            Lok[Loki]
        end
        
        subgraph Config["Configuration & Secrets"]
            SpringConfig[Spring Cloud Config]
            Vault[HashiCorp Vault]
        end
    end
    
    subgraph IaC["Infrastructure as Code"]
        Tofu[OpenTofu/Terraform]
        Helm[Helm Charts]
    end
    
    Clients -->|HTTPS| Ingress
    Ingress --> Alpha
    Ingress --> Beta
    Ingress --> Gamma
    
    Alpha --> Kafka
    Beta --> Kafka
    Gamma --> Kafka
    
    Alpha --> DB_A
    Beta --> DB_B
    Gamma --> DB_C
    
    Alpha -.-> Prom
    Beta -.-> Prom
    Gamma -.-> Prom
    
    Prom --> Graf
    Jaeg --> Graf
    Lok --> Graf
    
    Tofu -.-> K8s
    Helm -.-> K8s
    
    style Clients fill:#E3F2FD
    style Ingress fill:#90CAF9,color:#000
    style Alpha fill:#4A90E2,color:#fff
    style Beta fill:#4A90E2,color:#fff
    style Gamma fill:#4A90E2,color:#fff
    style Kafka fill:#F5A623,color:#fff
    style DB_A fill:#7ED321,color:#fff
    style DB_B fill:#7ED321,color:#fff
    style DB_C fill:#7ED321,color:#fff
    style Prom fill:#9013FE,color:#fff
    style Graf fill:#9013FE,color:#fff
    style Jaeg fill:#9013FE,color:#fff
    style Lok fill:#9013FE,color:#fff
    style SpringConfig fill:#D8D8D8
    style Vault fill:#D8D8D8
    style Tofu fill:#FFD700
    style Helm fill:#FFD700
```

---

## 5. Data Flow: Event-Driven Order Processing

```mermaid
sequenceDiagram
    participant User
    participant ServiceAlpha as SERVICE-ALPHA<br/>(Order Service)
    participant DB_A as PostgreSQL-A
    participant Kafka as Apache Kafka
    participant ServiceBeta as SERVICE-BETA<br/>(Inventory Service)
    participant DB_B as PostgreSQL-B
    participant ServiceGamma as SERVICE-GAMMA<br/>(Notification Service)
    
    User->>ServiceAlpha: GraphQL Mutation<br/>createOrder(...)
    
    activate ServiceAlpha
    ServiceAlpha->>ServiceAlpha: 1. Validate order
    ServiceAlpha->>DB_A: 2. Save order
    DB_A-->>ServiceAlpha: Order saved
    
    ServiceAlpha->>Kafka: 3. Publish OrderCreated event<br/>{orderId, userId, items, total}
    deactivate ServiceAlpha
    
    Kafka->>ServiceBeta: Consume OrderCreated
    
    activate ServiceBeta
    ServiceBeta->>ServiceBeta: 1. Process event
    ServiceBeta->>DB_B: 2. Reserve inventory
    DB_B-->>ServiceBeta: Inventory updated
    
    ServiceBeta->>Kafka: 3. Publish InventoryReserved event
    deactivate ServiceBeta
    
    Kafka->>ServiceGamma: Consume InventoryReserved
    
    activate ServiceGamma
    ServiceGamma->>ServiceGamma: Process event
    ServiceGamma->>User: Send notification<br/>(email/SMS)
    deactivate ServiceGamma
    
    Note over User,ServiceGamma: Asynchronous event-driven flow<br/>with eventual consistency
```

---

## 6. Layered Architecture (Milestone 1 Detail)

```mermaid
graph TB
    subgraph Presentation["Presentation Layer"]
        Controller[GraphQL Controllers<br/>@QueryMapping, @MutationMapping]
        Schema[GraphQL Schema<br/>schema.graphqls]
    end
    
    subgraph Application["Application Layer"]
        Service[Service Classes<br/>@Service]
        DTO[DTOs/Models<br/>Request/Response Objects]
    end
    
    subgraph Domain["Domain Layer"]
        Entity[Domain Entities<br/>@Entity]
        ValueObject[Value Objects]
        DomainLogic[Business Rules]
    end
    
    subgraph Infrastructure["Infrastructure Layer"]
        Repository[Repositories<br/>@Repository, JPA]
        Config[Configuration<br/>@Configuration]
    end
    
    subgraph Data["Data Layer"]
        DB[(PostgreSQL<br/>Database)]
    end
    
    Controller --> Service
    Schema -.-> Controller
    Service --> DTO
    Service --> Entity
    Service --> Repository
    Entity --> DomainLogic
    Repository --> DB
    Config -.-> Repository
    
    style Controller fill:#4A90E2,color:#fff
    style Schema fill:#64B5F6,color:#fff
    style Service fill:#64B5F6,color:#fff
    style DTO fill:#90CAF9
    style Entity fill:#FFA726,color:#fff
    style ValueObject fill:#FFB74D
    style DomainLogic fill:#FF9800,color:#fff
    style Repository fill:#66BB6A,color:#fff
    style Config fill:#81C784,color:#fff
    style DB fill:#7ED321,color:#fff
```

---

## 7. Deployment View (Kubernetes)

```mermaid
graph TB
    subgraph Namespace["Namespace: bradjava-prod"]
        subgraph Deployment["Deployment: service-alpha"]
            Pod1[Pod 1<br/>service-alpha]
            Pod2[Pod 2<br/>service-alpha]
            Pod3[Pod 3<br/>service-alpha]
        end
        
        Service[Service<br/>ClusterIP]
        Ingress[Ingress<br/>bradjava.com]
        
        ConfigMap[ConfigMap<br/>app-config]
        Secret[Secret<br/>db-credentials]
        
        PVC[(PersistentVolumeClaim<br/>postgres-data)]
        
        subgraph StatefulSet["StatefulSet: postgresql"]
            DB[PostgreSQL Pod]
        end
    end
    
    ExtLB[External Load Balancer]
    
    ExtLB --> Ingress
    Ingress --> Service
    Service --> Pod1
    Service --> Pod2
    Service --> Pod3
    
    Pod1 -.-> ConfigMap
    Pod1 -.-> Secret
    Pod2 -.-> ConfigMap
    Pod2 -.-> Secret
    Pod3 -.-> ConfigMap
    Pod3 -.-> Secret
    
    Pod1 --> DB
    Pod2 --> DB
    Pod3 --> DB
    
    DB --> PVC
    
    style ExtLB fill:#E3F2FD
    style Ingress fill:#90CAF9,color:#000
    style Service fill:#64B5F6,color:#fff
    style Pod1 fill:#4A90E2,color:#fff
    style Pod2 fill:#4A90E2,color:#fff
    style Pod3 fill:#4A90E2,color:#fff
    style ConfigMap fill:#FFE082
    style Secret fill:#EF5350,color:#fff
    style DB fill:#7ED321,color:#fff
    style PVC fill:#81C784,color:#fff
```

---

## How to View These Diagrams

### Option 1: GitHub/GitLab
- Push this file to your repository
- GitHub/GitLab will automatically render the Mermaid diagrams

### Option 2: IntelliJ IDEA
1. Install the **Mermaid** plugin
2. Open this file
3. Diagrams will render in the preview pane

### Option 3: Online Mermaid Editor
1. Go to https://mermaid.live/
2. Copy any diagram code block
3. Paste and view/edit interactively
4. Export as SVG or PNG

### Option 4: VS Code
1. Install **Markdown Preview Mermaid Support** extension
2. Open this file
3. Use Markdown preview (Cmd/Ctrl + Shift + V)

---

## Export Options

Once rendered, you can:
- **Screenshot**: Capture the rendered diagram
- **Export as SVG**: Use mermaid.live or plugins
- **Export as PNG**: Use mermaid.live or plugins
- **Include in docs**: These render in most modern documentation platforms

---

## Benefits of Mermaid

✅ **Version controlled** - Text-based, git-friendly  
✅ **Easy to update** - Just edit the text  
✅ **No external tools** - Renders automatically  
✅ **Consistent styling** - Programmatic colors  
✅ **Multiple diagram types** - Flowcharts, sequence, class, ER, etc.

---

## Next Steps

1. ✅ View these diagrams in GitHub or IntelliJ (with plugin)
2. ✅ Visit https://mermaid.live/ to see them render
3. ✅ Export the ones you like as PNG/SVG
4. ✅ Optionally create draw.io versions using these as reference

**Your architecture is now visualized! 🎨**

