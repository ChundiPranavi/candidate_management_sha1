# Candidate Management System – Technical Design

## 1. Project Overview

The Candidate Management System is a RESTful backend application developed using Java and Spring Boot. It allows users to create, retrieve, update, delete, and search candidate records.

## 2. Technology Stack

- Java 17
- Spring Boot 3.2.12
- Spring Data JPA
- MySQL
- Gradle
- JUnit 5
- Mockito

## 3. Application Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles HTTP requests and responses.
- **Service Layer:** Contains business logic and candidate operations.
- **Repository Layer:** Communicates with the MySQL database using Spring Data JPA.
- **Entity Layer:** Represents candidate records in the database.
- **DTO Layer:** Transfers candidate request and response data.
- **Exception Layer:** Handles application errors consistently.

Request flow:

Client → Controller → Service → Repository → MySQL Database

## 4. Candidate Data Model

The Candidate entity contains:

| Field | Description |
|---|---|
| id | Unique candidate identifier |
| fullName | Candidate's full name |
| email | Candidate's email address |
| phone | Contact number |
| skills | Candidate's technical skills |
| experience | Years of experience |
| location | Candidate's location |
| currentCompany | Current employer |
| noticePeriod | Candidate's notice period |
| applicationStatus | Current application status |

The email field is unique, and validation is applied to mandatory fields.

## 5. REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/candidates | Create candidate |
| GET | /api/candidates | Retrieve all candidates |
| GET | /api/candidates/{id} | Retrieve candidate by ID |
| PUT | /api/candidates/{id} | Update candidate |
| DELETE | /api/candidates/{id} | Delete candidate |
| GET | /api/candidates/search | Search candidates |

Search supports skills, location, minimum experience, maximum experience, current company, and application status.

## 6. Validation and Exception Handling

- Mandatory fields are validated.
- Email format is validated.
- Negative experience values are rejected.
- Invalid experience ranges are rejected.
- Missing candidates return HTTP 404.
- Invalid input returns HTTP 400.
- Duplicate email addresses return HTTP 409.

A global exception handler provides consistent error responses.

## 7. Testing Strategy

JUnit 5 and Mockito are used for service-layer unit testing.

The tests cover candidate creation, retrieval, updates, deletion, search results, missing candidates, and invalid search criteria.

The application was also manually tested using PowerShell HTTP requests.

## 8. Scalability and Future Improvements

For handling larger volumes of candidate records, the application can be improved through:

- Pagination and sorting for candidate retrieval.
- Database indexes on frequently searched fields.
- Query optimization for faster searches.
- Caching for frequently accessed data.
- Read replicas for database read operations.
- Authentication and role-based authorization.
- Centralized logging and monitoring.

## 9. Conclusion

The application provides a simple and maintainable REST API for candidate management. Its layered architecture supports future enhancements while keeping business logic, data access, and request handling separate.