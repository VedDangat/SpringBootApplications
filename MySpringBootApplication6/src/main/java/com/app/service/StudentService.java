package com.app.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Student;
import com.app.repository.StudentRepository;

@Service
public class StudentService implements StudentServcieInt {

    @Autowired
    private StudentRepository sr;

    // ADD STUDENT
    @Override
    public void addStudent(Student student) {

        sr.save(student);
    }

    // STUDENT LOGIN
    @Override
    public Student loginStudent(String username, String password) {

        return sr.findByUsernameAndPassword(username, password);
    }

    // GET ALL STUDENTS
    @Override
    public Iterable<Student> getAllStudents() {

        return sr.findAll();
    }

    // GET STUDENT BY ROLL NUMBER
    @Override
    public Student getStudentById(int rollno) {

        Optional<Student> op = sr.findById(rollno);

        if (op.isPresent()) {

            Student student = op.get();

            return student;
        }

        return null;
    }

    // UPDATE STUDENT
    @Override
    public void updateStudent(Student student) {

        sr.save(student);
    }

    // DELETE STUDENT
    @Override
    public void deleteStudent(int rollno) {

        sr.deleteById(rollno);
    }
}
