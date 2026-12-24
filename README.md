MEISMS

Medical Equipment Inventory Management System

Project Overview

MEISMS is a microservices-based application designed to manage medical equipment inventory and related business operations.

Backend Services

* Supplier Service
* Product Service
* Category Service

Technologies

* Java
* Spring Boot
* Spring Data
* MySQL
* Maven

DTOs and Validation

The backend uses Data Transfer Objects (DTOs) to handle API requests and separate the API layer from JPA entities.

* Request DTOs are used to receive client data.
* Bean Validation annotations are used to validate incoming data.
* Incoming DTOs are validated using @Valid.
  
Configuration

The application uses environment variables for database credentials and other sensitive configuration.

To configure the project:

1. Copy .env.example to .env.
2. Add your local database credentials.
3. Configure the environment file in your IDE before running the services.
