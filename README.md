# Student Management System (Java)

A console-based Student Management System built using Core Java, Object-Oriented Programming (OOP), Java Collections (`ArrayList`), and File I/O.

## Features
- **Add Student:** Add new student records with ID uniqueness and age validation.
- **Update Student:** Modify existing student details using their ID.
- **Delete Student:** Remove a student record by ID.
- **View Students:** Display all stored student records.
- **Search Student:** Search for students by **ID** or **Name**.
- **Persistent Storage:** Automatically saves and loads student data using `Students.txt`.

## Project Structure
- `Student.java` - Model class representing a Student (Encapsulated fields, constructors, getters/setters).
- `StudentManagementSystem.java` - Main application logic handling CRUD operations, search, validation, and File I/O.
- `.gitignore` - Excludes compiled `.class` files and IDE metadata from version control.

## How to Compile and Run
1. Open a terminal in the project directory.
2. Compile both Java files:
   ```bash
   javac Student.java StudentManagementSystem.java
   ```
3. Run the application:
   ```bash
   java StudentManagementSystem
   ```
