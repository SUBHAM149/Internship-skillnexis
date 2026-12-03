1. Project overview
Project name: Student Management System

Objective: Create a Java application that allows users to manage student information and permanently store records in a MySQL database.
Features
- Add Student
- View All Students
- Search Student by ID
- Update Student Details
- Delete Student
- Store records in MySQL
- Handle invalid inputs and database errors

2. Software requirements
Software	Purpose
Java JDK 17 or later	Programming
VS Code / IntelliJ IDEA	Code editor
MySQL Server	Database
MySQL Workbench	Database management
MySQL Connector/J	JDBC connection

3. Project folder structure
Create a folder named StudentManagementSystem.
StudentManagementSystem/
│
├── src/
│   ├── model/
│   │   └── Student.java
│   │
│   ├── database/
│   │   └── DBConnection.java
│   │
│   ├── dao/
│   │   └── StudentDAO.java
│   │
│   ├── controller/
│   │   └── StudentController.java
│   │
│   └── view/
│       └── Main.java
│
├── lib/
│   └── mysql-connector-j.jar
│
└── README.md


4. Step 1 – Create MySQL Database
Open MySQL Workbench and execute this SQL script.

Database setup
CREATE DATABASE student_management;

USE student_management;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    course VARCHAR(100) NOT NULL,
    marks DOUBLE NOT NULL
);


Insert sample records (optional):
INSERT INTO students (name, email, course, marks)
VALUES
('Subham Behera', 'subham@gmail.com', 'Data Science', 85),
('Rahul Kumar', 'rahul@gmail.com', 'Java', 90),
('Priya Sharma', 'priya@gmail.com', 'Python', 88);


Check your database:
SELECT * FROM students;


5. Step 2 – Configure MySQL Connector
Download MySQL Connector/J from:
Download MySQL Connector/J – Official Website1. Select Platform Independent.
2. Download the ZIP archive.
3. Extract the ZIP file.
4. Copy the mysql-connector-j-*.jar file into your project's lib folder.
5. Add the JAR to your Java project's classpath.
6. Step 3 – Create Student.java
Location: src/model/Student.java

package model;

public class Student {

    private int id;
    private String name;
    private String email;
    private String course;
    private double marks;

    public Student(int id, String name, String email,
                   String course, double marks) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
    }

    public Student(String name, String email,
                   String course, double marks) {
        this(0, name, email, course, marks);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Name: " + name +
               " | Email: " + email +
               " | Course: " + course +
               " | Marks: " + marks;
    }
}



Explanation: This class represents a student. It uses private variables, constructors, getters, setters, and encapsulation.
7. Step 4 – Create DBConnection.java
Location: src/database/DBConnection.java

package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/student_management";

    private static final String USER = "root";

    // Enter your actual MySQL password
    private static final String PASSWORD = "your_password";

    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }
}



Important: Replace your_password with your actual MySQL password.
8. Step 5 – Create StudentDAO.java
Location: src/dao/StudentDAO.java

This file handles all database operations.

package dao;

import model.Student;
import database.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // ADD STUDENT
    public boolean addStudent(Student student) {

        String sql = "INSERT INTO students " +
            "(name, email, course, marks) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setDouble(4, student.getMarks());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Add Error: " + e.getMessage());
            return false;
        }
    }

    // VIEW ALL STUDENTS
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("course"),
                    rs.getDouble("marks")
                );

                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("View Error: " + e.getMessage());
        }

        return students;
    }

    // SEARCH STUDENT
    public Student getStudentById(int id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course"),
                        rs.getDouble("marks")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }

        return null;
    }

    // UPDATE STUDENT
    public boolean updateStudent(Student student) {

        String sql = "UPDATE students SET name=?, email=?, " +
            "course=?, marks=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setDouble(4, student.getMarks());
            ps.setInt(5, student.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
            return false;
        }
    }

    // DELETE STUDENT
    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
            return false;
        }
    }
}



9. Step 6 – Create StudentController.java
Location: src/controller/StudentController.java

The controller connects the user interface with the DAO layer.

package controller;

import dao.StudentDAO;
import model.Student;

import java.util.List;

public class StudentController {

    private final StudentDAO dao = new StudentDAO();

    public boolean addStudent(String name, String email,
                              String course, double marks) {

        Student student = new Student(
            name, email, course, marks
        );

        return dao.addStudent(student);
    }

    public List<Student> viewStudents() {
        return dao.getAllStudents();
    }

    public Student searchStudent(int id) {
        return dao.getStudentById(id);
    }

    public boolean updateStudent(int id, String name,
                                 String email, String course,
                                 double marks) {

        Student student = new Student(
            id, name, email, course, marks
        );

        return dao.updateStudent(student);
    }

