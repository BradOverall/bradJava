# 📖 Step 1: Understanding Gradle Monorepo Structure

Welcome! This guide explains the foundation we're building.

---

## What Did We Just Create?

We created the **skeleton** of a Gradle monorepo. No code yet - just the structure!

---

## File-by-File Explanation

### 1. `build.gradle.kts` - The Root Build File

```kotlin
plugins {
    id("java")    // Tells Gradle: "This project uses Java"
}

allprojects {
    group = "com.bradjava"        // Like a company name for your code
    version = "0.1.0-SNAPSHOT"    // Current version number
    
    repositories {
        mavenCentral()             // Where to download Java libraries
    }
}
```

**What does this do?**
- Declares this is a Java project
- Sets organization name (`com.bradjava`)
- Sets version (`0.1.0-SNAPSHOT` means "in development")
- Tells Gradle to download libraries from Maven Central (like npm for Java)

**Think of it as:** The "master settings" for your entire project.

---

### 2. `settings.gradle.kts` - The Module Registry

```kotlin
rootProject.name = "bradJava"

// Modules will be listed here:
// include("module-name")
```

**What does this do?**
- Names your project: `bradJava`
- Lists all modules (none yet!)
- When we add modules, we'll add them here with `include("module-name")`

**Think of it as:** The table of contents for your monorepo.

---

### 3. `gradlew` and `gradlew.bat` - Gradle Wrapper

These are scripts that download and run Gradle for you.

**On Mac/Linux:** `./gradlew`  
**On Windows:** `gradlew.bat`

**Think of it as:** A "portable Gradle" that ensures everyone uses the same version.

---

### 4. `gradle/` folder

Contains Gradle wrapper configuration. **Don't touch this!** It's auto-managed.

---

## Key Concepts to Understand

### What is a Module?

A **module** is a self-contained piece of your project. For example:
- `hello-world` - A simple module to learn basics
- `user-service` - A module for user management
- `product-service` - A module for products

**In our monorepo, each module:**
- Has its own folder
- Has its own `build.gradle.kts`
- Can depend on other modules
- Can be built independently

### Why Start Empty?

We're learning **incrementally**:
1. ✅ First: Understand the structure (you are here!)
2. Next: Add one simple module
3. Then: Learn how modules work together
4. Finally: Build real features

**No rushing!** Understanding the foundation saves time later.

---

## Let's Test It!

Run these commands to see Gradle in action:

```bash
# 1. Check Gradle version
./gradlew --version

# 2. List projects (should show just "root project 'bradJava'")
./gradlew projects

# 3. Try to build (should succeed, but build nothing since we have no code)
./gradlew build
```

---

## What You Should See

### `./gradlew --version`
```
Gradle 8.13
...
```

### `./gradlew projects`
```
Root project 'bradJava'

No sub-projects
```

This is correct! We haven't added modules yet.

### `./gradlew build`
```
BUILD SUCCESSFUL
```

Success! Even with no code, the structure is valid.

---

## Questions to Ask Yourself

Test your understanding:

1. **What is the purpose of `build.gradle.kts`?**
   - Answer: It's the root build configuration that applies to all modules

2. **What does `settings.gradle.kts` do?**
   - Answer: It lists all the modules in the monorepo

3. **Why do we use `./gradlew` instead of just `gradle`?**
   - Answer: The wrapper ensures everyone uses the same Gradle version

4. **Can we run the project now?**
   - Answer: No! We have structure but no code yet

---

## Next Steps

When you're ready, we'll:
1. **Add a simple "Hello World" module**
2. Learn how to structure a module
3. Understand Java packages and classes
4. Run your first Java program!

---

## Learning Resources

### Gradle Basics
- **Official Gradle Tutorial**: https://docs.gradle.org/current/userguide/getting_started.html
- **Baeldung Gradle Guide**: https://www.baeldung.com/gradle

### Monorepo Concepts
- **Martin Fowler - Monorepo**: https://martinfowler.com/bliki/Monorepo.html

### Java Basics
- **Java Tutorial**: https://docs.oracle.com/javase/tutorial/

---

**Take your time!** Make sure you understand this structure before moving on.

When you're comfortable, say: **"I understand the structure, let's add a module!"**

