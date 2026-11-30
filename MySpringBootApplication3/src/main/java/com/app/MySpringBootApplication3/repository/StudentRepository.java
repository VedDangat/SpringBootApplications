package com.app.MySpringBootApplication3.repository;

import com.app.MySpringBootApplication3.model.Student;
import java.util.List;

public interface StudentRepository {

    void addStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentByRollNo(int rollNo);

    void deleteStudent(int rollNo);
}