package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.InvalidInputException;

public class Course {
    private String id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private CourseStatus status;

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        if (status == null) {
            throw new InvalidInputException("Status cannot be null");
        }
        this.status = status;
    }

    public Course(){
        this.status =CourseStatus.ACTIVE;
    }

    public Course(String id, String courseName, String description, int durationInWeeks) {
        setId(id);
        setCourseName(courseName);
        setDescription(description);
        setDurationInWeeks(durationInWeeks);
        setStatus(CourseStatus.ACTIVE);
    }

    public Course(String id, String courseName, String description, int durationInWeeks, CourseStatus status) {
        setId(id);
        setCourseName(courseName);
        setDescription(description);
        setDurationInWeeks(durationInWeeks);
        setStatus(status);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new InvalidInputException("Course name cannot be null or empty");
        }
        this.courseName = courseName;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration must be positive");
        }
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return status == CourseStatus.ACTIVE;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidInputException("Course ID cannot be null or empty");
        }
        this.id = id;
    }
}
