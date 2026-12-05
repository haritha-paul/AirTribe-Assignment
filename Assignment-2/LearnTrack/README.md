# LearnTrack – Student & Course Management System

LearnTrack is a menu-driven console application written in Core Java. An admin can manage
**students**, **courses** and **enrollments**. All data is kept in memory (`ArrayList`), so it
resets every time the program starts.

The project practises Java fundamentals: classes and objects, constructors and overloading,
encapsulation, inheritance and method overriding, `static` members, `ArrayList`, custom
exceptions, and a clean split between entities, services and UI.

## Features

| Area | What you can do |
|------|-----------------|
| Students | Add (email optional), view all, search by ID, update details, deactivate, remove (only if never enrolled) |
| Courses | Add, view all, activate, deactivate |
| Enrollments | Enroll an active student in an active course, view a student's enrollments, view all, mark completed, cancel |

Invalid input never crashes the program. Each of these prints a clear `[ERROR]` message and the menu
carries on:

- Typing letters where a number is expected, or picking an option that doesn't exist.
- Unknown student, course or enrollment IDs.
- A blank required field, a malformed or duplicate email, or a course duration outside 1–52 weeks.
- Enrolling an inactive student, enrolling in an inactive course, enrolling in the same course twice, or changing an enrollment that is already completed or cancelled.

## Requirements

- JDK 17 or newer (developed and tested with **JDK 21.0.5**)

## How to compile and run

