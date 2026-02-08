package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch, Boolean active){
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch, active);

        return studentRepository.save(student);
    }

    public boolean removeStudent(String studentId){
        if (!studentRepository.existsById(studentId)) {
            throw new EntityNotFoundException("Student not found with ID: " + studentId);
        }
        return studentRepository.deleteById(studentId);
    }

    public Student findStudentById(String studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with ID: " + studentId));
    }

    public void deactivateStudent(String studentId) {
        Student student = findStudentById(studentId);
        if(student.getStatus())
            throw new InvalidInputException("Student profile is already Deactivated");
        student.setStatus(false);
    }

    public void activateStudent(String studentId) {
        Student student = findStudentById(studentId);
        if(!student.getStatus())
            throw new InvalidInputException("Student profile is already Activated");
        student.setStatus(true);
    }

    public List<Student> listAllStudents() {
        return studentRepository.listAll();
    }
}
