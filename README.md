# TrackApplication — Department Approval System

A Spring Boot backend system for managing and tracking internal department approval requests within a college. Staff can submit applications, track their approval status, and authorized personnel can approve or reject requests through a multi-level approval workflow.

## Features

- OAuth 2.0 login via Google (Spring Security)
- Submit and track department approval requests
- Multi-level approval workflow (e.g., HOD → Dean → Final Approval)
- Role-based access — only authorized personnel can approve/reject at each level
- AI-powered Q&A support via the dedicated AI Support microservice
- RESTful APIs for all operations

## Architecture

This is one of two independently deployable microservices:

| Service | Description | Port |
|---|---|---|
| **TrackApplicationApproval** (this repo) | Core application service — handles users, applications, approval workflow | 8080 |
| **AISupportService** | Dedicated AI/RAG support service — handles Q&A and document-based queries | 8081 |

The two services communicate via REST APIs.

## Tech Stack

- **Backend:** Java 21, Spring Boot 4.x, Spring Security, OAuth 2.0
- **Database:** PostgreSQL
- **ORM:** Hibernate (JPA) / Spring Data JPA
- **AI Integration:** Spring AI (REST call to AISupportService)
- **Tools:** Maven, Postman, Docker

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/` | Health check |
| GET | `/register` | Register authenticated user |
| GET | `/viewStatus/{appid}` | View status of a specific application |
| GET | `/pending` | View pending requests for current user's role |
| PUT | `/pending/{appid}/approve` | Approve a pending application |
| PUT | `/pending/{appid}/reject` | Reject a pending application |
| GET | `/myapplications` | View all applications submitted by current user |
| GET | `/aisupport/{message}` | Forward query to AI Support microservice |

## Getting Started

### Prerequisites
- Java 21
- PostgreSQL running on port 5433
- AISupportService running on port 8081
- Google OAuth 2.0 credentials (Client ID + Secret)

### Setup

1. Clone the repository:
```bash
git clone https://github.com/pranjalrai0442/TrackApplicationApproval.git
cd TrackApplicationApproval
```

2. Configure `application.properties` with your credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/yourdb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.security.oauth2.client.registration.google.client-id=your_client_id
spring.security.oauth2.client.registration.google.client-secret=your_client_secret
```

3. Run the application:
```bash
mvn spring-boot:run
```

The service starts on `http://localhost:8080`

> **Note:** Start AISupportService on port 8081 before using the `/aisupport` endpoint.

## Related Repository

- [AISupportService](https://github.com/pranjalrai0442/AISupportService) — The dedicated AI/RAG microservice for this system
