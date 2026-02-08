package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.InvalidInputException;

public class Enrollment {
    private String id;
    private String studentId;
    private String courseId;
    private String enrollmentDate;
    private EnrollmentStatus status;

    public Enrollment(String id, String studentId, String courseId, String enrollmentDate, EnrollmentStatus status) {
        setId(id);
        setStudentId(studentId);
        setCourseId(courseId);
        setEnrollmentDate(enrollmentDate);
        this.status = status;
    }

    public Enrollment(String id, String studentId, String courseId, String enrollmentDate) {
        setId(id);
        setStudentId(studentId);
        setCourseId(courseId);
        setEnrollmentDate(enrollmentDate);
        this.status = EnrollmentStatus.ACTIVE;
    }

    public Enrollment() {
        this.status = EnrollmentStatus.ACTIVE;
    }

    public String getStudentId() {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new InvalidInputException("Student ID cannot be null or empty");
        }
        this.studentId = studentId;
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidInputException("Enrollment ID cannot be null or empty");
        }
        this.id = id;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }
}
