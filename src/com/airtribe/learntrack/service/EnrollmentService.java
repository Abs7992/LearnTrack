package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.List;

public class EnrollmentService {
    private EnrollmentRepository enrollmentRepository;
    private StudentRepository studentRepository;
    private CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enrollStudent(String studentId, String courseId) {
        // Validate student exists
        if (!studentRepository.existsById(studentId)) {
            throw new EntityNotFoundException("Student not found with ID: " + studentId);
        }

        // Validate course exists
        if (!courseRepository.existsById(courseId)) {
            throw new EntityNotFoundException("Course not found with ID: " + courseId);
        }

        // Check if already enrolled
        if (enrollmentRepository.existsByStudentAndCourse(studentId, courseId)) {
            throw new InvalidInputException("Student is already enrolled in this course");
        }

        // Create enrollment
        String id = IdGenerator.getNextEnrollmentId();
        String enrollmentDate = LocalDate.now().toString();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, enrollmentDate);

        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getEnrollmentsByStudent(String studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new EntityNotFoundException("Student not found with ID: " + studentId);
        }
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> getEnrollmentsByCourse(String courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new EntityNotFoundException("Course not found with ID: " + courseId);
        }
        return enrollmentRepository.findByCourseId(courseId);
    }

    public void markAsCompleted(String enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new EntityNotFoundException("Enrollment not found with ID: " + enrollmentId));
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
    }

    public void markAsCancelled(String enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new EntityNotFoundException("Enrollment not found with ID: " + enrollmentId));
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
    }

    public List<Enrollment> listAllEnrollments() {
        return enrollmentRepository.findAll();
    }
}