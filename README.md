# Assignment 1: Student Management System

## Project Overview
A Java console program that manages students and a course.
It practices classes, objects, constructors, encapsulation,
arrays, loops, conditions and composition.

## Class Descriptions

### Student
- Private fields: name, id, major, gpa, credits
- Constructor: sets name, id and major; GPA and credits start at 0
- Methods: getters, setters, addCredits, updateGPA, isHonors, toString

### Course
- Fields: courseName, instructor, students (array)
- Methods: addStudent, courseAverageGPA, highestCreditStudent, toString
- Composition: a Course contains an array of Student objects

### Main
Creates five students and a course, and finds the top student,
the number of honors students and the total credits.

## How to Compile and Run
```
cd src
javac *.java
java Main
```

## Screenshots
![Program output](docs/screenshots/output.png)

## Reflection
I learned how to create classes and objects in Java and how
to use arrays of objects. The most difficult part was fixing
errors, because Java is case-sensitive: for example, isBlank
and isblank are different. Encapsulation protects data:
private fields can only be changed through methods that
check the values.