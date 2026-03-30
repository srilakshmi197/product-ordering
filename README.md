# Product & Order Management System

A production-style Spring Boot backend project for managing **customers**, **products**, and **orders** using **MongoDB Atlas**.  
This project is designed to be:

- realistic enough for interviews
- simple enough for a junior backend developer to explain
- cleanly structured with layered architecture
- ready for local run, testing, Docker, and cloud deployment

---

## 1. Project Overview

This application provides REST APIs for:

- Customer Management
- Product Management
- Order Management

It also includes practical business validations such as:

- a VAS product cannot be ordered without a PLAN
- only one active PLAN is allowed per customer
- suspended or terminated products cannot be ordered
- duplicate active plan purchase is blocked
- order total is calculated automatically

---

## 2. Features

### Customer Management
- Create customer
- Get customer by id
- Get all customers
- Update customer
- Delete customer

### Product Management
- Create product
- Get product by id
- Get all products
- Update product
- Delete product

### Order Management
- Create order
- Get order by id
- Get all orders
- Get orders by customer id
- Cancel order

### Technical Features
- Spring Boot 3
- Java 17
- MongoDB Atlas support
- DTO-based API design
- Validation annotations
- Global exception handling
- SLF4J logging
- Swagger/OpenAPI documentation
- JUnit 5 + Mockito unit tests
- Docker and docker-compose support
- GitHub Actions CI workflow
- Render/Railway friendly configuration

---

## 3. Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data MongoDB
- MongoDB Atlas
- Maven
- JUnit 5
- Mockito
- Lombok
- Swagger / OpenAPI
- Docker
- docker-compose
- GitHub Actions

---

## 4. Architecture

This project follows a **clean layered architecture**.

```text
controller  -> handles HTTP requests/responses
service     -> contains business logic
repository  -> database access layer
dto         -> request and response objects
model       -> MongoDB document models
exception   -> custom exceptions and global handler
config      -> Swagger and sample seed data
util        -> mapper helper
```

---

## 5. Folder Structure

```text
product-order-management-system
├── .github
│   └── workflows
│       └── ci.yml
├── src
│   ├── main
│   │   ├── java/com/example/productordermanagement
│   │   │   ├── config
│   │   │   ├── controller
│   │   │   ├── dto
│   │   │   │   ├── common
│   │   │   │   ├── customer
│   │   │   │   ├── order
│   │   │   │   └── product
│   │   │   ├── exception
│   │   │   ├── model
│   │   │   ├── repository
│   │   │   ├── service
│   │   │   │   └── impl
│   │   │   ├── util
│   │   │   └── ProductOrderManagementApplication.java
│   │   └── resources
│   │       ├── application.yml
│   │       └── application-test.yml
│   └── test
│       └── java/com/example/productordermanagement/service/impl
│           ├── CustomerServiceImplTest.java
│           ├── ProductServiceImplTest.java
│           └── OrderServiceImplTest.java
├── .env.example
├── .gitignore
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── postman_collection.json
└── README.md
```

---

## 6. API Endpoints

### Customer APIs
- `POST /api/customers`
- `GET /api/customers/{id}`
- `GET /api/customers`
- `PUT /api/customers/{id}`
- `DELETE /api/customers/{id}`

### Product APIs
- `POST /api/products`
- `GET /api/products/{id}`
- `GET /api/products`
- `PUT /api/products/{id}`
- `DELETE /api/products/{id}`

### Order APIs
- `POST /api/orders`
- `GET /api/orders/{id}`
- `GET /api/orders`
- `GET /api/orders/customer/{customerId}`
- `PUT /api/orders/{id}/cancel`

---

## 7. Swagger / OpenAPI

After starting the application, open:

- `http://localhost:8080/swagger-ui.html`

---

## 8. MongoDB Atlas Configuration Steps

### Step 1: Create MongoDB Atlas cluster
- Sign in to MongoDB Atlas
- Create a free cluster
- Create database user
- Add your IP address in network access
- Copy the connection string

### Step 2: Update environment variables
Use the MongoDB URI in your environment:

```bash
MONGODB_URI=mongodb+srv://<username>:<password>@<cluster-url>/product_order_db?retryWrites=true&w=majority
MONGODB_DATABASE=product_order_db
SERVER_PORT=8080
APP_NAME=Product & Order Management System
```

### Step 3: Run application
The app reads MongoDB config from environment variables.

---

## 9. How to Run Locally

### Prerequisites
- Java 17+
- Maven 3.8+
- MongoDB Atlas URI or local MongoDB

### Run commands

```bash
mvn clean install
mvn spring-boot:run
```

Or run with environment variables:

```bash
export SERVER_PORT=8080
export MONGODB_URI=mongodb://localhost:27017/product_order_db
export MONGODB_DATABASE=product_order_db
mvn spring-boot:run
```

---

## 10. How to Run Tests

```bash
mvn test
```

For full build + tests:

```bash
mvn clean verify
```

---

## 11. Docker Steps

### Build image
```bash
docker build -t product-order-management-system .
```

### Run container
```bash
docker run -p 8080:8080 \
  -e SERVER_PORT=8080 \
  -e MONGODB_URI="mongodb://host.docker.internal:27017/product_order_db" \
  -e MONGODB_DATABASE=product_order_db \
  product-order-management-system
```

### Run with docker-compose
```bash
docker-compose up --build
```

---

## 12. Deployment Steps

### Render
1. Push project to GitHub
2. Create a new Web Service in Render
3. Connect your repository
4. Add environment variables:
   - `SERVER_PORT`
   - `MONGODB_URI`
   - `MONGODB_DATABASE`
   - `APP_NAME`
5. Build command:
   - `mvn clean package`
6. Start command:
   - `java -jar target/product-order-management-system-1.0.0.jar`

### Railway
1. Push project to GitHub
2. Create new project in Railway
3. Deploy from GitHub
4. Set environment variables
5. Add MongoDB Atlas URI
6. Railway will build and run using the provided Dockerfile or Maven build

---

## 13. Sample Request / Response JSON

### Create Customer Request
```json
{
  "fullName": "Srilakshmi Challa",
  "email": "srilakshmi@example.com",
  "phone": "9876543210",
  "address": "Hyderabad, India"
}
```

### Create Product Request (PLAN)
```json
{
  "name": "Premium Plan",
  "type": "PLAN",
  "category": "Mobile",
  "price": 799.00,
  "status": "ACTIVE",
  "description": "Monthly premium mobile plan"
}
```

### Create Product Request (VAS)
```json
{
  "name": "Caller Tune",
  "type": "VAS",
  "category": "Entertainment",
  "price": 49.00,
  "status": "ACTIVE",
  "description": "Value added service for caller tunes"
}
```

### Create Order Request
```json
{
  "customerId": "CUSTOMER_ID_HERE",
  "productIds": ["PLAN_PRODUCT_ID", "VAS_PRODUCT_ID"]
}
```

### Successful API Response Example
```json
{
  "timestamp": "2026-03-24T12:00:00Z",
  "status": 201,
  "message": "Order created successfully",
  "data": {
    "id": "6617b63a52cd014ab8a1df17",
    "customerId": "6617b63252cd014ab8a1df15",
    "orderedProducts": [
      {
        "productId": "6617b63752cd014ab8a1df16",
        "name": "Premium Plan",
        "type": "PLAN",
        "category": "Mobile",
        "price": 799.00
      }
    ],
    "totalAmount": 799.00,
    "orderStatus": "CREATED",
    "createdAt": "2026-03-24T12:00:00Z"
  }
}
```

### Validation Failure Example
```json
{
  "timestamp": "2026-03-24T12:05:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "A VAS product cannot be ordered without at least one PLAN product",
  "validationErrors": null
}
```

---

## 14. Business Rules Implemented

- VAS cannot be ordered without at least one PLAN or an already active PLAN
- Only one active PLAN is allowed per customer
- Duplicate active plan purchase is blocked
- Suspended or terminated products cannot be ordered
- Order total is calculated from product prices
- Proper exceptions are thrown for invalid cases

---

## 15. Postman Collection

Import the file:

- `postman_collection.json`

into Postman to test all APIs quickly.

---

## 16. Future Enhancements

- Pagination and sorting
- Search APIs
- Audit fields like createdBy and updatedBy
- Authentication and authorization
- Integration tests with Testcontainers
- Order completion workflow
- Product inventory tracking
- Soft delete support

---

## 17. Resume-Friendly Project Summary

**Product & Order Management System**  
Built a Spring Boot backend application for customer, product, and order management using MongoDB. Implemented layered architecture, DTO-based APIs, business validations for plan/VAS ordering rules, global exception handling, Swagger documentation, JUnit/Mockito tests, Docker support, and deployment-ready configuration.

---

## 18. Final Checklist

### Local Run
- [ ] Java 17 installed
- [ ] Maven installed
- [ ] MongoDB URI configured
- [ ] `mvn spring-boot:run` works
- [ ] Swagger UI opens

### Test Run
- [ ] `mvn test` passes
- [ ] `mvn clean verify` passes

### Docker Run
- [ ] `docker build` works
- [ ] `docker-compose up --build` works

### Deployment
- [ ] GitHub repo created
- [ ] Environment variables added
- [ ] MongoDB Atlas URI configured
- [ ] Service deployed on Render or Railway
