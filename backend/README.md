# Appointment Booking Platform - Backend

Spring Boot REST API for the Appointment Booking Platform.

## Prerequisites

- Java 21 or higher
- Maven 3.9+
- MySQL 8.0+

## Database Setup

1. Install MySQL Server
2. Create database (will be created automatically):
   ```sql
   CREATE DATABASE booking_db;
   ```

3. Update `application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

## Running the Application

```bash
mvn clean install
mvn spring-boot:run
```

The API will be available at `http://localhost:8080/api`

## API Endpoints

### Authentication
- POST `/api/auth/register` - Register new user
- POST `/api/auth/login` - User login

### Services
- GET `/api/services` - Get all services
- GET `/api/services/{id}` - Get service by ID
- POST `/api/services` - Create service (Provider only)
- PUT `/api/services/{id}` - Update service (Provider only)
- DELETE `/api/services/{id}` - Delete service (Provider only)

### Service Providers
- GET `/api/providers` - Get all providers
- POST `/api/providers` - Create provider profile
- GET `/api/providers/{id}` - Get provider by ID

### Time Slots
- GET `/api/timeslots/provider/{providerId}/available` - Get available slots
- POST `/api/timeslots` - Create time slot (Provider only)

### Appointments
- POST `/api/appointments` - Create appointment
- GET `/api/appointments/customer/{customerId}` - Get customer appointments
- GET `/api/appointments/provider/{providerId}` - Get provider appointments
- PUT `/api/appointments/{id}/cancel` - Cancel appointment

## Technologies Used

- Spring Boot 3.2.0
- Spring Security with JWT
- Spring Data JPA
- MySQL Database
- Lombok
- Maven
