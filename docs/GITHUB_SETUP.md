# 🔗 Connect Your Project to GitHub

## Quick Start - 5 Steps to Connect

### **Step 1: Initialize Git Repository (if not already done)**

```bash
cd /Users/QXZ5CLS/IdeaProjects/bradJava
git init
```

### **Step 2: Add All Files**

```bash
git add .
```

### **Step 3: Create Initial Commit**

```bash
git commit -m "Initial commit: Spring Boot order-service with PostgreSQL and GraphQL"
```

### **Step 4: Create GitHub Repository**

1. Go to [GitHub.com](https://github.com)
2. Click the **"+"** icon (top right) → **"New repository"**
3. Fill in:
   - **Repository name:** `bradJava` (or your preferred name)
   - **Description:** "Enterprise Microservices Platform with Spring Boot, GraphQL, Kafka, and Kubernetes"
   - **Visibility:** Choose Public or Private
   - **DO NOT** initialize with README, .gitignore, or license (we already have these)
4. Click **"Create repository"**

### **Step 5: Connect Local to GitHub**

GitHub will show you commands. Use these:

```bash
# Add remote repository (replace YOUR_USERNAME with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/bradJava.git

# Push to GitHub
git branch -M main
git push -u origin main
```

**Done! Your project is now on GitHub!** 🎉

---

## 📋 Detailed Step-by-Step Guide

### Prerequisites

**Check if Git is installed:**
```bash
git --version
```

If not installed, install it:
- **Mac:** `brew install git`
- **Download:** https://git-scm.com/downloads

---

### Method 1: Using Terminal (Recommended)

#### **1. Navigate to Your Project**

```bash
cd /Users/QXZ5CLS/IdeaProjects/bradJava
```

#### **2. Initialize Git (if needed)**

```bash
git init
```

**Expected output:**
```
Initialized empty Git repository in /Users/QXZ5CLS/IdeaProjects/bradJava/.git/
```

#### **3. Configure Git (First Time Setup)**

If you haven't configured Git before:

```bash
# Set your name
git config --global user.name "Your Name"

# Set your email (use your GitHub email)
git config --global user.email "your.email@example.com"

# Verify
git config --list
```

#### **4. Check What Will Be Committed**

```bash
git status
```

You should see all your files listed as untracked.

#### **5. Add Files to Git**

```bash
# Add all files
git add .

# Or add specific files/directories
git add order-service/
git add docs/
git add build.gradle.kts
git add settings.gradle.kts
git add docker-compose.yml
git add README.md
```

**Verify:**
```bash
git status
```

All files should now be "staged for commit" (green).

#### **6. Create Your First Commit**

```bash
git commit -m "Initial commit: Spring Boot microservices project

- Set up order-service with Spring Boot 4.0.1
- Configured PostgreSQL database integration
- Added GraphQL API with GraphiQL
- Implemented Spring Boot Actuator for monitoring
- Set up Docker Compose for local development
- Created comprehensive project documentation
- Configured Gradle multi-module structure
"
```

#### **7. Create GitHub Repository**

Go to GitHub and create a new repository:

1. **Navigate to:** https://github.com/new
2. **Repository name:** `bradJava`
3. **Description:** "Enterprise Microservices Platform - Spring Boot, GraphQL, PostgreSQL, Kafka, Kubernetes"
4. **Public or Private:** Your choice
5. **DO NOT check:**
   - ❌ Add a README file
   - ❌ Add .gitignore
   - ❌ Choose a license
6. **Click:** "Create repository"

#### **8. Connect Local Repository to GitHub**

GitHub will show you commands. Copy them, but here's what they'll look like:

```bash
# Add remote (replace YOUR_USERNAME)
git remote add origin https://github.com/YOUR_USERNAME/bradJava.git

# Verify remote was added
git remote -v

# Push to GitHub
git branch -M main
git push -u origin main
```

**Enter your GitHub credentials when prompted.**

#### **9. Verify on GitHub**

Open your browser and go to:
```
https://github.com/YOUR_USERNAME/bradJava
```

You should see all your files! 🎉

---

### Method 2: Using IntelliJ IDEA (GUI Method)

#### **1. Enable Version Control**

1. **VCS → Enable Version Control Integration**
2. Select **"Git"**
3. Click **OK**

#### **2. Add Files to Git**

1. **Right-click** on project root (`bradJava`)
2. **Git → Add**
3. All files will be staged

#### **3. Commit Files**

1. **VCS → Commit** (or `Cmd+K` on Mac)
2. **Check all files** you want to commit
3. **Commit message:**
   ```
   Initial commit: Spring Boot order-service setup
   
   - Spring Boot 4.0.1 with Java 21
   - PostgreSQL integration
   - GraphQL API
   - Docker Compose configuration
   ```
4. Click **"Commit"** (or "Commit and Push" if you want to push immediately)

#### **4. Create GitHub Repository**

1. Go to https://github.com/new
2. Create repository as described in Method 1, Step 7

#### **5. Share Project on GitHub**

1. **VCS → Share Project on GitHub**
2. Enter repository name: `bradJava`
3. Enter description
4. Click **"Share"**

IntelliJ will automatically push your code to GitHub!

---

## 📝 Important Files to Commit

### ✅ **Should Commit** (These are in your project)

```
✅ src/                          # Source code
✅ docs/                         # Documentation
✅ build.gradle.kts             # Build configuration
✅ settings.gradle.kts          # Multi-module config
✅ gradle.properties            # Gradle settings
✅ docker-compose.yml           # Docker setup
✅ README.md                    # Project README
✅ .gitignore                   # Git ignore rules
✅ gradlew, gradlew.bat         # Gradle wrapper scripts
✅ gradle/wrapper/              # Gradle wrapper JAR
```

### ❌ **Should NOT Commit** (Already in .gitignore)

```
❌ .gradle/                     # Gradle cache
❌ build/                       # Build output
❌ .idea/                       # IntelliJ settings
❌ *.class                      # Compiled classes
❌ *.log                        # Log files
❌ .DS_Store                    # Mac system files
```

---

## 🔐 Authentication Options

### Option 1: HTTPS (Easier for Beginners)

**When you push:**
```bash
git push -u origin main
```

**GitHub will ask for:**
- Username: `your-github-username`
- Password: **Personal Access Token** (NOT your GitHub password)

**Create Personal Access Token:**
1. Go to: https://github.com/settings/tokens
2. Click **"Generate new token (classic)"**
3. Select scopes: ✅ `repo` (full control)
4. Click **"Generate token"**
5. **Copy the token** (you won't see it again!)
6. Use this token as your password when pushing

### Option 2: SSH (More Secure, No Password Needed)

**1. Generate SSH Key:**
```bash
ssh-keygen -t ed25519 -C "your.email@example.com"
```

Press Enter to accept defaults.

**2. Add SSH Key to GitHub:**
```bash
# Copy your public key
cat ~/.ssh/id_ed25519.pub | pbcopy
```

1. Go to: https://github.com/settings/keys
2. Click **"New SSH key"**
3. Paste your key
4. Click **"Add SSH key"**

**3. Use SSH URL:**
```bash
git remote add origin git@github.com:YOUR_USERNAME/bradJava.git
git push -u origin main
```

No password needed! 🔒

---

## 📊 Your .gitignore File

Your project already has a `.gitignore` file. Here's what should be in it for a Java/Gradle project:

```gitignore
# Gradle
.gradle/
build/
!gradle/wrapper/gradle-wrapper.jar

# IntelliJ IDEA
.idea/
*.iml
*.iws
*.ipr
out/

# Eclipse
.classpath
.project
.settings/

# VS Code
.vscode/

# macOS
.DS_Store

# Logs
*.log

# Temporary files
*.tmp
*.bak
*.swp
*~

# Application specific
application-local.yml
application-secret.yml
```

---

## 🚀 Common Git Commands You'll Use

### Daily Workflow

```bash
# Check status (what's changed)
git status

# Add files to stage
git add .                        # Add all changes
git add order-service/           # Add specific directory
git add application.yml          # Add specific file

# Commit changes
git commit -m "Add Order entity and repository"

# Push to GitHub
git push

# Pull latest changes from GitHub
git pull

# See commit history
git log --oneline

# See what changed
git diff
```

### Branch Management

```bash
# Create new branch
git checkout -b feature/add-graphql-queries

# Switch branches
git checkout main

# List branches
git branch

# Merge branch
git checkout main
git merge feature/add-graphql-queries

# Delete branch
git branch -d feature/add-graphql-queries
```

### Undo Changes

```bash
# Undo changes to a file (before commit)
git checkout -- application.yml

# Undo last commit (keep changes)
git reset --soft HEAD~1

# Undo last commit (discard changes)
git reset --hard HEAD~1
```

---

## 📁 Recommended GitHub Repository Structure

Once on GitHub, your repository will look like:

```
github.com/YOUR_USERNAME/bradJava/
├── 📁 .github/
│   └── workflows/              # GitHub Actions (CI/CD) - Add in Milestone 7
├── 📁 docs/
│   ├── PROJECT_PLAN.md         ✅ Already have
│   ├── SUCCESS_CONFIRMATION.md ✅ Already have
│   └── API_DOCUMENTATION.md    ⏳ Add later
├── 📁 order-service/           ✅ Already have
├── 📁 infrastructure/          ⏳ Add in Milestone 4
├── docker-compose.yml          ✅ Already have
├── build.gradle.kts            ✅ Already have
├── settings.gradle.kts         ✅ Already have
├── README.md                   ✅ Already have
├── LICENSE                     ⏳ Optional
└── .gitignore                  ✅ Already have
```

---

## 📖 Update Your README.md

Before pushing, update your `README.md` with project info:

```markdown
# BradJava - Enterprise Microservices Platform

A production-ready microservices platform built with Spring Boot, GraphQL, PostgreSQL, Kafka, and Kubernetes.

## 🚀 Features

- **GraphQL API** with GraphiQL playground
- **PostgreSQL** database integration
- **Spring Boot 4.0.1** with Java 21
- **Docker** containerization
- **Spring Boot Actuator** for monitoring
- **Prometheus** metrics ready
- **Multi-module Gradle** structure

## 🛠️ Tech Stack

- **Backend:** Spring Boot 4.0.1, Java 21
- **API:** GraphQL (Spring for GraphQL)
- **Database:** PostgreSQL 16
- **Monitoring:** Spring Boot Actuator, Prometheus
- **Containerization:** Docker, Docker Compose
- **Build:** Gradle 9.2.1

## 🏃‍♂️ Quick Start

### Prerequisites
- Java 21
- Docker & Docker Compose
- Gradle 9.2.1+

### Run Locally

1. **Start PostgreSQL:**
   ```bash
   docker-compose up -d postgres
   ```

2. **Run the application:**
   ```bash
   cd order-service
   ./gradlew bootRun
   ```

3. **Access endpoints:**
   - GraphiQL: http://localhost:8080/graphiql
   - Health: http://localhost:8080/actuator/health
   - Metrics: http://localhost:8080/actuator/metrics

## 📊 Project Status

Currently in **Milestone 1** - Foundation Service (MVP)

See [PROJECT_PLAN.md](docs/PROJECT_PLAN.md) for detailed roadmap.

## 📚 Documentation

- [Project Plan](docs/PROJECT_PLAN.md) - Complete roadmap
- [Quick Start Guide](docs/QUICK_START.md)
- [Success Confirmation](docs/SUCCESS_CONFIRMATION.md)

## 🗺️ Roadmap

- [x] Milestone 1: Foundation Service with GraphQL + PostgreSQL
- [ ] Milestone 2: Observability & Monitoring
- [ ] Milestone 3: Kubernetes Deployment
- [ ] Milestone 4: Infrastructure as Code
- [ ] Milestone 5: Second Service + Kafka
- [ ] Milestone 6: Configuration Management
- [ ] Milestone 7: Production Readiness

## 📝 License

MIT License (or your choice)

## 👤 Author

Your Name - [@your-github-username](https://github.com/your-github-username)
```

---

## 🎯 After Connecting to GitHub

### Recommended Next Steps:

#### 1. **Add Repository Topics** (on GitHub)
Click "Add topics" and add:
- `spring-boot`
- `graphql`
- `postgresql`
- `microservices`
- `java`
- `docker`
- `kubernetes`
- `kafka`

#### 2. **Enable GitHub Actions** (Milestone 7)
Create `.github/workflows/ci.yml` for automated testing.

#### 3. **Add Branch Protection**
Settings → Branches → Add rule for `main`:
- ✅ Require pull request reviews
- ✅ Require status checks to pass
- ✅ Require branches to be up to date

#### 4. **Create Development Branch**
```bash
git checkout -b develop
git push -u origin develop
```

Work on features in `develop`, merge to `main` when stable.

---

## 🐛 Troubleshooting

### Problem: "Permission denied (publickey)"

**Solution:** Set up SSH key or use HTTPS with Personal Access Token.

### Problem: "fatal: remote origin already exists"

**Solution:**
```bash
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/bradJava.git
```

### Problem: "Updates were rejected"

**Solution:**
```bash
git pull origin main --rebase
git push -u origin main
```

### Problem: Accidentally committed secrets

**Solution:**
1. Remove from history:
   ```bash
   git filter-branch --force --index-filter \
     "git rm --cached --ignore-unmatch path/to/secret-file" \
     --prune-empty --tag-name-filter cat -- --all
   ```
2. Rotate the compromised secrets immediately!
3. Add file to `.gitignore`

---

## ✅ Verification Checklist

After connecting to GitHub, verify:

- [ ] Repository is visible on GitHub
- [ ] All files are present
- [ ] README.md displays correctly
- [ ] `.gitignore` is working (no build/ or .idea/ on GitHub)
- [ ] You can clone the repository elsewhere
- [ ] You can push new commits
- [ ] Documentation files (docs/) are visible

---

## 🎓 Git Best Practices

### Commit Messages
```bash
# Good ✅
git commit -m "Add Order entity with JPA annotations"
git commit -m "Fix: PostgreSQL connection pool timeout"
git commit -m "Docs: Update API documentation"

# Bad ❌
git commit -m "fixed stuff"
git commit -m "asdf"
git commit -m "Update"
```

### Commit Often
- Commit after each logical change
- Don't wait until end of day
- Small commits are easier to review and revert

### Branch Naming
```bash
feature/add-order-entity
bugfix/fix-database-connection
hotfix/security-vulnerability
docs/update-readme
```

---

## 📚 Resources

- **Git Documentation:** https://git-scm.com/doc
- **GitHub Guides:** https://guides.github.com/
- **GitHub CLI:** https://cli.github.com/ (alternative to web)
- **Git Cheat Sheet:** https://education.github.com/git-cheat-sheet-education.pdf

---

## 🎉 You're Done!

Your project is now on GitHub! You can:

✅ Share it with others  
✅ Collaborate with team members  
✅ Track changes and history  
✅ Set up CI/CD pipelines (Milestone 7)  
✅ Add GitHub Actions  
✅ Enable project management features  

**Ready to continue building? Your code is safely backed up on GitHub!** 🚀

---

**Need help? Just ask!**
- "How do I create a new branch?"
- "How do I undo my last commit?"
- "How do I set up SSH authentication?"
- "Show me how to use GitHub Actions"

