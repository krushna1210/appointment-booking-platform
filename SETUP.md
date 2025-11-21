# Setup Instructions

## 🚀 Complete Setup Guide

### Step 1: Install Prerequisites

1. **Java 21** - [Download](https://adoptium.net/)
2. **Maven 3.9+** - [Download](https://maven.apache.org/download.cgi)
3. **MySQL 8.0+** - [Download](https://dev.mysql.com/downloads/mysql/)

### Step 2: Configure MySQL Database

1. **Start MySQL Server**

2. **Create Database** (Optional - auto-created):
   ```sql
   CREATE DATABASE booking_db;
   ```

3. **Update Backend Configuration**:
   - Edit `backend/src/main/resources/application.properties`
   - Set your MySQL credentials:
     ```properties
     spring.datasource.username=root
     spring.datasource.password=your_mysql_password
     ```

### Step 3: Run Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

✅ Backend running at: **http://localhost:8080**

### Step 4: Run Frontend

**Option A: Using Python**
```bash
cd frontend
python -m http.server 3000
```

**Option B: Using Node.js http-server**
```bash
npm install -g http-server
cd frontend
http-server -p 3000
```

**Option C: Using VS Code**
- Install "Live Server" extension
- Right-click `index.html` → Open with Live Server

✅ Frontend running at: **http://localhost:3000**

### Step 5: Test the Application

1. Open browser: `http://localhost:3000`
2. Click "Register" to create an account
3. Login with your credentials
4. Browse services and book appointments!

## 📝 Sample Data

The application automatically loads:
- 3 Service Providers
- 7 Services
- 720 Time Slots (30 days availability)

**Test Provider Accounts**:
- `dr_smith` / `password123`
- `salon_maria` / `password123`
- `tutor_david` / `password123`

## 🔧 Troubleshooting

**Backend won't start?**
- Check MySQL is running
- Verify database credentials in `application.properties`
- Ensure port 8080 is not in use

**Frontend can't connect?**
- Make sure backend is running
- Check API URL in `frontend/api.js` is `http://localhost:8080/api`
- Check browser console for CORS errors

**Database errors?**
- MySQL must be version 8.0 or higher
- Database will be created automatically
- Check MySQL user has CREATE DATABASE permission

## 🐛 Common Issues

1. **Port already in use**: Change port in `application.properties`
2. **CORS errors**: Backend CORS is configured for `localhost:3000`
3. **JWT errors**: Clear browser localStorage and register again

## 📦 Git Setup

```bash
cd appointment-booking-platform
git init
git add .
git commit -m "Initial commit - Appointment Booking Platform"
git remote add origin <your-repo-url>
git push -u origin main
```

## 🎯 Next Steps

1. Customize service categories
2. Add email notifications (configure SMTP in properties)
3. Deploy to production server
4. Add payment integration
5. Implement review system