### From IntelliJ IDEA
1. Open the `Assignment-2` folder (the `LearnTrack` module's `src` folder is the source root).
2. Open `src/com/airtribe/learntrack/Main.java` and click the green **Run** arrow next to `main`.

### From a terminal
Run these from the `LearnTrack` folder.

**PowerShell (Windows)**
```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
```
```powershell
java -cp out com.airtribe.learntrack.Main
```

**Bash (macOS / Linux / Git Bash)**
```bash
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.Main
```

`javac` compiles every `.java` file into bytecode (`.class` files) inside `out/`. `java` then starts the
JVM with `out/` on the classpath and runs the `main` method of `com.airtribe.learntrack.Main`.

## Sample session

```text
===== LearnTrack Main Menu =====
1. Student Management
2. Course Management
3. Enrollment Management
0. Exit
Choose an option: abc
[ERROR] Menu option must be a whole number, but got 'abc'. Please try again.
Choose an option: 1
...
Choose an option: 1
First name: Asha
Last name: Rao
Email (optional, press Enter to skip): asha@example.com
Batch: B7
[OK] Added Asha Rao (Batch B7) with ID 1001.
...
Choose an option: 3
Student ID: 9999
[ERROR] Student with ID 9999 was not found.
```

## Project structure

```text
LearnTrack/
├── README.md
├── docs/
│   ├── Setup_Instructions.md   JDK version and Hello World run
│   ├── JVM_Basics.md           JDK vs JRE vs JVM, bytecode, write once run anywhere
│   └── Design_Notes.md         ArrayList vs array, static members, inheritance
└── src/com/airtribe/learntrack/
    ├── Main.java               Entry point: creates repositories/services and starts the menu
    ├── constants/              AppConstants, MenuOptions (static final values)
    ├── entity/                 Person, Student, Trainer, Course, Enrollment
    ├── enums/                  EnrollmentStatus, CourseStatus
    ├── exceptions/             EntityNotFoundException, InvalidInputException
    ├── repository/             In-memory ArrayList storage per entity
    ├── service/                StudentService, CourseService, EnrollmentService (business rules)
    ├── ui/                     MainMenu + Student/Course/Enrollment menus, console input/output helpers
    └── util/                   IdGenerator, InputValidator (static helpers)
```

### How the layers talk to each other

```text
Main  ──creates──▶  ui (MainMenu & sub-menus)  ──calls──▶  service  ──calls──▶  repository (ArrayList)
                                                             │
                                                             └── uses util (IdGenerator, InputValidator)
                                                                 and throws exceptions back to the ui
```

- **ui** shows menus, reads input and prints results. It contains no business rules.
- **service** applies the rules (validation, "can't enroll an inactive student", and so on) and throws custom exceptions.
- **repository** is the only place that touches the `ArrayList`s.
- **entity** classes are plain data holders with private fields and getters and setters.

## Class diagram

```mermaid
classDiagram
    direction TB

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +Person()
        +Person(id, firstName, lastName, email)
        +getDisplayName() String
    }
    class Student {
        -String batch
        -boolean active
        +Student(id, firstName, lastName, batch)
        +Student(id, firstName, lastName, email, batch)
        +Student(id, firstName, lastName, email, batch, active)
        +getDisplayName() String
        +toString() String
    }
    class Trainer {
        -String expertise
        +getDisplayName() String
    }
    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
        +getStatus() CourseStatus
        +getDurationInMonths() double
    }
    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
        +isActive() boolean
    }
    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }
    class CourseStatus {
        <<enumeration>>
        ACTIVE
        INACTIVE
    }

    Person <|-- Student
    Person <|-- Trainer
    Enrollment --> EnrollmentStatus
    Course ..> CourseStatus
    Enrollment ..> Student : studentId
    Enrollment ..> Course : courseId

    class StudentRepository {
        -List~Student~ students
        +save(Student)
        +findById(int) Student
        +findAll() List~Student~
        +delete(Student) boolean
    }
    class CourseRepository {
        -List~Course~ courses
        +save(Course)
        +findById(int) Course
        +findAll() List~Course~
    }
    class EnrollmentRepository {
        -List~Enrollment~ enrollments
        +save(Enrollment)
        +findById(int) Enrollment
        +findByStudentId(int) List~Enrollment~
        +findAll() List~Enrollment~
    }

    class StudentService {
        +addStudent(firstName, lastName, batch) Student
        +addStudent(firstName, lastName, email, batch) Student
        +findStudentById(int) Student
        +listStudents() List~Student~
        +listStudents(boolean activeOnly) List~Student~
        +updateStudent(id, firstName, lastName, email, batch) Student
        +deactivateStudent(int) Student
        +removeStudent(int) Student
    }
    class CourseService {
        +addCourse(name, description, weeks) Course
        +findCourseById(int) Course
        +listCourses() List~Course~
        +listCourses(boolean activeOnly) List~Course~
        +activateCourse(int) Course
        +deactivateCourse(int) Course
    }
    class EnrollmentService {
        +enrollStudent(studentId, courseId) Enrollment
        +getEnrollmentsForStudent(int) List~Enrollment~
        +listEnrollments() List~Enrollment~
        +markCompleted(int) Enrollment
        +cancelEnrollment(int) Enrollment
    }

    StudentService --> StudentRepository
    StudentService --> EnrollmentRepository
    CourseService --> CourseRepository
    EnrollmentService --> EnrollmentRepository
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    StudentRepository o-- Student
    CourseRepository o-- Course
    EnrollmentRepository o-- Enrollment

    class IdGenerator {
        <<utility>>
        -int studentIdCounter$
        -int courseIdCounter$
        -int enrollmentIdCounter$
        +getNextStudentId() int$
        +getNextCourseId() int$
        +getNextEnrollmentId() int$
    }
    class InputValidator {
        <<utility>>
        +parseInt(String, String) int$
        +requireNonBlank(String, String) String$
        +validateEmail(String) String$
    }
    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    StudentService ..> InputValidator

    class EntityNotFoundException
    class InvalidInputException
    Exception <|-- EntityNotFoundException
    Exception <|-- InvalidInputException

    class MainMenu {
        +start()
    }
    class StudentMenu
    class CourseMenu
    class EnrollmentMenu
    class Main {
        +main(String[])$
    }
    Main --> MainMenu
    MainMenu --> StudentMenu
    MainMenu --> CourseMenu
    MainMenu --> EnrollmentMenu
    StudentMenu --> StudentService
    CourseMenu --> CourseService
    EnrollmentMenu --> EnrollmentService
```

Legend: `<|--` inheritance, `-->` uses/holds a reference, `o--` stores a list of, `..>` depends on.
A `$` suffix marks a static member.

## Further documentation

- [Setup instructions](docs/Setup_Instructions.md)
- [JVM basics](docs/JVM_Basics.md)
- [Design notes](docs/Design_Notes.md)
