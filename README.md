# Product Service

A Spring Boot REST API for managing products and categories using a MySQL database and Spring Data JPA.

## Features

* Create products
* Retrieve products by ID
* Retrieve all products
* Update products (full replacement)
* Partially update products
* Delete products
* Category management
* Automatic category creation if a category does not already exist
* Custom exception handling
* MySQL database integration
* Spring Data JPA persistence

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven

## Project Structure

```text
src/main/java
├── controllers
├── services
├── repositories
├── models
├── dtos
├── exceptions
└── config
```

## API Endpoints

### Products

| Method | Endpoint       | Description                |
| ------ |----------------| -------------------------- |
| GET    | /products      | Get all products           |
| GET    | /products/{id} | Get product by ID          |
| POST   | /products      | Create a product           |
| PUT    | /products      | Replace a product          |
| PATCH  | /products      | Partially update a product |
| DELETE | /products/{id} | Delete a product           |

## Database

The application uses MySQL as the primary database.

Example datasource configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/productdb
spring.datasource.username=productuser
spring.datasource.password=password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Running the Application

1. Clone the repository.
2. Create a MySQL database.
3. Configure datasource properties in `application.properties`.
4. Run the application using Maven:

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## Learning Objectives

This project was built to practice:

* REST API development
* Spring Boot fundamentals
* Dependency Injection
* Spring Data JPA
* Entity relationships
* Exception handling
* CRUD operations
* MySQL integration
* Service layer design
* DTO-based API design

```
```
