# REST Assured Java Framework

This project is a scalable API automation framework built using Java, RestAssured, TestNG, and Gradle.

## Tech Stack

- Java
- RestAssured
- TestNG
- Gradle
- Jackson (JSON parsing)

## Framework Design

The framework follows a clean architecture with separation of concerns:

- **Client Layer** → Handles HTTP requests
- **Service Layer** → Business logic (API endpoints)
- **Model Layer** → POJOs for request/response
- **Test Layer** → Test cases

## Features

- Supports CRUD operations (GET, POST, PUT, PATCH, DELETE)
- Reusable API client
- Clean and maintainable structure
- Easy to scale

## API Used

https://jsonplaceholder.typicode.com/users

## How to Run Tests

```bash
./gradlew clean test