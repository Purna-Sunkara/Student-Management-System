# Student Management System

A simple Java console application for managing student records using MySQL database and JDBC.

## Features

- **Create**: Add new students to the database
- **Read**: View all students or find a specific student by ID
- **Update**: Modify existing student information
- **Delete**: Remove students from the database

## Prerequisites

- Java 8 or higher
- MySQL Server
- Maven

## Project Structure

```
student-management-system/
├── src/
│   ├── Main.java              # Main application with console menu
│   ├── model/
│   │   └── Student.java       # Student entity class
│   ├── dao/
│   │   └── StudentDao.java    # Data Access Object for CRUD operations
│   └── util/
│       └── DBConnection.java  # Database connection utility
├── database_setup.sql         # Database schema and sample data
├── pom.xml                   # Maven configuration
└── README.md                 # Project documentation
```

## Setup Instructions

1. **Database Setup**:

   - Start your MySQL server
   - Run the SQL script `database_setup.sql` to create the database and table:
     ```sql
     mysql -u root -p < database_setup.sql
     ```
   - Update database credentials in `src/util/DBConnection.java` if needed

2. **Project Setup**:

   ```bash
   mvn clean compile
   ```

3. **Run the Application**:
   ```bash
   mvn exec:java -Dexec.mainClass="Main"
   ```

## Database Configuration

Update the following in `src/util/DBConnection.java`:

- URL: `jdbc:mysql://localhost:3306/student_db`
- Username: `root`
- Password: `password`

## Usage

The application provides a simple console menu with the following options:

1. **Add Student** - Create a new student record
2. **View All Students** - Display all students in the database
3. **View Student by ID** - Find and display a specific student
4. **Update Student** - Modify existing student information
5. **Delete Student** - Remove a student from the database
6. **Exit** - Close the application

## Sample Data

The database setup script includes sample students:

- John Doe (Computer Science)
- Jane Smith (Mathematics)
- Mike Johnson (Physics)
- Sarah Wilson (Chemistry)

## Technologies Used

- **Java 8+** - Programming language
- **MySQL** - Database
- **JDBC** - Database connectivity
- **Maven** - Build tool
