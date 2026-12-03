package com.app.MySpringBootApplication5.service;

import com.app.MySpringBootApplication5.model.Student;

import java.util.List;

public interface StudentService {

    Student addStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(int rollNo);

    Student updateStudent(int rollNo, Student student);

    void deleteStudent(int rollNo);

}