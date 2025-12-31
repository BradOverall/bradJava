# Gradle Quick Reference

## What is Gradle?

Gradle is your **build automation tool** - it compiles code, manages dependencies, runs tests, and packages your application.

---

## Essential Commands

### Basic Commands

```bash
# Show Gradle version
./gradlew --version

# List all projects/modules
./gradlew projects

# List all available tasks
./gradlew tasks

# Build everything
./gradlew build

# Clean (delete) build artifacts
./gradlew clean

# Clean and build fresh
./gradlew clean build
```

### Running Specific Tasks

```bash
# Compile Java code only
./gradlew compileJava

# Run tests
./gradlew test

# Build without running tests (faster)
./gradlew build -x test

# Run a specific module's task
./gradlew :module-name:build
```

### Debugging & Info

```bash
# Show detailed output
./gradlew build --info

# Show debug output (very verbose)
./gradlew build --debug

# Show stacktrace on errors
./gradlew build --stacktrace

# Stop all Gradle daemons (if stuck)
./gradlew --stop
```

---

## Understanding Gradle Files

### `build.gradle.kts` (Root)
- Main build configuration
- Applies to all modules
- Defines plugins, dependencies, tasks

### `settings.gradle.kts`
- Defines project structure
- Lists all modules with `include()`
- Sets project name

### `gradle.properties` (optional)
- Configuration properties
- JVM settings
- Build optimization flags

### `gradlew` / `gradlew.bat`
- Gradle wrapper scripts
- Ensures everyone uses same Gradle version
- No need to install Gradle separately

---

## How Gradle Finds Dependencies

```
Your Project
     ↓
build.gradle.kts
     ↓
dependencies { ... }
     ↓
Maven Central Repository
     ↓
Downloads .jar files
     ↓
Stores in ~/.gradle/caches/
     ↓
Makes available to your code
```

---

## Gradle File Structure Explained

```kotlin
plugins {
    id("java")              // Add Java support
    id("application")       // Add application plugin (for main classes)
}

repositories {
    mavenCentral()          // Where to find libraries
}

dependencies {
    // Format: implementation("group:artifact:version")
    implementation("org.springframework.boot:spring-boot-starter-web:3.2.1")
    testImplementation("junit:junit:5.9.3")
}

tasks.test {
    useJUnitPlatform()      // Use JUnit 5 for tests
}
```

---

## Common Dependency Configurations

| Configuration | When to Use | Example |
|---------------|-------------|---------|
| `implementation` | Runtime + compile time | Regular dependencies |
| `api` | Exposes to other modules | Shared libraries |
| `runtimeOnly` | Only needed at runtime | Database drivers |
| `testImplementation` | Only for tests | JUnit, Mockito |
| `compileOnly` | Compile only (not packaged) | Lombok |
| `annotationProcessor` | Annotation processing | Lombok, MapStruct |

---

## Gradle Daemon

**What is it?**
- Background process that speeds up builds
- Starts automatically when you run `./gradlew`
- Caches project information

**Managing it:**
```bash
# Stop all daemons
./gradlew --stop

# Check daemon status
./gradlew --status

# Run without daemon (slow)
./gradlew build --no-daemon
```

---

## Build Lifecycle Phases

1. **Initialization** - Read `settings.gradle.kts`, identify projects
2. **Configuration** - Read `build.gradle.kts`, configure tasks
3. **Execution** - Run the tasks you requested

---

## Troubleshooting

### Build Fails
```bash
# Clean and rebuild
./gradlew clean build

# With stacktrace
./gradlew build --stacktrace

# With full debug info
./gradlew build --debug
```

### Dependency Issues
```bash
# Show dependency tree
./gradlew dependencies

# Refresh dependencies (re-download)
./gradlew build --refresh-dependencies
```

### Gradle Stuck
```bash
# Stop all daemons
./gradlew --stop

# Delete cache (nuclear option)
rm -rf ~/.gradle/caches/
./gradlew build
```

---

## Performance Tips

### Speed Up Builds

Add to `gradle.properties`:
```properties
# Parallel builds
org.gradle.parallel=true

# Gradle daemon
org.gradle.daemon=true

# Configure heap size
org.gradle.jvmargs=-Xmx2048m -XX:MaxMetaspaceSize=512m

# Enable build cache
org.gradle.caching=true
```

---

## Learning Resources

### Official Docs
- **Getting Started**: https://docs.gradle.org/current/userguide/getting_started.html
- **Kotlin DSL**: https://docs.gradle.org/current/userguide/kotlin_dsl.html

### Tutorials
- **Baeldung Gradle**: https://www.baeldung.com/gradle
- **Gradle Guides**: https://gradle.org/guides/

---

## Quick Tips

1. **Always use `./gradlew`** not `gradle` (ensures version consistency)
2. **Build cache** speeds up repeated builds
3. **Daemon** is your friend (keeps JVM warm)
4. **`-x test`** skips tests for faster iteration
5. **`--info`** helps debug issues
6. **Stop daemon** if things get weird: `./gradlew --stop`

---

## For This Project

Currently, our Gradle setup is **minimal**:
- ✅ Java plugin enabled
- ✅ Maven Central repository
- ✅ No dependencies yet
- ✅ No modules yet

**As we progress**, we'll add:
- Spring Boot plugin
- Dependencies (Spring, GraphQL, PostgreSQL)
- Modules (services, shared libraries)
- Custom tasks

---

**Remember:** Gradle is just a tool to help you build Java projects. Don't be intimidated - we'll learn as we go!

