# Student Management System

## Overview

Student Management System is a Spring Boot REST API application used to manage students, addresses, and courses.

The application demonstrates:

- CRUD Operations
- DTO Pattern
- Spring Data JPA
- Hibernate ORM
- MySQL Database
- Validation
- Exception Handling
- Swagger/OpenAPI Documentation
- One-to-Many Mapping
- Many-to-Many Mapping

---

## Technologies Used

- Java 17
- Spring Boot 3.5.0
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Swagger OpenAPI

---

## Database Relationships

### Student → Address

One Student can have multiple Addresses.

```
Student 1 ---- * Address
```

### Student → Course

Many Students can enroll in multiple Courses.

```
Student * ---- * Course
```

---

## API Endpoints

### Student APIs

| Method | Endpoint |
|----------|----------|
| POST | /students |
| PUT | /students/{id} |
| GET | /students/search?name={name} |
| POST | /students/{studentId}/courses/{courseId} |
| GET | /students/{studentId}/courses |
| DELETE | /students/{studentId}/courses/{courseId} |

### Course APIs

| Method | Endpoint |
|----------|----------|
| POST | /courses |

---

## Swagger Documentation

Swagger UI:

http://localhost:8080/swagger-ui/index.html

OpenAPI JSON:

http://localhost:8080/v3/api-docs

---

## Running the Application

### Clone Repository

```bash
git clone <repository-url>
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

---

## Database Configuration

Update application.properties:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=root
```

---

## API Testing

Import the Postman Collection:

Student_Management_System.postman_collection.json

---

## Author

Yash Parate