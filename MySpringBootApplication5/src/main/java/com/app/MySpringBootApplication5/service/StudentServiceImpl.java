package com.app.MySpringBootApplication5.service;

import com.app.MySpringBootApplication5.model.Student;
import com.app.MySpringBootApplication5.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // CREATE
    @Override
    public Student addStudent(Student student) {

        return studentRepository.save(student);
    }

    // READ ALL
    @Override
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    // READ BY ID
    @Override
    public Student getStudentById(int rollNo) {

        return studentRepository.findById(rollNo)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Student not found with ID: " + rollNo
                        )
                );
    }

    // UPDATE
    @Override
    public Student updateStudent(int rollNo, Student student) {

        Student existingStudent = getStudentById(rollNo);

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setDepartment(student.getDepartment());
        existingStudent.setYear(student.getYear());
        existingStudent.setCgpa(student.getCgpa());
        existingStudent.setCity(student.getCity());

        return studentRepository.save(existingStudent);
    }

    // DELETE
    @Override
    public void deleteStudent(int rollNo) {

        Student existingStudent = getStudentById(rollNo);

        studentRepository.delete(existingStudent);
    }
}