# Code Listing

## Folder Structure
```text
product-order-management-system
    .env.example
    .gitignore
    Dockerfile
    README.md
    docker-compose.yml
    pom.xml
    postman_collection.json
    src
        main
            java
                com
                    example
                        productordermanagement
                            ProductOrderManagementApplication.java
                            model
                                Customer.java
                                Order.java
                                OrderStatus.java
                                OrderedProduct.java
                                Product.java
                                ProductStatus.java
                                ProductType.java
                            dto
                                customer
                                    CustomerRequest.java
                                    CustomerResponse.java
                                product
                                    ProductRequest.java
                                    ProductResponse.java
                                order
                                    OrderRequest.java
                                    OrderResponse.java
                                    OrderedProductResponse.java
                                common
                                    ApiResponse.java
                                    ErrorResponse.java
                            repository
                                CustomerRepository.java
                                OrderRepository.java
                                ProductRepository.java
                            exception
                                BusinessValidationException.java
                                GlobalExceptionHandler.java
                                ResourceNotFoundException.java
                            util
                                MapperUtil.java
                            config
                                DataSeeder.java
                                OpenApiConfig.java
                            service
                                CustomerService.java
                                OrderService.java
                                ProductService.java
                                impl
                                    CustomerServiceImpl.java
                                    OrderServiceImpl.java
                                    ProductServiceImpl.java
                            controller
                                CustomerController.java
                                OrderController.java
                                ProductController.java
            resources
                application-test.yml
                application.yml
        test
            java
                com
                    example
                        productordermanagement
                            service
                                impl
                                    CustomerServiceImplTest.java
                                    OrderServiceImplTest.java
                                    ProductServiceImplTest.java
    .github
        workflows
            ci.yml
```

## `.env.example`

```text
SERVER_PORT=8080
MONGODB_URI=mongodb://localhost:27017/product_order_db
MONGODB_DATABASE=product_order_db
APP_NAME=Product & Order Management System

```

## `.github/workflows/ci.yml`

```yaml
name: Java CI

on:
  push:
    branches: [ "main", "master", "develop" ]
  pull_request:
    branches: [ "main", "master", "develop" ]

jobs:
  build-and-test:
    runs-on: ubuntu-latest

    steps:
      - name: Checkout source
        uses: actions/checkout@v4

      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: 17
          cache: maven

      - name: Build and test
        run: mvn clean verify

```

## `.gitignore`

```text
.idea/
.vscode/
target/
*.class
*.log
*.iml
.env
.DS_Store

```

## `Dockerfile`

```text
FROM maven:3.9.8-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/product-order-management-system-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -jar app.jar --server.port=${SERVER_PORT:-8080}"]

```

## `README.md`

```markdown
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

```

## `docker-compose.yml`

```yaml
version: "3.9"

services:
  app:
    build: .
    container_name: product-order-app
    ports:
      - "${SERVER_PORT:-8080}:8080"
    environment:
      SERVER_PORT: ${SERVER_PORT:-8080}
      MONGODB_URI: ${MONGODB_URI:-mongodb://mongodb:27017/product_order_db}
      MONGODB_DATABASE: ${MONGODB_DATABASE:-product_order_db}
      APP_NAME: ${APP_NAME:-Product & Order Management System}
    depends_on:
      - mongodb

  mongodb:
    image: mongo:7.0
    container_name: product-order-mongodb
    ports:
      - "27017:27017"
    volumes:
      - mongodb_data:/data/db

volumes:
  mongodb_data:

```

## `pom.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.3.2</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>product-order-management-system</artifactId>
    <version>1.0.0</version>
    <name>Product &amp; Order Management System</name>
    <description>Production-style Spring Boot backend for customer, product, and order management.</description>

    <properties>
        <java.version>17</java.version>
        <springdoc.version>2.5.0</springdoc.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-mongodb</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springdoc</groupId>
            <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
            <version>${springdoc.version}</version>
        </dependency>

        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>

        <dependency>
            <groupId>org.mockito</groupId>
            <artifactId>mockito-junit-jupiter</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

