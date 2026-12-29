# Student Management System

A console-based Java application for managing student records. This project was created to practice object-oriented programming, data structures, file handling, input validation, and unit testing.

## Features

- **Add Students:** Add students with a name, unique student ID, and GPA.
- **Remove Students:** Remove students using their ID.
- **Find Students:** Search for students by ID.
- **Update Students:** Update student names and GPAs.
- **Display Students:** View all registered students.
- **GPA Calculations:** Calculate the average GPA and find the student with the highest GPA.
- **Sorting:** Sort students by GPA (highest to lowest) or alphabetically by name.
- **File Persistence:** Save student records to a text file and automatically load them when the program starts.
- **Input Validation:** Prevent invalid IDs, blank names, and GPAs outside the 0.0–4.0 range.
- **Exception Handling:** Handle file-related errors, including missing student records files.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Comparator and Lambda Expressions
- Java File I/O (BufferedReader and BufferedWriter)
- Exception Handling
- JUnit 5
- Git and GitHub

## Testing

JUnit 5 is used to test the StudentManager class.

Tests cover:
- Adding and removing students
- Finding and updating students
- Duplicate student IDs
- GPA calculations
- Sorting students by GPA and name
- Invalid and blank student names
- Null student objects
- Invalid GPA updates
- Empty student lists

## File Storage

Student records are stored in `students.txt`.

Each student is saved on a separate line using the following format:

```text
Nate, 1106, 3.3
Don, 6167, 1.8
Dave, 2943, 2.6
```

The program automatically loads saved records when it starts and saves records when the user exits.

## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure a Java JDK is configured.
4. Run `Main.java`.
5. Follow the console menu to manage student records.

## What I Learned

Through this project, I gained practical experience with:

- Designing and implementing Java classes.
- Using encapsulation and object-oriented programming principles.
- Managing collections with ArrayList.
- Searching and sorting objects.
- Working with file input and output.
- Handling exceptions and validating user input.
- Writing unit tests with JUnit 5.
- Using Git and GitHub to track project development.