package com.app.service;

import com.app.model.Student;

public interface StudentServcieInt {

    void addStudent(Student student);

    Student loginStudent(String username, String password);

    Iterable<Student> getAllStudents();

    Student getStudentById(int rollno);

    void updateStudent(Student student);

    void deleteStudent(int rollno);

}