```

## `postman_collection.json`

```json
{
  "info": {
    "name": "Product & Order Management System",
    "_postman_id": "bf3a2d76-5f50-4d07-8edd-e24e8fda0e38",
    "description": "Sample Postman collection for customer, product and order APIs.",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Create Customer",
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"fullName\": \"Srilakshmi Challa\",\n  \"email\": \"srilakshmi@example.com\",\n  \"phone\": \"9876543210\",\n  \"address\": \"Hyderabad, India\"\n}"
        },
        "url": {
          "raw": "{{baseUrl}}/api/customers",
          "host": [
            "{{baseUrl}}"
          ],
          "path": [
            "api",
            "customers"
          ]
        }
      }
    },
    {
      "name": "Create Product - Plan",
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"name\": \"Premium Plan\",\n  \"type\": \"PLAN\",\n  \"category\": \"Mobile\",\n  \"price\": 799.0,\n  \"status\": \"ACTIVE\",\n  \"description\": \"Monthly premium mobile plan\"\n}"
        },
        "url": {
          "raw": "{{baseUrl}}/api/products",
          "host": [
            "{{baseUrl}}"
          ],
          "path": [
            "api",
            "products"
          ]
        }
      }
    },
    {
      "name": "Create Product - VAS",
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"name\": \"Caller Tune\",\n  \"type\": \"VAS\",\n  \"category\": \"Entertainment\",\n  \"price\": 49.0,\n  \"status\": \"ACTIVE\",\n  \"description\": \"Value added service for caller tunes\"\n}"
        },
        "url": {
          "raw": "{{baseUrl}}/api/products",
          "host": [
            "{{baseUrl}}"
          ],
          "path": [
            "api",
            "products"
          ]
        }
      }
    },
    {
      "name": "Create Order",
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"customerId\": \"CUSTOMER_ID_HERE\",\n  \"productIds\": [\n    \"PLAN_PRODUCT_ID\",\n    \"VAS_PRODUCT_ID\"\n  ]\n}"
        },
        "url": {
          "raw": "{{baseUrl}}/api/orders",
          "host": [
            "{{baseUrl}}"
          ],
          "path": [
            "api",
            "orders"
          ]
        }
      }
    },
    {
      "name": "Get All Orders",
      "request": {
        "method": "GET",
        "url": {
          "raw": "{{baseUrl}}/api/orders",
          "host": [
            "{{baseUrl}}"
          ],
          "path": [
            "api",
            "orders"
          ]
        }
      }
    }
  ],
  "variable": [
    {
      "key": "baseUrl",
      "value": "http://localhost:8080"
    }
  ]
}
```

## `src/main/java/com/example/productordermanagement/ProductOrderManagementApplication.java`

```java
package com.example.productordermanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProductOrderManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductOrderManagementApplication.class, args);
    }
}

```

## `src/main/java/com/example/productordermanagement/config/DataSeeder.java`

```java
package com.example.productordermanagement.config;

import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.model.Product;
import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import com.example.productordermanagement.repository.CustomerRepository;
import com.example.productordermanagement.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (customerRepository.count() == 0) {
            customerRepository.saveAll(List.of(
                    Customer.builder()
                            .fullName("Anita Sharma")
                            .email("anita.sharma@example.com")
                            .phone("9876543210")
                            .address("Bengaluru, India")
                            .build(),
                    Customer.builder()
                            .fullName("Rahul Verma")
                            .email("rahul.verma@example.com")
                            .phone("9876501234")
                            .address("Hyderabad, India")
                            .build()
            ));
            log.info("Sample customers seeded successfully");
        }

        if (productRepository.count() == 0) {
            productRepository.saveAll(List.of(
                    Product.builder()
                            .name("Premium Plan")
                            .type(ProductType.PLAN)
                            .category("Mobile")
                            .price(new BigDecimal("799.00"))
                            .status(ProductStatus.ACTIVE)
                            .description("Monthly premium mobile plan")
                            .build(),
                    Product.builder()
                            .name("Caller Tune")
                            .type(ProductType.VAS)
                            .category("Entertainment")
                            .price(new BigDecimal("49.00"))
                            .status(ProductStatus.ACTIVE)
                            .description("Value added service for caller tunes")
                            .build(),
                    Product.builder()
                            .name("International Roaming")
                            .type(ProductType.VAS)
                            .category("Travel")
                            .price(new BigDecimal("299.00"))
                            .status(ProductStatus.ACTIVE)
                            .description("Roaming pack for international travel")
                            .build()
            ));
            log.info("Sample products seeded successfully");
        }
    }
}

```

## `src/main/java/com/example/productordermanagement/config/OpenApiConfig.java`

```java
package com.example.productordermanagement.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI productOrderOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Product & Order Management System API")
                        .description("REST APIs for customer, product, and order management using Spring Boot and MongoDB.")
                        .version("1.0.0")
                        .contact(new Contact().name("Backend Team").email("backend@example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Repository")
                        .url("https://github.com/your-username/product-order-management-system"));
    }
}

```

## `src/main/java/com/example/productordermanagement/controller/CustomerController.java`

```java
package com.example.productordermanagement.controller;

