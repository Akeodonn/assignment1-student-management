# Object-Oriented Student Management System

## A. Project Overview
This project is a simple student management system written in Java. It contains three classes:
`Student`, `Course` and `Main`. The program creates several students, updates their GPA and
credits, adds them to a course, and calculates statistics such as the average GPA, the student
with the most credits, the top student by GPA, the number of honors students and total credits.

The project uses Java fundamentals (data types, variables, conditions, loops, arrays),
classes and objects, constructors, encapsulation with private fields and getters/setters,
input validation, arrays of objects and composition between classes.

## B. Class Descriptions

### Student
Private fields: `name`, `id`, `major`, `gpa`, `credits`.
The constructor takes `name`, `id`, `major` and sets `gpa = 0.0` and `credits = 0`.

Methods:
- getters and setters for all fields (setters validate the data)
- `addCredits(int c)` - increases credits (only positive values)
- `updateGPA(double newGPA)` - sets GPA (must be between 0.0 and 4.0)
- `isHonors()` - returns true if GPA >= 3.5
- `toString()` - returns a text description of the student

### Course
Private fields: `courseName`, `instructor`, `students[]` (array of `Student` objects).
The constructor takes `courseName`, `instructor` and the array size.

Methods:
- `addStudent(Student s, int index)` - inserts a student into the array (checks the index)
- `courseAverageGPA()` - calculates the average GPA of enrolled students
- `highestCreditStudent()` - returns the student with the most credits
- `toString()` - returns a course summary

Composition: a `Course` object contains an array of `Student` objects, so the course "has" students.

### Main
The driver program. It creates students, changes their GPA and credits, creates a course and
prints the results. It also has three static methods: `getTopStudent`, `countHonors`
and `totalCredits`.

## C. How to Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/output1.png)

![Compile and run](docs/screenshots/output2.png)

## E. Reflection
In this assignment I learned how to built a project with several classes. I understood how a constructor sets starting values, how a Course can keep an array of Student objects, and why fields should be private: a setter checks the data, so an invalid GPA never gets into the object. It also my first time using Git and Github with commits and a README report.
The hardest part was setup (Java, Git and Terminal) and small mistakes like naming a file course.java instead of Course.Java. Another challenge was null values in the array, so I added null checks. I think encapsulation and OOP make code safer and easer to read, because every class has its own job and the data is protected.