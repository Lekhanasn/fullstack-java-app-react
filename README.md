# Full-Stack Java App (React) - Employee Management System

Complete local full-stack project: React + Vite frontend, Java Spring Boot REST API, Spring Data JPA, and H2 file database.

## Run in VS Code

Requirements: JDK 21+, Maven 3.9+, Node.js 20+, npm, VS Code.

### Terminal 1 — backend
```powershell
cd backend
mvn spring-boot:run
```
Backend: http://localhost:8080/api/employees
H2 console: http://localhost:8080/h2-console
H2 JDBC URL: `jdbc:h2:file:./data/employeedb`
User: `sa`
Password: blank

### Terminal 2 — frontend
```powershell
cd frontend
npm install
npm run dev
```
Open: http://localhost:5173

## Features
- Add employee
- View employees
- Edit employee
- Delete employee
- Validation and duplicate-email protection
- Seeded demo data

## API
- GET /api/employees
- GET /api/employees/{id}
- POST /api/employees
- PUT /api/employees/{id}
- DELETE /api/employees/{id}

## Troubleshooting
If `mvn` is not recognized, install Maven and restart VS Code.
If `npm` is not recognized, install Node.js and restart VS Code.
If the frontend cannot connect, make sure the backend terminal is running on port 8080.