import com.example.productordermanagement.dto.common.ApiResponse;
import com.example.productordermanagement.dto.customer.CustomerRequest;
import com.example.productordermanagement.dto.customer.CustomerResponse;
import com.example.productordermanagement.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@Valid @RequestBody CustomerRequest request) {
        log.info("Received request to create customer");
        CustomerResponse response = customerService.createCustomer(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse(HttpStatus.CREATED.value(), "Customer created successfully", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(@PathVariable String id) {
        log.info("Received request to fetch customer by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customer fetched successfully",
                customerService.getCustomerById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getAllCustomers() {
        log.info("Received request to fetch all customers");
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customers fetched successfully",
                customerService.getAllCustomers()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(@PathVariable String id,
                                                                        @Valid @RequestBody CustomerRequest request) {
        log.info("Received request to update customer by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customer updated successfully",
                customerService.updateCustomer(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(@PathVariable String id) {
        log.info("Received request to delete customer by id: {}", id);
        customerService.deleteCustomer(id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customer deleted successfully", null));
    }

    private <T> ApiResponse<T> buildResponse(int status, String message, T data) {
        return ApiResponse.<T>builder()
                .timestamp(Instant.now())
                .status(status)
                .message(message)
                .data(data)
                .build();
    }
}

```

## `src/main/java/com/example/productordermanagement/controller/OrderController.java`

```java
package com.example.productordermanagement.controller;

import com.example.productordermanagement.dto.common.ApiResponse;
import com.example.productordermanagement.dto.order.OrderRequest;
import com.example.productordermanagement.dto.order.OrderResponse;
import com.example.productordermanagement.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@Valid @RequestBody OrderRequest request) {
        log.info("Received request to create order");
        OrderResponse response = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse(HttpStatus.CREATED.value(), "Order created successfully", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(@PathVariable String id) {
        log.info("Received request to fetch order by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Order fetched successfully",
                orderService.getOrderById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getAllOrders() {
        log.info("Received request to fetch all orders");
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Orders fetched successfully",
                orderService.getAllOrders()));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrdersByCustomerId(@PathVariable String customerId) {
        log.info("Received request to fetch orders by customer id: {}", customerId);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Customer orders fetched successfully",
                orderService.getOrdersByCustomerId(customerId)));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<OrderResponse>> cancelOrder(@PathVariable String id) {
        log.info("Received request to cancel order by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Order cancelled successfully",
                orderService.cancelOrder(id)));
    }

    private <T> ApiResponse<T> buildResponse(int status, String message, T data) {
        return ApiResponse.<T>builder()
                .timestamp(Instant.now())
                .status(status)
                .message(message)
                .data(data)
                .build();
    }
}

```

## `src/main/java/com/example/productordermanagement/controller/ProductController.java`

```java
package com.example.productordermanagement.controller;

import com.example.productordermanagement.dto.common.ApiResponse;
import com.example.productordermanagement.dto.product.ProductRequest;
import com.example.productordermanagement.dto.product.ProductResponse;
import com.example.productordermanagement.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@Valid @RequestBody ProductRequest request) {
        log.info("Received request to create product");
        ProductResponse response = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse(HttpStatus.CREATED.value(), "Product created successfully", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(@PathVariable String id) {
        log.info("Received request to fetch product by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Product fetched successfully",
                productService.getProductById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts() {
        log.info("Received request to fetch all products");
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Products fetched successfully",
                productService.getAllProducts()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(@PathVariable String id,
                                                                      @Valid @RequestBody ProductRequest request) {
        log.info("Received request to update product by id: {}", id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Product updated successfully",
                productService.updateProduct(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable String id) {
        log.info("Received request to delete product by id: {}", id);
        productService.deleteProduct(id);
        return ResponseEntity.ok(buildResponse(HttpStatus.OK.value(), "Product deleted successfully", null));
    }

    private <T> ApiResponse<T> buildResponse(int status, String message, T data) {
        return ApiResponse.<T>builder()
                .timestamp(Instant.now())
                .status(status)
                .message(message)
                .data(data)
                .build();
    }
}

```

## `src/main/java/com/example/productordermanagement/dto/common/ApiResponse.java`

```java
package com.example.productordermanagement.dto.common;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ApiResponse<T> {
    private Instant timestamp;
    private int status;
    private String message;
    private T data;
}

```

## `src/main/java/com/example/productordermanagement/dto/common/ErrorResponse.java`

```java
package com.example.productordermanagement.dto.common;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.Map;

@Data
@Builder
public class ErrorResponse {
    private Instant timestamp;
    private int status;
    private String error;
    private String message;
    private Map<String, String> validationErrors;
}

```

## `src/main/java/com/example/productordermanagement/dto/customer/CustomerRequest.java`

```java
package com.example.productordermanagement.dto.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CustomerRequest {

    @NotBlank(message = "Full name is required")
    private String fullName;

    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "Phone must contain 10 to 15 digits")
    private String phone;

    @NotBlank(message = "Address is required")
    private String address;
}

```

## `src/main/java/com/example/productordermanagement/dto/customer/CustomerResponse.java`

```java
package com.example.productordermanagement.dto.customer;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerResponse {
    private String id;
    private String fullName;
    private String email;
    private String phone;
    private String address;
}

```

## `src/main/java/com/example/productordermanagement/dto/order/OrderRequest.java`

```java
package com.example.productordermanagement.dto.order;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {

    @NotBlank(message = "Customer id is required")
    private String customerId;

    @NotEmpty(message = "At least one product id is required")
    private List<@NotBlank(message = "Product id cannot be blank") String> productIds;
}

```

## `src/main/java/com/example/productordermanagement/dto/order/OrderResponse.java`

```java
package com.example.productordermanagement.dto.order;

import com.example.productordermanagement.model.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
@Builder
public class OrderResponse {
    private String id;
    private String customerId;
    private List<OrderedProductResponse> orderedProducts;
    private BigDecimal totalAmount;
    private OrderStatus orderStatus;
    private Instant createdAt;
}

```

## `src/main/java/com/example/productordermanagement/dto/order/OrderedProductResponse.java`

```java
package com.example.productordermanagement.dto.order;

import com.example.productordermanagement.model.ProductType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class OrderedProductResponse {
    private String productId;
    private String name;
    private ProductType type;
    private String category;
    private BigDecimal price;
}

```

## `src/main/java/com/example/productordermanagement/dto/product/ProductRequest.java`

```java
package com.example.productordermanagement.dto.product;

import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {

    @NotBlank(message = "Product name is required")
    private String name;

    @NotNull(message = "Product type is required")
    private ProductType type;

    @NotBlank(message = "Product category is required")
    private String category;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than zero")
    private BigDecimal price;

    @NotNull(message = "Product status is required")
    private ProductStatus status;

    @NotBlank(message = "Description is required")
    private String description;
}

```

## `src/main/java/com/example/productordermanagement/dto/product/ProductResponse.java`

```java
package com.example.productordermanagement.dto.product;

import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductResponse {
    private String id;
    private String name;
    private ProductType type;
    private String category;
    private BigDecimal price;
    private ProductStatus status;
    private String description;
}

```

## `src/main/java/com/example/productordermanagement/exception/BusinessValidationException.java`

```java
package com.example.productordermanagement.exception;

public class BusinessValidationException extends RuntimeException {

    public BusinessValidationException(String message) {
        super(message);
    }
}

```

## `src/main/java/com/example/productordermanagement/exception/GlobalExceptionHandler.java`

```java
package com.example.productordermanagement.exception;

import com.example.productordermanagement.dto.common.ErrorResponse;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        log.error("Resource not found: {}", ex.getMessage());
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    @ExceptionHandler(BusinessValidationException.class)
    public ResponseEntity<ErrorResponse> handleBusinessValidation(BusinessValidationException ex) {
        log.error("Business validation failed: {}", ex.getMessage());
        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> validationErrors = new LinkedHashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            validationErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Validation failed", validationErrors);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        log.error("Unexpected error occurred", ex);
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong. Please try again later.", null);
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(HttpStatus status, String message, Map<String, String> validationErrors) {
        ErrorResponse response = ErrorResponse.builder()
                .timestamp(Instant.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .validationErrors(validationErrors)
                .build();
        return ResponseEntity.status(status).body(response);
    }
}

```

## `src/main/java/com/example/productordermanagement/exception/ResourceNotFoundException.java`

```java
package com.example.productordermanagement.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}

```

## `src/main/java/com/example/productordermanagement/model/Customer.java`

```java
package com.example.productordermanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "customers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    private String id;
    private String fullName;
    private String email;
    private String phone;
    private String address;
}

```

## `src/main/java/com/example/productordermanagement/model/Order.java`

```java
package com.example.productordermanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Document(collection = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    private String id;
    private String customerId;
    private List<OrderedProduct> orderedProducts;
    private BigDecimal totalAmount;
    private OrderStatus orderStatus;
    private Instant createdAt;
}

```

## `src/main/java/com/example/productordermanagement/model/OrderStatus.java`

```java
package com.example.productordermanagement.model;

public enum OrderStatus {
    CREATED,
    CANCELLED,
    COMPLETED
}

```

## `src/main/java/com/example/productordermanagement/model/OrderedProduct.java`

```java
package com.example.productordermanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderedProduct {

    private String productId;
    private String name;
    private ProductType type;
    private String category;
    private BigDecimal price;
}

```

## `src/main/java/com/example/productordermanagement/model/Product.java`

```java
package com.example.productordermanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(collection = "products")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    private String id;
    private String name;
    private ProductType type;
    private String category;
    private BigDecimal price;
    private ProductStatus status;
    private String description;
}

```

## `src/main/java/com/example/productordermanagement/model/ProductStatus.java`

```java
package com.example.productordermanagement.model;

public enum ProductStatus {
    ACTIVE,
    SUSPENDED,
    TERMINATED
}

```

## `src/main/java/com/example/productordermanagement/model/ProductType.java`

```java
package com.example.productordermanagement.model;

public enum ProductType {
    PLAN,
    VAS
}

```

## `src/main/java/com/example/productordermanagement/repository/CustomerRepository.java`

```java
package com.example.productordermanagement.repository;

import com.example.productordermanagement.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepository extends MongoRepository<Customer, String> {
}

```

## `src/main/java/com/example/productordermanagement/repository/OrderRepository.java`

```java
package com.example.productordermanagement.repository;

import com.example.productordermanagement.model.Order;
import com.example.productordermanagement.model.OrderStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderRepository extends MongoRepository<Order, String> {
    List<Order> findByCustomerId(String customerId);
    List<Order> findByCustomerIdAndOrderStatusNot(String customerId, OrderStatus orderStatus);
}

```

## `src/main/java/com/example/productordermanagement/repository/ProductRepository.java`

```java
package com.example.productordermanagement.repository;

import com.example.productordermanagement.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}

```

## `src/main/java/com/example/productordermanagement/service/CustomerService.java`

```java
package com.example.productordermanagement.service;

import com.example.productordermanagement.dto.customer.CustomerRequest;
import com.example.productordermanagement.dto.customer.CustomerResponse;

import java.util.List;

public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest request);
    CustomerResponse getCustomerById(String id);
    List<CustomerResponse> getAllCustomers();
    CustomerResponse updateCustomer(String id, CustomerRequest request);
    void deleteCustomer(String id);
}

```

## `src/main/java/com/example/productordermanagement/service/OrderService.java`

```java
package com.example.productordermanagement.service;

import com.example.productordermanagement.dto.order.OrderRequest;
import com.example.productordermanagement.dto.order.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest request);
    OrderResponse getOrderById(String id);
    List<OrderResponse> getAllOrders();
    List<OrderResponse> getOrdersByCustomerId(String customerId);
    OrderResponse cancelOrder(String id);
}

```

## `src/main/java/com/example/productordermanagement/service/ProductService.java`

```java
package com.example.productordermanagement.service;

import com.example.productordermanagement.dto.product.ProductRequest;
import com.example.productordermanagement.dto.product.ProductResponse;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);
    ProductResponse getProductById(String id);
    List<ProductResponse> getAllProducts();
    ProductResponse updateProduct(String id, ProductRequest request);
    void deleteProduct(String id);
}

```

## `src/main/java/com/example/productordermanagement/service/impl/CustomerServiceImpl.java`

```java
package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.customer.CustomerRequest;
import com.example.productordermanagement.dto.customer.CustomerResponse;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.repository.CustomerRepository;
import com.example.productordermanagement.service.CustomerService;
import com.example.productordermanagement.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private static final Logger log = LoggerFactory.getLogger(CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {
        log.info("Creating customer with email: {}", request.getEmail());

        Customer customer = Customer.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .build();

        return MapperUtil.toCustomerResponse(customerRepository.save(customer));
    }

    @Override
    public CustomerResponse getCustomerById(String id) {
        log.info("Fetching customer by id: {}", id);
        return MapperUtil.toCustomerResponse(findCustomerEntityById(id));
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        log.info("Fetching all customers");
        return customerRepository.findAll()
                .stream()
                .map(MapperUtil::toCustomerResponse)
                .toList();
    }

    @Override
    public CustomerResponse updateCustomer(String id, CustomerRequest request) {
        log.info("Updating customer with id: {}", id);

        Customer existingCustomer = findCustomerEntityById(id);
        existingCustomer.setFullName(request.getFullName());
        existingCustomer.setEmail(request.getEmail());
        existingCustomer.setPhone(request.getPhone());
        existingCustomer.setAddress(request.getAddress());

        return MapperUtil.toCustomerResponse(customerRepository.save(existingCustomer));
    }

    @Override
    public void deleteCustomer(String id) {
        log.info("Deleting customer with id: {}", id);
        Customer existingCustomer = findCustomerEntityById(id);
        customerRepository.delete(existingCustomer);
    }

    private Customer findCustomerEntityById(String id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }
}

```

## `src/main/java/com/example/productordermanagement/service/impl/OrderServiceImpl.java`

```java
package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.order.OrderRequest;
import com.example.productordermanagement.dto.order.OrderResponse;
import com.example.productordermanagement.exception.BusinessValidationException;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.model.Order;
import com.example.productordermanagement.model.OrderStatus;
import com.example.productordermanagement.model.OrderedProduct;
import com.example.productordermanagement.model.Product;
import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import com.example.productordermanagement.repository.CustomerRepository;
import com.example.productordermanagement.repository.OrderRepository;
import com.example.productordermanagement.repository.ProductRepository;
import com.example.productordermanagement.service.OrderService;
import com.example.productordermanagement.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public OrderResponse createOrder(OrderRequest request) {
        log.info("Creating order for customer id: {}", request.getCustomerId());

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + request.getCustomerId()));

        List<Product> products = request.getProductIds()
                .stream()
                .map(this::getProductById)
                .toList();

        validateProducts(products);
        validatePlanAndVasRules(customer.getId(), products);

        List<OrderedProduct> orderedProducts = products.stream()
                .map(this::toOrderedProduct)
                .toList();

        BigDecimal totalAmount = products.stream()
                .map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .customerId(customer.getId())
                .orderedProducts(orderedProducts)
                .totalAmount(totalAmount)
                .orderStatus(OrderStatus.CREATED)
                .createdAt(Instant.now())
                .build();

        Order savedOrder = orderRepository.save(order);
        log.info("Order created successfully with id: {}", savedOrder.getId());
        return MapperUtil.toOrderResponse(savedOrder);
    }

    @Override
    public OrderResponse getOrderById(String id) {
        log.info("Fetching order by id: {}", id);
        return MapperUtil.toOrderResponse(findOrderEntityById(id));
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        log.info("Fetching all orders");
        return orderRepository.findAll()
                .stream()
                .map(MapperUtil::toOrderResponse)
                .toList();
    }

    @Override
    public List<OrderResponse> getOrdersByCustomerId(String customerId) {
        log.info("Fetching orders for customer id: {}", customerId);
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer not found with id: " + customerId);
        }
        return orderRepository.findByCustomerId(customerId)
                .stream()
                .map(MapperUtil::toOrderResponse)
                .toList();
    }

    @Override
    public OrderResponse cancelOrder(String id) {
        log.info("Cancelling order with id: {}", id);
        Order order = findOrderEntityById(id);

        if (order.getOrderStatus() == OrderStatus.CANCELLED) {
            throw new BusinessValidationException("Order is already cancelled");
        }

        order.setOrderStatus(OrderStatus.CANCELLED);
        Order updatedOrder = orderRepository.save(order);
        return MapperUtil.toOrderResponse(updatedOrder);
    }

    private void validateProducts(List<Product> products) {
        boolean hasInvalidProduct = products.stream()
                .anyMatch(product -> product.getStatus() == ProductStatus.SUSPENDED || product.getStatus() == ProductStatus.TERMINATED);

        if (hasInvalidProduct) {
            throw new BusinessValidationException("Suspended or terminated products cannot be ordered");
        }
    }

    private void validatePlanAndVasRules(String customerId, List<Product> products) {
        boolean containsPlan = products.stream().anyMatch(product -> product.getType() == ProductType.PLAN);
        boolean containsVas = products.stream().anyMatch(product -> product.getType() == ProductType.VAS);
        boolean customerAlreadyHasActivePlan = hasActivePlan(customerId);

        if (containsVas && !containsPlan && !customerAlreadyHasActivePlan) {
            throw new BusinessValidationException("A VAS product cannot be ordered without at least one PLAN product");
        }

        if (containsPlan && customerAlreadyHasActivePlan) {
            throw new BusinessValidationException("Only one active PLAN is allowed per customer. Duplicate active plan purchase is blocked");
        }

        long planCountInSameRequest = products.stream()
                .filter(product -> product.getType() == ProductType.PLAN)
                .count();

        if (planCountInSameRequest > 1) {
            throw new BusinessValidationException("Only one PLAN product can be purchased in a single order");
        }
    }

    private boolean hasActivePlan(String customerId) {
        List<Order> customerOrders = orderRepository.findByCustomerIdAndOrderStatusNot(customerId, OrderStatus.CANCELLED);

        return customerOrders.stream()
                .flatMap(order -> order.getOrderedProducts().stream())
                .anyMatch(orderedProduct -> orderedProduct.getType() == ProductType.PLAN);
    }

    private Product getProductById(String productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
    }

    private Order findOrderEntityById(String id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    private OrderedProduct toOrderedProduct(Product product) {
        return OrderedProduct.builder()
                .productId(product.getId())
                .name(product.getName())
                .type(product.getType())
                .category(product.getCategory())
                .price(product.getPrice())
                .build();
    }
}

