# Campus Ticket System

A campus service ticket management system built with Java and Spring Boot.

## 1. Project Overview

Campus Ticket System is a backend application designed to manage campus service requests.

Students can submit and track service tickets. Administrators can assign tickets to repair staff. Repair staff can view assigned tickets and update their status.

## 2. Tech Stack

| Technology      | Purpose                          |
| --------------- | -------------------------------- |
| Java 21         | Backend development              |
| Spring Boot     | Application framework            |
| Spring Security | Authentication and authorization |
| JWT             | Token-based authentication       |
| MyBatis         | Database access                  |
| MySQL           | Relational database              |
| Maven           | Project management               |

## 3. Core Features

- User registration and login
- BCrypt password encryption
- JWT authentication
- Role-based access control
- Student ticket creation and tracking
- Administrator ticket assignment
- Repair staff ticket management
- Ticket status transition validation

## 4. User Roles

| Role     | Permissions                              |
| -------- | ---------------------------------------- |
| STUDENT  | Create and view personal tickets         |
| ADMIN    | View all tickets and assign repair staff |
| REPAIRER | View assigned tickets and update status  |

## 5. Main API Endpoints

| Method | Endpoint                       | Description           |
| ------ | ------------------------------ | --------------------- |
| POST   | /api/users/register            | User registration     |
| POST   | /api/auth/login                | User login            |
| GET    | /api/auth/me                   | Get current user      |
| POST   | /api/tickets                   | Create ticket         |
| GET    | /api/tickets/my                | View personal tickets |
| GET    | /api/tickets/all               | View all tickets      |
| PUT    | /api/tickets/{ticketId}/assign | Assign ticket         |
| GET    | /api/tickets/assigned          | View assigned tickets |
| PATCH  | /api/tickets/{ticketId}/status | Update ticket status  |

## 6. Local Setup

### Requirements

- JDK 21 or compatible configured JDK
- MySQL
- Maven Wrapper

### Database

Create a MySQL database named:

`campus_ticket`

Configure your database connection and credentials using environment variables.

### Environment Variables

Set the following variables before starting the application:

- DB_USERNAME
- DB_PASSWORD
- JWT_SECRET

### Run the Application

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on:

`http://localhost:8080`

## 7. Project Structure

```text
src/main/java/com/campus/ticket/
├── config/
├── controller/
├── dto/
├── entity/
├── exception/
├── mapper/
├── service/
└── util/
```

## 8. Development Roadmap

- [x] Backend user registration and login
- [x] JWT authentication
- [x] Role-based authorization
- [x] Ticket creation and querying
- [x] Ticket assignment
- [x] Ticket status management
- [ ] Vue 3 frontend
- [ ] Frontend-backend integration
- [ ] Deployment

## 9. Author

GitHub: https://github.com/1labixiaoxin1
