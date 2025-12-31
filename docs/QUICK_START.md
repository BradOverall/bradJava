# Quick Start Commands

## Start Everything

```bash
# 1. Start PostgreSQL
cd /Users/QXZ5CLS/IdeaProjects/bradJava
docker-compose up -d postgres

# 2. Run Spring Boot
cd order-service
./gradlew bootRun

# 3. Test it's working
curl http://localhost:8080/actuator/health
```

## Run Tests

```bash
cd /Users/QXZ5CLS/IdeaProjects/bradJava/order-service
./gradlew test
```

## Access Endpoints

- **Health Check:** http://localhost:8080/actuator/health
- **GraphiQL UI:** http://localhost:8080/graphiql
- **Metrics:** http://localhost:8080/actuator/metrics
- **Prometheus:** http://localhost:8080/actuator/prometheus

## Stop Everything

```bash
# Stop Spring Boot: Ctrl+C in terminal

# Stop PostgreSQL
cd /Users/QXZ5CLS/IdeaProjects/bradJava
docker-compose down
```

## Useful Commands

```bash
# View PostgreSQL logs
docker-compose logs -f postgres

# Check running containers
docker ps

# Restart PostgreSQL
docker-compose restart postgres

# Clean build
./gradlew clean build

# Run with specific profile
./gradlew bootRun --args='--spring.profiles.active=dev'
```

