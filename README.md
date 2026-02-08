# LearnTrack - Student & Course Management System

## Project Description

LearnTrack is a console-based Student & Course Management System built using Core Java. It allows administrators to manage students, courses, and enrollments through a menu-driven interface.

## Features

- Add, view, search, and deactivate students
- Add, view, activate/deactivate courses
- Enroll students in courses
- View enrollments by student
- Mark enrollments as completed or cancelled

## How to Compile and Run

### Using Command Line

**Step 1: Navigate to project directory**
```bash
cd path/to/learntrack
```

**Step 2: Compile all Java files**
```bash
javac -d out src/main/java/com/airtribe/learntrack/**/*.java
```

**Step 3: Run the application**
```bash
java -cp out com.airtribe.learntrack.Main
```

### Using IntelliJ IDEA

1. Open IntelliJ IDEA
2. File → Open
3. Select the LearnTrack project folder
4. Wait for indexing to complete
5. Right-click on `Main.java`
6. Click "Run 'Main.main()'"

## Project Structure
```
src/main/java/com/airtribe/learntrack/
├── Main.java
├── entity/
│   ├── Person.java
│   ├── Student.java
│   ├── Trainer.java
│   ├── Course.java
│   └── Enrollment.java
├── repository/
│   ├── StudentRepository.java
│   ├── CourseRepository.java
│   └── EnrollmentRepository.java
├── service/
│   ├── StudentService.java
│   ├── CourseService.java
│   └── EnrollmentService.java
├── exception/
│   ├── EntityNotFoundException.java
│   └── InvalidInputException.java
├── enums/
│   ├── EnrollmentStatus.java
│   └── CourseStatus.java
├── util/
│   └── IdGenerator.java
└── constants/
    ├── AppConstants.java
    └── MenuOptions.java
```

## Author

Aabhas Shukla

## Date

February 2026