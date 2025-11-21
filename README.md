# 🏥 Appointment Booking Platform

A full-stack web application for booking appointments with service providers (healthcare, beauty, education, etc.).

## 📁 Project Structure

```
appointment-booking-platform/
├── backend/          # Spring Boot REST API
│   ├── src/
│   ├── pom.xml
│   └── README.md
├── frontend/         # HTML/CSS/JavaScript frontend
│   ├── index.html
│   ├── login.html
│   ├── register.html
│   ├── dashboard.html
│   ├── api.js
│   └── README.md
└── README.md
```

## 🚀 Quick Start

### Backend Setup

1. **Prerequisites**
   - Java 21+
   - Maven 3.9+
   - MySQL 8.0+

2. **Configure Database**
   ```sql
   CREATE DATABASE booking_db;
   ```

3. **Update credentials** in `backend/src/main/resources/application.properties`

4. **Run backend**
   ```bash
   cd backend
   mvn clean install
   mvn spring-boot:run
   ```

   Backend API runs on: `http://localhost:8080`

### Frontend Setup

1. **Open frontend files** in a web browser or use a local server
   
2. **Using Python**:
   ```bash
   cd frontend
   python -m http.server 3000
   ```
   
   Frontend runs on: `http://localhost:3000`

3. **Using VS Code Live Server**:
   - Install Live Server extension
   - Right-click on `index.html` → Open with Live Server

## ✨ Features

- 👤 **User Management**: Registration, login with JWT authentication
- 🔐 **Role-Based Access**: Customer, Service Provider, Admin roles
- 📅 **Service Booking**: Browse services, check availability, book appointments
- ⏰ **Time Slot Management**: Providers can set availability
- 📧 **Email Notifications**: Appointment confirmations and updates
- 📊 **Dashboard**: View and manage bookings
- ❌ **Cancellation**: Cancel appointments with automatic slot release

## 🛠️ Technologies

### Backend
- Spring Boot 3.2.0
- Spring Security + JWT
- Spring Data JPA
- MySQL Database
- Maven
- Lombok

### Frontend
- HTML5
- CSS3
- Vanilla JavaScript
- Responsive Design

## 📝 Sample Data

The application loads sample data on startup:
- 3 Service Providers (Healthcare, Beauty, Education)
- 7 Services
- 720 Time Slots (30 days)

**Sample Provider Accounts**:
- Username: `dr_smith` / Password: `password123`
- Username: `salon_maria` / Password: `password123`
- Username: `tutor_david` / Password: `password123`

## 🔒 Security

- JWT-based authentication
- BCrypt password encryption
- Role-based access control
- CORS configured for local development

## 📦 Database Schema

Main entities:
- **Users**: User accounts with roles
- **Service Providers**: Business profiles
- **Services**: Services offered
- **Time Slots**: Provider availability
- **Appointments**: Bookings

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is open source and available under the MIT License.

## 👨‍💻 Author

Created with ❤️ for learning and demonstration purposes.
