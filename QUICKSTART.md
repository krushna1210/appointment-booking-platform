# 🚀 Quick Start Guide

## Prerequisites Checklist
- [ ] Java 21 installed
- [ ] Maven 3.6+ installed
- [ ] MySQL 8.0 installed and running
- [ ] Git installed

## Step 1: Setup MySQL Database (5 minutes)

### Option A: Automatic Setup
```bash
mysql -u root -p < backend/database/setup.sql
```

### Option B: Manual Setup
```sql
mysql -u root -p
CREATE DATABASE IF NOT EXISTS booking_db;
USE booking_db;
```

### Update Database Credentials
Edit `backend/src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD  # Change this
```

## Step 2: Build Backend (2 minutes)
```bash
cd backend
mvn clean install
```

Expected output: `BUILD SUCCESS`

## Step 3: Run Backend (30 seconds)
```bash
mvn spring-boot:run
```

✅ Backend running at: **http://localhost:8080**

### Verify Sample Data Loaded:
- 3 Service Providers
- 7 Services (Healthcare, Beauty, Auto, Home Services)
- 720 Time Slots (30 days)

## Step 4: Run Frontend (30 seconds)

### Option A: Python HTTP Server
```bash
cd ../frontend
python -m http.server 3000
```

### Option B: VS Code Live Server
1. Install "Live Server" extension
2. Right-click `index.html` → "Open with Live Server"

✅ Frontend running at: **http://localhost:3000**

## Step 5: Test Application (2 minutes)

1. **Register New Account**
   - Go to: http://localhost:3000/register.html
   - Fill form and submit

2. **Login**
   - Use registered credentials
   - JWT token stored automatically

3. **Browse Services**
   - View available service categories
   - See service providers

4. **Book Appointment**
   - Click "Book Appointment"
   - Select date and time slot
   - Confirm booking

## Troubleshooting

### Backend won't start
- Check MySQL is running: `mysql -u root -p`
- Verify credentials in `application.properties`
- Check port 8080 is free

### Frontend can't connect
- Verify backend is running on port 8080
- Check browser console for CORS errors
- Ensure frontend is on port 3000

### No time slots available
- Check DataLoader ran (see backend console logs)
- Verify MySQL has data: `SELECT COUNT(*) FROM time_slots;`

## Git Repository Setup

```bash
# Initialize repository
cd C:\Users\abhij\Desktop\appointment-booking-platform
git init
git add .
git commit -m "Initial commit: Appointment Booking Platform"

# Create GitHub repository (on GitHub website)
# Then push:
git remote add origin https://github.com/YOUR_USERNAME/appointment-booking-platform.git
git branch -M main
git push -u origin main
```

## 📚 Full Documentation
See `SETUP.md` for detailed setup instructions and `README.md` for project overview.

## 🎯 Tech Stack Summary
- **Backend**: Spring Boot 3.2.0 + Java 21 + MySQL 8
- **Frontend**: Vanilla HTML/CSS/JavaScript
- **Security**: JWT Authentication
- **Port**: Backend 8080, Frontend 3000
