
# E-Commerce REST API

## Project Overview

A comprehensive E-Commerce Backend REST API developed using Java 21 and Spring Boot 4.1.2. The application provides RESTful services for authentication, product management, shopping carts, orders, payments, inventory, and other e-commerce operations.

## Technologies Used

- Java 21
- Spring Boot 4.1.2
- Spring Data JPA
- Hibernate ORM
- PostgreSQL
- Spring Security
- JWT (JJWT 0.12.6)
- BCrypt Password Encoding
- Maven
- SpringDoc OpenAPI 3.2.0
- Postman
- Eclipse IDE

## Features

### 1. Authentication and Authorization
- User registration and login
- Password encryption using BCrypt
- JWT-based authentication
- USER and ADMIN roles
- Role-based access control

### 2. Product Management
- Create, view, update and delete products
- Search products by name
- Filter products by category

### 3. Shopping Cart
- Add products to cart
- Update quantities
- Remove products
- View and clear cart

### 4. Order Management
- Place orders
- Retrieve order details
- View user orders
- Update order status
- Cancel orders
- Synchronize stock during order processing

### 5. Additional Modules
- Payment management (simulated)
- Address management
- Reviews and ratings
- Wishlist management
- Inventory management
- Category management
- Coupons and discounts
- Order tracking

### 6. Exception Handling and Validation
- Global exception handling
- Request validation
- Resource-not-found handling
- Runtime exception handling

## Project Architecture

The application follows a layered architecture.

- **Controller:** Handles HTTP requests and responses.
- **Service:** Implements business logic.
- **Repository:** Handles database operations.
- **Entity:** Represents database tables.
- **DTO:** Transfers request and response data.
- **Config:** Contains application and security configuration.
- **Security:** Implements JWT authentication.
- **Exception:** Handles application errors.

## Database Configuration
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce_db
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8095
jwt.secret=${JWT_SECRET}
```

Set the DB_USERNAME, DB_PASSWORD and JWT_SECRET environment variables before running the application. DB_USERNAME defaults to postgres.
```

Replace the database credentials with your local values.

## How to Run the Project

### Prerequisites
- Java JDK 21
- PostgreSQL
- Maven
- Eclipse IDE
- Postman

### Steps
1. Clone or download the project.
2. Open the project in Eclipse.
3. Create the PostgreSQL database `ecommerce_db`.
4.Set the DB_USERNAME, DB_PASSWORD and JWT_SECRET environment variables.
5. Update the Maven project.
6. Run `EcommerceApiApplication.java` as a Spring Boot application.

Application URL:

`http://localhost:8095`

## API Endpoints

### Authentication

| Method | Endpoint |
|---|---|
| POST | `/api/auth/register` |
| POST | `/api/auth/login` |

### Products

| Method | Endpoint |
|---|---|
| POST | `/api/products` |
| GET | `/api/products` |
| GET | `/api/products/{id}` |
| PUT | `/api/products/{id}` |
| DELETE | `/api/products/{id}` |
| GET | `/api/products/search?name={name}` |
| GET | `/api/products/category/{category}` |

### Cart

| Method | Endpoint |
|---|---|
| GET | `/api/cart/{userId}` |
| POST | `/api/cart/{userId}/add` |
| PUT | `/api/cart/{userId}/update/{productId}` |
| DELETE | `/api/cart/{userId}/remove/{productId}` |
| DELETE | `/api/cart/{userId}/clear` |

### Orders

| Method | Endpoint |
|---|---|
| POST | `/api/orders/place/{userId}` |
| GET | `/api/orders/{orderId}` |
| GET | `/api/orders/user/{userId}` |
| PUT | `/api/orders/{orderId}/status?status={status}` |
| PUT | `/api/orders/{orderId}/cancel` |

### Other Modules

The application also provides endpoints for payments, addresses, reviews, wishlist, inventory, categories, coupons, and order tracking.

Refer to Swagger UI for complete endpoint definitions and request schemas.

## Authentication and Security

The application uses JWT-based authentication.

1. Register a user.
2. Log in using email and password.
3. Receive a JWT token.
4. Include the token in protected API requests.

Postman authorization:

`Authorization: Bearer <JWT_TOKEN>`

Authorization rules:
- USER: Authenticated product browsing.
- ADMIN: Product creation, modification and deletion.

New registrations receive the USER role.

## Swagger API Documentation

Swagger UI:

`http://localhost:8095/swagger-ui/index.html`

OpenAPI JSON:

`http://localhost:8095/v3/api-docs`

## Testing

The API can be tested using Postman and Swagger UI.

Verified ADMIN test scenarios:

| Test | Result |
|---|---|
| ADMIN GET products | 200 OK |
| ADMIN POST product | 200 OK |
| ADMIN PUT product | 200 OK |
| ADMIN DELETE product | 200 OK |
| GET deleted product | 404 Not Found |

Other testing scenarios include authentication, cart operations, order placement, inventory synchronization, payment processing, validation, and exception handling.

## Future Enhancements

- Real payment gateway integration
- Automated unit and integration tests
- Email notifications
- Product image uploads
- Pagination and sorting
- Docker deployment
- Cloud deployment

## Conclusion

This project demonstrates the development of a structured E-Commerce Backend using Java, Spring Boot, PostgreSQL, Spring Security, JWT, and RESTful APIs. It implements essential e-commerce workflows with authentication, authorization, database persistence, validation, and exception handling.