    public boolean deleteStudent(int id) {
        return dao.deleteStudent(id);
    }
}



10. Step 7 – Create Main.java
Location: src/view/Main.java

This is the main application. It displays the menu and accepts user input.

package view;

import controller.StudentController;
import model.Student;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentController controller = new StudentController();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            try {
                switch (choice) {

                    case "1":
                        addStudent();
                        break;

                    case "2":
                        viewStudents();
                        break;

                    case "3":
                        searchStudent();
                        break;

                    case "4":
                        updateStudent();
                        break;

                    case "5":
                        deleteStudent();
                        break;

                    case "6":
                        System.out.println(
                            "Thank you for using the system!"
                        );
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numbers!");
            }
        }
    }

    // ADD
    static void addStudent() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter Course: ");
        String course = sc.nextLine().trim();

        System.out.print("Enter Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        if (name.isEmpty() || email.isEmpty() || course.isEmpty()
                || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
                || !Double.isFinite(marks)
                || marks < 0 || marks > 100) {
            System.out.println("Invalid student details!");
            return;
        }

        if (controller.addStudent(name, email, course, marks)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Unable to add student!");
        }
    }

    // VIEW
    static void viewStudents() {

        List<Student> students = controller.viewStudents();

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.println("\n------ STUDENT RECORDS ------");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // SEARCH
    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student student = controller.searchStudent(id);

        if (student != null) {
            System.out.println("\nStudent Found:");
            System.out.println(student);
        } else {
            System.out.println("Student not found!");
        }
    }

    // UPDATE
    static void updateStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student existing = controller.searchStudent(id);

        if (existing == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter New Course: ");
        String course = sc.nextLine().trim();

        System.out.print("Enter New Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        if (name.isEmpty() || email.isEmpty() || course.isEmpty()
                || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
                || !Double.isFinite(marks)
                || marks < 0 || marks > 100) {
            System.out.println("Invalid student details!");
            return;
        }

        if (controller.updateStudent(
                id, name, email, course, marks)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Unable to update student!");
        }
    }

    // DELETE
    static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (controller.deleteStudent(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found or deletion failed!");
        }
    }
}



11. Step 8 – Run the Project in VS Code
Before running, make sure:
- MySQL Server is running.
- Database student_management exists.
- MySQL password is correct in DBConnection.java.
- MySQL Connector/J is added to the classpath.
- All Java files are saved in the correct package folders.
Open the VS Code terminal inside your project folder.

For Windows PowerShell:

Compile:
javac -cp "lib/*" -d out src/model/Student.java src/database/DBConnection.java src/dao/StudentDAO.java src/controller/StudentController.java src/view/Main.java


Run:
java -cp "out;lib/*" view.Main


12. Expected application output








github.com


================================
   STUDENT MANAGEMENT SYSTEM
================================
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

Enter your choice: 1

Enter Name: Subham Behera
Enter Email: subham@gmail.com
Enter Course: Data Science
Enter Marks: 90

Student added successfully!


13. Verify your MySQL records
After adding a student, execute:
USE student_management;

SELECT * FROM students;


Your student details should appear in the database.
14. GitHub README – Project Description
🎓 Student Management System
A Java-based Student Management System developed using Object-Oriented Programming (OOP), MVC Architecture, JDBC, and MySQL.
🚀 Features
- ➕ Add Student Records
- 📋 View All Students
- 🔍 Search Students by ID
- ✏️ Update Student Details
- 🗑️ Delete Student Records
- 🗄️ MySQL Database Integration
- 🔐 PreparedStatement for safer SQL queries
- ⚠️ Exception Handling and Input Validation
🛠️ Technologies Used
- Java
- JDBC
- MySQL
- MVC Architecture
- Collections Framework
- VS Code
📂 Project Structure
- Model – Student information
- DAO – Database operations
- Controller – Application logic
- Database – JDBC connection
- View – User interface
🎯 Project Objective
The objective of this project is to develop a simple and efficient student record management application with permanent database storage.
👨‍💻 Developer
Subham Behera
📌 Internship
Java Development – Week 4 Capstone Project
🏁 Conclusion
This project demonstrates practical knowledge of Java OOP, JDBC, MVC architecture, SQL database integration, and CRUD operations.





15. Final project checklist
Project completion
0%



0 of 10 tasks completed
[ ] Create MySQL database and students table
[ ] Download and configure MySQL Connector/J
[ ] Create Student.java
[ ] Create DBConnection.java
[ ] Create StudentDAO.java
[ ] Create StudentController.java
[ ] Create Main.java
[ ] Compile and run the application
[ ] Test all five operations
[ ] Capture screenshots and prepare README

Important: This is the complete console-based version of your first capstone project. Swing/JavaFX GUI and automated tests can be added as enhancements.
