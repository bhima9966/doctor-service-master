# 🩺 Doctor Service

The **Doctor Service** is a Spring Boot microservice responsible for managing doctor information in the Hospital Management System.

It provides REST APIs to register, update, retrieve, search, and delete doctor information. The service follows a layered architecture and is built using Java 17, Spring Boot, Spring Data JPA, and MySQL.

---

# 📌 Features

- Register Doctor
- Update Doctor Details
- Delete Doctor
- Get Doctor by ID
- Get All Doctors
- Search Doctors by Department
- Search Doctors by Specialization
- Request Validation
- Exception Handling
- REST APIs
- MySQL Integration
- Swagger Ready
- Enterprise Layered Architecture

---

# 🛠 Technology Stack

| Technology | Version |
|------------|----------|
| Java | 17 |
| Spring Boot | 3.5.x |
| Maven | 3.9+ |
| MySQL | 8.x |
| Spring Data JPA | Latest |
| Hibernate | Latest |
| Lombok | Latest |
| Jakarta Validation | Latest |

---

# 📁 Project Structure

```
doctor-service
│
├── src
│   ├── main
│   │
│   ├── java
│   │   └── com.hospital.doctorservice
│   │
│   │       ├── controller
│   │       │     DoctorController.java
│   │       │
│   │       ├── dto
│   │       │     DoctorRequest.java
│   │       │     DoctorResponse.java
│   │       │
│   │       ├── entity
│   │       │     Doctor.java
│   │       │     DoctorAvailability.java
│   │       │
│   │       ├── enums
│   │       │     DoctorStatus.java
│   │       │
│   │       ├── repository
│   │       │     DoctorRepository.java
│   │       │     DoctorAvailabilityRepository.java
│   │       │
│   │       ├── service
│   │       │     DoctorService.java
│   │       │     DoctorServiceImpl.java
│   │       │
│   │       ├── exception
│   │       │     DoctorNotFoundException.java
│   │       │     ErrorResponse.java
│   │       │     GlobalExceptionHandler.java
│   │       │
│   │       └── DoctorServiceApplication.java
│   │
│   └── resources
│       └── application.properties
│
├── pom.xml
└── README.md
```

---

# Database Configuration

Create a database named:

```sql
CREATE DATABASE doctor_db;
```

Configure `application.properties`

```properties
server.port=8081

spring.datasource.url=jdbc:mysql://localhost:3306/doctor_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

# Database Schema

## doctors

| Column | Type |
|---------|------|
| id | BIGINT |
| doctor_code | VARCHAR |
| first_name | VARCHAR |
| last_name | VARCHAR |
| specialization | VARCHAR |
| department | VARCHAR |
| qualification | VARCHAR |
| experience | INT |
| email | VARCHAR |
| mobile | VARCHAR |
| consultation_fee | DECIMAL |
| status | VARCHAR |
| created_at | TIMESTAMP |

---

## doctor_availability

| Column | Type |
|---------|------|
| id | BIGINT |
| doctor_id | BIGINT |
| day | VARCHAR |
| start_time | TIME |
| end_time | TIME |
| available | BOOLEAN |

---

# REST APIs

## Register Doctor

### POST

```
/api/doctors
```

Request

```json
{
  "firstName":"John",
  "lastName":"Smith",
  "specialization":"Cardiology",
  "department":"Heart",
  "qualification":"MBBS, MD",
  "experience":10,
  "email":"john@gmail.com",
  "mobile":"9876543210",
  "consultationFee":500
}
```

---

## Get All Doctors

### GET

```
/api/doctors
```

---

## Get Doctor By ID

### GET

```
/api/doctors/{id}
```

Example

```
/api/doctors/1
```

---

## Update Doctor

### PUT

```
/api/doctors/{id}
```

---

## Delete Doctor

### DELETE

```
/api/doctors/{id}
```

---

## Search By Department

### GET

```
/api/doctors/department/{department}
```

Example

```
/api/doctors/department/Heart
```

---

## Search By Specialization

### GET

```
/api/doctors/specialization/{specialization}
```

Example

```
/api/doctors/specialization/Cardiology
```

---

# Application Architecture

```
               Client (Postman / Frontend)
                          │
                          ▼
                DoctorController
                          │
                          ▼
                 DoctorService
                          │
                          ▼
               DoctorRepository
                          │
                          ▼
                    Hibernate ORM
                          │
                          ▼
                    MySQL Database
```

---

# Package Description

## controller

Handles incoming HTTP requests and returns responses.

---

## dto

Transfers data between client and application.

```
DoctorRequest
DoctorResponse
```

---

## entity

Represents database tables.

```
Doctor
DoctorAvailability
```

---

## repository

Handles database operations using Spring Data JPA.

---

## service

Contains business logic.

---

## exception

Contains custom exceptions and global exception handling.

---

## enums

Contains application enums.

```
DoctorStatus
```

Values

- ACTIVE
- INACTIVE
- ON_LEAVE

---

# Validation

The application validates incoming requests.

Examples

- First Name Required
- Last Name Required
- Valid Email
- Valid Mobile Number
- Experience between 0 and 60
- Consultation Fee must be positive

---

# Response Flow

```
Client
   │
DoctorRequest DTO
   │
Controller
   │
Service
   │
Entity
   │
Repository
   │
MySQL
   │
Entity
   │
DoctorResponse DTO
   │
Client
```

---

# Future Enhancements

- JWT Authentication
- Role Based Authorization
- Swagger Documentation
- Pagination
- Sorting
- Doctor Availability Management
- Appointment Integration
- Notification Service
- Docker Support
- Unit Testing
- Integration Testing
- API Gateway
- Eureka Service Discovery

---

# Running the Project

Clone the repository

```bash
git clone <repository-url>
```

Navigate to the project

```bash
cd doctor-service
```

Build the project

```bash
mvn clean install
```

Run the application

```bash
mvn spring-boot:run
```

Or run

```
DoctorServiceApplication.java
```

from IntelliJ IDEA.

---

# Sample Response

```json
{
  "id": 1,
  "doctorCode": "DOC1001",
  "firstName": "John",
  "lastName": "Smith",
  "specialization": "Cardiology",
  "department": "Heart",
  "qualification": "MBBS, MD",
  "experience": 10,
  "email": "john@gmail.com",
  "mobile": "9876543210",
  "consultationFee": 500,
  "status": "ACTIVE",
  "createdAt": "2026-07-18T10:30:00"
}
```

---

# Author

**Gullapalli Venu Gopala Tilak**

Senior Software Engineer

Java • Spring Boot • Node.js • React • MySQL • MongoDB • Microservices