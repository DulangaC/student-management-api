# Student Management API

A REST API for maintaining student records, courses and enrollments using Spring Boot and MySQL.

## Features

- Student and course CRUD
- Student search by name or email, pagination and sorting
- Course enrollment and withdrawal
- Request validation, unique email and course code constraints
- OpenAPI documentation and integration test examples

## Stack

Java 17, Spring Boot, Spring Data JPA, MySQL, Maven, Swagger UI.

## Local setup

1. Install JDK 17+, Maven and MySQL 8.
2. Run `database/setup.sql` in MySQL Workbench.
3. Set database credentials in PowerShell:

```powershell
$env:DB_USER = "root"
$env:DB_PASSWORD = "your-local-password"
mvn spring-boot:run
```

The application creates its tables on startup. Optionally run `database/sample-data.sql` once after startup to insert fictional records.

Open http://localhost:8080/swagger-ui/index.html to explore the API. OpenAPI JSON is at `/v3/api-docs`.

## Endpoints

| Method | Path | Purpose |
|---|---|---|
| GET | /api/students?q=amaya&page=0&size=20&sort=name,asc | Search students |
| POST | /api/students | Create student |
| GET, PUT, DELETE | /api/students/{id} | Read, update or delete |
| GET, POST | /api/courses | List or create courses |
| GET, PUT, DELETE | /api/courses/{id} | Read, update or delete |
| PUT | /api/students/{id}/courses/{courseId} | Enroll |
| DELETE | /api/students/{id}/courses/{courseId} | Withdraw |

Student request: `{"name":"Amaya Perera","email":"amaya@example.com"}`

Course request: `{"code":"CS101","title":"Programming Fundamentals"}`

Responses include 201 for creation, 204 for deletion, 400 for invalid input, 404 for missing records and 409 for conflicts. Courses with enrolled students cannot be deleted until enrollments are removed.

## Structure

Controllers handle HTTP requests; services implement business rules; repositories access the database; models define persistence and DTOs validate input.

## Tests

Run `mvn test` to execute the included H2-backed integration tests. Test MySQL separately using Swagger UI. Build and runtime verification are pending.

## Limitations

Local learning project without authentication or authorization. Hibernate schema updates are intended for development, not production migrations. Do not expose this API publicly with real student data.
