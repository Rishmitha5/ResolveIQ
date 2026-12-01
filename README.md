# ResolveIQ – Incident & Service Management System

ResolveIQ is a web-based application developed using Spring Boot to manage incidents and service requests through a centralized dashboard.

## Live Demo
https://resolveiq-9hea.onrender.com

## Technologies Used
- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Thymeleaf
- HTML, CSS, JavaScript
- Oracle Database (local development)
- PostgreSQL (production database)
- Maven
- Docker
- Render

## Features

### Dashboard
- View total, open, in-progress, and resolved incidents.
- Navigate between application modules.

### Incident Management
- Create, view, update, and delete incidents.
- Track incident status and priority.
- Search and filter incidents.
- View SLA information and breach status.

### Service Request Management
- Create and manage service requests.
- View service request details.
- Update request status.
- Delete requests.

### Settings
- Configure basic profile and notification preferences.
- Toggle dark mode.

## Architecture
The application follows the Spring MVC architecture:
- Model: Represents application data and entities.
- View: Thymeleaf templates display the user interface.
- Controller: Handles HTTP requests and application flow.

Spring Data JPA and Hibernate handle database operations.

## Running Locally

1. Clone the repository:
   `git clone https://github.com/Rishmitha5/ResolveIQ.git`

2. Open the project in Eclipse or another Java IDE.

3. Configure your database credentials using environment variables:
   - `DB_URL`
   - `DB_USERNAME`
   - `DB_PASSWORD`

4. Run the Spring Boot application.

5. Open `http://localhost:8081/dashboard`.

## Deployment
- Application: Render
- Production database: Neon PostgreSQL
- Containerization: Docker

## Future Enhancements
- User authentication and role-based access.
- Email notifications.
- Team assignment and management.
- Advanced analytics and reporting.
- REST API integration.

## Developer
Developed as a portfolio project to demonstrate Java, Spring Boot, database management, and full-stack development skills.
