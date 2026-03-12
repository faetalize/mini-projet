# Hospital Management Microservices - Setup Guide (Arch Linux)

This project is a simplified Hospital Management System built with Spring Boot and Spring Cloud.

## 1. Prerequisites (Arch Linux)

First, ensure you have Java 17 and Maven installed.

```bash
# Install OpenJDK 17 and Maven
sudo pacman -S jdk17-openjdk maven

# Set Java 17 as the default if you have multiple versions
sudo archlinux-java set java-17-openjdk
```

## 2. Build the Project

Navigate to the project root and build all modules:

```bash
mvn clean install -DskipTests
```

## 3. Starting the Services

You must start the services in a specific order. Open a new terminal window for each service (or use background processes).

### Step A: Infrastructure (Must be first)

1. **Config Server** (Centralized Config)
   ```bash
   cd config-server
   mvn spring-boot:run
   ```
   *Wait until you see "Started ConfigServerApplication" (usually Port 8888).*

2. **Discovery Server** (Eureka Server)
   ```bash
   cd discovery-server
   mvn spring-boot:run
   ```
   *Wait until you see "Started DiscoveryServerApplication" (usually Port 8761).*

3. **API Gateway**
   ```bash
   cd api-gateway
   mvn spring-boot:run
   ```
   *Port 8080.*

### Step B: Business Services

Now you can start the rest in any order:

4. **Patient Service** (Port 8081)
   ```bash
   cd patient-service
   mvn spring-boot:run
   ```

5. **Appointment Service** (Port 8082)
   ```bash
   cd appointment-service
   mvn spring-boot:run
   ```

6. **Medical Record Service** (Port 8083)
   ```bash
   cd medical-record-service && mvn spring-boot:run
   ```

7. **Hospital UI** (Port 8084)
   ```bash
   cd hospital-ui && mvn spring-boot:run
   ```

## 4. Verification

- **Eureka Dashboard**: [http://localhost:8761](http://localhost:8761)
- **Web Interface**: [http://localhost:8084](http://localhost:8084) (Dashboard complet)

- **API Gateway Entry Points**:
  - Patients: `GET http://localhost:8080/api/patients`
  - Appointments: `GET http://localhost:8080/api/appointments`
  - Records: `GET http://localhost:8080/api/medical-records`

## 5. Resilience Testing
If you stop the `patient-service` and try to create an appointment, the `appointment-service` will trigger its **Circuit Breaker** and return a response in "degraded mode" (Patient: Unavailable) instead of crashing.