```

## `src/main/java/com/example/productordermanagement/service/impl/ProductServiceImpl.java`

```java
package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.product.ProductRequest;
import com.example.productordermanagement.dto.product.ProductResponse;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Product;
import com.example.productordermanagement.repository.ProductRepository;
import com.example.productordermanagement.service.ProductService;
import com.example.productordermanagement.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    private final ProductRepository productRepository;

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        log.info("Creating product with name: {}", request.getName());

        Product product = Product.builder()
                .name(request.getName())
                .type(request.getType())
                .category(request.getCategory())
                .price(request.getPrice())
                .status(request.getStatus())
                .description(request.getDescription())
                .build();

        return MapperUtil.toProductResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse getProductById(String id) {
        log.info("Fetching product by id: {}", id);
        return MapperUtil.toProductResponse(findProductEntityById(id));
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll()
                .stream()
                .map(MapperUtil::toProductResponse)
                .toList();
    }

    @Override
    public ProductResponse updateProduct(String id, ProductRequest request) {
        log.info("Updating product with id: {}", id);

        Product existingProduct = findProductEntityById(id);
        existingProduct.setName(request.getName());
        existingProduct.setType(request.getType());
        existingProduct.setCategory(request.getCategory());
        existingProduct.setPrice(request.getPrice());
        existingProduct.setStatus(request.getStatus());
        existingProduct.setDescription(request.getDescription());

        return MapperUtil.toProductResponse(productRepository.save(existingProduct));
    }

    @Override
    public void deleteProduct(String id) {
        log.info("Deleting product with id: {}", id);
        Product existingProduct = findProductEntityById(id);
        productRepository.delete(existingProduct);
    }

    private Product findProductEntityById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }
}

