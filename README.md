# Product-Management-System
Spring Boot Product Management System with CRUD operations and Spring Security

# Product Management System

A Spring Boot based Product Management System that provides CRUD operations with authentication using Spring Security.

## 🚀 Features
- Create Product
- View All Products
- Update Product
- Delete Product
- Pagination & Sorting
- Spring Security (Username & Password)
- REST APIs
- Swagger API Documentation

## 🛠 Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- MySQL
- Maven
- Swagger (OpenAPI)

## 🔐 Security
- Basic Authentication
- Credentials configured in `application.properties`

## 📂 API Endpoints
| Method | Endpoint | Description |
|------|---------|-------------|
| GET | /products | Get all products |
| POST | /products | Add product |
| PUT | /products/{id} | Update product |
| DELETE | /products/{id} | Delete product |

## ⚙ Configuration
Update `application.properties`:

```properties
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.security.user.name=YOUR_USERNAME
spring.security.user.password=YOUR_PASSWORD
