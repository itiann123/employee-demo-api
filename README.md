# Employee Management API

A Spring Boot REST API for managing employees, using an H2 in-memory database.

## Prerequisites

- **Java 21+**
- **Maven 3.9+** (or use the included Maven wrapper)

## Running the Application

```bash
./mvnw spring-boot:run
```

The application starts on **http://localhost:8080**.

## Running Tests

```bash
./mvnw test
```

## API Endpoints

### Create Employee

```
POST /api/v1/employees
Content-Type: application/json
```

**Request Body:**

```json
{
  "title": "Mr",
  "firstName": "John",
  "surname": "Doe",
  "dob": "1990-05-15",
  "gender": "MALE",
  "email": "john.doe@example.com",
  "address": "123 Main Street, Cape Town"
}
```

**Response:** `201 Created`

```json
{
  "employeeNo": "generated-uuid",
  "title": "Mr",
  "firstName": "John",
  "surname": "Doe",
  "dob": "1990-05-15",
  "gender": "MALE",
  "email": "john.doe@example.com",
  "address": "123 Main Street, Cape Town"
}
```

### Gender Enum Values

`MALE`, `FEMALE`, `OTHER`, `NOT_SPECIFIED`

## H2 Database Console

While the application is running, you can access the H2 web console:

- **URL:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:mem:employeedb`
- **Username:** `sa`
- **Password:** *(empty)*

## Docker (Containerization)

### Prerequisites

- [Docker](https://docs.docker.com/get-docker/) installed and running on your machine
- On **macOS**, if you are not using Docker Desktop, you can use [Colima](https://github.com/abiosoft/colima) as a lightweight Docker runtime:

```bash
brew install colima docker
colima start
```

Colima provides a Linux VM to run containers on macOS without Docker Desktop.

### Build the Docker image

From the project root directory:

```bash
docker build -t employee-api .
```

This uses a multi-stage build:
1. **Stage 1** — Compiles the application using Maven + JDK 25
2. **Stage 2** — Runs the JAR in a lightweight JRE 25 image

### Run the container locally

```bash
docker run -p 8080:8080 employee-api
```

The API will be available at **http://localhost:8080**.

### Verify it's running

```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Mr",
    "firstName": "John",
    "surname": "Doe",
    "dob": "1990-05-15",
    "gender": "MALE",
    "email": "john.doe@example.com",
    "address": "123 Main Street, Cape Town"
  }'
```

### Access H2 Console from container

The H2 console is accessible at **http://localhost:8080/h2-console** with:
- **JDBC URL:** `jdbc:h2:mem:employeedb`
- **Username:** `sa`
- **Password:** *(empty)*

### Stop the container

```bash
docker ps                  # find the container ID
docker stop <container-id>
```

### Run in detached mode (background)

```bash
docker run -d -p 8080:8080 --name employee-api employee-api
```

To view logs:

```bash
docker logs -f employee-api
```

### Troubleshooting: Postman / localhost not working

If `http://localhost:8080` does not work in Postman (common when using Colima or certain Docker setups on macOS), use the loopback IP instead:

```
http://127.0.0.1:8080/api/v1/employees
```

## Tech Stack

- Spring Boot 4.0.6
- Spring Data JPA
- H2 In-Memory Database
- Jakarta Validation
- Lombok
- JUnit 5 + Mockito (testing)

