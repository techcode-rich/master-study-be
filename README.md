# Spring Cloud Microservices Demo

This project demonstrates a production-ready microservices architecture using Spring Cloud components and Azure AD authentication.

## 🏗️ Architecture

- **Config Server** (Port `:8888`): Centralized configuration management backed by a local Git repository.
- **Eureka Server** (Port `:8761`): Service registry for service discovery.
- **API Gateway** (Port `:8080`): Single entry point with routing, load balancing, and cross-cutting concerns.
- **User Service** (Port `:8081`): RESTful service for user management secured with Azure AD.

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Git (initialized in `config-repo` directory)

### 1. Initialize Configuration Repository

Before starting any service, you must initialize the Git repository for the Config Server:

```bash
cd config-repo
git init
git add .
git commit -m "Initial configuration"
cd ..
```

### 2. Configure Azure AD (Important)

For the User Service to validate tokens, update `config-repo/user-service.yml`:

1. Replace `{tenant-id}` with your Azure AD Tenant ID.
2. Commit the changes to the git repository: `cd config-repo && git commit -am "Update Azure AD config"`

### 3. Build the Project

```bash
./gradlew clean build -x test
```

### 4. Run Services (In Order)

Open 4 separate terminal windows and run the services in this specific order:

**Terminal 1: Config Server** (Wait for it to start fully)
```bash
./gradlew :config-server:bootRun
```

**Terminal 2: Eureka Server**
```bash
./gradlew :eureka-server:bootRun
```

**Terminal 3: User Service**
```bash
./gradlew :user-service:bootRun
```

**Terminal 4: API Gateway**
```bash
./gradlew :api-gateway:bootRun
```

## 🧪 Verification

### 1. Check Service Registry
- Open [http://localhost:8761](http://localhost:8761)
- Verify that `USER-SERVICE` and `API-GATEWAY` are registered.

### 2. Test Public Endpoints
- **Health Check**: [http://localhost:8080/api/users/health](http://localhost:8080/api/users/health) (Routed via Gateway)
- **Swagger UI**: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)

### 3. Test Protected Endpoints (Requires Token)
Get a valid JWT Access Token from Azure AD and run:

```bash
# Get all users
curl -H "Authorization: Bearer <YOUR_TOKEN>" http://localhost:8080/api/users

# Create user
curl -X POST http://localhost:8080/api/users \
  -H "Authorization: Bearer <YOUR_TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "newuser",
    "email": "user@example.com",
    "firstName": "New",
    "lastName": "User",
    "role": "USER"
  }'
```

## 📂 Project Structure

- `api-gateway`: Spring Cloud Gateway implementation
- `config-repo`: Configuration files (YAML) for all services
- `config-server`: Spring Cloud Config Server
- `eureka-server`: Netflix Eureka Server
- `user-service`: Resource Server with Azure AD integration
