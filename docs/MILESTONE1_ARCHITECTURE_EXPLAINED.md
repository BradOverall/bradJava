# Milestone 1 Architecture - Detailed Explanation

## Visual Overview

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

## 🎯 Purpose of Milestone 1

This is your **foundation service** - a simple, single microservice that:
- Provides a GraphQL API for clients to interact with
- Follows clean architecture with separated layers
- Stores data in PostgreSQL
- Runs in Docker containers for portability

---

## 📦 Component Breakdown

### 1. **Client (Top)**
```
┌─────────────────┐
│     Client      │
│ GraphQL Client  │
└─────────────────┘
```

**What it is:**
- Any application that needs to interact with your backend
- Could be: Web browser, Mobile app, Postman, GraphiQL, curl, etc.

**What it does:**
- Sends GraphQL queries and mutations over HTTP
- Examples:
  ```graphql
  # Query - Read data
  query {
    getAllUsers {
      id
      name
      email
    }
  }
  
  # Mutation - Write data
  mutation {
    createUser(name: "Brad", email: "brad@example.com") {
      id
      name
    }
  }
  ```

---

### 2. **SERVICE-ALPHA (Spring Boot Application)**

This is your main microservice, divided into **3 distinct layers** following the **Layered Architecture Pattern**:

---

#### **Layer 1: GraphQL API Layer** (Entry Point)

```
┌─────────────────────────────────┐
│   GraphQL API Layer             │
│   - Queries & Mutations         │
│   - Resolvers                   │
└─────────────────────────────────┘
```

**What it is:**
- The **entry point** for all client requests
- Exposes your API endpoints using GraphQL instead of REST

**What it does:**
- Receives GraphQL requests from clients
- Defines the "contract" (schema) of what data can be requested
- Routes requests to the appropriate service methods

**Java Code Example:**
```java
@Controller
public class UserController {
    
    @Autowired
    private UserService userService;
    
    // Query - for reading data
    @QueryMapping
    public List<User> getAllUsers() {
        return userService.findAllUsers();
    }
    
    @QueryMapping
    public User getUserById(@Argument Long id) {
        return userService.findUserById(id);
    }
    
    // Mutation - for writing data
    @MutationMapping
    public User createUser(@Argument String name, @Argument String email) {
        return userService.createUser(name, email);
    }
}
```

**GraphQL Schema (schema.graphqls):**
```graphql
type Query {
    getAllUsers: [User!]!
    getUserById(id: ID!): User
}

type Mutation {
    createUser(name: String!, email: String!): User!
}

type User {
    id: ID!
    name: String!
    email: String!
    createdAt: String!
}
```

---

#### **Layer 2: Service Layer** (Business Logic)

```
┌─────────────────────────────────┐
│   Service Layer                 │
│   - Business Logic              │
│   - Validation                  │
│   - Coordination                │
└─────────────────────────────────┘
```

**What it is:**
- The **brain** of your application
- Contains all business rules and logic

**What it does:**
- Validates input data (e.g., email format, required fields)
- Implements business rules (e.g., "emails must be unique")
- Coordinates between the API layer and database layer
- Transforms data between different formats

**Why it's separate:**
- Keeps business logic independent of how data is received (GraphQL, REST, etc.)
- Makes code reusable - multiple controllers can use the same service
- Easier to test in isolation

**Java Code Example:**
```java
@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
    
    public User findUserById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("User not found"));
    }
    
    public User createUser(String name, String email) {
        // Business logic: Validate email
        if (!isValidEmail(email)) {
            throw new InvalidEmailException("Invalid email format");
        }
        
        // Business logic: Check if email already exists
        if (userRepository.existsByEmail(email)) {
            throw new DuplicateEmailException("Email already exists");
        }
        
        // Create and save user
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setCreatedAt(LocalDateTime.now());
        
        return userRepository.save(user);
    }
    
    private boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }
}
```

---

#### **Layer 3: Repository Layer** (Data Access)

```
┌─────────────────────────────────┐
│   Repository Layer              │
│   - JPA/Hibernate               │
│   - Database Operations         │
└─────────────────────────────────┘
```

**What it is:**
- The **data access layer**
- Uses JPA (Java Persistence API) and Hibernate (ORM framework)

**What it does:**
- Handles all database operations (CRUD: Create, Read, Update, Delete)
- Translates Java objects to SQL and vice versa
- Provides pre-built methods like `findAll()`, `save()`, `delete()`

**Why it's separate:**
- Abstracts database operations from business logic
- If you switch databases (PostgreSQL → MySQL), only this layer changes
- Spring Data JPA auto-generates SQL - you don't write it manually!

**Java Code Example:**
```java
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring Data JPA provides these automatically:
    // - findAll()
    // - findById(Long id)
    // - save(User user)
    // - deleteById(Long id)
    
    // Custom queries you define:
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    List<User> findByNameContaining(String name);
}
```

**Entity (Domain Model):**
```java
@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Getters and setters...
}
```

---

### 3. **PostgreSQL Database** (Data Storage)

```
┌─────────────────────────────────┐
│       PostgreSQL                │
│    (Docker Container)           │
└─────────────────────────────────┘
```

**What it is:**
- A relational database that stores all your data
- Runs in a Docker container for easy setup and portability

**What it does:**
- Persists data (survives application restarts)
- Handles SQL queries from the Repository Layer
- Ensures data integrity with constraints (unique emails, not null fields)

**Example Table Structure:**
```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    created_at TIMESTAMP NOT NULL
);
```

**Why PostgreSQL:**
- Powerful, open-source, production-ready
- Excellent support in Spring Boot
- Great for learning SQL and relational concepts

---

## 🔄 Complete Request Flow (Step-by-Step)

