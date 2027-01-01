MEISMS

Medical Equipment Inventory Management System

Project Overview

MEISMS is a microservices-based application designed to manage medical equipment inventory and related business operations.

Backend Services

* Supplier Service
* Product Service
* Category Service
* Auth Service

Service Discovery

The application uses Netflix Eureka Server for service discovery.

* Category, Supplier, and Product services register with Eureka.
* Eureka maintains the registry of available services.

API Gateway

The application uses Spring Cloud Gateway as a single entry point for client requests.

* Routes requests to the appropriate backend service.
* Uses Eureka service discovery and load balancing to locate services.

Config Server

The application uses Spring Cloud Config Server to centralize configuration.

* Retrieves configuration from a separate GitHub repository.
* Provides shared and service-specific configuration to the backend services.


Technologies

* Java 21
* Spring Boot
* Spring Cloud Netflix Eureka
* Spring Cloud Gateway
* Spring Cloud Config
* Spring Web
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Jakarta Bean Validation
* JWT (JSON Web Tokens)
* BCrypt Password Encoder
* Spring RestClient
* Postman
* Git and GitHub

DTOs and Validation

The backend uses Data Transfer Objects (DTOs) to handle API requests and separate the API layer from JPA entities.

* Request DTOs are used to receive client data.
* Bean Validation annotations are used to validate incoming data.
* Incoming DTOs are validated using @Valid.

Exception Handling

The backend uses centralized exception handling to manage application errors.

* @RestControllerAdvice handles exceptions across controllers.
* Custom ResourceNotFoundException handles resources that cannot be found.
* Spring ProblemDetail provides structured error responses.
* Validation and other application errors return appropriate HTTP status codes.

Inter-Service Communication

Product Service communicates with Category Service and Supplier Service using Spring RestClient.

* Checks whether category and supplier IDs exist before creating or updating a product.
* Handles unavailable dependent services using custom exception handling.
* Uses connection and read timeouts for service requests.  

Product Inventory Operations

Product Service supports inventory and sales operations.

* Restocks products by increasing available quantity.
* Records sales by decreasing available quantity.
* Prevents sales when stock is insufficient.
* Deactivates products to prevent them from being sold.
* Reactivates inactive products to make them available for sale again.

Authentication and Authorization

Spring Security and JWT are used to secure the application.

* Users can register and log in through the Auth Service.
* Passwords are encrypted using BCrypt.
* JWT tokens are generated after successful registration or login.
* The application supports two roles: ADMIN and STAFF.
* ADMIN users can manage products, suppliers, and categories.
* STAFF users can view products and perform permitted inventory operations, such as restocking and recording sales.
* Protected endpoints validate JWT tokens before allowing access.


Configuration

The application uses environment variables for database credentials and other sensitive configuration.

To configure the project:

1. Copy .env.example to .env.
2. Add your local database credentials.
3. Configure the environment file in your IDE before running the services.
