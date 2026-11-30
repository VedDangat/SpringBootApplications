package com.app.MySpringBootApplication3.service;

import com.app.MySpringBootApplication3.model.Student;
import com.app.MySpringBootApplication3.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public String addStudent(Student student) {

        if (studentRepository.getStudentByRollNo(
                student.getRollNo()) != null) {

            return "Student already exists!";
        }

        studentRepository.addStudent(student);

        return "Student added successfully!";
    }

    @Override
    public List<Student> getAllStudents() {

        return studentRepository.getAllStudents();
    }

    @Override
    public Student getStudentByRollNo(int rollNo) {

        return studentRepository.getStudentByRollNo(rollNo);
    }

    @Override
    public String deleteStudent(int rollNo) {

        if (studentRepository.getStudentByRollNo(rollNo) == null) {
            return "Student not found!";
        }

        studentRepository.deleteStudent(rollNo);

        return "Student deleted successfully!";
    }
}