# 🔧 JAVA VERSION FIX - Quick Guide

## ❌ The Problem

You got this error:
```
Dependency requires at least JVM runtime version 17. This build uses a Java 11 JVM.
```

**Root Cause:** Gradle daemons were running with an old Java 11 version, even though you have Java 21 installed.

---

## ✅ The Solution (Already Applied)

I've fixed this for you by:

### 1. **Stopped All Gradle Daemons**
```bash
./gradlew --stop
```
This killed any old daemons running with Java 11.

### 2. **Created `gradle.properties` Files**

**Root level** (`/bradJava/gradle.properties`):
```properties
org.gradle.jvmargs=-Xmx2048m -XX:MaxMetaspaceSize=512m
org.gradle.parallel=true
org.gradle.caching=true
org.gradle.java.home=/Users/QXZ5CLS/Library/Java/JavaVirtualMachines/azul-21.0.5/Contents/Home
```

**Order-service level** (`/order-service/gradle.properties`):
```properties
org.gradle.jvmargs=-Xmx1024m
org.gradle.java.home=/Users/QXZ5CLS/Library/Java/JavaVirtualMachines/azul-21.0.5/Contents/Home
```

These files **permanently configure Gradle to use Java 21**.

---

## 🚀 How to Run Your Spring Boot App Now

### **Method 1: Using Gradle (Command Line)**

```bash
# 1. Navigate to order-service
cd /Users/QXZ5CLS/IdeaProjects/bradJava/order-service

# 2. Run Spring Boot
./gradlew bootRun
```

### **Method 2: Using IntelliJ IDEA** ⭐ **RECOMMENDED**

1. **Open IntelliJ IDEA**
2. **Open Project:** `/Users/QXZ5CLS/IdeaProjects/bradJava`
3. **Navigate to:** `order-service/src/main/java/com/orderservice/orderservice/OrderServiceApplication.java`
4. **Right-click** on the file
5. **Select:** "Run 'OrderServiceApplication'"

**IntelliJ will automatically use the correct Java version!**

### **Method 3: Build First, Then Run**

```bash
cd /Users/QXZ5CLS/IdeaProjects/bradJava/order-service

# Build the project
./gradlew clean build

# If build succeeds, run it
./gradlew bootRun
```

---

## 🐛 If You Still Get Java Version Errors

### **Option 1: Verify JAVA_HOME**

```bash
# Check current Java version
java -version

# Should show: openjdk version "21.0.5"

# Check JAVA_HOME
echo $JAVA_HOME

# Should show: /Users/QXZ5CLS/Library/Java/JavaVirtualMachines/azul-21.0.5/Contents/Home
```

If `JAVA_HOME` is not set, add to your `~/.zshrc`:

```bash
echo 'export JAVA_HOME=/Users/QXZ5CLS/Library/Java/JavaVirtualMachines/azul-21.0.5/Contents/Home' >> ~/.zshrc
source ~/.zshrc
```

### **Option 2: Force Gradle to Use Java 21**

```bash
export JAVA_HOME=/Users/QXZ5CLS/Library/Java/JavaVirtualMachines/azul-21.0.5/Contents/Home
cd /Users/QXZ5CLS/IdeaProjects/bradJava/order-service
./gradlew bootRun
```

### **Option 3: IntelliJ Java Configuration**

1. **File → Project Structure** (or `Cmd + ;`)
2. **Project Settings → Project**
3. **Set SDK:** Select Java 21 (Azul Zulu 21.0.5)
4. **Set Language Level:** 21 - Unnamed classes and instance main methods
5. **Click OK**

---

## 📊 Verify Everything is Working

### **Step 1: Check Gradle Version**

```bash
cd /Users/QXZ5CLS/IdeaProjects/bradJava
./gradlew -version
```

**Expected output:**
```
Gradle 8.13
...
Launcher JVM:  21.0.5 (Azul Systems, Inc. 21.0.5+11-LTS)
Daemon JVM:    /Users/QXZ5CLS/Library/Java/JavaVirtualMachines/azul-21.0.5/Contents/Home
```

### **Step 2: Build the Project**

```bash
cd /Users/QXZ5CLS/IdeaProjects/bradJava/order-service
./gradlew clean build
```

**Expected:** `BUILD SUCCESSFUL`

### **Step 3: Run Spring Boot**

```bash
./gradlew bootRun
```

**Expected:** See the Spring Boot banner and "Started OrderServiceApplication in X seconds"

---

## 🎯 Quick Commands Summary

```bash
# Stop all Gradle daemons (if needed)
./gradlew --stop

# Check Java version
java -version

# Check Gradle Java version
./gradlew -version

# Build order-service
cd /Users/QXZ5CLS/IdeaProjects/bradJava/order-service
./gradlew clean build

# Run Spring Boot
./gradlew bootRun

# Run tests
./gradlew test

# Run with specific Java version
export JAVA_HOME=/Users/QXZ5CLS/Library/Java/JavaVirtualMachines/azul-21.0.5/Contents/Home
./gradlew bootRun
```

---

## 📁 Files I Created

1. ✅ `/bradJava/gradle.properties` - Root Gradle configuration
2. ✅ `/bradJava/order-service/gradle.properties` - Service-specific configuration
3. ✅ This troubleshooting guide

---

## ✅ What Should Work Now

- ✅ Gradle uses Java 21 automatically
- ✅ Spring Boot 4.0.1 can run (requires Java 17+)
- ✅ Build commands work without errors
- ✅ Tests run successfully
- ✅ Application starts on port 8080

---

## 🆘 Still Having Issues?

### **Error: "Could not resolve dependencies"**

**Cause:** VPN is slowing down downloads

**Solution:** Wait for dependencies to download, or try:
```bash
./gradlew build --refresh-dependencies --no-daemon
```

### **Error: "Port 8080 already in use"**

**Cause:** Spring Boot already running or another app using port 8080

**Solution:** 
```bash
# Find process using port 8080
lsof -i :8080

# Kill it (replace PID with actual process ID)
kill -9 <PID>

# Or change port in application.yml:
server:
  port: 8081
```

### **Error: "Could not connect to database"**

**Cause:** PostgreSQL not running

**Solution:**
```bash
cd /Users/QXZ5CLS/IdeaProjects/bradJava
docker-compose up -d postgres
```

---

## 🎉 Success Checklist

Once you run `./gradlew bootRun`, verify:

- [ ] No Java version errors
- [ ] Build completes successfully
- [ ] Spring Boot banner appears
- [ ] Message: "Started OrderServiceApplication in X seconds"
- [ ] Can access: http://localhost:8080/actuator/health
- [ ] Can access: http://localhost:8080/graphiql

**If all checked, you're ready to build features!** 🚀

---

## 📚 Next Steps

Now that Java version is fixed:

1. **Run Spring Boot** (`./gradlew bootRun` or via IntelliJ)
2. **Test endpoints** (health check, GraphiQL)
3. **Start building features** (Order entity, GraphQL schema, etc.)

Refer to `SUCCESS_CONFIRMATION.md` for next steps!

---

**Problem solved! Your Spring Boot app should now run with Java 21.** ✅

