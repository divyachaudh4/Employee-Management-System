# Employee Management System

A secure and scalable Employee Management REST API built with **Spring Boot**, **Spring Security**, **JWT Authentication**, **Spring Data JPA**, and **MySQL**.

The application provides secure authentication using JSON Web Tokens (JWT) and enables authenticated users to perform employee management operations through RESTful APIs. It follows a layered architecture with clear separation of concerns and demonstrates industry-standard backend development practices.

---

## Features

### Authentication

- User Registration
- User Authentication
- BCrypt Password Encryption
- JWT Token Generation & Validation
- Secure API Access using Spring Security

### Employee Management

- Create Employee
- Retrieve Employee by ID
- Retrieve All Employees
- Update Employee Information
- Delete Employee

### Additional Capabilities

- Pagination
- Sorting
- DTO-Based Request & Response Models
- Bean Validation
- Layered Architecture
- RESTful API Design

---

## Technology Stack

| Layer | Technology |
|--------|------------|
| Language | Java 17 |
| Framework | Spring Boot |
| Security | Spring Security, JWT |
| Persistence | Spring Data JPA (Hibernate) |
| Database | MySQL |
| Build Tool | Maven |
| API Testing | Postman |
| Version Control | Git & GitHub |

---

## Architecture

```
                Client
                   │
                   ▼
        Spring Security Filter
                   │
                   ▼
             REST Controller
                   │
                   ▼
             Service Layer
                   │
                   ▼
           Repository Layer
                   │
                   ▼
                 MySQL
```

---

## Project Structure

```
src
├── main
│   ├── java
│   │   └── com.soft
│   │       ├── config
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── repository
│   │       ├── security
│   │       └── service
│   └── resources
│       └── application.properties
└── test
```

---

## REST API

### Authentication

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/auth/register` | Register a new user |
| POST | `/auth/login` | Authenticate user and generate JWT |

### Employee Management

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/employees` | Create employee |
| GET | `/employees` | Retrieve all employees |
| GET | `/employees/{id}` | Retrieve employee by ID |
| PUT | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |

---

## Pagination

```
GET /employees?page=0&size=10
```

## Sorting

```
GET /employees?sortBy=name&direction=asc
```

---

## Security

The application uses **JWT (JSON Web Token)** for authentication.

Workflow:

1. Register a new user.
2. Login using valid credentials.
3. Receive a JWT access token.
4. Include the token in the Authorization header.
5. Access protected Employee APIs.

Example:

```
Authorization: Bearer <JWT_TOKEN>
```

---

## Getting Started

### Clone Repository

```bash
git clone https://github.com/divyachaudh4/Employee-Management-System.git
```

### Configure Database

Update the MySQL configuration inside:

```
src/main/resources/application.properties
```

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

Application URL

```
http://localhost:8080
```

---

## Testing

The application has been validated using **Postman** for:

- User Registration
- User Login
- JWT Authentication
- Employee CRUD Operations
- Pagination
- Sorting

---

## Engineering Highlights

- Secure authentication using Spring Security and JWT
- Clean layered architecture
- DTO-based API communication
- Password encryption using BCrypt
- Spring Data JPA for database access
- RESTful API design principles
- Pagination and sorting support
- Maven-based dependency management

---

## Future Improvements

- Unit Testing (JUnit & Mockito)
- Swagger / OpenAPI Documentation
- Role-Based Authorization
- Global Exception Handling
- Docker Deployment

---

## Author

Divya Chaudhari
GitHub: https://github.com/divyachaudh4
