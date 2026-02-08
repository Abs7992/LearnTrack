package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentRepository {
    private List<Student> studentList;

    public StudentRepository() {
        this.studentList = new ArrayList<>();
    }

    public Student save(Student student){
        studentList.add(student);
        return student;
    }

    public Optional<Student> findById(String id){
        return studentList.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public List<Student> listAll(){
        return new ArrayList<>(studentList);
    }

    public boolean deleteById(String id){
        return studentList.removeIf(s -> s.getId().equals(id));
    }

    public boolean existsById(String id){
        return studentList.stream().anyMatch(s -> s.getId().equals(id));
    }
}
