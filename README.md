# Student Management System

A desktop-based Student Management System developed using **Java Swing** and **MySQL**. The application provides a graphical interface to manage student records efficiently, with authentication and data management features.

## Features

- User Login and Registration
- Dashboard with total student and course counts
- Add New Student
- View All Students
- Search Students by ID or Name
- Update Student Details
- Delete Student Records
- Search and Filter Students by Course
- Import Student Records from CSV
- Export Student Records to CSV
- Clear Form Fields
- Logout

## Technologies Used

- **Programming Language:** Java
- **GUI:** Java Swing
- **Database:** MySQL
- **IDE:** Eclipse
- **Database Connectivity:** JDBC
- **Database Driver:** MySQL Connector/J

## Database Details

**Database Name:** `student_management`

**Main Table:** `students`

Student information includes:
- Student ID (Auto-generated)
- Name
- Age
- Gender
- Email
- Course
- Phone

## Project Structure

```text
StudentManagementSystem/
│
├── src/
│   └── com.sms/
│       ├── Main.java
│       ├── dao/
│       │   └── StudentDAO.java
│       ├── model/
│       │   └── Student.java
│       └── util/
│           └── DBConnection.java
│
├── screenshots/
├── README.md
└── MySQL Connector/J
```

## Setup Instructions

1. Clone or download this repository.
2. Open the project in Eclipse IDE.
3. Install MySQL Server.
4. Create the database named `student_management`.
5. Create the required student and user tables.
6. Configure the database connection details in `DBConnection.java`.
7. Add MySQL Connector/J to the project's build path.
8. Run `Main.java`.

## Screenshots

Application screenshots are available in the `screenshots` folder.

## Author

**Anish Chavan**

- GitHub: https://github.com/Anish0712
- LinkedIn: https://linkedin.com/in/anishchavan07

---

Developed as a Java desktop application project using Java Swing and MySQL.