```

## `src/main/java/com/example/productordermanagement/util/MapperUtil.java`

```java
package com.example.productordermanagement.util;

import com.example.productordermanagement.dto.customer.CustomerResponse;
import com.example.productordermanagement.dto.order.OrderResponse;
import com.example.productordermanagement.dto.order.OrderedProductResponse;
import com.example.productordermanagement.dto.product.ProductResponse;
import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.model.Order;
import com.example.productordermanagement.model.OrderedProduct;
import com.example.productordermanagement.model.Product;

import java.util.List;

public final class MapperUtil {

    private MapperUtil() {
    }

    public static CustomerResponse toCustomerResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .build();
    }

    public static ProductResponse toProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .type(product.getType())
                .category(product.getCategory())
                .price(product.getPrice())
                .status(product.getStatus())
                .description(product.getDescription())
                .build();
    }

    public static OrderResponse toOrderResponse(Order order) {
        List<OrderedProductResponse> products = order.getOrderedProducts()
                .stream()
                .map(MapperUtil::toOrderedProductResponse)
                .toList();

        return OrderResponse.builder()
                .id(order.getId())
                .customerId(order.getCustomerId())
                .orderedProducts(products)
                .totalAmount(order.getTotalAmount())
                .orderStatus(order.getOrderStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }

    private static OrderedProductResponse toOrderedProductResponse(OrderedProduct orderedProduct) {
        return OrderedProductResponse.builder()
                .productId(orderedProduct.getProductId())
                .name(orderedProduct.getName())
                .type(orderedProduct.getType())
                .category(orderedProduct.getCategory())
                .price(orderedProduct.getPrice())
                .build();
    }
}

