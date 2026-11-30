package com.app.MySpringApplication2.service;

import com.app.MySpringApplication2.model.Student;
import com.app.MySpringApplication2.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.getAllStudents();
    }

    // Add student
    public String addStudent(Student student) {

        if (studentRepository.getStudentByRollNo(
                student.getRollNo()) != null) {

            return "Roll number already exists!";
        }

        studentRepository.addStudent(student);

        return "Student added successfully!";
    }

    // Search student
    public Student getStudentByRollNo(int rollNo) {

        return studentRepository.getStudentByRollNo(rollNo);
    }

    // Delete student
    public String deleteStudent(int rollNo) {

        boolean deleted = studentRepository.deleteStudent(rollNo);

        if (deleted) {
            return "Student deleted successfully!";
        }

        return "Student not found!";
    }
}
