:::writing{variant="document" id="58321"}
# E-Commerce REST API

A Spring Boot-based E-Commerce backend developed for the J33 Backend Take-Home Assignment.

## Live Deployment

- **Swagger UI:** https://ecommerce-api-ijez.onrender.com/swagger-ui/index.html
- **Base URL:** https://ecommerce-api-ijez.onrender.com

## Technology Stack

- Java 21
- Spring Boot
- Spring Security
- JWT Authentication
- BCrypt Password Encoding
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Swagger / OpenAPI
- Docker
- Render
- Neon PostgreSQL

## Features

- User registration and login
- JWT-based authentication
- Role-based access control
- Product management and search
- Category management
- Shopping cart management
- Order placement and management
- Inventory management
- Payment management
- Coupon management
- Wishlist management
- Product reviews
- Address management
- Order tracking

## Authentication

Register using `/api/auth/register` and log in using `/api/auth/login`.

Copy the generated JWT token and use the Swagger Authorize button to access protected endpoints.

Product creation, modification and deletion require the ADMIN role.

## Run Locally

Clone the repository:

```bash
git clone https://github.com/namithagb2-wq/ecommerce-api.git
cd ecommerce-api
```

Configure the following environment variables:

- DB_URL
- DB_USERNAME
- DB_PASSWORD
- JWT_SECRET

Start the application:

```bash
mvn spring-boot:run
```

## Testing

The following core workflows were manually verified on the deployed application:

- User registration and login
- JWT authentication
- Admin access control
- Product creation and retrieval
- Cart creation and retrieval
- Inventory creation
- Order placement
- Payment API

## Deployment

The application is deployed on Render using Docker, with Neon PostgreSQL as the cloud database.

The free hosting instance may take some time to respond after inactivity.

## Author

Namitha
