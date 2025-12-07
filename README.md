# Spring Boot Thymeleaf Student CRUD Demo

This project is a minimal Spring Boot 4 + Thymeleaf application demonstrating a simple student registration CRUD (Create, Read, Update, Delete) with an H2 in-memory database and a dashboard grouped by address.

Quick overview
- Java: 21
- Spring Boot: 4.0.0
- Templates: Thymeleaf
- Database: H2 (in-memory)
- UI: Bootstrap 5 (CDN)

Getting started

Prerequisites
- JDK 21 installed and JAVA_HOME set.
- Maven (or use the included Maven Wrapper `mvnw.cmd` on Windows).

Install & build

From the project root:

```bash
# Windows (cmd)
cd C:\spring-boot-thymeleaf
mvnw.cmd clean package
```

Run the app

```bash
# Windows (cmd) - default port 8080
mvnw.cmd spring-boot:run

# If port 8080 is busy, run on 8081
mvnw.cmd spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

Default/home page

The application root (`/`) redirects to the dashboard at:

- http://localhost:8080/students/dashboard

Other useful URLs
- Students list: http://localhost:8080/students
- Add new student: http://localhost:8080/students/new
- H2 console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:demo`, user `sa`, empty password)

Notes
- The application uses an H2 in-memory database by default. Data will be lost on restart.
- To enable persistent storage, switch the datasource URL in `src/main/resources/application.yml` to a file-backed H2 URL or another DB.
- If you use an IDE (IntelliJ), make sure the module SDK is set to JDK 21 and the project is reimported so dependencies are resolved.

Extending the app
- Add Spring Security to secure forms and REST endpoints.
- Replace H2 with a production DB and add Flyway/Liquibase migrations.
- Add pagination and search on the student list.

License
- MIT (adjust as needed)