```

## `src/main/resources/application-test.yml`

```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/test_db
      database: test_db

server:
  port: 0

```

## `src/main/resources/application.yml`

```yaml
spring:
  application:
    name: ${APP_NAME:Product & Order Management System}
  data:
    mongodb:
      uri: ${MONGODB_URI:mongodb://localhost:27017/product_order_db}
      database: ${MONGODB_DATABASE:product_order_db}

server:
  port: ${SERVER_PORT:8080}

springdoc:
  swagger-ui:
    path: /swagger-ui.html

logging:
  level:
    com.example.productordermanagement: INFO
    org.springframework.data.mongodb.core.MongoTemplate: INFO

```

## `src/test/java/com/example/productordermanagement/service/impl/CustomerServiceImplTest.java`

```java
package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.customer.CustomerRequest;
import com.example.productordermanagement.dto.customer.CustomerResponse;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Test
    void createCustomer_ShouldReturnCreatedCustomer() {
        CustomerRequest request = new CustomerRequest();
        request.setFullName("John Doe");
        request.setEmail("john@example.com");
        request.setPhone("9876543210");
        request.setAddress("Bengaluru");

        Customer savedCustomer = Customer.builder()
                .id("C1")
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .build();

        when(customerRepository.save(any(Customer.class))).thenReturn(savedCustomer);

        CustomerResponse response = customerService.createCustomer(request);

        assertNotNull(response);
        assertEquals("C1", response.getId());
        assertEquals("John Doe", response.getFullName());
        verify(customerRepository, times(1)).save(any(Customer.class));
    }

    @Test
    void getCustomerById_WhenCustomerExists_ShouldReturnCustomer() {
        Customer customer = Customer.builder()
                .id("C1")
                .fullName("John Doe")
                .email("john@example.com")
                .phone("9876543210")
                .address("Bengaluru")
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));

        CustomerResponse response = customerService.getCustomerById("C1");

        assertEquals("C1", response.getId());
        assertEquals("John Doe", response.getFullName());
    }

    @Test
    void getCustomerById_WhenCustomerDoesNotExist_ShouldThrowException() {
        when(customerRepository.findById("C1")).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> customerService.getCustomerById("C1"));

        assertEquals("Customer not found with id: C1", exception.getMessage());
    }
}