Let's trace a **GraphQL mutation** to create a user:

### Step 1: Client Sends Request
```http
POST http://localhost:8080/graphql
Content-Type: application/json

{
  "query": "mutation { createUser(name: \"Brad\", email: \"brad@test.com\") { id name email } }"
}
```

### Step 2: GraphQL API Layer Receives Request
```java
@MutationMapping
public User createUser(@Argument String name, @Argument String email) {
    // Delegates to Service Layer ↓
    return userService.createUser(name, email);
}
```

### Step 3: Service Layer Processes Business Logic
```java
public User createUser(String name, String email) {
    // 1. Validate email format
    if (!isValidEmail(email)) {
        throw new InvalidEmailException();
    }
    
    // 2. Check if email exists (calls Repository ↓)
    if (userRepository.existsByEmail(email)) {
        throw new DuplicateEmailException();
    }
    
    // 3. Create user object
    User user = new User();
    user.setName(name);
    user.setEmail(email);
    user.setCreatedAt(LocalDateTime.now());
    
    // 4. Save to database (calls Repository ↓)
    return userRepository.save(user);
}
```

### Step 4: Repository Layer Executes Database Operation
```java
// Spring Data JPA translates this to SQL:
return userRepository.save(user);

// Generated SQL ↓
INSERT INTO users (name, email, created_at) 
VALUES ('Brad', 'brad@test.com', '2025-12-28 10:30:00')
RETURNING id, name, email, created_at;
```

### Step 5: PostgreSQL Stores Data
- Database receives SQL INSERT statement
- Validates constraints (email is unique, fields not null)
- Inserts the row into the `users` table
- Returns the saved record with generated ID

### Step 6: Response Travels Back Up
```
PostgreSQL → Repository Layer → Service Layer → API Layer → Client
```

### Step 7: Client Receives Response
```json
{
  "data": {
    "createUser": {
      "id": "1",
      "name": "Brad",
      "email": "brad@test.com"
    }
  }
}
```

---

## 🏗️ Architecture Benefits

### **1. Separation of Concerns**
Each layer has one responsibility:
- **API Layer**: Handle requests/responses
- **Service Layer**: Business logic
- **Repository Layer**: Data access
- **Database**: Data storage

### **2. Testability**
You can test each layer independently:
```java
// Test Service Layer without database
@Test
public void testCreateUser() {
    UserRepository mockRepo = mock(UserRepository.class);
    UserService service = new UserService(mockRepo);
    
    service.createUser("Brad", "brad@test.com");
    
    verify(mockRepo).save(any(User.class));
}
```

### **3. Maintainability**
- Need to change API from GraphQL to REST? Only update API layer
- Need to switch from PostgreSQL to MySQL? Only update Repository configuration
- Need to change validation rules? Only update Service layer

### **4. Scalability**
- Start with one service (Milestone 1)
- Later add more services (Milestone 5)
- Each service follows the same pattern

---

## 📁 Project Structure (File Organization)

```
service-alpha/
├── src/main/java/com/bradjava/servicealpha/
│   ├── controller/           # GraphQL API Layer
│   │   └── UserController.java
│   │
│   ├── service/              # Service Layer
│   │   └── UserService.java
│   │
│   ├── repository/           # Repository Layer
│   │   └── UserRepository.java
│   │
│   ├── model/                # Domain Entities
│   │   └── User.java
│   │
│   ├── exception/            # Custom Exceptions
│   │   ├── UserNotFoundException.java
│   │   └── DuplicateEmailException.java
│   │
│   └── ServiceAlphaApplication.java  # Main entry point
│
├── src/main/resources/
│   ├── application.yml       # Configuration
│   └── graphql/
│       └── schema.graphqls   # GraphQL Schema
│
└── src/test/                 # Unit & Integration Tests
```

---

## 🎓 Key Learning Concepts

### **1. Layered Architecture**
- Industry-standard pattern for organizing code
- Used by most enterprise Java applications

### **2. Dependency Injection**
- `@Autowired` automatically provides dependencies
- Spring manages object creation (you don't use `new`)

### **3. ORM (Object-Relational Mapping)**
- Work with Java objects instead of writing SQL
- JPA/Hibernate handles translation

### **4. GraphQL vs REST**
- GraphQL: Client requests exactly what it needs
- REST: Fixed endpoints with fixed responses

### **5. Spring Boot Magic**
- Auto-configuration reduces boilerplate
- Annotations (`@Service`, `@Repository`) do the heavy lifting

---

## 🚀 What You'll Build in Milestone 1

1. ✅ **Set up Spring Boot project** with Gradle
2. ✅ **Configure PostgreSQL** with Docker
3. ✅ **Create User entity** (`User.java`)
4. ✅ **Create Repository** (`UserRepository.java`)
5. ✅ **Create Service** (`UserService.java`)
6. ✅ **Create GraphQL Controller** (`UserController.java`)
7. ✅ **Define GraphQL Schema** (`schema.graphqls`)
8. ✅ **Test with GraphiQL** (browser-based GraphQL client)

---

## 🎯 Summary

**Milestone 1 is a simple, clean, single-service architecture:**

- **Client** sends GraphQL requests
- **API Layer** receives and routes requests
- **Service Layer** applies business logic
- **Repository Layer** talks to the database
- **PostgreSQL** stores the data

Each layer has a clear purpose, making your code:
- ✅ Easy to understand
- ✅ Easy to test
- ✅ Easy to modify
- ✅ Ready to scale (add more services later)

**This is your foundation for everything else you'll build!** 🏗️

---

## Next Steps

1. ✅ Understand this architecture
2. ✅ Review the code examples
3. ✅ Start building Service-Alpha
4. ✅ Test each layer as you go

**Ready to start coding?** 💻

