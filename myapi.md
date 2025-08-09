# MyAPI Project Documentation

## Overview
This project is a Spring Boot RESTful API for managing mobile products using SQLite as the database. It supports CRUD operations and provides Swagger UI for API documentation and testing.

## Technology Stack
- Spring Boot 3.x
- SQLite (via JDBC)
- Spring Web
- Spring JDBC
- Swagger UI (springdoc-openapi)

## Setup Steps
1. **Create Spring Boot Project**
   - Use Spring Initializr or your IDE to create a Spring Boot project.
   - Add dependencies: spring-boot-starter-web, spring-boot-starter-jdbc, sqlite-jdbc, springdoc-openapi-starter-webmvc-ui.

2. **Configure SQLite**
   - In `application.properties`, set:
     ```
     spring.datasource.url=jdbc:sqlite:products.db
     spring.datasource.driver-class-name=org.sqlite.JDBC
     ```

3. **Create Product Model**
   - Define a POJO class `Product` with fields: id, name, brand, price.

4. **Create ProductRepository**
   - Use Spring JdbcTemplate for CRUD operations (findAll, findById, save, update, delete).

5. **Create ProductController**
   - Implement REST endpoints: GET, POST, PUT, DELETE for `/api/products`.

6. **Create Database Table and Seed Data**
   - Use SQLite client or command:
     ```sql
     CREATE TABLE IF NOT EXISTS product (
         id INTEGER PRIMARY KEY AUTOINCREMENT,
         name TEXT NOT NULL,
         brand TEXT NOT NULL,
         price REAL NOT NULL
     );
     INSERT INTO product (name, brand, price) VALUES
         ('iPhone 15 Pro', 'Apple', 42900.0),
         ('Galaxy S24 Ultra', 'Samsung', 39900.0),
         ('Xiaomi 14', 'Xiaomi', 24990.0),
         ('Pixel 8 Pro', 'Google', 34900.0);
     ```

7. **Enable Swagger UI**
   - Add springdoc-openapi dependency.
   - Access Swagger at `http://localhost:8080/swagger-ui/index.html` after running the app.

## How to Run
1. Build the project:
   ```
   ./mvnw clean package
   ```
2. Start the application:
   ```
   ./mvnw spring-boot:run
   ```
3. Test API via Swagger UI or tools like curl/Postman.

## API Endpoints
- `GET /api/products` : List all products
- `GET /api/products/{id}` : Get product by ID
- `POST /api/products` : Add new product
- `PUT /api/products/{id}` : Update product
- `DELETE /api/products/{id}` : Delete product

## Notes
- The project uses JDBC for database access (no JPA).
- SQLite is used for local development and testing.
- Swagger UI provides interactive API documentation.

