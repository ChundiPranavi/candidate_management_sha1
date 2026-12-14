
# Candidate Management Application

## Overview
A RESTful Spring Boot application to manage candidate information.

## Technologies Used
- Java 17
- Spring Boot 3.2.12
- Spring Data JPA
- MySQL
- Gradle
- JUnit 5 and Mockito

## Features
- Create a candidate
- Retrieve all candidates
- Retrieve a candidate by ID
- Update candidate information
- Delete a candidate
- Search candidates using multiple filters
- Input validation and global exception handling

## Database Setup
1. Install MySQL.
2. Create a database named candidate_management.
3. Configure the database URL, username and password in application.properties.

## Run the Application
Run the following command from the project root:

    .\gradlew.bat bootRun

The application runs on:

    http://localhost:8080

## Run Tests

    .\gradlew.bat test

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/candidates | Create candidate |
| GET | /api/candidates | Get all candidates |
| GET | /api/candidates/{id} | Get candidate by ID |
| PUT | /api/candidates/{id} | Update candidate |
| DELETE | /api/candidates/{id} | Delete candidate |
| GET | /api/candidates/search | Search candidates |

## Search Example

    GET /api/candidates/search?skills=Java&location=Hyderabad&minExperience=2

## Future Scalability
- Add pagination and sorting for large candidate datasets.
- Add database indexes for frequently searched fields.
- Use caching for frequently accessed candidate data.
- Introduce read replicas and optimized database queries as traffic grows.
