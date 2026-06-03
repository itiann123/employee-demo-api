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

## Docker

### Build the image

```bash
docker build -t employee-api .
```

### Run the container

```bash
docker run -p 8080:8080 employee-api
```

The API will be available at **http://localhost:8080**.

## Tech Stack

- Spring Boot 4.0.6
- Spring Data JPA
- H2 In-Memory Database
- Jakarta Validation
- Lombok
- JUnit 5 + Mockito (testing)

