# Smart Student Management System (Core Java + JDBC + MySQL)

A beginner-friendly, console-based backend project demonstrating:
- Core Java
- JDBC
- MySQL
- OOP + layered architecture

## Project Structure

```text
student-management-system-jdbc/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/com/student/
│   │   │   ├── App.java
│   │   │   ├── main/Main.java
│   │   │   ├── db/DBConnection.java
│   │   │   ├── model/Student.java
│   │   │   ├── dao/StudentDAO.java
│   │   │   ├── dao/StudentDAOImpl.java
│   │   │   └── service/
│   │   │       ├── StudentService.java
│   │   │       └── AdminService.java
│   │   └── resources/sql/schema.sql
│   └── test/java/com/student/AppTest.java
```

## Features

- Admin Login (username/password)
- Add Student
- View Students (sorting + pagination)
- Search Student by ID or Name
- Update Student
- Delete Student
- Input validation (empty fields, email format, marks range)
- Simple report (total students + average marks)

## Database Schema + Sample Data

Run this SQL file:
- `src/main/resources/sql/schema.sql`

It contains:
- `CREATE DATABASE student_db`
- `CREATE TABLE students (...)`
- Sample `INSERT` queries

## Default Admin Credentials

- Username: `admin`
- Password: `admin123`

## Configure DB Credentials

Edit `DBConnection.java`:
- URL
- username
- password

## Build and Run

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=com.student.main.Main
```

## Interview-Friendly Talking Points

- Why layered architecture improves maintenance and testing.
- How `PreparedStatement` prevents SQL injection.
- How validation is handled in service layer.
- How pagination and sorting improve usability with large datasets.
