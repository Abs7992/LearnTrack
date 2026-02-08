package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;

import javax.naming.directory.InvalidSearchControlsException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EnrollmentRepository {
    private List<Enrollment> enrollments;

    public EnrollmentRepository(){
        this.enrollments = new ArrayList<>();
    }

    public Enrollment save(Enrollment enrollment){
        enrollments.add(enrollment);
        return enrollment;
    }

    public Optional<Enrollment> findById(String id){
        return enrollments.stream().filter(e->e.getId().equals(id)).findFirst();
    }

    public boolean deleteById(String id){
        return enrollments.removeIf(e->e.getId().equals(id));
    }

    public boolean existsById(String id){
        return enrollments.stream().anyMatch(e->e.getId().equals(id));
    }

    public List<Enrollment> findAll(){
        return new ArrayList<>(enrollments);
    }

    public List<Enrollment> findbyStudentId(String studentId){
        return enrollments.stream().filter(e->e.getStudentId().equals(studentId)).collect(Collectors.toList());
    }

    public List<Enrollment> findCourseById(String courseId){
        return enrollments.stream().filter(e->e.getCourseId().equals(courseId)).collect(Collectors.toList());
    }

    public boolean existsByStudentAndCourse(String studentId, String courseId) {
        return enrollments.stream()
                .anyMatch(e -> e.getStudentId().equals(studentId)
                        && e.getCourseId().equals(courseId)
                        && e.getStatus() == EnrollmentStatus.ACTIVE);
    }

    public List<Enrollment> findByCourseId(String courseId) {
        return enrollments.stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }

    public List<Enrollment> findByStudentId(String studentId) {
        return enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }
}
