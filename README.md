MEISMS

Medical Equipment Inventory Management System

Project Overview

MEISMS is a microservices-based application designed to manage medical equipment inventory and related business operations.

Backend Services

* Supplier Service
* Product Service
* Category Service

Technologies

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Jakarta Bean Validation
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

Configuration

The application uses environment variables for database credentials and other sensitive configuration.

To configure the project:

1. Copy .env.example to .env.
2. Add your local database credentials.
3. Configure the environment file in your IDE before running the services.
