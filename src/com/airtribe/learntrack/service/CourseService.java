package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class CourseService {
    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository){
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        String id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        return courseRepository.save(course);
    }

    public List<Course> listAllCourses(){
        return courseRepository.findAll();
    }

    public Course findCourseById(String courseId){
        return courseRepository.findById(courseId).orElseThrow(() -> new EntityNotFoundException("Course not found with provided id"));
    }

    public void activateCourse(String courseId){
        Course course = findCourseById(courseId);
        if(course.getStatus() == CourseStatus.ACTIVE)
            throw new InvalidInputException("Course is already Activated");
        course.setStatus(CourseStatus.ACTIVE);
    }

    public void deactivateCourse(String courseId){
        Course course = findCourseById(courseId);
        if(course.getStatus() == CourseStatus.INACTIVE)
            throw new InvalidInputException("Course is already Deactivated");
        course.setStatus(CourseStatus.INACTIVE);
    }

}
