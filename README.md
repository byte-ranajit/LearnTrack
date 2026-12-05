# LearnTrack – Student & Course Management System

A console-based Student and Course Management System built with Core Java. It manages students, courses, and enrollments using in-memory `ArrayList` collections.

## Features
- Add, view, search, update, activate, and deactivate students.
- Add, view, activate, and deactivate courses.
- Enroll active students in active courses.
- View a student's enrollments and update enrollment status.
- Basic custom exception handling and input validation.

## Requirements
- JDK 8 or later (uses `java.time.LocalDate`).
- Terminal or Java IDE.

## Compile and run

From the project root:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.ui.Main
```

On Windows PowerShell, compile with:

```powershell
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out com.airtribe.learntrack.ui.Main
```

Data is stored in memory and is cleared when the application exits.

## Package structure

- `entity`: domain objects
- `service`: application/business operations
- `ui`: console menu and input
- `exception`: custom exceptions
- `util`: shared utilities

## Class diagram

```mermaid
classDiagram
    Person <|-- Student
    Student "1" <-- "many" Enrollment
    Course "1" <-- "many" Enrollment
    StudentService ..> Student
    CourseService ..> Course
    EnrollmentService ..> Enrollment
    EnrollmentService ..> StudentService
    EnrollmentService ..> CourseService
    Main ..> StudentService
    Main ..> CourseService
    Main ..> EnrollmentService
    class Person {
      -int id
      -String firstName
      -String lastName
      -String email
      +getDisplayName() String
    }
    class Student {
      -String batch
      -boolean active
    }
    class Course {
      -int id
      -String courseName
      -String description
      -int durationInWeeks
      -boolean active
    }
    class Enrollment {
      -int id
      -int studentId
      -int courseId
      -LocalDate enrollmentDate
      -EnrollmentStatus status
    }
```

## Submission checklist
- Add your setup and design documentation.
- Push the project to a public GitHub repository.
- Create a Pull Request as required by your cohort submission instructions.
