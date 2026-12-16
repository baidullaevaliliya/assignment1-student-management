# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project is a Java-based Student Management System built using Object-Oriented Programming (OOP) principles. It demonstrates core Java concepts including classes, objects, constructors, encapsulation (`private` fields with getters and setters), arrays of objects, loops, conditionals, and composition between the `Course` and `Student` classes.

## B. Class Descriptions
- **Student (`src/Student.java`)**: Represents an individual student with private fields (`name`, `id`, `major`, `gpa`, `credits`). The constructor initializes `gpa` to `0.0` and `credits` to `0`. It provides validated getters and setters, `addCredits(int c)`, `updateGPA(double newGPA)`, `isHonors()` (returns `true` if `gpa >= 3.5`), and an overridden `toString()` method.
- **Course (`src/Course.java`)**: Demonstrates composition by containing an array of `Student` objects (`Student[] students`) along with `courseName` and `instructor`. It implements `addStudent(Student s, int index)` with array bounds checking, `courseAverageGPA()`, `highestCreditStudent()`, and `toString()`.
- **Main (`src/Main.java`)**: The driver program that creates five `Student` objects, updates their GPAs and credits, enrolls students into an `Object-Oriented Programming` course (including out-of-bounds index validation), and processes the full student array using static helper methods (`getTopStudent`, `countHonors`, `totalCredits`).

## C. Instructions to Compile and Run
Navigate to the `src` directory in the terminal and run:

```bash
javac *.java
java Main
```
## D. Screenshots
![Program Output](docs/screenshots/output.png)
The screenshot above demonstrates the console output of the program: validation error messages for an invalid GPA (5.0) and invalid credits (-10), individual student records, invalid index error handling (index 99), course summary (students=4/4), average GPA, highest-credit student, top GPA student, honors student count (3), and total earned credits (155).
## E. Reflection Section
Through this assignment, I learned how to structure a Java program into modular classes and apply encapsulation to protect object fields from invalid data such as out-of-range GPAs or negative credits. One of the main challenges was safely handling null elements and out-of-bounds array indices inside the Course class without causing runtime errors.
Using encapsulation and OOP principles makes the code cleaner, safer, and easier to debug, extend, and maintain. Because each class manages its own state and validation logic, changes or debugging can be done locally without breaking the rest of the application.
