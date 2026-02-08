package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static StudentService studentService;
    private static CourseService courseService;
    private static EnrollmentService enrollmentService;

    public static void main(String[] args) {
        // Initialize repositories
        StudentRepository studentRepository = new StudentRepository();
        CourseRepository courseRepository = new CourseRepository();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

        // Initialize services
        studentService = new StudentService(studentRepository);
        courseService = new CourseService(courseRepository);
        enrollmentService = new EnrollmentService(enrollmentRepository, studentRepository, courseRepository);

        // Start application
        showWelcome();
        showMainMenu();
    }

    private static void showWelcome() {
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("  " + AppConstants.APP_NAME);
        System.out.println(AppConstants.SEPARATOR);
        System.out.println();
    }

    private static void showMainMenu() {
        boolean running = true;

        while (running) {
            try {
                System.out.println("\n" + AppConstants.SEPARATOR);
                System.out.println("MAIN MENU");
                System.out.println(AppConstants.SEPARATOR);
                System.out.println("1. Student Management");
                System.out.println("2. Course Management");
                System.out.println("3. Enrollment Management");
                System.out.println("4. Exit");
                System.out.print("\nEnter your choice: ");

                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case MenuOptions.STUDENT_MANAGEMENT:
                        showStudentMenu();
                        break;
                    case MenuOptions.COURSE_MANAGEMENT:
                        showCourseMenu();
                        break;
                    case MenuOptions.ENROLLMENT_MANAGEMENT:
                        showEnrollmentMenu();
                        break;
                    case MenuOptions.EXIT:
                        running = false;
                        System.out.println("\nThank you for using LearnTrack! Goodbye!");
                        break;
                    default:
                        System.out.println("\n" + AppConstants.INVALID_OPTION);
                }
            } catch (NumberFormatException e) {
                System.out.println("\n❌ Invalid input! Please enter a number.");
            } catch (Exception e) {
                System.out.println("\n❌ Error: " + e.getMessage());
            }
        }
    }

    // ==================== STUDENT MENU ====================

    private static void showStudentMenu() {
        boolean back = false;

        while (!back) {
            try {
                System.out.println("\n" + AppConstants.LINE);
                System.out.println("STUDENT MANAGEMENT");
                System.out.println(AppConstants.LINE);
                System.out.println("1. Add New Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student by ID");
                System.out.println("4. Deactivate Student");
                System.out.println("5. Back to Main Menu");
                System.out.print("\nEnter your choice: ");

                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case MenuOptions.ADD_STUDENT:
                        addStudent();
                        break;
                    case MenuOptions.VIEW_ALL_STUDENTS:
                        viewAllStudents();
                        break;
                    case MenuOptions.SEARCH_STUDENT:
                        searchStudent();
                        break;
                    case MenuOptions.ACTIVATE_STUDENT:
                        activateStudent();
                        break;
                    case MenuOptions.DEACTIVATE_STUDENT:
                        deactivateStudent();
                        break;
                    case MenuOptions.BACK_TO_MAIN:
                        back = true;
                        break;
                    default:
                        System.out.println("\n" + AppConstants.INVALID_OPTION);
                }
            } catch (NumberFormatException e) {
                System.out.println("\n❌ Invalid input! Please enter a number.");
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("\n❌ " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n❌ Unexpected error: " + e.getMessage());
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");

        try {
            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine().trim();

            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine().trim();

            System.out.print("Enter Email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Enter Batch: ");
            String batch = scanner.nextLine().trim();

            Student student = studentService.addStudent(firstName, lastName, email, batch, true);

            System.out.println("\n✅ Student added successfully!");
            System.out.println("Student ID: " + student.getId());
            System.out.println("Name: " + student.getFirstName() + " " + student.getLastName());

        } catch (InvalidInputException e) {
            System.out.println("\n❌ Invalid input: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");

        List<Student> students = studentService.listAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println(AppConstants.LINE);
        System.out.printf("%-10s %-20s %-30s %-10s %-10s%n",
                "ID", "Name", "Email", "Batch", "Active");
        System.out.println(AppConstants.LINE);

        for (Student student : students) {
            System.out.printf("%-10s %-20s %-30s %-10s %-10s%n",
                    student.getId(),
                    student.getFirstName() + " " + student.getLastName(),
                    student.getEmail() != null ? student.getEmail() : "N/A",
                    student.getBatch(),
                    student.getStatus() ? "Yes" : "No");
        }
        System.out.println(AppConstants.LINE);
        System.out.println("Total Students: " + students.size());
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();

        try {
            Student student = studentService.findStudentById(studentId);

            System.out.println("\n✅ Student Found:");
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getFirstName() + " " + student.getLastName());
            System.out.println("Email: " + (student.getEmail() != null ? student.getEmail() : "N/A"));
            System.out.println("Batch: " + student.getBatch());
            System.out.println("Active: " + (student.getStatus() ? "Yes" : "No"));

        } catch (EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }

    private static void activateStudent() {
        System.out.println("\n--- Activate Student ---");
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();

        try {
            studentService.activateStudent(studentId);
            System.out.println("\n✅ Student activated successfully!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        System.out.println("\n--- Deactivate Student ---");
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();

        try {
            studentService.deactivateStudent(studentId);
            System.out.println("\n✅ Student deactivated successfully!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }

    // ==================== COURSE MENU ====================

    private static void showCourseMenu() {
        boolean back = false;

        while (!back) {
            try {
                System.out.println("\n" + AppConstants.LINE);
                System.out.println("COURSE MANAGEMENT");
                System.out.println(AppConstants.LINE);
                System.out.println("1. Add New Course");
                System.out.println("2. View All Courses");
                System.out.println("3. Activate Course");
                System.out.println("4. Deactivate Course");
                System.out.println("5. Back to Main Menu");
                System.out.print("\nEnter your choice: ");

                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case MenuOptions.ADD_COURSE:
                        addCourse();
                        break;
                    case MenuOptions.VIEW_ALL_COURSES:
                        viewAllCourses();
                        break;
                    case MenuOptions.ACTIVATE_COURSE:
                        activateCourse();
                        break;
                    case MenuOptions.DEACTIVATE_COURSE:
                        deactivateCourse();
                        break;
                    case MenuOptions.BACK_TO_MAIN_COURSE:
                        back = true;
                        break;
                    default:
                        System.out.println("\n" + AppConstants.INVALID_OPTION);
                }
            } catch (NumberFormatException e) {
                System.out.println("\n❌ Invalid input! Please enter a number.");
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("\n❌ " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n❌ Unexpected error: " + e.getMessage());
            }
        }
    }

    private static void addCourse() {
        System.out.println("\n--- Add New Course ---");

        try {
            System.out.print("Enter Course Name: ");
            String courseName = scanner.nextLine().trim();

            System.out.print("Enter Description: ");
            String description = scanner.nextLine().trim();

            System.out.print("Enter Duration (in weeks): ");
            int duration = Integer.parseInt(scanner.nextLine().trim());

            Course course = courseService.addCourse(courseName, description, duration);

            System.out.println("\n✅ Course added successfully!");
            System.out.println("Course ID: " + course.getId());
            System.out.println("Course Name: " + course.getCourseName());

        } catch (NumberFormatException e) {
            System.out.println("\n❌ Invalid duration! Please enter a valid number.");
        } catch (InvalidInputException e) {
            System.out.println("\n❌ Invalid input: " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");

        List<Course> courses = courseService.listAllCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        System.out.println(AppConstants.LINE);
        System.out.printf("%-10s %-30s %-15s %-10s%n",
                "ID", "Course Name", "Duration (weeks)", "Status");
        System.out.println(AppConstants.LINE);

        for (Course course : courses) {
            System.out.printf("%-10s %-30s %-15d %-10s%n",
                    course.getId(),
                    course.getCourseName(),
                    course.getDurationInWeeks(),
                    course.getStatus());
        }
        System.out.println(AppConstants.LINE);
        System.out.println("Total Courses: " + courses.size());
    }

    private static void activateCourse() {
        System.out.println("\n--- Activate Course ---");
        System.out.print("Enter Course ID: ");
        String courseId = scanner.nextLine().trim();

        try {
            courseService.activateCourse(courseId);
            System.out.println("\n✅ Course activated successfully!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }

    private static void deactivateCourse() {
        System.out.println("\n--- Deactivate Course ---");
        System.out.print("Enter Course ID: ");
        String courseId = scanner.nextLine().trim();

        try {
            courseService.deactivateCourse(courseId);
            System.out.println("\n✅ Course deactivated successfully!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }

    // ==================== ENROLLMENT MENU ====================

    private static void showEnrollmentMenu() {
        boolean back = false;

        while (!back) {
            try {
                System.out.println("\n" + AppConstants.LINE);
                System.out.println("ENROLLMENT MANAGEMENT");
                System.out.println(AppConstants.LINE);
                System.out.println("1. Enroll Student in Course");
                System.out.println("2. View Student Enrollments");
                System.out.println("3. Mark Enrollment as Completed");
                System.out.println("4. Mark Enrollment as Cancelled");
                System.out.println("5. Back to Main Menu");
                System.out.print("\nEnter your choice: ");

                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case MenuOptions.ENROLL_STUDENT:
                        enrollStudent();
                        break;
                    case MenuOptions.VIEW_STUDENT_ENROLLMENTS:
                        viewStudentEnrollments();
                        break;
                    case MenuOptions.MARK_COMPLETED:
                        markEnrollmentCompleted();
                        break;
                    case MenuOptions.MARK_CANCELLED:
                        markEnrollmentCancelled();
                        break;
                    case MenuOptions.BACK_TO_MAIN_ENROLLMENT:
                        back = true;
                        break;
                    default:
                        System.out.println("\n" + AppConstants.INVALID_OPTION);
                }
            } catch (NumberFormatException e) {
                System.out.println("\n❌ Invalid input! Please enter a number.");
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("\n❌ " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n❌ Unexpected error: " + e.getMessage());
            }
        }
    }

    private static void enrollStudent() {
        System.out.println("\n--- Enroll Student in Course ---");

        try {
            System.out.print("Enter Student ID: ");
            String studentId = scanner.nextLine().trim();

            System.out.print("Enter Course ID: ");
            String courseId = scanner.nextLine().trim();

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);

            System.out.println("\n✅ Student enrolled successfully!");
            System.out.println("Enrollment ID: " + enrollment.getId());
            System.out.println("Enrollment Date: " + enrollment.getEnrollmentDate());

        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }

    private static void viewStudentEnrollments() {
        System.out.println("\n--- View Student Enrollments ---");
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();

        try {
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);

            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this student.");
                return;
            }

            System.out.println(AppConstants.LINE);
            System.out.printf("%-15s %-15s %-15s %-15s%n",
                    "Enrollment ID", "Course ID", "Date", "Status");
            System.out.println(AppConstants.LINE);

            for (Enrollment enrollment : enrollments) {
                System.out.printf("%-15s %-15s %-15s %-15s%n",
                        enrollment.getId(),
                        enrollment.getCourseId(),
                        enrollment.getEnrollmentDate(),
                        enrollment.getStatus());
            }
            System.out.println(AppConstants.LINE);
            System.out.println("Total Enrollments: " + enrollments.size());

        } catch (EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }

    private static void markEnrollmentCompleted() {
        System.out.println("\n--- Mark Enrollment as Completed ---");
        System.out.print("Enter Enrollment ID: ");
        String enrollmentId = scanner.nextLine().trim();

        try {
            enrollmentService.markAsCompleted(enrollmentId);
            System.out.println("\n✅ Enrollment marked as completed!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }

    private static void markEnrollmentCancelled() {
        System.out.println("\n--- Mark Enrollment as Cancelled ---");
        System.out.print("Enter Enrollment ID: ");
        String enrollmentId = scanner.nextLine().trim();

        try {
            enrollmentService.markAsCancelled(enrollmentId);
            System.out.println("\n✅ Enrollment marked as cancelled!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
}