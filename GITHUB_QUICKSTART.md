# 🚀 Quick GitHub Setup - Copy & Paste Commands

## Step 1: Initialize Git and Make First Commit

```bash
cd /Users/QXZ5CLS/IdeaProjects/bradJava

# Initialize git (if not already done)
git init

# Configure git (first time only - use your info)
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# Add all files
git add .

# Create first commit
git commit -m "Initial commit: Spring Boot order-service with PostgreSQL and GraphQL

- Set up order-service with Spring Boot 4.0.1
- Configured PostgreSQL database integration  
- Added GraphQL API with GraphiQL
- Implemented Spring Boot Actuator
- Set up Docker Compose
- Java 21 with Gradle 9.2.1
"
```

## Step 2: Create GitHub Repository

1. Go to: https://github.com/new
2. Repository name: `bradJava`
3. Description: `Enterprise Microservices Platform - Spring Boot, GraphQL, Kafka, K8s`
4. Choose Public or Private
5. **DO NOT** check: Add README, .gitignore, or license
6. Click "Create repository"

## Step 3: Connect to GitHub

**Replace `YOUR_USERNAME` with your actual GitHub username:**

```bash
# Add GitHub remote
git remote add origin https://github.com/YOUR_USERNAME/bradJava.git

# Push to GitHub
git branch -M main
git push -u origin main
```

### 🔑 Authentication with Personal Access Token (PAT)

**When prompted for password, you MUST use a Personal Access Token (NOT your GitHub password):**

#### Create a new token:
1. Go to: https://github.com/settings/tokens
2. Click **"Generate new token"** → **"Generate new token (classic)"**
3. Name: `bradJava-dev`
4. Expiration: Choose your preference (recommend 90 days or No expiration for learning)
5. **IMPORTANT:** Check the **`repo`** checkbox (gives full control of repositories)
6. Scroll down and click **"Generate token"**
7. **COPY THE TOKEN IMMEDIATELY** - you won't see it again!

#### When pushing:
- **Username:** `YOUR_USERNAME`
- **Password:** Paste your token (it won't show while typing - this is normal)

### 🔐 Alternative: Cache your credentials (recommended)

```bash
# Store credentials so you don't need to enter them every time
git config --global credential.helper osxkeychain

# Now push - you'll be prompted once, then it's saved
git push -u origin main
```

## ✅ Verify

Open in browser:
```
https://github.com/YOUR_USERNAME/bradJava
```

You should see all your files! 🎉

---

## 📋 Daily Git Commands

```bash
# Check what changed
git status

# Add and commit changes
git add .
git commit -m "Add Order entity and repository"

# Push to GitHub
git push

# Pull latest from GitHub
git pull
```

---

## 🔧 Troubleshooting

### If you get "remote origin already exists"
```bash
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/bradJava.git
```

### If you need to undo last commit
```bash
git reset --soft HEAD~1   # Keeps your changes
```

---

See `docs/GITHUB_SETUP.md` for complete guide!

