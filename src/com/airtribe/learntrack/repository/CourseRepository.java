package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseRepository {
    private List<Course> courses;

    public CourseRepository(){
        this.courses = new ArrayList<>();
    }

    public Course save (Course course){
        courses.add(course);
        return course;
    }

    public Optional<Course> findById(String id){
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst();
    }
    public boolean deletebyId(String id){
        return courses.removeIf(c->c.getId().equals(id));
    }

    public List<Course> findAll(){
        return new ArrayList<>(courses);
    }

    public boolean existsById(String id){
        return courses.stream().anyMatch(c->c.getId().equals(id));
    }
}