```

## `src/test/java/com/example/productordermanagement/service/impl/OrderServiceImplTest.java`

```java
package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.order.OrderRequest;
import com.example.productordermanagement.dto.order.OrderResponse;
import com.example.productordermanagement.exception.BusinessValidationException;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Customer;
import com.example.productordermanagement.model.Order;
import com.example.productordermanagement.model.OrderStatus;
import com.example.productordermanagement.model.OrderedProduct;
import com.example.productordermanagement.model.Product;
import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import com.example.productordermanagement.repository.CustomerRepository;
import com.example.productordermanagement.repository.OrderRepository;
import com.example.productordermanagement.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    void createOrder_WithPlanAndVas_ShouldCreateOrderSuccessfully() {
        OrderRequest request = new OrderRequest();
        request.setCustomerId("C1");
        request.setProductIds(List.of("P1", "P2"));

        Customer customer = Customer.builder().id("C1").fullName("John Doe").build();
        Product plan = Product.builder()
                .id("P1")
                .name("Premium Plan")
                .type(ProductType.PLAN)
                .category("Mobile")
                .price(new BigDecimal("799"))
                .status(ProductStatus.ACTIVE)
                .build();
        Product vas = Product.builder()
                .id("P2")
                .name("Caller Tune")
                .type(ProductType.VAS)
                .category("Entertainment")
                .price(new BigDecimal("49"))
                .status(ProductStatus.ACTIVE)
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));
        when(productRepository.findById("P1")).thenReturn(Optional.of(plan));
        when(productRepository.findById("P2")).thenReturn(Optional.of(vas));
        when(orderRepository.findByCustomerIdAndOrderStatusNot("C1", OrderStatus.CANCELLED)).thenReturn(List.of());
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> {
            Order order = invocation.getArgument(0);
            order.setId("O1");
            order.setCreatedAt(Instant.now());
            return order;
        });

        OrderResponse response = orderService.createOrder(request);

        assertNotNull(response);
        assertEquals("O1", response.getId());
        assertEquals(new BigDecimal("848"), response.getTotalAmount());

        ArgumentCaptor<Order> orderCaptor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(orderCaptor.capture());
        assertEquals(OrderStatus.CREATED, orderCaptor.getValue().getOrderStatus());
    }

    @Test
    void createOrder_WithOnlyVasAndNoActivePlan_ShouldThrowException() {
        OrderRequest request = new OrderRequest();
        request.setCustomerId("C1");
        request.setProductIds(List.of("P2"));

        Customer customer = Customer.builder().id("C1").build();
        Product vas = Product.builder()
                .id("P2")
                .name("Caller Tune")
                .type(ProductType.VAS)
                .category("Entertainment")
                .price(new BigDecimal("49"))
                .status(ProductStatus.ACTIVE)
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));
        when(productRepository.findById("P2")).thenReturn(Optional.of(vas));
        when(orderRepository.findByCustomerIdAndOrderStatusNot("C1", OrderStatus.CANCELLED)).thenReturn(List.of());

        BusinessValidationException exception = assertThrows(BusinessValidationException.class,
                () -> orderService.createOrder(request));

        assertEquals("A VAS product cannot be ordered without at least one PLAN product", exception.getMessage());
        verify(orderRepository, never()).save(any(Order.class));
    }

    @Test
    void createOrder_WhenCustomerAlreadyHasActivePlanAndNewPlanRequested_ShouldThrowException() {
        OrderRequest request = new OrderRequest();
        request.setCustomerId("C1");
        request.setProductIds(List.of("P1"));

        Customer customer = Customer.builder().id("C1").build();
        Product newPlan = Product.builder()
                .id("P1")
                .name("Premium Plan")
                .type(ProductType.PLAN)
                .category("Mobile")
                .price(new BigDecimal("799"))
                .status(ProductStatus.ACTIVE)
                .build();

        Order existingOrder = Order.builder()
                .id("O100")
                .customerId("C1")
                .orderStatus(OrderStatus.CREATED)
                .orderedProducts(List.of(
                        OrderedProduct.builder()
                                .productId("P0")
                                .name("Existing Plan")
                                .type(ProductType.PLAN)
                                .category("Mobile")
                                .price(new BigDecimal("699"))
                                .build()
                ))
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));
        when(productRepository.findById("P1")).thenReturn(Optional.of(newPlan));
        when(orderRepository.findByCustomerIdAndOrderStatusNot("C1", OrderStatus.CANCELLED)).thenReturn(List.of(existingOrder));

        BusinessValidationException exception = assertThrows(BusinessValidationException.class,
                () -> orderService.createOrder(request));

        assertEquals("Only one active PLAN is allowed per customer. Duplicate active plan purchase is blocked",
                exception.getMessage());
    }

    @Test
    void createOrder_WithSuspendedProduct_ShouldThrowException() {
        OrderRequest request = new OrderRequest();
        request.setCustomerId("C1");
        request.setProductIds(List.of("P3"));

        Customer customer = Customer.builder().id("C1").build();
        Product suspendedProduct = Product.builder()
                .id("P3")
                .name("Old Pack")
                .type(ProductType.VAS)
                .category("Legacy")
                .price(new BigDecimal("99"))
                .status(ProductStatus.SUSPENDED)
                .build();

        when(customerRepository.findById("C1")).thenReturn(Optional.of(customer));
        when(productRepository.findById("P3")).thenReturn(Optional.of(suspendedProduct));

        BusinessValidationException exception = assertThrows(BusinessValidationException.class,
                () -> orderService.createOrder(request));

        assertEquals("Suspended or terminated products cannot be ordered", exception.getMessage());
    }

    @Test
    void getOrderById_WhenOrderNotFound_ShouldThrowException() {
        when(orderRepository.findById("O1")).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> orderService.getOrderById("O1"));

        assertEquals("Order not found with id: O1", exception.getMessage());
    }

    @Test
    void cancelOrder_WhenOrderAlreadyCancelled_ShouldThrowException() {
        Order order = Order.builder()
                .id("O1")
                .orderStatus(OrderStatus.CANCELLED)
                .build();

        when(orderRepository.findById("O1")).thenReturn(Optional.of(order));

        BusinessValidationException exception = assertThrows(BusinessValidationException.class,
                () -> orderService.cancelOrder("O1"));

        assertEquals("Order is already cancelled", exception.getMessage());
    }
}

