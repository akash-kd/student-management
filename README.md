# Student Management System

A comprehensive Java-based Student Management System demonstrating Object-Oriented Programming (OOP) concepts, design patterns, and best practices.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Package Structure](#package-structure)
- [OOP Concepts Demonstrated](#oop-concepts-demonstrated)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
- [Usage Guide](#usage-guide)
- [Class Documentation](#class-documentation)
- [Architecture](#architecture)

## 🎯 Overview

The Student Management System is a console-based application that provides comprehensive functionality for managing students, courses, and enrollments. It serves as a practical demonstration of Java OOP principles including encapsulation, inheritance, polymorphism, and abstraction.

## ✨ Features

### Core Functionality

- **Student Management**
  - Add regular students and graduate students
  - View all students or search by ID/name
  - Update student information (name, GPA)
  - Delete students
  - View graduate students separately

- **Course Management**
  - Add courses with duration and credits
  - View all courses, active courses, or completed courses
  - Search courses by code or name
  - Mark courses as completed
  - Delete courses

- **Enrollment Management**
  - Enroll students in courses
  - View all enrollments
  - View enrollments by student or course
  - Drop enrollments

- **Reports**
  - View statistics on students, courses, and enrollments

## 📦 Package Structure

```
com.airtribe.studentmanagement/
├── entity/          # Domain models and entities
│   ├── Person.java
│   ├── Student.java
│   ├── GraduateStudent.java
│   ├── Course.java
│   ├── Enrollment.java
│   ├── Duration.java
│   ├── AbstractPerson.java
│   ├── Teacher.java
│   ├── Printable.java
│   └── Identifiable.java
├── service/          # Business logic and CRUD operations
│   ├── StudentService.java
│   ├── CourseService.java
│   └── EnrollmentService.java
├── util/            # Utility classes
│   └── InputUtil.java
└── Main.java        # Application entry point
```

## 🎓 OOP Concepts Demonstrated

### 1. Package Structure & Basic Syntax

- **Package Organization**: Proper hierarchy `com.airtribe.studentmanagement`
- **Four Packages**: `entity`, `service`, `util`, `main`
- **Access Modifiers**: Public, private, protected, and package-private (default)
- **Import Statements**: Proper FQCN usage and imports
- **Static vs Instance Variables**: Demonstrated in multiple classes
- **Variable Scope**: Local, instance, and static scope examples

### 2. Object-Oriented Programming Implementation

#### Encapsulation
- Private attributes with public getters/setters
- Access modifiers (public, private, protected, default)
- Data hiding and controlled access
- Example: All entity classes use private fields with public accessors

#### Inheritance
- Single inheritance hierarchy: `Person → Student → GraduateStudent`
- Multilevel inheritance with proper constructor chaining
- `super()` and `this()` keywords used appropriately
- Diamond problem explanation: Java solves it by allowing multiple interface implementation

#### Polymorphism
- Method overloading (compile-time polymorphism)
- Method overriding with `@Override` annotation
- Dynamic method dispatch
- Runtime polymorphism with base class references

### 3. Advanced OOP Concepts

#### Abstraction Implementation
- Abstract class (`AbstractPerson`) with abstract methods
- Interface (`Printable`, `Identifiable`) with multiple implementations
- Difference between abstract classes and interfaces demonstrated
- Default methods in interfaces (Java 8+ feature)

#### Constructor Management
- Default constructors
- Parameterized constructors
- Constructor overloading
- Constructor chaining using `this()` and `super()`
- Constructor handling in inheritance hierarchy

### 4. Application Logic & Problem Solving

-  **Entities**: Student, Course, Enrollment fully implemented
-  **CRUD Operations**: Create, Read, Update, Delete for all entities
-  **ArrayList Usage**: Dynamic data management in all service classes
-  **Search Functionality**: By ID and name for students; by code and name for courses
-  **Menu-Driven Interface**: Interactive console interface



## 🚀 Getting Started

## 📖 Usage Guide

### Main Menu

Upon starting the application, you'll see the main menu:

```
========================================
         MAIN MENU
========================================
1. Student Management
2. Course Management
3. Enrollment Management
4. View Reports
5. Exit
========================================
```

### Student Management

1. **Add Student**: Create a new student with name, ID, GPA, and grade
2. **View All Students**: Display all registered students
3. **Search Student by ID**: Find a specific student by their ID
4. **Search Student by Name**: Find students by name (partial match supported)
5. **Update Student**: Modify student information
6. **Delete Student**: Remove a student from the system
7. **Add Graduate Student**: Create a graduate student with additional fields
8. **View Graduate Students**: Display only graduate students

### Course Management

1. **Add Course**: Create a new course with name, code, duration, and credits
2. **View All Courses**: Display all courses
3. **View Active Courses**: Show only active courses
4. **View Completed Courses**: Show only completed courses
5. **Search Course by Code**: Find a course by its code
6. **Search Course by Name**: Find courses by name (partial match)
7. **Mark Course as Completed**: Change course status
8. **Delete Course**: Remove a course from the system

### Enrollment Management

1. **Enroll Student in Course**: Register a student for a course
2. **View All Enrollments**: Display all student-course enrollments
3. **View Enrollments by Student**: Show all courses for a specific student
4. **View Enrollments by Course**: Show all students in a specific course
5. **Drop Enrollment**: Remove a student from a course