```

## `src/test/java/com/example/productordermanagement/service/impl/ProductServiceImplTest.java`

```java
package com.example.productordermanagement.service.impl;

import com.example.productordermanagement.dto.product.ProductRequest;
import com.example.productordermanagement.dto.product.ProductResponse;
import com.example.productordermanagement.exception.ResourceNotFoundException;
import com.example.productordermanagement.model.Product;
import com.example.productordermanagement.model.ProductStatus;
import com.example.productordermanagement.model.ProductType;
import com.example.productordermanagement.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void createProduct_ShouldReturnCreatedProduct() {
        ProductRequest request = new ProductRequest();
        request.setName("Premium Plan");
        request.setType(ProductType.PLAN);
        request.setCategory("Mobile");
        request.setPrice(new BigDecimal("799"));
        request.setStatus(ProductStatus.ACTIVE);
        request.setDescription("Plan description");

        Product savedProduct = Product.builder()
                .id("P1")
                .name(request.getName())
                .type(request.getType())
                .category(request.getCategory())
                .price(request.getPrice())
                .status(request.getStatus())
                .description(request.getDescription())
                .build();

        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        ProductResponse response = productService.createProduct(request);

        assertNotNull(response);
        assertEquals("P1", response.getId());
        assertEquals(ProductType.PLAN, response.getType());
    }

    @Test
    void getProductById_WhenProductExists_ShouldReturnProduct() {
        Product product = Product.builder()
                .id("P1")
                .name("Premium Plan")
                .type(ProductType.PLAN)
                .category("Mobile")
                .price(new BigDecimal("799"))
                .status(ProductStatus.ACTIVE)
                .description("Plan description")
                .build();

        when(productRepository.findById("P1")).thenReturn(Optional.of(product));

        ProductResponse response = productService.getProductById("P1");

        assertEquals("P1", response.getId());
        assertEquals("Premium Plan", response.getName());
    }

    @Test
    void getProductById_WhenProductDoesNotExist_ShouldThrowException() {
        when(productRepository.findById("P1")).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> productService.getProductById("P1"));

        assertEquals("Product not found with id: P1", exception.getMessage());
    }
}

```